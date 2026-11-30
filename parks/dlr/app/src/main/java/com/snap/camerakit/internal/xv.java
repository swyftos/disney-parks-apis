package com.snap.camerakit.internal;

import android.os.Parcel;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class xv extends cs2 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final cs2[] g;

    public xv(String str, int i, int i2, long j, long j2, cs2[] cs2VarArr) {
        super("CHAP");
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.g = cs2VarArr;
    }

    @Override // com.snap.camerakit.internal.cs2, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && xv.class == obj.getClass()) {
            xv xvVar = (xv) obj;
            if (this.c == xvVar.c && this.d == xvVar.d && this.e == xvVar.e && this.f == xvVar.f && up3.p(this.b, xvVar.b) && Arrays.equals(this.g, xvVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (((((((this.c + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31;
        String str = this.b;
        return i + (str != null ? str.hashCode() : 0);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeLong(this.e);
        parcel.writeLong(this.f);
        parcel.writeInt(this.g.length);
        for (cs2 cs2Var : this.g) {
            parcel.writeParcelable(cs2Var, 0);
        }
    }
}
