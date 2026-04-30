async function gerarPdfFrontend() {
    try {
        const start = performance.now();

        const response = await fetch("/alunos/json");

        if (!response.ok) {
            throw new Error("Erro ao buscar alunos");
        }

        const alunos = await response.json();

        const { jsPDF } = window.jspdf;
        const doc = new jsPDF();

        doc.setFontSize(16);
        doc.text("Lista de Alunos (Frontend)", 14, 15);

        const headers = [['ID', 'Nome', 'Email', 'Curso', 'Projetos']];

        const data = alunos.map(p => [
            p.id,
            p.nome,
            p.email,
            p.curso ? p.curso.nome : "Sem curso",
            p.projetos && p.projetos.length > 0
                ? p.projetos.map(f => f.nome).join(", ")
                : "Nenhum"
        ]);

        doc.autoTable({
            head: headers,
            body: data,
            startY: 25,
            styles: { fontSize: 9 },
            headStyles: { fillColor: [0, 123, 255] }
        });

        doc.save("alunos-frontend.pdf");

        const end = performance.now();
        alert(`PDF gerado no navegador em ${(end - start).toFixed(2)} ms`);

    } catch (error) {
        console.error("Erro ao gerar PDF do frontend:", error);
        alert("Erro ao gerar PDF. Veja o console.");
    }
}


async function baixarPdfBackend() {
    const inicio = performance.now();

    const response = await fetch('/alunos/pdf');

    const tempoGerado = response.headers.get('X-Tempo-Geracao');

    const blob = await response.blob();
    const url = URL.createObjectURL(blob);

    const link = document.createElement('a');
    link.href = url;
    link.download = 'alunos.pdf';

    document.body.appendChild(link);
    link.click();
    document.body.removeChild(link);

    const fim = performance.now();
    const duracaoBackend = (fim - inicio).toFixed(2);

    alert(`PDF gerado em ${duracaoBackend}ms`);
}