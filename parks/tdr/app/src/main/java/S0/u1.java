package S0;

import N0.C0574a;
import android.media.metrics.LogSessionId;
import java.util.Objects;

/* JADX INFO: compiled from: PlayerId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class u1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u1 f4149d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f4152c;

    /* JADX INFO: compiled from: PlayerId.java */
    private static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f4153b = new a(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LogSessionId f4154a;

        public a(LogSessionId logSessionId) {
            this.f4154a = logSessionId;
        }
    }

    static {
        f4149d = N0.G.f3052a < 31 ? new u1("") : new u1(a.f4153b, "");
    }

    public u1(String str) {
        C0574a.g(N0.G.f3052a < 31);
        this.f4150a = str;
        this.f4151b = null;
        this.f4152c = new Object();
    }

    public LogSessionId a() {
        return ((a) C0574a.e(this.f4151b)).f4154a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return Objects.equals(this.f4150a, u1Var.f4150a) && Objects.equals(this.f4151b, u1Var.f4151b) && Objects.equals(this.f4152c, u1Var.f4152c);
    }

    public int hashCode() {
        return Objects.hash(this.f4150a, this.f4151b, this.f4152c);
    }

    public u1(LogSessionId logSessionId, String str) {
        this(new a(logSessionId), str);
    }

    private u1(a aVar, String str) {
        this.f4151b = aVar;
        this.f4150a = str;
        this.f4152c = new Object();
    }
}
