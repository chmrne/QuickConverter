package com.quickconverter;
import java.util.Scanner;
public class Main {
    public static void convertPdfToImg(String pdfPath){

        //getting an object from the pdfFile class
        pdfFile pdf = new pdfFile();


        //setting the path by the user
        pdf.setPdfPath(pdfPath);
        //checking if the pdf exists
        System.out.println(pdf.checkPdfExistance());
        //getting the number of pages
        System.out.println(pdf.numberOfPages());
        //convert to Image
        if (pdf.checkPdfExistance() == true){
            if (pdf.numberOfPages()>1){
                System.out.println("Your file contains more than one page you need to name each new image's file name");
                pdf.convertToImg();
            }
            if(pdf.numberOfPages()==1){
                System.out.println("your file contains only one page name your image file : ");
                pdf.convertToImg();
            }
    
        }else{
            System.out.println("there is no file to convert");
        }
    }


    public static void convertImgToPdf(){
        Scanner scanImg = new Scanner(System.in);
        System.out.println("Write the img file's path : ");
        String imgfile = scanImg.next();

        imgFile img = new imgFile();
        img.setImgPath(imgfile);
        System.out.println(img.checkImgExistance());

        if (img.checkImgExistance() == true){
            img.convertToPdf();
        }else{
            System.out.println("CAN't Bro");
        }

    }





    public static void main(String[] args) {
        System.out.println("====================================================");
        System.out.println("Welcome to Quick Converter v 0.1 ");
        System.out.println("====================================================");

        String pdffile;

        if (args.length>0){
            pdffile = args[0];
            System.out.println("Received " + pdffile);
            convertPdfToImg(pdffile);
            return;
        }else{
            //Variables 
            Scanner scanCmd = new Scanner(System.in);
            int command;
        


            System.out.println("How Can We Serve You : ");
            System.out.println("==>Press 1 if you want to convert a pdf file to image");
            System.out.println("==>press 2 if you want to convert an image file to pdf");
            System.out.println("==>press 3 to exit the Software");
            System.out.println(">>Enter Your Command : ");
            command = scanCmd.nextInt();

        
            if (command == 1 ){
                Scanner scanpdf = new Scanner(System.in);
                System.out.println("Write the pdf file's path : ");
                pdffile = scanpdf.next();
                convertPdfToImg(pdffile);
                return;
            }
            if (command == 2){
                convertImgToPdf();
                return;
            }
            if (command == 3){
                System.out.println("GoodBye");
                return;
            }
            if (command != 1 && command != 2 && command != 3){
                System.out.println("there is no command like this");
            }

        }

    }   
}
