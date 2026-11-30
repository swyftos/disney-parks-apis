package g6;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class k2 {
    public static final k2 c = new k2("");
    public static final k2 d = new k2("preload");
    public final String a;
    private final a b;

    private static final class a {
        public LogSessionId a = LogSessionId.LOG_SESSION_ID_NONE;

        public void a(LogSessionId logSessionId) {
            com.google.common.base.p.y(this.a.equals(LogSessionId.LOG_SESSION_ID_NONE));
            this.a = logSessionId;
        }
    }

    public k2(String str) {
        this.a = str;
        this.b = Build.VERSION.SDK_INT >= 31 ? new a() : null;
    }

    public synchronized LogSessionId a() {
        return ((a) com.google.common.base.p.s(this.b)).a;
    }

    public synchronized void b(LogSessionId logSessionId) {
        ((a) com.google.common.base.p.s(this.b)).a(logSessionId);
    }
}
