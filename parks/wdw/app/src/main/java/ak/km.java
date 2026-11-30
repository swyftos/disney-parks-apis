package ak;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class km {

    @NotNull
    public static final cj.c a = new cj.c("SessionReplayRules");

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final xj a(@NotNull xj xjVar, @NotNull String str, @NotNull Function0<? extends xj> function0) throws NoWhenBranchMatchedException {
        xj xjVar2;
        String str2;
        Intrinsics.checkNotNullParameter(xjVar, "<this>");
        Intrinsics.checkNotNullParameter(str, "ruleName");
        Intrinsics.checkNotNullParameter(function0, "rule");
        int iOrdinal = xjVar.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            xjVar2 = xjVar;
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            xjVar2 = xjVar;
        } else {
            xjVar2 = (xj) function0.invoke();
        }
        Intrinsics.checkNotNullParameter(str, "ruleName");
        Intrinsics.checkNotNullParameter(xjVar, "input");
        Intrinsics.checkNotNullParameter(xjVar2, "output");
        if (xjVar == xj.EVALUATE) {
            int iOrdinal2 = xjVar2.ordinal();
            if (iOrdinal2 == 0) {
                str2 = "session replay will start.";
            } else if (iOrdinal2 == 1) {
                str2 = "session replay will stop.";
            } else if (iOrdinal2 == 2) {
                str2 = "continue evaluate.";
            } else {
                if (iOrdinal2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                str2 = "breaking the rule chain.";
            }
            a.f("-> " + StringsKt.padEnd(str, 30, '.') + " applied, " + str2 + ' ');
        }
        return xjVar2;
    }
}
