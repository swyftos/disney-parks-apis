package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class P1 {
    protected volatile InterfaceC1206f2 a;
    private volatile AbstractC1195d1 b;
    private volatile boolean c;

    public final int a() {
        if (this.b != null) {
            return ((C1185b1) this.b).c.length;
        }
        if (this.a != null) {
            return this.a.i();
        }
        return 0;
    }

    public final AbstractC1195d1 b() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b != null) {
                    return this.b;
                }
                if (this.a == null) {
                    this.b = AbstractC1195d1.b;
                } else {
                    this.b = this.a.f();
                }
                return this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final InterfaceC1206f2 c(InterfaceC1206f2 interfaceC1206f2) {
        InterfaceC1206f2 interfaceC1206f3 = this.a;
        this.b = null;
        this.a = interfaceC1206f2;
        return interfaceC1206f3;
    }

    protected final void d(InterfaceC1206f2 interfaceC1206f2) {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            if (this.a != null) {
                return;
            }
            try {
                this.a = interfaceC1206f2;
                this.b = AbstractC1195d1.b;
            } catch (zzfq unused) {
                this.c = true;
                this.a = interfaceC1206f2;
                this.b = AbstractC1195d1.b;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof P1)) {
            return false;
        }
        P1 p1 = (P1) obj;
        InterfaceC1206f2 interfaceC1206f2 = this.a;
        InterfaceC1206f2 interfaceC1206f3 = p1.a;
        if (interfaceC1206f2 == null && interfaceC1206f3 == null) {
            return b().equals(p1.b());
        }
        if (interfaceC1206f2 != null && interfaceC1206f3 != null) {
            return interfaceC1206f2.equals(interfaceC1206f3);
        }
        if (interfaceC1206f2 != null) {
            p1.d(interfaceC1206f2.b());
            return interfaceC1206f2.equals(p1.a);
        }
        d(interfaceC1206f3.b());
        return this.a.equals(interfaceC1206f3);
    }

    public int hashCode() {
        return 1;
    }
}
