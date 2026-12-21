package com.go.disney.disneycruise.onboard.folio.data.analytics;

import com.go.disney.disneycruise.analytics.AppMetricsHelper;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.common.model.ContentAlert;
import com.go.disney.disneycruise.common.model.ContentCTA;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.folio.data.model.FolioHomeScreenData;
import com.go.disney.disneycruise.onboard.model.folio.AdditionalGratuity;
import com.go.disney.disneycruise.onboard.model.folio.AutoGratuity;
import com.go.disney.disneycruise.onboard.model.folio.CrewMember;
import com.go.disney.disneycruise.onboard.model.folio.Details;
import com.go.disney.disneycruise.onboard.model.folio.DetailsButtons;
import com.go.disney.disneycruise.onboard.model.folio.Disclaimer;
import com.go.disney.disneycruise.onboard.model.folio.FinancialInfo;
import com.go.disney.disneycruise.onboard.model.folio.Folio;
import com.go.disney.disneycruise.onboard.model.folio.FolioContent;
import com.go.disney.disneycruise.onboard.model.folio.FolioResponse;
import com.go.disney.disneycruise.onboard.model.folio.Footer;
import com.go.disney.disneycruise.onboard.model.folio.GratuityOption;
import com.go.disney.disneycruise.onboard.model.folio.ItemDetail;
import com.go.disney.disneycruise.onboard.model.folio.Labels;
import com.go.disney.disneycruise.onboard.model.folio.MediaData;
import com.go.disney.disneycruise.onboard.model.folio.Modals;
import com.go.disney.disneycruise.onboard.model.folio.Order;
import com.go.disney.disneycruise.onboard.model.folio.Overview;
import com.go.disney.disneycruise.onboard.model.folio.PersonDetail;
import com.go.disney.disneycruise.onboard.model.folio.PinScreen;
import com.go.disney.disneycruise.onboard.model.folio.PinScreenButtons;
import com.go.disney.disneycruise.onboard.model.folio.PurchaseDetails;
import com.go.disney.disneycruise.onboard.model.folio.Recent;
import com.go.disney.disneycruise.onboard.model.folio.recent.transactions.Content;
import com.go.disney.disneycruise.util.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FolioNewRelicHandler.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0002J\u000e\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0013J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J \u0010\u0018\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J&\u0010\u001d\u001a\u00020\t2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J&\u0010 \u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J(\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\rH\u0002J&\u0010#\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u0016\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J \u0010%\u001a\u00020\t2\b\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J&\u0010&\u001a\u00020\t2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J&\u0010'\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J \u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010*2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J \u0010+\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010-2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J \u0010.\u001a\u00020\t2\b\u0010,\u001a\u0004\u0018\u00010-2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u0016\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J \u00100\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u0001022\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J \u00103\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u0001052\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J&\u00106\u001a\u00020\t2\u000e\u00107\u001a\n\u0012\u0004\u0012\u000208\u0018\u00010\r2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u0016\u00109\u001a\u00020:2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u0016\u0010;\u001a\u00020:2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u0016\u0010<\u001a\u00020:2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u0016\u0010=\u001a\u00020:2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J\u0016\u0010>\u001a\u00020:2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u001cH\u0002J+\u0010?\u001a\u00020\t2\u0006\u0010@\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0001¢\u0006\u0002\bBJ\u000e\u0010C\u001a\u00020\t2\u0006\u0010D\u001a\u00020EJ\u0012\u0010F\u001a\u00020\t2\n\u0010G\u001a\u00060Hj\u0002`IR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006J"}, d2 = {"Lcom/go/disney/disneycruise/onboard/folio/data/analytics/FolioNewRelicHandler;", "", "appMetricsHelper", "Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "<init>", "(Lcom/go/disney/disneycruise/analytics/AppMetricsHelper;Lcom/go/disney/disneycruise/cache/GuestData;)V", "trackFolioHomeScreenData", "", "folioHomeScreenData", "Lcom/go/disney/disneycruise/onboard/folio/data/model/FolioHomeScreenData;", "getMissingOrderFieldsForFolioHomeScreenData", "", "", "orders", "Lcom/go/disney/disneycruise/onboard/model/folio/Order;", "trackOverviewPageFields", "response", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioResponse;", "trackRecentTransactionsFields", "trackDetailsPageFields", "trackGratuityHalfStackFields", "getMissedFieldsInOverviewPage", "updateMissedContentFieldForOverviewPage", "content", "Lcom/go/disney/disneycruise/onboard/model/folio/FolioContent;", "missedFields", "", "updateMissedPersonalDetailsFieldsForOverviewPage", "personDetails", "Lcom/go/disney/disneycruise/onboard/model/folio/PersonDetail;", "updateMissedOrderFieldsForOverviewPage", "getMissedFieldsInRecentTransactionsPage", "personalDetails", "updateMissedOrderFieldsForRecentTransactionsPage", "getMissedFieldsInDetailPage", "updateMissedContentFieldsForDetailsPage", "updateMissedPersonalDetailsFieldsForDetailsPage", "updateMissingOrderFieldForDetailsPage", "updateMissingPurchaseDetailsFieldsForDetailsPage", "purchaseDetails", "Lcom/go/disney/disneycruise/onboard/model/folio/PurchaseDetails;", "updateMissingFinancialInfoFieldsForDetailsPage", "financialInfo", "Lcom/go/disney/disneycruise/onboard/model/folio/FinancialInfo;", "updateMissingAutoGratuityAndAdditionalGratuityFields", "getMissedFieldsInGratuityHalfStack", "updateMissingPinScreenFields", "pinScreen", "Lcom/go/disney/disneycruise/onboard/model/folio/PinScreen;", "updateMissingModalFields", "modals", "Lcom/go/disney/disneycruise/onboard/model/folio/Modals;", "updateMissingGratuityOptionsFields", "gratuityOptions", "Lcom/go/disney/disneycruise/onboard/model/folio/GratuityOption;", "containsGratuityValue", "", "containsGratuityLabel", "containsProductPrice", "containsProductQuantity", "containsProductName", "trackMissedFields", "eventName", OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW, "trackMissedFields$dcl_onboard_folio_release", "trackRetrieveOrdersLoadingTime", "timeInMillis", "", "recordHandledException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "dcl-onboard-folio_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@SourceDebugExtension({"SMAP\nFolioNewRelicHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FolioNewRelicHandler.kt\ncom/go/disney/disneycruise/onboard/folio/data/analytics/FolioNewRelicHandler\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,666:1\n1863#2,2:667\n1863#2,2:669\n1863#2,2:671\n1863#2,2:673\n1863#2,2:675\n1863#2:677\n1863#2,2:678\n1864#2:680\n1863#2,2:681\n*S KotlinDebug\n*F\n+ 1 FolioNewRelicHandler.kt\ncom/go/disney/disneycruise/onboard/folio/data/analytics/FolioNewRelicHandler\n*L\n190#1:667,2\n257#1:669,2\n345#1:671,2\n365#1:673,2\n443#1:675,2\n511#1:677\n512#1:678,2\n511#1:680\n605#1:681,2\n*E\n"})
public final class FolioNewRelicHandler {
    private final AppMetricsHelper appMetricsHelper;
    private final GuestData guestData;

    @Inject
    public FolioNewRelicHandler(AppMetricsHelper appMetricsHelper, GuestData guestData) {
        Intrinsics.checkNotNullParameter(appMetricsHelper, "appMetricsHelper");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        this.appMetricsHelper = appMetricsHelper;
        this.guestData = guestData;
    }

    public final void trackFolioHomeScreenData(FolioHomeScreenData folioHomeScreenData) {
        Intrinsics.checkNotNullParameter(folioHomeScreenData, "folioHomeScreenData");
        ArrayList arrayList = new ArrayList();
        Content content = folioHomeScreenData.getContent();
        String title = content != null ? content.getTitle() : null;
        if (title == null || title.length() == 0) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_RECENT_TRANSACTION_CONTENT_TITLE);
        }
        Content content2 = folioHomeScreenData.getContent();
        String subTitle = content2 != null ? content2.getSubTitle() : null;
        if (subTitle == null || subTitle.length() == 0) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_RECENT_TRANSACTION_CONTENT_SUB_TITLE);
        }
        List<Order> orders = folioHomeScreenData.getOrders();
        if (orders == null || orders.isEmpty()) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_RECENT_TRANSACTION_ORDERS);
        }
        List<Order> orders2 = folioHomeScreenData.getOrders();
        if (orders2 != null) {
            arrayList.addAll(getMissingOrderFieldsForFolioHomeScreenData(orders2));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        trackMissedFields$dcl_onboard_folio_release("FlowError", OnBoardMetricsAnalyticsConstants.DRG_AFFECTED_VIEW_FOLIO_HOME_SCREEN, arrayList);
    }

    private final List<String> getMissingOrderFieldsForFolioHomeScreenData(List<Order> orders) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        for (Order order : orders) {
            FinancialInfo financialInfo = order.getFinancialInfo();
            if ((financialInfo != null ? financialInfo.getSubTotal() : null) == null && !z) {
                arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_RECENT_TRANSACTION_ORDERS_FINANCIAL_INFO_SUB_TOTAL);
                z = true;
            }
            PurchaseDetails purchaseDetails = order.getPurchaseDetails();
            String description = purchaseDetails != null ? purchaseDetails.getDescription() : null;
            if ((description == null || description.length() == 0) && !z2) {
                arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_RECENT_TRANSACTION_ORDERS_PURCHASE_DETAILS_DESCRIPTION);
                z2 = true;
            }
            if (z && z2) {
                break;
            }
        }
        return arrayList;
    }

    public final void trackOverviewPageFields(FolioResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List<String> missedFieldsInOverviewPage = getMissedFieldsInOverviewPage(response);
        if (missedFieldsInOverviewPage.isEmpty()) {
            return;
        }
        trackMissedFields$dcl_onboard_folio_release(OnBoardMetricsAnalyticsConstants.DRG_RETRIEVE_ORDERS_EVENT_NAME, "FolioOverview", missedFieldsInOverviewPage);
    }

    public final void trackRecentTransactionsFields(FolioResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        FolioContent content = response.getContent();
        Folio folio = response.getFolio();
        List<String> missedFieldsInRecentTransactionsPage = getMissedFieldsInRecentTransactionsPage(content, folio != null ? folio.getPersonDetails() : null);
        if (missedFieldsInRecentTransactionsPage.isEmpty()) {
            return;
        }
        trackMissedFields$dcl_onboard_folio_release(OnBoardMetricsAnalyticsConstants.DRG_RETRIEVE_ORDERS_EVENT_NAME, OnBoardMetricsAnalyticsConstants.DRG_AFFECTED_VIEW_RECENT_TRANSACTIONS, missedFieldsInRecentTransactionsPage);
    }

    public final void trackDetailsPageFields(FolioResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List<String> missedFieldsInDetailPage = getMissedFieldsInDetailPage(response);
        if (missedFieldsInDetailPage.isEmpty()) {
            return;
        }
        trackMissedFields$dcl_onboard_folio_release(OnBoardMetricsAnalyticsConstants.DRG_RETRIEVE_ORDERS_EVENT_NAME, OnBoardMetricsAnalyticsConstants.DRG_AFFECTED_VIEW_DETAILS, missedFieldsInDetailPage);
    }

    public final void trackGratuityHalfStackFields(FolioResponse response) {
        Intrinsics.checkNotNullParameter(response, "response");
        List<String> missedFieldsInGratuityHalfStack = getMissedFieldsInGratuityHalfStack(response);
        if (missedFieldsInGratuityHalfStack.isEmpty()) {
            return;
        }
        trackMissedFields$dcl_onboard_folio_release(OnBoardMetricsAnalyticsConstants.DRG_RETRIEVE_ORDERS_EVENT_NAME, OnBoardMetricsAnalyticsConstants.DRG_AFFECTED_VIEW_GRATUITY_HALF_STACK, missedFieldsInGratuityHalfStack);
    }

    private final List<String> getMissedFieldsInOverviewPage(FolioResponse response) {
        Overview overview;
        ArrayList arrayList = new ArrayList();
        Folio folio = response.getFolio();
        String emptyStateMessage = null;
        if ((folio != null ? folio.getTotalCharges() : null) == null) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_TOTAL_CHARGES);
        }
        Folio folio2 = response.getFolio();
        if ((folio2 != null ? folio2.getTotalBalance() : null) == null) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_TOTAL_BALANCE);
        }
        Folio folio3 = response.getFolio();
        if ((folio3 != null ? folio3.getTotalPayments() : null) == null) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_TOTAL_PAYMENTS);
        }
        updateMissedContentFieldForOverviewPage(response.getContent(), arrayList);
        Folio folio4 = response.getFolio();
        updateMissedPersonalDetailsFieldsForOverviewPage(folio4 != null ? folio4.getPersonDetails() : null, arrayList);
        Folio folio5 = response.getFolio();
        if ((folio5 != null ? folio5.getPersonDetails() : null) == null) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS);
            FolioContent content = response.getContent();
            if (content != null && (overview = content.getOverview()) != null) {
                emptyStateMessage = overview.getEmptyStateMessage();
            }
            if (emptyStateMessage != null && emptyStateMessage.length() != 0) {
                return arrayList;
            }
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_OVERVIEW_EMPTY_STATE_MESSAGE);
        }
        return arrayList;
    }

    private final void updateMissedContentFieldForOverviewPage(FolioContent content, List<String> missedFields) {
        Overview overview;
        List<Disclaimer> disclaimer;
        Overview overview2;
        Modals modals;
        ContentAlert makeAppointment;
        Modals modals2;
        ContentAlert makeAppointment2;
        Overview overview3;
        ContentCTA ctaButton;
        Overview overview4;
        ContentCTA ctaButton2;
        Overview overview5;
        ContentCTA link;
        Overview overview6;
        ContentCTA link2;
        Overview overview7;
        List<Disclaimer> disclaimer2 = null;
        String description = (content == null || (overview7 = content.getOverview()) == null) ? null : overview7.getDescription();
        if (description == null || description.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_OVERVIEW_DESCRIPTION);
        }
        String label = (content == null || (overview6 = content.getOverview()) == null || (link2 = overview6.getLink()) == null) ? null : link2.getLabel();
        if (label == null || label.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_OVERVIEW_LINK_LABEL);
        }
        String action = (content == null || (overview5 = content.getOverview()) == null || (link = overview5.getLink()) == null) ? null : link.getAction();
        if (action == null || action.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_OVERVIEW_LINK_ACTION);
        }
        String label2 = (content == null || (overview4 = content.getOverview()) == null || (ctaButton2 = overview4.getCtaButton()) == null) ? null : ctaButton2.getLabel();
        if (label2 == null || label2.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_OVERVIEW_CTA_BUTTON_LABEL);
        }
        String action2 = (content == null || (overview3 = content.getOverview()) == null || (ctaButton = overview3.getCtaButton()) == null) ? null : ctaButton.getAction();
        if (action2 == null || action2.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_OVERVIEW_CTA_BUTTON_ACTION);
        }
        String title = (content == null || (modals2 = content.getModals()) == null || (makeAppointment2 = modals2.getMakeAppointment()) == null) ? null : makeAppointment2.getTitle();
        if (title == null || title.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_MODALS_MAKE_APPOINTMENT_TITLE);
        }
        String message = (content == null || (modals = content.getModals()) == null || (makeAppointment = modals.getMakeAppointment()) == null) ? null : makeAppointment.getMessage();
        if (message == null || message.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_MODALS_MAKE_APPOINTMENT_MESSAGE);
        }
        if (content != null && (overview2 = content.getOverview()) != null) {
            disclaimer2 = overview2.getDisclaimer();
        }
        List<Disclaimer> list = disclaimer2;
        if (list == null || list.isEmpty()) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_OVERVIEW_DISCLAIMER_TEXT);
            return;
        }
        if (content == null || (overview = content.getOverview()) == null || (disclaimer = overview.getDisclaimer()) == null) {
            return;
        }
        Iterator<Disclaimer> it = disclaimer.iterator();
        while (it.hasNext()) {
            String text = it.next().getText();
            if (text == null || text.length() == 0) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_OVERVIEW_DISCLAIMER_TEXT);
                return;
            }
        }
    }

    private final void updateMissedPersonalDetailsFieldsForOverviewPage(List<PersonDetail> personDetails, List<String> missedFields) {
        if (personDetails != null) {
            for (PersonDetail personDetail : personDetails) {
                if (personDetail.getBalanceAmount() == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_BALANCE_AMOUNT)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_BALANCE_AMOUNT);
                }
                if (personDetail.getGuest() == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_GUEST)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_GUEST);
                }
                updateMissedOrderFieldsForOverviewPage(personDetail.getOrder(), missedFields);
            }
        }
    }

    private final void updateMissedOrderFieldsForOverviewPage(List<Order> orders, List<String> missedFields) {
        if (orders == null) {
            if (missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_ORDER)) {
                return;
            }
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_ORDER);
            return;
        }
        for (Order order : orders) {
            PurchaseDetails purchaseDetails = order.getPurchaseDetails();
            String description = purchaseDetails != null ? purchaseDetails.getDescription() : null;
            if ((description == null || description.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_DESCRIPTION)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_DESCRIPTION);
            }
            PurchaseDetails purchaseDetails2 = order.getPurchaseDetails();
            if ((purchaseDetails2 != null ? purchaseDetails2.getServiceTime() : null) == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_SERVICE_TIME)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_SERVICE_TIME);
            }
            if (Intrinsics.areEqual(order.getGratuityEligible(), Boolean.TRUE)) {
                FinancialInfo financialInfo = order.getFinancialInfo();
                if ((financialInfo != null ? financialInfo.getTotalCharge() : null) == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_TOTAL_CHARGE)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_TOTAL_CHARGE);
                }
            }
        }
    }

    private final List<String> getMissedFieldsInRecentTransactionsPage(FolioContent content, List<PersonDetail> personalDetails) {
        Recent recent;
        Footer footer;
        ContentCTA ctaButton;
        Recent recent2;
        Footer footer2;
        ContentCTA ctaButton2;
        Recent recent3;
        Footer footer3;
        Recent recent4;
        Footer footer4;
        Recent recent5;
        ArrayList arrayList = new ArrayList();
        String action = null;
        String header = (content == null || (recent5 = content.getRecent()) == null) ? null : recent5.getHeader();
        if (header == null || header.length() == 0) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_RECENT_HEADER);
        }
        String title = (content == null || (recent4 = content.getRecent()) == null || (footer4 = recent4.getFooter()) == null) ? null : footer4.getTitle();
        if (title == null || title.length() == 0) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_RECENT_FOOTER_TITLE);
        }
        String description = (content == null || (recent3 = content.getRecent()) == null || (footer3 = recent3.getFooter()) == null) ? null : footer3.getDescription();
        if (description == null || description.length() == 0) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_RECENT_FOOTER_DESCRIPTION);
        }
        String label = (content == null || (recent2 = content.getRecent()) == null || (footer2 = recent2.getFooter()) == null || (ctaButton2 = footer2.getCtaButton()) == null) ? null : ctaButton2.getLabel();
        if (label == null || label.length() == 0) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_RECENT_FOOTER_CTA_BUTTON_LABEL);
        }
        if (content != null && (recent = content.getRecent()) != null && (footer = recent.getFooter()) != null && (ctaButton = footer.getCtaButton()) != null) {
            action = ctaButton.getAction();
        }
        if (action == null || action.length() == 0) {
            arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_RECENT_FOOTER_CTA_BUTTON_ACTION);
        }
        if (personalDetails != null) {
            Iterator<T> it = personalDetails.iterator();
            while (it.hasNext()) {
                updateMissedOrderFieldsForRecentTransactionsPage(((PersonDetail) it.next()).getOrder(), arrayList);
            }
        }
        return arrayList;
    }

    private final void updateMissedOrderFieldsForRecentTransactionsPage(List<Order> orders, List<String> missedFields) {
        if (orders == null) {
            if (missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_ORDER)) {
                return;
            }
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_ORDER);
            return;
        }
        for (Order order : orders) {
            PurchaseDetails purchaseDetails = order.getPurchaseDetails();
            String description = purchaseDetails != null ? purchaseDetails.getDescription() : null;
            if ((description == null || description.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_DESCRIPTION)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_DESCRIPTION);
            }
            if (Intrinsics.areEqual(order.getGratuityEligible(), Boolean.TRUE)) {
                FinancialInfo financialInfo = order.getFinancialInfo();
                if ((financialInfo != null ? financialInfo.getTotalCharge() : null) == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_TOTAL_CHARGE)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_TOTAL_CHARGE);
                }
            }
        }
    }

    private final List<String> getMissedFieldsInDetailPage(FolioResponse response) {
        ArrayList arrayList = new ArrayList();
        updateMissedContentFieldsForDetailsPage(response.getContent(), arrayList);
        Folio folio = response.getFolio();
        updateMissedPersonalDetailsFieldsForDetailsPage(folio != null ? folio.getPersonDetails() : null, arrayList);
        return arrayList;
    }

    private final void updateMissedContentFieldsForDetailsPage(FolioContent content, List<String> missedFields) {
        Details details;
        MediaData confirmationMedia;
        Details details2;
        MediaData confirmationMedia2;
        Details details3;
        DetailsButtons buttons;
        ContentCTA ctaConfirmButton;
        Details details4;
        DetailsButtons buttons2;
        ContentCTA ctaConfirmButton2;
        Details details5;
        DetailsButtons buttons3;
        ContentCTA ctaAdjustTipButton;
        Details details6;
        DetailsButtons buttons4;
        ContentCTA ctaAdjustTipButton2;
        Details details7;
        DetailsButtons buttons5;
        ContentCTA ctaAddTipButton;
        Details details8;
        DetailsButtons buttons6;
        ContentCTA ctaAddTipButton2;
        Details details9;
        Details details10;
        Details details11;
        Details details12;
        String type = null;
        String overviewHeader = (content == null || (details12 = content.getDetails()) == null) ? null : details12.getOverviewHeader();
        if (overviewHeader == null || overviewHeader.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_OVERVIEW_HEADER);
        }
        String detailsHeader = (content == null || (details11 = content.getDetails()) == null) ? null : details11.getDetailsHeader();
        if (detailsHeader == null || detailsHeader.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_DETAILS_HEADER);
        }
        String labelTotalCharge = (content == null || (details10 = content.getDetails()) == null) ? null : details10.getLabelTotalCharge();
        if (labelTotalCharge == null || labelTotalCharge.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_LABEL_TOTAL_CHARGE);
        }
        String labelExpire = (content == null || (details9 = content.getDetails()) == null) ? null : details9.getLabelExpire();
        if (labelExpire == null || labelExpire.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_LABEL_EXPIRE);
        }
        String label = (content == null || (details8 = content.getDetails()) == null || (buttons6 = details8.getButtons()) == null || (ctaAddTipButton2 = buttons6.getCtaAddTipButton()) == null) ? null : ctaAddTipButton2.getLabel();
        if (label == null || label.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_BUTTON_CTA_ADD_TIP_BUTTON_LABEL);
        }
        String action = (content == null || (details7 = content.getDetails()) == null || (buttons5 = details7.getButtons()) == null || (ctaAddTipButton = buttons5.getCtaAddTipButton()) == null) ? null : ctaAddTipButton.getAction();
        if (action == null || action.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_BUTTON_CTA_ADD_TIP_BUTTON_ACTION);
        }
        String label2 = (content == null || (details6 = content.getDetails()) == null || (buttons4 = details6.getButtons()) == null || (ctaAdjustTipButton2 = buttons4.getCtaAdjustTipButton()) == null) ? null : ctaAdjustTipButton2.getLabel();
        if (label2 == null || label2.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_BUTTON_CTA_ADJUST_TIP_BUTTON_LABEL);
        }
        String action2 = (content == null || (details5 = content.getDetails()) == null || (buttons3 = details5.getButtons()) == null || (ctaAdjustTipButton = buttons3.getCtaAdjustTipButton()) == null) ? null : ctaAdjustTipButton.getAction();
        if (action2 == null || action2.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_BUTTON_CTA_ADJUST_TIP_BUTTON_ACTION);
        }
        String label3 = (content == null || (details4 = content.getDetails()) == null || (buttons2 = details4.getButtons()) == null || (ctaConfirmButton2 = buttons2.getCtaConfirmButton()) == null) ? null : ctaConfirmButton2.getLabel();
        if (label3 == null || label3.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_BUTTON_CTA_CONFIRM_BUTTON_LABEL);
        }
        String action3 = (content == null || (details3 = content.getDetails()) == null || (buttons = details3.getButtons()) == null || (ctaConfirmButton = buttons.getCtaConfirmButton()) == null) ? null : ctaConfirmButton.getAction();
        if (action3 == null || action3.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_BUTTON_CTA_CONFIRM_BUTTON_ACTION);
        }
        String url = (content == null || (details2 = content.getDetails()) == null || (confirmationMedia2 = details2.getConfirmationMedia()) == null) ? null : confirmationMedia2.getUrl();
        if (url == null || url.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_CONFIRMATION_MEDIA_URL);
        }
        if (content != null && (details = content.getDetails()) != null && (confirmationMedia = details.getConfirmationMedia()) != null) {
            type = confirmationMedia.getType();
        }
        if (type == null || type.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_DETAILS_CONFIRMATION_MEDIA_TYPE);
        }
    }

    private final void updateMissedPersonalDetailsFieldsForDetailsPage(List<PersonDetail> personDetails, List<String> missedFields) {
        if (personDetails != null) {
            for (PersonDetail personDetail : personDetails) {
                if (personDetail.getLoggedInPerson() == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_LOGGED_IN_PERSON)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_LOGGED_IN_PERSON);
                }
                updateMissingOrderFieldForDetailsPage(personDetail.getOrder(), missedFields);
            }
        }
    }

    private final void updateMissingOrderFieldForDetailsPage(List<Order> orders, List<String> missedFields) {
        if (orders == null) {
            if (missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_ORDER)) {
                return;
            }
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_FOLIO_PERSON_DETAILS_ORDER);
            return;
        }
        for (Order order : orders) {
            if (order.getGratuityEligible() == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_GRATUITY_ELIGIBLE)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_GRATUITY_ELIGIBLE);
            }
            updateMissingPurchaseDetailsFieldsForDetailsPage(order.getPurchaseDetails(), missedFields);
            if (Intrinsics.areEqual(order.getGratuityEligible(), Boolean.TRUE)) {
                String personName = order.getPersonName();
                if ((personName == null || personName.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PERSON_NAME)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PERSON_NAME);
                }
                String cabin = order.getCabin();
                if ((cabin == null || cabin.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_CABIN)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_CABIN);
                }
                CrewMember crewMember = order.getCrewMember();
                if ((crewMember != null ? crewMember.getEmployeeNo() : null) == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_CREW_MEMBER_EMPLOYEE_NO)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_CREW_MEMBER_EMPLOYEE_NO);
                }
                CrewMember crewMember2 = order.getCrewMember();
                String employeeName = crewMember2 != null ? crewMember2.getEmployeeName() : null;
                if ((employeeName == null || employeeName.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_CREW_MEMBER_EMPLOYEE_NAME)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_CREW_MEMBER_EMPLOYEE_NAME);
                }
                String orderId = order.getOrderId();
                if ((orderId == null || orderId.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_ORDER_ID)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_ORDER_ID);
                }
                String expireTime = order.getExpireTime();
                if ((expireTime == null || expireTime.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_EXPIRE_TIME)) {
                    missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_EXPIRE_TIME);
                }
                updateMissingFinancialInfoFieldsForDetailsPage(order.getFinancialInfo(), missedFields);
            }
        }
    }

    private final void updateMissingPurchaseDetailsFieldsForDetailsPage(PurchaseDetails purchaseDetails, List<String> missedFields) {
        List<ItemDetail> itemDetails;
        String description = purchaseDetails != null ? purchaseDetails.getDescription() : null;
        if ((description == null || description.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_DESCRIPTION)) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_DESCRIPTION);
        }
        if ((purchaseDetails != null ? purchaseDetails.getServiceTime() : null) == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_SERVICE_TIME)) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_SERVICE_TIME);
        }
        List<ItemDetail> itemDetails2 = purchaseDetails != null ? purchaseDetails.getItemDetails() : null;
        if (itemDetails2 == null || itemDetails2.isEmpty()) {
            if (!containsProductName(missedFields)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_ITEM_DETAILS_PRODUCT_NAME);
            }
            if (!containsProductQuantity(missedFields)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_ITEM_DETAILS_QUANTITY);
            }
            if (containsProductPrice(missedFields)) {
                return;
            }
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_ITEM_DETAILS_TOTAL_PRICE);
            return;
        }
        if (purchaseDetails == null || (itemDetails = purchaseDetails.getItemDetails()) == null) {
            return;
        }
        for (ItemDetail itemDetail : itemDetails) {
            String productName = itemDetail.getProductName();
            if ((productName == null || productName.length() == 0) && !containsProductName(missedFields)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_ITEM_DETAILS_PRODUCT_NAME);
            }
            if (itemDetail.getQuantity() == null && !containsProductQuantity(missedFields)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_ITEM_DETAILS_QUANTITY);
            }
            if (itemDetail.getTotalPrice() == null && !containsProductPrice(missedFields)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_ITEM_DETAILS_TOTAL_PRICE);
            }
        }
    }

    private final void updateMissingFinancialInfoFieldsForDetailsPage(FinancialInfo financialInfo, List<String> missedFields) {
        if ((financialInfo != null ? financialInfo.getSubTotal() : null) == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_SUBTOTAL)) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_SUBTOTAL);
        }
        if ((financialInfo != null ? financialInfo.getTotalCharge() : null) == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_TOTAL_CHARGE)) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_TOTAL_CHARGE);
        }
        updateMissingAutoGratuityAndAdditionalGratuityFields(financialInfo, missedFields);
    }

    private final void updateMissingAutoGratuityAndAdditionalGratuityFields(FinancialInfo financialInfo, List<String> missedFields) {
        AdditionalGratuity additionalGratuity;
        AdditionalGratuity additionalGratuity2;
        AutoGratuity autoGratuity;
        AutoGratuity autoGratuity2;
        Double amount = null;
        String name = (financialInfo == null || (autoGratuity2 = financialInfo.getAutoGratuity()) == null) ? null : autoGratuity2.getName();
        if ((name == null || name.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_AUTO_GRATUITY_NAME)) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_AUTO_GRATUITY_NAME);
        }
        if (((financialInfo == null || (autoGratuity = financialInfo.getAutoGratuity()) == null) ? null : autoGratuity.getAmount()) == null && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_AUTO_GRATUITY_AMOUNT)) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_AUTO_GRATUITY_AMOUNT);
        }
        String name2 = (financialInfo == null || (additionalGratuity2 = financialInfo.getAdditionalGratuity()) == null) ? null : additionalGratuity2.getName();
        if ((name2 == null || name2.length() == 0) && !missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_ADDITIONAL_GRATUITY_NAME)) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_ADDITIONAL_GRATUITY_NAME);
        }
        if (financialInfo != null && (additionalGratuity = financialInfo.getAdditionalGratuity()) != null) {
            amount = additionalGratuity.getAmount();
        }
        if (amount != null || missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_ADDITIONAL_GRATUITY_AMOUNT)) {
            return;
        }
        missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_ADDITIONAL_GRATUITY_AMOUNT);
    }

    private final List<String> getMissedFieldsInGratuityHalfStack(FolioResponse response) {
        List<PersonDetail> personDetails;
        MediaData gratuityHeaderMedia;
        ArrayList arrayList = new ArrayList();
        Folio folio = response.getFolio();
        if (folio != null && (personDetails = folio.getPersonDetails()) != null) {
            Iterator<T> it = personDetails.iterator();
            while (it.hasNext()) {
                List<Order> order = ((PersonDetail) it.next()).getOrder();
                if (order != null) {
                    for (Order order2 : order) {
                        if (Intrinsics.areEqual(order2.getGratuityEligible(), Boolean.TRUE)) {
                            FinancialInfo financialInfo = order2.getFinancialInfo();
                            String url = (financialInfo == null || (gratuityHeaderMedia = financialInfo.getGratuityHeaderMedia()) == null) ? null : gratuityHeaderMedia.getUrl();
                            if ((url == null || url.length() == 0) && !arrayList.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_GRATUITY_HEADER_MEDIA_URL)) {
                                arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_GRATUITY_HEADER_MEDIA_URL);
                            }
                            FinancialInfo financialInfo2 = order2.getFinancialInfo();
                            if ((financialInfo2 != null ? financialInfo2.getTotalCharge() : null) == null && !arrayList.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_TOTAL_CHARGE)) {
                                arrayList.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_FINANCIAL_INFO_TOTAL_CHARGE);
                            }
                            FinancialInfo financialInfo3 = order2.getFinancialInfo();
                            updateMissingGratuityOptionsFields(financialInfo3 != null ? financialInfo3.getGratuityOptions() : null, arrayList);
                            updateMissingAutoGratuityAndAdditionalGratuityFields(order2.getFinancialInfo(), arrayList);
                        }
                    }
                }
            }
        }
        FolioContent content = response.getContent();
        updateMissingPinScreenFields(content != null ? content.getPinScreen() : null, arrayList);
        FolioContent content2 = response.getContent();
        updateMissingModalFields(content2 != null ? content2.getModals() : null, arrayList);
        return arrayList;
    }

    private final void updateMissingPinScreenFields(PinScreen pinScreen, List<String> missedFields) {
        PinScreenButtons buttons;
        ContentCTA ctaConfirmButton;
        PinScreenButtons buttons2;
        ContentCTA ctaConfirmButton2;
        PinScreenButtons buttons3;
        ContentCTA ctaCancelButton;
        PinScreenButtons buttons4;
        ContentCTA ctaCancelButton2;
        PinScreenButtons buttons5;
        ContentCTA ctaHelpButton;
        PinScreenButtons buttons6;
        ContentCTA ctaHelpButton2;
        Labels labels;
        Labels labels2;
        Labels labels3;
        Labels labels4;
        String action = null;
        String title = (pinScreen == null || (labels4 = pinScreen.getLabels()) == null) ? null : labels4.getTitle();
        if (title == null || title.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_LABELS_TITLE);
        }
        String description = (pinScreen == null || (labels3 = pinScreen.getLabels()) == null) ? null : labels3.getDescription();
        if (description == null || description.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_LABELS_DESCRIPTION);
        }
        String total = (pinScreen == null || (labels2 = pinScreen.getLabels()) == null) ? null : labels2.getTotal();
        if (total == null || total.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_LABELS_TOTAL);
        }
        String pinPlaceholder = (pinScreen == null || (labels = pinScreen.getLabels()) == null) ? null : labels.getPinPlaceholder();
        if (pinPlaceholder == null || pinPlaceholder.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_LABELS_PIN_PLACEHOLDER);
        }
        String label = (pinScreen == null || (buttons6 = pinScreen.getButtons()) == null || (ctaHelpButton2 = buttons6.getCtaHelpButton()) == null) ? null : ctaHelpButton2.getLabel();
        if (label == null || label.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_BUTTONS_CTA_HELP_BUTTON_LABEL);
        }
        String action2 = (pinScreen == null || (buttons5 = pinScreen.getButtons()) == null || (ctaHelpButton = buttons5.getCtaHelpButton()) == null) ? null : ctaHelpButton.getAction();
        if (action2 == null || action2.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_BUTTONS_CTA_HELP_BUTTON_ACTION);
        }
        String label2 = (pinScreen == null || (buttons4 = pinScreen.getButtons()) == null || (ctaCancelButton2 = buttons4.getCtaCancelButton()) == null) ? null : ctaCancelButton2.getLabel();
        if (label2 == null || label2.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_BUTTONS_CTA_CANCEL_BUTTON_LABEL);
        }
        String action3 = (pinScreen == null || (buttons3 = pinScreen.getButtons()) == null || (ctaCancelButton = buttons3.getCtaCancelButton()) == null) ? null : ctaCancelButton.getAction();
        if (action3 == null || action3.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_BUTTONS_CTA_CANCEL_BUTTON_ACTION);
        }
        String label3 = (pinScreen == null || (buttons2 = pinScreen.getButtons()) == null || (ctaConfirmButton2 = buttons2.getCtaConfirmButton()) == null) ? null : ctaConfirmButton2.getLabel();
        if (label3 == null || label3.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_BUTTONS_CTA_CONFIRM_BUTTON_LABEL);
        }
        if (pinScreen != null && (buttons = pinScreen.getButtons()) != null && (ctaConfirmButton = buttons.getCtaConfirmButton()) != null) {
            action = ctaConfirmButton.getAction();
        }
        if (action == null || action.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_PIN_SCREEN_BUTTONS_CTA_CONFIRM_BUTTON_ACTION);
        }
    }

    private final void updateMissingModalFields(Modals modals, List<String> missedFields) {
        ContentAlert guestService;
        ContentAlert guestService2;
        ContentAlert errorPin;
        ContentAlert errorPin2;
        String message = null;
        String title = (modals == null || (errorPin2 = modals.getErrorPin()) == null) ? null : errorPin2.getTitle();
        if (title == null || title.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_MODALS_ERROR_PIN_TITLE);
        }
        String message2 = (modals == null || (errorPin = modals.getErrorPin()) == null) ? null : errorPin.getMessage();
        if (message2 == null || message2.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_MODALS_ERROR_PIN_MESSAGE);
        }
        String title2 = (modals == null || (guestService2 = modals.getGuestService()) == null) ? null : guestService2.getTitle();
        if (title2 == null || title2.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_MODALS_GUEST_SERVICE_TITLE);
        }
        if (modals != null && (guestService = modals.getGuestService()) != null) {
            message = guestService.getMessage();
        }
        if (message == null || message.length() == 0) {
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_CONTENT_MODALS_GUEST_SERVICE_MESSAGE);
        }
    }

    private final void updateMissingGratuityOptionsFields(List<GratuityOption> gratuityOptions, List<String> missedFields) {
        List<GratuityOption> list = gratuityOptions;
        if (list == null || list.isEmpty()) {
            if (!containsGratuityLabel(missedFields)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_GRATUITY_OPTIONS_LABEL);
            }
            if (containsGratuityValue(missedFields)) {
                return;
            }
            missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_GRATUITY_OPTIONS_VALUE);
            return;
        }
        for (GratuityOption gratuityOption : gratuityOptions) {
            String label = gratuityOption.getLabel();
            if ((label == null || label.length() == 0) && !containsGratuityLabel(missedFields)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_GRATUITY_OPTIONS_LABEL);
            }
            if (gratuityOption.getValue() == null && !containsGratuityValue(missedFields)) {
                missedFields.add(OnBoardMetricsAnalyticsConstants.DRG_ORDER_GRATUITY_OPTIONS_VALUE);
            }
        }
    }

    private final boolean containsGratuityValue(List<String> missedFields) {
        return missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_GRATUITY_OPTIONS_VALUE);
    }

    private final boolean containsGratuityLabel(List<String> missedFields) {
        return missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_GRATUITY_OPTIONS_LABEL);
    }

    private final boolean containsProductPrice(List<String> missedFields) {
        return missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_ITEM_DETAILS_TOTAL_PRICE);
    }

    private final boolean containsProductQuantity(List<String> missedFields) {
        return missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_ITEM_DETAILS_QUANTITY);
    }

    private final boolean containsProductName(List<String> missedFields) {
        return missedFields.contains(OnBoardMetricsAnalyticsConstants.DRG_ORDER_PURCHASE_DETAILS_ITEM_DETAILS_PRODUCT_NAME);
    }

    public final void trackMissedFields$dcl_onboard_folio_release(String eventName, String affectedView, List<String> missedFields) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(affectedView, OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW);
        Intrinsics.checkNotNullParameter(missedFields, "missedFields");
        HashMap map = new HashMap();
        map.put("stateroom", String.valueOf(this.guestData.getStateroom()));
        map.put("errorDescription", "missing.required.parameters");
        map.put("typeValue", StringUtils.join(missedFields, AnalyticsConstants.ANALYTICS_DELIMITER));
        map.put(OnBoardMetricsAnalyticsConstants.AFFECTED_VIEW, affectedView);
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.DIGITAL_RECEIPTS_EVENT_TYPE, eventName, map);
    }

    public final void trackRetrieveOrdersLoadingTime(long timeInMillis) {
        HashMap map = new HashMap();
        map.put("stateroom", String.valueOf(this.guestData.getStateroom()));
        map.put("typeValue", String.valueOf(timeInMillis));
        this.appMetricsHelper.recordCustomEvent(OnBoardMetricsAnalyticsConstants.DIGITAL_RECEIPTS_EVENT_TYPE, OnBoardMetricsAnalyticsConstants.DRG_RETRIEVE_ORDERS_TIME_EVENT_NAME, map);
    }

    public final void recordHandledException(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.appMetricsHelper.recordHandledException(e);
    }
}
