package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class l0 implements dj.d.b {

    @NotNull
    public final dj.d a;

    @NotNull
    public final cj.c b;

    @NotNull
    public q c;

    @Nullable
    public Object d;

    public l0(dj.d dVar) {
        cj.c cVar = new cj.c("SessionStateManager");
        Intrinsics.checkNotNullParameter(dVar, "preferencesStore");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        this.a = dVar;
        this.b = cVar;
        this.c = new q(1L, 1L, 0);
        dVar.n(this);
        this.c = new q(dVar.d(dj.c.SESSION_ID, 1), dVar.d(dj.c.SCREEN_NUMBER, 0), 0);
        cVar.f("Updated state: sessionId = " + this.c.a + ", screenNumber = " + this.c.b);
    }

    @NotNull
    public final synchronized q a() {
        q qVar;
        qVar = this.c;
        return new q(qVar.a, qVar.b, qVar.c);
    }

    /* JADX WARN: Type inference failed for: r12v6, types: [ak.b0, java.lang.Object] */
    @Override // dj.d.b
    public final void l(@NotNull dj.c cVar) {
        Intrinsics.checkNotNullParameter(cVar, "key");
        dj.c cVar2 = dj.c.SCREEN_NUMBER;
        if (cVar == cVar2) {
            synchronized (this) {
                try {
                    long jD = this.a.d(cVar2, 0);
                    if (jD > 0) {
                        q qVar = this.c;
                        long j = qVar.b;
                        if (jD != j) {
                            q qVar2 = new q(qVar.a, j, 1);
                            ?? r12 = this.d;
                            if (r12 != 0) {
                                r12.d(qVar2);
                            }
                            this.c = new q(this.c.a, jD, 0);
                            this.b.f("Updated state: sessionId = " + this.c.a + ", screenNumber = " + this.c.b);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
