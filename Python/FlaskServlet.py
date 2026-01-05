from flask import Flask,render_template

app=Flask("Flask Jinja2 App")

@app.route("/api")
def doGet():
    names=["Ram","Shyam","Yadu"]
    return render_template("jinja2.html",students=names)

app.run(debug=True)
