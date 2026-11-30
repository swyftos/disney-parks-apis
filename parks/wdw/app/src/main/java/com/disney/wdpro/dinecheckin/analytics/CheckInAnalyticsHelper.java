package com.disney.wdpro.dinecheckin.analytics;

import android.location.Location;
import com.disney.wdpro.commons.monitor.AnalyticsExtKt;
import com.disney.wdpro.commons.monitor.FinderExtKt;
import com.disney.wdpro.commons.monitor.TimeExtKt;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInDetails;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInSettings;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineTimeStatus;
import com.disney.wdpro.dinecheckin.services.checkin.model.DynamicContent;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.PartyMixSelection;
import com.disney.wdpro.dinecheckin.services.checkin.model.ReservationDetails;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationDetails;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationResponse;
import com.disney.wdpro.eservices_ui.commons.utils.CommonAnalyticsUtils;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u0000 Z2\u00020\u0001:\u0003[\\ZB\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JM\u0010\u0013\u001a\u00020\u00122\"\u0010\u000b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001a\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001a\u001a\u00020\u0012*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u00192\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 JE\u0010$\u001a\u00020\u00122\"\u0010!\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\"\u001a\u00020\u001d2\b\b\u0002\u0010#\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010%J;\u0010'\u001a\u00020\u00122\"\u0010&\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\bj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t`\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b)\u0010*J!\u0010)\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b)\u0010-J\u0017\u0010.\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b.\u0010\u0018J\u0017\u0010/\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b/\u0010\u0018J3\u00104\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b4\u00105J1\u00107\u001a\u00020\u00122\u0006\u00106\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b7\u00108J5\u00109\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\r\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u000102¢\u0006\u0004\b9\u0010:J-\u0010;\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b;\u0010<J\u001f\u00104\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b4\u0010=J;\u0010B\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u00103\u001a\u0002022\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bF\u0010EJ\u0015\u0010G\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bG\u0010EJ\r\u0010H\u001a\u00020\u0012¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\u0012¢\u0006\u0004\bJ\u0010IJ\u0015\u0010K\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\u0012¢\u0006\u0004\bM\u0010IJ\u0015\u0010N\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\bN\u0010EJ\r\u0010O\u001a\u00020\u0012¢\u0006\u0004\bO\u0010IJ\r\u0010P\u001a\u00020\u0012¢\u0006\u0004\bP\u0010IJ1\u0010Q\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u00103\u001a\u0002022\b\u0010A\u001a\u0004\u0018\u00010@¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010S\u001a\u00020\t¢\u0006\u0004\bT\u0010UJ\u001f\u0010W\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00152\b\b\u0002\u0010V\u001a\u00020\f¢\u0006\u0004\bW\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010XR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010Y¨\u0006]"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Lcom/disney/wdpro/commons/x;)V", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "map", "", "isFromQr", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "checkInStatus", "", "organizeDataForCheckInState", "(Ljava/util/HashMap;ZLcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "createMakeUpFormat", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)Ljava/lang/String;", "", "addCommonValues", "(Ljava/util/Map;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "(Ljava/util/Map;Lcom/disney/wdpro/service/model/dining/DiningItem;)V", "Ljava/util/Date;", "date", "formatDate", "(Ljava/util/Date;)Ljava/lang/String;", "context", "reservationDateTime", "checkInStatename", "addReservationDetails", "(Ljava/util/HashMap;Ljava/util/Date;Ljava/lang/String;)V", "contextMap", "putFacilityDetails", "(Ljava/util/HashMap;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "createProductString", "(Lcom/disney/wdpro/service/model/dining/DiningItem;)Ljava/lang/String;", "", "partySize", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;I)Ljava/lang/String;", "createProductWithExtraInformationString", "createProductForStartCheckIn", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper$CheckInState;", "checkInState", "Lgp/x;", "finderItem", "trackCheckInState", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper$CheckInState;Lgp/x;)V", "message", "trackCheckInUnavailableState", "(Ljava/lang/String;Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper$CheckInState;Lgp/x;)V", "trackReadyForCheckInState", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Lcom/disney/wdpro/service/model/dining/DiningItem;ZLgp/x;)V", "trackReadyForCheckInStateInPreCheckin", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Z)V", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Z)V", "Landroid/location/Location;", "location", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "locationSettingsResponse", "trackCheckInCTA", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Landroid/location/Location;Lgp/x;Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;)V", "trackReviewAndConfirmState", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "trackQuestionnaireConfirmAction", "trackStateConfirmation", "trackActionDismissPreCheckInLocationServices", "()V", "trackActionEnableLocationServices", "trackPushMessageState", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;)V", "trackBackAction", "trackViewMenuAction", "trackCloseAction", "trackDoneAction", "trackUserAlert", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Landroid/location/Location;Lgp/x;Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;)V", "alertMessage", "trackNotSoFastState", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Ljava/lang/String;)V", "triggerPartySizeTrackState", "trackQuestionnaireState", "Lcom/disney/wdpro/analytics/k;", "Lcom/disney/wdpro/commons/x;", "Companion", "CheckInState", "CheckInAction", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCheckInAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CheckInAnalyticsHelper.kt\ncom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,496:1\n1#2:497\n*E\n"})
public final class CheckInAnalyticsHelper {

    @NotNull
    private static final String CHECK_DINE_DATE_FORMAT = "yyyy-MM-dd";

    @NotNull
    private static final String CHECK_DINE_HH_FORMAT = "HH:mm";

    @NotNull
    private static final String CHECK_DINE_STORE = "Dining";

    @NotNull
    private static final String CHECK_IN_STATUS = "status";

    @NotNull
    public static final String DINE_CHECK_IN = "DineCheckIn";

    @NotNull
    public static final String DINE_CHECK_IN_ALERT = "DineCheckInAlert";

    @NotNull
    public static final String DINING = "Dining";

    @NotNull
    public static final String DINING_RES_CHECK_IN_ALERT = "DiningResCheckInAlert";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final com.disney.wdpro.commons.x time;
    public static final int $stable = 8;
    private static final String TAG = CheckInAnalyticsHelper.class.getSimpleName();

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper$CheckInAction;", "", "<init>", "(Ljava/lang/String;I)V", CommonAnalyticsUtils.START_CHECK_IN_ACTION, "Continue", "Confirm", "PushMessage", "Back", "Close", "EnableLocationServices", "Dismiss", "UserAlert", "Done", "ViewMenu", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum CheckInAction {
        StartCheckIn,
        Continue,
        Confirm,
        PushMessage,
        Back,
        Close,
        EnableLocationServices,
        Dismiss,
        UserAlert,
        Done,
        ViewMenu;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<CheckInAction> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper$CheckInState;", "", "reference", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getReference", "()Ljava/lang/String;", "Reserved", "ReadyForCheckIn", "Unavailable", "Missed", "Ready", "CheckedIn", "DetailView", "ReviewAndConfirmView", "ConfirmationView", "NotSoFast", "PartySizeInit", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum CheckInState {
        Reserved("tools/dining/reservations/detailview/reserved"),
        ReadyForCheckIn("tools/dining/reservations/detailview/readyforcheckin"),
        Unavailable("tools/dining/reservations/detailview/unavailable"),
        Missed("tools/dining/reservations/detailview/missed"),
        Ready("tools/dining/reservations/detailview/ready"),
        CheckedIn("tools/dining/reservations/detailview/checkedin"),
        DetailView("tools/dining/reservations/detailview"),
        ReviewAndConfirmView("tools/dining/checkin/reviewandconfirm"),
        ConfirmationView("tools/dining/checkin/confirmation"),
        NotSoFast("tools/dining/checkin/notsofast"),
        PartySizeInit("tools/dining/checkin/partysize");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String reference;

        CheckInState(String str) {
            this.reference = str;
        }

        @NotNull
        public static EnumEntries<CheckInState> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getReference() {
            return this.reference;
        }
    }

    @Inject
    public CheckInAnalyticsHelper(@NotNull com.disney.wdpro.analytics.k kVar, @NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.analyticsHelper = kVar;
        this.time = xVar;
    }

    private final void addCommonValues(Map<String, String> map, CheckInSession checkInSession) {
        DiningItem diningItem;
        if (checkInSession == null || (diningItem = checkInSession.getDiningItem()) == null) {
            return;
        }
        map.put("diningres.confirmation", diningItem.getConfirmationNumber());
        map.put("page.detailname", checkInSession.getFacilityName());
        map.put("onesourceid", y.e(diningItem.getFacilityId()));
    }

    private final void addReservationDetails(HashMap<String, String> context, Date reservationDateTime, String checkInStatename) {
        context.put(EventConstantsKt.CHECK_IN_RESERVATION_DATE_KEY, TimeExtKt.formatServiceDateWithSlashCalendar(this.time, reservationDateTime));
        String str = this.time.C().format(reservationDateTime);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        context.put("booking.time", new Regex("\\s+").replace(str, ""));
        if (checkInStatename.equals("Missed")) {
            return;
        }
        com.disney.wdpro.commons.x xVar = this.time;
        context.put(EventConstantsKt.CHECK_IN_RESERVATION_WINDOW_KEY, String.valueOf(xVar.f(xVar.j(xVar.i().getTimeInMillis()), reservationDateTime)));
        context.put(EventConstantsKt.CHECK_IN_RESERVATION_TIME_KEY, this.time.C().format(reservationDateTime));
    }

    static /* synthetic */ void addReservationDetails$default(CheckInAnalyticsHelper checkInAnalyticsHelper, HashMap map, Date date, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = "";
        }
        checkInAnalyticsHelper.addReservationDetails(map, date, str);
    }

    private final String createMakeUpFormat(CheckInSession checkInSession) {
        PartyMixSelection partyMixSelectionCreatePartyMixSelectionModel = checkInSession.createPartyMixSelectionModel();
        return AnalyticsExtKt.formatPartyMakeUp(partyMixSelectionCreatePartyMixSelectionModel.getAdult(), partyMixSelectionCreatePartyMixSelectionModel.getChild(), partyMixSelectionCreatePartyMixSelectionModel.getInfant());
    }

    private final String createProductForStartCheckIn(CheckInSession checkInSession) {
        StringBuilder sb = new StringBuilder();
        sb.append(createProductString(checkInSession, checkInSession.getOriginalPartySize()));
        DiningItem diningItem = checkInSession.getDiningItem();
        String confirmationNumber = diningItem != null ? diningItem.getConfirmationNumber() : null;
        if (confirmationNumber != null && confirmationNumber.length() != 0) {
            sb.append(";;evar15=" + confirmationNumber);
        }
        DiningItem diningItem2 = checkInSession.getDiningItem();
        String timeDifferenceBetweenStartTimeAndCurrentTime = diningItem2 != null ? AnalyticsExtKt.getTimeDifferenceBetweenStartTimeAndCurrentTime(diningItem2, this.time) : null;
        if (timeDifferenceBetweenStartTimeAndCurrentTime != null && timeDifferenceBetweenStartTimeAndCurrentTime.length() != 0) {
            sb.append("|evar17=" + timeDifferenceBetweenStartTimeAndCurrentTime);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String createProductString(DiningItem diningItem) {
        String strE = y.e(diningItem.getFacilityId());
        List participantGuests = diningItem.getParticipantGuests();
        return "DineCheckIn;" + strE + ";" + (participantGuests != null ? Integer.valueOf(participantGuests.size()) : null) + ";0.00";
    }

    static /* synthetic */ String createProductString$default(CheckInAnalyticsHelper checkInAnalyticsHelper, CheckInSession checkInSession, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = checkInSession.getCurrentPartySize();
        }
        return checkInAnalyticsHelper.createProductString(checkInSession, i);
    }

    private final String createProductWithExtraInformationString(CheckInSession checkInSession) {
        Date dateW;
        StringBuilder sb = new StringBuilder();
        sb.append(createProductString$default(this, checkInSession, 0, 2, null));
        DiningItem diningItem = checkInSession.getDiningItem();
        String confirmationNumber = diningItem != null ? diningItem.getConfirmationNumber() : null;
        if (confirmationNumber != null && confirmationNumber.length() != 0) {
            sb.append(";;evar15=" + confirmationNumber);
        }
        sb.append("|evar16=" + AnalyticsExtKt.createPartyMakeUpFormat(checkInSession));
        DiningItem diningItem2 = checkInSession.getDiningItem();
        String timeDifferenceBetweenStartTimeAndCurrentTime = diningItem2 != null ? AnalyticsExtKt.getTimeDifferenceBetweenStartTimeAndCurrentTime(diningItem2, this.time) : null;
        if (timeDifferenceBetweenStartTimeAndCurrentTime != null && timeDifferenceBetweenStartTimeAndCurrentTime.length() != 0) {
            sb.append("|evar17=" + timeDifferenceBetweenStartTimeAndCurrentTime);
        }
        DiningItem diningItem3 = checkInSession.getDiningItem();
        if (diningItem3 == null || (dateW = diningItem3.getStartDateTime()) == null) {
            dateW = this.time.w();
        }
        Intrinsics.checkNotNull(dateW);
        sb.append("|evar18=" + formatDate(dateW));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String formatDate(Date date) {
        String strH = this.time.h(date, CHECK_DINE_DATE_FORMAT);
        Intrinsics.checkNotNullExpressionValue(strH, "formatDate(...)");
        return strH;
    }

    private final void organizeDataForCheckInState(HashMap<String, String> map, boolean isFromQr, DiningItem diningItem, CheckInStatusResponse checkInStatus) {
        ReservationDetails reservationDetails;
        DineTimeStatus status;
        CheckInDetails checkinDetails;
        map.put("diningres.confirmation", diningItem.getConfirmationNumber());
        String strName = null;
        String checkinMessage = (checkInStatus == null || (checkinDetails = checkInStatus.getCheckinDetails()) == null) ? null : checkinDetails.getCheckinMessage();
        if (checkinMessage == null) {
            checkinMessage = "";
        }
        map.put("alert.message", checkinMessage);
        map.put("onesourceid", y.e(diningItem.getFacilityId()));
        map.put("mealperiod", diningItem.getMealPeriod());
        Date startDateTime = diningItem.getStartDateTime();
        Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
        addReservationDetails$default(this, map, startDateTime, null, 4, null);
        map.put("&&products", createProductString(diningItem));
        if (checkInStatus != null && (reservationDetails = checkInStatus.getReservationDetails()) != null && (status = reservationDetails.getStatus()) != null) {
            strName = status.name();
        }
        map.put("status", strName != null ? strName : "");
        map.put("booking.window", AnalyticsExtKt.getTimeDifferenceBetweenStartTimeAndCurrentTime(diningItem, this.time));
        map.put("store", "DineCheckIn");
        if (isFromQr) {
            String facilityName = diningItem.getFacilityName();
            Intrinsics.checkNotNullExpressionValue(facilityName, "getFacilityName(...)");
            map.put(EventConstantsKt.CHECK_QR_TRACKING_CODE, AnalyticsExtKt.createQrFormat(facilityName));
        }
    }

    private final void putFacilityDetails(HashMap<String, String> contextMap, CheckInSession checkInSession) {
        contextMap.put("page.detailname", checkInSession.getFacilityName());
        contextMap.put("onesourceid", y.e(checkInSession.getFinderItem().getId()));
    }

    public static /* synthetic */ void trackCheckInState$default(CheckInAnalyticsHelper checkInAnalyticsHelper, CheckInSession checkInSession, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        checkInAnalyticsHelper.trackCheckInState(checkInSession, z);
    }

    public static /* synthetic */ void trackQuestionnaireState$default(CheckInAnalyticsHelper checkInAnalyticsHelper, CheckInSession checkInSession, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        checkInAnalyticsHelper.trackQuestionnaireState(checkInSession, z);
    }

    public static /* synthetic */ void trackReadyForCheckInState$default(CheckInAnalyticsHelper checkInAnalyticsHelper, CheckInStatusResponse checkInStatusResponse, DiningItem diningItem, boolean z, gp.x xVar, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        checkInAnalyticsHelper.trackReadyForCheckInState(checkInStatusResponse, diningItem, z, xVar);
    }

    public static /* synthetic */ void trackReadyForCheckInStateInPreCheckin$default(CheckInAnalyticsHelper checkInAnalyticsHelper, CheckInStatusResponse checkInStatusResponse, CheckInSession checkInSession, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            checkInSession = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        checkInAnalyticsHelper.trackReadyForCheckInStateInPreCheckin(checkInStatusResponse, checkInSession, z);
    }

    public final void trackActionDismissPreCheckInLocationServices() {
        this.analyticsHelper.b("Dismiss", MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", DINING_RES_CHECK_IN_ALERT)}));
    }

    public final void trackActionEnableLocationServices() {
        this.analyticsHelper.b("EnableLocationServices", MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", DINE_CHECK_IN_ALERT)}));
    }

    public final void trackBackAction() {
        HashMap map = new HashMap();
        map.put("link.category", "DineCheckIn");
        this.analyticsHelper.b("Back", map);
    }

    public final void trackCheckInCTA(@NotNull CheckInSession checkInSession, @Nullable CheckInStatusResponse checkInStatus, @Nullable Location location, @NotNull gp.x finderItem, @Nullable LocationSettingsResponse locationSettingsResponse) {
        Date dateW;
        Date dateW2;
        Coordinates locationCoordinates;
        CheckInSettings checkinSettings;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        HashMap map = new HashMap();
        addCommonValues(map, checkInSession);
        DiningItem diningItem = checkInSession.getDiningItem();
        String mealPeriod = diningItem != null ? diningItem.getMealPeriod() : null;
        if (mealPeriod == null) {
            mealPeriod = "";
        }
        map.put("mealperiod", mealPeriod);
        DiningItem diningItem2 = checkInSession.getDiningItem();
        String timeDifferenceBetweenStartTimeAndCurrentTime = diningItem2 != null ? AnalyticsExtKt.getTimeDifferenceBetweenStartTimeAndCurrentTime(diningItem2, this.time) : null;
        if (timeDifferenceBetweenStartTimeAndCurrentTime == null) {
            timeDifferenceBetweenStartTimeAndCurrentTime = "";
        }
        map.put("booking.window", timeDifferenceBetweenStartTimeAndCurrentTime);
        DiningItem diningItem3 = checkInSession.getDiningItem();
        if (diningItem3 == null || (dateW = diningItem3.getStartDateTime()) == null) {
            dateW = this.time.w();
        }
        Intrinsics.checkNotNull(dateW);
        map.put("booking.date", formatDate(dateW));
        SimpleDateFormat simpleDateFormatC = this.time.C();
        DiningItem diningItem4 = checkInSession.getDiningItem();
        if (diningItem4 == null || (dateW2 = diningItem4.getStartDateTime()) == null) {
            dateW2 = this.time.w();
        }
        String str = simpleDateFormatC.format(dateW2);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        map.put("booking.time", new Regex("\\s+").replace(str, ""));
        map.put("link.category", "DineCheckIn");
        map.put(EventConstantsKt.CHECK_IN_PARTY_SIZE, String.valueOf(checkInSession.getOriginalPartySize()));
        map.put("&&products", createProductForStartCheckIn(checkInSession));
        if (locationSettingsResponse == null || (checkinSettings = locationSettingsResponse.getCheckinSettings()) == null || (locationCoordinates = checkinSettings.getLocationCoordinates()) == null) {
            locationCoordinates = FinderExtKt.getLocationCoordinates(finderItem);
        }
        if (checkInStatus != null) {
            map.put("distance", String.valueOf(tq.a.b(locationCoordinates, location != null ? tq.a.f(location) : null)));
            this.analyticsHelper.b(CommonAnalyticsUtils.START_CHECK_IN_ACTION, map);
        }
    }

    public final void trackCheckInState(@Nullable CheckInStatusResponse checkInStatus, @Nullable DiningItem diningItem, @NotNull CheckInState checkInState, @Nullable gp.x finderItem) {
        ReservationDetails reservationDetails;
        ReservationDetails reservationDetails2;
        DineTimeStatus status;
        CheckInDetails checkinDetails;
        Intrinsics.checkNotNullParameter(checkInState, "checkInState");
        HashMap<String, String> map = new HashMap<>();
        Integer numValueOf = null;
        if (diningItem != null) {
            map.put("diningres.confirmation", diningItem.getConfirmationNumber());
            String name = finderItem != null ? finderItem.getName() : null;
            if (name == null) {
                name = "";
            }
            map.put("page.detailname", name);
            map.put("onesourceid", y.e(diningItem.getFacilityId()));
            map.put("location", diningItem.getLand());
            map.put(EventConstantsKt.CHECK_IN_PARK_KEY, diningItem.getLocation());
            Date startDateTime = diningItem.getStartDateTime();
            Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
            addReservationDetails(map, startDateTime, checkInState.name());
            map.put("mealperiod", diningItem.getMealPeriod());
            map.put("booking.window", AnalyticsExtKt.getTimeDifferenceBetweenStartTimeAndCurrentTime(diningItem, this.time));
            map.put("&&products", createProductString(diningItem));
        }
        String checkinMessage = (checkInStatus == null || (checkinDetails = checkInStatus.getCheckinDetails()) == null) ? null : checkinDetails.getCheckinMessage();
        if (checkinMessage == null) {
            checkinMessage = "";
        }
        map.put("alert.message", checkinMessage);
        String strName = (checkInStatus == null || (reservationDetails2 = checkInStatus.getReservationDetails()) == null || (status = reservationDetails2.getStatus()) == null) ? null : status.name();
        map.put("status", strName != null ? strName : "");
        if (checkInStatus != null && (reservationDetails = checkInStatus.getReservationDetails()) != null) {
            numValueOf = Integer.valueOf(reservationDetails.getPartySize());
        }
        map.put(EventConstantsKt.CHECK_IN_PARTY_SIZE, String.valueOf(numValueOf));
        map.put("store", "DineCheckIn");
        this.analyticsHelper.d(checkInState.getReference(), TAG, map);
    }

    public final void trackCheckInUnavailableState(@NotNull String message, @Nullable DiningItem diningItem, @NotNull CheckInState checkInState, @Nullable gp.x finderItem) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(checkInState, "checkInState");
        HashMap map = new HashMap();
        if (diningItem != null) {
            map.put("diningres.confirmation", diningItem.getConfirmationNumber());
            String name = finderItem != null ? finderItem.getName() : null;
            if (name == null) {
                name = "";
            }
            map.put("page.detailname", name);
            String strE = y.e(diningItem.getFacilityId());
            map.put("onesourceid", strE);
            map.put("mealperiod", diningItem.getMealPeriod());
            map.put("booking.window", AnalyticsExtKt.getTimeDifferenceBetweenStartTimeAndCurrentTime(diningItem, this.time));
            String strValueOf = String.valueOf(diningItem.getPartyMix().getNumberOfGuests());
            map.put("&&products", "DineCheckIn;" + strE + ";" + strValueOf + ";0.00");
        }
        map.put("alert.message", message);
        map.put("status", checkInState.name());
        map.put("store", "DineCheckIn");
        if (diningItem != null) {
            this.analyticsHelper.d(checkInState.getReference(), TAG, map);
        }
    }

    public final void trackCloseAction() {
        HashMap map = new HashMap();
        map.put("link.category", "DineCheckIn");
        this.analyticsHelper.b("Close", map);
    }

    public final void trackDoneAction() {
        HashMap map = new HashMap();
        map.put("link.category", "DineCheckIn");
        this.analyticsHelper.b("Done", map);
    }

    public final void trackNotSoFastState(@Nullable DiningItem diningItem, @NotNull String alertMessage) {
        Intrinsics.checkNotNullParameter(alertMessage, "alertMessage");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        addCommonValues(linkedHashMap, diningItem);
        linkedHashMap.put("store", "Dining");
        linkedHashMap.put("alert.message", alertMessage);
        this.analyticsHelper.d(CheckInState.NotSoFast.getReference(), TAG, linkedHashMap);
    }

    public final void trackPushMessageState(@NotNull CheckInStatusResponse checkInStatus) {
        Intrinsics.checkNotNullParameter(checkInStatus, "checkInStatus");
        HashMap map = new HashMap();
        this.analyticsHelper.b("PushMessage", map);
    }

    public final void trackQuestionnaireConfirmAction(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap<String, String> map = new HashMap<>();
        putFacilityDetails(map, checkInSession);
        map.put("&&products", createProductString$default(this, checkInSession, 0, 2, null));
        map.put(EventConstantsKt.CHECK_IN_PARTY_SIZE, String.valueOf(checkInSession.getCurrentPartySize()));
        map.put("link.category", "DineCheckIn");
        map.put("store", "Dining");
        map.put("party.makeup", AnalyticsExtKt.createPartyMakeUpFormat(checkInSession));
        String strBuildNotificationS2List = MixedAnalyticsHelperImplKt.buildNotificationS2List(checkInSession);
        if (strBuildNotificationS2List != null) {
            map.put("s.list2", strBuildNotificationS2List);
        }
        this.analyticsHelper.b("Confirm", map);
    }

    public final void trackQuestionnaireState(@NotNull CheckInSession checkInSession, boolean triggerPartySizeTrackState) {
        SearchDiningReservationDetails reservationDetails;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        map.put("page.detailname", checkInSession.getFinderItem().getName());
        map.put("onesourceid", y.e(checkInSession.getFinderItem().getId()));
        Integer numValueOf = null;
        map.put("&&products", createProductString$default(this, checkInSession, 0, 2, null));
        map.put("store", "DineCheckIn");
        SearchDiningReservationResponse searchDiningReservationResponse = checkInSession.getSearchDiningReservationResponse();
        if (searchDiningReservationResponse != null && (reservationDetails = searchDiningReservationResponse.getReservationDetails()) != null) {
            numValueOf = Integer.valueOf(reservationDetails.getPartySize());
        }
        map.put("search.partysize", String.valueOf(numValueOf));
        com.disney.wdpro.analytics.k kVar = this.analyticsHelper;
        String statePath = QuestionnaireStates.CheckInInit.getStatePath();
        String str = TAG;
        kVar.d(statePath, str, map);
        if (triggerPartySizeTrackState) {
            HashMap map2 = new HashMap();
            map2.put("page.detailname", checkInSession.getFinderItem().getName());
            map2.put("onesourceid", y.e(checkInSession.getFinderItem().getId()));
            map2.put("store", "Dining");
            this.analyticsHelper.d(CheckInState.PartySizeInit.getReference(), str, map2);
        }
    }

    public final void trackReadyForCheckInState(@Nullable CheckInStatusResponse checkInStatus, @Nullable DiningItem diningItem, boolean isFromQr, @Nullable gp.x finderItem) {
        String name;
        HashMap<String, String> map = new HashMap<>();
        if (diningItem != null) {
            if (finderItem != null && (name = finderItem.getName()) != null) {
                map.put("page.detailname", name);
            }
            organizeDataForCheckInState(map, isFromQr, diningItem, checkInStatus);
            this.analyticsHelper.d(CheckInState.ReadyForCheckIn.getReference(), TAG, map);
        }
    }

    public final void trackReadyForCheckInStateInPreCheckin(@Nullable CheckInStatusResponse checkInStatus, @Nullable CheckInSession checkInSession, boolean isFromQr) {
        DiningItem diningItem;
        HashMap<String, String> map = new HashMap<>();
        if (checkInSession == null || (diningItem = checkInSession.getDiningItem()) == null) {
            return;
        }
        map.put("page.detailname", checkInSession.getFacilityName());
        organizeDataForCheckInState(map, isFromQr, diningItem, checkInStatus);
        this.analyticsHelper.d(CheckInState.ReadyForCheckIn.getReference(), TAG, map);
    }

    public final void trackReviewAndConfirmState(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap<String, String> map = new HashMap<>();
        putFacilityDetails(map, checkInSession);
        map.put(EventConstantsKt.CHECK_IN_PARTY_SIZE, String.valueOf(checkInSession.getCurrentPartySize()));
        map.put("party.makeup", AnalyticsExtKt.createPartyMakeUpFormat(checkInSession));
        map.put("&&products", createProductString$default(this, checkInSession, 0, 2, null));
        map.put("store", "DineCheckIn");
        this.analyticsHelper.d(CheckInState.ReviewAndConfirmView.getReference(), TAG, map);
    }

    public final void trackStateConfirmation(@NotNull CheckInSession checkInSession) {
        SearchDiningReservationDetails reservationDetails;
        String status;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        DiningItem diningItem = checkInSession.getDiningItem();
        if (diningItem != null) {
            addCommonValues(map, checkInSession);
            map.put("mealperiod", diningItem.getMealPeriod());
            map.put("booking.window", AnalyticsExtKt.getTimeDifferenceBetweenStartTimeAndCurrentTime(diningItem, this.time));
            Date startDateTime = diningItem.getStartDateTime();
            Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
            map.put("booking.date", formatDate(startDateTime));
        }
        map.put("&&products", createProductWithExtraInformationString(checkInSession));
        map.put(EventConstantsKt.CHECK_IN_PARTY_SIZE, String.valueOf(checkInSession.getCurrentPartySize()));
        map.put("party.makeup", createMakeUpFormat(checkInSession));
        map.put("dinenew.complete", "1");
        String strBuildNotificationS2List = MixedAnalyticsHelperImplKt.buildNotificationS2List(checkInSession);
        if (strBuildNotificationS2List != null) {
        }
        SearchDiningReservationResponse searchDiningReservationResponse = checkInSession.getSearchDiningReservationResponse();
        if (searchDiningReservationResponse != null && (reservationDetails = searchDiningReservationResponse.getReservationDetails()) != null && (status = reservationDetails.getStatus()) != null) {
        }
        map.put("store", "DineCheckIn");
        this.analyticsHelper.d(CheckInState.ConfirmationView.getReference(), TAG, map);
    }

    public final void trackUserAlert(@NotNull CheckInSession checkInSession, @Nullable Location location, @NotNull gp.x finderItem, @Nullable LocationSettingsResponse locationSettingsResponse) {
        Coordinates locationCoordinates;
        CheckInSettings checkinSettings;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        if (locationSettingsResponse == null || (checkinSettings = locationSettingsResponse.getCheckinSettings()) == null || (locationCoordinates = checkinSettings.getLocationCoordinates()) == null) {
            locationCoordinates = FinderExtKt.getLocationCoordinates(finderItem);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DynamicContent dynamicContent = checkInSession.getLocationSettingsResponse().getDynamicContent();
        if (dynamicContent != null) {
            linkedHashMap.put("alert.title", dynamicContent.getDistanceInMetersMessageTitle());
        }
        linkedHashMap.put("link.category", "DineCheckIn");
        linkedHashMap.put("distance", String.valueOf(tq.a.b(locationCoordinates, location != null ? tq.a.f(location) : null)));
        this.analyticsHelper.b("UserAlert", linkedHashMap);
    }

    public final void trackViewMenuAction(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        map.put("link.category", "DineCheckIn");
        map.put("page.detailname", checkInSession.getFacilityName());
        map.put("onesourceid", y.e(checkInSession.getFacilityId()));
        this.analyticsHelper.b("ViewMenu", map);
    }

    private final String createProductString(CheckInSession checkInSession, int partySize) {
        return "DineCheckIn;" + y.e(checkInSession.getFinderItem().getId()) + ";" + partySize + ";0.00";
    }

    private final void addCommonValues(Map<String, String> map, DiningItem diningItem) {
        if (diningItem != null) {
            map.put("diningres.confirmation", diningItem.getConfirmationNumber());
            map.put("page.detailname", diningItem.getFacilityName());
            map.put("onesourceid", y.e(diningItem.getFacilityId()));
        }
    }

    public final void trackCheckInState(@NotNull CheckInSession checkInSession, boolean isFromQr) {
        String strCreateQrFormat;
        String facilityName;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        if (isFromQr) {
            DiningItem diningItem = checkInSession.getDiningItem();
            if (diningItem == null || (facilityName = diningItem.getFacilityName()) == null || (strCreateQrFormat = AnalyticsExtKt.createQrFormat(facilityName)) == null) {
                strCreateQrFormat = "";
            }
            map.put(EventConstantsKt.CHECK_QR_TRACKING_CODE, strCreateQrFormat);
        }
        map.put("store", "DineCheckIn");
        this.analyticsHelper.d(CheckInState.DetailView.getReference(), TAG, map);
    }
}
