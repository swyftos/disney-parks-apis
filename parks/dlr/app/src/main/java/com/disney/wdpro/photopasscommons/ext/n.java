package com.disney.wdpro.photopasscommons.ext;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002*\u00020\u00002\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"", "sub", "Lkotlin/Pair;", "", "a", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/Pair;", "photopasscommons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class n {
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public static final Pair<Integer, Integer> a(@NotNull String str, @Nullable String str2) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str2 == null || str2.length() == 0) {
            return new Pair<>(-1, -1);
        }
        int iIndexOf$default = StringsKt.indexOf$default(str, str2, 0, false, 6, (Object) null);
        boolean z = iIndexOf$default != -1;
        if (z) {
            return new Pair<>(Integer.valueOf(iIndexOf$default), Integer.valueOf(iIndexOf$default + str2.length()));
        }
        if (z) {
            throw new NoWhenBranchMatchedException();
        }
        return new Pair<>(-1, -1);
    }
}
