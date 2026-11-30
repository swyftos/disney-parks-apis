package com.snap.camerakit.internal;

import android.os.Parcel;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class z4 extends cs2 {
    public final String b;
    public final String c;
    public final int d;
    public final byte[] e;

    public z4(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && z4.class == obj.getClass()) {
            z4 z4Var = (z4) obj;
            if (this.d == z4Var.d && up3.p(this.b, z4Var.b) && up3.p(this.c, z4Var.c) && Arrays.equals(this.e, z4Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = (this.d + n36.SEND_CHANNEL_VERIFICATION_CODE_ATTEMPT_FIELD_NUMBER) * 31;
        String str = this.b;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.c;
        return Arrays.hashCode(this.e) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @Override // com.snap.camerakit.internal.et3
    public final void k0(hf5 hf5Var) {
        byte[] bArr = this.e;
        int i = this.d;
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

    @Override // com.snap.camerakit.internal.cs2
    public final String toString() {
        return this.a + ": mimeType=" + this.b + ", description=" + this.c;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeString(this.c);
        parcel.writeInt(this.d);
        parcel.writeByteArray(this.e);
    }
}
