let students = JSON.parse(localStorage.getItem("students")) || [];

displayStudents();

document.getElementById("addBtn").addEventListener("click", addStudent);
document.getElementById("sortBtn").addEventListener("click", sortStudents);
document.getElementById("searchBtn").addEventListener("click", searchStudent);
document.getElementById("liveSearch").addEventListener("keyup", liveSearch);
document.getElementById("quoteBtn").addEventListener("click", loadAdvice);

function saveData(){
localStorage.setItem("students", JSON.stringify(students));
}

function addStudent(){

let name=document.getElementById("name").value;
let roll=document.getElementById("roll").value;
let marks=document.getElementById("marks").value;

if(name==""||roll==""||marks==""){
alert("Please fill all fields");
return;
}

students.push({
name:name,
roll:roll,
marks:marks
});

saveData();
displayStudents();

}

function displayStudents(){

let table=document.querySelector("#studentTable tbody");

table.innerHTML="";

students.forEach((student,index)=>{

let row=document.createElement("tr");

row.innerHTML=`

<td>${student.name}</td>
<td>${student.roll}</td>
<td>${student.marks}</td>

<td>
<div class="progress">
<div class="progress-bar" style="width:${student.marks}%"></div>
</div>
</td>

<td>
<button class="delete" onclick="deleteStudent(${index})">Delete</button>
</td>

`;

table.appendChild(row);

});

}

function deleteStudent(index){

students.splice(index,1);

saveData();
displayStudents();

}

/* Linear Search */

function searchStudent(){

let roll=document.getElementById("searchRoll").value;

for(let i=0;i<students.length;i++){

if(students[i].roll==roll){

alert("Student Found: "+students[i].name+" | Marks: "+students[i].marks);
return;

}

}

alert("Student not found");

}

/* Bubble Sort */

function sortStudents(){

for(let i=0;i<students.length;i++){

for(let j=0;j<students.length-i-1;j++){

if(parseInt(students[j].marks)>parseInt(students[j+1].marks)){

let temp=students[j];
students[j]=students[j+1];
students[j+1]=temp;

}

}

}

saveData();
displayStudents();

}

/* Live Search */

function liveSearch(){

let input=document.getElementById("liveSearch").value.toLowerCase();

let rows=document.querySelectorAll("#studentTable tbody tr");

rows.forEach(row=>{

let name=row.children[0].textContent.toLowerCase();

row.style.display=name.includes(input) ? "" : "none";

});

}

/* API Advice */

async function loadAdvice(){

try{

let response=await fetch("https://api.adviceslip.com/advice");

let data=await response.json();

document.getElementById("quote").textContent=data.slip.advice;

}

catch{

document.getElementById("quote").textContent="Unable to load advice";

}

}