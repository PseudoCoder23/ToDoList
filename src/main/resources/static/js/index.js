const searchButton = document.querySelector(".search-box");

if (searchButton) {
    searchButton.addEventListener("click", () => {
        document.querySelector(".sidebar").classList.remove("close");
    });
}

function loadTableData(type) {
    const tableTitle = document.getElementById("table-title");
    const tableRows = document.querySelectorAll("#table-body tr[data-type]");
    const mobileCards = document.querySelectorAll(".mobile-task-card[data-type]");

    if (!tableTitle) return;

    const titles = {
        pendingToday: "Tasks Pending Today",
        pendingTotal: "Total Tasks Pending",
        completedTotal: "Total Tasks Completed"
    };

    const visibleTypes = {
        pendingToday: ["pendingToday"],
        pendingTotal: ["pendingToday", "pendingTotal"],
        completedTotal: ["completedTotal"]
    };

    tableTitle.innerText = titles[type] || "Task Details";

    const allowed = visibleTypes[type] || [];

    tableRows.forEach(row => {
        row.style.display = allowed.includes(row.dataset.type) ? "" : "none";
    });

    mobileCards.forEach(card => {
        card.style.display = allowed.includes(card.dataset.type) ? "flex" : "none";
    });
}
