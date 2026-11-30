package com.disney.wdpro.recommender.domain.genie_day.mapper;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderUnsupportedServiceValueException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "field", "", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getField", "()Ljava/lang/String;", "getValue", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderUnsupportedServiceValueException extends Exception {
    public static final int $stable = 8;

    @NotNull
    private final String field;

    @Nullable
    private final String value;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommenderUnsupportedServiceValueException(@NotNull String str, @Nullable String str2) {
        super("The value " + str2 + " sent by the backend in the field " + str + " is not supported");
        Intrinsics.checkNotNullParameter(str, "field");
        this.field = str;
        this.value = str2;
    }

    @NotNull
    public final String getField() {
        return this.field;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }
}
