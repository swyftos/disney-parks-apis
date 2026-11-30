package com.microblink.blinkcard.image.highres;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
class JpegHighResImageWrapper implements HighResImageWrapper {
    public static final Parcelable.Creator<JpegHighResImageWrapper> CREATOR = new a();
    private byte[] a;
    private final int b;
    private boolean c;

    public class a implements Parcelable.Creator<JpegHighResImageWrapper> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public JpegHighResImageWrapper createFromParcel(Parcel parcel) {
            byte[] bArr = new byte[parcel.readInt()];
            parcel.readByteArray(bArr);
            return new JpegHighResImageWrapper(bArr, parcel.readInt(), 0);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public JpegHighResImageWrapper[] newArray(int i) {
            return new JpegHighResImageWrapper[i];
        }
    }

    /* synthetic */ JpegHighResImageWrapper(byte[] bArr, int i, int i2) {
        this(bArr, i);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.c) {
            return;
        }
        parcel.writeInt(this.a.length);
        parcel.writeByteArray(this.a);
        parcel.writeInt(this.b);
    }

    JpegHighResImageWrapper(byte[] bArr, gg0.a aVar) {
        this(bArr, aVar.intValue());
    }

    private JpegHighResImageWrapper(byte[] bArr, int i) {
        this.c = false;
        this.a = bArr;
        this.b = i;
    }
}
