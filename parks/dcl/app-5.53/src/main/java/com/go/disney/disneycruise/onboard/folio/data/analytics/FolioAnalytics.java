package com.go.disney.disneycruise.onboard.folio.data.analytics;

import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.common.ext.StringUtils;
import com.go.disney.disneycruise.onboard.analytics.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.DclOnBoardAnalyticsHelper;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioAnalytics.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b%\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ \u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\tJ1\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u0011J;\u0010\u0012\u001a\u00020\u00072\b\u0010\u0013\u001a\u0004\u0018\u00010\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0002\u0010\u0015J\u0006\u0010\u0016\u001a\u00020\u0007J\u0006\u0010\u0017\u001a\u00020\u0007J\u0006\u0010\u0018\u001a\u00020\u0007J\u0006\u0010\u0019\u001a\u00020\u0007J\u0006\u0010\u001a\u001a\u00020\u0007J\u0010\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\tJ\u0006\u0010\u001d\u001a\u00020\u0007J\u0006\u0010\u001e\u001a\u00020\u0007J\u0006\u0010\u001f\u001a\u00020\u0007J\u0006\u0010 \u001a\u00020\u0007J\u0006\u0010!\u001a\u00020\u0007J\u0006\u0010\"\u001a\u00020\u0007J\u0006\u0010#\u001a\u00020\u0007J\u0010\u0010$\u001a\u00020\u00072\b\u0010%\u001a\u0004\u0018\u00010\tJ\u0018\u0010&\u001a\u00020\u00072\b\u0010'\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0013\u001a\u00020\tJ&\u0010(\u001a\u00020\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010+\u001a\u00020\tJ&\u0010,\u001a\u00020\u00072\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010.\u001a\u00020\tJJ\u0010/\u001a\u00020\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\t2\n\b\u0002\u00101\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010+\u001a\u00020\tJ&\u00102\u001a\u00020\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\t2\u0006\u0010+\u001a\u00020\tJ\u0018\u00103\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics;", "", "dclOnBoardAnalytics", "Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;", "<init>", "(Lcom/go/disney/disneycruise/onboard/analytics/DclOnBoardAnalyticsHelper;)V", "trackActionCommon", "", "actionName", "", "pageVariant", "trackActionCTA", "selectedTipLabel", "trackActionDoneCTA", "nonCommerceRevenue", "", "selectedTip", "(Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackActionCTASubmitSuccess", "assetTime", "gratuityOptionLabel", "(Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "trackScheduleAppointmentNoAction", "trackScheduleAppointmentYesAction", "trackDismissAction", "trackTapScheduleAppointmentAction", "trackTapOpenAction", "trackTapAddGratuityItemAction", "descriptionTitle", "trackStateOpenTab", "trackStateOverviewTab", "trackGuestServiceNoAction", "trackGuestServiceYesAction", "trackTapOverviewAction", "trackTapViewPDFButtonAction", "trackTapGuestServicesAction", "trackTapViewDetailsAction", "descriptionWithoutSpace", "trackTapAddTipAction", "description", "trackCloseCtaAnalytics", "linkCategory", "pageTitle", "trackAction", "trackTransactionDetailsState", "entityType", "trackState", "trackCtaAnalytics", "selfServiceInitiated", "selfServiceType", "trackBackActionAnalytics", "trackActionFolioErrorPage", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFolioAnalytics.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioAnalytics.kt\ncom/go/disney/disneycruise/onboard/folio/data/analytics/FolioAnalytics\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,216:1\n1#2:217\n*E\n"})
public final class FolioAnalytics {
    private final DclOnBoardAnalyticsHelper dclOnBoardAnalytics;

    public FolioAnalytics(DclOnBoardAnalyticsHelper dclOnBoardAnalyticsHelper) {
        Intrinsics.checkNotNullParameter(dclOnBoardAnalyticsHelper, "dclOnBoardAnalytics");
        this.dclOnBoardAnalytics = dclOnBoardAnalyticsHelper;
    }

    public final void trackActionCommon(String actionName, String pageVariant) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category=", AnalyticsConstants.DRG_RECEIPT);
        linkedHashMap.put(AnalyticsConstants.PAGE_VARIANT, StringUtils.removeNonAlphanumericWithSlashAndSpace(pageVariant));
        this.dclOnBoardAnalytics.newAnalytics().addContextData(linkedHashMap).trackAction(actionName);
    }

    public final void trackActionCTA(String actionName, String selectedTipLabel, String pageVariant) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category=", AnalyticsConstants.DRG_RECEIPT);
        linkedHashMap.put(AnalyticsConstants.PAGE_VARIANT, StringUtils.removeNonAlphanumericWithSlashAndSpace(pageVariant));
        if (!Intrinsics.areEqual(selectedTipLabel, "") && !Intrinsics.areEqual(actionName, AnalyticsConstants.CONFIRM_TIP_HALF_STACK_CLOSE)) {
            actionName = actionName + "_" + selectedTipLabel;
        }
        this.dclOnBoardAnalytics.newAnalytics().addContextData(linkedHashMap).trackAction(actionName);
    }

    public final void trackActionDoneCTA(Double nonCommerceRevenue, String selectedTipLabel, String selectedTip, String pageVariant) {
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category=", AnalyticsConstants.DRG_RECEIPT);
        linkedHashMap.put(AnalyticsConstants.PAGE_VARIANT, StringUtils.removeNonAlphanumericWithSlashAndSpace(pageVariant));
        if (!Intrinsics.areEqual(selectedTip, AnalyticsConstants.NONE)) {
            if (nonCommerceRevenue != null) {
                linkedHashMap.put(AnalyticsConstants.ADD_GRATUITY_NON_COMMERCE_REVENUE, String.valueOf(nonCommerceRevenue.doubleValue()));
            }
            if (Intrinsics.areEqual(selectedTipLabel, AnalyticsConstants.PERCENT) && selectedTip != null) {
                linkedHashMap.put(AnalyticsConstants.ADD_GRATUITY_ASSET_ID, selectedTip);
            }
        }
        this.dclOnBoardAnalytics.newAnalytics().addContextData(linkedHashMap).trackAction(AnalyticsConstants.TIP_HALF_STACK_DONE + selectedTipLabel);
    }

    public final void trackActionCTASubmitSuccess(String assetTime, Double nonCommerceRevenue, String selectedTipLabel, String gratuityOptionLabel, String pageVariant) {
        Intrinsics.checkNotNullParameter(pageVariant, "pageVariant");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("link.category=", AnalyticsConstants.DRG_RECEIPT);
        linkedHashMap.put(AnalyticsConstants.PAGE_VARIANT, StringUtils.removeNonAlphanumericWithSlashAndSpace(pageVariant));
        linkedHashMap.put(AnalyticsConstants.ADD_GRATUITY_SELF_SERVICE_COMPLETED, "1");
        linkedHashMap.put(AnalyticsConstants.ADD_GRATUITY_SELF_SERVICE_TYPE, AnalyticsConstants.ADD_GRATUITY);
        if (assetTime != null) {
            linkedHashMap.put("asset.time", assetTime);
        }
        linkedHashMap.put(AnalyticsConstants.ADD_GRATUITY_NON_COMMERCE_REVENUE, String.valueOf(nonCommerceRevenue));
        if (Intrinsics.areEqual(selectedTipLabel, AnalyticsConstants.PERCENT) && gratuityOptionLabel != null) {
            linkedHashMap.put(AnalyticsConstants.ADD_GRATUITY_ASSET_ID, gratuityOptionLabel);
        }
        this.dclOnBoardAnalytics.newAnalytics().addContextData(linkedHashMap).trackAction(AnalyticsConstants.TIP_SUCCESSFUL_PREFIX + selectedTipLabel);
    }

    public final void trackScheduleAppointmentNoAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.SCHEDULE_APPOINTMENT_NO);
    }

    public final void trackScheduleAppointmentYesAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.SCHEDULE_APPOINTMENT_YES);
    }

    public final void trackDismissAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction("Dismiss");
    }

    public final void trackTapScheduleAppointmentAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.SCHEDULE_APPOINTMENT);
    }

    public final void trackTapOpenAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.FOLIO_OPEN);
    }

    public final void trackTapAddGratuityItemAction(String descriptionTitle) {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.VIEW_RECEIPT_PREFIX + (descriptionTitle != null ? StringUtils.removeNonAlphanumericWithSlashAndSpace(descriptionTitle) : null));
    }

    public final void trackStateOpenTab() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData("entity.type", AnalyticsConstants.CRUISE_FOLIO_ENTITY_TYPE).trackState(AnalyticsConstants.FOLIO_OPEN_GRATUITY_STATE);
    }

    public final void trackStateOverviewTab() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData("entity.type", AnalyticsConstants.CRUISE_FOLIO_ENTITY_TYPE).trackState(AnalyticsConstants.FOLIO_STATE);
    }

    public final void trackGuestServiceNoAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.GUEST_SERVICE_NO);
    }

    public final void trackGuestServiceYesAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.GUEST_SERVICE_YES);
    }

    public final void trackTapOverviewAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction("FolioOverview");
    }

    public final void trackTapViewPDFButtonAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.VIEW_PDF);
    }

    public final void trackTapGuestServicesAction() {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.GUEST_SERVICE);
    }

    public final void trackTapViewDetailsAction(String descriptionWithoutSpace) {
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.VIEW_DETAILS_PREFIX + (descriptionWithoutSpace != null ? StringUtils.removeNonAlphanumericWithSlashAndSpace(descriptionWithoutSpace) : null));
    }

    public final void trackTapAddTipAction(String description, String assetTime) {
        Intrinsics.checkNotNullParameter(assetTime, "assetTime");
        this.dclOnBoardAnalytics.newAnalytics().addContextData(AnalyticsConstants.CRUISE_FOLIO_CATEGORY_CONTEXT).addContextData("Selfservice.initiated", "1").addContextData("Selfservice.type", AnalyticsConstants.ADD_GRATUITY).addContextData("asset.time", assetTime).trackAction(AnalyticsConstants.ADD_TIP_PREFIX + (description != null ? StringUtils.removeNonAlphanumericWithSlashAndSpace(description) : null));
    }

    public static /* synthetic */ void trackCloseCtaAnalytics$default(FolioAnalytics folioAnalytics, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        folioAnalytics.trackCloseCtaAnalytics(str, str2, str3);
    }

    public final void trackCloseCtaAnalytics(String linkCategory, String pageTitle, String trackAction) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.dclOnBoardAnalytics.newAnalytics();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (linkCategory != null) {
            linkedHashMap.put("link.category=", linkCategory);
        }
        if (pageTitle != null) {
            linkedHashMap.put(AnalyticsConstants.PAGE_VARIANT, pageTitle);
        }
        analyticsBuilderNewAnalytics.addContextData(linkedHashMap);
        analyticsBuilderNewAnalytics.trackAction(trackAction);
    }

    public static /* synthetic */ void trackTransactionDetailsState$default(FolioAnalytics folioAnalytics, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        folioAnalytics.trackTransactionDetailsState(str, str2, str3);
    }

    public final void trackTransactionDetailsState(String entityType, String pageTitle, String trackState) {
        Intrinsics.checkNotNullParameter(trackState, "trackState");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.dclOnBoardAnalytics.newAnalytics();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (entityType != null) {
            linkedHashMap.put("entity.type", entityType);
        }
        if (pageTitle != null) {
            linkedHashMap.put(AnalyticsConstants.PAGE_VARIANT, pageTitle);
        }
        analyticsBuilderNewAnalytics.addContextData(linkedHashMap);
        analyticsBuilderNewAnalytics.trackState(trackState);
    }

    public static /* synthetic */ void trackCtaAnalytics$default(FolioAnalytics folioAnalytics, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        folioAnalytics.trackCtaAnalytics(str, str2, str3, str4, str5, str6);
    }

    public final void trackCtaAnalytics(String linkCategory, String selfServiceInitiated, String selfServiceType, String assetTime, String pageTitle, String trackAction) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.dclOnBoardAnalytics.newAnalytics();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (linkCategory != null) {
            linkedHashMap.put("link.category=", linkCategory);
        }
        if (selfServiceInitiated != null) {
            linkedHashMap.put("Selfservice.initiated", selfServiceInitiated);
        }
        if (selfServiceType != null) {
            linkedHashMap.put("Selfservice.type", selfServiceType);
        }
        if (assetTime != null) {
            linkedHashMap.put("asset.time", assetTime);
        }
        if (pageTitle != null) {
            linkedHashMap.put(AnalyticsConstants.PAGE_VARIANT, pageTitle);
        }
        analyticsBuilderNewAnalytics.addContextData(linkedHashMap);
        analyticsBuilderNewAnalytics.trackAction(trackAction);
    }

    public static /* synthetic */ void trackBackActionAnalytics$default(FolioAnalytics folioAnalytics, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        folioAnalytics.trackBackActionAnalytics(str, str2, str3);
    }

    public final void trackBackActionAnalytics(String linkCategory, String pageTitle, String trackAction) {
        Intrinsics.checkNotNullParameter(trackAction, "trackAction");
        AdobeAnalyticsHelper.AnalyticsBuilder analyticsBuilderNewAnalytics = this.dclOnBoardAnalytics.newAnalytics();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (linkCategory != null) {
            linkedHashMap.put("link.category=", linkCategory);
        }
        if (pageTitle != null) {
            linkedHashMap.put(AnalyticsConstants.PAGE_VARIANT, pageTitle);
        }
        analyticsBuilderNewAnalytics.addContextData(linkedHashMap);
        analyticsBuilderNewAnalytics.trackAction(trackAction);
    }

    public final void trackActionFolioErrorPage(String actionName, String linkCategory) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (linkCategory == null) {
            linkCategory = AnalyticsConstants.DRG_RECEIPT;
        }
        linkedHashMap.put("link.category=", linkCategory);
        this.dclOnBoardAnalytics.newAnalytics().addContextData(linkedHashMap).trackAction(actionName);
    }
}
