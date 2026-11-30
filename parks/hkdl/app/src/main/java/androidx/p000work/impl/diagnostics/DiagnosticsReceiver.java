package androidx.p000work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.p000work.a0;
import androidx.p000work.d0;
import androidx.p000work.impl.workers.DiagnosticsWorker;
import androidx.p000work.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String a = a0.i("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        a0.e().a(a, "Requesting diagnostics");
        try {
            t0.h(context).c(d0.e(DiagnosticsWorker.class));
        } catch (IllegalStateException e) {
            a0.e().d(a, "WorkManager is not initialized", e);
        }
    }
}
