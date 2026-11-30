package com.disney.wdpro.ma.das.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J;\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\bH&¢\u0006\u0002\u0010\u000b¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DasGuestDisplayedTextFormatter;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "formatDisplayedText", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "qualifierContent", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;", "displayedText", "isActiveAccountHolder", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isPrimary", "hideLoggedInUserQualifier", "(Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Z)Ljava/lang/String;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DasGuestDisplayedTextFormatter {
    @NotNull
    String formatDisplayedText(@NotNull DasGuestQualifierContent qualifierContent, @Nullable String displayedText, @Nullable Boolean isActiveAccountHolder, @Nullable Boolean isPrimary, boolean hideLoggedInUserQualifier);
}
