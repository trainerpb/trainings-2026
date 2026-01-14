from flask import Flask,Response,request
import datetime

app=Flask(__name__)

@app.route("/show",methods=["GET"])
def showDateTimeWebPage():
    now= datetime.datetime.now()
    color =request.args.get("c")
    return Response(f"<h1 style='color: {color}'>Now it is {now}</h1>")


if "__main__"==__name__ :
    app.run(debug=True)