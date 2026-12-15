package _1_Creational._5_Prototype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

abstract class DocumentTemplate {
    private String title;
    private String content;
    private final List<String> tags;

    public DocumentTemplate() {
        tags = new ArrayList<>();
    }

    public DocumentTemplate(DocumentTemplate documentTemplate) {
        this.title = documentTemplate.title;
        this.content = documentTemplate.content;
        this.tags = new ArrayList<>(documentTemplate.tags);
    }

    public abstract DocumentTemplate clone();

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public List<String> getTags() {
        return Collections.unmodifiableList(tags);
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void addTag(String tag) {
        this.tags.add(tag);
    }

    @Override
    public String toString() {
        return "DocumentTemplate{" + "title='" + title + '\'' + ", content='" + content + '\'' + ", tags=" + tags + '}';
    }
}

class PDFDocument extends DocumentTemplate {
    private String type;

    public PDFDocument() {
    }

    public PDFDocument(PDFDocument pdfDocument) {
        super(pdfDocument);
        this.type = pdfDocument.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    @Override
    public DocumentTemplate clone() {
        return new PDFDocument(this);
    }

    @Override
    public String toString() {
        return "PDFDocument{" + "type='" + type + '\'' + ", title='" + getTitle() + '\'' + ", content='" + getContent() + '\'' + ", tags=" + getTags() + '}';
    }
}

public class Main {
    static void main() {
        PDFDocument pdfDocument = new PDFDocument();
        pdfDocument.setTitle("PDF Document");
        pdfDocument.setContent("This is a PDF Document");
        pdfDocument.addTag("pdf");
        pdfDocument.setType("PDF");
        IO.println(pdfDocument);

        PDFDocument pdfDocument2 = (PDFDocument) pdfDocument.clone();
        pdfDocument2.addTag("cloned-pdf");
        IO.println(pdfDocument2);
    }
}