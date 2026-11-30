package yj;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class km {
    public static final aj.c a = new aj.c("SessionReplayRules");

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final xj a(xj xjVar, String str, Function0<? extends xj> function0) throws NoWhenBranchMatchedException {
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
