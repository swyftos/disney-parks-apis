package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.p013lifecycle.p;
import p030c2.l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class SystemForegroundService extends p implements androidx.work.impl.foreground.a.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f22369f = l.f("SystemFgService");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SystemForegroundService f22370g = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f22371b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f22372c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    androidx.work.impl.foreground.a f22373d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    NotificationManager f22374e;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22375a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f22376b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f22377c;

        a(int i10, Notification notification, int i11) {
            this.f22375a = i10;
            this.f22376b = notification;
            this.f22377c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.startForeground(this.f22375a, this.f22376b, this.f22377c);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f22380b;

        b(int i10, Notification notification) {
            this.f22379a = i10;
            this.f22380b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f22374e.notify(this.f22379a, this.f22380b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f22382a;

        c(int i10) {
            this.f22382a = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f22374e.cancel(this.f22382a);
        }
    }

    private void e() {
        this.f22371b = new Handler(Looper.getMainLooper());
        this.f22374e = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f22373d = aVar;
        aVar.m(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void a(int i10, Notification notification) {
        this.f22371b.post(new b(i10, notification));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void c(int i10, int i11, Notification notification) {
        this.f22371b.post(new a(i10, notification, i11));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void d(int i10) {
        this.f22371b.post(new c(i10));
    }

    @Override // androidx.p013lifecycle.p, android.app.Service
    public void onCreate() {
        super.onCreate();
        f22370g = this;
        e();
    }

    @Override // androidx.p013lifecycle.p, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f22373d.k();
    }

    @Override // androidx.p013lifecycle.p, android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        super.onStartCommand(intent, i10, i11);
        if (this.f22372c) {
            l.c().d(f22369f, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f22373d.k();
            e();
            this.f22372c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f22373d.l(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.a.b
    public void stop() {
        this.f22372c = true;
        l.c().a(f22369f, "All commands completed.", new Throwable[0]);
        stopForeground(true);
        f22370g = null;
        stopSelf();
    }
}
