package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import p019d2.l;
import p019d2.n;
import p019d2.v;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f13016a = l.f("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        l.c().a(f13016a, "Requesting diagnostics", new Throwable[0]);
        try {
            v.g(context).b(n.e(DiagnosticsWorker.class));
        } catch (IllegalStateException e5) {
            l.c().b(f13016a, "WorkManager is not initialized", e5);
        }
    }
}
