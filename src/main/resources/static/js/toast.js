function fecharToast() {
    const toast = document.getElementById("toast");

    if (toast) {
        toast.classList.add("toast-saindo");

        setTimeout(() => {
            toast.remove();
        }, 300);
    }
}

const toast = document.getElementById("toast");

if (toast) {
    setTimeout(() => {
        fecharToast();
    }, 4000);
}
