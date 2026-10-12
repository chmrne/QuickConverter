package com.quickconverter;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import javax.imageio.ImageIO;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
public class pdfFile {
    private String pdfPath;
    private boolean exists;
    private int pages;

//setter and getter for the pdfPath

    public void setPdfPath(String pdfPath) {
        this.pdfPath = pdfPath;
    }
    public String getPdfPath() {
        return pdfPath;
    }


//checking if the pdf exists method
    public boolean checkPdfExistance(){
        Path pdfPath = Path.of(getPdfPath());
        exists = Files.exists(pdfPath);
        return exists;
    }
//getting the number of pages method
    public int numberOfPages(){
        try {
            PDDocument document = Loader.loadPDF(new File(pdfPath));
            pages = document.getNumberOfPages();
        } catch (IOException e) {
            System.out.println("Could not open PDF.");
        }
    return pages;
    }


//convert to image method
    public void convertToImg(){
        try {
            PDDocument document = Loader.loadPDF(new File(pdfPath));
            PDFRenderer renderer = new PDFRenderer(document);
            BufferedImage[] image = new BufferedImage[pages];
            for (int i =0; i<pages; i++){
                image[i] = renderer.renderImage(i);
                System.out.println("Converting ... ");
                ImageIO.write(image[i], "jpg", new File("P"+ i + ".jpg"));
            }
            
        } catch (IOException e) {
            System.out.println("Could not open PDF.");
        }
    }
}
