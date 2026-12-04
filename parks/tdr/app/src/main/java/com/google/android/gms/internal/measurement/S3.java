package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class S3 {
    private static final C1018v3 c = C1018v3.a();
    protected volatile InterfaceC0964n4 a;
    private volatile AbstractC0932j3 b;

    public final int a() {
        if (this.b != null) {
            return ((C0908g3) this.b).e.length;
        }
        if (this.a != null) {
            return this.a.j();
        }
        return 0;
    }

    public final AbstractC0932j3 b() {
        if (this.b != null) {
            return this.b;
        }
        synchronized (this) {
            try {
                if (this.b != null) {
                    return this.b;
                }
                if (this.a == null) {
                    this.b = AbstractC0932j3.b;
                } else {
                    this.b = this.a.f();
                }
                return this.b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected final void c(InterfaceC0964n4 interfaceC0964n4) {
        if (this.a != null) {
            return;
        }
        synchronized (this) {
            if (this.a == null) {
                try {
                    this.a = interfaceC0964n4;
                    this.b = AbstractC0932j3.b;
                } catch (zzko unused) {
                    this.a = interfaceC0964n4;
                    this.b = AbstractC0932j3.b;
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
        S3 s3 = (S3) obj;
        InterfaceC0964n4 interfaceC0964n4 = this.a;
        InterfaceC0964n4 interfaceC0964n5 = s3.a;
        if (interfaceC0964n4 == null && interfaceC0964n5 == null) {
            return b().equals(s3.b());
        }
        if (interfaceC0964n4 != null && interfaceC0964n5 != null) {
            return interfaceC0964n4.equals(interfaceC0964n5);
        }
        if (interfaceC0964n4 != null) {
            s3.c(interfaceC0964n4.g());
            return interfaceC0964n4.equals(s3.a);
        }
        c(interfaceC0964n5.g());
        return this.a.equals(interfaceC0964n5);
    }

    public int hashCode() {
        return 1;
    }
}
