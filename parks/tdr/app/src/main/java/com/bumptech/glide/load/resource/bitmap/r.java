package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: HardwareConfigState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f15962e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f15963f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final File f15964g = new File("/proc/self/fd");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile r f15965h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f15967b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f15968c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f15969d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f15966a = 20000;

    r() {
    }

    private boolean a() {
        return f15962e && !this.f15969d.get();
    }

    public static r b() {
        if (f15965h == null) {
            synchronized (r.class) {
                try {
                    if (f15965h == null) {
                        f15965h = new r();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f15965h;
    }

    private int c() {
        if (e()) {
            return 500;
        }
        return this.f15966a;
    }

    private synchronized boolean d() {
        try {
            boolean z4 = true;
            int i5 = this.f15967b + 1;
            this.f15967b = i5;
            if (i5 >= 50) {
                this.f15967b = 0;
                int length = f15964g.list().length;
                long jC = c();
                if (length >= jC) {
                    z4 = false;
                }
                this.f15968c = z4;
                if (!z4 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jC);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f15968c;
    }

    private static boolean e() {
        return false;
    }

    public boolean f(int i5, int i6, boolean z4, boolean z5) {
        if (!z4) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!f15963f) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z5) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        if (i5 < 0 || i6 < 0) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because of invalid dimensions");
            }
            return false;
        }
        if (d()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    @TargetApi(26)
    boolean g(int i5, int i6, BitmapFactory.Options options, boolean z4, boolean z5) {
        boolean zF = f(i5, i6, z4, z5);
        if (zF) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zF;
    }

    public void h() {
        R3.l.b();
        this.f15969d.set(true);
    }
}
