package com.microblink.blinkcard.image;

import androidx.annotation.Keep;
import com.microblink.blinkcard.geometry.Rectangle;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import com.microblink.blinkcard.secured.lIlIIllIll;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class ImageBuilder {
    static {
        lIlIIllIll.llIIlIlIIl();
    }

    public static Image buildImageFromJpegBytes(byte[] bArr, int i) {
        if (bArr == null) {
            throw new NullPointerException("Failed to create native image. Jpeg bytes null.");
        }
        long jBuildNativeImageFromJpegBytes = buildNativeImageFromJpegBytes(bArr, bArr.length, i);
        if (jBuildNativeImageFromJpegBytes != 0) {
            return buildImageFromNativeContext(jBuildNativeImageFromJpegBytes, true, bArr);
        }
        throw new RuntimeException("Failed to create native image. Please check log for details.");
    }

    @Keep
    public static Image buildImageFromNativeContext(long j, boolean z, Object obj) {
        Image image = new Image(j, z);
        image.lIIIIIllll = obj;
        return image;
    }

    public static InputImage buildInputImageFromByteBuffer(ByteBuffer byteBuffer, int i, int i2, int i3, Orientation orientation, Object obj) {
        if (byteBuffer == null) {
            throw new NullPointerException("Failed to create native image. ByteBuffer null.");
        }
        if (!byteBuffer.isDirect()) {
            throw new IllegalArgumentException("Buffer must be a direct buffer!");
        }
        if (byteBuffer.capacity() < i2 * i3) {
            throw new IllegalArgumentException("Buffer capacity is less than required for given image dimensions.");
        }
        if (i3 < i * 4) {
            throw new IllegalArgumentException("Row stride is less than required for given image width.");
        }
        long jBuildNativeInputImageFromByteBuffer = buildNativeInputImageFromByteBuffer(byteBuffer, i2, i3, i, orientation.intValue());
        if (jBuildNativeInputImageFromByteBuffer != 0) {
            return buildInputImageFromNativeContext(jBuildNativeInputImageFromByteBuffer, true, obj);
        }
        throw new RuntimeException("Failed to create native image. Please check log for details.");
    }

    public static InputImage buildInputImageFromCamera1NV21Frame(byte[] bArr, int i, int i2, Orientation orientation, Rectangle rectangle) {
        int bitsPerPixel = ((i * i2) * android.graphics.ImageFormat.getBitsPerPixel(17)) / 8;
        if (bArr.length != bitsPerPixel) {
            throw new IllegalArgumentException("Wrong size of imageBuffer! For image size " + i + "x" + i2 + ", the expected buffer size is " + Integer.toString(bitsPerPixel));
        }
        if (orientation == null || orientation == Orientation.ORIENTATION_UNKNOWN) {
            throw new IllegalArgumentException("Image orientation cannot be null nor unknown");
        }
        if (rectangle == null) {
            rectangle = Rectangle.getDefaultROI();
        }
        if (!rectangle.isRelative()) {
            throw new IllegalArgumentException("Scanning region must be given in relative coordinates, i.e. following must hold true: x + width <= 1.f && y + height <= 1.f");
        }
        long jBuildNativeInputImageFromCamera1Buffer = buildNativeInputImageFromCamera1Buffer(i, i2, bArr, orientation.intValue(), rectangle.getX(), rectangle.getY(), rectangle.getWidth(), rectangle.getHeight());
        if (jBuildNativeInputImageFromCamera1Buffer != 0) {
            return buildInputImageFromNativeContext(jBuildNativeInputImageFromCamera1Buffer, true, bArr);
        }
        throw new RuntimeException("Failed to create native image. Please check log for details.");
    }

    public static InputImage buildInputImageFromCamera2Image(android.media.Image image, Orientation orientation, Rectangle rectangle) {
        if (image.getFormat() != 35) {
            throw new IllegalArgumentException("Camera2 image must be in YUV_420_888 format. Other formats are not supported!");
        }
        if (orientation == null || orientation == Orientation.ORIENTATION_UNKNOWN) {
            throw new IllegalArgumentException("Image orientation cannot be null nor unknown");
        }
        Rectangle defaultROI = rectangle == null ? Rectangle.getDefaultROI() : rectangle;
        if (!defaultROI.isRelative()) {
            throw new IllegalArgumentException("Scanning region must be given in relative coordinates, i.e. following must hold true: x + width <= 1.f && y + height <= 1.f");
        }
        long jBuildNativeInputImageFromCamera2Image = buildNativeInputImageFromCamera2Image(image.getWidth(), image.getHeight(), orientation.intValue(), defaultROI.getX(), defaultROI.getY(), defaultROI.getWidth(), defaultROI.getHeight(), image.getPlanes()[0].getBuffer(), image.getPlanes()[0].getRowStride(), image.getPlanes()[0].getPixelStride(), image.getPlanes()[1].getBuffer(), image.getPlanes()[1].getRowStride(), image.getPlanes()[1].getPixelStride(), image.getPlanes()[2].getBuffer(), image.getPlanes()[2].getRowStride(), image.getPlanes()[2].getPixelStride());
        if (jBuildNativeInputImageFromCamera2Image != 0) {
            return buildInputImageFromNativeContext(jBuildNativeInputImageFromCamera2Image, true, image);
        }
        throw new RuntimeException("Failed to create native image. Please check log for details.");
    }

    public static InputImage buildInputImageFromImage(Image image) {
        long jBuildNativeInputImageFromImage = buildNativeInputImageFromImage(image.llIIlIIlll);
        if (jBuildNativeInputImageFromImage != 0) {
            return buildInputImageFromNativeContext(jBuildNativeInputImageFromImage, true, image);
        }
        throw new RuntimeException("Failed to create native image. Please check log for details.");
    }

    @Keep
    public static InputImage buildInputImageFromNativeContext(long j, boolean z, Object obj) {
        InputImage inputImage = new InputImage(j, z);
        inputImage.lIlIIIIlIl = obj;
        return inputImage;
    }

    private static native long buildNativeImageFromJpegBytes(byte[] bArr, int i, int i2);

    private static native long buildNativeInputImageFromByteBuffer(ByteBuffer byteBuffer, int i, int i2, int i3, int i4);

    private static native long buildNativeInputImageFromCamera1Buffer(int i, int i2, byte[] bArr, int i3, float f, float f2, float f3, float f4);

    private static native long buildNativeInputImageFromCamera2Image(int i, int i2, int i3, float f, float f2, float f3, float f4, ByteBuffer byteBuffer, int i4, int i5, ByteBuffer byteBuffer2, int i6, int i7, ByteBuffer byteBuffer3, int i8, int i9);

    private static native long buildNativeInputImageFromImage(long j);
}
