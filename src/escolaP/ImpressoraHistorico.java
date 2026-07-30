package escolaP;

import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;

public class ImpressoraHistorico {

    public static void gerarEAbrirHistorico(Aluno aluno, ArrayList<Matricula> matriculasDoAluno) {
        if (aluno == null || matriculasDoAluno == null || matriculasDoAluno.isEmpty()) {
            System.err.println("Erro: Aluno não encontrado ou sem histórico de matrículas.");
            return;
        }

        String nomeArquivo = "Historico_" + aluno.getMatriculaAluno() + ".pdf";
        Document documento = new Document();

        try {
            PdfWriter.getInstance(documento, new FileOutputStream(nomeArquivo));
            documento.open();

            // Fontes
            Font fonteTitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Font fonteSubtitulo = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12);
            Font fonteTexto = FontFactory.getFont(FontFactory.HELVETICA, 10);
            Font fonteCabecalho = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10);

            // 1. Cabeçalho
            Paragraph titulo = new Paragraph("HISTÓRICO ESCOLAR ACADÊMICO", fonteTitulo);
            titulo.setAlignment(Element.ALIGN_CENTER);
            documento.add(titulo);

            Paragraph espaco = new Paragraph(" ");
            documento.add(espaco);

            // 2. Dados do Aluno
            documento.add(new Paragraph("Nome do Aluno: " + aluno.getNome(), fonteSubtitulo));
            documento.add(new Paragraph("CPF: " + aluno.getCpf() + " | Matrícula Geral: " + aluno.getMatriculaAluno(), fonteTexto));
            documento.add(new Paragraph("E-mail: " + aluno.getEmail(), fonteTexto));

            documento.add(espaco);

            // 3. Tabela com todas as turmas/cursos do histórico
            PdfPTable tabela = new PdfPTable(5); // 5 colunas
            tabela.setWidthPercentage(100);

            // Cabeçalhos
            adicionarCelulasCabecalho(tabela, "Curso / Turma", fonteCabecalho);
            adicionarCelulasCabecalho(tabela, "Nota Final", fonteCabecalho);
            adicionarCelulasCabecalho(tabela, "Faltas", fonteCabecalho);
            adicionarCelulasCabecalho(tabela, "Frequência", fonteCabecalho);
            adicionarCelulasCabecalho(tabela, "Situação", fonteCabecalho);

            // Preenche cada linha correspondente a uma matrícula do aluno
            for (Matricula m : matriculasDoAluno) {
                String cursoTurma = m.getTurma().getCurso().getNomeCurso() + " (" + m.getTurma().getIdentificador() + ")";
                
                tabela.addCell(new Phrase(cursoTurma, fonteTexto));
                tabela.addCell(new Phrase(String.format("%.2f", m.getNotaFinal()), fonteTexto));
                tabela.addCell(new Phrase(String.valueOf(m.getTotalFaltas()), fonteTexto));
                tabela.addCell(new Phrase(String.format("%.2f%%", m.calcularPorcentagemPresenca()), fonteTexto));
                tabela.addCell(new Phrase(m.obterSituacaoAluno(), fonteTexto));
            }

            documento.add(tabela);

            documento.add(espaco);
            Paragraph rodape = new Paragraph("Documento oficial emitido pelo Sistema Escolar.", fonteTexto);
            rodape.setAlignment(Element.ALIGN_CENTER);
            documento.add(rodape);

            documento.close();
            System.out.println("Histórico em PDF gerado com sucesso: " + nomeArquivo);

            // Abre o PDF na tela
            abrirPdfNoSistema(nomeArquivo);

        } catch (DocumentException | IOException e) {
            System.err.println("Erro ao gerar PDF do histórico: " + e.getMessage());
        }
    }

    private static void adicionarCelulasCabecalho(PdfPTable tabela, String texto, Font fonte) {
        PdfPCell celula = new PdfPCell(new Phrase(texto, fonte));
        celula.setHorizontalAlignment(Element.ALIGN_CENTER);
        tabela.addCell(celula);
    }

    private static void abrirPdfNoSistema(String caminhoArquivo) {
        try {
            File pdf = new File(caminhoArquivo);
            if (pdf.exists() && Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(pdf);
            }
        } catch (Exception e) {
            System.err.println("Erro ao abrir o PDF: " + e.getMessage());
        }
    }
}