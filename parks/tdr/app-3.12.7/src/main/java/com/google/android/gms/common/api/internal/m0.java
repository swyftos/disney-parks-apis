package com.google.android.gms.common.api.internal;

import W4.C2003k;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class m0 extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AbstractC2586p f26510b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2003k f26511c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC2585o f26512d;

    public m0(int i10, AbstractC2586p abstractC2586p, C2003k c2003k, InterfaceC2585o interfaceC2585o) {
        super(i10);
        this.f26511c = c2003k;
        this.f26510b = abstractC2586p;
        this.f26512d = interfaceC2585o;
        if (i10 == 2 && abstractC2586p.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void a(Status status) {
        this.f26511c.d(this.f26512d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void b(Exception exc) {
        this.f26511c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void c(I i10) throws DeadObjectException {
        try {
            this.f26510b.b(i10.t(), this.f26511c);
        } catch (DeadObjectException e10) {
            throw e10;
        } catch (RemoteException e11) {
            a(o0.e(e11));
        } catch (RuntimeException e12) {
            this.f26511c.d(e12);
        }
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void d(C2589t c2589t, boolean z10) {
        c2589t.b(this.f26511c, z10);
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final boolean f(I i10) {
        return this.f26510b.c();
    }

    @Override // com.google.android.gms.common.api.internal.Q
    public final com.google.android.gms.common.d[] g(I i10) {
        return this.f26510b.e();
    }
}
