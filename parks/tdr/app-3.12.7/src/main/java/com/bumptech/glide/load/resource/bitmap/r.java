package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: HardwareConfigState.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final boolean f25440e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final boolean f25441f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final File f25442g = new File("/proc/self/fd");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile r f25443h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f25445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f25446c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AtomicBoolean f25447d = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25444a = 20000;

    r() {
    }

    private boolean a() {
        return f25440e && !this.f25447d.get();
    }

    public static r b() {
        if (f25443h == null) {
            synchronized (r.class) {
                try {
                    if (f25443h == null) {
                        f25443h = new r();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f25443h;
    }

    private int c() {
        if (e()) {
            return 500;
        }
        return this.f25444a;
    }

    private synchronized boolean d() {
        try {
            boolean z10 = true;
            int i10 = this.f25445b + 1;
            this.f25445b = i10;
            if (i10 >= 50) {
                this.f25445b = 0;
                int length = f25442g.list().length;
                long jC = c();
                if (length >= jC) {
                    z10 = false;
                }
                this.f25446c = z10;
                if (!z10 && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jC);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f25446c;
    }

    private static boolean e() {
        return false;
    }

    public boolean f(int i10, int i11, boolean z10, boolean z11) {
        if (!z10) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!f25441f) {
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
        if (z11) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        if (i10 < 0 || i11 < 0) {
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
    boolean g(int i10, int i11, BitmapFactory.Options options, boolean z10, boolean z11) {
        boolean zF = f(i10, i11, z10, z11);
        if (zF) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zF;
    }

    public void h() {
        Q3.l.b();
        this.f25447d.set(true);
    }
}
