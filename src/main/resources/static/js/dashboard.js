const dados = window.dashboardDados;

if (dados && document.getElementById("graficoVendas")) {

    const contextoVendas = document
        .getElementById("graficoVendas")
        .getContext("2d");

    new Chart(contextoVendas, {
        type: "line",

        data: {
            labels: dados.meses,

            datasets: [{
                label: "Vendas aprovadas",
                data: dados.vendas,

                borderColor: "#a78bfa",
                backgroundColor: "rgba(167, 139, 250, 0.15)",

                borderWidth: 3,
                tension: 0.4,
                fill: true,

                pointBackgroundColor: "#c4b5fd",
                pointBorderColor: "#ffffff",
                pointRadius: 5,
                pointHoverRadius: 8
            }]
        },

        options: {
            responsive: true,
            maintainAspectRatio: false,

            plugins: {
                legend: {
                    labels: {
                        color: "#ffffff"
                    }
                },

                tooltip: {
                    callbacks: {
                        label: function(context) {
                            return ` ${context.parsed.y} venda(s)`;
                        }
                    }
                }
            },

            scales: {
                x: {
                    ticks: {
                        color: "#c4b5fd"
                    },
                    grid: {
                        color: "rgba(255,255,255,0.06)"
                    }
                },

                y: {
                    beginAtZero: true,
                    ticks: {
                        precision: 0,
                        color: "#c4b5fd"
                    },
                    grid: {
                        color: "rgba(255,255,255,0.06)"
                    }
                }
            }
        }
    });
}


// GRÁFICO DE FATURAMENTO MENSAL
if (dados && document.getElementById("graficoFaturamento")) {
    const contextoFaturamento = document
        .getElementById("graficoFaturamento")
        .getContext("2d");

    new Chart(contextoFaturamento, {
        type: "bar",
        data: {
            labels: dados.meses,
            datasets: [{
                label: "Faturamento",
                data: dados.faturamento,
                backgroundColor: "rgba(167, 139, 250, 0.7)",
                borderColor: "#a78bfa",
                borderWidth: 2,
                borderRadius: 8,
                hoverBackgroundColor: "#c4b5fd"
            }]
        },
        options: {
            responsive: true,
            maintainAspectRatio: false,
            plugins: {
                legend: {
                    labels: { color: "#ffffff" }
                },
                tooltip: {
                    callbacks: {
                        label: function(context) {
                            return " " + Number(context.parsed.y).toLocaleString("pt-BR", {
                                style: "currency",
                                currency: "BRL"
                            });
                        }
                    }
                }
            },
            scales: {
                x: {
                    ticks: { color: "#c4b5fd" },
                    grid: { display: false }
                },
                y: {
                    beginAtZero: true,
                    ticks: {
                        color: "#c4b5fd",
                        callback: function(valor) {
                            return Number(valor).toLocaleString("pt-BR", {
                                style: "currency",
                                currency: "BRL",
                                maximumFractionDigits: 0
                            });
                        }
                    },
                    grid: {
                        color: "rgba(255,255,255,0.06)"
                    }
                }
            }
        }
    });
}
