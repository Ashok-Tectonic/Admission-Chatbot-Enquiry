document.getElementById('start-chat-btn').addEventListener('click', function() {
    document.getElementById('chat-container').style.display = 'block';
    this.style.display = 'none'; // Hide the start chat button
});

document.getElementById('send-btn').addEventListener('click', sendMessage);

function sendMessage() {
    const userInput = document.getElementById('user-input');
    const message = userInput.value.trim();
    if (message === "") return;

    appendMessage(message, 'user');
    userInput.value = '';
    getBotResponse(message);
}

function appendMessage(message, sender) {
    const chatBox = document.getElementById('chat-box');
    const messageDiv = document.createElement('div');
    messageDiv.classList.add('message', sender === 'user' ? 'user-message' : 'bot-message');
    messageDiv.textContent = message;
    chatBox.appendChild(messageDiv);
    chatBox.scrollTop = chatBox.scrollHeight; // Auto-scroll to the bottom
}

function getBotResponse(message) {
    fetch('http://localhost:12345', {
        method: 'POST',
        headers: {
            'Content-Type': 'text/plain',
        },
        body: message,
    })
    .then(response => response.text())
    .then(data => appendMessage(data, 'bot'))
    .catch(error => console.error('Error:', error));
}
 