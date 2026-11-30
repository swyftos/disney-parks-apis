package com.disney.wdpro.recommender.core.viewmodels.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/MarkRecommendationCompleteAttempt;", "", "itineraryItemId", "", "error", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getItineraryItemId", "()Ljava/lang/String;", "getError", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MarkRecommendationCompleteAttempt {
    public static final int $stable = 0;

    @Nullable
    private final String error;

    @NotNull
    private final String itineraryItemId;

    public MarkRecommendationCompleteAttempt(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkNotNullParameter(str, "itineraryItemId");
        this.itineraryItemId = str;
        this.error = str2;
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @NotNull
    public final String getItineraryItemId() {
        return this.itineraryItemId;
    }

    public /* synthetic */ MarkRecommendationCompleteAttempt(String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : str2);
    }
}
