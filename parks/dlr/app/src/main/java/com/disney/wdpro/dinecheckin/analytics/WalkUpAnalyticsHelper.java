package com.disney.wdpro.dinecheckin.analytics;

import com.disney.wdpro.commons.monitor.AnalyticsExtKt;
import com.disney.wdpro.commons.monitor.TimeExtKt;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.TimeFormatUtility;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineTimeStatus;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.LocationWaitTime;
import com.disney.wdpro.dinecheckin.services.walkup.model.Reservation;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import com.disney.wdpro.dinecheckin.walkup.wait.adapter.ConflictWalkUpCardViewBinder;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.MealPeriod;
import com.disney.wdpro.fnb.commons.util.y;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import yn.z;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 {2\u00020\u0001:\u0003|}{B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\r\u0010\u0012J!\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u001b\u001a\u00020\u001a*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00172\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ3\u0010\u001b\u001a\u00020\u001a*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001fJ3\u0010\u001b\u001a\u00020\u001a*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00172\b\u0010!\u001a\u0004\u0018\u00010 2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\"J!\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b%\u0010&JG\u0010,\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\f2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*H\u0002¢\u0006\u0004\b,\u0010-J_\u00100\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0.j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`/*\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0.j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f`/2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b0\u00101J'\u00103\u001a\u00020\u001a*\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f0\u00172\u0006\u00102\u001a\u00020\fH\u0002¢\u0006\u0004\b3\u00104J\u001d\u00108\u001a\u0004\u0018\u000107*\u0002052\u0006\u00106\u001a\u00020\fH\u0002¢\u0006\u0004\b8\u00109J\u001d\u0010<\u001a\u00020\u001a2\u0006\u0010;\u001a\u00020:2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b<\u0010=J9\u0010>\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*¢\u0006\u0004\b>\u0010?J9\u0010@\u001a\u00020\u001a2\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*¢\u0006\u0004\b@\u0010?J)\u0010C\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010B\u001a\u0004\u0018\u00010A2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bC\u0010DJ\u0015\u0010E\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bE\u0010FJ\u0015\u0010G\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bG\u0010FJ\u0015\u0010H\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bH\u0010FJ/\u0010I\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d2\b\u0010B\u001a\u0004\u0018\u00010\u00102\u000e\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*¢\u0006\u0004\bI\u0010JJ\u001f\u0010K\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bM\u0010NJ5\u0010R\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010 2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020O0*2\u0006\u00106\u001a\u00020\f2\u0006\u0010Q\u001a\u000205¢\u0006\u0004\bR\u0010SJ5\u0010T\u001a\u00020\u001a2\b\u0010!\u001a\u0004\u0018\u00010 2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020O0*2\u0006\u00106\u001a\u00020\f2\u0006\u0010Q\u001a\u000205¢\u0006\u0004\bT\u0010SJ\u0015\u0010V\u001a\u00020\u001a2\u0006\u0010U\u001a\u00020#¢\u0006\u0004\bV\u0010WJ\r\u0010X\u001a\u00020\u001a¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\u001a¢\u0006\u0004\bZ\u0010YJ\u0017\u0010[\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b[\u0010NJ\u0017\u0010\\\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\\\u0010NJ)\u0010a\u001a\u00020\u001a2\b\u0010^\u001a\u0004\u0018\u00010]2\u0006\u0010`\u001a\u00020_2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\ba\u0010bJ/\u0010,\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\f2\u0006\u0010(\u001a\u00020\f2\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*¢\u0006\u0004\b,\u0010cJ5\u0010f\u001a\u00020\u001a2\b\u0010d\u001a\u0004\u0018\u00010\f2\b\u0010e\u001a\u0004\u0018\u00010\f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bf\u0010gJ+\u0010h\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\bh\u0010iJ=\u0010j\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*¢\u0006\u0004\bj\u0010kJ=\u0010l\u001a\u00020\u001a2\b\u0010'\u001a\u0004\u0018\u00010\f2\b\u0010(\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010+\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010*¢\u0006\u0004\bl\u0010kJ\r\u0010m\u001a\u00020\u001a¢\u0006\u0004\bm\u0010YJ\r\u0010n\u001a\u00020\u001a¢\u0006\u0004\bn\u0010YJ\r\u0010o\u001a\u00020\u001a¢\u0006\u0004\bo\u0010YJ\u0015\u0010p\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bp\u0010FJ\u0017\u0010q\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\bq\u0010NJ)\u0010u\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010s\u001a\u00020r2\b\u0010t\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\bu\u0010vJ\u0015\u0010w\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\bw\u0010FR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010xR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010yR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010z¨\u0006~"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "", "Lcom/disney/wdpro/analytics/k;", "analyticsHelper", "Lyn/z;", "mealPeriodRepository", "Lcom/disney/wdpro/commons/x;", "time", "<init>", "(Lcom/disney/wdpro/analytics/k;Lyn/z;Lcom/disney/wdpro/commons/x;)V", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "", "createProductString", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)Ljava/lang/String;", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "(Ljava/lang/String;I)Ljava/lang/String;", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "addWalkUpResponse", "createProductWithExtraInformationString", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;)Ljava/lang/String;", "", "", "shouldAddStore", "", "addCommonValues", "(Ljava/util/Map;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Z)V", "Lro/x;", "finderItem", "(Ljava/util/Map;Lro/x;Z)V", "Lcom/disney/wdpro/facility/model/Facility;", "facility", "(Ljava/util/Map;Lcom/disney/wdpro/facility/model/Facility;Z)V", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpAction;", "walkUpAction", "trackErrorAction", "(Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpAction;Lro/x;)V", "errorTitle", "errorMessage", "trackActionName", "", WalkUpAnalyticsHelper.WALK_UP_AFFILIATIONS, "trackUserAlert", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/List;)V", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "addUserAlertParameters", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;", CheckInConstantsKt.DEEP_LINK_PARAMETER_RESERVATION_ID, "addMealPeriod", "(Ljava/util/Map;Ljava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "getReservation", "(Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/services/walkup/model/Reservation;", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpState;", "state", "trackQrCodeEntryPoint", "(Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpState;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "trackWaitTimeState", "(Ljava/lang/String;Lro/x;ILjava/util/List;)V", "questionnairePartySizeSelect", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;", "waitTime", "trackWaitTimeContinueAction", "(Lro/x;Lcom/disney/wdpro/dinecheckin/services/walkup/model/LocationWaitTime;I)V", "trackQuestionnaireSubmitActions", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "trackQuestionnaireConfirmAction", "trackReviewAndConfirmState", "trackActionJoinWalkUpList", "(Lro/x;Ljava/lang/Integer;Ljava/util/List;)V", "trackStateConfirmation", "(Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;)V", "trackStateFinderDetail", "(Lro/x;)V", "Lcom/disney/wdpro/facility/model/MealPeriod;", "mealPeriod", "walkUpReservationsResponse", "trackActionCancelWalkUpConfirm", "(Lcom/disney/wdpro/facility/model/Facility;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;)V", "trackActionCancel", "action", "trackWalkUpAction", "(Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpAction;)V", "trackCloseAction", "()V", "trackDoneAction", "trackErrorCloseAction", "trackErrorViewMoreAction", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "", "distanceFromCurrentPosition", "trackUserAlertYouAreTooFar", "(Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;FI)V", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", CheckInServiceConstantsKt.PROPERTY_TITLE, "message", "trackNotSoFastState", "(Ljava/lang/String;Ljava/lang/String;Lro/x;I)V", "trackUnableToSearchForAvailabilityUserAlert", "(Ljava/lang/String;Ljava/lang/String;I)V", "trackNoRestaurantsNearbyAtThisTimeUserAlert", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "trackRequiredMissingAffiliations", "trackEnableLocationServices", "trackLocationConfirm", "trackBackPressed", "trackViewMenuAction", "trackStateConflict", "Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;", "item", "conflictingReservation", "trackChooseReservation", "(Lro/x;Lcom/disney/wdpro/dinecheckin/walkup/wait/adapter/ConflictWalkUpCardViewBinder$Model;Lro/x;)V", "trackQuestionnaireState", "Lcom/disney/wdpro/analytics/k;", "Lyn/z;", "Lcom/disney/wdpro/commons/x;", "Companion", "WalkUpState", "WalkUpAction", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpAnalyticsHelper.kt\ncom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,578:1\n1#2:579\n774#3:580\n865#3,2:581\n*S KotlinDebug\n*F\n+ 1 WalkUpAnalyticsHelper.kt\ncom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper\n*L\n513#1:580\n513#1:581,2\n*E\n"})
public final class WalkUpAnalyticsHelper {

    @NotNull
    public static final String CHECKOUT = "checkout";

    @NotNull
    public static final String CHECKOUT_VALUE = "1";

    @NotNull
    public static final String DASHBOARD_CATEGORY_VALUE = "Dashboard";

    @NotNull
    public static final String DINE_DETAIL_CATEGORY_VALUE = "DineDetail";

    @NotNull
    public static final String DINING = "Dining";
    public static final int EMPTY_PARTY_SIZE = 0;

    @NotNull
    public static final String ENTITY_TYPE_DINING = "Dining";

    @NotNull
    public static final String ENTITY_TYPE_KEY = "entity.type";

    @NotNull
    public static final String FINDER_CATEGORY_VALUE = "Finder";

    @NotNull
    public static final String M_PURCHASE = "m.purchase";

    @NotNull
    public static final String M_PURCHASEID = "m.purchaseid";

    @NotNull
    public static final String REMOVE = "Remove:";

    @NotNull
    public static final String SCREEN_VARIANT_ACTION_SHEET = "ActionSheet";

    @NotNull
    public static final String SCREEN_VARIANT_KEY = "screen.variant";

    @NotNull
    public static final String VIEW_TYPE_DETAIL = "Detail";

    @NotNull
    public static final String VIEW_TYPE_KEY = "view.type";

    @NotNull
    public static final String WALK_UP_AFFILIATIONS = "affiliations";

    @NotNull
    public static final String WALK_UP_ALERT_MESSAGE = "alert.message";

    @NotNull
    public static final String WALK_UP_ALERT_TITLE = "alert.title";

    @NotNull
    public static final String WALK_UP_BOOKING_DATE = "booking.date";

    @NotNull
    public static final String WALK_UP_BOOKING_PARTYSIZE = "booking.partysize";

    @NotNull
    public static final String WALK_UP_BOOKING_TIME = "booking.time";

    @NotNull
    public static final String WALK_UP_BOOKING_WINDOW = "booking.window";

    @NotNull
    public static final String WALK_UP_CATEGORY = "link.category";

    @NotNull
    public static final String WALK_UP_CATEGORY_ERROR_VALUE = "DineWalkUpError";

    @NotNull
    public static final String WALK_UP_CATEGORY_VALUE = "DineWalkUp";

    @NotNull
    public static final String WALK_UP_DATE = "search.date";

    @NotNull
    public static final String WALK_UP_DATE_ERROR_MESSAGE = "Unable to parse date or time";

    @NotNull
    public static final String WALK_UP_DETAIL_NAME = "page.detailname";

    @NotNull
    public static final String WALK_UP_DINENEW_COMPLETE = "dinenew.complete";

    @NotNull
    public static final String WALK_UP_DINE_WALK_UP_CONFLICT = "DineWalkUpConflict";

    @NotNull
    public static final String WALK_UP_DININGRES_CONFIRMATION = "diningres.confirmation";

    @NotNull
    public static final String WALK_UP_DISTANCE = "distance";

    @NotNull
    public static final String WALK_UP_LOCATION = "location";

    @NotNull
    public static final String WALK_UP_MEAL = "mealperiod";

    @NotNull
    public static final String WALK_UP_MOD_TYPE = "mod.type";

    @NotNull
    public static final String WALK_UP_ONESOURCE = "onesourceid";

    @NotNull
    public static final String WALK_UP_PARTY_MAKE_UP = "party.makeup";

    @NotNull
    public static final String WALK_UP_PARTY_SIZE = "search.partysize";

    @NotNull
    public static final String WALK_UP_PRODUCTS = "&&products";

    @NotNull
    public static final String WALK_UP_S2_LIST = "s.list2";

    @NotNull
    public static final String WALK_UP_SEARCH_WINDOW = "search.window";

    @NotNull
    public static final String WALK_UP_STATUS = "Status";

    @NotNull
    public static final String WALK_UP_STORE = "store";

    @NotNull
    private final com.disney.wdpro.analytics.k analyticsHelper;

    @NotNull
    private final z mealPeriodRepository;

    @NotNull
    private final com.disney.wdpro.commons.x time;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final String TAG = WalkUpAnalyticsHelper.class.getSimpleName();

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b-\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u00104\u001a\u00020\u00052\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000106R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0086T¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "WALK_UP_CATEGORY", "WALK_UP_CATEGORY_VALUE", "WALK_UP_CATEGORY_ERROR_VALUE", "FINDER_CATEGORY_VALUE", "DINE_DETAIL_CATEGORY_VALUE", "DASHBOARD_CATEGORY_VALUE", "WALK_UP_DETAIL_NAME", "WALK_UP_ONESOURCE", "WALK_UP_STORE", "WALK_UP_DATE", "WALK_UP_SEARCH_WINDOW", "WALK_UP_PARTY_SIZE", "WALK_UP_PRODUCTS", "WALK_UP_LOCATION", "WALK_UP_MEAL", "WALK_UP_PARTY_MAKE_UP", "WALK_UP_MOD_TYPE", "WALK_UP_S2_LIST", "WALK_UP_AFFILIATIONS", "CHECKOUT", "CHECKOUT_VALUE", "DINING", "REMOVE", "WALK_UP_ALERT_TITLE", "WALK_UP_ALERT_MESSAGE", "WALK_UP_BOOKING_DATE", "WALK_UP_BOOKING_TIME", "WALK_UP_BOOKING_WINDOW", "WALK_UP_DININGRES_CONFIRMATION", "WALK_UP_BOOKING_PARTYSIZE", "M_PURCHASE", "M_PURCHASEID", "WALK_UP_DINENEW_COMPLETE", "WALK_UP_STATUS", "WALK_UP_DISTANCE", "WALK_UP_DATE_ERROR_MESSAGE", "WALK_UP_DINE_WALK_UP_CONFLICT", "ENTITY_TYPE_KEY", "ENTITY_TYPE_DINING", "VIEW_TYPE_KEY", "VIEW_TYPE_DETAIL", "SCREEN_VARIANT_KEY", "SCREEN_VARIANT_ACTION_SHEET", "EMPTY_PARTY_SIZE", "", "formatUserAffiliations", WalkUpAnalyticsHelper.WALK_UP_AFFILIATIONS, "", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String formatUserAffiliations(@Nullable List<String> affiliations) {
            String strJoinToString$default = affiliations != null ? CollectionsKt.joinToString$default(affiliations, EventConstantsKt.CHECK_IN_COMMA_SYMBOL, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null;
            return strJoinToString$default == null ? "" : strJoinToString$default;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpAction;", "", "<init>", "(Ljava/lang/String;I)V", "Continue", "JoinWalkUpList", "EditParty", "UserAlert", "EnableLocationServices", "Location", "Back", "Done", "ChooseReservation", "CancelWalkUp_Confirm", "Close", "Confirm", "Cancel", "ViewMenu", "ViewMore", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum WalkUpAction {
        Continue,
        JoinWalkUpList,
        EditParty,
        UserAlert,
        EnableLocationServices,
        Location,
        Back,
        Done,
        ChooseReservation,
        CancelWalkUp_Confirm,
        Close,
        Confirm,
        Cancel,
        ViewMenu,
        ViewMore;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<WalkUpAction> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper$WalkUpState;", "", "reference", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getReference", "()Ljava/lang/String;", "QrPartySize", "Conflict", "NotSoFast", "WaitTimeScreen", "PartySizeSelect", "ReviewAndConfirm", "Confirmation", "FinderDetail", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum WalkUpState {
        QrPartySize("tools/dining/walkup/partysize"),
        Conflict("tools/dining/walkup/conflict"),
        NotSoFast("tools/dining/walkup/notsofast"),
        WaitTimeScreen("tools/dining/walkup/partysize"),
        PartySizeSelect("tools/dining/walkup/partysize/select"),
        ReviewAndConfirm("tools/dining/walkup/reviewandconfirm"),
        Confirmation("tools/dining/walkup/confirmation"),
        FinderDetail("content/finder/detail");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String reference;

        WalkUpState(String str) {
            this.reference = str;
        }

        @NotNull
        public static EnumEntries<WalkUpState> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getReference() {
            return this.reference;
        }
    }

    @Inject
    public WalkUpAnalyticsHelper(@NotNull com.disney.wdpro.analytics.k kVar, @NotNull z zVar, @NotNull com.disney.wdpro.commons.x xVar) {
        Intrinsics.checkNotNullParameter(kVar, "analyticsHelper");
        Intrinsics.checkNotNullParameter(zVar, "mealPeriodRepository");
        Intrinsics.checkNotNullParameter(xVar, "time");
        this.analyticsHelper = kVar;
        this.mealPeriodRepository = zVar;
        this.time = xVar;
    }

    private final void addCommonValues(Map<String, String> map, CheckInSession checkInSession, boolean z) {
        addCommonValues(map, checkInSession.getFinderItem(), z);
    }

    static /* synthetic */ void addCommonValues$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, Map map, CheckInSession checkInSession, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        walkUpAnalyticsHelper.addCommonValues((Map<String, String>) map, checkInSession, z);
    }

    private final void addMealPeriod(Map<String, String> map, String str) {
        Collection collection;
        com.disney.wdpro.dash.couchbase.g gVarB = this.mealPeriodRepository.b(str, this.time.i());
        com.disney.wdpro.dash.couchbase.g gVar = gVarB instanceof com.disney.wdpro.dash.couchbase.g ? gVarB : null;
        if (gVar == null || !gVar.z0() || (collection = (Collection) gVarB) == null || collection.isEmpty()) {
            return;
        }
        String mealType = ((MealPeriod) gVarB.get(0)).getMealType();
        Intrinsics.checkNotNullExpressionValue(mealType, "getMealType(...)");
        map.put("mealperiod", mealType);
    }

    private final HashMap<String, String> addUserAlertParameters(HashMap<String, String> map, String str, String str2) {
        map.put("link.category", "DineWalkUp");
        if (str != null) {
            map.put("alert.title", str);
        }
        if (str2 != null) {
            map.put("alert.message", str2);
        }
        return map;
    }

    private final String createProductString(CheckInSession checkInSession) {
        return "DineWalkUp;" + y.e(checkInSession.getFinderItem().getId()) + EventConstantsKt.CHECK_IN_SEMICOLON_SYMBOL + checkInSession.getCurrentPartySize() + ";0.00";
    }

    private final String createProductWithExtraInformationString(CheckInSession checkInSession, AddWalkUpResponse addWalkUpResponse) {
        LocationWaitTime waitTime;
        StringBuilder sb = new StringBuilder();
        sb.append(createProductString(checkInSession));
        Integer numValueOf = null;
        String reservationId = addWalkUpResponse != null ? addWalkUpResponse.getReservationId() : null;
        if (reservationId != null && reservationId.length() != 0) {
            sb.append(";;evar15=" + reservationId);
        }
        sb.append("|evar16=" + AnalyticsExtKt.createPartyMakeUpFormat(checkInSession));
        if (addWalkUpResponse != null && (waitTime = addWalkUpResponse.getWaitTime()) != null) {
            numValueOf = Integer.valueOf(waitTime.getRoundedWaitTime());
        }
        sb.append("|evar17=" + numValueOf);
        sb.append("|evar18=" + TimeExtKt.getDateFormattedYYYYMMDD(this.time));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final Reservation getReservation(WalkUpReservationsResponse walkUpReservationsResponse, String str) {
        ArrayList<Reservation> reservations = walkUpReservationsResponse.getReservations();
        ArrayList arrayList = new ArrayList();
        for (Object obj : reservations) {
            if (Intrinsics.areEqual(str, ((Reservation) obj).getConfirmationNumber())) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Reservation) arrayList.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void questionnairePartySizeSelect$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, String str, ro.x xVar, int i, List list, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            list = null;
        }
        walkUpAnalyticsHelper.questionnairePartySizeSelect(str, xVar, i, list);
    }

    private final void trackErrorAction(WalkUpAction walkUpAction, ro.x finderItem) {
        HashMap map = new HashMap();
        addCommonValues$default(this, (Map) map, finderItem, false, 2, (Object) null);
        map.put("link.category", WALK_UP_CATEGORY_ERROR_VALUE);
        this.analyticsHelper.b(walkUpAction.name(), map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackNoRestaurantsNearbyAtThisTimeUserAlert$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, String str, String str2, int i, List list, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            list = null;
        }
        walkUpAnalyticsHelper.trackNoRestaurantsNearbyAtThisTimeUserAlert(str, str2, i, list);
    }

    public static /* synthetic */ void trackNotSoFastState$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, String str, String str2, ro.x xVar, int i, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            i = 0;
        }
        walkUpAnalyticsHelper.trackNotSoFastState(str, str2, xVar, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackRequiredMissingAffiliations$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, String str, String str2, int i, List list, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        if ((i2 & 8) != 0) {
            list = null;
        }
        walkUpAnalyticsHelper.trackRequiredMissingAffiliations(str, str2, i, list);
    }

    public static /* synthetic */ void trackUnableToSearchForAvailabilityUserAlert$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        walkUpAnalyticsHelper.trackUnableToSearchForAvailabilityUserAlert(str, str2, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackUserAlert$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, String str, String str2, List list, int i, Object obj) {
        if ((i & 4) != 0) {
            list = null;
        }
        walkUpAnalyticsHelper.trackUserAlert(str, str2, list);
    }

    public static /* synthetic */ void trackUserAlertYouAreTooFar$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, DineCheckInCopyProvider dineCheckInCopyProvider, float f, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        walkUpAnalyticsHelper.trackUserAlertYouAreTooFar(dineCheckInCopyProvider, f, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackWaitTimeState$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, String str, ro.x xVar, int i, List list, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            list = null;
        }
        walkUpAnalyticsHelper.trackWaitTimeState(str, xVar, i, list);
    }

    public final void questionnairePartySizeSelect(@NotNull String facilityId, @Nullable ro.x finderItem, int partySize, @Nullable List<String> affiliations) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        HashMap map = new HashMap();
        addCommonValues$default(this, (Map) map, finderItem, false, 2, (Object) null);
        map.put("&&products", createProductString(facilityId, partySize));
        if (affiliations != null) {
        }
        this.analyticsHelper.d(WalkUpState.PartySizeSelect.getReference(), TAG, map);
    }

    public final void trackActionCancel(@Nullable Facility facility, @NotNull List<MealPeriod> mealPeriod, @NotNull String confirmationNumber, @NotNull WalkUpReservationsResponse walkUpReservationsResponse) {
        Intrinsics.checkNotNullParameter(mealPeriod, "mealPeriod");
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        Intrinsics.checkNotNullParameter(walkUpReservationsResponse, "walkUpReservationsResponse");
        HashMap map = new HashMap();
        addCommonValues((Map<String, String>) map, facility, false);
        map.put("link.category", "DineWalkUp");
        Reservation reservation = getReservation(walkUpReservationsResponse, confirmationNumber);
        if (reservation != null) {
            try {
                Date date = TimeFormatUtility.parse(this.time.m(), reservation.getReservationCreationDateTime());
                map.put("booking.window", AnalyticsExtKt.getTimeDifference(date.getTime(), this.time));
                map.put("booking.time", this.time.l().format(date));
            } catch (Throwable unused) {
            }
            map.put("booking.partysize", String.valueOf(reservation.getPartySize()));
            if (facility != null) {
                String id = facility.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            }
        }
        map.put("diningres.confirmation", confirmationNumber);
        if (!mealPeriod.isEmpty()) {
            map.put("mealperiod", mealPeriod.get(0).getMealType());
        }
        this.analyticsHelper.b("Cancel", map);
    }

    public final void trackActionCancelWalkUpConfirm(@Nullable Facility facility, @NotNull List<MealPeriod> mealPeriod, @NotNull String confirmationNumber, @NotNull WalkUpReservationsResponse walkUpReservationsResponse) {
        Intrinsics.checkNotNullParameter(mealPeriod, "mealPeriod");
        Intrinsics.checkNotNullParameter(confirmationNumber, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER);
        Intrinsics.checkNotNullParameter(walkUpReservationsResponse, "walkUpReservationsResponse");
        HashMap map = new HashMap();
        addCommonValues((Map<String, String>) map, facility, false);
        map.put("link.category", DASHBOARD_CATEGORY_VALUE);
        map.put("diningres.confirmation", confirmationNumber);
        if (!mealPeriod.isEmpty()) {
            map.put("mealperiod", mealPeriod.get(0).getMealType());
        }
        Reservation reservation = getReservation(walkUpReservationsResponse, confirmationNumber);
        if (reservation != null) {
            try {
                Date date = TimeFormatUtility.parse(this.time.m(), reservation.getReservationCreationDateTime());
                map.put("booking.window", StringsKt.removePrefix(AnalyticsExtKt.getTimeDifference(date.getTime(), this.time), "-"));
                map.put("booking.time", this.time.l().format(date));
            } catch (Throwable unused) {
            }
            map.put("booking.partysize", String.valueOf(reservation.getPartySize()));
            if (facility != null) {
                String id = facility.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            }
        }
        this.analyticsHelper.b("CancelWalkUp_Confirm", map);
    }

    public final void trackActionJoinWalkUpList(@NotNull ro.x finderItem, @Nullable Integer waitTime, @Nullable List<String> affiliations) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        HashMap map = new HashMap();
        addCommonValues$default(this, (Map) map, finderItem, false, 2, (Object) null);
        map.put("link.category", DINE_DETAIL_CATEGORY_VALUE);
        map.put(VIEW_TYPE_KEY, VIEW_TYPE_DETAIL);
        map.put(SCREEN_VARIANT_KEY, SCREEN_VARIANT_ACTION_SHEET);
        if (waitTime != null) {
        }
        if (affiliations != null) {
        }
        this.analyticsHelper.b("JoinWalkUpList", map);
    }

    public final void trackBackPressed() {
        HashMap map = new HashMap();
        map.put("link.category", "DineWalkUp");
        this.analyticsHelper.b("Back", map);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x004b A[PHI: r0
  0x004b: PHI (r0v4 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:22:0x0053, B:17:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    public final void trackChooseReservation(@Nullable ro.x finderItem, @NotNull ConflictWalkUpCardViewBinder.Model item, @Nullable ro.x conflictingReservation) {
        String name;
        Intrinsics.checkNotNullParameter(item, "item");
        HashMap map = new HashMap();
        String id = finderItem != null ? finderItem.getId() : null;
        String str = "";
        if (id == null) {
            id = "";
        }
        Integer partySize = item.getPartySize();
        map.put("&&products", createProductString(id, partySize != null ? partySize.intValue() : 4));
        addCommonValues$default(this, (Map) map, finderItem, false, 2, (Object) null);
        map.put("link.category", WALK_UP_DINE_WALK_UP_CONFLICT);
        if (item.isConflictingReservation()) {
            name = finderItem != null ? finderItem.getName() : null;
            if (name != null) {
                str = name;
            }
        } else {
            name = conflictingReservation != null ? conflictingReservation.getName() : null;
            if (name != null) {
                str = name;
            }
        }
        map.put("mod.type", "DineWalkUp,Remove:" + str);
        this.analyticsHelper.b("ChooseReservation", map);
    }

    public final void trackCloseAction() {
        HashMap map = new HashMap();
        map.put("link.category", "DineWalkUp");
        this.analyticsHelper.b("Close", map);
    }

    public final void trackDoneAction() {
        HashMap map = new HashMap();
        map.put("link.category", "DineWalkUp");
        this.analyticsHelper.b("Done", map);
    }

    public final void trackEnableLocationServices() {
        HashMap map = new HashMap();
        map.put("link.category", "DineWalkUp");
        this.analyticsHelper.b("EnableLocationServices", map);
    }

    public final void trackErrorCloseAction(@Nullable ro.x finderItem) {
        trackErrorAction(WalkUpAction.Close, finderItem);
    }

    public final void trackErrorViewMoreAction(@Nullable ro.x finderItem) {
        trackErrorAction(WalkUpAction.ViewMore, finderItem);
    }

    public final void trackLocationConfirm() {
        this.analyticsHelper.b("Location", new HashMap());
    }

    public final void trackNoRestaurantsNearbyAtThisTimeUserAlert(@Nullable String errorTitle, @Nullable String errorMessage, int partySize, @Nullable List<String> affiliations) {
        trackUserAlert(errorTitle, errorMessage, partySize, "UserAlert", affiliations);
    }

    public final void trackNotSoFastState(@Nullable String title, @Nullable String message, @Nullable ro.x finderItem, int partySize) {
        HashMap map = new HashMap();
        addCommonValues$default(this, (Map) map, finderItem, false, 2, (Object) null);
        if (title == null) {
            title = "";
        }
        map.put("alert.title", title);
        if (message == null) {
            message = "";
        }
        map.put("alert.message", message);
        map.put("search.partysize", String.valueOf(partySize));
        map.put("store", "Dining");
        this.analyticsHelper.d(WalkUpState.NotSoFast.getReference(), TAG, map);
    }

    public final void trackQrCodeEntryPoint(@NotNull WalkUpState state, @NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        String name = checkInSession.getFinderItem().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        map.put(EventConstantsKt.CHECK_QR_TRACKING_CODE, AnalyticsExtKt.createQrFormat(name));
        this.analyticsHelper.d(state.getReference(), TAG, map);
    }

    public final void trackQuestionnaireConfirmAction(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        addCommonValues$default(this, (Map) map, checkInSession, false, 2, (Object) null);
        map.put("link.category", "DineWalkUp");
        LocationWaitTime waitTime = checkInSession.getWaitTime();
        if (waitTime != null) {
        }
        map.put("search.partysize", String.valueOf(checkInSession.getCurrentPartySize()));
        map.put("party.makeup", AnalyticsExtKt.createPartyMakeUpFormat(checkInSession));
        String strBuildNotificationS2List = MixedAnalyticsHelperImplKt.buildNotificationS2List(checkInSession);
        if (strBuildNotificationS2List != null) {
        }
        map.put("&&products", createProductString(checkInSession));
        map.put(CHECKOUT, "1");
        this.analyticsHelper.b("Confirm", map);
    }

    public final void trackQuestionnaireState(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        map.put("page.detailname", checkInSession.getFinderItem().getName());
        map.put("onesourceid", y.e(checkInSession.getFinderItem().getId()));
        map.put("&&products", createProductString(checkInSession));
        map.put("store", "DineWalkUp");
        this.analyticsHelper.d(QuestionnaireStates.WalkUpInit.getStatePath(), MixedAnalyticsHelperImpl.Companion.getTAG(), map);
    }

    public final void trackQuestionnaireSubmitActions(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        trackQuestionnaireConfirmAction(checkInSession);
        trackWaitTimeContinueAction(checkInSession.getFinderItem(), checkInSession.getWaitTime(), checkInSession.getCurrentPartySize());
    }

    public final void trackRequiredMissingAffiliations(@Nullable String errorTitle, @Nullable String errorMessage, int partySize, @Nullable List<String> affiliations) {
        trackUserAlert(errorTitle, errorMessage, partySize, "UserAlert", affiliations);
    }

    public final void trackReviewAndConfirmState(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        addCommonValues$default(this, (Map) map, checkInSession, false, 2, (Object) null);
        map.put("search.partysize", String.valueOf(checkInSession.getCurrentPartySize()));
        LocationWaitTime waitTime = checkInSession.getWaitTime();
        if (waitTime != null) {
        }
        map.put("party.makeup", AnalyticsExtKt.createPartyMakeUpFormat(checkInSession));
        map.put("&&products", createProductString(checkInSession));
        this.analyticsHelper.d(WalkUpState.ReviewAndConfirm.getReference(), TAG, map);
    }

    public final void trackStateConfirmation(@NotNull CheckInSession checkInSession, @Nullable AddWalkUpResponse addWalkUpResponse) {
        String reservationId;
        String reservationId2;
        DineTimeStatus reservationStatus;
        String strName;
        LocationWaitTime waitTime;
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        try {
            map.put("booking.date", TimeExtKt.getDateFormattedYYYYMMDD(this.time));
            map.put("booking.time", TimeExtKt.getDateFormattedHHMM(this.time));
        } catch (Throwable unused) {
        }
        addCommonValues$default(this, (Map) map, checkInSession, false, 2, (Object) null);
        map.put("booking.window", String.valueOf((addWalkUpResponse == null || (waitTime = addWalkUpResponse.getWaitTime()) == null) ? null : Integer.valueOf(waitTime.getRoundedWaitTime())));
        String str = "";
        if (addWalkUpResponse == null || (reservationId = addWalkUpResponse.getReservationId()) == null) {
            reservationId = "";
        }
        map.put("diningres.confirmation", reservationId);
        map.put("booking.partysize", String.valueOf(checkInSession.getCurrentPartySize()));
        map.put("party.makeup", AnalyticsExtKt.createPartyMakeUpFormat(checkInSession));
        map.put("mealperiod", checkInSession.getMealPeriod());
        map.put(M_PURCHASE, "1");
        if (addWalkUpResponse == null || (reservationId2 = addWalkUpResponse.getReservationId()) == null) {
            reservationId2 = "";
        }
        map.put(M_PURCHASEID, reservationId2);
        map.put("dinenew.complete", "1");
        String strBuildNotificationS2List = MixedAnalyticsHelperImplKt.buildNotificationS2List(checkInSession);
        if (strBuildNotificationS2List != null) {
        }
        if (addWalkUpResponse != null && (reservationStatus = addWalkUpResponse.getReservationStatus()) != null && (strName = reservationStatus.name()) != null) {
            str = strName;
        }
        map.put(WALK_UP_STATUS, str);
        map.put("&&products", createProductWithExtraInformationString(checkInSession, addWalkUpResponse));
        this.analyticsHelper.d(WalkUpState.Confirmation.getReference(), TAG, map);
    }

    public final void trackStateConflict(@Nullable ro.x finderItem) {
        HashMap map = new HashMap();
        addCommonValues$default(this, (Map) map, finderItem, false, 2, (Object) null);
        String id = finderItem != null ? finderItem.getId() : null;
        if (id == null) {
            id = "";
        }
        addMealPeriod(map, id);
        this.analyticsHelper.d(WalkUpState.Conflict.getReference(), TAG, map);
    }

    public final void trackStateFinderDetail(@NotNull ro.x finderItem) {
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        HashMap map = new HashMap();
        addCommonValues$default(this, (Map) map, finderItem, false, 2, (Object) null);
        map.put(ENTITY_TYPE_KEY, "Dining");
        map.put("link.category", FINDER_CATEGORY_VALUE);
        map.put(VIEW_TYPE_KEY, VIEW_TYPE_DETAIL);
        this.analyticsHelper.d(WalkUpState.FinderDetail.getReference(), TAG, map);
    }

    public final void trackUnableToSearchForAvailabilityUserAlert(@Nullable String errorTitle, @Nullable String errorMessage, int partySize) {
        trackUserAlert$default(this, errorTitle, errorMessage, partySize, "UserAlert", null, 16, null);
    }

    public final void trackUserAlert(@NotNull String errorTitle, @NotNull String errorMessage, @Nullable List<String> affiliations) {
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        HashMap<String, String> map = new HashMap<>();
        addUserAlertParameters(map, errorTitle, errorMessage);
        map.put("link.category", "DineWalkUp");
        if (affiliations != null) {
            map.put(WALK_UP_AFFILIATIONS, INSTANCE.formatUserAffiliations(affiliations));
        }
        this.analyticsHelper.b("UserAlert", map);
    }

    public final void trackUserAlertYouAreTooFar(@Nullable DineCheckInCopyProvider copyProvider, float distanceFromCurrentPosition, int partySize) {
        HashMap<String, String> map = new HashMap<>();
        addUserAlertParameters(map, copyProvider != null ? copyProvider.getWalkUpReservationTooFarAlertTitle() : null, copyProvider != null ? copyProvider.getWalkUpReservationTooFarAlertMessage() : null);
        map.put("distance", String.valueOf(distanceFromCurrentPosition));
        map.put("search.partysize", String.valueOf(partySize));
        map.put("store", "Dining");
        this.analyticsHelper.b("UserAlert", map);
    }

    public final void trackViewMenuAction(@NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        HashMap map = new HashMap();
        addCommonValues((Map<String, String>) map, checkInSession, false);
        map.put("link.category", "DineWalkUp");
        this.analyticsHelper.b("ViewMenu", map);
    }

    public final void trackWaitTimeContinueAction(@Nullable ro.x finderItem, @Nullable LocationWaitTime waitTime, int partySize) {
        HashMap map = new HashMap();
        addCommonValues((Map<String, String>) map, finderItem, false);
        map.put("link.category", "DineWalkUp");
        if (finderItem != null) {
            String id = finderItem.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        }
        if (waitTime != null) {
        }
        map.put(WALK_UP_DATE, TimeExtKt.getNowFormattedDate(this.time));
        map.put("search.partysize", String.valueOf(partySize));
        this.analyticsHelper.b("Continue", map);
    }

    public final void trackWaitTimeState(@NotNull String facilityId, @Nullable ro.x finderItem, int partySize, @Nullable List<String> affiliations) {
        Intrinsics.checkNotNullParameter(facilityId, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID);
        HashMap map = new HashMap();
        addCommonValues$default(this, (Map) map, finderItem, false, 2, (Object) null);
        map.put("&&products", createProductString(facilityId, partySize));
        if (affiliations != null) {
        }
        this.analyticsHelper.d(WalkUpState.WaitTimeScreen.getReference(), TAG, map);
    }

    public final void trackWalkUpAction(@NotNull WalkUpAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.analyticsHelper.b(action.name(), MapsKt.mutableMapOf(new Pair[]{TuplesKt.to("link.category", "DineWalkUp")}));
    }

    private final void addCommonValues(Map<String, String> map, ro.x xVar, boolean z) {
        if (xVar != null) {
            String name = xVar.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            map.put("page.detailname", name);
            map.put("onesourceid", y.e(xVar.getId()));
            String ancestorResortArea = xVar.getAncestorResortArea();
            Intrinsics.checkNotNullExpressionValue(ancestorResortArea, "getAncestorResortArea(...)");
            map.put("location", ancestorResortArea);
        }
        if (z) {
            map.put("store", "DineWalkUp");
        }
    }

    static /* synthetic */ void addCommonValues$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, Map map, ro.x xVar, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        walkUpAnalyticsHelper.addCommonValues((Map<String, String>) map, xVar, z);
    }

    private final String createProductString(String facilityId, int partySize) {
        return "DineWalkUp;" + y.e(facilityId) + EventConstantsKt.CHECK_IN_SEMICOLON_SYMBOL + partySize + ";0.00";
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void trackUserAlert$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, String str, String str2, int i, String str3, List list, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            list = null;
        }
        walkUpAnalyticsHelper.trackUserAlert(str, str2, i3, str3, list);
    }

    static /* synthetic */ void addCommonValues$default(WalkUpAnalyticsHelper walkUpAnalyticsHelper, Map map, Facility facility, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        walkUpAnalyticsHelper.addCommonValues((Map<String, String>) map, facility, z);
    }

    private final void addCommonValues(Map<String, String> map, Facility facility, boolean z) {
        if (facility != null) {
            String name = facility.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            map.put("page.detailname", name);
            map.put("onesourceid", y.e(facility.getId()));
            String ancestorResortArea = facility.getAncestorResortArea();
            Intrinsics.checkNotNullExpressionValue(ancestorResortArea, "getAncestorResortArea(...)");
            map.put("location", ancestorResortArea);
        }
        if (z) {
            map.put("store", "DineWalkUp");
        }
    }

    private final void trackUserAlert(String errorTitle, String errorMessage, int partySize, String trackActionName, List<String> affiliations) {
        HashMap<String, String> map = new HashMap<>();
        addUserAlertParameters(map, errorTitle, errorMessage);
        map.put("search.partysize", String.valueOf(partySize));
        map.put("store", "Dining");
        if (affiliations != null) {
            map.put(WALK_UP_AFFILIATIONS, INSTANCE.formatUserAffiliations(affiliations));
        }
        this.analyticsHelper.b(trackActionName, map);
    }
}
