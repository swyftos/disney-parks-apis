package com.disney.wdpro.ma.das.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.das.domain.type.DasGuestAccountType;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0002\u0010\b¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DasGuestAccountTypeHelper;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "getAccountType", "Lcom/disney/wdpro/ma/das/domain/type/DasGuestAccountType;", "active", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "mepSerialNumber", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "(Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/ma/das/domain/type/DasGuestAccountType;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DasGuestAccountTypeHelper {
    @NotNull
    DasGuestAccountType getAccountType(@Nullable Boolean active, @Nullable String mepSerialNumber);
}
