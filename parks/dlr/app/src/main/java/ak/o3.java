package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class o3 implements f7 {
    public boolean a;

    @Override // ak.f7
    public final void a(@NotNull da daVar) {
        Intrinsics.checkNotNullParameter(daVar, "event");
    }

    @Override // ak.f7
    public final void a() {
        this.a = false;
    }
}
