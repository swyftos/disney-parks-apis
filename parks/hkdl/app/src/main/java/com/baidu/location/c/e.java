package com.baidu.location.c;

import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.Looper;
import com.baidu.location.b.s;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e {
    public c a = null;
    public Location b = null;
    public Location c = null;
    public long d = 0;
    public long e = 0;
    private Timer f = null;
    private TimerTask g = null;

    class a extends TimerTask {
        a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            e.this.b();
        }
    }

    private static class b {
        private static e a = new e();
    }

    private class c implements s.d {
        private c() {
        }

        public void a(Location location) {
            if (location == null) {
                return;
            }
            e eVar = e.this;
            eVar.b = location;
            eVar.e = System.currentTimeMillis();
        }

        /* synthetic */ c(e eVar, a aVar) {
            this();
        }
    }

    public static e a() {
        return b.a;
    }

    private synchronized void d() {
        try {
            TimerTask timerTask = this.g;
            if (timerTask != null) {
                timerTask.cancel();
                this.g = null;
            }
            Timer timer = this.f;
            if (timer != null) {
                timer.cancel();
                this.f.purge();
                this.f = null;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public String b(Location location) {
        if (location != null) {
            return String.format(Locale.CHINA, "&ll=%.5f|%.5f&s=%.1f&d=%.1f&ll_n=%d&ll_t=%d&ll_r=%d", Double.valueOf(location.getLongitude()), Double.valueOf(location.getLatitude()), Float.valueOf((float) (((double) location.getSpeed()) * 3.6d)), Float.valueOf(location.getBearing()), 0, Long.valueOf(location.getTime() / 1000), Integer.valueOf((int) (location.hasAccuracy() ? location.getAccuracy() : -1.0f)));
        }
        return null;
    }

    public Location c() {
        return System.currentTimeMillis() - this.d < 30000 ? this.c : System.currentTimeMillis() - this.e < 30000 ? this.b : null;
    }

    public void a(Context context) {
        if (Build.VERSION.SDK_INT >= 31 && com.baidu.location.e.i.S != 0) {
            if (!com.baidu.location.e.i.h(context)) {
                b();
                return;
            }
            d();
            if (this.f == null && this.g == null) {
                this.f = new Timer();
                a aVar = new a();
                this.g = aVar;
                this.f.schedule(aVar, 60000L);
            }
            if (this.a == null) {
                this.a = new c(this, null);
                s.a().a(this.a, context, Looper.myLooper());
            }
        }
    }

    public synchronized void b() {
        try {
            if (this.a != null) {
                s.a().a(this.a);
                this.a = null;
            }
            d();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void a(Location location) {
        this.c = location;
        this.d = System.currentTimeMillis();
    }

    public void b(Context context) {
        if (Build.VERSION.SDK_INT >= 31 && com.baidu.location.b.a.a().t != 0 && com.baidu.location.e.i.h(context)) {
            if (this.a == null) {
                this.a = new c(this, null);
            }
            s.a().a(this.a, context, Looper.getMainLooper());
        }
    }

    public boolean a(Location location, Location location2) {
        if (location2 == null) {
            return false;
        }
        if (location == null) {
            return true;
        }
        try {
            float[] fArr = new float[2];
            Location.distanceBetween(location.getLatitude(), location.getLongitude(), location2.getLatitude(), location2.getLongitude(), fArr);
            return fArr[0] >= 100.0f;
        } catch (Exception unused) {
        }
    }
}
