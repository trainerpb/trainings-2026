const express = require("express");
const app = express();


app.get("/show", (req, res) => {
    now = new Date();
    const c = req.query.c;
    console.log("Color is " + c);
    res.send(`<h1 style='color:${c}'">Now it is ${now}  </h1>`);
});
const PORT = 3000;
app.listen(PORT, () => {

    console.log(`Started server on ${PORT}`);
});
