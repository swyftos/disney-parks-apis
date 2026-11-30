package com.disney.wdpro.ma.das.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DasGuestMepSerialNumberValidator;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isValid", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "mepSerialNumber", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DasGuestMepSerialNumberValidator {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
        @Deprecated
        public static boolean isValid(@NotNull DasGuestMepSerialNumberValidator dasGuestMepSerialNumberValidator, @Nullable String str) {
            return DasGuestMepSerialNumberValidator.super.isValid(str);
        }
    }

    default boolean isValid(@Nullable String mepSerialNumber) {
        if (mepSerialNumber == null) {
            return false;
        }
        try {
            return Integer.parseInt(mepSerialNumber) != 0;
        } catch (NumberFormatException unused) {
            return false;
        }
    }
}
