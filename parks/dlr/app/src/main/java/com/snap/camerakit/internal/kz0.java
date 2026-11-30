package com.snap.camerakit.internal;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class kz0 {
    public static final my5 h = new jq();
    public final long a;
    public final int b;
    public final Uri[] c;
    public final int[] d;
    public final long[] e;
    public final long f;
    public final boolean g;

    public kz0(long j, int i, int[] iArr, Uri[] uriArr, long[] jArr, long j2, boolean z) {
        if (iArr.length != uriArr.length) {
            throw new IllegalArgumentException();
        }
        this.a = j;
        this.b = i;
        this.d = iArr;
        this.c = uriArr;
        this.e = jArr;
        this.f = j2;
        this.g = z;
    }

    public final int a(int i) {
        int i2;
        int i3 = i + 1;
        while (true) {
            int[] iArr = this.d;
            if (i3 >= iArr.length || this.g || (i2 = iArr[i3]) == 0 || i2 == 1) {
                break;
            }
            i3++;
        }
        return i3;
    }

    public final kz0 b() {
        int[] iArr = this.d;
        int length = iArr.length;
        int iMax = Math.max(0, length);
        int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
        Arrays.fill(iArrCopyOf, length, iMax, 0);
        long[] jArr = this.e;
        int length2 = jArr.length;
        int iMax2 = Math.max(0, length2);
        long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
        Arrays.fill(jArrCopyOf, length2, iMax2, -9223372036854775807L);
        return new kz0(this.a, 0, iArrCopyOf, (Uri[]) Arrays.copyOf(this.c, 0), jArrCopyOf, this.f, this.g);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && kz0.class == obj.getClass()) {
            kz0 kz0Var = (kz0) obj;
            if (this.a == kz0Var.a && this.b == kz0Var.b && Arrays.equals(this.c, kz0Var.c) && Arrays.equals(this.d, kz0Var.d) && Arrays.equals(this.e, kz0Var.e) && this.f == kz0Var.f && this.g == kz0Var.g) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.b * 31;
        long j = this.a;
        int iHashCode = (Arrays.hashCode(this.e) + ((Arrays.hashCode(this.d) + ((((i + ((int) (j ^ (j >>> 32)))) * 31) + Arrays.hashCode(this.c)) * 31)) * 31)) * 31;
        long j2 = this.f;
        return ((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.g ? 1 : 0);
    }
}
