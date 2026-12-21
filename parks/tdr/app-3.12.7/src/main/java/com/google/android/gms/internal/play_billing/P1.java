package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class P1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile InterfaceC2995f2 f28859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile AbstractC2984d1 f28860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f28861c;

    public final int a() {
        if (this.f28860b != null) {
            return ((C2974b1) this.f28860b).f29077c.length;
        }
        if (this.f28859a != null) {
            return this.f28859a.i();
        }
        return 0;
    }

    public final AbstractC2984d1 b() {
        if (this.f28860b != null) {
            return this.f28860b;
        }
        synchronized (this) {
            try {
                if (this.f28860b != null) {
                    return this.f28860b;
                }
                if (this.f28859a == null) {
                    this.f28860b = AbstractC2984d1.f29088b;
                } else {
                    this.f28860b = this.f28859a.f();
                }
                return this.f28860b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final InterfaceC2995f2 c(InterfaceC2995f2 interfaceC2995f2) {
        InterfaceC2995f2 interfaceC2995f3 = this.f28859a;
        this.f28860b = null;
        this.f28859a = interfaceC2995f2;
        return interfaceC2995f3;
    }

    protected final void d(InterfaceC2995f2 interfaceC2995f2) {
        if (this.f28859a != null) {
            return;
        }
        synchronized (this) {
            if (this.f28859a != null) {
                return;
            }
            try {
                this.f28859a = interfaceC2995f2;
                this.f28860b = AbstractC2984d1.f29088b;
            } catch (zzfq unused) {
                this.f28861c = true;
                this.f28859a = interfaceC2995f2;
                this.f28860b = AbstractC2984d1.f29088b;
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
        P1 p10 = (P1) obj;
        InterfaceC2995f2 interfaceC2995f2 = this.f28859a;
        InterfaceC2995f2 interfaceC2995f3 = p10.f28859a;
        if (interfaceC2995f2 == null && interfaceC2995f3 == null) {
            return b().equals(p10.b());
        }
        if (interfaceC2995f2 != null && interfaceC2995f3 != null) {
            return interfaceC2995f2.equals(interfaceC2995f3);
        }
        if (interfaceC2995f2 != null) {
            p10.d(interfaceC2995f2.b());
            return interfaceC2995f2.equals(p10.f28859a);
        }
        d(interfaceC2995f3.b());
        return this.f28859a.equals(interfaceC2995f3);
    }

    public int hashCode() {
        return 1;
    }
}
