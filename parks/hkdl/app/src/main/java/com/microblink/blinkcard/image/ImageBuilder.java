package com.microblink.blinkcard.image;

import androidx.annotation.Keep;
import com.microblink.blinkcard.geometry.Rectangle;
import java.nio.ByteBuffer;
import xg0.k3;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public class ImageBuilder {
    static {
        k3.b();
    }

    public static InputImage a(android.media.Image image, gg0.a aVar, Rectangle rectangle) {
        if (image.getFormat() != 35) {
            throw new IllegalArgumentException("Camera2 image must be in YUV_420_888 format. Other formats are not supported!");
        }
        if (aVar == null || aVar == gg0.a.ORIENTATION_UNKNOWN) {
            throw new IllegalArgumentException("Image orientation cannot be null nor unknown");
        }
        Rectangle rectangleB = rectangle == null ? Rectangle.b() : rectangle;
        if (!rectangleB.h()) {
            throw new IllegalArgumentException("Scanning region must be given in relative coordinates, i.e. following must hold true: x + width <= 1.f && y + height <= 1.f");
        }
        long jBuildNativeInputImageFromCamera2Image = buildNativeInputImageFromCamera2Image(image.getWidth(), image.getHeight(), aVar.intValue(), rectangleB.e(), rectangleB.g(), rectangleB.d(), rectangleB.c(), image.getPlanes()[0].getBuffer(), image.getPlanes()[0].getRowStride(), image.getPlanes()[0].getPixelStride(), image.getPlanes()[1].getBuffer(), image.getPlanes()[1].getRowStride(), image.getPlanes()[1].getPixelStride(), image.getPlanes()[2].getBuffer(), image.getPlanes()[2].getRowStride(), image.getPlanes()[2].getPixelStride());
        if (jBuildNativeInputImageFromCamera2Image != 0) {
            return buildInputImageFromNativeContext(jBuildNativeInputImageFromCamera2Image, true, image);
        }
        throw new RuntimeException("Failed to create native image. Please check log for details.");
    }

    @Keep
    public static Image buildImageFromNativeContext(long j, boolean z, Object obj) {
        Image image = new Image(j, z);
        image.c = obj;
        return image;
    }

    @Keep
    public static InputImage buildInputImageFromNativeContext(long j, boolean z, Object obj) {
        InputImage inputImage = new InputImage(j, z);
        inputImage.c = obj;
        return inputImage;
    }

    private static native long buildNativeInputImageFromCamera2Image(int i, int i2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9);
}
