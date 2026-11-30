package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics;

import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionExpeditedAccess;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionFlex;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionVirtualQueue;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsConstants;
import com.disney.wdpro.ma.orion.ui.common.analytics.OrionCommonAnalyticsKt;
import com.disney.wdpro.ma.orion.ui.common.models.OrionFacilityInfo;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsEventString;
import com.disney.wdpro.ma.support.analytics.MAAnalyticsProductString;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\"\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u000e\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/analytics/PamPurchasedEntitlementHalfStackProductStringHelper;", "", "<init>", "()V", "getExpeditedAccessProductString", "", "ea", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionExpeditedAccess;", "facilityInfo", "Lcom/disney/wdpro/ma/orion/ui/common/models/OrionFacilityInfo;", "partySize", "", "getFlexProductString", "flex", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "getVQProductString", "vq", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionVirtualQueue;", "getVQEvents", "Lcom/disney/wdpro/ma/support/analytics/MAAnalyticsEventString;", "getFlexEvents", "getExpeditedAccessEvents", "Companion", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PamPurchasedEntitlementHalfStackProductStringHelper {
    public static final int $stable = 0;

    @NotNull
    private static final String PRODUCT_CATEGORY_DINE_IN = "dine";

    @NotNull
    private static final String PRODUCT_CATEGORY_EXPEDITED_ACCESS = "EA";

    @NotNull
    public static final String PRODUCT_CATEGORY_GENIE_PLUS = "gplus";

    @NotNull
    private static final String PRODUCT_CATEGORY_MOBILE_ORDER = "pre";

    @NotNull
    private static final String PRODUCT_CATEGORY_STANDBY = "SB";

    @NotNull
    private static final String PRODUCT_CATEGORY_VIRTUAL_QUEUE = "VQ";

    @Inject
    public PamPurchasedEntitlementHalfStackProductStringHelper() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getExpeditedAccessEvents$lambda$0(String str, MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent(OrionCommonAnalyticsConstants.EVENT_140_ACCOUNT_HOLDER_INCLUDED, "1");
        builder.addEvent("event276", str);
        builder.addEvent("event227", "1");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getExpeditedAccessProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, String str, OrionExpeditedAccess orionExpeditedAccess, int i, MAAnalyticsProductString.Builder builder) {
        String str2;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar(str);
        LocalTime availableTime = orionExpeditedAccess.getAvailableTime();
        if (availableTime == null || (str2 = availableTime.format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT))) == null) {
            str2 = "";
        }
        builder.addConversionVar("eVar101=:" + str2);
        builder.addConversionVar("eVar104=" + i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFlexEvents$lambda$0(MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event104", "1");
        builder.addEvent("event227", "1");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getFlexProductString$lambda$0(MAAnalyticsEventString mAAnalyticsEventString, String str, LocalTime localTime, int i, MAAnalyticsProductString.Builder builder) {
        String str2;
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar(str);
        if (localTime == null || (str2 = localTime.format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT))) == null) {
            str2 = "";
        }
        builder.addConversionVar("eVar101=:" + str2);
        builder.addConversionVar("eVar104=" + i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getVQEvents$lambda$0(MAAnalyticsEventString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$create");
        builder.addEvent("event227", "1");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getVQProductString$lambda$0$0(MAAnalyticsEventString mAAnalyticsEventString, String str, String str2, int i, MAAnalyticsProductString.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "$this$createProductString");
        builder.addEvents(mAAnalyticsEventString);
        builder.addConversionVar(str);
        builder.addConversionVar("eVar101=" + str2);
        builder.addConversionVar("eVar104=" + i);
        return Unit.INSTANCE;
    }

    @NotNull
    public final MAAnalyticsEventString getExpeditedAccessEvents(@NotNull OrionExpeditedAccess ea) {
        Intrinsics.checkNotNullParameter(ea, "ea");
        String price = ea.getPrice();
        if (price == null) {
            price = "0";
        }
        final String str = String.format("%.02f", Arrays.copyOf(new Object[]{Float.valueOf(Float.parseFloat(StringsKt.replace$default(StringsKt.removePrefix(price, "$"), ",", "", false, 4, (Object) null)))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.c
            public final Object invoke(Object obj) {
                return PamPurchasedEntitlementHalfStackProductStringHelper.getExpeditedAccessEvents$lambda$0(str, (MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @Nullable
    public final String getExpeditedAccessProductString(@NotNull final OrionExpeditedAccess ea, @NotNull OrionFacilityInfo facilityInfo, final int partySize) {
        Intrinsics.checkNotNullParameter(ea, "ea");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        String productId = ea.getProductId();
        LocalTime availableTime = ea.getAvailableTime();
        final String eVar36 = OrionCommonAnalyticsKt.getEVar36(facilityInfo);
        if (!ea.isAvailable() || productId == null || availableTime == null) {
            return null;
        }
        final MAAnalyticsEventString expeditedAccessEvents = getExpeditedAccessEvents(ea);
        String price = ea.getPrice();
        if (price == null) {
            price = "0";
        }
        String str = String.format("%.02f", Arrays.copyOf(new Object[]{Float.valueOf(Float.parseFloat(StringsKt.replace$default(StringsKt.removePrefix(price, "$"), ",", "", false, 4, (Object) null)))}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return MAAnalyticsProductString.Companion.createProductString("EA", productId, partySize, str, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.a
            public final Object invoke(Object obj) {
                return PamPurchasedEntitlementHalfStackProductStringHelper.getExpeditedAccessProductString$lambda$0(expeditedAccessEvents, eVar36, ea, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }).toString();
    }

    @NotNull
    public final MAAnalyticsEventString getFlexEvents() {
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.e
            public final Object invoke(Object obj) {
                return PamPurchasedEntitlementHalfStackProductStringHelper.getFlexEvents$lambda$0((MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @NotNull
    public final String getFlexProductString(@NotNull OrionFlex flex, @NotNull OrionFacilityInfo facilityInfo, final int partySize) {
        Intrinsics.checkNotNullParameter(flex, "flex");
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        final LocalTime nextAvailableTime = flex.getNextAvailableTime();
        final String eVar36 = OrionCommonAnalyticsKt.getEVar36(facilityInfo);
        final MAAnalyticsEventString flexEvents = getFlexEvents();
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, "gplus", facilityInfo.getId(), partySize, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.d
            public final Object invoke(Object obj) {
                return PamPurchasedEntitlementHalfStackProductStringHelper.getFlexProductString$lambda$0(flexEvents, eVar36, nextAvailableTime, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }

    @NotNull
    public final MAAnalyticsEventString getVQEvents() {
        return MAAnalyticsEventString.Companion.create(new Function1() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.b
            public final Object invoke(Object obj) {
                return PamPurchasedEntitlementHalfStackProductStringHelper.getVQEvents$lambda$0((MAAnalyticsEventString.Builder) obj);
            }
        });
    }

    @Nullable
    public final String getVQProductString(@Nullable OrionVirtualQueue vq, @NotNull OrionFacilityInfo facilityInfo, final int partySize) {
        final String str;
        Intrinsics.checkNotNullParameter(facilityInfo, "facilityInfo");
        if (vq == null) {
            return null;
        }
        final String eVar36 = OrionCommonAnalyticsKt.getEVar36(facilityInfo);
        if (vq.getWaitTime() != null) {
            str = "Estimated Wait: " + vq.getWaitTime() + ":";
        } else {
            str = "";
        }
        final MAAnalyticsEventString vQEvents = getVQEvents();
        return MAAnalyticsProductString.Companion.createProductString$default(MAAnalyticsProductString.Companion, PRODUCT_CATEGORY_VIRTUAL_QUEUE, facilityInfo.getId(), partySize, (String) null, new Function1() { // from class: com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.analytics.f
            public final Object invoke(Object obj) {
                return PamPurchasedEntitlementHalfStackProductStringHelper.getVQProductString$lambda$0$0(vQEvents, eVar36, str, partySize, (MAAnalyticsProductString.Builder) obj);
            }
        }, 8, (Object) null).toString();
    }
}
