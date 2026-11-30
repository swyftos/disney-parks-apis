package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ll2 {
    public int a;
    public String b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    public final void a(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if ((i & (-2097152)) == -2097152) {
            int i6 = (i >>> 19) & 3;
            if (i6 == 1 || (i2 = (i >>> 17) & 3) == 0 || (i3 = (i >>> 12) & 15) == 0 || i3 == 15 || (i4 = (i >>> 10) & 3) == 3) {
                return;
            }
            this.a = i6;
            this.b = uv2.a[3 - i2];
            int i7 = uv2.b[i4];
            this.d = i7;
            if (i6 == 2) {
                this.d = i7 / 2;
            } else if (i6 == 0) {
                this.d = i7 / 4;
            }
            int i8 = (i >>> 9) & 1;
            if (i2 != 1) {
                if (i2 == 2) {
                    i5 = 1152;
                } else {
                    if (i2 != 3) {
                        throw new IllegalArgumentException();
                    }
                    i5 = n36.FRIEND_NOTIFICATION_EVENT_FIELD_NUMBER;
                }
            } else if (i6 == 3) {
                i5 = 1152;
            } else {
                i5 = n36.COUNTDOWN_CREATE_COMPLETE_EVENT_SERVER_FIELD_NUMBER;
            }
            this.g = i5;
            if (i2 == 3) {
                int i9 = i6 == 3 ? uv2.c[i3 - 1] : uv2.d[i3 - 1];
                this.f = i9;
                this.c = (((i9 * 12) / this.d) + i8) * 4;
            } else {
                int i10 = n36.MERLIN_AUTH_ENTER_PASSWORD_PAGE_VIEW_FIELD_NUMBER;
                if (i6 == 3) {
                    int i11 = i2 == 2 ? uv2.e[i3 - 1] : uv2.f[i3 - 1];
                    this.f = i11;
                    this.c = ((i11 * n36.MERLIN_AUTH_ENTER_PASSWORD_PAGE_VIEW_FIELD_NUMBER) / this.d) + i8;
                } else {
                    int i12 = uv2.g[i3 - 1];
                    this.f = i12;
                    if (i2 == 1) {
                        i10 = 72;
                    }
                    this.c = ((i10 * i12) / this.d) + i8;
                }
            }
            this.e = ((i >> 6) & 3) != 3 ? 2 : 1;
        }
    }
}
