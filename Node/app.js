const express = require("express");
const app = express();

app.set("view engine", "EJS");

app.get("/api", (req, res) => {
    const names = ["Ram", "Shyam", "Yadu"];
    res.render("student.ejs", students = names);
});
const PORT = 3000;
app.listen(PORT, () => {

    console.log(`Started server on ${PORT}`);
});
