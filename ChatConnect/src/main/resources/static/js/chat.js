let stompClient = null;

// Get username from hidden input
let username = document.getElementById("username").value;

// Selected user
let selectedUser = "";

function connect() {

    const socket = new SockJS('/ws');

    stompClient = Stomp.over(socket);

    stompClient.connect({
        username: username
    }, function () {

        console.log("Connected");

        stompClient.subscribe('/topic/messages', function (message) {
            showMessage(JSON.parse(message.body));
        });

        // JOIN notification
        let currentTime = new Date().toLocaleTimeString([], {
            hour: '2-digit',
            minute: '2-digit'
        });

        stompClient.send("/app/sendMessage", {}, JSON.stringify({
            type: "JOIN",
            sender: username,
            receiver: "",
            content: "",
            time: currentTime
        }));

    });

}

// Select Private User
function selectUser(user) {

    selectedUser = user;

    document.getElementById("selectedUser").value = user;

    document.getElementById("chatTitle").innerHTML =
        "💬 Chat with " + user;

    loadConversation();

}

// Select Group Chat
function selectGroupChat() {

    selectedUser = "";

    document.getElementById("selectedUser").value = "";

    document.getElementById("chatTitle").innerHTML =
        "💬 Group Chat";

}

// LEAVE notification
window.addEventListener("beforeunload", function () {

    if (stompClient && stompClient.connected) {

        let currentTime = new Date().toLocaleTimeString([], {
            hour: '2-digit',
            minute: '2-digit'
        });

        stompClient.send("/app/sendMessage", {}, JSON.stringify({
            type: "LEAVE",
            sender: username,
            receiver: "",
            content: "",
            time: currentTime
        }));
    }

});

function sendMessage() {

    let input = document.getElementById("message");

    if (input.value.trim() === "") {
        return;
    }

    let currentTime = new Date().toLocaleTimeString([], {
        hour: '2-digit',
        minute: '2-digit'
    });

    stompClient.send("/app/sendMessage", {}, JSON.stringify({
        type: "CHAT",
        sender: username,
        receiver: selectedUser,
        content: input.value,
        time: currentTime
    }));

    input.value = "";

}

function showMessage(message) {

    let messages = document.getElementById("messages");

    let div = document.createElement("div");

    if (message.type === "JOIN") {

        div.className = "message other";
        div.innerHTML =
            "<center><i>🟢 " + message.sender + " joined the chat</i></center>";

    } else if (message.type === "LEAVE") {

        div.className = "message other";
        div.innerHTML =
            "<center><i>🔴 " + message.sender + " left the chat</i></center>";

    } else {

        if (message.sender === username) {
            div.className = "message own";
        } else {
            div.className = "message other";
        }

        div.innerHTML =
            "<b>" + message.sender + "</b><br>" +
            message.content +
            "<br><small>" + message.time + "</small>";
    }

    messages.appendChild(div);

    messages.scrollTop = messages.scrollHeight;

}
function loadConversation() {

    if (selectedUser === "") {
        return;
    }

    fetch("/conversation?user1=" + username + "&user2=" + selectedUser)
        .then(response => response.json())
        .then(data => {

            let messages = document.getElementById("messages");

            messages.innerHTML = "";

            data.forEach(message => {

                let div = document.createElement("div");

                if (message.sender === username) {
                    div.className = "message own";
                } else {
                    div.className = "message other";
                }

                div.innerHTML =
                    "<b>" + message.sender + "</b><br>" +
                    message.content +
                    "<br><small>" + message.time + "</small>";

                messages.appendChild(div);

            });

            messages.scrollTop = messages.scrollHeight;

        });

}
function loadConversation() {

    if (selectedUser === "") {
        return;
    }

    fetch("/conversation?user1=" + username + "&user2=" + selectedUser)
        .then(response => response.json())
        .then(data => {

            let messages = document.getElementById("messages");

            messages.innerHTML = "";

            data.forEach(message => {

                let div = document.createElement("div");

                if (message.sender === username) {
                    div.className = "message own";
                } else {
                    div.className = "message other";
                }

                div.innerHTML =
                    "<b>" + message.sender + "</b><br>" +
                    message.content +
                    "<br><small>" + message.time + "</small>";

                messages.appendChild(div);

            });

            messages.scrollTop = messages.scrollHeight;

        });

}
connect();