package com.example.demo;
import java.util.HashMap;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.http.MediaType;

@SpringBootApplication
@RestController



public class DemoApplication {

	public static HashMap<String, Bucket> buckets = new HashMap<>();

	private class Bucket{
		
		private HashMap<String, BucketObject> objects;

		public Bucket(){
			objects = new HashMap<>();
		}

		public void insert(String name, String data){
			BucketObject obj = new BucketObject(data);
			objects.put(name,obj);
		}
		
		public String retrieve(String name){
			return objects.get(name).getData();
		}

	}

	private class BucketObject{
		
		private String data;
		
		public BucketObject(String data){
			this.data = data;
		}

		public String getData(){
			return this.data;
		}

	}

	private class retrievedData{
		private String dataName;
		private String data;

		public retrievedData(String dataName, String data) {
			this.dataName = dataName;
			this.data = data;
		}

		public String getDataName() { return dataName; }
		public void setDataName(String dataName) { this.dataName = dataName; }

		public String getData() { return data; }
		public void setData(String data) { this.data = data; }
	}

	public static class bucketCreateObject{

		public String bucket;

		public bucketCreateObject() {
		}

		public String getBucket() { return bucket; }
		public void setBucket(String bucket) { this.bucket = bucket; }

	}

	public static class bucketInsetObject{

		public String bucket;
		public String dataName;
    	public String data;

		public bucketInsetObject() {
		}

		public String getBucket() { return bucket; }
		public void setBucket(String bucket) { this.bucket = bucket; }

		public String getData() { return data; }
		public void setData(String data) { this.data = data; }
	}

	public static class retrieveBucket{
		public String bucket;
		public String dataName;

		public retrieveBucket() {
		}

		public String getBucket() { return bucket; }
		public void setBucket(String bucket) { this.bucket = bucket; }

		public String getDataName() { return dataName; }
		public void setDataName(String dataName) { this.dataName = dataName; }

	}

    public static void main(String[] args) {
      SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping("/")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
      return String.format("Welcome to the S3 API. Select and send files with corresponding  %s!", name);
    }
    
    @PostMapping("/createBucket")
	public ResponseEntity<String> createBucket(@RequestBody bucketCreateObject request) {
		Bucket bucket = new Bucket();
		buckets.put(request.bucket, bucket);
        return new ResponseEntity<String>("Bucket "+request.bucket+" has been created.", HttpStatus.CREATED);
    }
	
	@PostMapping("/insertIntoBucket")
	public ResponseEntity<Object> insertIntoBucket(@RequestBody bucketInsetObject request) {
		BucketObject object = new BucketObject(request.data);
		for (String key : buckets.keySet()) {
			System.out.println(key);
		}
 
		buckets.get(request.bucket).insert(request.dataName,request.data);
        return new ResponseEntity<Object>("insert complete", HttpStatus.CREATED);
    }
	
	@PostMapping("/retrieve")
	public ResponseEntity<Object> retrieveFromBucket(@RequestBody retrieveBucket request) {
		retrievedData data = new retrievedData(request.dataName,buckets.get(request.bucket).retrieve(request.dataName));
        return new ResponseEntity<Object>(data, HttpStatus.CREATED);
    }

}