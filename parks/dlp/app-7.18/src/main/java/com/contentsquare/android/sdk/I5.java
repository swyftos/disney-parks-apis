package com.contentsquare.android.sdk;

import ch.qos.logback.core.CoreConstants;
import com.contentsquare.android.core.features.logging.Logger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class I5 {

    @NotNull
    public static final Logger a = new Logger("SessionReplayRules");

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final L4 a(@NotNull L4 l4, @NotNull String str, @NotNull Function0<? extends L4> function0) throws NoWhenBranchMatchedException {
        L4 l5;
        String str2;
        Intrinsics.checkNotNullParameter(l4, "<this>");
        Intrinsics.checkNotNullParameter(str, "ruleName");
        Intrinsics.checkNotNullParameter(function0, "rule");
        int iOrdinal = l4.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            l5 = l4;
        } else if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                throw new NoWhenBranchMatchedException();
            }
            l5 = l4;
        } else {
            l5 = (L4) function0.invoke();
        }
        Intrinsics.checkNotNullParameter(str, "ruleName");
        Intrinsics.checkNotNullParameter(l4, "input");
        Intrinsics.checkNotNullParameter(l5, "output");
        if (l4 == L4.EVALUATE) {
            int iOrdinal2 = l5.ordinal();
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
            a.d("-> " + StringsKt.padEnd(str, 30, CoreConstants.DOT) + " applied, " + str2 + ' ');
        }
        return l5;
    }
}
