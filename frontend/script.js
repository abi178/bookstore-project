const API_URL = "http://localhost:8081/api/books";
let books = [];

const table = document.getElementById("bookTable");
const search = document.getElementById("search");
const clearBtn = document.getElementById("clearBtn");
const noResults = document.getElementById("noResults");
const sortSelect = document.getElementById("sort");
const titleInput = document.getElementById("titleInput");
const authorInput = document.getElementById("authorInput");
const priceInput = document.getElementById("priceInput");
const addBookBtn = document.getElementById("addBookBtn");


function loadBooksFromBackend() {
    fetch(API_URL)
    .then(response => response.json())
    .then(data => {
        books = data;
        renderBooks(books);
    })
    .catch(err => console.error("Error loading books:", err));
}


function renderBooks(bookList) {
    table.innerHTML= "";

    if(bookList.length === 0) {
        noResults.style.display = "block";
        return;
    }
    noResults.style.display = "none";

    bookList.forEach(book => {
        const tr = document.createElement("tr");

        const titleTd = document.createElement("td");
        titleTd.textContent = book.title;

        const authorTd = document.createElement("td");
        authorTd.textContent = book.author;

        const publisherTd = document.createElement("td");
        publisherTd.textContent = book.publisher ?? "";
        
        const genreTd = document.createElement("td");
        genreTd.textContent = book.genre ?? "";

        const priceTd = document.createElement("td");
        priceTd.textContent = book.price;

        const publicationYearTd = document.createElement("td");
        publicationYearTd.textContent = book.publicationYear ?? "";
        
        const isbnTd = document.createElement("td");
        isbnTd.textContent = book.isbn ?? "";

        const languageTd = document.createElement("td");
        languageTd.textContent = book.language ?? "";

        const descriptionTd = document.createElement("td");
        descriptionTd.textContent = book.description ?? "";

        const actionsTd = document.createElement("td");
        
        const editBtn = document.createElement("button");
        editBtn.textContent = "Edit";
        editBtn.onclick = () => editBook(book);
        
        const deleteBtn = document.createElement("button");
        deleteBtn.textContent = "Delete";
        deleteBtn.onclick = () => deleteBook(book.id);
        
        actionsTd.appendChild(editBtn);
        actionsTd.appendChild(deleteBtn);

        tr.appendChild(titleTd);
        tr.appendChild(authorTd);
        tr.appendChild(publisherTd);
        tr.appendChild(genreTd);
        tr.appendChild(priceTd);
        tr.appendChild(publicationYearTd);
        tr.appendChild(isbnTd);
        tr.appendChild(languageTd);
        tr.appendChild(descriptionTd);
        tr.appendChild(actionsTd);
    
        table.appendChild(tr);
    });
}

search.addEventListener("keyup", () => {
    const value = search.value.toLowerCase();
    
    renderBooks(books.filter(b => b.title.toLowerCase().includes(value)));
});

sortSelect.addEventListener("change", () => {
    const value = sortSelect.value;

    let sorted = [...books];

    if (sortSelect.value === "title") {
        sorted.sort((a,b) => a.title.localeCompare(b.title));
    }
    if (sortSelect.value === "price") {
        sorted.sort((a,b) => a.price - b.price);
    }
    renderBooks(sorted);
});

clearBtn.addEventListener("click", () => {
    search.value="";
    renderBooks(books);
});

loadBooksFromBackend();

function deleteBook(id) {
    if(!confirm("Are you sure you want to delete this book?")) {
        return;
    }

    fetch(`${API_URL}/${id}`, {
        method:"DELETE"
    })
    .then(response => {
        if(!response.ok) {
            throw new Error("Failed to delete book");
        } 
        loadBooksFromBackend();
    })
    .catch(error => {
        alert(error => {
            alert(error.message);
        });
    })
}

function editBook(book) {
    localStorage.setItem("editBook", JSON.stringify(book));
    window.location.href = "add-book.html";
}