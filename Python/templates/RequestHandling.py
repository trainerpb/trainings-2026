from flask import Flask, request

app=Flask(__name__)

@app.route("/api/<path>")
def requestHandlingExample(path):

    path_var=path
    q1=request.args.get("q1")
    q2=request.args.get("q2")

    h1=request.headers.get("h1")

    return f"""
            path variable ={path_var}  
            q1= {q1}    
            q2={q2}

            h1={h1}

            """



@app.route("/all")
def checkAllRequestThings():
   all_params=request.args.to_dict(flat=False)
   all_headers=dict(request.headers)
   print(all_params, "\n",all_headers)
   return {
      "headers":all_headers,
      "params": all_params
   }

if(__name__=="__main__"):
  app.run(debug=True,host="0.0.0.0")