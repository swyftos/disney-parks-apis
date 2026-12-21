package com.microblink.blinkcard.image;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import com.microblink.blinkcard.hardware.orientation.Orientation;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class Image implements Parcelable {
    public static final Parcelable.Creator<Image> CREATOR = new llIIlIlIIl();
    private final boolean IIlIIIllIl;
    private Integer IlIllIlIIl;
    private ByteBuffer IllIIIIllI;
    private String IllIIIllII;
    Object lIIIIIllll;
    private Integer lIlIIIIlIl;
    private Orientation llIIIlllll;
    long llIIlIIlll;
    private Integer llIIlIlIIl;

    Image(long j, boolean z) {
        this.llIIlIIlll = j;
        this.IIlIIIllIl = z;
    }

    private static native long deserialize(byte[] bArr);

    private static native long nativeClone(long j);

    private static native boolean nativeCopyPixelsToBitmap(long j, Bitmap bitmap);

    private static native void nativeDestruct(long j);

    private static native int nativeGetHeight(long j);

    private static native String nativeGetImageName(long j);

    private static native int nativeGetImageOrientation(long j);

    private static native ByteBuffer nativeGetPixelBuffer(long j);

    private static native int nativeGetRowStride(long j);

    private static native int nativeGetWidth(long j);

    private static native void nativeSetImageOrientation(long j, int i);

    private static native byte[] serialize(long j);

    public Bitmap convertToBitmap() {
        if (this.llIIlIIlll == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(getRawWidth(), getRawHeight(), Bitmap.Config.ARGB_8888);
        if (nativeCopyPixelsToBitmap(this.llIIlIIlll, bitmapCreateBitmap)) {
            return bitmapCreateBitmap;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void dispose() {
        long j = this.llIIlIIlll;
        if (j != 0 && this.IIlIIIllIl) {
            nativeDestruct(j);
        }
        this.llIIlIIlll = 0L;
    }

    protected final void finalize() throws Throwable {
        super.finalize();
        dispose();
    }

    public ByteBuffer getBuffer() {
        long j = this.llIIlIIlll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.IllIIIIllI == null) {
            this.IllIIIIllI = nativeGetPixelBuffer(j);
        }
        return this.IllIIIIllI;
    }

    public int getHeight() {
        return getImageOrientation().isHorizontal() ? getRawHeight() : getRawWidth();
    }

    public ImageFormat getImageFormat() {
        return ImageFormat.BGRA_8888;
    }

    @Deprecated
    public String getImageName() {
        long j = this.llIIlIIlll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.IllIIIllII == null) {
            this.IllIIIllII = nativeGetImageName(j);
        }
        return this.IllIIIllII;
    }

    public Orientation getImageOrientation() {
        long j = this.llIIlIIlll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.llIIIlllll == null) {
            this.llIIIlllll = Orientation.fromInt(nativeGetImageOrientation(j));
        }
        return this.llIIIlllll;
    }

    public int getPixelStride() {
        if (this.llIIlIIlll != 0) {
            return 1;
        }
        throw new IllegalStateException("Cannot use disposed image!");
    }

    public int getRawHeight() {
        long j = this.llIIlIIlll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.IlIllIlIIl == null) {
            this.IlIllIlIIl = Integer.valueOf(nativeGetHeight(j));
        }
        return this.IlIllIlIIl.intValue();
    }

    public int getRawWidth() {
        long j = this.llIIlIIlll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.llIIlIlIIl == null) {
            this.llIIlIlIIl = Integer.valueOf(nativeGetWidth(j));
        }
        return this.llIIlIlIIl.intValue();
    }

    public int getRowStride() {
        long j = this.llIIlIIlll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        if (this.lIlIIIIlIl == null) {
            this.lIlIIIIlIl = Integer.valueOf(nativeGetRowStride(j));
        }
        return this.lIlIIIIlIl.intValue();
    }

    public int getWidth() {
        return getImageOrientation().isHorizontal() ? getRawWidth() : getRawHeight();
    }

    public boolean isDisposed() {
        return this.llIIlIIlll == 0;
    }

    public void setImageOrientation(Orientation orientation) {
        long j = this.llIIlIIlll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        this.llIIIlllll = orientation;
        nativeSetImageOrientation(j, orientation.intValue());
    }

    public InputImage toInputImage() {
        return ImageBuilder.buildInputImageFromImage(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        long j = this.llIIlIIlll;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        byte[] bArrSerialize = serialize(j);
        parcel.writeInt(bArrSerialize.length);
        parcel.writeByteArray(bArrSerialize);
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Image m1023clone() {
        long j = this.llIIlIIlll;
        if (j != 0) {
            return new Image(nativeClone(j), true);
        }
        throw new IllegalStateException("Cannot clone disposed image!");
    }

    protected Image(Parcel parcel) {
        this.llIIlIIlll = 0L;
        this.IIlIIIllIl = false;
        byte[] bArr = new byte[parcel.readInt()];
        parcel.readByteArray(bArr);
        this.llIIlIIlll = deserialize(bArr);
        this.IIlIIIllIl = true;
    }
}
