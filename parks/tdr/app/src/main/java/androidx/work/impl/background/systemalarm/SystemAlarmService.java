package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.p005lifecycle.p;
import p019d2.l;
import p064m2.k;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class SystemAlarmService extends p implements e.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12974d = l.f("SystemAlarmService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f12975b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12976c;

    private void e() {
        e eVar = new e(this);
        this.f12975b = eVar;
        eVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.e.c
    public void b() {
        this.f12976c = true;
        l.c().a(f12974d, "All commands completed in dispatcher", new Throwable[0]);
        k.a();
        stopSelf();
    }

    @Override // androidx.p005lifecycle.p, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.f12976c = false;
    }

    @Override // androidx.p005lifecycle.p, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f12976c = true;
        this.f12975b.j();
    }

    @Override // androidx.p005lifecycle.p, android.app.Service
    public int onStartCommand(Intent intent, int i5, int i6) {
        super.onStartCommand(intent, i5, i6);
        if (this.f12976c) {
            l.c().d(f12974d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f12975b.j();
            e();
            this.f12976c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f12975b.a(intent, i6);
        return 3;
    }
}
