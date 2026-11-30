package androidx.p000work.impl.background.systemalarm;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.p000work.a0;
import po0.o0;

/* JADX INFO: loaded from: classes13.dex */
public class RescheduleReceiver extends BroadcastReceiver {
    private static final String a = a0.i("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        a0.e().a(a, "Received intent " + intent);
        try {
            o0.w(context).F(goAsync());
        } catch (IllegalStateException e) {
            a0.e().d(a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e);
        }
    }
}
