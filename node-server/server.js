const express = require("express");
const app = express();
const port = process.env.PORT || 7070;

var servername = require('os').hostname();
app.get('/', function(req, res){
    var msg = `<h1>Responding Server: ${servername} node server </h1>`;
    res.send(msg);
});

app.listen(port, function(){
    console.log("Server running at http://localhost:"+port);
});