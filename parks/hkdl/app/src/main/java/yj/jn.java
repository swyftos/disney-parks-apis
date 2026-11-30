package yj;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class jn {
    public final a9 a;
    public final bj.d b;
    public final aj.c c;

    public jn(a9 a9Var, bj.d dVar) {
        Intrinsics.checkNotNullParameter(a9Var, "eventsProvidersManager");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        this.a = a9Var;
        this.b = dVar;
        this.c = new aj.c("StartStopEventProvider");
    }

    public final synchronized void a(boolean z) {
        try {
            nh nhVar = (this.b.b(bj.c.SESSION_REPLAY_FORCE_START, false) || this.b.b(bj.c.LOCAL_SESSION_REPLAY_MODE, false)) ? nh.FORCED : nh.REGULAR;
            this.a.b(new bh(System.currentTimeMillis(), nhVar, z));
            this.c.f("Session Replay start event added: " + nhVar);
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
