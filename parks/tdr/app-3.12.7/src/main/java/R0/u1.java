package R0;

import M0.C1466a;
import android.media.metrics.LogSessionId;
import java.util.Objects;

/* JADX INFO: compiled from: PlayerId.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class u1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final u1 f10455d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f10457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f10458c;

    /* JADX INFO: compiled from: PlayerId.java */
    private static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f10459b = new a(LogSessionId.LOG_SESSION_ID_NONE);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final LogSessionId f10460a;

        public a(LogSessionId logSessionId) {
            this.f10460a = logSessionId;
        }
    }

    static {
        f10455d = M0.G.f7399a < 31 ? new u1("") : new u1(a.f10459b, "");
    }

    public u1(String str) {
        C1466a.g(M0.G.f7399a < 31);
        this.f10456a = str;
        this.f10457b = null;
        this.f10458c = new Object();
    }

    public LogSessionId a() {
        return ((a) C1466a.e(this.f10457b)).f10460a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        return Objects.equals(this.f10456a, u1Var.f10456a) && Objects.equals(this.f10457b, u1Var.f10457b) && Objects.equals(this.f10458c, u1Var.f10458c);
    }

    public int hashCode() {
        return Objects.hash(this.f10456a, this.f10457b, this.f10458c);
    }

    public u1(LogSessionId logSessionId, String str) {
        this(new a(logSessionId), str);
    }

    private u1(a aVar, String str) {
        this.f10457b = aVar;
        this.f10456a = str;
        this.f10458c = new Object();
    }
}
