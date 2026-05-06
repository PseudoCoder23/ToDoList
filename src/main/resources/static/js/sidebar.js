const body = document.querySelector("body");
const sidebar = document.querySelector(".sidebar");
const sidebarToggle = document.querySelector(".sidebar-toggle");
const darkModeSwitch = document.querySelector(".dark-mode-toggle-switch");
const darkModeText = document.querySelector(".mode-text");

const savedTheme = localStorage.getItem("theme");
if (savedTheme === "dark") {
    body.classList.add("dark");
    darkModeText.innerText = "Light Mode";
}

sidebarToggle.addEventListener("click", () => {
    sidebar.classList.toggle("close");
});

darkModeSwitch.addEventListener("click", () => {
    const isDark = body.classList.toggle("dark");
    darkModeText.innerText = isDark ? "Light Mode" : "Dark Mode";
    localStorage.setItem("theme", isDark ? "dark" : "light");
});
