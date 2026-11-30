package hk0;

import android.media.AudioRecord;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yk {
    public volatile boolean d;
    public ExecutorService e;
    public AudioRecord f;
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final ci c = new ci(0);
    public fh g = null;
    public yj h = yj.INVALID;
    public final int a = 2048;

    public final synchronized int a() {
        com.google.common.base.s.s(this.f);
        return this.f.getAudioSessionId();
    }

    public final synchronized void b(int i, int i2, int i3, int i4) {
        if (this.h == yj.INVALID) {
            com.google.common.base.s.d(this.e == null);
            this.e = Executors.newSingleThreadExecutor();
            this.f = new AudioRecord(5, i, i2, i3, i4);
            this.g = new fh(this);
            this.h = yj.INITIALIZED;
            Object[] args = new Object[0];
            Intrinsics.checkNotNullParameter(args, "args");
        }
    }

    public final synchronized int c() {
        com.google.common.base.s.s(this.f);
        return this.f.getRecordingState();
    }

    public final synchronized int d() {
        com.google.common.base.s.s(this.f);
        return this.f.getState();
    }

    public final synchronized void e() {
        try {
            yj yjVar = this.h;
            if (yjVar == yj.STOPPED || yjVar == yj.INITIALIZED) {
                if (this.b.isEmpty()) {
                    com.google.common.base.s.s(this.f);
                    this.f.release();
                    this.f = null;
                    this.e.shutdown();
                    this.e = null;
                    this.h = yj.INVALID;
                    Object[] args = new Object[0];
                    Intrinsics.checkNotNullParameter(args, "args");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
