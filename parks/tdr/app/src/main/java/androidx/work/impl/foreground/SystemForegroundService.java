package androidx.work.impl.foreground;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import androidx.p005lifecycle.p;
import p019d2.l;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class SystemForegroundService extends p implements androidx.work.impl.foreground.a.b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f13017f = l.f("SystemFgService");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static SystemForegroundService f13018g = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f13019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f13020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    androidx.work.impl.foreground.a f13021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    NotificationManager f13022e;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13023a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f13024b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f13025c;

        a(int i5, Notification notification, int i6) {
            this.f13023a = i5;
            this.f13024b = notification;
            this.f13025c = i6;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.startForeground(this.f13023a, this.f13024b, this.f13025c);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13027a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Notification f13028b;

        b(int i5, Notification notification) {
            this.f13027a = i5;
            this.f13028b = notification;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f13022e.notify(this.f13027a, this.f13028b);
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13030a;

        c(int i5) {
            this.f13030a = i5;
        }

        @Override // java.lang.Runnable
        public void run() {
            SystemForegroundService.this.f13022e.cancel(this.f13030a);
        }
    }

    private void e() {
        this.f13019b = new Handler(Looper.getMainLooper());
        this.f13022e = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.work.impl.foreground.a aVar = new androidx.work.impl.foreground.a(getApplicationContext());
        this.f13021d = aVar;
        aVar.m(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void a(int i5, Notification notification) {
        this.f13019b.post(new b(i5, notification));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void c(int i5, int i6, Notification notification) {
        this.f13019b.post(new a(i5, notification, i6));
    }

    @Override // androidx.work.impl.foreground.a.b
    public void d(int i5) {
        this.f13019b.post(new c(i5));
    }

    @Override // androidx.p005lifecycle.p, android.app.Service
    public void onCreate() {
        super.onCreate();
        f13018g = this;
        e();
    }

    @Override // androidx.p005lifecycle.p, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.f13021d.k();
    }

    @Override // androidx.p005lifecycle.p, android.app.Service
    public int onStartCommand(Intent intent, int i5, int i6) {
        super.onStartCommand(intent, i5, i6);
        if (this.f13020c) {
            l.c().d(f13017f, "Re-initializing SystemForegroundService after a request to shut-down.", new Throwable[0]);
            this.f13021d.k();
            e();
            this.f13020c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f13021d.l(intent);
        return 3;
    }

    @Override // androidx.work.impl.foreground.a.b
    public void stop() {
        this.f13020c = true;
        l.c().a(f13017f, "All commands completed.", new Throwable[0]);
        stopForeground(true);
        f13018g = null;
        stopSelf();
    }
}
