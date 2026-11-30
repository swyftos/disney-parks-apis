package com.disney.wdpro.eservices_ui.olci.utils;

import android.location.Location;
import com.coroutines.MMEConstants;
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.eservices_ui.commons.utils.DateTimeUtils;
import com.disney.wdpro.eservices_ui.olci.domain.AnalyticsData;
import com.disney.wdpro.eservices_ui.olci.domain.CheckInData;
import com.disney.wdpro.eservices_ui.olci.ui.fragments.EditNotificationsFragment;
import com.disney.wdpro.friendsservices.utils.TextUtils;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import uy.c;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b=\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u0000 v2\u00020\u0001:\u0004wxyvB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0011\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0013\u0010\u000eJ\u0019\u0010\u0014\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J=\u0010\u001b\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001e\u0010\u000eJ\u0019\u0010\u001f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001f\u0010\u0015J\u0019\u0010 \u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b \u0010\u0015J!\u0010\"\u001a\u00020\f2\u0006\u0010!\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\"\u0010\u000eJ\u0019\u0010#\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b#\u0010\u0015J\u0019\u0010$\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b$\u0010\u0015J\u0019\u0010%\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b%\u0010\u0015J\u0019\u0010&\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b&\u0010\u0015J!\u0010'\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b'\u0010\u000eJ)\u0010+\u001a\u00020\f2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b-\u0010\u0015J\u0017\u0010.\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b.\u0010\u0015J!\u00102\u001a\u00020\f2\u0006\u00100\u001a\u00020/2\b\u00101\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b4\u0010\u0015J\u0019\u00105\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b5\u0010\u0015J\u0019\u00106\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b6\u0010\u0015J\u0019\u00107\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b7\u0010\u0015J\u0019\u00108\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b8\u0010\u0015J\u0019\u00109\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b9\u0010\u0015J\u0019\u0010:\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b:\u0010\u0015J\u0019\u0010;\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b;\u0010\u0015J\u0019\u0010<\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b<\u0010\u0015J\u0019\u0010=\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b=\u0010\u0015J\u0019\u0010>\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b>\u0010\u0015J\u0019\u0010?\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b?\u0010\u0015J\u0019\u0010@\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b@\u0010\u0015J\u0019\u0010A\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bA\u0010\u0015J!\u0010B\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bB\u0010\u000eJ[\u0010B\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010\b2\b\u0010D\u001a\u0004\u0018\u00010\b2\u0006\u0010E\u001a\u00020\u00172\b\u0010F\u001a\u0004\u0018\u00010\b2\b\u0010G\u001a\u0004\u0018\u00010\b2\b\u0010H\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bB\u0010IJ\u0019\u0010J\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bJ\u0010\u0015J\u0019\u0010K\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bK\u0010\u0015J\u0019\u0010L\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bL\u0010\u0015J!\u0010M\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bM\u0010\u000eJ\u0019\u0010N\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bN\u0010\u0015J\u0019\u0010O\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bO\u0010\u0015J\u0019\u0010P\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bP\u0010\u0015J!\u0010R\u001a\u00020\f2\u0006\u0010Q\u001a\u00020(2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bR\u0010SJ!\u0010U\u001a\u00020\f2\u0006\u0010T\u001a\u00020(2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bU\u0010SJ!\u0010V\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bV\u0010\u000eJ\u0019\u0010W\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bW\u0010\u0015J\u0019\u0010X\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bX\u0010\u0015J-\u0010[\u001a\u00020\f2\b\u0010Y\u001a\u0004\u0018\u00010\b2\b\u0010Z\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b[\u0010\\J\u0019\u0010]\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b]\u0010\u0015J\u0019\u0010^\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b^\u0010\u0015J\u0019\u0010_\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b_\u0010\u0015J\u0019\u0010`\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b`\u0010\u0015J\u0019\u0010a\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\ba\u0010\u0015J3\u0010e\u001a\u00020\f2\u0006\u0010b\u001a\u00020\u00172\u0006\u0010c\u001a\u00020\u00172\b\u0010d\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\be\u0010fJ\u0019\u0010g\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bg\u0010\u0015J\u0019\u0010h\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bh\u0010\u0015J\u0019\u0010i\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bi\u0010\u0015J!\u0010j\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u001a\u001a\u00020\bH\u0016¢\u0006\u0004\bj\u0010kJ!\u0010l\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bl\u0010\u000eJ)\u0010q\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010n\u001a\u00020m2\u0006\u0010p\u001a\u00020oH\u0016¢\u0006\u0004\bq\u0010rJ!\u0010s\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bs\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010tR\u0014\u0010\u0005\u001a\u00020\u00048\u0012X\u0092\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010u¨\u0006z"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "dateTimeUtils", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;)V", "", "analyticsPageName", "Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;", "analyticsData", "", "trackOlciMainPageState", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;)V", "Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;", "checkInData", "trackStateRequiredFragment", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;)V", "trackStateReviewFragment", "trackRequiredAddAddressButton", "(Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;)V", "trackRequiredEditAddressButton", "", "addressValue", "paymentMethodValue", "magicBandsOptValue", "trackRequiredContinueButton", "(Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInData;Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;IILjava/lang/String;)V", "classSimpleName", "trackStateEditArrivalScreen", "trackEditArrivalDismissButton", "trackEditArrivalBackButton", "time", "trackEditArrivalContinueButton", "trackLearnToSkipFrontDeskNorgi", "trackSetPinsButton", "trackPinsBackButton", "trackPinsDismissButton", "trackStatePinsScreen", "", "usePinForEveryone", "guestsWithoutAPinCount", "trackPinsSaveButton", "(ZILcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;)V", "trackRequiredBackButton", "trackStartCheckIn", "Landroid/location/Location;", "location", "swid", "trackLocation", "(Landroid/location/Location;Ljava/lang/String;)V", "trackReviewBackButton", "trackReviewDismissButton", "trackRequiredScanCreditCard", "trackRequiredAddCreditCardManually", "trackRequiredTapOnEditCurrentCard", "trackEditAddress", "trackTermsAndConditions", "trackSubmit", "trackReviewTapOnEditCurrentCard", "trackReviewTapOnCurrentCard", "trackReviewScanCreditCard", "trackReviewAddCreditCardManually", "trackReviewViewPaymentDetails", "trackReviewUseDifferentCard", "trackStateOnSuccessfulCheckIn", "resortName", "oneSourceId", "bookingWindow", "bookingDate", "confirmationNumber", "arrivalTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;)V", "trackReviewEditRoomNotification", "trackReviewEditYourResortArrival", "trackReviewEditRoomLocationRequest", "trackStateRoomLocationRequestsScreen", "trackRoomLocationRequestsBackButton", "trackRoomLocationRequestsDismissButton", "trackRoomLocationRequestsContinueButton", "roomReadyOverLocation", "trackRoomLocationRequestsPrioritizeButton", "(ZLcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;)V", "selectedEntry", "trackRoomLocationRequestsListButton", "trackStateAddressScreen", "trackEditAddressBackButton", "trackEditAddressDismissButton", OlciAnalyticsUtils.ZIP_KEY, OlciAnalyticsUtils.STATE_KEY, "trackEditAddressContinueButton", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;)V", "trackEditAddressSaveToProfileButton", "trackStateEditNotificationsScreen", "trackEditNotificationsBackButton", "trackEditNotificationsDismissButton", "trackViewNotificationDetailsNorgie", "emailOptin", "mobileOptin", "actionDone", "trackEditNotificationsContinueButton", "(IILjava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;)V", "trackMagicBandsEditOrder", "trackMagicBandsEditOrderBackButton", "trackMagicBandsEditOrderDismissButton", "trackMagicBandsEditOrderContinueButton", "(Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;Ljava/lang/String;)V", "trackMagicBandsEditOrderScreen", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$SYWEvent;", MMEConstants.CUSTOM_INFO_LOG, "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$SYWCategory;", c.CATEGORY, "trackServiceYourWayEvent", "(Lcom/disney/wdpro/eservices_ui/olci/domain/AnalyticsData;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$SYWEvent;Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$SYWCategory;)V", "trackServiceYourWayStateEdit", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/eservices_ui/commons/utils/DateTimeUtils;", "Companion", "AnalyticsEvent", "SYWEvent", "SYWCategory", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class OlciAnalyticsUtils {

    @NotNull
    public static final String ADDED_EMAIL_ACTION = "Continue_Added_Email";

    @NotNull
    public static final String ADDED_MOBILE_ACTION = "Continue_Added_Mobile";

    @NotNull
    public static final String ADDRESS_KEY = "address";

    @NotNull
    private static final String ADDRESS_SCREEN_STATE = "tools/eservices/checkin/review/address";

    @NotNull
    private static final String ADDRESS_SCREEN_UPDATE_STATE = "tools/eservices/checkin/review/mod/address";

    @NotNull
    public static final String ADD_ADDRESS_ACTION = "AddAddress";

    @NotNull
    private static final String ADD_CARD_MANUAL_ACTION = "AddCardManually";

    @NotNull
    private static final String ADD_CARD_SCAN_ACTION = "ScanCard";

    @NotNull
    private static final String ADD_PAYMENT_MANUAL_ACTION = "AddPaymentManual";

    @NotNull
    private static final String ADD_PAYMENT_SCAN_ACTION = "AddPaymentScan";

    @NotNull
    private static final String ARRIVAL_SCREEN_STATE = "tools/eservices/checkin/review/arrivaltime";

    @NotNull
    private static final String ARRIVAL_SCREEN_UPDATE_STATE = "tools/eservices/checkin/review/mod/arrivaltime";

    @NotNull
    public static final String BACK_ACTION = "Back";

    @NotNull
    public static final String BOOKING_DATE_KEY = "booking.date";

    @NotNull
    private static final String BOOKING_TIME_KEY = "booking.time";

    @NotNull
    public static final String BOOKING_WINDOW_KEY = "booking.window";

    @NotNull
    public static final String CONFIRMATION_NUMBER_KEY = "confirmation";

    @NotNull
    public static final String CONTINUE_ACTION = "Continue";

    @NotNull
    private static final String DEFAULT_ID = "0";

    @NotNull
    public static final String DISMISS_ACTION = "Dismiss";

    @NotNull
    public static final String EDITED_BOTH_ACTION = "Continue_Edited_Both";

    @NotNull
    public static final String EDITED_EMAIL_ACTION = "Continue_Edited_Email";

    @NotNull
    public static final String EDITED_MOBILE_ACTION = "Continue_Edited_Mobile";

    @NotNull
    private static final String EDIT_MAGIC_BANDS_EDIT_ORDER_STATE = "tools/resort/checkin/magicbandsorder";

    @NotNull
    public static final String EDIT_NOTIFICATIONS_SCREEN_STATE = "tools/eservices/checkin/review/notifications";

    @NotNull
    private static final String EDIT_NOTIFICATIONS_SCREEN_UPDATE_STATE = "tools/eservices/checkin/review/mod/notifications";

    @NotNull
    private static final String EXISTING_CARD_ACTION = "ExistingCard";

    @NotNull
    private static final String GUEST_SWID_KEY = "guest.swid";
    public static final int HAS_NOT_OPTIN_INPUT = 0;
    public static final int HAS_OPTIN_INPUT = 1;

    @NotNull
    private static final String HOTEL_ACCOUNT_CHARGES_ACTION = "HotelAccountCharges";

    @NotNull
    public static final String LEARN_TO_SKIP_FRONT_DESK_ACTION = "LearnToSkipFrontDesk";

    @NotNull
    public static final String LENGTH_OF_STAY_KEY = "booking.lengthofstay";

    @NotNull
    private static final String LINK_CATEGORY_EDIT_ADDRESS = "OLCIAddress";

    @NotNull
    private static final String LINK_CATEGORY_EDIT_ARRIVAL = "OLCIResortArrival";

    @NotNull
    private static final String LINK_CATEGORY_EDIT_NOTIFICATIONS = "OLCIRoomNotifications";

    @NotNull
    private static final String LINK_CATEGORY_EDIT_ROOM_LOCATION_REQUESTS = "OLCIRoomLocation";

    @NotNull
    public static final String LINK_CATEGORY_KEY = "link.category";

    @NotNull
    private static final String LINK_CATEGORY_OLCI_EDIT = "OLCIServiceSelections";

    @NotNull
    public static final String LINK_CATEGORY_OLCI_LANDING = "OLCILanding";

    @NotNull
    public static final String LINK_CATEGORY_OLCI_MAGIC_BANDS_ORDER = "OLCIMagicBandsOrder";

    @NotNull
    public static final String LINK_CATEGORY_OLCI_REVIEW = "OLCIReview";

    @NotNull
    private static final String LINK_CATEGORY_PAYMENT = "OLCIPayment";

    @NotNull
    private static final String LINK_CATEGORY_PINS = "OLCIAccountPINS";

    @NotNull
    private static final String LINK_CATEGORY_UPDATE_EDIT_ADDRESS = "OLCIModAddress";

    @NotNull
    private static final String LINK_CATEGORY_UPDATE_EDIT_ARRIVAL = "OLCIModResortArrival";

    @NotNull
    private static final String LINK_CATEGORY_UPDATE_EDIT_NOTIFICATIONS = "OLCIModRoomNotifications";

    @NotNull
    private static final String LINK_CATEGORY_UPDATE_EDIT_ROOM_LOCATION_REQUESTS = "OLCIModRoomLocation";

    @NotNull
    private static final String LINK_CATEGORY_UPDATE_OLCI_LANDING = "OLCIModLanding";

    @NotNull
    private static final String LINK_CATEGORY_UPDATE_OLCI_REVIEW = "OLCIModReview";

    @NotNull
    private static final String LINK_CATEGORY_UPDATE_PAYMENT = "OLCIModPayment";

    @NotNull
    private static final String LINK_CATEGORY_UPDATE_PINS = "OLCIModAccountPINS";

    @NotNull
    private static final String LOCATION_LATITUDE_KEY = "lat";

    @NotNull
    private static final String LOCATION_LONGITUDE_KEY = "long";

    @NotNull
    public static final String MAGIC_BANDS_EDIT_ORDER_ACTION = "MagicBandsOrder_Edit";

    @NotNull
    private static final String MAGIC_BAND_EDIT_ORDER_STORE_KEY = "store";

    @NotNull
    private static final String MAGIC_BAND_EDIT_ORDER_STORE_VALUE = "Consumer";

    @NotNull
    public static final String MOBILE_KEY = "mobile";

    @NotNull
    private static final String NOTIFICATIONS_EMAIL_OPTIN_KEY = "email.optin";

    @NotNull
    public static final String NOTIFICATIONS_KEY = "notifications";

    @NotNull
    public static final String NOTIFICATIONS_KEY_BOTH_VALUE = "both";

    @NotNull
    public static final String NOTIFICATIONS_KEY_EMAIL_VALUE = "email";

    @NotNull
    public static final String NOTIFICATIONS_KEY_PHONE_VALUE = "phone";

    @NotNull
    private static final String NOTIFICATIONS_MOBILE_OPTIN_KEY = "mobile.optin";

    @NotNull
    public static final String ONE_SOURCE_ID_KEY = "onesourceid";

    @NotNull
    public static final String OPTIN = "optin";

    @NotNull
    public static final String PAGE_DETAIL_NAME_KEY = "page.detailname";

    @NotNull
    public static final String PARTY_SIZE_KEY = "party.size";

    @NotNull
    public static final String PAYMENT_METHOD_KEY = "paymentmethod";

    @NotNull
    private static final String PINS_SCREEN_STATE = "tools/resort/checkin/review/pins";

    @NotNull
    private static final String PINS_SCREEN_UPDATE_STATE = "tools/resort/checkin/review/mod/pins";

    @NotNull
    private static final String PRODUCT_KEY = "product";

    @NotNull
    public static final String REMOVED_EMAIL_ACTION = "Continue_Removed_Email";

    @NotNull
    public static final String REMOVED_MOBILE_ACTION = "Continue_Removed_Mobile";

    @NotNull
    public static final String REQUIRED_EDIT_ADDRESS_ACTION = "EditAddress";

    @NotNull
    private static final String REQUIRED_EDIT_CREDIT_CARD_ACTION = "EditPayment";

    @NotNull
    public static final String REQUIRED_SCREEN_STATE = "tools/resort/checkin/landing";

    @NotNull
    private static final String REVIEW_EDIT_ADDRESS_ACTION = "Address";

    @NotNull
    private static final String REVIEW_EDIT_ROOM_LOCATION_REQUEST_ACTION = "RoomLocationRequest";

    @NotNull
    private static final String REVIEW_EDIT_ROOM_NOTIFICATIONS_ACTION = "RoomNotifications";

    @NotNull
    private static final String REVIEW_EDIT_YOUR_RESORT_ARRIVAL_ACTION = "YourResortArrival";

    @NotNull
    public static final String REVIEW_SCREEN_STATE = "tools/resort/checkin/review";

    @NotNull
    private static final String REVIEW_SCREEN_UPDATE_STATE = "tools/resort/checkin/mod/review";

    @NotNull
    private static final String REVIEW_SYW_SCREEN_STATE = "tools/resort/checkin/review/serviceselections";

    @NotNull
    private static final String ROOM_LOCATION_REQUESTS_SCREEN_STATE = "tools/eservices/checkin/review/requests";

    @NotNull
    private static final String ROOM_LOCATION_REQUESTS_SCREEN_UPDATE_STATE = "tools/eservices/checkin/review/mod/requests";

    @NotNull
    private static final String ROOM_REQUESTS_OPTIONAL_IN = "Request_Optin";

    @NotNull
    private static final String ROOM_REQUESTS_OPTIONAL_OUT = "Request_Optout";

    @NotNull
    private static final String ROOM_REQUESTS_PRIORITIZE_IN = "Prioritize_Optin";

    @NotNull
    private static final String ROOM_REQUESTS_PRIORITIZE_OUT = "Prioritize_Optout";

    @NotNull
    private static final String SAVE_ADDRESS_ACTION = "SaveAddress";

    @NotNull
    private static final String SAVE_PINS_EVERYONE_ACTION = "SavePIN_Everyone";

    @NotNull
    private static final String SAVE_PINS_INDIVIDUAL_ACTION = "SavePIN_individual";

    @NotNull
    public static final String SEARCH_TIME_KEY = "search.time";

    @NotNull
    public static final String SET_PINS_ACTION = "SetPINS";

    @NotNull
    private static final String STATE_KEY = "state";

    @NotNull
    private static final String SUBMIT_ACTION = "Submit";

    @NotNull
    private static final String SUCCESSFUL_CHECK_IN_STATE = "tools/resort/checkin/confirmation";

    @NotNull
    private static final String SUCCESSFUL_CHECK_IN_UPDATE_STATE = "tools/resort/checkin/mod/confirmation";

    @NotNull
    private static final String TERMS_AND_CONDITIONS_ACTION = "OLCITermsandConditions";

    @NotNull
    private static final String USE_DIFFERENT_CARD_ACTION = "UseaDifferentCard";

    @NotNull
    private static final String VIEW_NOTIFICATION_DETAILS_ACTION = "ViewNotificationDetails";

    @NotNull
    private static final String VIEW_PAYMENT_DETAILS = "ViewPaymentDetails";

    @NotNull
    private static final String ZIP_KEY = "zip";

    @NotNull
    private final k analyticsHelper;

    @NotNull
    private final DateTimeUtils dateTimeUtils;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\bb\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004À\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$AnalyticsEvent;", "", "getAnalyticsName", "", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private interface AnalyticsEvent {
        @NotNull
        /* JADX INFO: renamed from: getAnalyticsName */
        String getCategory();
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\f\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$SYWCategory;", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$AnalyticsEvent;", "", c.CATEGORY, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCategory", "()Ljava/lang/String;", "LANDING", "REVIEW", "EDIT", "getAnalyticsName", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum SYWCategory implements AnalyticsEvent {
        LANDING(OlciAnalyticsUtils.LINK_CATEGORY_OLCI_LANDING),
        REVIEW(OlciAnalyticsUtils.LINK_CATEGORY_OLCI_REVIEW),
        EDIT(OlciAnalyticsUtils.LINK_CATEGORY_OLCI_EDIT);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String category;

        SYWCategory(String str) {
            this.category = str;
        }

        @NotNull
        public static EnumEntries<SYWCategory> getEntries() {
            return $ENTRIES;
        }

        @Override // com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils.AnalyticsEvent
        @NotNull
        /* JADX INFO: renamed from: getAnalyticsName, reason: from getter */
        public String getCategory() {
            return this.category;
        }

        @NotNull
        public final String getCategory() {
            return this.category;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0012\u001a\u00020\u0004H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$SYWEvent;", "Lcom/disney/wdpro/eservices_ui/olci/utils/OlciAnalyticsUtils$AnalyticsEvent;", "", "action", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getAction", "()Ljava/lang/String;", "STANDARD_TAP", "REDUCED_TAP", "ADDITIONAL_EXP_TAP", "ADDITIONAL_COL_TAP", "LEARN_MORE_TAP", "EDIT_TAP", "MODULE_SYW_VIEW", "EDIT_STANDARD_TAP", "EDIT_REDUCED_TAP", "getAnalyticsName", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum SYWEvent implements AnalyticsEvent {
        STANDARD_TAP("ServiceYourWay.Standard"),
        REDUCED_TAP("ServiceYourWay.NoHousekeeping"),
        ADDITIONAL_EXP_TAP("ServiceYourWay.AdditionalDetailsExpand"),
        ADDITIONAL_COL_TAP("ServiceYourWay.AdditionalDetailsCollapse"),
        LEARN_MORE_TAP("LearnMoreAboutServiceYourWay"),
        EDIT_TAP("ServiceYourWay.Edit"),
        MODULE_SYW_VIEW("ModuleView.ServiceYourWay"),
        EDIT_STANDARD_TAP("EditService.Standard"),
        EDIT_REDUCED_TAP("EditService.NoHousekeeping");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String action;

        SYWEvent(String str) {
            this.action = str;
        }

        @NotNull
        public static EnumEntries<SYWEvent> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getAction() {
            return this.action;
        }

        @Override // com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils.AnalyticsEvent
        @NotNull
        /* JADX INFO: renamed from: getAnalyticsName */
        public String getCategory() {
            return this.action;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SYWEvent.values().length];
            try {
                iArr[SYWEvent.STANDARD_TAP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SYWEvent.EDIT_STANDARD_TAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SYWEvent.EDIT_REDUCED_TAP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SYWEvent.REDUCED_TAP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SYWEvent.MODULE_SYW_VIEW.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public OlciAnalyticsUtils(@NotNull k kVar, @NotNull DateTimeUtils dateTimeUtils) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(dateTimeUtils, "dateTimeUtils");
        this.analyticsHelper = kVar;
        this.dateTimeUtils = dateTimeUtils;
    }

    public void trackEditAddress(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(REVIEW_EDIT_ADDRESS_ACTION, mapR);
        }
    }

    public void trackEditAddressBackButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ADDRESS : LINK_CATEGORY_EDIT_ADDRESS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(BACK_ACTION, mapR);
        }
    }

    public void trackEditAddressContinueButton(@Nullable String zip, @Nullable String state, @Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ADDRESS : LINK_CATEGORY_EDIT_ADDRESS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            mapR.put(ZIP_KEY, String.valueOf(zip));
            mapR.put(STATE_KEY, String.valueOf(state));
            this.analyticsHelper.b(CONTINUE_ACTION, mapR);
        }
    }

    public void trackEditAddressDismissButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ADDRESS : LINK_CATEGORY_EDIT_ADDRESS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(DISMISS_ACTION, mapR);
        }
    }

    public void trackEditAddressSaveToProfileButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ADDRESS : LINK_CATEGORY_EDIT_ADDRESS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(SAVE_ADDRESS_ACTION, mapR);
        }
    }

    public void trackEditArrivalBackButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ARRIVAL : LINK_CATEGORY_EDIT_ARRIVAL;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(BACK_ACTION, mapR);
        }
    }

    public void trackEditArrivalContinueButton(@NotNull String time, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(time, "time");
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ARRIVAL : LINK_CATEGORY_EDIT_ARRIVAL;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            mapR.put(SEARCH_TIME_KEY, time);
            this.analyticsHelper.b(CONTINUE_ACTION, mapR);
        }
    }

    public void trackEditArrivalDismissButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ARRIVAL : LINK_CATEGORY_EDIT_ARRIVAL;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(DISMISS_ACTION, mapR);
        }
    }

    public void trackEditNotificationsBackButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_NOTIFICATIONS : LINK_CATEGORY_EDIT_NOTIFICATIONS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(BACK_ACTION, mapR);
        }
    }

    public void trackEditNotificationsContinueButton(int emailOptin, int mobileOptin, @Nullable String actionDone, @Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_NOTIFICATIONS : LINK_CATEGORY_EDIT_NOTIFICATIONS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            mapR.put(NOTIFICATIONS_EMAIL_OPTIN_KEY, String.valueOf(emailOptin));
            mapR.put(NOTIFICATIONS_MOBILE_OPTIN_KEY, String.valueOf(mobileOptin));
            this.analyticsHelper.b(actionDone, mapR);
        }
    }

    public void trackEditNotificationsDismissButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_NOTIFICATIONS : LINK_CATEGORY_EDIT_NOTIFICATIONS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(DISMISS_ACTION, mapR);
        }
    }

    public void trackLearnToSkipFrontDeskNorgi(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_LANDING : LINK_CATEGORY_OLCI_LANDING;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(LEARN_TO_SKIP_FRONT_DESK_ACTION, mapR);
        }
    }

    public void trackLocation(@NotNull Location location, @Nullable String swid) {
        Intrinsics.checkNotNullParameter(location, "location");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.getDefault(), "%.8f", Arrays.copyOf(new Object[]{Double.valueOf(location.getLatitude())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mapR.put(LOCATION_LATITUDE_KEY, str);
        String str2 = String.format(Locale.getDefault(), "%.8f", Arrays.copyOf(new Object[]{Double.valueOf(location.getLongitude())}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        mapR.put(LOCATION_LONGITUDE_KEY, str2);
        mapR.put(GUEST_SWID_KEY, swid);
        this.analyticsHelper.p(location, mapR);
    }

    public void trackMagicBandsEditOrder(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_OLCI_REVIEW);
            this.analyticsHelper.b(MAGIC_BANDS_EDIT_ORDER_ACTION, mapR);
        }
    }

    public void trackMagicBandsEditOrderBackButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_OLCI_MAGIC_BANDS_ORDER);
            this.analyticsHelper.b(BACK_ACTION, mapR);
        }
    }

    public void trackMagicBandsEditOrderContinueButton(@Nullable AnalyticsData analyticsData, @NotNull String magicBandsOptValue) {
        Intrinsics.checkNotNullParameter(magicBandsOptValue, "magicBandsOptValue");
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_OLCI_MAGIC_BANDS_ORDER);
            mapR.put(OPTIN, magicBandsOptValue);
            this.analyticsHelper.b(CONTINUE_ACTION, mapR);
        }
    }

    public void trackMagicBandsEditOrderDismissButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, LINK_CATEGORY_OLCI_MAGIC_BANDS_ORDER);
            this.analyticsHelper.b(DISMISS_ACTION, mapR);
        }
    }

    public void trackMagicBandsEditOrderScreen(@NotNull String classSimpleName, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(classSimpleName, "classSimpleName");
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(MAGIC_BAND_EDIT_ORDER_STORE_KEY, MAGIC_BAND_EDIT_ORDER_STORE_VALUE);
            this.analyticsHelper.d(EDIT_MAGIC_BANDS_EDIT_ORDER_STATE, classSimpleName, mapR);
        }
    }

    public void trackOlciMainPageState(@NotNull String analyticsPageName, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(analyticsPageName, "analyticsPageName");
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(BOOKING_WINDOW_KEY, String.valueOf(analyticsData.getBookingWindow()));
            mapR.put(PAGE_DETAIL_NAME_KEY, analyticsData.getResortName());
            mapR.put(LENGTH_OF_STAY_KEY, String.valueOf(analyticsData.getLengthOfStay()));
            mapR.put(CONFIRMATION_NUMBER_KEY, analyticsData.getConfirmationNumber());
            mapR.put(BOOKING_DATE_KEY, analyticsData.getBookingDate());
            String oneSourceId = analyticsData.getOneSourceId();
            mapR.put(ONE_SOURCE_ID_KEY, (oneSourceId == null || oneSourceId.length() == 0) ? DEFAULT_ID : String.valueOf(analyticsData.getOneSourceId()));
            this.analyticsHelper.d(REQUIRED_SCREEN_STATE, analyticsPageName, mapR);
        }
    }

    public void trackPinsBackButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_PINS : LINK_CATEGORY_PINS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(BACK_ACTION, mapR);
        }
    }

    public void trackPinsDismissButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_PINS : LINK_CATEGORY_PINS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(DISMISS_ACTION, mapR);
        }
    }

    public void trackPinsSaveButton(boolean usePinForEveryone, int guestsWithoutAPinCount, @Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_PINS : LINK_CATEGORY_PINS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            mapR.put(PARTY_SIZE_KEY, String.valueOf(guestsWithoutAPinCount));
            if (usePinForEveryone) {
                this.analyticsHelper.b(SAVE_PINS_EVERYONE_ACTION, mapR);
            } else {
                this.analyticsHelper.b(SAVE_PINS_INDIVIDUAL_ACTION, mapR);
            }
        }
    }

    public void trackRequiredAddAddressButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_LANDING : LINK_CATEGORY_OLCI_LANDING;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(ADD_ADDRESS_ACTION, mapR);
        }
    }

    public void trackRequiredAddCreditCardManually(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_LANDING : LINK_CATEGORY_OLCI_LANDING;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(ADD_PAYMENT_MANUAL_ACTION, mapR);
        }
    }

    public void trackRequiredBackButton(@Nullable AnalyticsData analyticsData) {
        Map mapR = this.analyticsHelper.r();
        String str = (analyticsData == null || !analyticsData.getIsOlciCompleted()) ? LINK_CATEGORY_OLCI_LANDING : LINK_CATEGORY_UPDATE_OLCI_LANDING;
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, str);
        this.analyticsHelper.b(BACK_ACTION, mapR);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0058 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0067  */
    public void trackRequiredContinueButton(@Nullable CheckInData checkInData, @Nullable AnalyticsData analyticsData, int addressValue, int paymentMethodValue, @Nullable String magicBandsOptValue) {
        String str;
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str2 = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_LANDING : LINK_CATEGORY_OLCI_LANDING;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str2);
            mapR.put(BOOKING_WINDOW_KEY, String.valueOf(analyticsData.getBookingWindow()));
            try {
                mapR.put(SEARCH_TIME_KEY, this.dateTimeUtils.getCurrentTimeInAMPMOlciFormat());
            } catch (Exception unused) {
            }
            if (TextUtils.isEmpty(checkInData != null ? checkInData.getEmailNotification() : null)) {
                if (TextUtils.isEmpty(checkInData != null ? checkInData.getEmailNotification() : null)) {
                    str = NOTIFICATIONS_KEY_PHONE_VALUE;
                } else {
                    str = NOTIFICATIONS_KEY_EMAIL_VALUE;
                }
                mapR.put(NOTIFICATIONS_KEY, str);
            } else {
                if (TextUtils.isEmpty(checkInData != null ? checkInData.getMobileNotification() : null)) {
                    if (TextUtils.isEmpty(checkInData != null ? checkInData.getEmailNotification() : null)) {
                        str = NOTIFICATIONS_KEY_EMAIL_VALUE;
                    } else {
                        str = NOTIFICATIONS_KEY_PHONE_VALUE;
                    }
                    mapR.put(NOTIFICATIONS_KEY, str);
                } else {
                    mapR.put(NOTIFICATIONS_KEY, NOTIFICATIONS_KEY_BOTH_VALUE);
                }
            }
            mapR.put("address", String.valueOf(addressValue));
            mapR.put(PAYMENT_METHOD_KEY, String.valueOf(paymentMethodValue));
            if (magicBandsOptValue != null) {
                mapR.put(OPTIN, magicBandsOptValue);
            }
            this.analyticsHelper.b(CONTINUE_ACTION, mapR);
        }
    }

    public void trackRequiredEditAddressButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_LANDING : LINK_CATEGORY_OLCI_LANDING;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(REQUIRED_EDIT_ADDRESS_ACTION, mapR);
        }
    }

    public void trackRequiredScanCreditCard(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_LANDING : LINK_CATEGORY_OLCI_LANDING;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(ADD_PAYMENT_SCAN_ACTION, mapR);
        }
    }

    public void trackRequiredTapOnEditCurrentCard(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_LANDING : LINK_CATEGORY_OLCI_LANDING;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(REQUIRED_EDIT_CREDIT_CARD_ACTION, mapR);
        }
    }

    public void trackReviewAddCreditCardManually(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_PAYMENT : LINK_CATEGORY_PAYMENT;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(ADD_CARD_MANUAL_ACTION, mapR);
        }
    }

    public void trackReviewBackButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(BACK_ACTION, mapR);
        }
    }

    public void trackReviewDismissButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(DISMISS_ACTION, mapR);
        }
    }

    public void trackReviewEditRoomLocationRequest(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(REVIEW_EDIT_ROOM_LOCATION_REQUEST_ACTION, mapR);
        }
    }

    public void trackReviewEditRoomNotification(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(REVIEW_EDIT_ROOM_NOTIFICATIONS_ACTION, mapR);
        }
    }

    public void trackReviewEditYourResortArrival(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(REVIEW_EDIT_YOUR_RESORT_ARRIVAL_ACTION, mapR);
        }
    }

    public void trackReviewScanCreditCard(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_PAYMENT : LINK_CATEGORY_PAYMENT;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(ADD_CARD_SCAN_ACTION, mapR);
        }
    }

    public void trackReviewTapOnCurrentCard(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(EXISTING_CARD_ACTION, mapR);
        }
    }

    public void trackReviewTapOnEditCurrentCard(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(HOTEL_ACCOUNT_CHARGES_ACTION, mapR);
        }
    }

    public void trackReviewUseDifferentCard(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(USE_DIFFERENT_CARD_ACTION, mapR);
        }
    }

    public void trackReviewViewPaymentDetails(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_PAYMENT : LINK_CATEGORY_PAYMENT;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(VIEW_PAYMENT_DETAILS, mapR);
        }
    }

    public void trackRoomLocationRequestsBackButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ROOM_LOCATION_REQUESTS : LINK_CATEGORY_EDIT_ROOM_LOCATION_REQUESTS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(BACK_ACTION, mapR);
        }
    }

    public void trackRoomLocationRequestsContinueButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ROOM_LOCATION_REQUESTS : LINK_CATEGORY_EDIT_ROOM_LOCATION_REQUESTS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(CONTINUE_ACTION, mapR);
        }
    }

    public void trackRoomLocationRequestsDismissButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ROOM_LOCATION_REQUESTS : LINK_CATEGORY_EDIT_ROOM_LOCATION_REQUESTS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(DISMISS_ACTION, mapR);
        }
    }

    public void trackRoomLocationRequestsListButton(boolean selectedEntry, @Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ROOM_LOCATION_REQUESTS : LINK_CATEGORY_EDIT_ROOM_LOCATION_REQUESTS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(selectedEntry ? ROOM_REQUESTS_OPTIONAL_IN : ROOM_REQUESTS_OPTIONAL_OUT, mapR);
        }
    }

    public void trackRoomLocationRequestsPrioritizeButton(boolean roomReadyOverLocation, @Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_ROOM_LOCATION_REQUESTS : LINK_CATEGORY_EDIT_ROOM_LOCATION_REQUESTS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(roomReadyOverLocation ? ROOM_REQUESTS_PRIORITIZE_IN : ROOM_REQUESTS_PRIORITIZE_OUT, mapR);
        }
    }

    public void trackServiceYourWayEvent(@Nullable AnalyticsData analyticsData, @NotNull SYWEvent event, @NotNull SYWCategory category) {
        Intrinsics.checkNotNullParameter(event, MMEConstants.CUSTOM_INFO_LOG);
        Intrinsics.checkNotNullParameter(category, c.CATEGORY);
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, category.getCategory());
            int i = WhenMappings.$EnumSwitchMapping$0[event.ordinal()];
            if (i == 1) {
                mapR.put(PRODUCT_KEY, String.valueOf(analyticsData.getProductKey()));
            } else if (i == 2 || i == 3 || i == 4) {
                mapR.put(CONFIRMATION_NUMBER_KEY, analyticsData.getConfirmationNumber());
                mapR.put(LENGTH_OF_STAY_KEY, String.valueOf(analyticsData.getLengthOfStay()));
                mapR.put(PRODUCT_KEY, String.valueOf(analyticsData.getProductKey()));
            } else if (i == 5) {
                mapR.put(PAGE_DETAIL_NAME_KEY, analyticsData.getResortName());
                mapR.put(BOOKING_WINDOW_KEY, String.valueOf(analyticsData.getBookingWindow()));
                mapR.put(CONFIRMATION_NUMBER_KEY, analyticsData.getConfirmationNumber());
                mapR.put(PRODUCT_KEY, String.valueOf(analyticsData.getProductKey()));
            }
            this.analyticsHelper.b(event.getCategory(), mapR);
        }
    }

    public void trackServiceYourWayStateEdit(@NotNull String classSimpleName, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(classSimpleName, "classSimpleName");
        if (analyticsData != null) {
            k kVar = this.analyticsHelper;
            kVar.d(REVIEW_SYW_SCREEN_STATE, classSimpleName, kVar.r());
        }
    }

    public void trackSetPinsButton(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_LANDING : LINK_CATEGORY_OLCI_LANDING;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(SET_PINS_ACTION, mapR);
        }
    }

    public void trackStartCheckIn(@NotNull AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(analyticsData, "analyticsData");
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(LINK_CATEGORY_KEY, analyticsData.getPageKey());
        mapR.put(BOOKING_WINDOW_KEY, String.valueOf(analyticsData.getBookingWindow()));
        mapR.put(PAGE_DETAIL_NAME_KEY, analyticsData.getResortName());
        mapR.put(ONE_SOURCE_ID_KEY, !TextUtils.isEmpty(analyticsData.getOneSourceId()) ? String.valueOf(analyticsData.getOneSourceId()) : DEFAULT_ID);
        this.analyticsHelper.b("StartCheckIn", mapR);
    }

    public void trackStateAddressScreen(@NotNull String classSimpleName, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(classSimpleName, "classSimpleName");
        if (analyticsData != null) {
            String str = analyticsData.getIsOlciCompleted() ? ADDRESS_SCREEN_UPDATE_STATE : ADDRESS_SCREEN_STATE;
            k kVar = this.analyticsHelper;
            kVar.d(str, classSimpleName, kVar.r());
        }
    }

    public void trackStateEditArrivalScreen(@NotNull String classSimpleName, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(classSimpleName, "classSimpleName");
        if (analyticsData != null) {
            String str = analyticsData.getIsOlciCompleted() ? ARRIVAL_SCREEN_UPDATE_STATE : ARRIVAL_SCREEN_STATE;
            k kVar = this.analyticsHelper;
            kVar.d(str, classSimpleName, kVar.r());
        }
    }

    public void trackStateEditNotificationsScreen(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            this.analyticsHelper.d(analyticsData.getIsOlciCompleted() ? EDIT_NOTIFICATIONS_SCREEN_UPDATE_STATE : EDIT_NOTIFICATIONS_SCREEN_STATE, EditNotificationsFragment.class.getSimpleName(), this.analyticsHelper.r());
        }
    }

    public void trackStateOnSuccessfulCheckIn(@NotNull String analyticsPageName, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(analyticsPageName, "analyticsPageName");
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(PAGE_DETAIL_NAME_KEY, analyticsData.getResortName());
            mapR.put(ONE_SOURCE_ID_KEY, !TextUtils.isEmpty(analyticsData.getOneSourceId()) ? String.valueOf(analyticsData.getOneSourceId()) : DEFAULT_ID);
            mapR.put(CONFIRMATION_NUMBER_KEY, analyticsData.getConfirmationNumber());
            mapR.put(BOOKING_WINDOW_KEY, String.valueOf(analyticsData.getBookingWindow()));
            mapR.put(LENGTH_OF_STAY_KEY, String.valueOf(analyticsData.getLengthOfStay()));
            mapR.put(BOOKING_DATE_KEY, analyticsData.getBookingDate());
            this.analyticsHelper.d(analyticsData.getIsOlciCompleted() ? SUCCESSFUL_CHECK_IN_UPDATE_STATE : SUCCESSFUL_CHECK_IN_STATE, analyticsPageName, mapR);
        }
    }

    public void trackStatePinsScreen(@NotNull String analyticsPageName, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(analyticsPageName, "analyticsPageName");
        if (analyticsData != null) {
            this.analyticsHelper.d(analyticsData.getIsOlciCompleted() ? PINS_SCREEN_UPDATE_STATE : PINS_SCREEN_STATE, analyticsPageName, this.analyticsHelper.r());
        }
    }

    public void trackStateRequiredFragment(@Nullable String analyticsPageName, @Nullable CheckInData checkInData, @Nullable AnalyticsData analyticsData) {
        if (checkInData == null || analyticsData == null) {
            return;
        }
        Map mapR = this.analyticsHelper.r();
        Intrinsics.checkNotNull(mapR);
        mapR.put(BOOKING_WINDOW_KEY, String.valueOf(analyticsData.getBookingWindow()));
        mapR.put(PAGE_DETAIL_NAME_KEY, analyticsData.getResortName());
        mapR.put(LENGTH_OF_STAY_KEY, String.valueOf(analyticsData.getLengthOfStay()));
        mapR.put(CONFIRMATION_NUMBER_KEY, analyticsData.getConfirmationNumber());
        mapR.put(BOOKING_DATE_KEY, analyticsData.getBookingDate());
        String oneSourceId = analyticsData.getOneSourceId();
        String str = DEFAULT_ID;
        mapR.put(ONE_SOURCE_ID_KEY, (oneSourceId == null || oneSourceId.length() == 0) ? DEFAULT_ID : String.valueOf(analyticsData.getOneSourceId()));
        String mobileNotification = checkInData.getMobileNotification();
        if (mobileNotification != null && mobileNotification.length() != 0) {
            str = "1";
        }
        mapR.put(MOBILE_KEY, str);
        this.analyticsHelper.d(REQUIRED_SCREEN_STATE, analyticsPageName, mapR);
    }

    public void trackStateReviewFragment(@NotNull String analyticsPageName, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(analyticsPageName, "analyticsPageName");
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(PAGE_DETAIL_NAME_KEY, analyticsData.getResortName());
            String oneSourceId = analyticsData.getOneSourceId();
            mapR.put(ONE_SOURCE_ID_KEY, (oneSourceId == null || oneSourceId.length() == 0) ? DEFAULT_ID : String.valueOf(analyticsData.getOneSourceId()));
            mapR.put("search.window", String.valueOf(analyticsData.getBookingWindow()));
            mapR.put("search.date", analyticsData.getBookingDate());
            this.analyticsHelper.d(analyticsData.getIsOlciCompleted() ? REVIEW_SCREEN_UPDATE_STATE : REVIEW_SCREEN_STATE, analyticsPageName, mapR);
        }
    }

    public void trackStateRoomLocationRequestsScreen(@NotNull String classSimpleName, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(classSimpleName, "classSimpleName");
        if (analyticsData != null) {
            String str = analyticsData.getIsOlciCompleted() ? ROOM_LOCATION_REQUESTS_SCREEN_UPDATE_STATE : ROOM_LOCATION_REQUESTS_SCREEN_STATE;
            k kVar = this.analyticsHelper;
            kVar.d(str, classSimpleName, kVar.r());
        }
    }

    public void trackSubmit(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(SUBMIT_ACTION, mapR);
        }
    }

    public void trackTermsAndConditions(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_OLCI_REVIEW : LINK_CATEGORY_OLCI_REVIEW;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(TERMS_AND_CONDITIONS_ACTION, mapR);
        }
    }

    public void trackViewNotificationDetailsNorgie(@Nullable AnalyticsData analyticsData) {
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            String str = analyticsData.getIsOlciCompleted() ? LINK_CATEGORY_UPDATE_EDIT_NOTIFICATIONS : LINK_CATEGORY_EDIT_NOTIFICATIONS;
            Intrinsics.checkNotNull(mapR);
            mapR.put(LINK_CATEGORY_KEY, str);
            this.analyticsHelper.b(VIEW_NOTIFICATION_DETAILS_ACTION, mapR);
        }
    }

    public void trackStateOnSuccessfulCheckIn(@NotNull String analyticsPageName, @Nullable String resortName, @Nullable String oneSourceId, int bookingWindow, @Nullable String bookingDate, @Nullable String confirmationNumber, @Nullable String arrivalTime, @Nullable AnalyticsData analyticsData) {
        Intrinsics.checkNotNullParameter(analyticsPageName, "analyticsPageName");
        if (analyticsData != null) {
            Map mapR = this.analyticsHelper.r();
            Intrinsics.checkNotNull(mapR);
            mapR.put(PAGE_DETAIL_NAME_KEY, resortName);
            mapR.put(ONE_SOURCE_ID_KEY, !TextUtils.isEmpty(oneSourceId) ? String.valueOf(oneSourceId) : DEFAULT_ID);
            mapR.put(BOOKING_WINDOW_KEY, String.valueOf(bookingWindow));
            mapR.put(BOOKING_DATE_KEY, bookingDate);
            mapR.put(CONFIRMATION_NUMBER_KEY, confirmationNumber);
            mapR.put(BOOKING_TIME_KEY, String.valueOf(arrivalTime));
            this.analyticsHelper.d(analyticsData.getIsOlciCompleted() ? SUCCESSFUL_CHECK_IN_UPDATE_STATE : SUCCESSFUL_CHECK_IN_STATE, analyticsPageName, mapR);
        }
    }
}
