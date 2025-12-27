const menu = ['mapreduce', 'nosql', 'mongodb', 'replicaset']
let selectedItem = 'mapreduce'

function selectSubject(subject) {
    deboldItems(menu);
    menu.forEach(id => {
        document.getElementById(id).style.backgroundColor = 'inherit'        
    });

    document.getElementById(subject).style.fontWeight = 'bold';
    document.getElementById(subject).style.backgroundColor = 'rgb(57, 34, 111)';
    selectedItem = subject;

    let text = '';

    if(subject == 'mapreduce') text = 'Map Reduce'
    if(subject == 'nosql') text = 'NoSQL'
    if(subject == 'mongodb') text = 'MongoDB'
    if(subject == 'replicaset') text = 'Replica Set'

    document.getElementById('subject').innerText = text;
}

function sendPrompt() {
    let prompt = getInputValue("prompt");
    let url = "http://localhost:8080/research-assistant/rag/bigdata/" + selectedItem + "?question=" + prompt;

    url.replace(" ", "%20")

    printHtmlPrompt(prompt);
    emptyInput("prompt")
    
    console.log(url)

    fetch(url)
    .then(res => res.text())
    .then(res => res.replace("\n", "<br/>"))
    .then(response => printHtmlResponse(response))
    .catch(err => console.log(err))
}

function handleKeyPress(event) {
    if(event.key == "Enter") sendPrompt();
}

function printHtmlPrompt(prompt) {
    let div = `
        <div class="prompt-message">${prompt}</div>
        <div class="bot-message" id="loading">...</div>
    `;
    getElement("chat-box").innerHTML += div;
    flexElement("loading")
}

function printHtmlResponse(response) {
    let div = `<div class="bot-message">${response}</div>`;
    getElement("loading").remove();
    getElement("chat-box").innerHTML += div;
}