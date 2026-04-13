/**
 * app.js — 0/1 Knapsack Solver Frontend Logic
 *
 * This file:
 *  1. Populates the input table with 12 default books
 *  2. Runs the DP algorithm in JavaScript (works without a backend)
 *  3. Displays the results on-screen
 *
 * The same DP algorithm is also in KnapsackSolver.java (backend).
 */

// -------------------------------------------------------
// Default data: 12 books with names, weights, importance
// -------------------------------------------------------
const defaultBooks = [
  { name: "Mathematics",      weight: 2, value: 8  },
  { name: "Physics",          weight: 3, value: 9  },
  { name: "Chemistry",        weight: 1, value: 5  },
  { name: "Biology",          weight: 4, value: 7  },
  { name: "History",          weight: 2, value: 6  },
  { name: "Geography",        weight: 3, value: 8  },
  { name: "English",          weight: 1, value: 4  },
  { name: "Computer Science", weight: 5, value: 10 },
  { name: "Economics",        weight: 2, value: 7  },
  { name: "Philosophy",       weight: 3, value: 6  },
  { name: "Psychology",       weight: 2, value: 5  },
  { name: "Literature",       weight: 4, value: 9  }
];

// -------------------------------------------------------
// buildTable() — render input rows
// -------------------------------------------------------
function buildTable(books) {
  const tbody = document.getElementById("bookRows");
  tbody.innerHTML = "";

  books.forEach((book, i) => {
    const tr = document.createElement("tr");
    tr.innerHTML = `
      <td>${i + 1}</td>
      <td><input type="text"   class="book-name"   value="${book.name}"   placeholder="Book name"  /></td>
      <td><input type="number" class="book-weight" value="${book.weight}" min="1" max="50" /></td>
      <td><input type="number" class="book-value"  value="${book.value}"  min="1" max="100" /></td>
    `;
    tbody.appendChild(tr);
  });
}

// -------------------------------------------------------
// readTable() — collect current form values
// -------------------------------------------------------
function readTable() {
  const names   = document.querySelectorAll(".book-name");
  const weights = document.querySelectorAll(".book-weight");
  const values  = document.querySelectorAll(".book-value");

  const books = [];
  for (let i = 0; i < names.length; i++) {
    books.push({
      name:   names[i].value.trim() || `Book ${i + 1}`,
      weight: parseInt(weights[i].value) || 0,
      value:  parseInt(values[i].value)  || 0
    });
  }
  return books;
}

// -------------------------------------------------------
// knapsackDP() — 0/1 Knapsack via Dynamic Programming
//   Returns: { maxValue, selected[] }
// -------------------------------------------------------
function knapsackDP(books, capacity) {
  const n = books.length;

  // Build DP table: dp[i][w] = max value using first i items, weight ≤ w
  const dp = Array.from({ length: n + 1 }, () => new Array(capacity + 1).fill(0));

  for (let i = 1; i <= n; i++) {
    for (let w = 0; w <= capacity; w++) {
      dp[i][w] = dp[i - 1][w];                          // Don't take item i
      if (books[i - 1].weight <= w) {
        const withItem = dp[i - 1][w - books[i - 1].weight] + books[i - 1].value;
        if (withItem > dp[i][w]) dp[i][w] = withItem;   // Take item i
      }
    }
  }

  // Traceback to find which items were selected
  const selected = new Array(n).fill(false);
  let w = capacity;
  for (let i = n; i >= 1; i--) {
    if (dp[i][w] !== dp[i - 1][w]) {
      selected[i - 1] = true;
      w -= books[i - 1].weight;
    }
  }

  return { maxValue: dp[n][capacity], selected };
}

// -------------------------------------------------------
// solve() — called when user clicks "Solve" button
// -------------------------------------------------------
function solve() {
  const books    = readTable();
  const capacity = parseInt(document.getElementById("capacity").value);

  // Basic validation
  if (!capacity || capacity <= 0) {
    alert("Please enter a valid bag capacity.");
    return;
  }

  if (books.length === 0) {
    alert("Please add at least one book.");
    return;
  }

  // Run the DP algorithm
  const { maxValue, selected } = knapsackDP(books, capacity);

  // ----- Populate results section -----
  const selectedBooks = books.filter((_, i) => selected[i]);
  const totalWeight   = selectedBooks.reduce((s, b) => s + b.weight, 0);

  document.getElementById("maxImportance").textContent = maxValue;
  document.getElementById("totalWeight").textContent   = totalWeight + " kg";
  document.getElementById("bookCount").textContent     = selectedBooks.length;

  // Build result table rows
  const resultRows = document.getElementById("resultRows");
  resultRows.innerHTML = "";

  selectedBooks.forEach((book, i) => {
    const tr = document.createElement("tr");
    tr.className = "selected-row";
    tr.innerHTML = `
      <td>${i + 1}</td>
      <td>${book.name}</td>
      <td>${book.weight} kg</td>
      <td>${book.value}</td>
    `;
    resultRows.appendChild(tr);
  });

  // Footer totals
  document.getElementById("resultFoot").innerHTML = `
    <tr>
      <td colspan="2"><strong>TOTAL</strong></td>
      <td><strong>${totalWeight} kg / ${capacity} kg</strong></td>
      <td><strong>${maxValue}</strong></td>
    </tr>
  `;

  // Show result card
  const resultCard = document.getElementById("resultCard");
  resultCard.style.display = "block";
  resultCard.scrollIntoView({ behavior: "smooth", block: "start" });
}

// -------------------------------------------------------
// resetForm() — restore defaults
// -------------------------------------------------------
function resetForm() {
  document.getElementById("capacity").value = 10;
  buildTable(defaultBooks);
  document.getElementById("resultCard").style.display = "none";
}

// -------------------------------------------------------
// Init — build table on page load
// -------------------------------------------------------
window.addEventListener("DOMContentLoaded", () => {
  buildTable(defaultBooks);
});
