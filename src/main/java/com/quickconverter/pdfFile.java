package com.quickconverter;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import javax.imageio.ImageIO;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.rendering.PDFRenderer;
public class pdfFile {
    private String pdfPath;
    private boolean exists;
    private int pages;



    public void setPdfPath(String pdfPath) {
        this.pdfPath = pdfPath;
    }



    public String getPdfPath() {
        return pdfPath;
    }



    public boolean checkPdfExistance(){
        Path pdfPath = Path.of(getPdfPath());
        exists = Files.exists(pdfPath);
        return exists;
    }




    public int numberOfPages(){
        try {
            PDDocument document = Loader.loadPDF(new File(pdfPath));
            pages = document.getNumberOfPages();
        } catch (IOException e) {
            System.out.println("Could not open PDF.");
        }
    return pages;
    }



    public void convertToImg(){
        try {
            PDDocument document = Loader.loadPDF(new File(pdfPath));
            PDFRenderer renderer = new PDFRenderer(document);
            BufferedImage[] image = new BufferedImage[pages];
            String[] imgName = new String[pages];
            Scanner scanImgName = new Scanner(System.in);
            for (int i =0; i<pages; i++){
                image[i] = renderer.renderImage(i);
                System.out.println("name your image file : ");
                imgName[i] = scanImgName.next();
                ImageIO.write(image[i], "jpg", new File(imgName[i] + ".jpg"));
            }
            
        } catch (IOException e) {
            System.out.println("Could not open PDF.");
        }
    }
}
