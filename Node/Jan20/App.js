import {Student} from "./Student.js"
import express from 'express' ;



const app=express();

app.use(express.urlencoded({ extended: true }));

app.get("/reg",(req,res)=>{
const student=new Student();
student.name=req.query.name;
student.roll=req.query.roll;
console.log(`Got  a request ${student.getDetails()}`);
res.send(`Received student `)
});


app.listen(3000,()=>{

    console.log("Server started....");
});