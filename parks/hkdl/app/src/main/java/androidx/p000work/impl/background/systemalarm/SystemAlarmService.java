package androidx.p000work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.k0;
import androidx.p000work.a0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class SystemAlarmService extends k0 implements g.c {
    private static final String d = a0.i("SystemAlarmService");
    private g b;
    private boolean c;

    /* JADX WARN: Multi-variable type inference failed */
    private void e() {
        g gVar = new g(this);
        this.b = gVar;
        gVar.m(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.work.impl.background.systemalarm.g.c
    public void b() {
        this.c = true;
        a0.e().a(d, "All commands completed in dispatcher");
        t4.a0.a();
        stopSelf();
    }

    public void onCreate() {
        super.onCreate();
        e();
        this.c = false;
    }

    public void onDestroy() {
        super.onDestroy();
        this.c = true;
        this.b.k();
    }

    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.c) {
            a0.e().f(d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            this.b.k();
            e();
            this.c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.b.a(intent, i2);
        return 3;
    }
}
