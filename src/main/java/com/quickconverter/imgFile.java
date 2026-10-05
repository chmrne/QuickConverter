package com.quickconverter;

import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import javax.imageio.ImageIO;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.graphics.image.LosslessFactory;
import org.apache.pdfbox.pdmodel.graphics.image.PDImageXObject;


public class imgFile {
    private String imgPath;
    private Boolean exists;


    public void setImgPath(String imgPath){
        this.imgPath = imgPath;
    }


    public String getImgPath(){
        return imgPath;
    }

    public Boolean checkImgExistance(){
        Path imgFile = Path.of(getImgPath());
        exists = Files.exists(imgFile);
        return exists;
    }

    public float[] calculateImageSize(PDPage page, PDImageXObject image) {

    float pageWidth = page.getMediaBox().getWidth();
    float pageHeight = page.getMediaBox().getHeight();

    float imageWidth = image.getWidth();
    float imageHeight = image.getHeight();

    float scale = Math.min(
        pageWidth / imageWidth,
        pageHeight / imageHeight
    );

    float scaledWidth = imageWidth * scale;
    float scaledHeight = imageHeight * scale;

    float x = (pageWidth - scaledWidth) / 2;
    float y = (pageHeight - scaledHeight) / 2;

    return new float[] {x, y, scaledWidth, scaledHeight};
    }

    public void convertToPdf(){
        try {
            BufferedImage image = ImageIO.read(new File(imgPath));
            PDDocument document = new PDDocument();
            PDPage page = new PDPage();
            document.addPage(page);
            PDImageXObject pdfImage = LosslessFactory.createFromImage(document, image);
            float[] size = calculateImageSize(page, pdfImage);

        try (PDPageContentStream contentStream =
                 new PDPageContentStream(document, page)) {

            contentStream.drawImage(
                pdfImage,
                size[0], // x
                size[1], // y
                size[2], // width
                size[3]  // height
            );
        }

            Scanner pdfname = new Scanner(System.in);
            System.out.println("enter your pdf file name : ");
            String pdfFileName = pdfname.next();
            System.out.println("Converting ...");
            document.save(pdfFileName +".pdf");
            document.close();

            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
