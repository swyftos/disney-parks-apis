package com.snap.camerakit.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class sv1 implements Comparator, Parcelable {
    public final rv1[] a;
    public int b;
    public final String c;

    public sv1(String str, boolean z, rv1... rv1VarArr) {
        this.c = str;
        rv1VarArr = z ? (rv1[]) rv1VarArr.clone() : rv1VarArr;
        this.a = rv1VarArr;
        int length = rv1VarArr.length;
        Arrays.sort(rv1VarArr, this);
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        rv1 rv1Var = (rv1) obj;
        rv1 rv1Var2 = (rv1) obj2;
        UUID uuid = zu4.a;
        if (uuid.equals(rv1Var.b)) {
            return uuid.equals(rv1Var2.b) ? 0 : 1;
        }
        return rv1Var.b.compareTo(rv1Var2.b);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && sv1.class == obj.getClass()) {
            sv1 sv1Var = (sv1) obj;
            if (up3.p(this.c, sv1Var.c) && Arrays.equals(this.a, sv1Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (this.b == 0) {
            String str = this.c;
            this.b = ((str == null ? 0 : str.hashCode()) * 31) + Arrays.hashCode(this.a);
        }
        return this.b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.c);
        parcel.writeTypedArray(this.a, 0);
    }
}
