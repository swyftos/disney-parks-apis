package com.disney.wdpro.commercecheckout.analytics.managers;

import com.disney.wdpro.analytics.i;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.model.AnalyticsData;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData;
import com.disney.wdpro.commercecheckout.analytics.TrackActions;
import com.disney.wdpro.commercecheckout.ui.fragments.AnalyticsConfiguration;
import com.disney.wdpro.commercecheckout.util.StringUtils;
import com.disney.wdpro.profile_ui.utils.ResidencyVerificationStatus;
import com.google.common.base.y;
import com.google.common.collect.q1;
import java.util.HashMap;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ReviewAndPurchaseAnalyticsHelper {
    private static final String LOADING_TIME_FORMAT = "%.3f";
    private final AnalyticsConfiguration analyticsConfiguration;
    private final AnalyticsData analyticsData;
    private final k analyticsHelper;
    private final o crashHelper;
    private Map<String, Map<String, Object>> timedActionDataMap = q1.t();

    /* JADX INFO: renamed from: com.disney.wdpro.commercecheckout.analytics.managers.ReviewAndPurchaseAnalyticsHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus;

        static {
            int[] iArr = new int[ResidencyVerificationStatus.values().length];
            $SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus = iArr;
            try {
                iArr[ResidencyVerificationStatus.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus[ResidencyVerificationStatus.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus[ResidencyVerificationStatus.CANCEL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ReviewAndPurchaseAnalyticsHelper(k kVar, AnalyticsConfiguration analyticsConfiguration, CheckoutBody checkoutBody, o oVar, AnalyticsConfiguration analyticsConfiguration2) {
        this.analyticsConfiguration = analyticsConfiguration;
        this.analyticsHelper = kVar;
        this.crashHelper = oVar;
        if (checkoutBody instanceof AnalyticsData) {
            this.analyticsData = (AnalyticsData) checkoutBody;
            return;
        }
        throw new ClassCastException(CheckoutBody.class.getSimpleName() + " should implement " + AnalyticsData.class.getSimpleName());
    }

    private Map<String, Object> buildNewRelicMap(Map.Entry<String, Object>[] entryArr, String str, String str2, String str3) {
        HashMap mapT = q1.t();
        if (!y.b(str)) {
            mapT.put("callingPageName", str);
        }
        if (y.b(str2)) {
            mapT.put("state", str3);
            mapT.put("eventName", "TrackState");
        } else {
            mapT.put("action", str2);
            mapT.put("eventName", "TrackAction");
        }
        for (Map.Entry<String, Object> entry : entryArr) {
            mapT.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return mapT;
    }

    @NotNull
    private i getAnalyticsContextDataBuilderWithLinkCategory() {
        i iVar = new i(false);
        iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        return iVar;
    }

    @NotNull
    private i getBaseAnalyticsContextDataBuilder() {
        i iVar = new i(false);
        iVar.d(AnalyticsContextData.getProductString(this.analyticsData.getProductString()));
        if ("TktSales".equals(this.analyticsConfiguration.getLinkCategory())) {
            iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory() + AnalyticsContextData.PAGE_DETAIL_CONFIRM_AND_PURCHASE);
        } else {
            iVar.c(AnalyticsContextData.LINK_CATEGORY, this.analyticsConfiguration.getLinkCategory());
        }
        iVar.d(AnalyticsContextData.LINK_STORE_CONSUMER);
        iVar.d(AnalyticsContextData.getPartySize(this.analyticsData.getPartySize()));
        iVar.d(AnalyticsContextData.getPartyMakeup(this.analyticsData.getPartyMakeup()));
        iVar.d(AnalyticsContextData.getTicketDays(this.analyticsData.getTicketDays()));
        iVar.d(AnalyticsContextData.getAffiliation(StringUtils.join(StringUtils.COMMA_SPACE_DELIMITER, this.analyticsData.getTicketOrderItemAffiliations())));
        return AnalyticsContextData.formatAnalyticsExtras(this.analyticsData.getAnalyticsExtras(), iVar);
    }

    public void clearMapForAction(String str) {
        this.timedActionDataMap.remove(str);
    }

    public i getADBInternalActionActionBuilder(String str) {
        i iVar = new i(false);
        iVar.c(TrackActions.LTTV_AMOUNT_KEY, str);
        iVar.c(TrackActions.LTV_INCREASE_KEY, str);
        iVar.c(TrackActions.TICKET_PURCHASE_KEY, AnalyticsContextData.NUMBER_ONE);
        return iVar;
    }

    public String getResidentValidationEntryValue(boolean z, ResidencyVerificationStatus residencyVerificationStatus) {
        if (!z) {
            return TrackActions.EXISTS;
        }
        if (residencyVerificationStatus == null) {
            return null;
        }
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus[residencyVerificationStatus.ordinal()];
        if (i == 1) {
            return TrackActions.SUCCESS;
        }
        if (i == 2) {
            return TrackActions.FAIL;
        }
        if (i != 3) {
            return null;
        }
        return "cancel";
    }

    public i getTrackAddPassholderDetails() {
        return getAnalyticsContextDataBuilderWithLinkCategory();
    }

    public i getTrackEditPassholderDetails() {
        return getAnalyticsContextDataBuilderWithLinkCategory();
    }

    public i getTrackPurchaseActionBuilder(String str) {
        i baseAnalyticsContextDataBuilder = getBaseAnalyticsContextDataBuilder();
        if (str != null) {
            baseAnalyticsContextDataBuilder.c(AnalyticsContextData.RESIDENT_VALIDATION, str);
        }
        return baseAnalyticsContextDataBuilder;
    }

    public i getTrackSeeTermsAndConditionsActionBuilder() {
        return getAnalyticsContextDataBuilderWithLinkCategory();
    }

    public i getTrackStateBuilder() {
        return getBaseAnalyticsContextDataBuilder();
    }

    public i getTrackViewAgreementAction() {
        return getAnalyticsContextDataBuilderWithLinkCategory();
    }

    public i getTrackViewPassholderDetailsActionBuilder() {
        return getAnalyticsContextDataBuilderWithLinkCategory();
    }

    public void trackAction(String str) {
        i analyticsContextDataBuilderWithLinkCategory = getAnalyticsContextDataBuilderWithLinkCategory();
        this.analyticsHelper.b(str, analyticsContextDataBuilderWithLinkCategory.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(analyticsContextDataBuilderWithLinkCategory.e(), null, str, null));
        }
    }

    public void trackIdMeFinishResult(ResidencyVerificationStatus residencyVerificationStatus) {
        i analyticsContextDataBuilderWithLinkCategory = getAnalyticsContextDataBuilderWithLinkCategory();
        int i = AnonymousClass1.$SwitchMap$com$disney$wdpro$profile_ui$utils$ResidencyVerificationStatus[residencyVerificationStatus.ordinal()];
        if (i == 1) {
            analyticsContextDataBuilderWithLinkCategory.c(AnalyticsContextData.RESIDENT_VALIDATION, TrackActions.SUCCESS);
        } else if (i == 2) {
            analyticsContextDataBuilderWithLinkCategory.c(AnalyticsContextData.RESIDENT_VALIDATION, TrackActions.FAIL);
        } else if (i == 3) {
            analyticsContextDataBuilderWithLinkCategory.c(AnalyticsContextData.RESIDENT_VALIDATION, "cancel");
        }
        this.analyticsHelper.b(TrackActions.FL_RESIDENT_VERIFICATION_FINISH, analyticsContextDataBuilderWithLinkCategory.f());
        if (this.analyticsConfiguration.isEnableNewRelicTracker()) {
            this.crashHelper.recordCustomEvent("AnalyticsCommerce", (String) null, buildNewRelicMap(analyticsContextDataBuilderWithLinkCategory.e(), null, TrackActions.FL_RESIDENT_VERIFICATION_FINISH, null));
        }
    }

    public void trackTimedActionEnd(String str) {
        if (this.timedActionDataMap.containsKey(str)) {
            Map<String, Object> map = this.timedActionDataMap.get(str);
            map.put(AnalyticsContextData.TOTAL_TIME, String.format(LOADING_TIME_FORMAT, Float.valueOf((System.currentTimeMillis() - ((Long) map.get(AnalyticsContextData.TOTAL_TIME)).longValue()) / 1000.0f)));
            this.analyticsHelper.b(str, (HashMap) map);
            clearMapForAction(str);
        }
    }

    public void trackTimedActionStart(String str, Map<String, Object> map) {
        clearMapForAction(str);
        HashMap mapT = q1.t();
        mapT.put(AnalyticsContextData.TOTAL_TIME, Long.valueOf(System.currentTimeMillis()));
        if (map != null) {
            for (String str2 : map.keySet()) {
                mapT.put(str2, map.get(str2));
            }
        }
        this.timedActionDataMap.put(str, mapT);
    }

    public void trackTimedActionUpdate(String str, Map<String, Object> map) {
        if (this.timedActionDataMap.containsKey(str)) {
            Map<String, Object> map2 = this.timedActionDataMap.get(str);
            if (map != null) {
                for (String str2 : map.keySet()) {
                    map2.put(str2, map.get(str2));
                }
            }
            this.timedActionDataMap.put(str, map2);
        }
    }
}
