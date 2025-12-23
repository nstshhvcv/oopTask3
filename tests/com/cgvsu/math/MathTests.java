package com.cgvsu.math;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class MathTests {
    private static final float EPS = 1e-7f;

    // Vector2f
    @Test
    public void testV2Add() {
        Vector2f v1 = new Vector2f(1, 2);
        Vector2f v2 = new Vector2f(3, 4);
        Vector2f r = v1.add(v2);
        Assertions.assertEquals(4, r.x, EPS);
        Assertions.assertEquals(6, r.y, EPS);
    }

    @Test
    public void testV2Length() {
        Vector2f v = new Vector2f(3, 4);
        Assertions.assertEquals(5, v.length(), EPS);
    }

    @Test
    public void testV2Normalized() {
        Vector2f v = new Vector2f(3, 4);
        Vector2f n = v.normalized();
        Assertions.assertEquals(0.6, n.x, EPS);
        Assertions.assertEquals(0.8, n.y, EPS);
    }

    // Vector3f
    @Test
    public void testV3Add() {
        Vector3f v1 = new Vector3f(1, 2, 3);
        Vector3f v2 = new Vector3f(4, 5, 6);
        Vector3f r = v1.add(v2);
        Assertions.assertEquals(5, r.x, EPS);
        Assertions.assertEquals(7, r.y, EPS);
        Assertions.assertEquals(9, r.z, EPS);
    }

    @Test
    public void testV3Cross() {
        Vector3f v1 = new Vector3f(1, 0, 0);
        Vector3f v2 = new Vector3f(0, 1, 0);
        Vector3f r = v1.cross(v2);
        Assertions.assertEquals(0, r.x, EPS);
        Assertions.assertEquals(0, r.y, EPS);
        Assertions.assertEquals(1, r.z, EPS);
    }

    // Vector4f
    @Test
    public void testV4Add() {
        Vector4f v1 = new Vector4f(1, 2, 3, 4);
        Vector4f v2 = new Vector4f(5, 6, 7, 8);
        Vector4f r = v1.add(v2);
        Assertions.assertEquals(6, r.x, EPS);
        Assertions.assertEquals(8, r.y, EPS);
        Assertions.assertEquals(10, r.z, EPS);
        Assertions.assertEquals(12, r.w, EPS);
    }

    @Test
    public void testV4Length() {
        Vector4f v = new Vector4f(1, 2, 2, 1);
        Assertions.assertEquals(Math.sqrt(10), v.length(), EPS);
    }

    // Matrix4x4
    @Test
    public void testMatrixIdentity() {
        Matrix4x4 m = Matrix4x4.identity();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                float expected = (i == j) ? 1 : 0;
                Assertions.assertEquals(expected, m.get(i, j), EPS);
            }
        }
    }

    @Test
    public void testMatrixMultiply() {
        Matrix4x4 m1 = new Matrix4x4(
                1, 2, 3, 4,
                5, 6, 7, 8,
                9, 10, 11, 12,
                13, 14, 15, 16
        );
        Matrix4x4 m2 = Matrix4x4.identity();
        Matrix4x4 r = m1.multiply(m2);
        Assertions.assertTrue(m1.equals(r));
    }

    @Test
    public void testMatrixVectorMultiply() {
        Matrix4x4 m = Matrix4x4.identity();
        Vector4f v = new Vector4f(1, 2, 3, 4);
        Vector4f r = m.multiply(v);
        Assertions.assertEquals(1, r.x, EPS);
        Assertions.assertEquals(2, r.y, EPS);
        Assertions.assertEquals(3, r.z, EPS);
        Assertions.assertEquals(4, r.w, EPS);
    }

    @Test
    public void testMatrixTranspose() {
        Matrix4x4 m = new Matrix4x4(
                1, 2, 3, 4,
                5, 6, 7, 8,
                9, 10, 11, 12,
                13, 14, 15, 16
        );
        Matrix4x4 t = m.transpose();
        Assertions.assertEquals(1, t.get(0, 0), EPS);
        Assertions.assertEquals(5, t.get(0, 1), EPS);
        Assertions.assertEquals(2, t.get(1, 0), EPS);
        Assertions.assertEquals(6, t.get(1, 1), EPS);
    }
}
