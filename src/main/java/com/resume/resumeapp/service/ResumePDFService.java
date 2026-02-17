package com.resume.resumeapp.service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.List;

import org.springframework.stereotype.Service;

import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Rectangle;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.resume.resumeapp.entity.Education;
import com.resume.resumeapp.entity.Project;
import com.resume.resumeapp.entity.Skill;
import com.resume.resumeapp.entity.User;

@Service
public class ResumePDFService {

    public byte[] generateResumePDF(User user,
                                    List<Education> educationList,
                                    List<Project> projectList,
                                    List<Skill> skillList,
                                    int atsScore) {

        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {

            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, out);

            document.open();

            // ================= FONTS =================

            Font nameFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22);
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 11);

            // ================= MAIN TABLE =================

            PdfPTable mainTable = new PdfPTable(2);
            mainTable.setWidthPercentage(100);
            mainTable.setWidths(new float[]{2f, 5f});

            // ================= LEFT =================

            PdfPCell left = new PdfPCell();
            left.setBorder(Rectangle.NO_BORDER);
            left.setBackgroundColor(new Color(230, 230, 230));
            left.setPadding(15);
            left.setMinimumHeight(750);

            // CONTACT
            left.addElement(new Paragraph("CONTACT", titleFont));
            left.addElement(new Chunk("\n"));

            left.addElement(new Paragraph("Email:", normalFont));
            left.addElement(new Paragraph(user.getEmail(), normalFont));
            left.addElement(new Chunk("\n"));

            left.addElement(new Chunk("_________________\n"));

            // EDUCATION
            left.addElement(new Paragraph("\nEDUCATION", titleFont));
            left.addElement(new Chunk("\n"));

            for (Education e : educationList) {

                left.addElement(new Paragraph(e.getDegree(), normalFont));
                left.addElement(new Paragraph(e.getCollege(), normalFont));
                left.addElement(new Paragraph("Year: " + e.getYear(), normalFont));
                left.addElement(new Chunk("\n"));
            }

            left.addElement(new Chunk("_________________\n"));

            // SKILLS
            left.addElement(new Paragraph("\nSKILLS", titleFont));
            left.addElement(new Chunk("\n"));

            for (Skill s : skillList) {

                left.addElement(new Paragraph("• " + s.getName(), normalFont));
            }

            mainTable.addCell(left);

            // ================= RIGHT =================

            PdfPCell right = new PdfPCell();
            right.setBorder(Rectangle.NO_BORDER);
            right.setPadding(20);

            // NAME
            right.addElement(new Paragraph(user.getName(), nameFont));
            right.addElement(new Chunk("\n"));

            right.addElement(new Chunk("____________________________________\n"));

            // ABOUT
            right.addElement(new Paragraph("\nABOUT ME", titleFont));
            right.addElement(new Chunk("\n"));

            right.addElement(new Paragraph(
                    "Motivated Java developer looking for opportunities to grow.",
                    normalFont));

            right.addElement(new Chunk("\n"));
            right.addElement(new Chunk("____________________________________\n"));

            // PROJECTS
            right.addElement(new Paragraph("\nPROJECTS", titleFont));
            right.addElement(new Chunk("\n"));

            for (Project p : projectList) {

                right.addElement(new Paragraph(p.getTitle(), titleFont));
                right.addElement(new Paragraph(p.getDescription(), normalFont));

                if (p.getTechnologies() != null) {
                    right.addElement(new Paragraph(
                            "Tech: " + p.getTechnologies(),
                            normalFont));
                }

                right.addElement(new Chunk("\n"));
            }

            right.addElement(new Chunk("____________________________________\n"));

            // EXPERIENCE
            right.addElement(new Paragraph("\nWORK EXPERIENCE", titleFont));
            right.addElement(new Chunk("\n"));

            right.addElement(new Paragraph(
                    "Fresher - Open to Opportunities",
                    normalFont));

            right.addElement(new Chunk("\n"));

            // ATS
            /*right.addElement(new Paragraph(
                    "ATS Score: " + atsScore + "%",
                    titleFont));*/

            mainTable.addCell(right);

            document.add(mainTable);

            document.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return out.toByteArray();
    }
}
