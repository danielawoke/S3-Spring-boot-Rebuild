# S3 Bucket rebuild

<h1>Creating buckets</h1>

Send a post request to "/createBucket" with the name of the bucket in the body as

{"bucket":"bucketName"}

<h1>Insert data into buckets</h1>

Send a post request to "/insertIntoBucket" with a json body with the following format

{
"bucket":"bucket",
"dataName": "file.name",
"data": "0001010001001001010...."
}

Make sure the data is in binary / machine code format

<h1>Retrieving</h1>

Send a post request to "/retrieve" with a json body with the following format

{
"bucket":"bucket",
"dataName": "file.name"
}


