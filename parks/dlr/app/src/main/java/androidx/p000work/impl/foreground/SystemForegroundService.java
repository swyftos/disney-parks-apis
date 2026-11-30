package androidx.p000work.impl.foreground;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import androidx.p000work.a0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.k0;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class SystemForegroundService extends k0 implements androidx.work.impl.foreground.a.b {
    private static final String e = a0.i("SystemFgService");
    private static SystemForegroundService f = null;
    private boolean b;
    androidx.p000work.impl.foreground.a c;
    NotificationManager d;

    static class a {
        static void a(Service service, int i, Notification notification, int i2) {
            service.startForeground(i, notification, i2);
        }
    }

    static class b {
        static void a(Service service, int i, Notification notification, int i2) {
            try {
                service.startForeground(i, notification, i2);
            } catch (ForegroundServiceStartNotAllowedException e) {
                a0.e().l(SystemForegroundService.e, "Unable to start foreground service", e);
            } catch (SecurityException e2) {
                a0.e().l(SystemForegroundService.e, "Unable to start foreground service", e2);
            }
        }
    }

    private void f() {
        this.d = (NotificationManager) getApplicationContext().getSystemService("notification");
        androidx.p000work.impl.foreground.a aVar = new androidx.p000work.impl.foreground.a(getApplicationContext());
        this.c = aVar;
        aVar.o(this);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void a(int i, Notification notification) {
        this.d.notify(i, notification);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void c(int i, int i2, Notification notification) {
        if (Build.VERSION.SDK_INT >= 31) {
            b.a(this, i, notification, i2);
        } else {
            a.a(this, i, notification, i2);
        }
    }

    @Override // androidx.work.impl.foreground.a.b
    public void d(int i) {
        this.d.cancel(i);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // androidx.view.k0, android.app.Service
    public void onCreate() throws NoWhenBranchMatchedException {
        super.onCreate();
        f = this;
        f();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // androidx.view.k0, android.app.Service
    public void onDestroy() throws NoWhenBranchMatchedException {
        super.onDestroy();
        this.c.l();
    }

    @Override // androidx.view.k0, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.b) {
            a0.e().f(e, "Re-initializing SystemForegroundService after a request to shut-down.");
            this.c.l();
            f();
            this.b = false;
        }
        if (intent == null) {
            return 3;
        }
        this.c.m(intent);
        return 3;
    }

    @Override // android.app.Service
    public void onTimeout(int i) {
        if (Build.VERSION.SDK_INT >= 35) {
            return;
        }
        this.c.n(i, RecyclerView.n.FLAG_MOVED);
    }

    @Override // androidx.work.impl.foreground.a.b
    public void stop() {
        this.b = true;
        a0.e().a(e, "Shutting down.");
        stopForeground(true);
        f = null;
        stopSelf();
    }

    public void onTimeout(int i, int i2) {
        this.c.n(i, i2);
    }
}
