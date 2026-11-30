package com.snap.camerakit.internal;

import android.os.Parcel;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class en3 implements et3 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public en3(int i, int i2, String str, byte[] bArr) {
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && en3.class == obj.getClass()) {
            en3 en3Var = (en3) obj;
            if (this.a.equals(en3Var.a) && Arrays.equals(this.b, en3Var.b) && this.c == en3Var.c && this.d == en3Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + c21.a(this.a, n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER, 31)) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "mdta: key=" + this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeByteArray(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
    }
}
