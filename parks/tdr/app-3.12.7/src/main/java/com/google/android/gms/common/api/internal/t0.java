package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public abstract class t0 extends LifecycleCallback implements DialogInterface.OnCancelListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected volatile boolean f26538b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AtomicReference f26539c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f26540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final GoogleApiAvailability f26541e;

    t0(InterfaceC2577g interfaceC2577g, GoogleApiAvailability googleApiAvailability) {
        super(interfaceC2577g);
        this.f26539c = new AtomicReference(null);
        this.f26540d = new G4.h(Looper.getMainLooper());
        this.f26541e = googleApiAvailability;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l(com.google.android.gms.common.b bVar, int i10) {
        this.f26539c.set(null);
        m(bVar, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        this.f26539c.set(null);
        n();
    }

    private static final int p(q0 q0Var) {
        if (q0Var == null) {
            return -1;
        }
        return q0Var.a();
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void e(int i10, int i11, Intent intent) {
        q0 q0Var = (q0) this.f26539c.get();
        if (i10 != 1) {
            if (i10 == 2) {
                int iG = this.f26541e.g(b());
                if (iG == 0) {
                    o();
                    return;
                } else {
                    if (q0Var == null) {
                        return;
                    }
                    if (q0Var.b().h() == 18 && iG == 18) {
                        return;
                    }
                }
            }
        } else if (i11 == -1) {
            o();
            return;
        } else if (i11 == 0) {
            if (q0Var != null) {
                l(new com.google.android.gms.common.b(intent != null ? intent.getIntExtra("<<ResolutionFailureErrorDetail>>", 13) : 13, null, q0Var.b().toString()), p(q0Var));
                return;
            }
            return;
        }
        if (q0Var != null) {
            l(q0Var.b(), q0Var.a());
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void f(Bundle bundle) {
        super.f(bundle);
        if (bundle != null) {
            this.f26539c.set(bundle.getBoolean("resolving_error", false) ? new q0(new com.google.android.gms.common.b(bundle.getInt("failed_status"), (PendingIntent) bundle.getParcelable("failed_resolution")), bundle.getInt("failed_client_id", -1)) : null);
        }
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i(Bundle bundle) {
        super.i(bundle);
        q0 q0Var = (q0) this.f26539c.get();
        if (q0Var == null) {
            return;
        }
        bundle.putBoolean("resolving_error", true);
        bundle.putInt("failed_client_id", q0Var.a());
        bundle.putInt("failed_status", q0Var.b().h());
        bundle.putParcelable("failed_resolution", q0Var.b().Y());
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void j() {
        super.j();
        this.f26538b = true;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public void k() {
        super.k();
        this.f26538b = false;
    }

    protected abstract void m(com.google.android.gms.common.b bVar, int i10);

    protected abstract void n();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        l(new com.google.android.gms.common.b(13, null), p((q0) this.f26539c.get()));
    }

    public final void s(com.google.android.gms.common.b bVar, int i10) {
        AtomicReference atomicReference;
        q0 q0Var = new q0(bVar, i10);
        do {
            atomicReference = this.f26539c;
            if (O.d.a(atomicReference, null, q0Var)) {
                this.f26540d.post(new s0(this, q0Var));
                return;
            }
        } while (atomicReference.get() == null);
    }
}
