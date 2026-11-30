package ak;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class hi {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final wh a(@NotNull wh whVar, @NotNull Function0<? extends wh> function0) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(whVar, "<this>");
        Intrinsics.checkNotNullParameter(function0, "rule");
        if (whVar instanceof wh.c ? true : whVar instanceof wh.b) {
            return whVar;
        }
        if (Intrinsics.areEqual(whVar, wh.a.a)) {
            return (wh) function0.invoke();
        }
        throw new NoWhenBranchMatchedException();
    }
}
