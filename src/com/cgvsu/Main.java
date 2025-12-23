package com.cgvsu;

import com.cgvsu.model.Model;
import com.cgvsu.objreader.ObjReader;
import com.cgvsu.objwriter.ObjWriter;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {

    public static void main(String[] args)  throws IOException{

        String inputFilePath = "/Users/nastya/Documents/WrapBody.obj";
        Path fileName = Path.of(inputFilePath);
        String fileContent = Files.readString(fileName);

        System.out.println("Loading model...");
        Model model = ObjReader.read(fileContent);

        System.out.println("Before transformation:");
        printModelStats(model);

        String outputFilePath = "/Users/nastya/Documents/WrapBody.obj";
        System.out.println("\nSaving transformed model to: " + outputFilePath);
        ObjWriter.write(model, outputFilePath);

        System.out.println("\nAfter transformation:");
        printModelStats(model);
    }

    private static void printModelStats(Model model) {
        System.out.println("Vertices: " + model.vertices.size());
        System.out.println("Texture vertices: " + model.textureVertices.size());
        System.out.println("Normals: " + model.normals.size());
        System.out.println("Polygons: " + model.polygons.size());
    }
}