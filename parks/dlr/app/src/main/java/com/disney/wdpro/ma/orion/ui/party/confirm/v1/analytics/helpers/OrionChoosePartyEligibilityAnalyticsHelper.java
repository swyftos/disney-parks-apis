package com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers;

import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalytics;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.orion.ui.party.confirm.v1.analytics.helpers.OrionChoosePartyEligibilityAnalyticsHelper;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b¢\u0006\u0004\b\u000b\u0010\fJY\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyEligibilityAnalyticsHelper;", "Lcom/disney/wdpro/ma/orion/ui/common/analytics/OrionCommonAnalytics;", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "<init>", "(Lcom/disney/wdpro/analytics/k;)V", "", "callingClassName", "", "contextMap", "", "trackStateIneligibleGuestScreenLoad", "(Ljava/lang/String;Ljava/util/Map;)V", "parkName", "bookingWindow", "pageDetailname", "alertTitle", "alertMessage", "conflictMessage", "productId", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "orionFacilityInfo", "getStateIneligibleGuestScreenLoadContextMap", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;)Ljava/util/Map;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOrionChoosePartyEligibilityAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrionChoosePartyEligibilityAnalyticsHelper.kt\ncom/disney/wdpro/ma/orion/ui/party/confirm/v1/analytics/helpers/OrionChoosePartyEligibilityAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,53:1\n1#2:54\n*E\n"})
public final class OrionChoosePartyEligibilityAnalyticsHelper extends OrionCommonAnalytics {
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public OrionChoosePartyEligibilityAnalyticsHelper(@NotNull k kVar) {
        super(kVar);
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getStateIneligibleGuestScreenLoadContextMap$lambda$0(OrionFacilityInfo orionFacilityInfo, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addConversionVar("eVar36=:" + orionFacilityInfo.getType());
        return Unit.INSTANCE;
    }

    @NotNull
    public final Map<String, String> getStateIneligibleGuestScreenLoadContextMap(@NotNull String parkName, @NotNull String bookingWindow, @NotNull String pageDetailname, @NotNull String alertTitle, @NotNull String alertMessage, @NotNull String conflictMessage, @NotNull String productId, @NotNull final OrionFacilityInfo orionFacilityInfo) {
        Intrinsics.checkNotNullParameter(parkName, "parkName");
        Intrinsics.checkNotNullParameter(bookingWindow, "bookingWindow");
        Intrinsics.checkNotNullParameter(pageDetailname, "pageDetailname");
        Intrinsics.checkNotNullParameter(alertTitle, "alertTitle");
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        Intrinsics.checkNotNullParameter(conflictMessage, "conflictMessage");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(orionFacilityInfo, "orionFacilityInfo");
        Map<String, String> mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PARK_NAME, parkName), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_BOOKING_WINDOW, bookingWindow), TuplesKt.to("&&products", MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "EA", productId, 1, (String) null, new Function1() { // from class: v10.a
            public final Object invoke(Object obj) {
                return OrionChoosePartyEligibilityAnalyticsHelper.getStateIneligibleGuestScreenLoadContextMap$lambda$0(orionFacilityInfo, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString()), TuplesKt.to(OrionCommonAnalyticsConstants.KEY_PAGE_DETAIL_NAME, pageDetailname), TuplesKt.to("alert.title", alertTitle), TuplesKt.to("alert.message", alertMessage), TuplesKt.to("conflict.message", conflictMessage)});
        String id = orionFacilityInfo.getId();
        if (id.length() <= 0) {
            id = null;
        }
        if (id != null) {
            mapMutableMapOf.put(OrionCommonAnalyticsConstants.KEY_ONE_SOURCE_ID, id);
        }
        return mapMutableMapOf;
    }

    public final void trackStateIneligibleGuestScreenLoad(@NotNull String callingClassName, @NotNull Map<String, String> contextMap) {
        Intrinsics.checkNotNullParameter(callingClassName, "callingClassName");
        Intrinsics.checkNotNullParameter(contextMap, "contextMap");
        getAnalyticsHelper().d("commerce/experience/expeditedaccess/book/nsf_gate", callingClassName, contextMap);
    }
}
