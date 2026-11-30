package com.disney.wdpro.ma.das.cms.dynamicdata;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/ma/das/cms/dynamicdata/FdsConfigDocument;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "minEnabledAppVersion", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "eligibilityCacheTimeInSeconds", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<init>", "(Ljava/lang/String;J)V", "getMinEnabledAppVersion", "()Ljava/lang/String;", "getEligibilityCacheTimeInSeconds", "()J", "ma-das-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FdsConfigDocument {
    private final long eligibilityCacheTimeInSeconds;

    @NotNull
    private final String minEnabledAppVersion;

    public FdsConfigDocument(@NotNull String str, long j) {
        Intrinsics.checkNotNullParameter(str, "minEnabledAppVersion");
        this.minEnabledAppVersion = str;
        this.eligibilityCacheTimeInSeconds = j;
    }

    public final long getEligibilityCacheTimeInSeconds() {
        return this.eligibilityCacheTimeInSeconds;
    }

    @NotNull
    public final String getMinEnabledAppVersion() {
        return this.minEnabledAppVersion;
    }
}
