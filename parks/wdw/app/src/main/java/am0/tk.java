package am0;

import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes31.dex */
public abstract class tk {
    public static final s9 a = w.b(new tj());

    static {
        w.a(new ud());
        w.d(new qe());
        int i = vl.a;
        w.e(new xh());
    }

    public static fk a(ScheduledExecutorService scheduledExecutorService) {
        return new fk(scheduledExecutorService);
    }
}
