package com.cgvsu.objwriter;

import com.cgvsu.model.Model;
import com.cgvsu.model.Polygon;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class ObjWriter {
    public static void write(Model model, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (var vertex : model.getVertices()) {
                writer.write(String.format("v %.6f %.6f %.6f",
                        vertex.getX(), vertex.getY(), vertex.getZ()));
                writer.newLine();
            }
            if (model.getTextureVertices() != null && !model.getTextureVertices().isEmpty()) {
                for (var texVertex : model.getTextureVertices()) {
                    writer.write(String.format("vt %.6f %.6f",
                            texVertex.getX(), texVertex.getY()));
                    writer.newLine();
                }
            }
            if (model.getNormals() != null && !model.getNormals().isEmpty()) {
                for (var normal : model.getNormals()) {
                    writer.write(String.format("vn %.6f %.6f %.6f",
                            normal.getX(), normal.getY(), normal.getZ()));
                    writer.newLine();
                }
            }
            for (Polygon polygon : model.getPolygons()) {
                writer.write(faceToString(polygon));
                writer.newLine();
            }
        }
    }

    static String faceToString(Polygon polygon) {
        StringBuilder sb = new StringBuilder("f");
        ArrayList<Integer> vertexIndices = polygon.getVertexIndices();
        ArrayList<Integer> textureIndices = polygon.getTextureVertexIndices();
        ArrayList<Integer> normalIndices = polygon.getNormalIndices();

        boolean hasTexture = textureIndices != null && !textureIndices.isEmpty();
        boolean hasNormals = normalIndices != null && !normalIndices.isEmpty();

        for (int i = 0; i < vertexIndices.size(); i++) {
            sb.append(" ");
            sb.append(vertexIndices.get(i) + 1);

            if (hasTexture || hasNormals) {
                sb.append("/");

                if (hasTexture) {
                    sb.append(textureIndices.get(i) + 1);
                }

                if (hasNormals) {
                    if (!hasTexture) {
                        sb.append("/");
                    } else {
                        sb.append("/");
                    }
                    sb.append(normalIndices.get(i) + 1);
                }
            }
        }
        return sb.toString();
    }
}