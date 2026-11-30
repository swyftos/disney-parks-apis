package com.microblink.blinkcard.image;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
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

    private static native void nativeDestruct(long j);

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
