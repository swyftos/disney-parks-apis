package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class m0 extends Q {
    private final AbstractC0797p b;
    private final C0767k c;
    private final InterfaceC0796o d;

    public m0(int i, AbstractC0797p abstractC0797p, C0767k c0767k, InterfaceC0796o interfaceC0796o) {
        super(i);
        this.c = c0767k;
        this.b = abstractC0797p;
        this.d = interfaceC0796o;
        if (i == 2 && abstractC0797p.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void a(Status status) {
        this.c.d(this.d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void b(Exception exc) {
        this.c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void c(I i) throws DeadObjectException {
        try {
            this.b.b(i.t(), this.c);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(o0.e(e2));
        } catch (RuntimeException e3) {
            this.c.d(e3);
        }
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void d(C0800t c0800t, boolean z) {
        c0800t.b(this.c, z);
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final boolean f(I i) {
        return this.b.c();
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final com.google.android.gms.common.d[] g(I i) {
        return this.b.e();
    }
}
