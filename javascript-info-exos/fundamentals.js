<<<<<<< HEAD
"use strict";

//ARROW FUNCTIONS

let ask = (question, yes, no) => (question.length > 10)? yes() : no();

ask("Do you agree?", () => console.log("Agreed."), () => console.log("Nope."));

//OBJECTS

let user = {};

user.name = "John";
user.surname = "Smith";
console.log(user.name);
console.log(user.surname);


user.name = "Pete";
console.log(user.name);

delete user.name;
console.log(user.name);

for(let i=0; i<=3; i++){
    console.log(i);
}
=======
"use strict";

//ARROW FUNCTIONS

let ask = (question, yes, no) => (question.length > 10)? yes() : no();

ask("Do you agree?", () => console.log("Agreed."), () => console.log("Nope."));

//OBJECTS

let user = {};

user.name = "John";
user.surname = "Smith";
console.log(user.name);
console.log(user.surname);


user.name = "Pete";
console.log(user.name);

delete user.name;
console.log(user.name);
>>>>>>> f510fe8ba24b3e3cec9cf1f8016b3feb293de525
