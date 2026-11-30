package ak;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class z9 implements f7 {
    public long a;

    @Override // ak.f7
    public final void a(@NotNull da daVar) {
        Intrinsics.checkNotNullParameter(daVar, "event");
        if (daVar.a() > this.a) {
            this.a = daVar.a();
        }
    }

    @Override // ak.f7
    public final void a() {
        this.a = 0L;
    }
}
