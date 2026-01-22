export class Student{

    constructor(name,roll){
        this.name=name;
        this.roll=roll;
    }

    getDetails() {
        return this.name+"\t"+this.roll;
    }

}