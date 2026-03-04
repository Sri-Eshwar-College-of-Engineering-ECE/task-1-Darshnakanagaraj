//Library book Management System
const MAX_BOOK_LIMIT = 3;


function Student(name, requestedBooks) {
    this.name = name;
    this.requestedBooks = requestedBooks;
}


let student1 = new Student("Arjun", 5);


let issuedBooks = 0;

for (let i = 1; i <= student1.requestedBooks; i++) {
    
    if (issuedBooks >= MAX_BOOK_LIMIT) {
        console.log("Book issue limit reached!");
        break; 
    }

    issuedBooks++;
}


console.log("Student Name:", student1.name);
console.log("Total Books Issued:", issuedBooks);