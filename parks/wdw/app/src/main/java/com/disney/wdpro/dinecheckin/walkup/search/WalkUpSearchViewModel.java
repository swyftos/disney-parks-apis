package com.disney.wdpro.dinecheckin.walkup.search;

import android.location.Location;
import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.monitor.DestinationCodeExtKt;
import com.disney.wdpro.commons.monitor.GeneralExtKt;
import com.disney.wdpro.commons.monitor.LocationSettingsResponseExtKt;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.WalkUpStatus;
import com.disney.wdpro.dinecheckin.analytics.managers.MakeAReservationScreenAnalyticsManager;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.dine.adapter.da.PreciseLocationServiceDA;
import com.disney.wdpro.dinecheckin.dine.adapter.model.LandingMessageRecyclerModel;
import com.disney.wdpro.dinecheckin.dine.adapter.model.PreciseLocationServicesRecyclerModel;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.LoaderMessageDA;
import com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA;
import com.disney.wdpro.dinecheckin.walkup.search.model.WalkUpSearchState;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.disney.wdpro.facilityui.event.i;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.service.business.DestinationCode;
import gp.x;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B[\b\u0007\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ)\u0010!\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020 H\u0002¢\u0006\u0004\b%\u0010$J\u000f\u0010&\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010$J+\u0010-\u001a\u00020,2\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0'2\u0006\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b-\u0010.J/\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0'0/2\f\u00100\u001a\b\u0012\u0004\u0012\u00020(0/H\u0002¢\u0006\u0004\b1\u00102J/\u00104\u001a\b\u0012\u0004\u0012\u00020,0/2\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0'0/H\u0002¢\u0006\u0004\b4\u00102J/\u00106\u001a\b\u0012\u0004\u0012\u00020,0/2\u0018\u00105\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0'0/H\u0002¢\u0006\u0004\b6\u00102J\u000f\u00107\u001a\u00020 H\u0002¢\u0006\u0004\b7\u0010$J\u0015\u0010<\u001a\b\u0012\u0004\u0012\u00020908H\u0000¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020 H\u0016¢\u0006\u0004\b=\u0010$J\u0019\u0010B\u001a\u00020 2\b\u0010?\u001a\u0004\u0018\u00010>H\u0001¢\u0006\u0004\b@\u0010AJ\u001d\u0010D\u001a\u00020 2\u000e\b\u0002\u0010C\u001a\b\u0012\u0004\u0012\u00020,0/¢\u0006\u0004\bD\u0010EJ'\u0010F\u001a\u00020 2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\bF\u0010\"J\u000f\u0010H\u001a\u00020 H\u0000¢\u0006\u0004\bG\u0010$J\r\u0010I\u001a\u00020 ¢\u0006\u0004\bI\u0010$J\r\u0010J\u001a\u00020 ¢\u0006\u0004\bJ\u0010$J\r\u0010K\u001a\u00020 ¢\u0006\u0004\bK\u0010$J\u001d\u0010N\u001a\u00020 2\u0006\u0010L\u001a\u00020\u001b2\u0006\u0010M\u001a\u00020\u001b¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020 H\u0016¢\u0006\u0004\bP\u0010$J\u000f\u0010Q\u001a\u00020 H\u0016¢\u0006\u0004\bQ\u0010$J\u0017\u0010S\u001a\u00020 2\u0006\u0010R\u001a\u00020,H\u0016¢\u0006\u0004\bS\u0010TJ\u001f\u0010W\u001a\u00020 2\u0006\u0010R\u001a\u00020,2\u0006\u0010V\u001a\u00020UH\u0016¢\u0006\u0004\bW\u0010XJ\r\u0010Y\u001a\u00020 ¢\u0006\u0004\bY\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010ZR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010[R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\\R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010]R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010^R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010_R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010`R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010aR\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010bR\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010cR \u0010e\u001a\b\u0012\u0004\u0012\u0002090d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\b:\u0010gR\u001a\u0010i\u001a\b\u0012\u0004\u0012\u00020\u001e0h8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\"\u0010l\u001a\u0010\u0012\f\u0012\n k*\u0004\u0018\u00010>0>088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010o\u001a\b\u0012\u0004\u0012\u00020>0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010qR\u0018\u0010s\u001a\u0004\u0018\u00010r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR$\u0010u\u001a\u0004\u0018\u00010>8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010AR(\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020)0'0z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010{R \u0010~\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020}0/0|8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u001f\u0010\u0081\u0001\u001a\u000b\u0012\u0007\u0012\u0005\u0018\u00010\u0080\u00010|8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR\u001e\u0010\u0082\u0001\u001a\b\u0012\u0004\u0012\u00020,0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010{R\u0019\u0010\u0083\u0001\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0017\u0010\u001d\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u001d\u0010\u0084\u0001R)\u0010\u0085\u0001\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0085\u0001\u0010\u0084\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001¨\u0006\u008a\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/PreciseLocationServiceDA$ActionListener;", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$ActionListener;", "Lcom/disney/wdpro/facilityui/manager/p;", "syncFacilityManager", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "diningReservationWalkUpManager", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/dinecheckin/analytics/managers/MakeAReservationScreenAnalyticsManager;", "makeAReservationScreenAnalyticsManager", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "dineCheckInConfiguration", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "dispatcherProvider", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "geolocationEventRecorder", "<init>", "(Lcom/disney/wdpro/facilityui/manager/p;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/dinecheckin/analytics/managers/MakeAReservationScreenAnalyticsManager;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;)V", "", "isPreciseLocationPermissionGranted", "isCourseLocationPermissionGranted", "", "partySize", "", "performPostAuthentication", "(ZZLjava/lang/Integer;)V", "loadingResultsState", "()V", "walkUpListUnavailableState", "listFacilities", "Lkotlin/Pair;", "Lgp/x;", "", "result", "isWithinAllowedDistance", "Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "mapResultModel", "(Lkotlin/Pair;Z)Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;", "", "finderItemList", "mapResultList", "(Ljava/util/List;)Ljava/util/List;", "resultList", "mapResultsNearMe", "searchResultList", "mapResultsOtherLocations", "recordPermissionEnabledEvent", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dinecheckin/walkup/search/model/WalkUpSearchState;", "getStateLiveData$dinecheckin_release", "()Landroidx/lifecycle/m0;", "getStateLiveData", "onCleared", "Lcom/disney/wdpro/facilityui/event/i;", "event", "handleWaitTimesEvent$dinecheckin_release", "(Lcom/disney/wdpro/facilityui/event/i;)V", "handleWaitTimesEvent", "restaurantsSearchResultDAModels", "trackActionSelectTime", "(Ljava/util/List;)V", "startFlow", "locationServicesState$dinecheckin_release", "locationServicesState", "availabilitySuccessState", "searchForWalkUpList", "loadResults", "fineLocationpermissionGranted", "coursePermissionGranted", "onPermissionGranted", "(ZZ)V", "requestPermission", "openAppSettings", "item", "onResultCardSelected", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;)V", "", "ctaButton", "onJoinWalkUpListSelected", "(Lcom/disney/wdpro/dinecheckin/walkup/search/adapter/WalkUpSearchResultDA$Model;Ljava/lang/String;)V", "recordPermissionDisabledEvent", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/dinecheckin/analytics/managers/MakeAReservationScreenAnalyticsManager;", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "stateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Landroidx/lifecycle/r0;", "fetchWaitTimesRequest", "Landroidx/lifecycle/r0;", "kotlin.jvm.PlatformType", "fetchWaitTimesLiveData", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/s0;", "waitTimesObserver", "Landroidx/lifecycle/s0;", "Ljava/lang/Integer;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "locationSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/i;", "getWaitTimesEvent$dinecheckin_release", "()Lcom/disney/wdpro/facilityui/event/i;", "setWaitTimesEvent$dinecheckin_release", "", "Ljava/util/List;", "Lkotlin/Lazy;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "lookUpFacilities", "Lkotlin/Lazy;", "Landroid/location/Location;", "currentLocation", "nearbySelectableResults", "isLocationPermissionGranted", "Z", "waitTimesSnapshotLocked", "getWaitTimesSnapshotLocked$dinecheckin_release", "()Z", "setWaitTimesSnapshotLocked$dinecheckin_release", "(Z)V", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpSearchViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpSearchViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchViewModel\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,353:1\n1491#2:354\n1516#2,3:355\n1519#2,3:365\n1056#2:368\n1056#2:369\n1563#2:370\n1634#2,3:371\n1563#2:374\n1634#2,3:375\n774#2:378\n865#2,2:379\n1056#2:381\n774#2:382\n865#2,2:383\n1056#2:385\n1563#2:386\n1634#2,3:387\n382#3,7:358\n*S KotlinDebug\n*F\n+ 1 WalkUpSearchViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/search/WalkUpSearchViewModel\n*L\n171#1:354\n171#1:355,3\n171#1:365,3\n179#1:368\n180#1:369\n279#1:370\n279#1:371,3\n289#1:374\n289#1:375,3\n291#1:378\n291#1:379,2\n292#1:381\n294#1:382\n294#1:383,2\n295#1:385\n301#1:386\n301#1:387,3\n171#1:358,7\n*E\n"})
public final class WalkUpSearchViewModel extends r1 implements d0, PreciseLocationServiceDA.ActionListener, WalkUpSearchResultDA.ActionListener {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final Lazy<Location> currentLocation;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final DineCheckInConfiguration dineCheckInConfiguration;

    @NotNull
    private final DiningReservationWalkUpManager diningReservationWalkUpManager;

    @NotNull
    private final DispatcherProvider dispatcherProvider;

    @NotNull
    private final m0<i> fetchWaitTimesLiveData;

    @NotNull
    private final r0<Integer> fetchWaitTimesRequest;

    @NotNull
    private final DineCheckInGeolocationEventRecorder geolocationEventRecorder;
    private boolean isCourseLocationPermissionGranted;
    private boolean isLocationPermissionGranted;

    @NotNull
    private final l locationMonitor;

    @Nullable
    private LocationSettingsResponse locationSettings;

    @NotNull
    private final Lazy<List<Facility.FacilityDataType>> lookUpFacilities;

    @NotNull
    private final MakeAReservationScreenAnalyticsManager makeAReservationScreenAnalyticsManager;

    @NotNull
    private List<WalkUpSearchResultDA.Model> nearbySelectableResults;

    @Nullable
    private Integer partySize;

    @NotNull
    private List<Pair<x, Float>> resultList;

    @NotNull
    private final SingleLiveEventMediator<WalkUpSearchState> stateLiveData;

    @NotNull
    private final p syncFacilityManager;

    @Nullable
    private i waitTimesEvent;

    @NotNull
    private final s0<i> waitTimesObserver;
    private boolean waitTimesSnapshotLocked;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchViewModel$loadResults$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchViewModel$loadResults$1", f = "WalkUpSearchViewModel.kt", i = {}, l = {207}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WalkUpSearchViewModel.this.new AnonymousClass1(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0057 A[Catch: all -> 0x005d, TryCatch #2 {all -> 0x005d, blocks: (B:19:0x003b, B:21:0x0057, B:24:0x0060, B:15:0x0032), top: B:35:0x0032 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0060 A[Catch: all -> 0x005d, TRY_LEAVE, TryCatch #2 {all -> 0x005d, blocks: (B:19:0x003b, B:21:0x0057, B:24:0x0060, B:15:0x0032), top: B:35:0x0032 }] */
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            Throwable th;
            WalkUpSearchViewModel walkUpSearchViewModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    WalkUpSearchViewModel walkUpSearchViewModel2 = WalkUpSearchViewModel.this;
                    DiningReservationWalkUpManager diningReservationWalkUpManager = walkUpSearchViewModel2.diningReservationWalkUpManager;
                    this.L$0 = walkUpSearchViewModel2;
                    this.label = 1;
                    anonymousClass1 = this;
                    try {
                        Object locationSettings$default = DiningReservationWalkUpManager.getLocationSettings$default(diningReservationWalkUpManager, null, false, anonymousClass1, 2, null);
                        if (locationSettings$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        walkUpSearchViewModel = walkUpSearchViewModel2;
                        obj = locationSettings$default;
                        walkUpSearchViewModel.locationSettings = (LocationSettingsResponse) obj;
                        WalkUpSearchViewModel.this.copyProvider.setLocationSettings(WalkUpSearchViewModel.this.locationSettings);
                        if (WalkUpSearchViewModel.this.isLocationPermissionGranted) {
                            WalkUpSearchViewModel.this.listFacilities();
                        } else {
                            WalkUpSearchViewModel.this.locationServicesState$dinecheckin_release();
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        th.getMessage();
                        WalkUpSearchViewModel.this.walkUpListUnavailableState();
                    }
                } catch (Throwable th3) {
                    th = th3;
                    anonymousClass1 = this;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                walkUpSearchViewModel = (WalkUpSearchViewModel) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    anonymousClass1 = this;
                    walkUpSearchViewModel.locationSettings = (LocationSettingsResponse) obj;
                    WalkUpSearchViewModel.this.copyProvider.setLocationSettings(WalkUpSearchViewModel.this.locationSettings);
                    if (WalkUpSearchViewModel.this.isLocationPermissionGranted) {
                        WalkUpSearchViewModel.this.listFacilities();
                    } else {
                        WalkUpSearchViewModel.this.locationServicesState$dinecheckin_release();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    anonymousClass1 = this;
                    th.getMessage();
                    WalkUpSearchViewModel.this.walkUpListUnavailableState();
                }
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public WalkUpSearchViewModel(@Named(CheckInConstantsKt.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull p pVar, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull DiningReservationWalkUpManager diningReservationWalkUpManager, @NotNull l lVar, @NotNull DestinationCode destinationCode, @NotNull MakeAReservationScreenAnalyticsManager makeAReservationScreenAnalyticsManager, @NotNull DineCheckInConfiguration dineCheckInConfiguration, @NotNull DispatcherProvider dispatcherProvider, @NotNull AuthenticationManager authenticationManager, @NotNull DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder) {
        Intrinsics.checkNotNullParameter(pVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(diningReservationWalkUpManager, "diningReservationWalkUpManager");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(makeAReservationScreenAnalyticsManager, "makeAReservationScreenAnalyticsManager");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "dineCheckInConfiguration");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        Intrinsics.checkNotNullParameter(dineCheckInGeolocationEventRecorder, "geolocationEventRecorder");
        this.syncFacilityManager = pVar;
        this.copyProvider = dineCheckInCopyProvider;
        this.diningReservationWalkUpManager = diningReservationWalkUpManager;
        this.locationMonitor = lVar;
        this.destinationCode = destinationCode;
        this.makeAReservationScreenAnalyticsManager = makeAReservationScreenAnalyticsManager;
        this.dineCheckInConfiguration = dineCheckInConfiguration;
        this.dispatcherProvider = dispatcherProvider;
        this.authenticationManager = authenticationManager;
        this.geolocationEventRecorder = dineCheckInGeolocationEventRecorder;
        this.stateLiveData = new SingleLiveEventMediator<>();
        r0<Integer> r0Var = new r0<>();
        this.fetchWaitTimesRequest = r0Var;
        m0<i> m0VarI = q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.dinecheckin.walkup.search.b
            public final Object invoke(Object obj) {
                return WalkUpSearchViewModel.fetchWaitTimesLiveData$lambda$0(this.a, (Integer) obj);
            }
        });
        this.fetchWaitTimesLiveData = m0VarI;
        WalkUpSearchViewModel$waitTimesObserver$1 walkUpSearchViewModel$waitTimesObserver$1 = new WalkUpSearchViewModel$waitTimesObserver$1(this);
        this.waitTimesObserver = walkUpSearchViewModel$waitTimesObserver$1;
        this.resultList = new ArrayList();
        this.lookUpFacilities = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.search.c
            public final Object invoke() {
                return WalkUpSearchViewModel.lookUpFacilities$lambda$0();
            }
        });
        this.currentLocation = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.search.d
            public final Object invoke() {
                return WalkUpSearchViewModel.currentLocation$lambda$0(this.a);
            }
        });
        this.nearbySelectableResults = CollectionsKt.emptyList();
        m0VarI.observeForever(walkUpSearchViewModel$waitTimesObserver$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Location currentLocation$lambda$0(WalkUpSearchViewModel walkUpSearchViewModel) {
        return com.disney.wdpro.commons.monitor.l.getLastLocation(walkUpSearchViewModel.locationMonitor, walkUpSearchViewModel.dineCheckInConfiguration, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 fetchWaitTimesLiveData$lambda$0(WalkUpSearchViewModel walkUpSearchViewModel, Integer num) {
        return walkUpSearchViewModel.syncFacilityManager.l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void listFacilities() {
        p.c cVarR = this.syncFacilityManager.r((List) this.lookUpFacilities.getValue(), new String[]{DestinationCodeExtKt.getWalkUpFacet(this.destinationCode)});
        if (!cVarR.isSuccess()) {
            walkUpListUnavailableState();
            return;
        }
        List<? extends x> list = (List) cVarR.getPayload();
        if (list != null && list.isEmpty()) {
            walkUpListUnavailableState();
            return;
        }
        if (this.waitTimesEvent == null) {
            walkUpListUnavailableState();
            return;
        }
        if (list == null) {
            walkUpListUnavailableState();
            return;
        }
        List<Pair<x, Float>> listMapResultList = mapResultList(list);
        Intrinsics.checkNotNull(listMapResultList, "null cannot be cast to non-null type kotlin.collections.MutableList<kotlin.Pair<com.disney.wdpro.facilityui.model.FinderItem, kotlin.Float>>");
        this.resultList = TypeIntrinsics.asMutableList(listMapResultList);
        availabilitySuccessState();
    }

    private final void loadingResultsState() {
        this.stateLiveData.setValue(new WalkUpSearchState.LoadingResults(new LoaderMessageDA.Model(this.copyProvider.getWalkUpListLoadingMessage())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List lookUpFacilities$lambda$0() {
        return CollectionsKt.listOf(new Facility.FacilityDataType[]{Facility.FacilityDataType.DINING, Facility.FacilityDataType.DINING_EVENT});
    }

    private final List<Pair<x, Float>> mapResultList(List<? extends x> finderItemList) {
        List<? extends x> list = finderItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (x xVar : list) {
            Coordinates walkUpCoordinates = LocationSettingsResponseExtKt.getWalkUpCoordinates(this.locationSettings, xVar);
            Location location = (Location) this.currentLocation.getValue();
            arrayList.add(new Pair(xVar, Float.valueOf(tq.a.b(walkUpCoordinates, location != null ? tq.a.f(location) : null))));
        }
        return arrayList;
    }

    private final WalkUpSearchResultDA.Model mapResultModel(Pair<? extends x, Float> result, boolean isWithinAllowedDistance) {
        WalkUpStatus walkUpStatus;
        i iVar = this.waitTimesEvent;
        WaitTimeInfo waitTimeInfoI = iVar != null ? iVar.i(((x) result.getFirst()).getId()) : null;
        Integer num = this.partySize;
        WaitTimeStatus waitTimeStatusWaitTimeForPartySize = GeneralExtKt.waitTimeForPartySize(waitTimeInfoI, num != null ? num.intValue() : this.copyProvider.getDefaultPartySize(), this.copyProvider.getMaxWaitTimeInMinutes());
        x xVar = (x) result.getFirst();
        if (waitTimeStatusWaitTimeForPartySize == null || !isWithinAllowedDistance) {
            walkUpStatus = waitTimeStatusWaitTimeForPartySize != null ? WalkUpStatus.OUT_OF_REACH : WalkUpStatus.UNAVAILABLE;
        } else {
            walkUpStatus = WalkUpStatus.AVAILABLE;
        }
        return new WalkUpSearchResultDA.Model(xVar, waitTimeStatusWaitTimeForPartySize, walkUpStatus);
    }

    private final List<WalkUpSearchResultDA.Model> mapResultsNearMe(List<? extends Pair<? extends x, Float>> resultList) {
        List<? extends Pair<? extends x, Float>> list = resultList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mapResultModel((Pair) it.next(), true));
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((WalkUpSearchResultDA.Model) obj).getWaitTimeStatus() != null) {
                arrayList2.add(obj);
            }
        }
        this.nearbySelectableResults = CollectionsKt.sortedWith(arrayList2, new Comparator() { // from class: com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchViewModel$mapResultsNearMe$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                com.google.common.base.p waitMinutes;
                com.google.common.base.p waitMinutes2;
                WaitTimeStatus waitTimeStatus = ((WalkUpSearchResultDA.Model) t).getWaitTimeStatus();
                Integer num = null;
                Integer num2 = (waitTimeStatus == null || (waitMinutes2 = waitTimeStatus.getWaitMinutes()) == null) ? null : (Integer) waitMinutes2.c();
                WaitTimeStatus waitTimeStatus2 = ((WalkUpSearchResultDA.Model) t2).getWaitTimeStatus();
                if (waitTimeStatus2 != null && (waitMinutes = waitTimeStatus2.getWaitMinutes()) != null) {
                    num = (Integer) waitMinutes.c();
                }
                return ComparisonsKt.compareValues(num2, num);
            }
        });
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((WalkUpSearchResultDA.Model) obj2).getWaitTimeStatus() == null) {
                arrayList3.add(obj2);
            }
        }
        return CollectionsKt.plus(this.nearbySelectableResults, CollectionsKt.sortedWith(arrayList3, new Comparator() { // from class: com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchViewModel$mapResultsNearMe$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((WalkUpSearchResultDA.Model) t).getFinderItem().getName(), ((WalkUpSearchResultDA.Model) t2).getFinderItem().getName());
            }
        }));
    }

    private final List<WalkUpSearchResultDA.Model> mapResultsOtherLocations(List<? extends Pair<? extends x, Float>> searchResultList) {
        List<? extends Pair<? extends x, Float>> list = searchResultList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(mapResultModel((Pair) it.next(), false));
        }
        return arrayList;
    }

    private final void performPostAuthentication(boolean isPreciseLocationPermissionGranted, boolean isCourseLocationPermissionGranted, Integer partySize) {
        this.waitTimesSnapshotLocked = false;
        this.isLocationPermissionGranted = isPreciseLocationPermissionGranted;
        this.isCourseLocationPermissionGranted = isCourseLocationPermissionGranted;
        this.partySize = partySize;
        r0<Integer> r0Var = this.fetchWaitTimesRequest;
        Integer num = (Integer) r0Var.getValue();
        r0Var.setValue(Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        loadingResultsState();
    }

    private final void recordPermissionEnabledEvent() {
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.LocationEnabled(null, null, null, 7, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void trackActionSelectTime$default(WalkUpSearchViewModel walkUpSearchViewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        walkUpSearchViewModel.trackActionSelectTime(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void walkUpListUnavailableState() {
        this.stateLiveData.postValue(new WalkUpSearchState.WalkUpListUnavailable(new LandingMessageRecyclerModel(this.copyProvider.getWalkUpListUnavailableTitle(), this.copyProvider.getWalkUpListUnavailableMessage(), true)));
        trackActionSelectTime$default(this, null, 1, null);
    }

    public final void availabilitySuccessState() {
        List<Pair<x, Float>> list = this.resultList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Pair pair = (Pair) obj;
            Location location = (Location) this.currentLocation.getValue();
            boolean z = false;
            if (location != null && tq.a.e(LocationSettingsResponseExtKt.getWalkUpCoordinates(this.locationSettings, (x) pair.getFirst()), tq.a.f(location), Integer.valueOf(this.copyProvider.getMaxDistanceInMeters()))) {
                z = true;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            Object arrayList = linkedHashMap.get(boolValueOf);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(boolValueOf, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        Boolean bool = Boolean.TRUE;
        List list2 = (List) linkedHashMap.get(bool);
        List<? extends Pair<? extends x, Float>> listSortedWith = list2 != null ? CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchViewModel$availabilitySuccessState$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues((Float) ((Pair) t).getSecond(), (Float) ((Pair) t2).getSecond());
            }
        }) : null;
        List list3 = (List) linkedHashMap.get(bool);
        List<? extends Pair<? extends x, Float>> listSortedWith2 = list3 != null ? CollectionsKt.sortedWith(list3, new Comparator() { // from class: com.disney.wdpro.dinecheckin.walkup.search.WalkUpSearchViewModel$availabilitySuccessState$$inlined$sortedBy$2
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((x) ((Pair) t).getFirst()).getName(), ((x) ((Pair) t2).getFirst()).getName());
            }
        }) : null;
        SingleLiveEventMediator<WalkUpSearchState> singleLiveEventMediator = this.stateLiveData;
        String resultTitleWalkUpList = this.copyProvider.getResultTitleWalkUpList();
        String nearMeLocationsSectionHeader = this.copyProvider.getNearMeLocationsSectionHeader();
        String otherLocationsSectionHeader = this.copyProvider.getOtherLocationsSectionHeader();
        if (listSortedWith == null) {
            listSortedWith = CollectionsKt.emptyList();
        }
        List<WalkUpSearchResultDA.Model> listMapResultsNearMe = mapResultsNearMe(listSortedWith);
        if (listSortedWith2 == null) {
            listSortedWith2 = CollectionsKt.emptyList();
        }
        singleLiveEventMediator.postValue(new WalkUpSearchState.AvailabilitySuccess(resultTitleWalkUpList, nearMeLocationsSectionHeader, otherLocationsSectionHeader, listMapResultsNearMe, mapResultsOtherLocations(listSortedWith2), this.copyProvider.getNoNearRestaurants(), this.copyProvider.getNoOtherRestaurants(), this.copyProvider.getWalkUpListFooterDisclaimer()));
    }

    @NotNull
    /* JADX INFO: renamed from: getStateLiveData$dinecheckin_release, reason: collision with other method in class */
    public final SingleLiveEventMediator<WalkUpSearchState> m203getStateLiveData$dinecheckin_release() {
        return this.stateLiveData;
    }

    @Nullable
    /* JADX INFO: renamed from: getWaitTimesEvent$dinecheckin_release, reason: from getter */
    public final i getWaitTimesEvent() {
        return this.waitTimesEvent;
    }

    /* JADX INFO: renamed from: getWaitTimesSnapshotLocked$dinecheckin_release, reason: from getter */
    public final boolean getWaitTimesSnapshotLocked() {
        return this.waitTimesSnapshotLocked;
    }

    public final void handleWaitTimesEvent$dinecheckin_release(@Nullable i event) {
        if (this.waitTimesSnapshotLocked) {
            return;
        }
        if (event == null || !event.p()) {
            if (event != null) {
                walkUpListUnavailableState();
            }
        } else {
            this.waitTimesEvent = event;
            this.waitTimesSnapshotLocked = true;
            searchForWalkUpList();
        }
    }

    public final void loadResults() {
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    public final void locationServicesState$dinecheckin_release() {
        this.stateLiveData.postValue(new WalkUpSearchState.PreciseLocationServices(new PreciseLocationServicesRecyclerModel(this.copyProvider.getLocationServicesDisabledTitle(), this.copyProvider.getLocationServicesDisabledSubtitle(), this.copyProvider.getPreciseLocationRequiredTitle(), this.copyProvider.getPreciseLocationRequiredSubTitle(), this.isLocationPermissionGranted, this.isCourseLocationPermissionGranted, true, false, 128, null)));
        trackActionSelectTime$default(this, null, 1, null);
    }

    public void onCleared() {
        this.fetchWaitTimesLiveData.removeObserver(this.waitTimesObserver);
        super.onCleared();
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA.ActionListener
    public void onJoinWalkUpListSelected(@NotNull WalkUpSearchResultDA.Model item, @NotNull String ctaButton) {
        com.google.common.base.p waitMinutes;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(ctaButton, "ctaButton");
        Integer num = this.partySize;
        if (num != null) {
            int iIntValue = num.intValue();
            MakeAReservationScreenAnalyticsManager makeAReservationScreenAnalyticsManager = this.makeAReservationScreenAnalyticsManager;
            String headerSection = item.getHeaderSection();
            x finderItem = item.getFinderItem();
            WaitTimeStatus waitTimeStatus = item.getWaitTimeStatus();
            makeAReservationScreenAnalyticsManager.trackModuleClickActionWalkUpListItem(headerSection, iIntValue, finderItem, (waitTimeStatus == null || (waitMinutes = waitTimeStatus.getWaitMinutes()) == null) ? null : (Integer) waitMinutes.c(), ctaButton);
        }
        this.stateLiveData.setValue(new WalkUpSearchState.JoinWalkUpListSelected(item));
    }

    public final void onPermissionGranted(boolean fineLocationpermissionGranted, boolean coursePermissionGranted) {
        recordPermissionEnabledEvent();
        this.isLocationPermissionGranted = fineLocationpermissionGranted;
        this.isCourseLocationPermissionGranted = coursePermissionGranted;
        loadingResultsState();
        searchForWalkUpList();
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.search.adapter.WalkUpSearchResultDA.ActionListener
    public void onResultCardSelected(@NotNull WalkUpSearchResultDA.Model item) {
        com.google.common.base.p waitMinutes;
        Intrinsics.checkNotNullParameter(item, "item");
        Integer num = this.partySize;
        if (num != null) {
            int iIntValue = num.intValue();
            MakeAReservationScreenAnalyticsManager makeAReservationScreenAnalyticsManager = this.makeAReservationScreenAnalyticsManager;
            String headerSection = item.getHeaderSection();
            x finderItem = item.getFinderItem();
            WaitTimeStatus waitTimeStatus = item.getWaitTimeStatus();
            MakeAReservationScreenAnalyticsManager.trackModuleClickActionWalkUpListItem$default(makeAReservationScreenAnalyticsManager, headerSection, iIntValue, finderItem, (waitTimeStatus == null || (waitMinutes = waitTimeStatus.getWaitMinutes()) == null) ? null : (Integer) waitMinutes.c(), null, 16, null);
        }
        this.stateLiveData.setValue(new WalkUpSearchState.ResultCardSelected(item));
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.PreciseLocationServiceDA.ActionListener
    public void openAppSettings() {
        this.stateLiveData.setValue(WalkUpSearchState.OpenAppSettings.INSTANCE);
    }

    public final void recordPermissionDisabledEvent() {
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.LocationDisabled(null, null, null, 7, null));
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.PreciseLocationServiceDA.ActionListener
    public void requestPermission() {
        this.stateLiveData.setValue(WalkUpSearchState.RequestLocationPermission.INSTANCE);
    }

    public final void searchForWalkUpList() {
        if (this.authenticationManager.isUserAuthenticated()) {
            loadResults();
        } else {
            this.stateLiveData.setValue(new WalkUpSearchState.NavigateToLogin(this.isLocationPermissionGranted, this.isCourseLocationPermissionGranted, this.partySize));
        }
    }

    public final void setWaitTimesEvent$dinecheckin_release(@Nullable i iVar) {
        this.waitTimesEvent = iVar;
    }

    public final void setWaitTimesSnapshotLocked$dinecheckin_release(boolean z) {
        this.waitTimesSnapshotLocked = z;
    }

    public final void startFlow(boolean isPreciseLocationPermissionGranted, boolean isCourseLocationPermissionGranted, @Nullable Integer partySize) {
        performPostAuthentication(isPreciseLocationPermissionGranted, isCourseLocationPermissionGranted, partySize);
    }

    public final void trackActionSelectTime(@NotNull List<WalkUpSearchResultDA.Model> restaurantsSearchResultDAModels) {
        Intrinsics.checkNotNullParameter(restaurantsSearchResultDAModels, "restaurantsSearchResultDAModels");
        Integer num = this.partySize;
        if (num != null) {
            this.makeAReservationScreenAnalyticsManager.trackState(num.intValue(), restaurantsSearchResultDAModels);
        }
    }

    @NotNull
    public final m0<WalkUpSearchState> getStateLiveData$dinecheckin_release() {
        return this.stateLiveData;
    }
}
