package eb0;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import fb0.u0;
import fb0.w0;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class o0 extends u0 {
    private static o0 j;
    private final Handler g;
    private final a0 h;
    private final Set i;

    public o0(Context context, a0 a0Var) {
        super(new w0("SplitInstallListenerRegistry"), new IntentFilter("com.google.android.play.core.splitinstall.receiver.SplitInstallUpdateIntentService"), context);
        this.g = new Handler(Looper.getMainLooper());
        this.i = new LinkedHashSet();
        this.h = a0Var;
    }

    public static synchronized o0 h(Context context) {
        try {
            if (j == null) {
                j = new o0(context, f0.INSTANCE);
            }
        } catch (Throwable th) {
            throw th;
        }
        return j;
    }

    @Override // fb0.u0
    protected final void a(Context context, Intent intent) {
        Bundle bundleExtra = intent.getBundleExtra("session_state");
        if (bundleExtra == null) {
            return;
        }
        d dVarJ = d.j(bundleExtra);
        this.a.a("ListenerRegistryBroadcastReceiver.onReceive: %s", dVarJ);
        b0 b0VarZza = this.h.zza();
        if (dVarJ.e() != 3 || b0VarZza == null) {
            j(dVarJ);
        } else {
            b0VarZza.a(dVarJ.i(), new m0(this, dVarJ, intent, context));
        }
    }

    public final synchronized void j(d dVar) {
        try {
            Iterator it = new LinkedHashSet(this.i).iterator();
            while (it.hasNext()) {
                ((e) it.next()).onStateUpdate(dVar);
            }
            super.e(dVar);
        } catch (Throwable th) {
            throw th;
        }
    }
}
