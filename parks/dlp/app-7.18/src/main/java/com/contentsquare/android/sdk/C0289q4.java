package com.contentsquare.android.sdk;

import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.contentsquare.android.sdk.q4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
public final class C0289q4 implements J7 {

    @NotNull
    public final N4 a;

    public C0289q4(@NotNull N4 n4) {
        Intrinsics.checkNotNullParameter(n4, "samplingMode");
        this.a = n4;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.contentsquare.android.sdk.J7
    @NotNull
    public final Pair<String, String> a() throws NoWhenBranchMatchedException {
        String str;
        int iOrdinal = this.a.ordinal();
        if (iOrdinal == 0) {
            str = "5";
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            str = "7";
        }
        return TuplesKt.to("rt", str);
    }
}
