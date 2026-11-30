package com.snap.camerakit.internal;

import android.os.Parcel;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class zs5 extends cs2 {
    public final String b;
    public final String c;

    public zs5(String str, String str2, String str3) {
        super(str);
        this.b = str2;
        this.c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zs5.class == obj.getClass()) {
            zs5 zs5Var = (zs5) obj;
            if (this.a.equals(zs5Var.a) && up3.p(this.b, zs5Var.b) && up3.p(this.c, zs5Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iA = c21.a(this.a, n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER, 31);
        String str = this.b;
        int iHashCode = (iA + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.snap.camerakit.internal.cs2
    public final String toString() {
        return this.a + ": url=" + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
        parcel.writeString(this.b);
        parcel.writeString(this.c);
    }
}
