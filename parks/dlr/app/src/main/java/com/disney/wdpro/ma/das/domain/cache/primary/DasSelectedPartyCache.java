package com.disney.wdpro.ma.das.domain.cache.primary;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0006\u0010\u0006\u001a\u00020\u0007H¦@¢\u0006\u0002\u0010\bJ\"\u0010\t\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0007`\u0005H¦@¢\u0006\u0002\u0010\nJ\b\u0010\u000b\u001a\u00020\fH&¨\u0006\rÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/cache/primary/DasSelectedPartyCache;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "setSelectedPrimaryId", "Lcom/disney/wdpro/ma/support/core/result/Result;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "id", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSelectedPrimaryId", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "invalidate", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DasSelectedPartyCache {
    @Nullable
    Object getSelectedPrimaryId(@NotNull Continuation<? super Result<String>> continuation);

    void invalidate();

    @Nullable
    Object setSelectedPrimaryId(@NotNull String str, @NotNull Continuation<? super Result<Boolean>> continuation);
}
