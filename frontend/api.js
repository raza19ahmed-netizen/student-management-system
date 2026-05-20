const BASE_URL = "http://localhost:9090";

// 🔐 Token helper
function getToken() {
    return localStorage.getItem("token");
}

// 🔁 Auto fetch wrapper
function apiFetch(url, options = {}) {

    let token = getToken();

    let defaultHeaders = {
        "Authorization": "Bearer " + token
    };

    // Merge headers
    options.headers = {
        ...defaultHeaders,
        ...(options.headers || {})
    };

    return fetch(BASE_URL + url, options)
        .then(res => {

            if (res.status === 403) {
                alert("Session expired. Please login again.");
                localStorage.clear();
                window.location.href = "/login.html";
                throw new Error("Unauthorized");
            }

            return res;
        });
}