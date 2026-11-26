let formularioParaExcluir = null;

function confirmarExclusao(event, formulario) {
    event.preventDefault();

    formularioParaExcluir = formulario;

    const modal = document.getElementById("modalConfirmacao");
    modal.classList.add("modal-ativo");

    return false;
}

function fecharModal() {
    const modal = document.getElementById("modalConfirmacao");
    modal.classList.remove("modal-ativo");

    formularioParaExcluir = null;
}

function executarExclusao() {
    if (formularioParaExcluir) {
        formularioParaExcluir.submit();
    }
} 
