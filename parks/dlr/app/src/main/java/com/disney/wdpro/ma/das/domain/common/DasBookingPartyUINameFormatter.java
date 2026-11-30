package com.disney.wdpro.ma.das.domain.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/common/DasBookingPartyUINameFormatter;", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestDisplayedTextFormatter;", "<init>", "()V", "formatDisplayedText", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "qualifierContent", "Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;", "displayedText", "isActiveAccountHolder", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "isPrimary", "hideLoggedInUserQualifier", "(Lcom/disney/wdpro/ma/das/domain/common/DasGuestQualifierContent;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Z)Ljava/lang/String;", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DasBookingPartyUINameFormatter implements DasGuestDisplayedTextFormatter {
    @Inject
    public DasBookingPartyUINameFormatter() {
    }

    @Override // com.disney.wdpro.ma.das.domain.common.DasGuestDisplayedTextFormatter
    @NotNull
    public String formatDisplayedText(@NotNull DasGuestQualifierContent qualifierContent, @Nullable String displayedText, @Nullable Boolean isActiveAccountHolder, @Nullable Boolean isPrimary, boolean hideLoggedInUserQualifier) {
        String string;
        String strReplace$default;
        Intrinsics.checkNotNullParameter(qualifierContent, "qualifierContent");
        boolean zBooleanValue = isActiveAccountHolder != null ? isActiveAccountHolder.booleanValue() : false;
        String str = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        if (displayedText == null || (strReplace$default = StringsKt.replace$default(displayedText, " (Me)", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, false, 4, (Object) null)) == null || (string = StringsKt.trim(strReplace$default).toString()) == null) {
            string = ItineraryCacheAnalyticsUtils.EMPTY_FIELD;
        }
        if (zBooleanValue && !hideLoggedInUserQualifier) {
            str = " " + qualifierContent.getLoggedInUserQualifier();
        }
        return string + str;
    }
}
