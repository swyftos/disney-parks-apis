package com.snap.camerakit.internal;

import android.os.Parcel;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ef2 implements fx1 {
    public final byte[] a;
    public final byte[] b;

    public ef2(byte[] bArr) {
        vc0.j(bArr, "key");
        this.a = bArr;
        this.b = null;
    }

    @Override // com.snap.camerakit.internal.fx1
    public final byte[] a(byte[] bArr) {
        byte[] bArr2 = this.b;
        if (bArr2 == null) {
            int i = bh4.a;
            return bh4.a(this.a, bArr);
        }
        int i2 = bh4.a;
        byte[] bArr3 = this.a;
        vc0.j(bArr3, "key");
        if (bArr.length > 12) {
            return bh4.b(bArr3, bArr2, bArr);
        }
        throw new IllegalStateException("Input is not sufficiently long!");
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        vc0.j(parcel, "dest");
        parcel.writeInt(this.a.length);
        parcel.writeByteArray(this.a);
        byte[] bArr = this.b;
        if (bArr == null) {
            parcel.writeInt(-1);
        } else {
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(this.b);
        }
    }
}
