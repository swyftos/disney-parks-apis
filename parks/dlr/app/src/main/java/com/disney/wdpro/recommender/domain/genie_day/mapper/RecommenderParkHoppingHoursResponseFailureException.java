package com.disney.wdpro.recommender.domain.genie_day.mapper;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/recommender/domain/genie_day/mapper/RecommenderParkHoppingHoursResponseFailureException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "field", "", "<init>", "(Ljava/lang/String;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class RecommenderParkHoppingHoursResponseFailureException extends Exception {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecommenderParkHoppingHoursResponseFailureException(@NotNull String str) {
        super(str + " was null in ParkHoppingHours response");
        Intrinsics.checkNotNullParameter(str, "field");
    }
}
