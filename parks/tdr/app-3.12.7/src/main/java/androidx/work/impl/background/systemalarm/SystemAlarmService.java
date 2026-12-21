package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.p013lifecycle.p;
import p030c2.l;
import p148l2.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class SystemAlarmService extends p implements e.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f22326d = l.f("SystemAlarmService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f22327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22328c;

    private void e() {
        e eVar = new e(this);
        this.f22327b = eVar;
        eVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.e.c
    public void b() {
        this.f22328c = true;
        l.c().a(f22326d, "All commands completed in dispatcher", new Throwable[0]);
        k.a();
        stopSelf();
    }

    @Override // androidx.p013lifecycle.p, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.f22328c = false;
    }

    @Override // androidx.p013lifecycle.p, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f22328c = true;
        this.f22327b.j();
    }

    @Override // androidx.p013lifecycle.p, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f22328c) {
            l.c().d(f22326d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f22327b.j();
            e();
            this.f22328c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f22327b.a(intent, i11);
        return 3;
    }
}
