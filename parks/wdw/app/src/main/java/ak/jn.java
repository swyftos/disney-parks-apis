package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class jn {

    @NotNull
    public final a9 a;

    @NotNull
    public final dj.d b;

    @NotNull
    public final cj.c c;

    public jn(@NotNull a9 a9Var, @NotNull dj.d dVar) {
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = a9Var;
        this.b = dVar;
        this.c = new cj.c("StartStopEventProvider");
    }

    public final synchronized void a(boolean z) {
        try {
            nh nhVar = (this.b.b(dj.c.SESSION_REPLAY_FORCE_START, false) || this.b.b(dj.c.LOCAL_SESSION_REPLAY_MODE, false)) ? nh.FORCED : nh.REGULAR;
            this.a.b(new bh(System.currentTimeMillis(), nhVar, z));
            this.c.f("Session Replay start event added: " + nhVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
