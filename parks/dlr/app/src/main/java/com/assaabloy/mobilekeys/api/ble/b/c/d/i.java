package com.assaabloy.mobilekeys.api.ble.b.c.d;

import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class i {
    private static final Object e = new Object();
    private static int f;
    private static i i;
    String a;
    byte[] b;
    long c;
    int d;
    private boolean g;
    private i j;

    private i() {
    }

    public static i e(String str, int i2, byte[] bArr, long j) {
        i iVar;
        synchronized (e) {
            try {
                iVar = i;
                if (iVar != null) {
                    i = iVar.j;
                    iVar.j = null;
                    iVar.g = false;
                    f--;
                } else {
                    iVar = new i();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        iVar.a = str;
        iVar.d = i2;
        iVar.b = Arrays.copyOf(bArr, bArr.length);
        iVar.c = j;
        return iVar;
    }

    public final void c() {
        synchronized (e) {
            try {
                if (!this.g) {
                    this.b = null;
                    this.d = 0;
                    this.a = null;
                    this.g = true;
                    int i2 = f;
                    if (i2 < 20) {
                        this.j = i;
                        i = this;
                        f = i2 + 1;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
