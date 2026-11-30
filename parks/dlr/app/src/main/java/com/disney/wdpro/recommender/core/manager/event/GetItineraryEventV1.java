package com.disney.wdpro.recommender.core.manager.event;

import com.disney.wdpro.commons.t;
import com.disney.wdpro.recommender.services.model.V1ItineraryResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/event/GetItineraryEventV1;", "Lcom/disney/wdpro/commons/t;", "Lcom/disney/wdpro/recommender/services/model/V1ItineraryResponse;", "<init>", "()V", "", "responseCode", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetItineraryEventV1 extends t<V1ItineraryResponse> {
    public static final int $stable = 8;

    @Nullable
    private Integer responseCode;

    @Nullable
    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public final void setResponseCode(@Nullable Integer num) {
        this.responseCode = num;
    }
}
