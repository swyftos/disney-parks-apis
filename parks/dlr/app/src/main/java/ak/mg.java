package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class mg implements ek {

    @NotNull
    public final jb a;

    @NotNull
    public final dj.d b;

    @NotNull
    public final s7.e c;

    @Nullable
    public hj d;

    @Nullable
    public fi e;

    public mg(@NotNull jb jbVar, @NotNull dj.d dVar, @NotNull s7.e eVar) {
        Intrinsics.checkNotNullParameter(jbVar, "liveActivityProvider");
        Intrinsics.checkNotNullParameter(dVar, "preferenceStore");
        Intrinsics.checkNotNullParameter(eVar, "onExplanationDismissed");
        this.a = jbVar;
        this.b = dVar;
        this.c = eVar;
    }

    @Override // ak.ek
    public final void a(@NotNull fi fiVar) {
        Intrinsics.checkNotNullParameter(fiVar, "callback");
        this.e = fiVar;
    }

    @Override // ak.ek
    public final void a() {
        this.c.invoke();
        this.d = null;
        this.e = null;
    }
}
