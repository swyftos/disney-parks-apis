package com.snap.camerakit.internal;

import android.os.Parcel;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class qf4 implements et3 {
    public final int a;
    public final String b;
    public final String c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final byte[] h;

    public qf4(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = i2;
        this.e = i3;
        this.f = i4;
        this.g = i5;
        this.h = bArr;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qf4.class == obj.getClass()) {
            qf4 qf4Var = (qf4) obj;
            if (this.a == qf4Var.a && this.b.equals(qf4Var.b) && this.c.equals(qf4Var.c) && this.d == qf4Var.d && this.e == qf4Var.e && this.f == qf4Var.f && this.g == qf4Var.g && Arrays.equals(this.h, qf4Var.h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.h) + ((((((((c21.a(this.c, c21.a(this.b, (this.a + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31, 31), 31) + this.d) * 31) + this.e) * 31) + this.f) * 31) + this.g) * 31);
    }

    @Override // com.snap.camerakit.internal.et3
    public final void k0(hf5 hf5Var) {
        byte[] bArr = this.h;
        int i = this.a;
        if (hf5Var.i != null) {
            Integer numValueOf = Integer.valueOf(i);
            int i2 = up3.a;
            if (!numValueOf.equals(3) && up3.p(hf5Var.j, 3)) {
                return;
            }
        }
        hf5Var.i = (byte[]) bArr.clone();
        hf5Var.j = Integer.valueOf(i);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.b + ", description=" + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeInt(this.e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.g);
        parcel.writeByteArray(this.h);
    }
}
