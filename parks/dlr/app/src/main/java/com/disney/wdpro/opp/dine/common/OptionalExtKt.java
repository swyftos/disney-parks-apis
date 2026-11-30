package com.disney.wdpro.opp.dine.common;

import com.google.common.base.p;
import java.util.Optional;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {OppStringUtils.EMPTY_STRING, "T", "Lcom/google/common/base/p;", "Ljava/util/Optional;", "toJavaUtil", "(Lcom/google/common/base/p;)Ljava/util/Optional;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class OptionalExtKt {
    @NotNull
    public static final <T> Optional<T> toJavaUtil(@NotNull p<T> pVar) {
        Optional<T> optionalEmpty;
        String str;
        Intrinsics.checkNotNullParameter(pVar, "<this>");
        if (pVar.d()) {
            optionalEmpty = Optional.of(pVar.c());
            str = "of(...)";
        } else {
            optionalEmpty = Optional.empty();
            str = "empty(...)";
        }
        Intrinsics.checkNotNullExpressionValue(optionalEmpty, str);
        return optionalEmpty;
    }
}
