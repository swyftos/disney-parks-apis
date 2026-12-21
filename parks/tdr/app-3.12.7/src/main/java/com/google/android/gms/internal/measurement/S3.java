package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class S3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C2807v3 f27279c = C2807v3.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected volatile InterfaceC2753n4 f27280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile AbstractC2721j3 f27281b;

    public final int a() {
        if (this.f27281b != null) {
            return ((C2697g3) this.f27281b).f27425e.length;
        }
        if (this.f27280a != null) {
            return this.f27280a.j();
        }
        return 0;
    }

    public final AbstractC2721j3 b() {
        if (this.f27281b != null) {
            return this.f27281b;
        }
        synchronized (this) {
            try {
                if (this.f27281b != null) {
                    return this.f27281b;
                }
                if (this.f27280a == null) {
                    this.f27281b = AbstractC2721j3.f27483b;
                } else {
                    this.f27281b = this.f27280a.f();
                }
                return this.f27281b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void c(InterfaceC2753n4 interfaceC2753n4) {
        if (this.f27280a != null) {
            return;
        }
        synchronized (this) {
            if (this.f27280a == null) {
                try {
                    this.f27280a = interfaceC2753n4;
                    this.f27281b = AbstractC2721j3.f27483b;
                } catch (zzko unused) {
                    this.f27280a = interfaceC2753n4;
                    this.f27281b = AbstractC2721j3.f27483b;
                }
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof S3)) {
            return false;
        }
        S3 s10 = (S3) obj;
        InterfaceC2753n4 interfaceC2753n4 = this.f27280a;
        InterfaceC2753n4 interfaceC2753n5 = s10.f27280a;
        if (interfaceC2753n4 == null && interfaceC2753n5 == null) {
            return b().equals(s10.b());
        }
        if (interfaceC2753n4 != null && interfaceC2753n5 != null) {
            return interfaceC2753n4.equals(interfaceC2753n5);
        }
        if (interfaceC2753n4 != null) {
            s10.c(interfaceC2753n4.g());
            return interfaceC2753n4.equals(s10.f27280a);
        }
        c(interfaceC2753n5.g());
        return this.f27280a.equals(interfaceC2753n5);
    }

    public int hashCode() {
        return 1;
    }
}
