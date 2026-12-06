const STORAGE_KEY = "shishuuu_kdrama_watchlist";

const defaultDramas = {
    "Hidden Love": { rating: 10.0, status: "Completed" },
    "First Frost": { rating: 9.5, status: "Completed" },
    "Love Next Door": { rating: 9.5, status: "Completed" }
};

let watchlist = JSON.parse(localStorage.getItem(STORAGE_KEY)) || defaultDramas;

const form = document.getElementById("drama-form");
const listEl = document.getElementById("watchlist");

function saveAndRender() {
    localStorage.setItem(STORAGE_KEY, JSON.stringify(watchlist));
    renderWatchlist();
}

function renderWatchlist() {
    listEl.innerHTML = "";
    // Automatic A-Z sorting just like Java's TreeMap!
    const sortedTitles = Object.keys(watchlist).sort((a, b) => a.localeCompare(b));

    sortedTitles.forEach(title => {
        const drama = watchlist[title];
        const card = document.createElement("div");
        card.className = "drama-item";
        card.innerHTML = `
            <div class="drama-info">
                <h3>${title}</h3>
                <div class="drama-meta">
                    <span class="rating">⭐ ${Number(drama.rating).toFixed(1)}/10</span>
                    <span class="badge">${drama.status}</span>
                </div>
            </div>
            <button class="delete-btn" onclick="deleteDrama('${title.replace(/'/g, "\\'")}')">Delete</button>
        `;
        listEl.appendChild(card);
    });
}

form.addEventListener("submit", (e) => {
    e.preventDefault();
    const title = document.getElementById("title").value.trim();
    const rating = parseFloat(document.getElementById("rating").value);
    const status = document.getElementById("status").value;

    if (!title) return;
    watchlist[title] = { rating, status };
    saveAndRender();
    form.reset();
});

function deleteDrama(title) {
    delete watchlist[title];
    saveAndRender();
}

renderWatchlist();