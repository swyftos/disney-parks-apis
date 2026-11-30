package hk0;

import android.os.Handler;
import android.view.Surface;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d4 {
    public final m3 a;
    public final Handler b;
    public final tp c;
    public final AtomicBoolean d;
    public CountDownLatch e;

    public d4(jf mediaTransaction, int i) {
        Intrinsics.checkNotNullParameter(mediaTransaction, "mediaTransaction");
        this.a = new m3("WarmUpRecorderApplicator", mediaTransaction);
        this.b = new Handler(xf.a("WarmUpRecorderApplicator", i));
        this.c = new tp();
        this.d = new AtomicBoolean(false);
    }

    public static final void c(d4 this$0, Surface surface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(surface, "$surface");
        synchronized (this$0) {
            if (this$0.d.get()) {
                return;
            }
            this$0.e = new CountDownLatch(1);
            Unit unit = Unit.INSTANCE;
            m3 m3Var = this$0.a;
            z2 message = new z2(i);
            m3Var.getClass();
            Intrinsics.checkNotNullParameter(message, "message");
            this$0.c.getClass();
            new HashSet();
            new LinkedList();
            pg.a();
            throw null;
        }
    }

    public final void a() {
        this.b.getLooper().quitSafely();
    }

    public final void b(final Surface surface, final int i) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.b.post(new Runnable() { // from class: hk0.c4
            @Override // java.lang.Runnable
            public final void run() {
                d4.c(this.a, surface, i);
            }
        });
    }
}
