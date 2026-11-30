package l6;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class z {
    private final Object a;
    private Looper b;
    private HandlerThread c;
    private int d;

    public z() {
        this(null);
    }

    public Looper a() {
        Looper looper;
        synchronized (this.a) {
            try {
                if (this.b == null) {
                    com.google.common.base.s.y(this.d == 0 && this.c == null);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.c = handlerThread;
                    handlerThread.start();
                    this.b = this.c.getLooper();
                }
                this.d++;
                looper = this.b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return looper;
    }

    public void b() {
        HandlerThread handlerThread;
        synchronized (this.a) {
            try {
                com.google.common.base.s.y(this.d > 0);
                int i = this.d - 1;
                this.d = i;
                if (i == 0 && (handlerThread = this.c) != null) {
                    handlerThread.quit();
                    this.c = null;
                    this.b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public z(Looper looper) {
        this.a = new Object();
        this.b = looper;
        this.c = null;
        this.d = 0;
    }
}
