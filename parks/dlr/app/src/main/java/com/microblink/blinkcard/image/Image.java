package com.microblink.blinkcard.image;

import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public class Image implements Parcelable {
    public static final Parcelable.Creator<Image> CREATOR = new a();
    long a;
    private final boolean b;
    Object c;

    Image(long j, boolean z) {
        this.a = j;
        this.b = z;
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

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Image clone() {
        long j = this.a;
        if (j != 0) {
            return new Image(nativeClone(j), true);
        }
        throw new IllegalStateException("Cannot clone disposed image!");
    }

    public void b() {
        long j = this.a;
        if (j != 0 && this.b) {
            nativeDestruct(j);
        }
        this.a = 0L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected final void finalize() throws Throwable {
        super.finalize();
        b();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        long j = this.a;
        if (j == 0) {
            throw new IllegalStateException("Cannot use disposed image!");
        }
        byte[] bArrSerialize = serialize(j);
        parcel.writeInt(bArrSerialize.length);
        parcel.writeByteArray(bArrSerialize);
    }

    protected Image(Parcel parcel) {
        this.a = 0L;
        this.b = false;
        byte[] bArr = new byte[parcel.readInt()];
        parcel.readByteArray(bArr);
        this.a = deserialize(bArr);
        this.b = true;
    }
}
