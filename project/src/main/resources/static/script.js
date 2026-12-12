const formulario = document.querySelector('form');
const Inome = document.querySelector('.nome');
const Iemail = document.querySelector('.email');
const Isenha = document.querySelector('.senha');
const Itelefone = document.querySelector('.telefone');
//querySelector é um método que permite selecionar elementos do DOM (Document Object Model) usando seletores CSS. Ele retorna o primeiro elemento que corresponde ao seletor especificado.

function cadastrar() {
    //função executa o fetch, envia os dados e aguarda resposta
    fetch('https://localhost:8080/cadastrar',
        {
            headers: { //aqui você define o tipo de conteúdo que está enviando e o tipo de conteúdo que espera receber
                'Accept': 'application/json',
                'Content-Type': 'application/json'
            },
            method: 'POST', //especifica o método HTTP que está sendo usado para enviar os dados
            body: JSON.stringify( { //traduz os dados do objeto JS para uma string JSON para enviar ao servidor
                nome: Inome.value,
                email: Iemail.value,
                senha: Isenha.value,
                telefone: Itelefone.value
            })
        })
        .then(function(res) { console.log(res) })//aqui vem a resposta
        //caso dê certo, vem pro then, caso dê errado, vem pro catch
        .catch(function(res) { console.log(res) })
}
function limparCampos(){ //limpa os campos após o submit
    Inome.value = '';
    Iemail.value = '';
    Isenha.value = '';
    Itelefone.value = '';
}

formulario.addEventListener('submit', (event) => {
    event.preventDefault();
    // o preventDefault cancela o envio do formulário, permitindo que você processe os dados do 
    // formulário usando JavaScript sem recarregar a página.
    cadastrar();
    limparCampos(); //chama a função para limpar os campos após o submit
})
//SEGUIR DAQUI https://www.youtube.com/watch?v=i1nJxLk2hnk&list=PLC8TqXFuvRUQt9fX5qeqjuGxuo_dM9Wvv&index=4