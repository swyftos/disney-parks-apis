package com.google.android.gms.common.api.internal;

import W4.C2003k;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
abstract class j0 extends Q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final C2003k f26494b;

    public j0(int i10, C2003k c2003k) {
        super(i10);
        this.f26494b = c2003k;
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void a(Status status) {
        this.f26494b.d(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void b(Exception exc) {
        this.f26494b.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void c(I i10) throws DeadObjectException {
        try {
            h(i10);
        } catch (DeadObjectException e10) {
            a(o0.e(e10));
            throw e10;
        } catch (RemoteException e11) {
            a(o0.e(e11));
        } catch (RuntimeException e12) {
            this.f26494b.d(e12);
        }
    }

    protected abstract void h(I i10) throws RemoteException;
}
