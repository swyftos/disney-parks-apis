package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.os.Handler;
import android.os.Message;
import android.util.Log;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class f0 implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ g0 f26717a;

    /* synthetic */ f0(g0 g0Var, e0 e0Var) {
        this.f26717a = g0Var;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i10 = message.what;
        if (i10 == 0) {
            synchronized (this.f26717a.f26721f) {
                try {
                    b0 b0Var = (b0) message.obj;
                    d0 d0Var = (d0) this.f26717a.f26721f.get(b0Var);
                    if (d0Var != null && d0Var.i()) {
                        if (d0Var.j()) {
                            d0Var.g("GmsClientSupervisor");
                        }
                        this.f26717a.f26721f.remove(b0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return true;
        }
        if (i10 != 1) {
            return false;
        }
        synchronized (this.f26717a.f26721f) {
            try {
                b0 b0Var2 = (b0) message.obj;
                d0 d0Var2 = (d0) this.f26717a.f26721f.get(b0Var2);
                if (d0Var2 != null && d0Var2.a() == 3) {
                    Log.e("GmsClientSupervisor", "Timeout waiting for ServiceConnection callback " + String.valueOf(b0Var2), new Exception());
                    ComponentName componentNameB = d0Var2.b();
                    if (componentNameB == null) {
                        componentNameB = b0Var2.a();
                    }
                    if (componentNameB == null) {
                        String strC = b0Var2.c();
                        C2608m.l(strC);
                        componentNameB = new ComponentName(strC, "unknown");
                    }
                    d0Var2.onServiceDisconnected(componentNameB);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }
}
