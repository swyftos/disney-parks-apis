package yj;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class hi {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final wh a(wh whVar, Function0<? extends wh> function0) throws NoWhenBranchMatchedException {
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
