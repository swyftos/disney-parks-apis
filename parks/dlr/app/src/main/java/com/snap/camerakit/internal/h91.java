package com.snap.camerakit.internal;

import android.net.Uri;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class h91 {
    public static final h91 f = new h91(new kz0[0], 0, -9223372036854775807L, 0);
    public static final kz0 g = new kz0(0, -1, new int[0], new Uri[0], new long[0], 0, false).b();
    public static final my5 h = new jq();
    public final int a;
    public final long b;
    public final long c;
    public final int d;
    public final kz0[] e;

    public h91(kz0[] kz0VarArr, long j, long j2, int i) {
        this.b = j;
        this.c = j2;
        this.a = kz0VarArr.length + i;
        this.e = kz0VarArr;
        this.d = i;
    }

    public final kz0 a(int i) {
        int i2 = this.d;
        return i < i2 ? g : this.e[i - i2];
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && h91.class == obj.getClass()) {
            h91 h91Var = (h91) obj;
            if (up3.p(null, null) && this.a == h91Var.a && this.b == h91Var.b && this.c == h91Var.c && this.d == h91Var.d && Arrays.equals(this.e, h91Var.e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((((((this.a * 961) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + this.d) * 31) + Arrays.hashCode(this.e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=null, adResumePositionUs=");
        sb.append(this.b);
        sb.append(", adGroups=[");
        for (int i = 0; i < this.e.length; i++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.e[i].a);
            sb.append(", ads=[");
            for (int i2 = 0; i2 < this.e[i].d.length; i2++) {
                sb.append("ad(state=");
                int i3 = this.e[i].d[i2];
                if (i3 == 0) {
                    sb.append('_');
                } else if (i3 == 1) {
                    sb.append('R');
                } else if (i3 == 2) {
                    sb.append('S');
                } else if (i3 == 3) {
                    sb.append('P');
                } else if (i3 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.e[i].e[i2]);
                sb.append(')');
                if (i2 < this.e[i].d.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i < this.e.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
