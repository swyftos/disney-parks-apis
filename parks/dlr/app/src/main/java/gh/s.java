package gh;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
@Instrumented
public final class s {
    private static volatile s j;
    private int d;
    public static final boolean g = false;
    public static final boolean h = true;
    private static final File i = new File("/proc/self/fd");
    private static volatile int k = -1;
    private boolean e = true;
    private final AtomicBoolean f = new AtomicBoolean(false);
    private final boolean a = f();
    private final int b = 20000;
    private final int c = 0;

    s() {
    }

    private boolean a() {
        return g && !this.f.get();
    }

    public static s b() {
        if (j == null) {
            synchronized (s.class) {
                try {
                    if (j == null) {
                        j = new s();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return j;
    }

    private int c() {
        return k != -1 ? k : this.b;
    }

    private synchronized boolean d() {
        try {
            boolean z = true;
            int i2 = this.d + 1;
            this.d = i2;
            if (i2 >= 50) {
                this.d = 0;
                int length = i.list().length;
                long jC = c();
                if (length >= jC) {
                    z = false;
                }
                this.e = z;
                if (!z && Log.isLoggable("Downsampler", 5)) {
                    LogInstrumentation.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jC);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.e;
    }

    private static boolean f() {
        return (g() || h()) ? false : true;
    }

    private static boolean g() {
        return false;
    }

    private static boolean h() {
        return false;
    }

    public boolean e(int i2, int i3, boolean z, boolean z2) {
        if (!z) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                LogInstrumentation.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.a) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                LogInstrumentation.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!h) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                LogInstrumentation.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                LogInstrumentation.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z2) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                LogInstrumentation.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i4 = this.c;
        if (i2 < i4) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                LogInstrumentation.v("HardwareConfig", "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i3 < i4) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                LogInstrumentation.v("HardwareConfig", "Hardware config disallowed because height is too small");
            }
            return false;
        }
        if (d()) {
            return true;
        }
        if (Log.isLoggable("HardwareConfig", 2)) {
            LogInstrumentation.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    @TargetApi(26)
    boolean i(int i2, int i3, BitmapFactory.Options options, boolean z, boolean z2) {
        boolean zE = e(i2, i3, z, z2);
        if (zE) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zE;
    }
}
