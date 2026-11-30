package com.disney.wdpro.dinecheckin.checkin.interactor;

import android.location.Location;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.wdpro.commons.monitor.GeneralExtKt;
import com.disney.wdpro.commons.monitor.TimeExtKt;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.analytics.CheckInAnalyticsHelper;
import com.disney.wdpro.dinecheckin.analytics.CheckInEventHelper;
import com.disney.wdpro.dinecheckin.analytics.EventConstantsKt;
import com.disney.wdpro.dinecheckin.checkin.interactor.adapter.ReservationDetailCheckInSectionDelegateAdapter;
import com.disney.wdpro.dinecheckin.checkin.model.CheckInStatus;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.model.CheckInSession;
import com.disney.wdpro.dinecheckin.model.QuestionnaireType;
import com.disney.wdpro.dinecheckin.monitoring.DineCheckInEventRecorderResourceWrapper;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.monitoring.reservation_details.DineCheckInReservationDetailsEventRecorder;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.service.manager.CheckInApiManager;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInDetails;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInSettings;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineTimeStatus;
import com.disney.wdpro.dinecheckin.services.checkin.model.DynamicContent;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.ReservationDetails;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationResponse;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.httpclient.j0;
import com.disney.wdpro.service.model.Profile;
import com.disney.wdpro.service.model.dining.DiningItem;
import java.util.Date;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001Bq\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010%\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b/\u0010.J\u0017\u00100\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b0\u0010.J\u0017\u00101\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b1\u0010.J>\u00106\u001a\u0004\u0018\u00010$2\u0006\u00103\u001a\u0002022\u0006\u00104\u001a\u0002022\b\u00105\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0082@¢\u0006\u0004\b6\u00107J!\u00108\u001a\u00020$2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b8\u00109J=\u0010?\u001a\u00020$2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010<\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b?\u0010@J=\u0010A\u001a\u00020$2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u00105\u001a\u0004\u0018\u00010\u001e2\u0006\u0010<\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bA\u0010BJ=\u0010C\u001a\u00020$2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010<\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010=2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\bC\u0010@J\u001b\u0010D\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010=H\u0002¢\u0006\u0004\bD\u0010EJ#\u0010G\u001a\u00020F2\b\u00104\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bG\u0010HJ7\u0010K\u001a\u00020F2\b\u00104\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001022\b\u0010I\u001a\u0004\u0018\u0001022\b\u0010J\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bK\u0010LJ5\u0010P\u001a\u00020F2\b\u00104\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001022\u0006\u0010N\u001a\u00020M2\b\u0010O\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bP\u0010QJ#\u0010R\u001a\u00020F2\b\u00104\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bR\u0010HJ3\u0010S\u001a\u00020F2\u0006\u00104\u001a\u0002022\u0006\u00103\u001a\u0002022\b\u0010I\u001a\u0004\u0018\u0001022\b\u0010J\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bS\u0010LJ7\u0010T\u001a\u00020F2\b\u00104\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u0010O\u001a\u0004\u0018\u0001022\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bT\u0010UJ#\u0010V\u001a\u00020F2\b\u00104\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bV\u0010HJ#\u0010W\u001a\u00020F2\b\u00104\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\bW\u0010HJ;\u0010X\u001a\u00020F2\n\b\u0002\u00104\u001a\u0004\u0018\u0001022\n\b\u0002\u00103\u001a\u0004\u0018\u0001022\n\b\u0002\u0010O\u001a\u0004\u0018\u0001022\u0006\u0010N\u001a\u00020MH\u0002¢\u0006\u0004\bX\u0010UJ\u0015\u0010Z\u001a\b\u0012\u0004\u0012\u00020$0YH\u0016¢\u0006\u0004\bZ\u0010[J.\u0010\\\u001a\u00020F2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0096@¢\u0006\u0004\b\\\u0010]J3\u0010a\u001a\u00020F2\u0006\u0010_\u001a\u00020^2\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010#\u001a\u00020\"2\b\u0010`\u001a\u0004\u0018\u00010=H\u0016¢\u0006\u0004\ba\u0010bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010eR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010gR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010hR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010iR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010jR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010kR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010lR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010mR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010nR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010oR\u0016\u0010q\u001a\u00020p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u00105\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010sR \u0010u\u001a\b\u0012\u0004\u0012\u00020$0t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x¨\u0006y"}, d2 = {"Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractorImpl;", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractor;", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "checkInApiManager", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "checkInAnalyticsHelper", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "dineReservationDataProvider", "Lcom/disney/wdpro/commons/n;", "appConfiguration", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;", "checkInEventHelper", "Lcom/disney/wdpro/commons/x;", "time", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "checkInConfiguration", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "eventRecorderResourceWrapper", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "geolocationEventRecorder", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "checkInSession", "<init>", "(Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;Lcom/disney/wdpro/commons/x;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder;Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;)V", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "checkInStatusResponse", "Lcom/disney/wdpro/service/model/dining/DiningItem;", "diningItem", "Lro/x;", "finderItem", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "updateCheckInStatus", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Lcom/disney/wdpro/service/model/dining/DiningItem;Lro/x;)Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "buildCheckInEventWrapper", "(Lro/x;)Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper$CheckInEventWrapper;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInDetails;", "checkInDetails", "Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "buildTableReadyCheckInModel", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInDetails;)Lcom/disney/wdpro/dinecheckin/checkin/interactor/adapter/ReservationDetailCheckInSectionDelegateAdapter$Model;", "buildWaitingCheckInModel", "buildTooSoonCheckInModel", "buildTooLateCheckInModel", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "checkInStatus", "loadCheckInDetails", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Lcom/disney/wdpro/service/model/dining/DiningItem;Lro/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadCheckInErrorState", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lro/x;)Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/DynamicContent;", "dynamicContent", "session", "Landroid/location/Location;", "location", "showCheckInSettingsComponentsEmptyError", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/dinecheckin/services/checkin/model/DynamicContent;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Landroid/location/Location;Lro/x;)Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "showCheckInReservation", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Landroid/location/Location;Lro/x;)Lcom/disney/wdpro/dinecheckin/checkin/interactor/CheckInState;", "showLocationServicesError", "updateLocationIfNeeded", "(Landroid/location/Location;)Landroid/location/Location;", "", "recordGetCheckInStatusBegin", "(Ljava/lang/String;Ljava/lang/String;)V", EventConstantsKt.CHECK_IN_STATUS, "reservationNumber", "recordGetCheckInStatusSuccess", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;", "errorType", "errorDescription", "recordGetCheckInStatusFailure", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;Ljava/lang/String;)V", "recordGetReservationDetailsBegin", "recordGetReservationDetailsSuccess", "recordGetReservationDetailsFailure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder$ErrorType;)V", "recordStartCheckInBegin", "recordStartCheckInSuccess", "recordStartCheckInFailure", "Landroidx/lifecycle/m0;", "getCheckInStateLiveData", "()Landroidx/lifecycle/m0;", "getCheckInStatus", "(Lcom/disney/wdpro/service/model/dining/DiningItem;Lro/x;Lcom/disney/wdpro/dinecheckin/model/CheckInSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "permissionGranted", "currentLocation", "processLocationPermission", "(ZLcom/disney/wdpro/service/model/dining/DiningItem;Lro/x;Landroid/location/Location;)V", "Lcom/disney/wdpro/dinecheckin/service/manager/CheckInApiManager;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInAnalyticsHelper;", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/dinecheckin/analytics/CheckInEventHelper;", "Lcom/disney/wdpro/commons/x;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dinecheckin/monitoring/reservation_details/DineCheckInReservationDetailsEventRecorder;", "Lcom/disney/wdpro/dinecheckin/monitoring/DineCheckInEventRecorderResourceWrapper;", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "Lcom/disney/wdpro/dinecheckin/model/CheckInSession;", "", "checkInRequestRetryCount", "I", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "Landroidx/lifecycle/r0;", "checkInStatusStateLiveData", "Landroidx/lifecycle/r0;", "getCheckInStatusStateLiveData$dinecheckin_release", "()Landroidx/lifecycle/r0;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDineReservationCheckInInteractorImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DineReservationCheckInInteractorImpl.kt\ncom/disney/wdpro/dinecheckin/checkin/interactor/DineReservationCheckInInteractorImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,632:1\n1#2:633\n*E\n"})
public final class DineReservationCheckInInteractorImpl implements DineReservationCheckInInteractor {
    public static final int $stable = 8;

    @NotNull
    private final n appConfiguration;

    @NotNull
    private final CheckInAnalyticsHelper checkInAnalyticsHelper;

    @NotNull
    private final CheckInApiManager checkInApiManager;

    @NotNull
    private final DineCheckInConfiguration checkInConfiguration;

    @NotNull
    private final CheckInEventHelper checkInEventHelper;
    private int checkInRequestRetryCount;

    @NotNull
    private final CheckInSession checkInSession;

    @Nullable
    private CheckInStatusResponse checkInStatus;

    @NotNull
    private final r0<CheckInState> checkInStatusStateLiveData;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final DineReservationDataProvider dineReservationDataProvider;

    @NotNull
    private final DineCheckInReservationDetailsEventRecorder eventRecorder;

    @NotNull
    private final DineCheckInEventRecorderResourceWrapper eventRecorderResourceWrapper;

    @NotNull
    private final DineCheckInGeolocationEventRecorder geolocationEventRecorder;

    @NotNull
    private final l locationMonitor;

    @NotNull
    private final x time;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DineTimeStatus.values().length];
            try {
                iArr[DineTimeStatus.NoShow.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DineTimeStatus.NotYetArrived.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DineTimeStatus.Waiting.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DineTimeStatus.Notified.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractorImpl$getCheckInStatus$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractorImpl", f = "DineReservationCheckInInteractorImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {81, 89}, m = "getCheckInStatus", n = {"diningItem", "finderItem", "checkInSession", "it", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "$i$a$-let-DineReservationCheckInInteractorImpl$getCheckInStatus$2", "diningItem", "finderItem", "checkInSession", "it", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "$i$a$-let-DineReservationCheckInInteractorImpl$getCheckInStatus$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DineReservationCheckInInteractorImpl.this.getCheckInStatus(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractorImpl$loadCheckInDetails$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractorImpl", f = "DineReservationCheckInInteractorImpl.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {254, 266, 268}, m = "loadCheckInDetails", n = {CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "checkInStatus", "diningItem", "finderItem", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "checkInStatus", "diningItem", "finderItem", CheckInServiceConstantsKt.PROPERTY_RESERVATION_DETAILS, CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "checkInStatus", "diningItem", "finderItem", CheckInServiceConstantsKt.PROPERTY_RESERVATION_DETAILS, "profile", "it", "$i$a$-let-DineReservationCheckInInteractorImpl$loadCheckInDetails$2"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"}, v = 1)
    static final class C00171 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C00171(Continuation<? super C00171> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DineReservationCheckInInteractorImpl.this.loadCheckInDetails(null, null, null, null, null, this);
        }
    }

    @Inject
    public DineReservationCheckInInteractorImpl(@NotNull CheckInApiManager checkInApiManager, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull CheckInAnalyticsHelper checkInAnalyticsHelper, @NotNull DineReservationDataProvider dineReservationDataProvider, @NotNull n nVar, @NotNull CheckInEventHelper checkInEventHelper, @NotNull x xVar, @NotNull l lVar, @NotNull DineCheckInConfiguration dineCheckInConfiguration, @NotNull DineCheckInReservationDetailsEventRecorder dineCheckInReservationDetailsEventRecorder, @NotNull DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper, @NotNull DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder, @NotNull CheckInSession checkInSession) {
        Intrinsics.checkNotNullParameter(checkInApiManager, "checkInApiManager");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(checkInAnalyticsHelper, "checkInAnalyticsHelper");
        Intrinsics.checkNotNullParameter(dineReservationDataProvider, "dineReservationDataProvider");
        Intrinsics.checkNotNullParameter(nVar, "appConfiguration");
        Intrinsics.checkNotNullParameter(checkInEventHelper, "checkInEventHelper");
        Intrinsics.checkNotNullParameter(xVar, "time");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "checkInConfiguration");
        Intrinsics.checkNotNullParameter(dineCheckInReservationDetailsEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(dineCheckInEventRecorderResourceWrapper, "eventRecorderResourceWrapper");
        Intrinsics.checkNotNullParameter(dineCheckInGeolocationEventRecorder, "geolocationEventRecorder");
        Intrinsics.checkNotNullParameter(checkInSession, "checkInSession");
        this.checkInApiManager = checkInApiManager;
        this.copyProvider = dineCheckInCopyProvider;
        this.checkInAnalyticsHelper = checkInAnalyticsHelper;
        this.dineReservationDataProvider = dineReservationDataProvider;
        this.appConfiguration = nVar;
        this.checkInEventHelper = checkInEventHelper;
        this.time = xVar;
        this.locationMonitor = lVar;
        this.checkInConfiguration = dineCheckInConfiguration;
        this.eventRecorder = dineCheckInReservationDetailsEventRecorder;
        this.eventRecorderResourceWrapper = dineCheckInEventRecorderResourceWrapper;
        this.geolocationEventRecorder = dineCheckInGeolocationEventRecorder;
        this.checkInSession = checkInSession;
        this.checkInStatusStateLiveData = new r0<>();
    }

    private final CheckInEventHelper.CheckInEventWrapper buildCheckInEventWrapper(ro.x finderItem) {
        CheckInSession checkInSession = this.checkInSession;
        if (checkInSession == null) {
            return null;
        }
        String name = finderItem.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return new CheckInEventHelper.CheckInEventWrapper(name, checkInSession.getConversationId(), y.e(finderItem.getId()), null, 8, null);
    }

    private final ReservationDetailCheckInSectionDelegateAdapter.Model buildTableReadyCheckInModel(CheckInDetails checkInDetails) {
        String checkinTitle = checkInDetails.getCheckinTitle();
        if (checkinTitle == null) {
            checkinTitle = "";
        }
        return new ReservationDetailCheckInSectionDelegateAdapter.Model(new CheckInStatus.TableReady(checkinTitle, checkInDetails.getCheckinMessage()));
    }

    private final ReservationDetailCheckInSectionDelegateAdapter.Model buildTooLateCheckInModel(CheckInDetails checkInDetails) {
        return new ReservationDetailCheckInSectionDelegateAdapter.Model(new CheckInStatus.TooLate(checkInDetails.getCheckinMessage()));
    }

    private final ReservationDetailCheckInSectionDelegateAdapter.Model buildTooSoonCheckInModel(CheckInDetails checkInDetails) {
        return new ReservationDetailCheckInSectionDelegateAdapter.Model(new CheckInStatus.TooSoon(checkInDetails.getCheckinMessage(), this.copyProvider.getStartCheckInCTA()));
    }

    private final ReservationDetailCheckInSectionDelegateAdapter.Model buildWaitingCheckInModel(CheckInDetails checkInDetails) {
        String checkinTitle = checkInDetails.getCheckinTitle();
        if (checkinTitle == null) {
            checkinTitle = "";
        }
        return new ReservationDetailCheckInSectionDelegateAdapter.Model(new CheckInStatus.CheckedIn(checkinTitle, checkInDetails.getCheckinMessage()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x022b  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x0153  */
    /* JADX WARN: Code duplicated, block: B:77:0x015d A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:81:0x018b, B:84:0x01dc, B:86:0x01f0, B:88:0x01f6, B:90:0x01fc, B:93:0x0204, B:95:0x020a, B:97:0x0210, B:75:0x0159, B:77:0x015d, B:82:0x01c8, B:71:0x0138, B:70:0x0126, B:40:0x00d9, B:42:0x00df), top: B:105:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0187  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c8 A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:81:0x018b, B:84:0x01dc, B:86:0x01f0, B:88:0x01f6, B:90:0x01fc, B:93:0x0204, B:95:0x020a, B:97:0x0210, B:75:0x0159, B:77:0x015d, B:82:0x01c8, B:71:0x0138, B:70:0x0126, B:40:0x00d9, B:42:0x00df), top: B:105:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:84:0x01dc A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:81:0x018b, B:84:0x01dc, B:86:0x01f0, B:88:0x01f6, B:90:0x01fc, B:93:0x0204, B:95:0x020a, B:97:0x0210, B:75:0x0159, B:77:0x015d, B:82:0x01c8, B:71:0x0138, B:70:0x0126, B:40:0x00d9, B:42:0x00df), top: B:105:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01f0 A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:81:0x018b, B:84:0x01dc, B:86:0x01f0, B:88:0x01f6, B:90:0x01fc, B:93:0x0204, B:95:0x020a, B:97:0x0210, B:75:0x0159, B:77:0x015d, B:82:0x01c8, B:71:0x0138, B:70:0x0126, B:40:0x00d9, B:42:0x00df), top: B:105:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:91:0x0201  */
    /* JADX WARN: Code duplicated, block: B:93:0x0204 A[Catch: all -> 0x0102, TryCatch #1 {all -> 0x0102, blocks: (B:81:0x018b, B:84:0x01dc, B:86:0x01f0, B:88:0x01f6, B:90:0x01fc, B:93:0x0204, B:95:0x020a, B:97:0x0210, B:75:0x0159, B:77:0x015d, B:82:0x01c8, B:71:0x0138, B:70:0x0126, B:40:0x00d9, B:42:0x00df), top: B:105:0x002a }] */
    /* JADX WARN: Code duplicated, block: B:96:0x020f  */
    public final Object loadCheckInDetails(String str, String str2, CheckInStatusResponse checkInStatusResponse, DiningItem diningItem, ro.x xVar, Continuation<? super CheckInState> continuation) {
        C00171 c00171;
        ro.x xVar2;
        DiningItem diningItem2;
        CheckInStatusResponse checkInStatusResponse2;
        String str3;
        DiningItem diningItem3;
        String str4;
        ro.x xVar3;
        SearchDiningReservationResponse searchDiningReservationResponse;
        String str5;
        Object objRetrieveProfileInfo;
        SearchDiningReservationResponse searchDiningReservationResponse2;
        String str6;
        CheckInStatusResponse checkInStatusResponse3;
        String str7;
        Profile profile;
        Object locationSettings;
        SearchDiningReservationResponse searchDiningReservationResponse3;
        CheckInStatusResponse checkInStatusResponse4;
        Profile profile2;
        String strName;
        String reservationNumber;
        ReservationDetails reservationDetails;
        ReservationDetails reservationDetails2;
        DineTimeStatus status;
        String str8 = str2;
        if (continuation instanceof C00171) {
            c00171 = (C00171) continuation;
            int i = c00171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00171.label = i - Integer.MIN_VALUE;
            } else {
                c00171 = new C00171(continuation);
            }
        } else {
            c00171 = new C00171(continuation);
        }
        Object reservationDetails3 = c00171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00171.label;
        try {
            if (i2 != 0) {
                if (i2 == 1) {
                    ro.x xVar4 = (ro.x) c00171.L$4;
                    DiningItem diningItem4 = (DiningItem) c00171.L$3;
                    CheckInStatusResponse checkInStatusResponse5 = (CheckInStatusResponse) c00171.L$2;
                    str3 = (String) c00171.L$1;
                    str4 = (String) c00171.L$0;
                    try {
                        ResultKt.throwOnFailure(reservationDetails3);
                        xVar3 = xVar4;
                        diningItem3 = diningItem4;
                        checkInStatusResponse2 = checkInStatusResponse5;
                        try {
                            searchDiningReservationResponse = (SearchDiningReservationResponse) reservationDetails3;
                            String str9 = str3;
                            diningItem2 = diningItem3;
                            str8 = str9;
                            String str10 = str4;
                            xVar2 = xVar3;
                            str = str10;
                        } catch (j0 e) {
                            e = e;
                            String str11 = str3;
                            diningItem2 = diningItem3;
                            str8 = str11;
                            str5 = str4;
                            xVar2 = xVar3;
                            str = str5;
                            recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(e), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchReservationDetails);
                            searchDiningReservationResponse = null;
                        } catch (Throwable th) {
                            th = th;
                            diningItem2 = diningItem3;
                            xVar2 = xVar3;
                        }
                    } catch (j0 e2) {
                        e = e2;
                        str5 = str4;
                        xVar2 = xVar4;
                        str8 = str3;
                        diningItem2 = diningItem4;
                        checkInStatusResponse2 = checkInStatusResponse5;
                        str = str5;
                        recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(e), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchReservationDetails);
                        searchDiningReservationResponse = null;
                        DineReservationDataProvider dineReservationDataProvider = this.dineReservationDataProvider;
                        c00171.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        c00171.L$1 = str8;
                        c00171.L$2 = checkInStatusResponse2;
                        c00171.L$3 = diningItem2;
                        c00171.L$4 = xVar2;
                        c00171.L$5 = searchDiningReservationResponse;
                        c00171.label = 2;
                        objRetrieveProfileInfo = dineReservationDataProvider.retrieveProfileInfo(c00171);
                        if (objRetrieveProfileInfo != coroutine_suspended) {
                            String str12 = str8;
                            searchDiningReservationResponse2 = searchDiningReservationResponse;
                            reservationDetails3 = objRetrieveProfileInfo;
                            str6 = str;
                            checkInStatusResponse3 = checkInStatusResponse2;
                            str7 = str12;
                            profile = (Profile) reservationDetails3;
                            if (xVar2 != null) {
                                CheckInApiManager checkInApiManager = this.checkInApiManager;
                                c00171.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                                c00171.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                                c00171.L$2 = checkInStatusResponse3;
                                c00171.L$3 = diningItem2;
                                c00171.L$4 = xVar2;
                                c00171.L$5 = searchDiningReservationResponse2;
                                c00171.L$6 = profile;
                                c00171.L$7 = SpillingKt.nullOutSpilledVariable(xVar2);
                                c00171.I$0 = 0;
                                c00171.label = 3;
                                locationSettings = checkInApiManager.getLocationSettings(str7, c00171);
                                if (locationSettings != coroutine_suspended) {
                                    searchDiningReservationResponse3 = searchDiningReservationResponse2;
                                    checkInStatusResponse4 = checkInStatusResponse3;
                                    profile2 = profile;
                                    reservationDetails3 = locationSettings;
                                    CheckInSession checkInSession = this.checkInSession;
                                    checkInSession.setDiningItem(diningItem2);
                                    checkInSession.setWaitTimesResponse(null);
                                    checkInSession.setWaitTime(null);
                                    checkInSession.setWalkUpDistanceInMeters(null);
                                    checkInSession.setProfile(profile2);
                                    checkInSession.setRequestId(this.appConfiguration.h() + CheckInConstantsKt.REQUEST_ID_ANDROID + this.appConfiguration.f());
                                    checkInSession.init(xVar2, (LocationSettingsResponse) reservationDetails3, searchDiningReservationResponse3, QuestionnaireType.CHECK_IN);
                                    checkInStatusResponse3 = checkInStatusResponse4;
                                }
                            } else {
                                recordGetReservationDetailsFailure$default(this, diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), null, DineCheckInReservationDetailsEventRecorder.ErrorType.FinderItemNull, 4, null);
                                Unit unit = Unit.INSTANCE;
                            }
                            if (xVar2 != null) {
                                return null;
                            }
                            String facilityId = diningItem2.getFacilityId();
                            Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
                            String confirmationNumber = diningItem2.getConfirmationNumber();
                            Intrinsics.checkNotNullExpressionValue(confirmationNumber, "getConfirmationNumber(...)");
                            if (checkInStatusResponse3 != null) {
                                strName = null;
                            } else {
                                strName = null;
                            }
                            if (checkInStatusResponse3 != null) {
                                reservationNumber = null;
                            } else {
                                reservationNumber = null;
                            }
                            recordGetReservationDetailsSuccess(facilityId, confirmationNumber, strName, reservationNumber);
                            return updateCheckInStatus(checkInStatusResponse3, diningItem2, xVar2);
                            recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(th), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchLocationSettings);
                            if (xVar2 != null) {
                                return loadCheckInErrorState(diningItem2, xVar2);
                            }
                            return null;
                        }
                        return coroutine_suspended;
                    } catch (Throwable th2) {
                        th = th2;
                        xVar2 = xVar4;
                        diningItem2 = diningItem4;
                    }
                    DineReservationDataProvider dineReservationDataProvider2 = this.dineReservationDataProvider;
                    c00171.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    c00171.L$1 = str8;
                    c00171.L$2 = checkInStatusResponse2;
                    c00171.L$3 = diningItem2;
                    c00171.L$4 = xVar2;
                    c00171.L$5 = searchDiningReservationResponse;
                    c00171.label = 2;
                    objRetrieveProfileInfo = dineReservationDataProvider2.retrieveProfileInfo(c00171);
                    if (objRetrieveProfileInfo != coroutine_suspended) {
                        String str13 = str8;
                        searchDiningReservationResponse2 = searchDiningReservationResponse;
                        reservationDetails3 = objRetrieveProfileInfo;
                        str6 = str;
                        checkInStatusResponse3 = checkInStatusResponse2;
                        str7 = str13;
                        profile = (Profile) reservationDetails3;
                        if (xVar2 != null) {
                            CheckInApiManager checkInApiManager2 = this.checkInApiManager;
                            c00171.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                            c00171.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                            c00171.L$2 = checkInStatusResponse3;
                            c00171.L$3 = diningItem2;
                            c00171.L$4 = xVar2;
                            c00171.L$5 = searchDiningReservationResponse2;
                            c00171.L$6 = profile;
                            c00171.L$7 = SpillingKt.nullOutSpilledVariable(xVar2);
                            c00171.I$0 = 0;
                            c00171.label = 3;
                            locationSettings = checkInApiManager2.getLocationSettings(str7, c00171);
                            if (locationSettings != coroutine_suspended) {
                                searchDiningReservationResponse3 = searchDiningReservationResponse2;
                                checkInStatusResponse4 = checkInStatusResponse3;
                                profile2 = profile;
                                reservationDetails3 = locationSettings;
                                CheckInSession checkInSession2 = this.checkInSession;
                                checkInSession2.setDiningItem(diningItem2);
                                checkInSession2.setWaitTimesResponse(null);
                                checkInSession2.setWaitTime(null);
                                checkInSession2.setWalkUpDistanceInMeters(null);
                                checkInSession2.setProfile(profile2);
                                checkInSession2.setRequestId(this.appConfiguration.h() + CheckInConstantsKt.REQUEST_ID_ANDROID + this.appConfiguration.f());
                                checkInSession2.init(xVar2, (LocationSettingsResponse) reservationDetails3, searchDiningReservationResponse3, QuestionnaireType.CHECK_IN);
                                checkInStatusResponse3 = checkInStatusResponse4;
                            }
                        } else {
                            recordGetReservationDetailsFailure$default(this, diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), null, DineCheckInReservationDetailsEventRecorder.ErrorType.FinderItemNull, 4, null);
                            Unit unit2 = Unit.INSTANCE;
                        }
                    }
                    return coroutine_suspended;
                }
                if (i2 == 2) {
                    searchDiningReservationResponse2 = (SearchDiningReservationResponse) c00171.L$5;
                    ro.x xVar5 = (ro.x) c00171.L$4;
                    DiningItem diningItem5 = (DiningItem) c00171.L$3;
                    checkInStatusResponse3 = (CheckInStatusResponse) c00171.L$2;
                    String str14 = (String) c00171.L$1;
                    String str15 = (String) c00171.L$0;
                    try {
                        ResultKt.throwOnFailure(reservationDetails3);
                        xVar2 = xVar5;
                        str7 = str14;
                        diningItem2 = diningItem5;
                        str6 = str15;
                        profile = (Profile) reservationDetails3;
                        if (xVar2 != null) {
                            CheckInApiManager checkInApiManager3 = this.checkInApiManager;
                            c00171.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                            c00171.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                            c00171.L$2 = checkInStatusResponse3;
                            c00171.L$3 = diningItem2;
                            c00171.L$4 = xVar2;
                            c00171.L$5 = searchDiningReservationResponse2;
                            c00171.L$6 = profile;
                            c00171.L$7 = SpillingKt.nullOutSpilledVariable(xVar2);
                            c00171.I$0 = 0;
                            c00171.label = 3;
                            locationSettings = checkInApiManager3.getLocationSettings(str7, c00171);
                            if (locationSettings != coroutine_suspended) {
                                searchDiningReservationResponse3 = searchDiningReservationResponse2;
                                checkInStatusResponse4 = checkInStatusResponse3;
                                profile2 = profile;
                                reservationDetails3 = locationSettings;
                                CheckInSession checkInSession3 = this.checkInSession;
                                checkInSession3.setDiningItem(diningItem2);
                                checkInSession3.setWaitTimesResponse(null);
                                checkInSession3.setWaitTime(null);
                                checkInSession3.setWalkUpDistanceInMeters(null);
                                checkInSession3.setProfile(profile2);
                                checkInSession3.setRequestId(this.appConfiguration.h() + CheckInConstantsKt.REQUEST_ID_ANDROID + this.appConfiguration.f());
                                checkInSession3.init(xVar2, (LocationSettingsResponse) reservationDetails3, searchDiningReservationResponse3, QuestionnaireType.CHECK_IN);
                                checkInStatusResponse3 = checkInStatusResponse4;
                            }
                            return coroutine_suspended;
                        }
                        recordGetReservationDetailsFailure$default(this, diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), null, DineCheckInReservationDetailsEventRecorder.ErrorType.FinderItemNull, 4, null);
                        Unit unit3 = Unit.INSTANCE;
                    } catch (Throwable th3) {
                        th = th3;
                        xVar2 = xVar5;
                        diningItem2 = diningItem5;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    profile2 = (Profile) c00171.L$6;
                    searchDiningReservationResponse3 = (SearchDiningReservationResponse) c00171.L$5;
                    ro.x xVar6 = (ro.x) c00171.L$4;
                    DiningItem diningItem6 = (DiningItem) c00171.L$3;
                    checkInStatusResponse4 = (CheckInStatusResponse) c00171.L$2;
                    try {
                        ResultKt.throwOnFailure(reservationDetails3);
                        xVar2 = xVar6;
                        diningItem2 = diningItem6;
                        CheckInSession checkInSession4 = this.checkInSession;
                        checkInSession4.setDiningItem(diningItem2);
                        checkInSession4.setWaitTimesResponse(null);
                        checkInSession4.setWaitTime(null);
                        checkInSession4.setWalkUpDistanceInMeters(null);
                        checkInSession4.setProfile(profile2);
                        checkInSession4.setRequestId(this.appConfiguration.h() + CheckInConstantsKt.REQUEST_ID_ANDROID + this.appConfiguration.f());
                        checkInSession4.init(xVar2, (LocationSettingsResponse) reservationDetails3, searchDiningReservationResponse3, QuestionnaireType.CHECK_IN);
                        checkInStatusResponse3 = checkInStatusResponse4;
                    } catch (Throwable th4) {
                        th = th4;
                        xVar2 = xVar6;
                        diningItem2 = diningItem6;
                    }
                }
                recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(th), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchLocationSettings);
                if (xVar2 != null) {
                    return loadCheckInErrorState(diningItem2, xVar2);
                }
                return null;
            }
            ResultKt.throwOnFailure(reservationDetails3);
            recordGetReservationDetailsBegin(diningItem.getFacilityId(), diningItem.getConfirmationNumber());
            try {
                try {
                    CheckInApiManager checkInApiManager4 = this.checkInApiManager;
                    c00171.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    c00171.L$1 = str8;
                    checkInStatusResponse2 = checkInStatusResponse;
                    try {
                        c00171.L$2 = checkInStatusResponse2;
                        diningItem2 = diningItem;
                        try {
                            c00171.L$3 = diningItem2;
                            xVar2 = xVar;
                            try {
                                c00171.L$4 = xVar2;
                                c00171.label = 1;
                                str = str;
                                try {
                                    reservationDetails3 = checkInApiManager4.getReservationDetails(str, str8, c00171);
                                    if (reservationDetails3 != coroutine_suspended) {
                                        str3 = str8;
                                        diningItem3 = diningItem2;
                                        str4 = str;
                                        xVar3 = xVar2;
                                        searchDiningReservationResponse = (SearchDiningReservationResponse) reservationDetails3;
                                        String str16 = str3;
                                        diningItem2 = diningItem3;
                                        str8 = str16;
                                        String str17 = str4;
                                        xVar2 = xVar3;
                                        str = str17;
                                        DineReservationDataProvider dineReservationDataProvider3 = this.dineReservationDataProvider;
                                        c00171.L$0 = SpillingKt.nullOutSpilledVariable(str);
                                        c00171.L$1 = str8;
                                        c00171.L$2 = checkInStatusResponse2;
                                        c00171.L$3 = diningItem2;
                                        c00171.L$4 = xVar2;
                                        c00171.L$5 = searchDiningReservationResponse;
                                        c00171.label = 2;
                                        objRetrieveProfileInfo = dineReservationDataProvider3.retrieveProfileInfo(c00171);
                                        if (objRetrieveProfileInfo != coroutine_suspended) {
                                            String str18 = str8;
                                            searchDiningReservationResponse2 = searchDiningReservationResponse;
                                            reservationDetails3 = objRetrieveProfileInfo;
                                            str6 = str;
                                            checkInStatusResponse3 = checkInStatusResponse2;
                                            str7 = str18;
                                            profile = (Profile) reservationDetails3;
                                            if (xVar2 != null) {
                                                CheckInApiManager checkInApiManager5 = this.checkInApiManager;
                                                c00171.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                                                c00171.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                                                c00171.L$2 = checkInStatusResponse3;
                                                c00171.L$3 = diningItem2;
                                                c00171.L$4 = xVar2;
                                                c00171.L$5 = searchDiningReservationResponse2;
                                                c00171.L$6 = profile;
                                                c00171.L$7 = SpillingKt.nullOutSpilledVariable(xVar2);
                                                c00171.I$0 = 0;
                                                c00171.label = 3;
                                                locationSettings = checkInApiManager5.getLocationSettings(str7, c00171);
                                                if (locationSettings != coroutine_suspended) {
                                                    searchDiningReservationResponse3 = searchDiningReservationResponse2;
                                                    checkInStatusResponse4 = checkInStatusResponse3;
                                                    profile2 = profile;
                                                    reservationDetails3 = locationSettings;
                                                    CheckInSession checkInSession5 = this.checkInSession;
                                                    checkInSession5.setDiningItem(diningItem2);
                                                    checkInSession5.setWaitTimesResponse(null);
                                                    checkInSession5.setWaitTime(null);
                                                    checkInSession5.setWalkUpDistanceInMeters(null);
                                                    checkInSession5.setProfile(profile2);
                                                    checkInSession5.setRequestId(this.appConfiguration.h() + CheckInConstantsKt.REQUEST_ID_ANDROID + this.appConfiguration.f());
                                                    checkInSession5.init(xVar2, (LocationSettingsResponse) reservationDetails3, searchDiningReservationResponse3, QuestionnaireType.CHECK_IN);
                                                    checkInStatusResponse3 = checkInStatusResponse4;
                                                }
                                            } else {
                                                recordGetReservationDetailsFailure$default(this, diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), null, DineCheckInReservationDetailsEventRecorder.ErrorType.FinderItemNull, 4, null);
                                                Unit unit4 = Unit.INSTANCE;
                                            }
                                        }
                                    }
                                } catch (j0 e3) {
                                    e = e3;
                                    recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(e), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchReservationDetails);
                                    searchDiningReservationResponse = null;
                                }
                            } catch (j0 e4) {
                                e = e4;
                                str = str;
                            }
                        } catch (j0 e5) {
                            e = e5;
                            str = str;
                            xVar2 = xVar;
                            recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(e), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchReservationDetails);
                            searchDiningReservationResponse = null;
                            DineReservationDataProvider dineReservationDataProvider4 = this.dineReservationDataProvider;
                            c00171.L$0 = SpillingKt.nullOutSpilledVariable(str);
                            c00171.L$1 = str8;
                            c00171.L$2 = checkInStatusResponse2;
                            c00171.L$3 = diningItem2;
                            c00171.L$4 = xVar2;
                            c00171.L$5 = searchDiningReservationResponse;
                            c00171.label = 2;
                            objRetrieveProfileInfo = dineReservationDataProvider4.retrieveProfileInfo(c00171);
                            if (objRetrieveProfileInfo != coroutine_suspended) {
                                String str19 = str8;
                                searchDiningReservationResponse2 = searchDiningReservationResponse;
                                reservationDetails3 = objRetrieveProfileInfo;
                                str6 = str;
                                checkInStatusResponse3 = checkInStatusResponse2;
                                str7 = str19;
                                profile = (Profile) reservationDetails3;
                                if (xVar2 != null) {
                                    CheckInApiManager checkInApiManager6 = this.checkInApiManager;
                                    c00171.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                                    c00171.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                                    c00171.L$2 = checkInStatusResponse3;
                                    c00171.L$3 = diningItem2;
                                    c00171.L$4 = xVar2;
                                    c00171.L$5 = searchDiningReservationResponse2;
                                    c00171.L$6 = profile;
                                    c00171.L$7 = SpillingKt.nullOutSpilledVariable(xVar2);
                                    c00171.I$0 = 0;
                                    c00171.label = 3;
                                    locationSettings = checkInApiManager6.getLocationSettings(str7, c00171);
                                    if (locationSettings != coroutine_suspended) {
                                        searchDiningReservationResponse3 = searchDiningReservationResponse2;
                                        checkInStatusResponse4 = checkInStatusResponse3;
                                        profile2 = profile;
                                        reservationDetails3 = locationSettings;
                                        CheckInSession checkInSession6 = this.checkInSession;
                                        checkInSession6.setDiningItem(diningItem2);
                                        checkInSession6.setWaitTimesResponse(null);
                                        checkInSession6.setWaitTime(null);
                                        checkInSession6.setWalkUpDistanceInMeters(null);
                                        checkInSession6.setProfile(profile2);
                                        checkInSession6.setRequestId(this.appConfiguration.h() + CheckInConstantsKt.REQUEST_ID_ANDROID + this.appConfiguration.f());
                                        checkInSession6.init(xVar2, (LocationSettingsResponse) reservationDetails3, searchDiningReservationResponse3, QuestionnaireType.CHECK_IN);
                                        checkInStatusResponse3 = checkInStatusResponse4;
                                    }
                                } else {
                                    recordGetReservationDetailsFailure$default(this, diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), null, DineCheckInReservationDetailsEventRecorder.ErrorType.FinderItemNull, 4, null);
                                    Unit unit5 = Unit.INSTANCE;
                                }
                                if (xVar2 != null) {
                                    return null;
                                }
                                String facilityId2 = diningItem2.getFacilityId();
                                Intrinsics.checkNotNullExpressionValue(facilityId2, "getFacilityId(...)");
                                String confirmationNumber2 = diningItem2.getConfirmationNumber();
                                Intrinsics.checkNotNullExpressionValue(confirmationNumber2, "getConfirmationNumber(...)");
                                if (checkInStatusResponse3 != null) {
                                    strName = null;
                                } else {
                                    strName = null;
                                }
                                if (checkInStatusResponse3 != null) {
                                    reservationNumber = null;
                                } else {
                                    reservationNumber = null;
                                }
                                recordGetReservationDetailsSuccess(facilityId2, confirmationNumber2, strName, reservationNumber);
                                return updateCheckInStatus(checkInStatusResponse3, diningItem2, xVar2);
                                recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(th), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchLocationSettings);
                                if (xVar2 != null) {
                                    return loadCheckInErrorState(diningItem2, xVar2);
                                }
                                return null;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th5) {
                            th = th5;
                            xVar2 = xVar;
                        }
                    } catch (j0 e6) {
                        e = e6;
                        diningItem2 = diningItem;
                        xVar2 = xVar;
                        recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(e), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchReservationDetails);
                        searchDiningReservationResponse = null;
                        DineReservationDataProvider dineReservationDataProvider5 = this.dineReservationDataProvider;
                        c00171.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        c00171.L$1 = str8;
                        c00171.L$2 = checkInStatusResponse2;
                        c00171.L$3 = diningItem2;
                        c00171.L$4 = xVar2;
                        c00171.L$5 = searchDiningReservationResponse;
                        c00171.label = 2;
                        objRetrieveProfileInfo = dineReservationDataProvider5.retrieveProfileInfo(c00171);
                        if (objRetrieveProfileInfo != coroutine_suspended) {
                            String str110 = str8;
                            searchDiningReservationResponse2 = searchDiningReservationResponse;
                            reservationDetails3 = objRetrieveProfileInfo;
                            str6 = str;
                            checkInStatusResponse3 = checkInStatusResponse2;
                            str7 = str110;
                            profile = (Profile) reservationDetails3;
                            if (xVar2 != null) {
                                CheckInApiManager checkInApiManager7 = this.checkInApiManager;
                                c00171.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                                c00171.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                                c00171.L$2 = checkInStatusResponse3;
                                c00171.L$3 = diningItem2;
                                c00171.L$4 = xVar2;
                                c00171.L$5 = searchDiningReservationResponse2;
                                c00171.L$6 = profile;
                                c00171.L$7 = SpillingKt.nullOutSpilledVariable(xVar2);
                                c00171.I$0 = 0;
                                c00171.label = 3;
                                locationSettings = checkInApiManager7.getLocationSettings(str7, c00171);
                                if (locationSettings != coroutine_suspended) {
                                    searchDiningReservationResponse3 = searchDiningReservationResponse2;
                                    checkInStatusResponse4 = checkInStatusResponse3;
                                    profile2 = profile;
                                    reservationDetails3 = locationSettings;
                                    CheckInSession checkInSession7 = this.checkInSession;
                                    checkInSession7.setDiningItem(diningItem2);
                                    checkInSession7.setWaitTimesResponse(null);
                                    checkInSession7.setWaitTime(null);
                                    checkInSession7.setWalkUpDistanceInMeters(null);
                                    checkInSession7.setProfile(profile2);
                                    checkInSession7.setRequestId(this.appConfiguration.h() + CheckInConstantsKt.REQUEST_ID_ANDROID + this.appConfiguration.f());
                                    checkInSession7.init(xVar2, (LocationSettingsResponse) reservationDetails3, searchDiningReservationResponse3, QuestionnaireType.CHECK_IN);
                                    checkInStatusResponse3 = checkInStatusResponse4;
                                }
                            } else {
                                recordGetReservationDetailsFailure$default(this, diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), null, DineCheckInReservationDetailsEventRecorder.ErrorType.FinderItemNull, 4, null);
                                Unit unit6 = Unit.INSTANCE;
                            }
                            if (xVar2 != null) {
                                return null;
                            }
                            String facilityId3 = diningItem2.getFacilityId();
                            Intrinsics.checkNotNullExpressionValue(facilityId3, "getFacilityId(...)");
                            String confirmationNumber3 = diningItem2.getConfirmationNumber();
                            Intrinsics.checkNotNullExpressionValue(confirmationNumber3, "getConfirmationNumber(...)");
                            if (checkInStatusResponse3 != null) {
                                strName = null;
                            } else {
                                strName = null;
                            }
                            if (checkInStatusResponse3 != null) {
                                reservationNumber = null;
                            } else {
                                reservationNumber = null;
                            }
                            recordGetReservationDetailsSuccess(facilityId3, confirmationNumber3, strName, reservationNumber);
                            return updateCheckInStatus(checkInStatusResponse3, diningItem2, xVar2);
                            recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(th), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchLocationSettings);
                            if (xVar2 != null) {
                                return loadCheckInErrorState(diningItem2, xVar2);
                            }
                            return null;
                        }
                        return coroutine_suspended;
                    }
                } catch (j0 e7) {
                    e = e7;
                    checkInStatusResponse2 = checkInStatusResponse;
                }
                return coroutine_suspended;
            } catch (Throwable th6) {
                th = th6;
                diningItem2 = diningItem;
            }
            if (xVar2 != null) {
                return null;
            }
            String facilityId4 = diningItem2.getFacilityId();
            Intrinsics.checkNotNullExpressionValue(facilityId4, "getFacilityId(...)");
            String confirmationNumber4 = diningItem2.getConfirmationNumber();
            Intrinsics.checkNotNullExpressionValue(confirmationNumber4, "getConfirmationNumber(...)");
            if (checkInStatusResponse3 != null || (reservationDetails2 = checkInStatusResponse3.getReservationDetails()) == null || (status = reservationDetails2.getStatus()) == null) {
                strName = null;
            } else {
                strName = status.name();
            }
            if (checkInStatusResponse3 != null || (reservationDetails = checkInStatusResponse3.getReservationDetails()) == null) {
                reservationNumber = null;
            } else {
                reservationNumber = reservationDetails.getReservationNumber();
            }
            recordGetReservationDetailsSuccess(facilityId4, confirmationNumber4, strName, reservationNumber);
            return updateCheckInStatus(checkInStatusResponse3, diningItem2, xVar2);
        } catch (Throwable th7) {
            th = th7;
        }
        recordGetReservationDetailsFailure(diningItem2.getFacilityId(), diningItem2.getConfirmationNumber(), z.a(th), DineCheckInReservationDetailsEventRecorder.ErrorType.FetchLocationSettings);
        if (xVar2 != null) {
            return loadCheckInErrorState(diningItem2, xVar2);
        }
        return null;
    }

    private final CheckInState loadCheckInErrorState(DiningItem diningItem, ro.x finderItem) {
        int i = this.checkInRequestRetryCount;
        if (i == 0) {
            this.checkInRequestRetryCount = i + 1;
            return new CheckInState.DisplayErrorBanner(this.copyProvider.getCheckInErrorTitle(), this.copyProvider.getCheckInErrorMessage());
        }
        if (i != 1) {
            return CheckInState.CheckInRetryExceed.INSTANCE;
        }
        this.checkInRequestRetryCount = i + 1;
        this.checkInAnalyticsHelper.trackCheckInUnavailableState(this.copyProvider.getCheckInUnavailable(), diningItem, CheckInAnalyticsHelper.CheckInState.Unavailable, finderItem);
        return new CheckInState.CheckInUnavailable(new ReservationDetailCheckInSectionDelegateAdapter.Model(new CheckInStatus.TooLate(this.copyProvider.getCheckInUnavailable())));
    }

    private final void recordGetCheckInStatusBegin(String facilityId, String confirmationNumber) {
        this.eventRecorder.getCheckInStatus(new DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Begin(null, null, facilityId, confirmationNumber, this.eventRecorderResourceWrapper.getGetStatusCheckInBeginDescription(), 3, null));
    }

    private final void recordGetCheckInStatusFailure(String facilityId, String confirmationNumber, DineCheckInReservationDetailsEventRecorder.ErrorType errorType, String errorDescription) {
        this.eventRecorder.getCheckInStatus(new DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Failure(null, null, errorType, errorDescription, facilityId, confirmationNumber, this.eventRecorderResourceWrapper.getGetStatusCheckInFailureDescription(), 3, null));
    }

    private final void recordGetCheckInStatusSuccess(String facilityId, String confirmationNumber, String status, String reservationNumber) {
        DineCheckInReservationDetailsEventRecorder dineCheckInReservationDetailsEventRecorder = this.eventRecorder;
        String str = status == null ? "" : status;
        DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper = this.eventRecorderResourceWrapper;
        if (reservationNumber == null) {
            reservationNumber = "";
        }
        dineCheckInReservationDetailsEventRecorder.getCheckInStatus(new DineCheckInReservationDetailsEventRecorder.GetCheckInStatus.Success(null, null, facilityId, confirmationNumber, str, dineCheckInEventRecorderResourceWrapper.getStatusCheckInSuccessDescription(reservationNumber), 3, null));
    }

    private final void recordGetReservationDetailsBegin(String facilityId, String confirmationNumber) {
        this.eventRecorder.getReservationDetails(new DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Begin(null, null, facilityId, confirmationNumber, this.eventRecorderResourceWrapper.getGetReservationDetailsBeginDescription(), 3, null));
    }

    private final void recordGetReservationDetailsFailure(String facilityId, String confirmationNumber, String errorDescription, DineCheckInReservationDetailsEventRecorder.ErrorType errorType) {
        this.eventRecorder.getReservationDetails(new DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Failure(null, null, errorType, errorDescription, facilityId, confirmationNumber, this.eventRecorderResourceWrapper.getGetReservationDetailsFailureDescription(), 3, null));
    }

    static /* synthetic */ void recordGetReservationDetailsFailure$default(DineReservationCheckInInteractorImpl dineReservationCheckInInteractorImpl, String str, String str2, String str3, DineCheckInReservationDetailsEventRecorder.ErrorType errorType, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        dineReservationCheckInInteractorImpl.recordGetReservationDetailsFailure(str, str2, str3, errorType);
    }

    private final void recordGetReservationDetailsSuccess(String facilityId, String confirmationNumber, String status, String reservationNumber) {
        DineCheckInReservationDetailsEventRecorder dineCheckInReservationDetailsEventRecorder = this.eventRecorder;
        DineCheckInEventRecorderResourceWrapper dineCheckInEventRecorderResourceWrapper = this.eventRecorderResourceWrapper;
        if (reservationNumber == null) {
            reservationNumber = "";
        }
        dineCheckInReservationDetailsEventRecorder.getReservationDetails(new DineCheckInReservationDetailsEventRecorder.GetReservationDetails.Success(null, null, facilityId, confirmationNumber, status, dineCheckInEventRecorderResourceWrapper.getReservationDetailsSuccessDescription(reservationNumber), 3, null));
    }

    private final void recordStartCheckInBegin(String facilityId, String confirmationNumber) {
        this.eventRecorder.startCheckIn(new DineCheckInReservationDetailsEventRecorder.StartCheckIn.Begin(null, null, facilityId, confirmationNumber, this.eventRecorderResourceWrapper.getStartCheckInBeginDescription(), 3, null));
    }

    private final void recordStartCheckInFailure(String facilityId, String confirmationNumber, String errorDescription, DineCheckInReservationDetailsEventRecorder.ErrorType errorType) {
        this.eventRecorder.startCheckIn(new DineCheckInReservationDetailsEventRecorder.StartCheckIn.Failure(null, null, errorType, errorDescription, facilityId, confirmationNumber, this.eventRecorderResourceWrapper.getStartCheckInFailureDescription(), 3, null));
    }

    static /* synthetic */ void recordStartCheckInFailure$default(DineReservationCheckInInteractorImpl dineReservationCheckInInteractorImpl, String str, String str2, String str3, DineCheckInReservationDetailsEventRecorder.ErrorType errorType, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        dineReservationCheckInInteractorImpl.recordStartCheckInFailure(str, str2, str3, errorType);
    }

    private final void recordStartCheckInSuccess(String facilityId, String confirmationNumber) {
        this.eventRecorder.startCheckIn(new DineCheckInReservationDetailsEventRecorder.StartCheckIn.Success(null, null, facilityId, confirmationNumber, this.eventRecorderResourceWrapper.getStartCheckInSuccessDescription(), 3, null));
    }

    private final CheckInState showCheckInReservation(DiningItem diningItem, CheckInStatusResponse checkInStatus, CheckInSession session, Location location, ro.x finderItem) {
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.InRange(null, null, session.getFacilityId(), 3, null));
        recordStartCheckInSuccess(diningItem != null ? diningItem.getFacilityId() : null, diningItem != null ? diningItem.getConfirmationNumber() : null);
        this.checkInAnalyticsHelper.trackCheckInCTA(session, checkInStatus, location, finderItem, session.getLocationSettingsResponse());
        return CheckInState.CheckInReservation.INSTANCE;
    }

    private final CheckInState showCheckInSettingsComponentsEmptyError(DiningItem diningItem, DynamicContent dynamicContent, CheckInSession session, Location location, ro.x finderItem) {
        String errorTitle;
        String checkInUnavailable;
        recordStartCheckInFailure(diningItem != null ? diningItem.getFacilityId() : null, diningItem != null ? diningItem.getConfirmationNumber() : null, dynamicContent != null ? dynamicContent.getCheckinDisabledText() : null, DineCheckInReservationDetailsEventRecorder.ErrorType.QuestionnaireModulesEmpty);
        this.checkInAnalyticsHelper.trackUserAlert(session, location, finderItem, session.getLocationSettingsResponse());
        if (dynamicContent == null || (errorTitle = dynamicContent.getCheckinDisabledTitle()) == null) {
            errorTitle = this.copyProvider.getErrorTitle();
        }
        if (dynamicContent == null || (checkInUnavailable = dynamicContent.getCheckinDisabledText()) == null) {
            checkInUnavailable = this.copyProvider.getCheckInUnavailable();
        }
        return new CheckInState.NotAllowedDialog(errorTitle, checkInUnavailable);
    }

    private final CheckInState showLocationServicesError(DiningItem diningItem, DynamicContent dynamicContent, CheckInSession session, Location location, ro.x finderItem) {
        String checkInNotAllowedAlertTitle;
        String checkInNotAllowedAlertMessage;
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.TooFar(null, null, session.getFacilityId(), 3, null));
        recordStartCheckInFailure(diningItem != null ? diningItem.getFacilityId() : null, diningItem != null ? diningItem.getConfirmationNumber() : null, dynamicContent != null ? dynamicContent.getDistanceInMetersMessageText() : null, DineCheckInReservationDetailsEventRecorder.ErrorType.LocationNotInRange);
        CheckInEventHelper.CheckInEventWrapper checkInEventWrapperBuildCheckInEventWrapper = buildCheckInEventWrapper(finderItem);
        if (checkInEventWrapperBuildCheckInEventWrapper != null) {
            checkInEventWrapperBuildCheckInEventWrapper.setOptionals(new CheckInEventHelper.CheckInOptionals(null, "NotYetArrived", null, null, null, null, null, null, null, null, null, null, null, null, 16381, null));
            this.checkInEventHelper.recordCheckInTooFar(checkInEventWrapperBuildCheckInEventWrapper);
        }
        this.checkInAnalyticsHelper.trackUserAlert(session, location, finderItem, session.getLocationSettingsResponse());
        if (dynamicContent == null || (checkInNotAllowedAlertTitle = dynamicContent.getDistanceInMetersMessageTitle()) == null) {
            checkInNotAllowedAlertTitle = this.copyProvider.getCheckInNotAllowedAlertTitle();
        }
        if (dynamicContent == null || (checkInNotAllowedAlertMessage = dynamicContent.getDistanceInMetersMessageText()) == null) {
            checkInNotAllowedAlertMessage = this.copyProvider.getCheckInNotAllowedAlertMessage();
        }
        return new CheckInState.NotAllowedDialog(checkInNotAllowedAlertTitle, checkInNotAllowedAlertMessage);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f8  */
    private final CheckInState updateCheckInStatus(CheckInStatusResponse checkInStatusResponse, DiningItem diningItem, ro.x finderItem) {
        ro.x xVar;
        ReservationDetailCheckInSectionDelegateAdapter.Model modelBuildTooLateCheckInModel;
        CheckInState.HideCheckInStatus hideCheckInStatus;
        DineTimeStatus status;
        CheckInSession checkInSession;
        CheckInEventHelper.CheckInEventWrapper checkInEventWrapperBuildCheckInEventWrapper;
        String strName;
        DineTimeStatus status2;
        ReservationDetailCheckInSectionDelegateAdapter.Model model = null;
        if (checkInStatusResponse == null) {
            hideCheckInStatus = CheckInState.HideCheckInStatus.INSTANCE;
        } else {
            CheckInDetails checkinDetails = checkInStatusResponse.getCheckinDetails();
            ReservationDetails reservationDetails = checkInStatusResponse.getReservationDetails();
            if (checkinDetails.getCheckinEnabled()) {
                modelBuildTooLateCheckInModel = new ReservationDetailCheckInSectionDelegateAdapter.Model(new CheckInStatus.ReadyToCheckIn(checkinDetails.getCheckinMessage(), this.copyProvider.getStartCheckInCTA()));
                xVar = finderItem;
                CheckInAnalyticsHelper.trackReadyForCheckInState$default(this.checkInAnalyticsHelper, checkInStatusResponse, diningItem, false, xVar, 4, null);
            } else {
                xVar = finderItem;
                DineTimeStatus status3 = reservationDetails != null ? reservationDetails.getStatus() : null;
                int i = status3 == null ? -1 : WhenMappings.$EnumSwitchMapping$0[status3.ordinal()];
                if (i == 1) {
                    this.checkInAnalyticsHelper.trackCheckInState(checkInStatusResponse, diningItem, CheckInAnalyticsHelper.CheckInState.Missed, xVar);
                    modelBuildTooLateCheckInModel = buildTooLateCheckInModel(checkinDetails);
                } else if (i == 2) {
                    this.checkInAnalyticsHelper.trackCheckInState(checkInStatusResponse, diningItem, CheckInAnalyticsHelper.CheckInState.Reserved, xVar);
                    modelBuildTooLateCheckInModel = buildTooSoonCheckInModel(checkinDetails);
                } else if (i != 3) {
                    if (i != 4) {
                        this.checkInAnalyticsHelper.trackCheckInUnavailableState(this.copyProvider.getCheckInUnavailable(), diningItem, CheckInAnalyticsHelper.CheckInState.Unavailable, xVar);
                        hideCheckInStatus = CheckInState.HideCheckInStatus.INSTANCE;
                        modelBuildTooLateCheckInModel = null;
                    } else {
                        this.checkInAnalyticsHelper.trackCheckInState(checkInStatusResponse, diningItem, CheckInAnalyticsHelper.CheckInState.Ready, xVar);
                        modelBuildTooLateCheckInModel = buildTableReadyCheckInModel(checkinDetails);
                    }
                    if (reservationDetails != null) {
                        status = reservationDetails.getStatus();
                    } else {
                        status = null;
                    }
                    if (status != DineTimeStatus.NotYetArrived && (checkInEventWrapperBuildCheckInEventWrapper = buildCheckInEventWrapper(xVar)) != null) {
                        if (reservationDetails != null || (status2 = reservationDetails.getStatus()) == null) {
                            strName = null;
                        } else {
                            strName = status2.name();
                        }
                        checkInEventWrapperBuildCheckInEventWrapper.setOptionals(new CheckInEventHelper.CheckInOptionals(null, strName, Boolean.valueOf(checkinDetails.getCheckinEnabled()), null, null, null, null, null, null, null, null, null, null, null, 16377, null));
                        this.checkInEventHelper.recordCheckInDetailState(checkInEventWrapperBuildCheckInEventWrapper);
                    }
                    checkInSession = this.checkInSession;
                    if (checkInSession != null) {
                        CheckInAnalyticsHelper.trackCheckInState$default(this.checkInAnalyticsHelper, checkInSession, false, 2, null);
                    }
                    model = modelBuildTooLateCheckInModel;
                } else {
                    this.checkInAnalyticsHelper.trackCheckInState(checkInStatusResponse, diningItem, CheckInAnalyticsHelper.CheckInState.CheckedIn, xVar);
                    modelBuildTooLateCheckInModel = buildWaitingCheckInModel(checkinDetails);
                }
            }
            hideCheckInStatus = null;
            if (reservationDetails != null) {
                status = reservationDetails.getStatus();
            } else {
                status = null;
            }
            if (status != DineTimeStatus.NotYetArrived) {
                if (reservationDetails != null) {
                    strName = null;
                } else {
                    strName = null;
                }
                checkInEventWrapperBuildCheckInEventWrapper.setOptionals(new CheckInEventHelper.CheckInOptionals(null, strName, Boolean.valueOf(checkinDetails.getCheckinEnabled()), null, null, null, null, null, null, null, null, null, null, null, 16377, null));
                this.checkInEventHelper.recordCheckInDetailState(checkInEventWrapperBuildCheckInEventWrapper);
            }
            checkInSession = this.checkInSession;
            if (checkInSession != null) {
                CheckInAnalyticsHelper.trackCheckInState$default(this.checkInAnalyticsHelper, checkInSession, false, 2, null);
            }
            model = modelBuildTooLateCheckInModel;
        }
        return hideCheckInStatus == null ? new CheckInState.UpdateCheckInStatus(model, this.checkInSession, this.checkInStatus) : hideCheckInStatus;
    }

    private final Location updateLocationIfNeeded(Location location) {
        String locationCoordinatesOverride = this.checkInConfiguration.getLocationCoordinatesOverride();
        return (locationCoordinatesOverride == null || locationCoordinatesOverride.length() == 0) ? location : com.disney.wdpro.commons.monitor.l.getLastLocation(this.locationMonitor, this.checkInConfiguration, true);
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractor
    @NotNull
    public m0<CheckInState> getCheckInStateLiveData() {
        return this.checkInStatusStateLiveData;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:107:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:119:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:120:0x0201  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractorImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractorImpl] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [ro.x] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractor
    @Nullable
    public Object getCheckInStatus(@Nullable DiningItem diningItem, @Nullable ro.x xVar, @Nullable CheckInSession checkInSession, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        ro.x xVar2;
        j0 reservationNumber;
        DiningItem diningItemName;
        DiningItem diningItem2;
        String confirmationNumber;
        String facilityId;
        CheckInSession checkInSession2;
        int i;
        DiningItem diningItem3;
        ro.x xVar3;
        ?? r2;
        CheckInStatusResponse checkInStatusResponse;
        CheckInDetails checkinDetails;
        ro.x xVar4;
        ReservationDetails reservationDetails;
        ReservationDetails reservationDetails2;
        DineTimeStatus status;
        String facilityId2;
        j0 j0Var;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object checkInStatus = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        ?? r6 = 1;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    i = anonymousClass2.I$0;
                    DineReservationCheckInInteractorImpl dineReservationCheckInInteractorImpl = (DineReservationCheckInInteractorImpl) anonymousClass2.L$6;
                    facilityId = (String) anonymousClass2.L$5;
                    confirmationNumber = (String) anonymousClass2.L$4;
                    diningItem2 = (DiningItem) anonymousClass2.L$3;
                    checkInSession2 = (CheckInSession) anonymousClass2.L$2;
                    xVar3 = (ro.x) anonymousClass2.L$1;
                    diningItem3 = (DiningItem) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure(checkInStatus);
                        r2 = dineReservationCheckInInteractorImpl;
                    } catch (Exception e) {
                        e = e;
                        r6 = xVar3;
                        diningItemName = diningItem3;
                        reservationNumber = null;
                        facilityId2 = diningItem2.getFacilityId();
                        if (facilityId2 == null) {
                            facilityId2 = "";
                        }
                        String confirmationNumber2 = diningItem2.getConfirmationNumber();
                        recordGetCheckInStatusFailure(facilityId2, confirmationNumber2 != null ? confirmationNumber2 : "", DineCheckInReservationDetailsEventRecorder.ErrorType.FetchCheckInStatus, z.a(e));
                        if (e instanceof j0) {
                            j0Var = (j0) e;
                        } else {
                            j0Var = reservationNumber;
                        }
                        if (j0Var != null) {
                        }
                        if (reservationNumber != null) {
                            this.checkInStatusStateLiveData.postValue(reservationNumber);
                        } else {
                            this.checkInStatusStateLiveData.postValue(CheckInState.HideCheckInStatus.INSTANCE);
                        }
                        return Unit.INSTANCE;
                    }
                } else {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    DiningItem diningItem4 = (DiningItem) anonymousClass2.L$3;
                    xVar4 = (ro.x) anonymousClass2.L$1;
                    diningItemName = (DiningItem) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure(checkInStatus);
                        diningItem2 = diningItem4;
                        reservationNumber = null;
                    } catch (Exception e2) {
                        e = e2;
                        diningItem2 = diningItem4;
                        r6 = xVar4;
                        reservationNumber = null;
                        facilityId2 = diningItem2.getFacilityId();
                        if (facilityId2 == null) {
                            facilityId2 = "";
                        }
                        String confirmationNumber3 = diningItem2.getConfirmationNumber();
                        recordGetCheckInStatusFailure(facilityId2, confirmationNumber3 != null ? confirmationNumber3 : "", DineCheckInReservationDetailsEventRecorder.ErrorType.FetchCheckInStatus, z.a(e));
                        if (e instanceof j0) {
                            j0Var = (j0) e;
                        } else {
                            j0Var = reservationNumber;
                        }
                        reservationNumber = j0Var != null ? loadCheckInErrorState(diningItemName, r6) : loadCheckInErrorState(diningItemName, r6);
                        if (reservationNumber != null) {
                            this.checkInStatusStateLiveData.postValue(reservationNumber);
                        } else {
                            this.checkInStatusStateLiveData.postValue(CheckInState.HideCheckInStatus.INSTANCE);
                        }
                        return Unit.INSTANCE;
                    }
                }
                try {
                    reservationNumber = (CheckInState) checkInStatus;
                } catch (Exception e3) {
                    e = e3;
                    r6 = xVar4;
                    facilityId2 = diningItem2.getFacilityId();
                    if (facilityId2 == null) {
                        facilityId2 = "";
                    }
                    String confirmationNumber4 = diningItem2.getConfirmationNumber();
                    recordGetCheckInStatusFailure(facilityId2, confirmationNumber4 != null ? confirmationNumber4 : "", DineCheckInReservationDetailsEventRecorder.ErrorType.FetchCheckInStatus, z.a(e));
                    if (e instanceof j0) {
                        j0Var = (j0) e;
                    } else {
                        j0Var = reservationNumber;
                    }
                    if (j0Var != null) {
                    }
                }
                if (reservationNumber != null) {
                    this.checkInStatusStateLiveData.postValue(reservationNumber);
                } else {
                    this.checkInStatusStateLiveData.postValue(CheckInState.HideCheckInStatus.INSTANCE);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(checkInStatus);
            if (diningItem != null) {
                if (checkInSession != null) {
                    this.checkInSession.copySession(checkInSession);
                }
                try {
                    recordGetCheckInStatusBegin(diningItem.getFacilityId(), diningItem.getConfirmationNumber());
                    x xVar5 = this.time;
                    Date startDateTime = diningItem.getStartDateTime();
                    Intrinsics.checkNotNullExpressionValue(startDateTime, "getStartDateTime(...)");
                    if (TimeExtKt.isBeforeTimeInMillis(xVar5, startDateTime, x.I(12))) {
                        confirmationNumber = diningItem.getConfirmationNumber();
                        facilityId = diningItem.getFacilityId();
                        CheckInApiManager checkInApiManager = this.checkInApiManager;
                        Intrinsics.checkNotNull(confirmationNumber);
                        anonymousClass2.L$0 = diningItem;
                        xVar2 = xVar;
                        try {
                            anonymousClass2.L$1 = xVar2;
                            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(checkInSession);
                            anonymousClass2.L$3 = diningItem;
                            anonymousClass2.L$4 = confirmationNumber;
                            anonymousClass2.L$5 = facilityId;
                            anonymousClass2.L$6 = this;
                            anonymousClass2.I$0 = 0;
                            anonymousClass2.label = 1;
                            checkInStatus = checkInApiManager.getCheckInStatus(confirmationNumber, diningItem, anonymousClass2);
                            if (checkInStatus != coroutine_suspended) {
                                checkInSession2 = checkInSession;
                                i = 0;
                                diningItem3 = diningItem;
                                xVar3 = xVar2;
                                r2 = this;
                                diningItem2 = diningItem3;
                            }
                            return coroutine_suspended;
                        } catch (Exception e4) {
                            e = e4;
                            reservationNumber = null;
                            diningItemName = diningItem;
                            r6 = xVar2;
                            diningItem2 = diningItemName;
                            facilityId2 = diningItem2.getFacilityId();
                            if (facilityId2 == null) {
                                facilityId2 = "";
                            }
                            String confirmationNumber5 = diningItem2.getConfirmationNumber();
                            recordGetCheckInStatusFailure(facilityId2, confirmationNumber5 != null ? confirmationNumber5 : "", DineCheckInReservationDetailsEventRecorder.ErrorType.FetchCheckInStatus, z.a(e));
                            if (e instanceof j0) {
                                j0Var = (j0) e;
                            } else {
                                j0Var = reservationNumber;
                            }
                            if ((j0Var != null || j0Var.getStatusCode() != 404) && r6 != 0) {
                            }
                            if (reservationNumber != null) {
                                this.checkInStatusStateLiveData.postValue(reservationNumber);
                            } else {
                                this.checkInStatusStateLiveData.postValue(CheckInState.HideCheckInStatus.INSTANCE);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    xVar2 = xVar;
                    reservationNumber = null;
                    try {
                        String facilityId3 = diningItem.getFacilityId();
                        if (facilityId3 == null) {
                            facilityId3 = "";
                        }
                        String confirmationNumber6 = diningItem.getConfirmationNumber();
                        if (confirmationNumber6 == null) {
                            confirmationNumber6 = "";
                        }
                        recordGetCheckInStatusFailure(facilityId3, confirmationNumber6, DineCheckInReservationDetailsEventRecorder.ErrorType.TimeOutOfRange, this.eventRecorderResourceWrapper.getGetStatusCheckInFailureBecauseOfTimeDescription());
                        reservationNumber = CheckInState.HideCheckInStatus.INSTANCE;
                    } catch (Exception e5) {
                        e = e5;
                        diningItemName = diningItem;
                        r6 = xVar2;
                        diningItem2 = diningItemName;
                        facilityId2 = diningItem2.getFacilityId();
                        if (facilityId2 == null) {
                            facilityId2 = "";
                        }
                        String confirmationNumber7 = diningItem2.getConfirmationNumber();
                        recordGetCheckInStatusFailure(facilityId2, confirmationNumber7 != null ? confirmationNumber7 : "", DineCheckInReservationDetailsEventRecorder.ErrorType.FetchCheckInStatus, z.a(e));
                        if (e instanceof j0) {
                            j0Var = (j0) e;
                        } else {
                            j0Var = reservationNumber;
                        }
                        if (j0Var != null) {
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    xVar2 = xVar;
                }
                if (reservationNumber != null) {
                    this.checkInStatusStateLiveData.postValue(reservationNumber);
                } else {
                    this.checkInStatusStateLiveData.postValue(CheckInState.HideCheckInStatus.INSTANCE);
                }
            }
            return Unit.INSTANCE;
            if (checkInStatusResponse != null && (checkinDetails = checkInStatusResponse.getCheckinDetails()) != null && checkinDetails.getCheckinEnabled()) {
                Intrinsics.checkNotNull(confirmationNumber);
                Intrinsics.checkNotNull(facilityId);
                String str = facilityId;
                CheckInStatusResponse checkInStatusResponse2 = this.checkInStatus;
                anonymousClass2.L$0 = diningItem3;
                anonymousClass2.L$1 = xVar3;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(checkInSession2);
                anonymousClass2.L$3 = diningItem2;
                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(confirmationNumber);
                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(str);
                reservationNumber = null;
                try {
                    anonymousClass2.L$6 = null;
                    anonymousClass2.I$0 = i;
                    anonymousClass2.label = 2;
                    ro.x xVar6 = xVar3;
                    diningItemName = diningItem3;
                    checkInStatus = loadCheckInDetails(confirmationNumber, str, checkInStatusResponse2, diningItemName, xVar6, anonymousClass2);
                    if (checkInStatus != coroutine_suspended) {
                        xVar4 = xVar6;
                        reservationNumber = (CheckInState) checkInStatus;
                    }
                    return coroutine_suspended;
                } catch (Exception e7) {
                    e = e7;
                    r6 = xVar3;
                    diningItemName = diningItem3;
                    facilityId2 = diningItem2.getFacilityId();
                    if (facilityId2 == null) {
                        facilityId2 = "";
                    }
                    String confirmationNumber8 = diningItem2.getConfirmationNumber();
                    recordGetCheckInStatusFailure(facilityId2, confirmationNumber8 != null ? confirmationNumber8 : "", DineCheckInReservationDetailsEventRecorder.ErrorType.FetchCheckInStatus, z.a(e));
                    if (e instanceof j0) {
                        j0Var = (j0) e;
                    } else {
                        j0Var = reservationNumber;
                    }
                    if (j0Var != null) {
                    }
                    if (reservationNumber != null) {
                        this.checkInStatusStateLiveData.postValue(reservationNumber);
                    } else {
                        this.checkInStatusStateLiveData.postValue(CheckInState.HideCheckInStatus.INSTANCE);
                    }
                    return Unit.INSTANCE;
                }
            }
            ro.x xVar7 = xVar3;
            DiningItem diningItem5 = diningItem3;
            reservationNumber = null;
            String facilityId4 = diningItem2.getFacilityId();
            if (facilityId4 == null) {
                facilityId4 = "";
            }
            String confirmationNumber9 = diningItem2.getConfirmationNumber();
            if (confirmationNumber9 == null) {
                confirmationNumber9 = "";
            }
            recordGetCheckInStatusFailure(facilityId4, confirmationNumber9, DineCheckInReservationDetailsEventRecorder.ErrorType.CheckInDisabled, this.eventRecorderResourceWrapper.getGetStatusCheckInFailureBecauseOfFeatureDisabled());
            if (xVar7 != null) {
                reservationNumber = updateCheckInStatus(this.checkInStatus, diningItem5, xVar7);
            }
        } catch (Exception e8) {
            e = e8;
        }
        r2.checkInStatus = (CheckInStatusResponse) checkInStatus;
        String facilityId5 = diningItem2.getFacilityId();
        String confirmationNumber10 = diningItem2.getConfirmationNumber();
        CheckInStatusResponse checkInStatusResponse3 = this.checkInStatus;
        diningItemName = (checkInStatusResponse3 == null || (reservationDetails2 = checkInStatusResponse3.getReservationDetails()) == null || (status = reservationDetails2.getStatus()) == null) ? null : status.name();
        CheckInStatusResponse checkInStatusResponse4 = this.checkInStatus;
        reservationNumber = (checkInStatusResponse4 == null || (reservationDetails = checkInStatusResponse4.getReservationDetails()) == null) ? null : reservationDetails.getReservationNumber();
        recordGetCheckInStatusSuccess(facilityId5, confirmationNumber10, diningItemName, reservationNumber);
        checkInStatusResponse = this.checkInStatus;
        if (reservationNumber != null) {
            this.checkInStatusStateLiveData.postValue(reservationNumber);
        } else {
            this.checkInStatusStateLiveData.postValue(CheckInState.HideCheckInStatus.INSTANCE);
        }
        return Unit.INSTANCE;
    }

    @NotNull
    public final r0<CheckInState> getCheckInStatusStateLiveData$dinecheckin_release() {
        return this.checkInStatusStateLiveData;
    }

    @Override // com.disney.wdpro.dinecheckin.checkin.interactor.DineReservationCheckInInteractor
    public void processLocationPermission(boolean permissionGranted, @Nullable DiningItem diningItem, @NotNull ro.x finderItem, @Nullable Location currentLocation) {
        DineReservationCheckInInteractorImpl dineReservationCheckInInteractorImpl;
        DineReservationCheckInInteractorImpl dineReservationCheckInInteractorImpl2;
        CheckInState checkInStateShowCheckInReservation;
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        CheckInState locationPermissionPrompt = null;
        recordStartCheckInBegin(diningItem != null ? diningItem.getFacilityId() : null, diningItem != null ? diningItem.getConfirmationNumber() : null);
        Location locationUpdateLocationIfNeeded = updateLocationIfNeeded(currentLocation);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CheckInSession checkInSession = this.checkInSession;
        if (checkInSession != null) {
            DynamicContent dynamicContent = checkInSession.getLocationSettingsResponse().getDynamicContent();
            if (permissionGranted) {
                CheckInStatusResponse checkInStatusResponse = this.checkInStatus;
                if (checkInStatusResponse != null) {
                    CheckInSettings checkinSettings = checkInSession.getLocationSettingsResponse().getCheckinSettings();
                    int distanceInMeters = checkInStatusResponse.getCheckinDetails().getDistanceInMeters();
                    if (checkinSettings.getAreQuestionnaireComponentsEmpty()) {
                        dineReservationCheckInInteractorImpl = this;
                        checkInStateShowCheckInReservation = dineReservationCheckInInteractorImpl.showCheckInSettingsComponentsEmptyError(diningItem, dynamicContent, checkInSession, locationUpdateLocationIfNeeded, finderItem);
                    } else {
                        dineReservationCheckInInteractorImpl = this;
                        checkInStateShowCheckInReservation = GeneralExtKt.isWithinAllowedDistance(checkinSettings, finderItem, locationUpdateLocationIfNeeded, distanceInMeters) ? dineReservationCheckInInteractorImpl.showCheckInReservation(diningItem, checkInStatusResponse, checkInSession, locationUpdateLocationIfNeeded, finderItem) : dineReservationCheckInInteractorImpl.showLocationServicesError(diningItem, dynamicContent, checkInSession, locationUpdateLocationIfNeeded, finderItem);
                    }
                    locationPermissionPrompt = checkInStateShowCheckInReservation;
                } else {
                    dineReservationCheckInInteractorImpl = this;
                }
            } else {
                dineReservationCheckInInteractorImpl = this;
                if (diningItem == null) {
                    dineReservationCheckInInteractorImpl2 = dineReservationCheckInInteractorImpl;
                    recordStartCheckInFailure$default(dineReservationCheckInInteractorImpl2, null, null, null, DineCheckInReservationDetailsEventRecorder.ErrorType.DinningItemNull, 7, null);
                } else if (dynamicContent == null) {
                    dineReservationCheckInInteractorImpl2 = dineReservationCheckInInteractorImpl;
                    recordStartCheckInFailure$default(dineReservationCheckInInteractorImpl2, null, null, null, DineCheckInReservationDetailsEventRecorder.ErrorType.DynamicContentNull, 7, null);
                } else {
                    dineReservationCheckInInteractorImpl.recordStartCheckInFailure(diningItem.getFacilityId(), diningItem.getConfirmationNumber(), dynamicContent.getLocationServicesTurnedOffText(), DineCheckInReservationDetailsEventRecorder.ErrorType.LocationPermission);
                    locationPermissionPrompt = new CheckInState.LocationPermissionPrompt(diningItem, dynamicContent.getLocationServicesTurnedOffTitle(), dynamicContent.getLocationServicesTurnedOffText(), dynamicContent.getLocationServicesTurnedOffSectionTitle());
                }
                dineReservationCheckInInteractorImpl = dineReservationCheckInInteractorImpl2;
            }
            objectRef.element = locationPermissionPrompt;
        } else {
            dineReservationCheckInInteractorImpl = this;
        }
        dineReservationCheckInInteractorImpl.checkInStatusStateLiveData.postValue(objectRef.element);
    }
}
