from flask import Flask
import os
import socket

app = Flask(__name__)

PORT = int(os.environ.get("PORT", 7070))
hostname = socket.gethostname()

@app.route("/")
def home():
    return f"<h1>Responding Server: {hostname} python server</h1>"

if __name__ == "__main__":
    print(f"Server running on port {PORT}")
    app.run(host="0.0.0.0", port=PORT)