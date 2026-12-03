package com.google.android.gms.common.api.internal;

import X4.C0767k;
import com.google.android.gms.common.api.AvailabilityException;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class p0 {
    private final S.a a;
    private final S.a b;
    private final C0767k c;
    private int d;
    private boolean e;

    public final Set a() {
        return this.a.keySet();
    }

    public final void b(C0783b c0783b, com.google.android.gms.common.b bVar, String str) {
        this.a.put(c0783b, bVar);
        this.b.put(c0783b, str);
        this.d--;
        if (!bVar.a0()) {
            this.e = true;
        }
        if (this.d == 0) {
            if (!this.e) {
                this.c.c(this.b);
            } else {
                this.c.b(new AvailabilityException(this.a));
            }
        }
    }
}
