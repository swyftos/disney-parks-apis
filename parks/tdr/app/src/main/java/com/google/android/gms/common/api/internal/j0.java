package com.google.android.gms.common.api.internal;

import X4.C0767k;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
abstract class j0 extends Q {
    protected final C0767k b;

    public j0(int i, C0767k c0767k) {
        super(i);
        this.b = c0767k;
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void a(Status status) {
        this.b.d(new ApiException(status));
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void b(Exception exc) {
        this.b.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.o0
    public final void c(I i) throws DeadObjectException {
        try {
            h(i);
        } catch (DeadObjectException e) {
            a(o0.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(o0.e(e2));
        } catch (RuntimeException e3) {
            this.b.d(e3);
        }
    }

    protected abstract void h(I i) throws RemoteException;
}
