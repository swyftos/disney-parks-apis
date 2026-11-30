package com.disney.wdpro.ma.das.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J]\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00032\b\u0010\n\u001a\u0004\u0018\u00010\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0003H&¢\u0006\u0002\u0010\u000f¨\u0006\u0010À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DasGuestNameFormatter;", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestDisplayedTextFormatter;", "formatFullName", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "usesAdmissionTypeIcons", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "guestId", "qualifierContent", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;", "firstName", "lastName", "isActiveAccountHolder", "isPrimary", "isDLR", "idEndingLabel", "(ZLjava/lang/String;Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;ZLjava/lang/String;)Ljava/lang/String;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface DasGuestNameFormatter extends DasGuestDisplayedTextFormatter {
    @NotNull
    String formatFullName(boolean usesAdmissionTypeIcons, @NotNull String guestId, @NotNull DasGuestQualifierContent qualifierContent, @Nullable String firstName, @Nullable String lastName, @Nullable Boolean isActiveAccountHolder, @Nullable Boolean isPrimary, boolean isDLR, @NotNull String idEndingLabel);
}
