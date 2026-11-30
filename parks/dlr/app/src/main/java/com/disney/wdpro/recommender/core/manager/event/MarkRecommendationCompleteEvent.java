package com.disney.wdpro.recommender.core.manager.event;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.recommender.services.EmptyResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/event/MarkRecommendationCompleteEvent;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/recommender/services/EmptyResponse;", "", "itineraryItemId", "<init>", "(Ljava/lang/String;)V", "Ljava/lang/String;", "getItineraryItemId", "()Ljava/lang/String;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MarkRecommendationCompleteEvent extends t<EmptyResponse> {
    public static final int $stable = 8;

    @NotNull
    private final String itineraryItemId;

    public MarkRecommendationCompleteEvent(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "itineraryItemId");
        this.itineraryItemId = str;
    }

    @NotNull
    public final String getItineraryItemId() {
        return this.itineraryItemId;
    }
}
