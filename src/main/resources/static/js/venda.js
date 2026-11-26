const jogoSelect = document.getElementById("jogo");
const quantidadeInput = document.getElementById("quantidade");

const precoUnitarioElemento = document.getElementById("precoUnitario");
const subtotalElemento = document.getElementById("subtotal");
const totalElemento = document.getElementById("totalVenda");
const mensagemEstoque = document.getElementById("mensagemEstoque");

const formatarMoeda = (valor) => {
    return valor.toLocaleString("pt-BR", {
        style: "currency",
        currency: "BRL"
    });
};

function atualizarResumoVenda() {
    const opcaoSelecionada = jogoSelect.selectedOptions[0];

    const preco = Number(opcaoSelecionada.dataset.preco);
    const estoque = Number(opcaoSelecionada.dataset.estoque);
    const quantidade = Number(quantidadeInput.value);
    console.log("Preço:", preco);
    console.log("Quantidade:", quantidade);
    console.log("Estoque:", estoque);

    // Nenhum jogo selecionado
    if (!jogoSelect.value) {
        precoUnitarioElemento.textContent = formatarMoeda(0);
        subtotalElemento.textContent = formatarMoeda(0);
        totalElemento.textContent = formatarMoeda(0);
        mensagemEstoque.textContent = "";

        quantidadeInput.removeAttribute("max");
        return;
    }

    precoUnitarioElemento.textContent = formatarMoeda(preco);

    quantidadeInput.max = estoque;

    // Verifica a quantidade informada
    if (!Number.isInteger(quantidade) || quantidade < 1) {
        mensagemEstoque.textContent = "Informe uma quantidade válida.";
    } else if (quantidade > estoque) {
        mensagemEstoque.textContent = `Estoque disponível: ${estoque} unidade(s).`;
    } else {
        mensagemEstoque.textContent = "";
    }

    // Só calcula se a quantidade for válida
    const quantidadeValida =
        Number.isInteger(quantidade) &&
        quantidade >= 1 &&
        quantidade <= estoque;

    const subtotal = quantidadeValida ? preco * quantidade : 0;

    subtotalElemento.textContent = formatarMoeda(subtotal);
    totalElemento.textContent = formatarMoeda(subtotal);
}

// Atualiza quando o jogo é selecionado
jogoSelect.addEventListener("change", atualizarResumoVenda);

// Atualiza quando a quantidade é alterada
quantidadeInput.addEventListener("input", atualizarResumoVenda);

// Executa ao carregar a página
atualizarResumoVenda();
