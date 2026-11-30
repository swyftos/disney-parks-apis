package androidx.p000work.impl.background.systemalarm;

import android.content.Intent;
import androidx.p000work.a0;
import androidx.view.k0;
import x4.b0;

/* JADX INFO: loaded from: classes13.dex */
public class SystemAlarmService extends k0 implements g.c {
    private static final String d = a0.i("SystemAlarmService");
    private g b;
    private boolean c;

    private void e() {
        g gVar = new g(this);
        this.b = gVar;
        gVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.g.c
    public void b() {
        this.c = true;
        a0.e().a(d, "All commands completed in dispatcher");
        b0.a();
        stopSelf();
    }

    @Override // androidx.view.k0, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.c = false;
    }

    @Override // androidx.view.k0, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.c = true;
        this.b.k();
    }

    @Override // androidx.view.k0, android.app.Service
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
