package com.snap.camerakit.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class za5 implements Parcelable {
    public final long a;
    public final long b;
    public final int c;

    static {
        new Comparator() { // from class: com.snap.camerakit.internal.l56
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                za5 za5Var = (za5) obj;
                za5 za5Var2 = (za5) obj2;
                return a34.a.c(za5Var.a, za5Var2.a).c(za5Var.b, za5Var2.b).b(za5Var.c, za5Var2.c).a();
            }
        };
    }

    public za5(int i, long j, long j2) {
        if (j >= j2) {
            throw new IllegalArgumentException();
        }
        this.a = j;
        this.b = j2;
        this.c = i;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && za5.class == obj.getClass()) {
            za5 za5Var = (za5) obj;
            if (this.a == za5Var.a && this.b == za5Var.b && this.c == za5Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.a), Long.valueOf(this.b), Integer.valueOf(this.c)});
    }

    public final String toString() {
        long j = this.a;
        long j2 = this.b;
        int i = this.c;
        int i2 = up3.a;
        Locale locale = Locale.US;
        return "Segment: startTimeMs=" + j + ", endTimeMs=" + j2 + ", speedDivisor=" + i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.a);
        parcel.writeLong(this.b);
        parcel.writeInt(this.c);
    }
}
