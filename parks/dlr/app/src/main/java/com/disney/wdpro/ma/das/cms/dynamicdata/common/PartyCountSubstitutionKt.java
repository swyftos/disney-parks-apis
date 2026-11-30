package com.disney.wdpro.ma.das.cms.dynamicdata.common;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u001a\u0014\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"PARTY_COUNT_PLACEHOLDER", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "GUEST_COUNT_PLACEHOLDER", "substitutingPartyCount", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "partySize", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "substitutingPartyCountInString", "ma-das-cms_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class PartyCountSubstitutionKt {

    @NotNull
    public static final String GUEST_COUNT_PLACEHOLDER = "{guestCount}";

    @NotNull
    public static final String PARTY_COUNT_PLACEHOLDER = "{partyCount}";

    @NotNull
    public static final TextWithAccessibility substitutingPartyCount(@NotNull TextWithAccessibility textWithAccessibility, int i) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "<this>");
        return new TextWithAccessibility(substitutingPartyCountInString(textWithAccessibility.getText(), i), substitutingPartyCountInString(textWithAccessibility.getAccessibilityText(), i));
    }

    private static final String substitutingPartyCountInString(String str, int i) {
        return StringsKt.replace$default(StringsKt.replace$default(str, PARTY_COUNT_PLACEHOLDER, String.valueOf(i), false, 4, (Object) null), GUEST_COUNT_PLACEHOLDER, String.valueOf(i), false, 4, (Object) null);
    }
}
