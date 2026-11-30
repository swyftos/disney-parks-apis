package com.disney.wdpro.dinecheckin.walkup.list;

import android.location.Location;
import androidx.lifecycle.m0;
import androidx.lifecycle.q1;
import androidx.lifecycle.r0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s0;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.config.LiveConfigurations;
import com.disney.wdpro.commons.monitor.DestinationCodeExtKt;
import com.disney.wdpro.commons.monitor.FinderExtKt;
import com.disney.wdpro.commons.monitor.GeneralExtKt;
import com.disney.wdpro.commons.monitor.LiveDataExtKt;
import com.disney.wdpro.commons.monitor.LocationSettingsResponseExtKt;
import com.disney.wdpro.commons.monitor.ViewExtKt;
import com.disney.wdpro.commons.monitor.l;
import com.disney.wdpro.dinecheckin.AdapterConstants;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.DineCheckInConfiguration;
import com.disney.wdpro.dinecheckin.WalkUpStatus;
import com.disney.wdpro.dinecheckin.analytics.WalkUpAnalyticsHelper;
import com.disney.wdpro.dinecheckin.analytics.managers.WalkUpListScreenAnalyticsManager;
import com.disney.wdpro.dinecheckin.checkin.adapter.CheckInTextViewBinder;
import com.disney.wdpro.dinecheckin.common.DefaultDispatcherProvider;
import com.disney.wdpro.dinecheckin.common.DispatcherProvider;
import com.disney.wdpro.dinecheckin.common.copy.DineCheckInCopyProvider;
import com.disney.wdpro.dinecheckin.common.use_cases.GetWalkUpWaitTimeTextUseCase;
import com.disney.wdpro.dinecheckin.dine.SingleLiveEventMediator;
import com.disney.wdpro.dinecheckin.dine.adapter.da.EmptyViewBinder;
import com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA;
import com.disney.wdpro.dinecheckin.dine.adapter.model.LocationServicesRecyclerModel;
import com.disney.wdpro.dinecheckin.monitoring.geolocation.DineCheckInGeolocationEventRecorder;
import com.disney.wdpro.dinecheckin.precheckin.interactor.DineReservationDataProvider;
import com.disney.wdpro.dinecheckin.service.manager.DiningReservationWalkUpManager;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.WalkUpSettings;
import com.disney.wdpro.dinecheckin.walkup.FacilityFacetUtil;
import com.disney.wdpro.dinecheckin.walkup.WalkUpListActivityNavigator;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.EmptyWalkUpListDA;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemDA;
import com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListStickyHeaderDA;
import com.disney.wdpro.dinecheckin.walkup.list.model.WalkUpListModelWrapper;
import com.disney.wdpro.dinecheckin.walkup.list.model.WalkUpListState;
import com.disney.wdpro.dinecheckin.walkup.list.model.WalkUpLocation;
import com.disney.wdpro.dinecheckin.walkup.list.use_cases.SplitWalkUpLocationsByGeofenceUseCase;
import com.disney.wdpro.dinecheckin.walkup.list.use_cases.WalkUpListUseCases;
import com.disney.wdpro.eservices_ui.commons.data.dto.ResortConfigurationModel;
import com.disney.wdpro.facility.model.ExperienceInfo;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.WaitTimeInfo;
import com.disney.wdpro.facility.model.WaitTimeStatus;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.fnb.commons.geolocation.model.Coordinates;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.service.business.DestinationCode;
import gp.x;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes36.dex */
@Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0085\u0001\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\b\b\u0002\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J\u001d\u0010(\u001a\u00020'2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020%0$H\u0002¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+J\u0019\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b1\u00100J#\u00105\u001a\u0002022\b\u00103\u001a\u0004\u0018\u0001022\b\u00104\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b5\u00106JI\u0010=\u001a\u00020<*\u00020%2\u0006\u00107\u001a\u0002022\u0006\u00108\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,2\u0006\u00109\u001a\u0002022\n\b\u0002\u0010:\u001a\u0004\u0018\u0001022\u0006\u0010;\u001a\u000202H\u0002¢\u0006\u0004\b=\u0010>J\u0010\u0010@\u001a\u00020?H\u0082@¢\u0006\u0004\b@\u0010AJ\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020C0BH\u0000¢\u0006\u0004\bD\u0010EJ\u000f\u0010G\u001a\u00020?H\u0016¢\u0006\u0004\bG\u0010HJ\u0019\u0010M\u001a\u00020?2\b\u0010J\u001a\u0004\u0018\u00010IH\u0001¢\u0006\u0004\bK\u0010LJ!\u0010R\u001a\u00020?2\u0006\u0010O\u001a\u00020N2\n\b\u0002\u0010Q\u001a\u0004\u0018\u00010P¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020?H\u0007¢\u0006\u0004\bT\u0010HJ\u0017\u0010V\u001a\u00020?2\u0006\u0010U\u001a\u00020<H\u0016¢\u0006\u0004\bV\u0010WJ\u001f\u0010Y\u001a\u00020?2\u0006\u0010U\u001a\u00020<2\u0006\u0010X\u001a\u000202H\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020?H\u0016¢\u0006\u0004\b[\u0010HJ#\u0010a\u001a\b\u0012\u0004\u0012\u00020^0$2\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\\0$H\u0000¢\u0006\u0004\b_\u0010`J5\u0010e\u001a\b\u0012\u0004\u0012\u00020^0$2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\\0$2\u0006\u0010;\u001a\u0002022\b\b\u0002\u0010b\u001a\u00020NH\u0000¢\u0006\u0004\bc\u0010dJ\u001d\u0010h\u001a\u00020?2\u0006\u0010f\u001a\u0002022\u0006\u0010g\u001a\u000202¢\u0006\u0004\bh\u0010iJ\r\u0010j\u001a\u00020?¢\u0006\u0004\bj\u0010HJ\r\u0010k\u001a\u00020?¢\u0006\u0004\bk\u0010HJ\r\u0010l\u001a\u00020?¢\u0006\u0004\bl\u0010HR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010mR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010nR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010oR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010pR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010qR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010rR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010sR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010tR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010uR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010vR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010wR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010xR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010yR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010zR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010{R \u0010}\u001a\b\u0012\u0004\u0012\u00020C0|8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b}\u0010~\u001a\u0004\bD\u0010\u007fR%\u0010\u0082\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0005\u0012\u00030\u0081\u00010$0\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R!\u0010\u0085\u0001\u001a\f\u0012\u0007\u0012\u0005\u0018\u00010\u0084\u00010\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0085\u0001\u0010\u0083\u0001R\u001e\u0010\u0087\u0001\u001a\t\u0012\u0004\u0012\u00020P0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u008a\u0001\u001a\u0011\u0012\r\u0012\u000b \u0089\u0001*\u0004\u0018\u00010I0I0B8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001e\u0010\u008d\u0001\u001a\t\u0012\u0004\u0012\u00020I0\u008c\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R1\u0010\u008f\u0001\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u0012\u0005\b\u0094\u0001\u0010H\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0005\b\u0093\u0001\u0010LR\u001f\u0010\u0096\u0001\u001a\n\u0012\u0005\u0012\u00030\u0095\u00010\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0083\u0001R!\u0010\u0097\u0001\u001a\n\u0012\u0004\u0012\u000202\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R \u0010\u0099\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u0001020\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0083\u0001R\u0019\u0010\u009a\u0001\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009a\u0001\u0010\u009b\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u009c\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0017\u0010O\u001a\u00020N8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bO\u0010\u009f\u0001R\u001b\u0010 \u0001\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R0\u0010¢\u0001\u001a\u00020N8\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b¢\u0001\u0010\u009f\u0001\u0012\u0005\b§\u0001\u0010H\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001¨\u0006¨\u0001"}, d2 = {"Lcom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragmentViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Actions;", "Lcom/disney/wdpro/dinecheckin/dine/adapter/da/LocationServicesDA$ActionListener;", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;", "navigator", "Lcom/disney/wdpro/facilityui/manager/p;", "syncFacilityManager", "Lcom/disney/wdpro/commons/monitor/l;", "locationMonitor", "Lcom/disney/wdpro/dinecheckin/walkup/FacilityFacetUtil;", "dineFacilityFacetUtil", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "diningReservationWalkUpManager", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "dineReservationDataProvider", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "liveConfigurations", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "walkUpAnalyticsHelper", "Lcom/disney/wdpro/dinecheckin/analytics/managers/WalkUpListScreenAnalyticsManager;", "walkUpListScreenAnalyticsManager", "Lcom/disney/wdpro/service/business/DestinationCode;", "destinationCode", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "dineCheckInConfiguration", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "geolocationEventRecorder", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "copyProvider", "Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/WalkUpListUseCases;", "walkUpListUseCases", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "dispatcherProvider", "<init>", "(Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;Lcom/disney/wdpro/facilityui/manager/p;Lcom/disney/wdpro/commons/monitor/l;Lcom/disney/wdpro/dinecheckin/walkup/FacilityFacetUtil;Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;Lcom/disney/wdpro/commons/config/LiveConfigurations;Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;Lcom/disney/wdpro/dinecheckin/analytics/managers/WalkUpListScreenAnalyticsManager;Lcom/disney/wdpro/service/business/DestinationCode;Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/WalkUpListUseCases;Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;)V", "", "Lgp/x;", "locations", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;", "buildModelWrapper", "(Ljava/util/List;)Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;", "buildLocationServicesModel", "()Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListModelWrapper;", "Lcom/disney/wdpro/facility/model/WaitTimeStatus;", "waitTimeStatus", "Lcom/disney/wdpro/dinecheckin/WalkUpStatus;", "getFacilityStatusOtherLocations", "(Lcom/disney/wdpro/facility/model/WaitTimeStatus;)Lcom/disney/wdpro/dinecheckin/WalkUpStatus;", "getFacilityStatusNearMeLocations", "", "priceRange", "cuisineType", "buildFacetString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "facetString", "facilityStatus", "waitTimeLabel", "imageUrl", "headerSection", "Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;", "toWalkUpListItemModel", "(Lgp/x;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/WalkUpStatus;Lcom/disney/wdpro/facility/model/WaitTimeStatus;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;", "", "onLocationServicesDisabled", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/lifecycle/m0;", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState;", "getStateLiveData$dinecheckin_release", "()Landroidx/lifecycle/m0;", "getStateLiveData", "onCleared", "()V", "Lcom/disney/wdpro/facilityui/event/i;", "event", "handleWaitTimesEvent$dinecheckin_release", "(Lcom/disney/wdpro/facilityui/event/i;)V", "handleWaitTimesEvent", "", "isLocationPermissionGranted", "", "partySize", "startFlow", "(ZLjava/lang/Integer;)V", "fetchRestaurantList", "model", "onRestaurantClicked", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;)V", "ctaButton", "onJoinWalkUpListClicked", "(Lcom/disney/wdpro/dinecheckin/walkup/list/adapter/WalkUpListItemDA$Model;Ljava/lang/String;)V", "requestPermission", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpLocation;", "locationsNearMe", "Lcom/disney/wdpro/commons/adapter/g;", "buildNearMeLocations$dinecheckin_release", "(Ljava/util/List;)Ljava/util/List;", "buildNearMeLocations", "withFooter", "buildOtherLocations$dinecheckin_release", "(Ljava/util/List;Ljava/lang/String;Z)Ljava/util/List;", "buildOtherLocations", "errorTitle", "errorMessage", "trackUserAlertAction", "(Ljava/lang/String;Ljava/lang/String;)V", "recordPermissionDisabledEvent", "recordPermissionEnabledEvent", "recordPermissionDeniedEvent", "Lcom/disney/wdpro/dinecheckin/walkup/WalkUpListActivityNavigator;", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/disney/wdpro/commons/monitor/l;", "Lcom/disney/wdpro/dinecheckin/walkup/FacilityFacetUtil;", "Lcom/disney/wdpro/dinecheckin/service/manager/DiningReservationWalkUpManager;", "Lcom/disney/wdpro/dinecheckin/precheckin/interactor/DineReservationDataProvider;", "Lcom/disney/wdpro/commons/config/LiveConfigurations;", "Lcom/disney/wdpro/dinecheckin/analytics/WalkUpAnalyticsHelper;", "Lcom/disney/wdpro/dinecheckin/analytics/managers/WalkUpListScreenAnalyticsManager;", "Lcom/disney/wdpro/service/business/DestinationCode;", "Lcom/disney/wdpro/dinecheckin/DineCheckInConfiguration;", "Lcom/disney/wdpro/dinecheckin/monitoring/geolocation/DineCheckInGeolocationEventRecorder;", "Lcom/disney/wdpro/dinecheckin/common/copy/DineCheckInCopyProvider;", "Lcom/disney/wdpro/dinecheckin/walkup/list/use_cases/WalkUpListUseCases;", "Lcom/disney/wdpro/dinecheckin/common/DispatcherProvider;", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "stateLiveData", "Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "()Lcom/disney/wdpro/dinecheckin/dine/SingleLiveEventMediator;", "Lkotlin/Lazy;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "lookUpFacilities", "Lkotlin/Lazy;", "Landroid/location/Location;", "currentLocation", "Landroidx/lifecycle/r0;", "fetchWaitTimesRequest", "Landroidx/lifecycle/r0;", "kotlin.jvm.PlatformType", "fetchWaitTimesLiveData", "Landroidx/lifecycle/m0;", "Landroidx/lifecycle/s0;", "waitTimesObserver", "Landroidx/lifecycle/s0;", "waitTimesEvent", "Lcom/disney/wdpro/facilityui/event/i;", "getWaitTimesEvent", "()Lcom/disney/wdpro/facilityui/event/i;", "setWaitTimesEvent", "getWaitTimesEvent$annotations", "Lcom/disney/wdpro/dinecheckin/walkup/list/model/WalkUpListState$DisplayErrorBanner;", "errorBannerState", WalkUpAnalyticsHelper.WALK_UP_AFFILIATIONS, "Ljava/util/List;", "detailBaseParty", "numAvailableFacilities", "I", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "locationSettings", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "Z", "selectedPartySize", "Ljava/lang/Integer;", "waitTimesSnapshotLocked", "getWaitTimesSnapshotLocked", "()Z", "setWaitTimesSnapshotLocked", "(Z)V", "getWaitTimesSnapshotLocked$annotations", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWalkUpListFragmentViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WalkUpListFragmentViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragmentViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,475:1\n1#2:476\n1563#3:477\n1634#3,3:478\n1056#3:481\n1056#3:482\n1056#3:483\n1869#3,2:484\n1869#3,2:486\n*S KotlinDebug\n*F\n+ 1 WalkUpListFragmentViewModel.kt\ncom/disney/wdpro/dinecheckin/walkup/list/WalkUpListFragmentViewModel\n*L\n245#1:477\n245#1:478,3\n273#1:481\n274#1:482\n275#1:483\n323#1:484,2\n367#1:486,2\n*E\n"})
public final class WalkUpListFragmentViewModel extends r1 implements WalkUpListItemDA.Actions, LocationServicesDA.ActionListener {
    public static final int $stable = 8;

    @Nullable
    private List<String> affiliations;

    @NotNull
    private final DineCheckInCopyProvider copyProvider;

    @NotNull
    private final Lazy<Location> currentLocation;

    @NotNull
    private final DestinationCode destinationCode;

    @NotNull
    private final Lazy<String> detailBaseParty;

    @NotNull
    private final DineCheckInConfiguration dineCheckInConfiguration;

    @NotNull
    private final FacilityFacetUtil dineFacilityFacetUtil;

    @NotNull
    private final DineReservationDataProvider dineReservationDataProvider;

    @NotNull
    private final DiningReservationWalkUpManager diningReservationWalkUpManager;

    @NotNull
    private final DispatcherProvider dispatcherProvider;

    @NotNull
    private final Lazy<WalkUpListState.DisplayErrorBanner> errorBannerState;

    @NotNull
    private final m0<com.disney.wdpro.facilityui.event.i> fetchWaitTimesLiveData;

    @NotNull
    private final r0<Integer> fetchWaitTimesRequest;

    @NotNull
    private final DineCheckInGeolocationEventRecorder geolocationEventRecorder;
    private boolean isLocationPermissionGranted;

    @NotNull
    private final LiveConfigurations liveConfigurations;

    @NotNull
    private final l locationMonitor;

    @Nullable
    private LocationSettingsResponse locationSettings;

    @NotNull
    private final Lazy<List<Facility.FacilityDataType>> lookUpFacilities;

    @NotNull
    private final WalkUpListActivityNavigator navigator;
    private int numAvailableFacilities;

    @Nullable
    private Integer selectedPartySize;

    @NotNull
    private final SingleLiveEventMediator<WalkUpListState> stateLiveData;

    @NotNull
    private final p syncFacilityManager;

    @Nullable
    private com.disney.wdpro.facilityui.event.i waitTimesEvent;

    @NotNull
    private final s0<com.disney.wdpro.facilityui.event.i> waitTimesObserver;
    private boolean waitTimesSnapshotLocked;

    @NotNull
    private final WalkUpAnalyticsHelper walkUpAnalyticsHelper;

    @NotNull
    private final WalkUpListScreenAnalyticsManager walkUpListScreenAnalyticsManager;

    @NotNull
    private final WalkUpListUseCases walkUpListUseCases;

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1", f = "WalkUpListFragmentViewModel.kt", i = {0, 1, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 6, 6, 7, 8, 8, 9, 9}, l = {172, 173, 183, 189, 199, 203, 205, 207, 210, 211}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "$this$launch", "queryEvent", "locations", "$this$launch", "queryEvent", "locations", "modelWrapper", "it", "$i$a$-let-WalkUpListFragmentViewModel$fetchRestaurantList$1$1", "$this$launch", "queryEvent", "locations", "modelWrapper", "$this$invokeSuspend_u24lambda_u242", "$i$a$-run-WalkUpListFragmentViewModel$fetchRestaurantList$1$2", "$this$launch", "queryEvent", "$this$launch", "queryEvent", "$this$launch", "$this$launch", ResortConfigurationModel.ERROR_KEY, "$this$launch", ResortConfigurationModel.ERROR_KEY}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$0", "L$1", "L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = WalkUpListFragmentViewModel.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Code duplicated, block: B:36:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:37:0x00c1 A[Catch: all -> 0x0142, PHI: r0 r8 r12
  0x00c1: PHI (r0v15 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel) = 
  (r0v12 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel)
  (r0v23 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel)
 binds: [B:35:0x00bd, B:24:0x0080] A[DONT_GENERATE, DONT_INLINE]
  0x00c1: PHI (r8v8 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1) = 
  (r8v6 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1)
  (r8v9 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1)
 binds: [B:35:0x00bd, B:24:0x0080] A[DONT_GENERATE, DONT_INLINE]
  0x00c1: PHI (r12v11 java.lang.Object) = (r12v10 java.lang.Object), (r12v0 java.lang.Object) binds: [B:35:0x00bd, B:24:0x0080] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00dd A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0107 A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code duplicated, block: B:43:0x010f A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code duplicated, block: B:50:0x0146 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:51:0x0148 A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code duplicated, block: B:52:0x014f  */
        /* JADX WARN: Code duplicated, block: B:55:0x0153 A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code duplicated, block: B:57:0x0181  */
        /* JADX WARN: Code duplicated, block: B:58:0x0183  */
        /* JADX WARN: Code duplicated, block: B:60:0x0197 A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code duplicated, block: B:62:0x01d0  */
        /* JADX WARN: Code duplicated, block: B:63:0x01d2 A[Catch: all -> 0x0142, TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code duplicated, block: B:65:0x01f7  */
        /* JADX WARN: Code duplicated, block: B:66:0x01f9 A[Catch: all -> 0x0142, PHI: r0 r8
  0x01f9: PHI (r0v41 com.disney.wdpro.facilityui.manager.p$c) = 
  (r0v20 com.disney.wdpro.facilityui.manager.p$c)
  (r0v20 com.disney.wdpro.facilityui.manager.p$c)
  (r0v20 com.disney.wdpro.facilityui.manager.p$c)
  (r0v30 com.disney.wdpro.facilityui.manager.p$c)
  (r0v44 com.disney.wdpro.facilityui.manager.p$c)
 binds: [B:64:0x01f5, B:61:0x01ce, B:46:0x013e, B:59:0x0186, B:21:0x0076] A[DONT_GENERATE, DONT_INLINE]
  0x01f9: PHI (r8v12 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1) = 
  (r8v8 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1)
  (r8v8 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1)
  (r8v8 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1)
  (r8v10 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1)
  (r8v13 com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$fetchRestaurantList$1)
 binds: [B:64:0x01f5, B:61:0x01ce, B:46:0x013e, B:59:0x0186, B:21:0x0076] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code duplicated, block: B:68:0x021e  */
        /* JADX WARN: Code duplicated, block: B:69:0x021f A[Catch: all -> 0x0142, TRY_LEAVE, TryCatch #1 {all -> 0x0142, blocks: (B:66:0x01f9, B:59:0x0186, B:37:0x00c1, B:39:0x00dd, B:41:0x0107, B:43:0x010f, B:45:0x0115, B:51:0x0148, B:55:0x0153, B:60:0x0197, B:63:0x01d2, B:69:0x021f, B:34:0x00a7, B:31:0x009f), top: B:83:0x009f }] */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x0231, code lost:
        
            if (r11.onLocationServicesDisabled(r8) == r2) goto L79;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0283, code lost:
        
            if (com.disney.wdpro.commons.monitor.LiveDataExtKt.sendValue(r11, r12, r8) == r2) goto L79;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            WalkUpListFragmentViewModel walkUpListFragmentViewModel;
            WalkUpListFragmentViewModel walkUpListFragmentViewModel2;
            p.c cVarR;
            SingleLiveEventMediator<WalkUpListState> singleLiveEventMediatorM180getStateLiveData$dinecheckin_release;
            Object value;
            List list;
            WalkUpListModelWrapper walkUpListModelWrapperBuildModelWrapper;
            SingleLiveEventMediator<WalkUpListState> singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2;
            Object value2;
            WalkUpListFragmentViewModel walkUpListFragmentViewModel3;
            SingleLiveEventMediator<WalkUpListState> singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3;
            WalkUpListState.DisplayWalkUpList displayWalkUpList;
            WalkUpListFragmentViewModel walkUpListFragmentViewModel4;
            p.c cVar;
            WalkUpListModelWrapper walkUpListModelWrapper;
            SingleLiveEventMediator<WalkUpListState> singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4;
            WalkUpListState.HideProgressWheel hideProgressWheel;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            try {
                switch (this.label) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        try {
                            walkUpListFragmentViewModel = WalkUpListFragmentViewModel.this;
                            DiningReservationWalkUpManager diningReservationWalkUpManager = walkUpListFragmentViewModel.diningReservationWalkUpManager;
                            this.L$0 = p0Var;
                            this.L$1 = walkUpListFragmentViewModel;
                            this.label = 1;
                            anonymousClass1 = this;
                            try {
                                obj = DiningReservationWalkUpManager.getLocationSettings$default(diningReservationWalkUpManager, null, false, anonymousClass1, 2, null);
                                if (obj != coroutine_suspended) {
                                    walkUpListFragmentViewModel.locationSettings = (LocationSettingsResponse) obj;
                                    walkUpListFragmentViewModel2 = WalkUpListFragmentViewModel.this;
                                    DineReservationDataProvider dineReservationDataProvider = walkUpListFragmentViewModel2.dineReservationDataProvider;
                                    anonymousClass1.L$0 = p0Var;
                                    anonymousClass1.L$1 = walkUpListFragmentViewModel2;
                                    anonymousClass1.label = 2;
                                    obj = dineReservationDataProvider.retrieveProfileAffiliations(anonymousClass1);
                                    if (obj == coroutine_suspended) {
                                        walkUpListFragmentViewModel2.affiliations = (List) obj;
                                        WalkUpListFragmentViewModel.this.copyProvider.setLocationSettings(WalkUpListFragmentViewModel.this.locationSettings);
                                        if (!WalkUpListFragmentViewModel.this.isLocationPermissionGranted) {
                                            WalkUpListFragmentViewModel walkUpListFragmentViewModel5 = WalkUpListFragmentViewModel.this;
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            anonymousClass1.L$1 = null;
                                            anonymousClass1.label = 8;
                                            break;
                                        } else {
                                            cVarR = WalkUpListFragmentViewModel.this.syncFacilityManager.r((List) WalkUpListFragmentViewModel.this.lookUpFacilities.getValue(), new String[]{DestinationCodeExtKt.getWalkUpFacet(WalkUpListFragmentViewModel.this.destinationCode)});
                                            if (cVarR.isSuccess()) {
                                                list = (List) cVarR.getPayload();
                                                if (list == null && list.isEmpty()) {
                                                    SingleLiveEventMediator<WalkUpListState> singleLiveEventMediatorM180getStateLiveData$dinecheckin_release5 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                    Object value3 = WalkUpListFragmentViewModel.this.errorBannerState.getValue();
                                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                    anonymousClass1.label = 3;
                                                    if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release5, value3, anonymousClass1) != coroutine_suspended) {
                                                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                        hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                        anonymousClass1.L$2 = null;
                                                        anonymousClass1.L$3 = null;
                                                        anonymousClass1.L$4 = null;
                                                        anonymousClass1.L$5 = null;
                                                        anonymousClass1.label = 7;
                                                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                } else {
                                                    if (list != null) {
                                                        walkUpListModelWrapperBuildModelWrapper = WalkUpListFragmentViewModel.this.buildModelWrapper(list);
                                                    } else {
                                                        walkUpListModelWrapperBuildModelWrapper = null;
                                                    }
                                                    if (walkUpListModelWrapperBuildModelWrapper != null) {
                                                        walkUpListFragmentViewModel3 = WalkUpListFragmentViewModel.this;
                                                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3 = walkUpListFragmentViewModel3.m180getStateLiveData$dinecheckin_release();
                                                        displayWalkUpList = new WalkUpListState.DisplayWalkUpList(walkUpListModelWrapperBuildModelWrapper);
                                                        anonymousClass1.L$0 = p0Var;
                                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                                        anonymousClass1.L$4 = walkUpListFragmentViewModel3;
                                                        anonymousClass1.L$5 = walkUpListModelWrapperBuildModelWrapper;
                                                        anonymousClass1.I$0 = 0;
                                                        anonymousClass1.label = 4;
                                                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3, displayWalkUpList, anonymousClass1) != coroutine_suspended) {
                                                            walkUpListFragmentViewModel4 = walkUpListFragmentViewModel3;
                                                            cVar = cVarR;
                                                            walkUpListModelWrapper = walkUpListModelWrapperBuildModelWrapper;
                                                            walkUpListFragmentViewModel4.walkUpListScreenAnalyticsManager.trackState(walkUpListModelWrapper.getWalkUpListItemDAModelItems(), walkUpListFragmentViewModel4.affiliations);
                                                            cVarR = cVar;
                                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                            hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                            anonymousClass1.L$2 = null;
                                                            anonymousClass1.L$3 = null;
                                                            anonymousClass1.L$4 = null;
                                                            anonymousClass1.L$5 = null;
                                                            anonymousClass1.label = 7;
                                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    } else {
                                                        WalkUpListFragmentViewModel walkUpListFragmentViewModel6 = WalkUpListFragmentViewModel.this;
                                                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2 = walkUpListFragmentViewModel6.m180getStateLiveData$dinecheckin_release();
                                                        value2 = walkUpListFragmentViewModel6.errorBannerState.getValue();
                                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                        anonymousClass1.L$5 = null;
                                                        anonymousClass1.I$0 = 0;
                                                        anonymousClass1.label = 5;
                                                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2, value2, anonymousClass1) != coroutine_suspended) {
                                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                            hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                            anonymousClass1.L$2 = null;
                                                            anonymousClass1.L$3 = null;
                                                            anonymousClass1.L$4 = null;
                                                            anonymousClass1.L$5 = null;
                                                            anonymousClass1.label = 7;
                                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                                            }
                                                            return Unit.INSTANCE;
                                                        }
                                                    }
                                                }
                                            } else {
                                                singleLiveEventMediatorM180getStateLiveData$dinecheckin_release = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                value = WalkUpListFragmentViewModel.this.errorBannerState.getValue();
                                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                anonymousClass1.label = 6;
                                                if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release, value, anonymousClass1) != coroutine_suspended) {
                                                    singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                    hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                    anonymousClass1.L$2 = null;
                                                    anonymousClass1.L$3 = null;
                                                    anonymousClass1.L$4 = null;
                                                    anonymousClass1.L$5 = null;
                                                    anonymousClass1.label = 7;
                                                    if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                                    }
                                                    return Unit.INSTANCE;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th) {
                                th = th;
                                SingleLiveEventMediator<WalkUpListState> singleLiveEventMediatorM180getStateLiveData$dinecheckin_release6 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                Object value4 = WalkUpListFragmentViewModel.this.errorBannerState.getValue();
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(th);
                                anonymousClass1.L$2 = null;
                                anonymousClass1.L$3 = null;
                                anonymousClass1.L$4 = null;
                                anonymousClass1.L$5 = null;
                                anonymousClass1.label = 9;
                                if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release6, value4, anonymousClass1) != coroutine_suspended) {
                                    SingleLiveEventMediator<WalkUpListState> singleLiveEventMediatorM180getStateLiveData$dinecheckin_release7 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                    WalkUpListState.HideProgressWheel hideProgressWheel2 = WalkUpListState.HideProgressWheel.INSTANCE;
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(th);
                                    anonymousClass1.label = 10;
                                }
                                break;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            anonymousClass1 = this;
                        }
                        return coroutine_suspended;
                    case 1:
                        walkUpListFragmentViewModel = (WalkUpListFragmentViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        anonymousClass1 = this;
                        walkUpListFragmentViewModel.locationSettings = (LocationSettingsResponse) obj;
                        walkUpListFragmentViewModel2 = WalkUpListFragmentViewModel.this;
                        DineReservationDataProvider dineReservationDataProvider2 = walkUpListFragmentViewModel2.dineReservationDataProvider;
                        anonymousClass1.L$0 = p0Var;
                        anonymousClass1.L$1 = walkUpListFragmentViewModel2;
                        anonymousClass1.label = 2;
                        obj = dineReservationDataProvider2.retrieveProfileAffiliations(anonymousClass1);
                        if (obj == coroutine_suspended) {
                            walkUpListFragmentViewModel2.affiliations = (List) obj;
                            WalkUpListFragmentViewModel.this.copyProvider.setLocationSettings(WalkUpListFragmentViewModel.this.locationSettings);
                            if (!WalkUpListFragmentViewModel.this.isLocationPermissionGranted) {
                                WalkUpListFragmentViewModel walkUpListFragmentViewModel7 = WalkUpListFragmentViewModel.this;
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                anonymousClass1.L$1 = null;
                                anonymousClass1.label = 8;
                                break;
                            } else {
                                cVarR = WalkUpListFragmentViewModel.this.syncFacilityManager.r((List) WalkUpListFragmentViewModel.this.lookUpFacilities.getValue(), new String[]{DestinationCodeExtKt.getWalkUpFacet(WalkUpListFragmentViewModel.this.destinationCode)});
                                if (cVarR.isSuccess()) {
                                    list = (List) cVarR.getPayload();
                                    if (list == null) {
                                        if (list != null) {
                                            walkUpListModelWrapperBuildModelWrapper = WalkUpListFragmentViewModel.this.buildModelWrapper(list);
                                        } else {
                                            walkUpListModelWrapperBuildModelWrapper = null;
                                        }
                                        if (walkUpListModelWrapperBuildModelWrapper != null) {
                                            walkUpListFragmentViewModel3 = WalkUpListFragmentViewModel.this;
                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3 = walkUpListFragmentViewModel3.m180getStateLiveData$dinecheckin_release();
                                            displayWalkUpList = new WalkUpListState.DisplayWalkUpList(walkUpListModelWrapperBuildModelWrapper);
                                            anonymousClass1.L$0 = p0Var;
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                            anonymousClass1.L$4 = walkUpListFragmentViewModel3;
                                            anonymousClass1.L$5 = walkUpListModelWrapperBuildModelWrapper;
                                            anonymousClass1.I$0 = 0;
                                            anonymousClass1.label = 4;
                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3, displayWalkUpList, anonymousClass1) != coroutine_suspended) {
                                                walkUpListFragmentViewModel4 = walkUpListFragmentViewModel3;
                                                cVar = cVarR;
                                                walkUpListModelWrapper = walkUpListModelWrapperBuildModelWrapper;
                                                walkUpListFragmentViewModel4.walkUpListScreenAnalyticsManager.trackState(walkUpListModelWrapper.getWalkUpListItemDAModelItems(), walkUpListFragmentViewModel4.affiliations);
                                                cVarR = cVar;
                                                singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                anonymousClass1.L$2 = null;
                                                anonymousClass1.L$3 = null;
                                                anonymousClass1.L$4 = null;
                                                anonymousClass1.L$5 = null;
                                                anonymousClass1.label = 7;
                                                if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        } else {
                                            WalkUpListFragmentViewModel walkUpListFragmentViewModel8 = WalkUpListFragmentViewModel.this;
                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2 = walkUpListFragmentViewModel8.m180getStateLiveData$dinecheckin_release();
                                            value2 = walkUpListFragmentViewModel8.errorBannerState.getValue();
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.I$0 = 0;
                                            anonymousClass1.label = 5;
                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2, value2, anonymousClass1) != coroutine_suspended) {
                                                singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                anonymousClass1.L$2 = null;
                                                anonymousClass1.L$3 = null;
                                                anonymousClass1.L$4 = null;
                                                anonymousClass1.L$5 = null;
                                                anonymousClass1.label = 7;
                                                if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    } else {
                                        if (list != null) {
                                            walkUpListModelWrapperBuildModelWrapper = WalkUpListFragmentViewModel.this.buildModelWrapper(list);
                                        } else {
                                            walkUpListModelWrapperBuildModelWrapper = null;
                                        }
                                        if (walkUpListModelWrapperBuildModelWrapper != null) {
                                            walkUpListFragmentViewModel3 = WalkUpListFragmentViewModel.this;
                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3 = walkUpListFragmentViewModel3.m180getStateLiveData$dinecheckin_release();
                                            displayWalkUpList = new WalkUpListState.DisplayWalkUpList(walkUpListModelWrapperBuildModelWrapper);
                                            anonymousClass1.L$0 = p0Var;
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                            anonymousClass1.L$4 = walkUpListFragmentViewModel3;
                                            anonymousClass1.L$5 = walkUpListModelWrapperBuildModelWrapper;
                                            anonymousClass1.I$0 = 0;
                                            anonymousClass1.label = 4;
                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3, displayWalkUpList, anonymousClass1) != coroutine_suspended) {
                                                walkUpListFragmentViewModel4 = walkUpListFragmentViewModel3;
                                                cVar = cVarR;
                                                walkUpListModelWrapper = walkUpListModelWrapperBuildModelWrapper;
                                                walkUpListFragmentViewModel4.walkUpListScreenAnalyticsManager.trackState(walkUpListModelWrapper.getWalkUpListItemDAModelItems(), walkUpListFragmentViewModel4.affiliations);
                                                cVarR = cVar;
                                                singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                anonymousClass1.L$2 = null;
                                                anonymousClass1.L$3 = null;
                                                anonymousClass1.L$4 = null;
                                                anonymousClass1.L$5 = null;
                                                anonymousClass1.label = 7;
                                                if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        } else {
                                            WalkUpListFragmentViewModel walkUpListFragmentViewModel9 = WalkUpListFragmentViewModel.this;
                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2 = walkUpListFragmentViewModel9.m180getStateLiveData$dinecheckin_release();
                                            value2 = walkUpListFragmentViewModel9.errorBannerState.getValue();
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                            anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                            anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.I$0 = 0;
                                            anonymousClass1.label = 5;
                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2, value2, anonymousClass1) != coroutine_suspended) {
                                                singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                                hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                                anonymousClass1.L$2 = null;
                                                anonymousClass1.L$3 = null;
                                                anonymousClass1.L$4 = null;
                                                anonymousClass1.L$5 = null;
                                                anonymousClass1.label = 7;
                                                if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                                }
                                                return Unit.INSTANCE;
                                            }
                                        }
                                    }
                                } else {
                                    singleLiveEventMediatorM180getStateLiveData$dinecheckin_release = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                    value = WalkUpListFragmentViewModel.this.errorBannerState.getValue();
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                    anonymousClass1.label = 6;
                                    if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release, value, anonymousClass1) != coroutine_suspended) {
                                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                        hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                        anonymousClass1.L$2 = null;
                                        anonymousClass1.L$3 = null;
                                        anonymousClass1.L$4 = null;
                                        anonymousClass1.L$5 = null;
                                        anonymousClass1.label = 7;
                                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 2:
                        walkUpListFragmentViewModel2 = (WalkUpListFragmentViewModel) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        anonymousClass1 = this;
                        walkUpListFragmentViewModel2.affiliations = (List) obj;
                        WalkUpListFragmentViewModel.this.copyProvider.setLocationSettings(WalkUpListFragmentViewModel.this.locationSettings);
                        if (!WalkUpListFragmentViewModel.this.isLocationPermissionGranted) {
                            WalkUpListFragmentViewModel walkUpListFragmentViewModel10 = WalkUpListFragmentViewModel.this;
                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                            anonymousClass1.L$1 = null;
                            anonymousClass1.label = 8;
                            break;
                        } else {
                            cVarR = WalkUpListFragmentViewModel.this.syncFacilityManager.r((List) WalkUpListFragmentViewModel.this.lookUpFacilities.getValue(), new String[]{DestinationCodeExtKt.getWalkUpFacet(WalkUpListFragmentViewModel.this.destinationCode)});
                            if (cVarR.isSuccess()) {
                                list = (List) cVarR.getPayload();
                                if (list == null) {
                                    if (list != null) {
                                        walkUpListModelWrapperBuildModelWrapper = WalkUpListFragmentViewModel.this.buildModelWrapper(list);
                                    } else {
                                        walkUpListModelWrapperBuildModelWrapper = null;
                                    }
                                    if (walkUpListModelWrapperBuildModelWrapper != null) {
                                        walkUpListFragmentViewModel3 = WalkUpListFragmentViewModel.this;
                                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3 = walkUpListFragmentViewModel3.m180getStateLiveData$dinecheckin_release();
                                        displayWalkUpList = new WalkUpListState.DisplayWalkUpList(walkUpListModelWrapperBuildModelWrapper);
                                        anonymousClass1.L$0 = p0Var;
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                        anonymousClass1.L$4 = walkUpListFragmentViewModel3;
                                        anonymousClass1.L$5 = walkUpListModelWrapperBuildModelWrapper;
                                        anonymousClass1.I$0 = 0;
                                        anonymousClass1.label = 4;
                                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3, displayWalkUpList, anonymousClass1) != coroutine_suspended) {
                                            walkUpListFragmentViewModel4 = walkUpListFragmentViewModel3;
                                            cVar = cVarR;
                                            walkUpListModelWrapper = walkUpListModelWrapperBuildModelWrapper;
                                            walkUpListFragmentViewModel4.walkUpListScreenAnalyticsManager.trackState(walkUpListModelWrapper.getWalkUpListItemDAModelItems(), walkUpListFragmentViewModel4.affiliations);
                                            cVarR = cVar;
                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                            hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                            anonymousClass1.L$2 = null;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.L$4 = null;
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.label = 7;
                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    } else {
                                        WalkUpListFragmentViewModel walkUpListFragmentViewModel11 = WalkUpListFragmentViewModel.this;
                                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2 = walkUpListFragmentViewModel11.m180getStateLiveData$dinecheckin_release();
                                        value2 = walkUpListFragmentViewModel11.errorBannerState.getValue();
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        anonymousClass1.L$5 = null;
                                        anonymousClass1.I$0 = 0;
                                        anonymousClass1.label = 5;
                                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2, value2, anonymousClass1) != coroutine_suspended) {
                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                            hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                            anonymousClass1.L$2 = null;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.L$4 = null;
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.label = 7;
                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } else {
                                    if (list != null) {
                                        walkUpListModelWrapperBuildModelWrapper = WalkUpListFragmentViewModel.this.buildModelWrapper(list);
                                    } else {
                                        walkUpListModelWrapperBuildModelWrapper = null;
                                    }
                                    if (walkUpListModelWrapperBuildModelWrapper != null) {
                                        walkUpListFragmentViewModel3 = WalkUpListFragmentViewModel.this;
                                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3 = walkUpListFragmentViewModel3.m180getStateLiveData$dinecheckin_release();
                                        displayWalkUpList = new WalkUpListState.DisplayWalkUpList(walkUpListModelWrapperBuildModelWrapper);
                                        anonymousClass1.L$0 = p0Var;
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                        anonymousClass1.L$4 = walkUpListFragmentViewModel3;
                                        anonymousClass1.L$5 = walkUpListModelWrapperBuildModelWrapper;
                                        anonymousClass1.I$0 = 0;
                                        anonymousClass1.label = 4;
                                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release3, displayWalkUpList, anonymousClass1) != coroutine_suspended) {
                                            walkUpListFragmentViewModel4 = walkUpListFragmentViewModel3;
                                            cVar = cVarR;
                                            walkUpListModelWrapper = walkUpListModelWrapperBuildModelWrapper;
                                            walkUpListFragmentViewModel4.walkUpListScreenAnalyticsManager.trackState(walkUpListModelWrapper.getWalkUpListItemDAModelItems(), walkUpListFragmentViewModel4.affiliations);
                                            cVarR = cVar;
                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                            hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                            anonymousClass1.L$2 = null;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.L$4 = null;
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.label = 7;
                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    } else {
                                        WalkUpListFragmentViewModel walkUpListFragmentViewModel12 = WalkUpListFragmentViewModel.this;
                                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2 = walkUpListFragmentViewModel12.m180getStateLiveData$dinecheckin_release();
                                        value2 = walkUpListFragmentViewModel12.errorBannerState.getValue();
                                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(list);
                                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(walkUpListModelWrapperBuildModelWrapper);
                                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(p0Var);
                                        anonymousClass1.L$5 = null;
                                        anonymousClass1.I$0 = 0;
                                        anonymousClass1.label = 5;
                                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release2, value2, anonymousClass1) != coroutine_suspended) {
                                            singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                            hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                            anonymousClass1.L$2 = null;
                                            anonymousClass1.L$3 = null;
                                            anonymousClass1.L$4 = null;
                                            anonymousClass1.L$5 = null;
                                            anonymousClass1.label = 7;
                                            if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                }
                            } else {
                                singleLiveEventMediatorM180getStateLiveData$dinecheckin_release = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                value = WalkUpListFragmentViewModel.this.errorBannerState.getValue();
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                anonymousClass1.label = 6;
                                if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release, value, anonymousClass1) != coroutine_suspended) {
                                    singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                                    hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                                    anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.L$4 = null;
                                    anonymousClass1.L$5 = null;
                                    anonymousClass1.label = 7;
                                    if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                        }
                        return coroutine_suspended;
                    case 3:
                        cVarR = (p.c) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        anonymousClass1 = this;
                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                        hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 7;
                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 4:
                        walkUpListModelWrapper = (WalkUpListModelWrapper) this.L$5;
                        walkUpListFragmentViewModel4 = (WalkUpListFragmentViewModel) this.L$4;
                        cVar = (p.c) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        anonymousClass1 = this;
                        walkUpListFragmentViewModel4.walkUpListScreenAnalyticsManager.trackState(walkUpListModelWrapper.getWalkUpListItemDAModelItems(), walkUpListFragmentViewModel4.affiliations);
                        cVarR = cVar;
                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                        hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 7;
                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 5:
                        cVarR = (p.c) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        anonymousClass1 = this;
                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                        hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 7;
                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 6:
                        cVarR = (p.c) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        anonymousClass1 = this;
                        singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                        hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(cVarR);
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.L$5 = null;
                        anonymousClass1.label = 7;
                        if (LiveDataExtKt.sendValue(singleLiveEventMediatorM180getStateLiveData$dinecheckin_release4, hideProgressWheel, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 7:
                    case 8:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    case 9:
                        th = (Throwable) this.L$1;
                        ResultKt.throwOnFailure(obj);
                        anonymousClass1 = this;
                        SingleLiveEventMediator<WalkUpListState> singleLiveEventMediatorM180getStateLiveData$dinecheckin_release8 = WalkUpListFragmentViewModel.this.m180getStateLiveData$dinecheckin_release();
                        WalkUpListState.HideProgressWheel hideProgressWheel3 = WalkUpListState.HideProgressWheel.INSTANCE;
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(th);
                        anonymousClass1.label = 10;
                        break;
                    case 10:
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th3) {
                th = th3;
                anonymousClass1 = this;
            }
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$onLocationServicesDisabled$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel", f = "WalkUpListFragmentViewModel.kt", i = {0, 0, 1, 1}, l = {451, 452}, m = "onLocationServicesDisabled", n = {"$this$onLocationServicesDisabled_u24lambda_u240", "$i$a$-with-WalkUpListFragmentViewModel$onLocationServicesDisabled$2", "$this$onLocationServicesDisabled_u24lambda_u240", "$i$a$-with-WalkUpListFragmentViewModel$onLocationServicesDisabled$2"}, s = {"L$0", "I$0", "L$0", "I$0"}, v = 1)
    static final class C00551 extends ContinuationImpl {
        int I$0;
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00551(Continuation<? super C00551> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return WalkUpListFragmentViewModel.this.onLocationServicesDisabled(this);
        }
    }

    @Inject
    public WalkUpListFragmentViewModel(@NotNull WalkUpListActivityNavigator walkUpListActivityNavigator, @Named(CheckInConstantsKt.SYNCHRONOUS_FACILITY_MANAGER_INJECT_PARAM) @NotNull p pVar, @NotNull l lVar, @NotNull FacilityFacetUtil facilityFacetUtil, @NotNull DiningReservationWalkUpManager diningReservationWalkUpManager, @NotNull DineReservationDataProvider dineReservationDataProvider, @NotNull LiveConfigurations liveConfigurations, @NotNull WalkUpAnalyticsHelper walkUpAnalyticsHelper, @NotNull WalkUpListScreenAnalyticsManager walkUpListScreenAnalyticsManager, @NotNull DestinationCode destinationCode, @NotNull DineCheckInConfiguration dineCheckInConfiguration, @NotNull DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder, @NotNull DineCheckInCopyProvider dineCheckInCopyProvider, @NotNull WalkUpListUseCases walkUpListUseCases, @NotNull DispatcherProvider dispatcherProvider) {
        Intrinsics.checkNotNullParameter(walkUpListActivityNavigator, "navigator");
        Intrinsics.checkNotNullParameter(pVar, "syncFacilityManager");
        Intrinsics.checkNotNullParameter(lVar, "locationMonitor");
        Intrinsics.checkNotNullParameter(facilityFacetUtil, "dineFacilityFacetUtil");
        Intrinsics.checkNotNullParameter(diningReservationWalkUpManager, "diningReservationWalkUpManager");
        Intrinsics.checkNotNullParameter(dineReservationDataProvider, "dineReservationDataProvider");
        Intrinsics.checkNotNullParameter(liveConfigurations, "liveConfigurations");
        Intrinsics.checkNotNullParameter(walkUpAnalyticsHelper, "walkUpAnalyticsHelper");
        Intrinsics.checkNotNullParameter(walkUpListScreenAnalyticsManager, "walkUpListScreenAnalyticsManager");
        Intrinsics.checkNotNullParameter(destinationCode, "destinationCode");
        Intrinsics.checkNotNullParameter(dineCheckInConfiguration, "dineCheckInConfiguration");
        Intrinsics.checkNotNullParameter(dineCheckInGeolocationEventRecorder, "geolocationEventRecorder");
        Intrinsics.checkNotNullParameter(dineCheckInCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(walkUpListUseCases, "walkUpListUseCases");
        Intrinsics.checkNotNullParameter(dispatcherProvider, "dispatcherProvider");
        this.navigator = walkUpListActivityNavigator;
        this.syncFacilityManager = pVar;
        this.locationMonitor = lVar;
        this.dineFacilityFacetUtil = facilityFacetUtil;
        this.diningReservationWalkUpManager = diningReservationWalkUpManager;
        this.dineReservationDataProvider = dineReservationDataProvider;
        this.liveConfigurations = liveConfigurations;
        this.walkUpAnalyticsHelper = walkUpAnalyticsHelper;
        this.walkUpListScreenAnalyticsManager = walkUpListScreenAnalyticsManager;
        this.destinationCode = destinationCode;
        this.dineCheckInConfiguration = dineCheckInConfiguration;
        this.geolocationEventRecorder = dineCheckInGeolocationEventRecorder;
        this.copyProvider = dineCheckInCopyProvider;
        this.walkUpListUseCases = walkUpListUseCases;
        this.dispatcherProvider = dispatcherProvider;
        this.stateLiveData = new SingleLiveEventMediator<>();
        this.lookUpFacilities = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.list.g
            public final Object invoke() {
                return WalkUpListFragmentViewModel.lookUpFacilities$lambda$0();
            }
        });
        this.currentLocation = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.list.h
            public final Object invoke() {
                return WalkUpListFragmentViewModel.currentLocation$lambda$0(this.a);
            }
        });
        r0<Integer> r0Var = new r0<>();
        this.fetchWaitTimesRequest = r0Var;
        m0<com.disney.wdpro.facilityui.event.i> m0VarI = q1.i(r0Var, new Function1() { // from class: com.disney.wdpro.dinecheckin.walkup.list.i
            public final Object invoke(Object obj) {
                return WalkUpListFragmentViewModel.fetchWaitTimesLiveData$lambda$0(this.a, (Integer) obj);
            }
        });
        this.fetchWaitTimesLiveData = m0VarI;
        WalkUpListFragmentViewModel$waitTimesObserver$1 walkUpListFragmentViewModel$waitTimesObserver$1 = new WalkUpListFragmentViewModel$waitTimesObserver$1(this);
        this.waitTimesObserver = walkUpListFragmentViewModel$waitTimesObserver$1;
        this.errorBannerState = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.list.j
            public final Object invoke() {
                return WalkUpListFragmentViewModel.errorBannerState$lambda$0(this.a);
            }
        });
        this.detailBaseParty = LazyKt.lazy(new Function0() { // from class: com.disney.wdpro.dinecheckin.walkup.list.k
            public final Object invoke() {
                return WalkUpListFragmentViewModel.detailBaseParty$lambda$0(this.a);
            }
        });
        m0VarI.observeForever(walkUpListFragmentViewModel$waitTimesObserver$1);
    }

    private final String buildFacetString(String priceRange, String cuisineType) {
        return priceRange + ", " + cuisineType;
    }

    private final WalkUpListModelWrapper buildLocationServicesModel() {
        return new WalkUpListModelWrapper(null, null, null, new LocationServicesRecyclerModel(this.copyProvider.getLocationServicesDisabledTitle(), this.copyProvider.getLocationServicesDisabledSubtitle(), true, true), 7, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WalkUpListModelWrapper buildModelWrapper(List<? extends x> locations) {
        WaitTimeInfo waitTimeInfoSortedWith;
        WaitTimeStatus waitTimeStatusMinWaitTime;
        List<? extends x> list = locations;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            x xVar = (x) it.next();
            Coordinates walkUpCoordinates = LocationSettingsResponseExtKt.getWalkUpCoordinates(this.locationSettings, xVar);
            String strE = y.e(xVar.getId());
            LocationSettingsResponse locationSettingsResponse = this.locationSettings;
            WalkUpSettings effectiveWalkUpSettings = locationSettingsResponse != null ? LocationSettingsResponseExtKt.getEffectiveWalkUpSettings(locationSettingsResponse, strE) : null;
            if (GeneralExtKt.isValidPartySize(this.selectedPartySize)) {
                com.disney.wdpro.facilityui.event.i iVar = this.waitTimesEvent;
                waitTimeInfoSortedWith = iVar != null ? iVar.i(xVar.getId()) : null;
                Integer num = this.selectedPartySize;
                waitTimeStatusMinWaitTime = GeneralExtKt.waitTimeForPartySize(waitTimeInfoSortedWith, num != null ? num.intValue() : this.copyProvider.getDefaultPartySize(), this.copyProvider.getMaxWaitTimeInMinutes());
            } else {
                com.disney.wdpro.facilityui.event.i iVar2 = this.waitTimesEvent;
                waitTimeStatusMinWaitTime = GeneralExtKt.minWaitTime(iVar2 != null ? iVar2.i(xVar.getId()) : null, this.copyProvider.getMaxWaitTimeInMinutes());
            }
            Location location = (Location) this.currentLocation.getValue();
            arrayList.add(new WalkUpLocation(xVar, location != null ? tq.a.b(walkUpCoordinates, tq.a.f(location)) : Float.MAX_VALUE, waitTimeStatusMinWaitTime, effectiveWalkUpSettings));
        }
        SplitWalkUpLocationsByGeofenceUseCase splitWalkUpLocationsByGeofenceUseCase = this.walkUpListUseCases.getSplitWalkUpLocationsByGeofenceUseCase();
        LocationSettingsResponse locationSettingsResponse2 = this.locationSettings;
        Map<SplitWalkUpLocationsByGeofenceUseCase.FacilitySection, List<WalkUpLocation>> mapInvoke = splitWalkUpLocationsByGeofenceUseCase.invoke(arrayList, locationSettingsResponse2 != null ? locationSettingsResponse2.getWalkupSettings() : null);
        List<WalkUpLocation> list2 = mapInvoke.get(SplitWalkUpLocationsByGeofenceUseCase.FacilitySection.NEAR_ME);
        List<WalkUpLocation> listSortedWith = list2 != null ? CollectionsKt.sortedWith(list2, new Comparator() { // from class: com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$buildModelWrapper$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((WalkUpLocation) t).getDistanceInMeters()), Float.valueOf(((WalkUpLocation) t2).getDistanceInMeters()));
            }
        }) : null;
        List<WalkUpLocation> list3 = mapInvoke.get(SplitWalkUpLocationsByGeofenceUseCase.FacilitySection.FAR_AWAY);
        List listSortedWith2 = list3 != null ? CollectionsKt.sortedWith(list3, new Comparator() { // from class: com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$buildModelWrapper$$inlined$sortedBy$2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(Float.valueOf(((WalkUpLocation) t).getDistanceInMeters()), Float.valueOf(((WalkUpLocation) t2).getDistanceInMeters()));
            }
        }) : null;
        List<WalkUpLocation> list4 = mapInvoke.get(SplitWalkUpLocationsByGeofenceUseCase.FacilitySection.UNAVAILABLE);
        waitTimeInfoSortedWith = list4 != null ? CollectionsKt.sortedWith(list4, new Comparator() { // from class: com.disney.wdpro.dinecheckin.walkup.list.WalkUpListFragmentViewModel$buildModelWrapper$$inlined$sortedBy$3
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((WalkUpLocation) t).getFinderItem().getName(), ((WalkUpLocation) t2).getFinderItem().getName());
            }
        }) : null;
        String availableToJoinSectionHeader = this.copyProvider.getAvailableToJoinSectionHeader();
        if (listSortedWith == null) {
            listSortedWith = CollectionsKt.emptyList();
        }
        WalkUpListStickyHeaderDA.Model model = new WalkUpListStickyHeaderDA.Model(AdapterConstants.NEAR_ME_LOCATIONS_VIEW_TYPE, availableToJoinSectionHeader, buildNearMeLocations$dinecheckin_release(listSortedWith));
        String tooFarAwaySectionHeader = this.copyProvider.getTooFarAwaySectionHeader();
        if (listSortedWith2 == null) {
            listSortedWith2 = CollectionsKt.emptyList();
        }
        WalkUpListStickyHeaderDA.Model model2 = new WalkUpListStickyHeaderDA.Model(AdapterConstants.FAR_AWAY_LOCATIONS_VIEW_TYPE, tooFarAwaySectionHeader, buildOtherLocations$dinecheckin_release$default(this, listSortedWith2, this.copyProvider.getTooFarAwaySectionHeader(), false, 4, null));
        String unavailableSectionHeader = this.copyProvider.getUnavailableSectionHeader();
        if (waitTimeInfoSortedWith == null) {
            waitTimeInfoSortedWith = CollectionsKt.emptyList();
        }
        return new WalkUpListModelWrapper(model, model2, new WalkUpListStickyHeaderDA.Model(AdapterConstants.OTHER_LOCATIONS_VIEW_TYPE, unavailableSectionHeader, buildOtherLocations$dinecheckin_release(waitTimeInfoSortedWith, this.copyProvider.getUnavailableSectionHeader(), true)), null, 8, null);
    }

    public static /* synthetic */ List buildOtherLocations$dinecheckin_release$default(WalkUpListFragmentViewModel walkUpListFragmentViewModel, List list, String str, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return walkUpListFragmentViewModel.buildOtherLocations$dinecheckin_release(list, str, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Location currentLocation$lambda$0(WalkUpListFragmentViewModel walkUpListFragmentViewModel) {
        return com.disney.wdpro.commons.monitor.l.getLastLocation(walkUpListFragmentViewModel.locationMonitor, walkUpListFragmentViewModel.dineCheckInConfiguration, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String detailBaseParty$lambda$0(WalkUpListFragmentViewModel walkUpListFragmentViewModel) {
        LiveConfigurations liveConfigurations = walkUpListFragmentViewModel.liveConfigurations;
        ExperienceInfo.Strings.KeyBuilder finderDetailBaseParty = new ExperienceInfo.Strings.KeyBuilder().getFinderDetailBaseParty();
        Intrinsics.checkNotNullExpressionValue(finderDetailBaseParty, "getFinderDetailBaseParty(...)");
        return liveConfigurations.getFinderStringByKey(finderDetailBaseParty);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WalkUpListState.DisplayErrorBanner errorBannerState$lambda$0(WalkUpListFragmentViewModel walkUpListFragmentViewModel) {
        return new WalkUpListState.DisplayErrorBanner(walkUpListFragmentViewModel.copyProvider.getWalkUpErrorMessage(), walkUpListFragmentViewModel.copyProvider.getWalkUpErrorTitle());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final m0 fetchWaitTimesLiveData$lambda$0(WalkUpListFragmentViewModel walkUpListFragmentViewModel, Integer num) {
        return walkUpListFragmentViewModel.syncFacilityManager.l();
    }

    private final WalkUpStatus getFacilityStatusNearMeLocations(WaitTimeStatus waitTimeStatus) {
        WalkUpStatus walkUpStatus;
        return (waitTimeStatus == null || (walkUpStatus = WalkUpStatus.AVAILABLE) == null) ? WalkUpStatus.UNAVAILABLE : walkUpStatus;
    }

    private final WalkUpStatus getFacilityStatusOtherLocations(WaitTimeStatus waitTimeStatus) {
        WalkUpStatus walkUpStatus;
        return (waitTimeStatus == null || (walkUpStatus = WalkUpStatus.OUT_OF_REACH) == null) ? WalkUpStatus.UNAVAILABLE : walkUpStatus;
    }

    public static /* synthetic */ void getWaitTimesEvent$annotations() {
    }

    public static /* synthetic */ void getWaitTimesSnapshotLocked$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List lookUpFacilities$lambda$0() {
        return CollectionsKt.listOf(new Facility.FacilityDataType[]{Facility.FacilityDataType.DINING, Facility.FacilityDataType.DINING_EVENT});
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006e, code lost:
    
        if (com.disney.wdpro.commons.monitor.LiveDataExtKt.sendValue(r2, r6, r0) == r1) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onLocationServicesDisabled(Continuation<? super Unit> continuation) {
        C00551 c00551;
        SingleLiveEventMediator<WalkUpListState> singleLiveEventMediator;
        int i;
        if (continuation instanceof C00551) {
            c00551 = (C00551) continuation;
            int i2 = c00551.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c00551.label = i2 - Integer.MIN_VALUE;
            } else {
                c00551 = new C00551(continuation);
            }
        } else {
            c00551 = new C00551(continuation);
        }
        Object obj = c00551.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c00551.label;
        if (i3 != 0) {
            if (i3 == 1) {
                i = c00551.I$0;
                singleLiveEventMediator = (SingleLiveEventMediator) c00551.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        ResultKt.throwOnFailure(obj);
        singleLiveEventMediator = this.stateLiveData;
        WalkUpListState.DisplayLocationPermission displayLocationPermission = new WalkUpListState.DisplayLocationPermission(buildLocationServicesModel());
        c00551.L$0 = singleLiveEventMediator;
        i = 0;
        c00551.I$0 = 0;
        c00551.label = 1;
        if (LiveDataExtKt.sendValue(singleLiveEventMediator, displayLocationPermission, c00551) != coroutine_suspended) {
        }
        return coroutine_suspended;
        WalkUpListState.HideProgressWheel hideProgressWheel = WalkUpListState.HideProgressWheel.INSTANCE;
        c00551.L$0 = SpillingKt.nullOutSpilledVariable(singleLiveEventMediator);
        c00551.I$0 = i;
        c00551.label = 2;
    }

    public static /* synthetic */ void startFlow$default(WalkUpListFragmentViewModel walkUpListFragmentViewModel, boolean z, Integer num, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        walkUpListFragmentViewModel.startFlow(z, num);
    }

    private final WalkUpListItemDA.Model toWalkUpListItemModel(x xVar, String str, WalkUpStatus walkUpStatus, WaitTimeStatus waitTimeStatus, String str2, String str3, String str4) {
        String basedOnPartySize;
        String id = xVar.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        String name = xVar.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String ancestorLandAndPark = FinderExtKt.getAncestorLandAndPark(xVar);
        if (GeneralExtKt.isValidPartySize(this.selectedPartySize)) {
            DineCheckInCopyProvider dineCheckInCopyProvider = this.copyProvider;
            Integer num = this.selectedPartySize;
            basedOnPartySize = dineCheckInCopyProvider.formatBasedOnPartySize(num != null ? num.intValue() : 0);
        } else {
            basedOnPartySize = (String) this.detailBaseParty.getValue();
            if (basedOnPartySize == null) {
                basedOnPartySize = "";
            }
        }
        return new WalkUpListItemDA.Model(id, name, ancestorLandAndPark, str, waitTimeStatus, str2, basedOnPartySize, walkUpStatus, str3, str4);
    }

    static /* synthetic */ WalkUpListItemDA.Model toWalkUpListItemModel$default(WalkUpListFragmentViewModel walkUpListFragmentViewModel, x xVar, String str, WalkUpStatus walkUpStatus, WaitTimeStatus waitTimeStatus, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            str3 = null;
        }
        return walkUpListFragmentViewModel.toWalkUpListItemModel(xVar, str, walkUpStatus, waitTimeStatus, str2, str3, str4);
    }

    @NotNull
    public final List<com.disney.wdpro.commons.adapter.g> buildNearMeLocations$dinecheckin_release(@NotNull List<WalkUpLocation> locationsNearMe) {
        WaitTimeStatus waitTimeStatusMinWaitTime;
        Intrinsics.checkNotNullParameter(locationsNearMe, "locationsNearMe");
        ArrayList arrayList = new ArrayList();
        if (locationsNearMe.isEmpty()) {
            WalkUpAnalyticsHelper.trackNoRestaurantsNearbyAtThisTimeUserAlert$default(this.walkUpAnalyticsHelper, this.copyProvider.getAvailableToJoinSectionHeader(), this.copyProvider.getNoNearRestaurants(), 0, this.affiliations, 4, null);
            arrayList.add(new EmptyWalkUpListDA.Model(this.copyProvider.getNoNearRestaurants()));
            return arrayList;
        }
        for (WalkUpLocation walkUpLocation : locationsNearMe) {
            String cuisineTypesString = this.dineFacilityFacetUtil.getCuisineTypesString(walkUpLocation.getFinderItem());
            String displaySymbolPriceRange = this.dineFacilityFacetUtil.getDisplaySymbolPriceRange(walkUpLocation.getFinderItem());
            WalkUpSettings walkupSettings = null;
            if (GeneralExtKt.isValidPartySize(this.selectedPartySize)) {
                com.disney.wdpro.facilityui.event.i iVar = this.waitTimesEvent;
                WaitTimeInfo waitTimeInfoI = iVar != null ? iVar.i(walkUpLocation.getFinderItem().getId()) : null;
                Integer num = this.selectedPartySize;
                waitTimeStatusMinWaitTime = GeneralExtKt.waitTimeForPartySize(waitTimeInfoI, num != null ? num.intValue() : this.copyProvider.getDefaultPartySize(), this.copyProvider.getMaxWaitTimeInMinutes());
            } else {
                com.disney.wdpro.facilityui.event.i iVar2 = this.waitTimesEvent;
                waitTimeStatusMinWaitTime = GeneralExtKt.minWaitTime(iVar2 != null ? iVar2.i(walkUpLocation.getFinderItem().getId()) : null, this.copyProvider.getMaxWaitTimeInMinutes());
            }
            WaitTimeStatus waitTimeStatus = waitTimeStatusMinWaitTime;
            GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase = this.walkUpListUseCases.getGetWalkUpWaitTimeTextUseCase();
            WalkUpSettings effectiveWalkUpSettings = walkUpLocation.getEffectiveWalkUpSettings();
            if (effectiveWalkUpSettings == null) {
                LocationSettingsResponse locationSettingsResponse = this.locationSettings;
                if (locationSettingsResponse != null) {
                    walkupSettings = locationSettingsResponse.getWalkupSettings();
                }
            } else {
                walkupSettings = effectiveWalkUpSettings;
            }
            WalkUpListFragmentViewModel walkUpListFragmentViewModel = this;
            arrayList.add(walkUpListFragmentViewModel.toWalkUpListItemModel(walkUpLocation.getFinderItem(), this.buildFacetString(displaySymbolPriceRange, cuisineTypesString), this.getFacilityStatusNearMeLocations(waitTimeStatus), waitTimeStatus, getWalkUpWaitTimeTextUseCase.invoke(walkupSettings, walkUpLocation.getWaitTimeInMinutes(), Float.valueOf(walkUpLocation.getDistanceInMeters())).toString(), walkUpLocation.getFinderItem().getSmallImageUrl(), this.copyProvider.getAvailableToJoinSectionHeader()));
            this = walkUpListFragmentViewModel;
        }
        return arrayList;
    }

    @NotNull
    public final List<com.disney.wdpro.commons.adapter.g> buildOtherLocations$dinecheckin_release(@NotNull List<WalkUpLocation> locations, @NotNull String headerSection, boolean withFooter) {
        Intrinsics.checkNotNullParameter(locations, "locations");
        String str = headerSection;
        Intrinsics.checkNotNullParameter(str, "headerSection");
        ArrayList arrayList = new ArrayList();
        if (locations.isEmpty()) {
            arrayList.add(new EmptyWalkUpListDA.Model(this.copyProvider.getNoOtherRestaurants()));
        } else {
            for (WalkUpLocation walkUpLocation : locations) {
                String cuisineTypesString = this.dineFacilityFacetUtil.getCuisineTypesString(walkUpLocation.getFinderItem());
                String displaySymbolPriceRange = this.dineFacilityFacetUtil.getDisplaySymbolPriceRange(walkUpLocation.getFinderItem());
                com.disney.wdpro.facilityui.event.i iVar = this.waitTimesEvent;
                WalkUpSettings walkupSettings = null;
                WaitTimeStatus waitTimeStatusMinWaitTime = GeneralExtKt.minWaitTime(iVar != null ? iVar.i(walkUpLocation.getFinderItem().getId()) : null, this.copyProvider.getMaxWaitTimeInMinutes());
                GetWalkUpWaitTimeTextUseCase getWalkUpWaitTimeTextUseCase = this.walkUpListUseCases.getGetWalkUpWaitTimeTextUseCase();
                WalkUpSettings effectiveWalkUpSettings = walkUpLocation.getEffectiveWalkUpSettings();
                if (effectiveWalkUpSettings == null) {
                    LocationSettingsResponse locationSettingsResponse = this.locationSettings;
                    if (locationSettingsResponse != null) {
                        walkupSettings = locationSettingsResponse.getWalkupSettings();
                    }
                } else {
                    walkupSettings = effectiveWalkUpSettings;
                }
                arrayList.add(toWalkUpListItemModel(walkUpLocation.getFinderItem(), buildFacetString(displaySymbolPriceRange, cuisineTypesString), getFacilityStatusOtherLocations(waitTimeStatusMinWaitTime), waitTimeStatusMinWaitTime, getWalkUpWaitTimeTextUseCase.invoke(walkupSettings, walkUpLocation.getWaitTimeInMinutes(), Float.valueOf(walkUpLocation.getDistanceInMeters())).toString(), walkUpLocation.getFinderItem().getSmallImageUrl(), str));
                str = headerSection;
            }
        }
        if (withFooter) {
            arrayList.add(new CheckInTextViewBinder.Model(this.copyProvider.getWalkUpListFooterDisclaimer(), null, Float.valueOf(12.0f), false, null, 26, null));
            arrayList.add(new EmptyViewBinder.Model(ViewExtKt.dpToPx(35)));
        }
        return arrayList;
    }

    public final void fetchRestaurantList() {
        this.numAvailableFacilities = 0;
        kotlinx.coroutines.i.d(s1.a(this), this.dispatcherProvider.io(), (kotlinx.coroutines.r0) null, new AnonymousClass1(null), 2, (Object) null);
    }

    @NotNull
    /* JADX INFO: renamed from: getStateLiveData$dinecheckin_release, reason: collision with other method in class */
    public final SingleLiveEventMediator<WalkUpListState> m180getStateLiveData$dinecheckin_release() {
        return this.stateLiveData;
    }

    @Nullable
    public final com.disney.wdpro.facilityui.event.i getWaitTimesEvent() {
        return this.waitTimesEvent;
    }

    public final boolean getWaitTimesSnapshotLocked() {
        return this.waitTimesSnapshotLocked;
    }

    public final void handleWaitTimesEvent$dinecheckin_release(@Nullable com.disney.wdpro.facilityui.event.i event) {
        if (this.waitTimesSnapshotLocked) {
            return;
        }
        if (event == null || !event.p()) {
            if (event != null) {
                this.stateLiveData.setValue((WalkUpListState) this.errorBannerState.getValue());
            }
        } else {
            this.waitTimesEvent = event;
            this.waitTimesSnapshotLocked = true;
            fetchRestaurantList();
        }
    }

    public void onCleared() {
        this.fetchWaitTimesLiveData.removeObserver(this.waitTimesObserver);
        super.onCleared();
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemDA.Actions
    public void onJoinWalkUpListClicked(@NotNull WalkUpListItemDA.Model model, @NotNull String ctaButton) {
        com.google.common.base.p waitMinutes;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(ctaButton, "ctaButton");
        this.navigator.navigateToWaitTimeScreen(model.getFacilityId(), 0);
        WalkUpListScreenAnalyticsManager walkUpListScreenAnalyticsManager = this.walkUpListScreenAnalyticsManager;
        String headerSection = model.getHeaderSection();
        String facilityId = model.getFacilityId();
        String locationName = model.getLocationName();
        WaitTimeStatus waitTimeStatus = model.getWaitTimeStatus();
        walkUpListScreenAnalyticsManager.trackModuleClickActionWalkUpListItem(headerSection, facilityId, locationName, (waitTimeStatus == null || (waitMinutes = waitTimeStatus.getWaitMinutes()) == null) ? null : (Integer) waitMinutes.h(), ctaButton, this.affiliations);
    }

    @Override // com.disney.wdpro.dinecheckin.walkup.list.adapter.WalkUpListItemDA.Actions
    public void onRestaurantClicked(@NotNull WalkUpListItemDA.Model model) {
        com.google.common.base.p waitMinutes;
        Intrinsics.checkNotNullParameter(model, "model");
        this.navigator.navigateToRestaurantDetailScreen(model.getFacilityId());
        WalkUpListScreenAnalyticsManager walkUpListScreenAnalyticsManager = this.walkUpListScreenAnalyticsManager;
        String headerSection = model.getHeaderSection();
        String facilityId = model.getFacilityId();
        String locationName = model.getLocationName();
        WaitTimeStatus waitTimeStatus = model.getWaitTimeStatus();
        WalkUpListScreenAnalyticsManager.trackModuleClickActionWalkUpListItem$default(walkUpListScreenAnalyticsManager, headerSection, facilityId, locationName, (waitTimeStatus == null || (waitMinutes = waitTimeStatus.getWaitMinutes()) == null) ? null : (Integer) waitMinutes.h(), null, this.affiliations, 16, null);
    }

    public final void recordPermissionDeniedEvent() {
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.PermissionDenied(null, null, null, 7, null));
    }

    public final void recordPermissionDisabledEvent() {
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.LocationDisabled(null, null, null, 7, null));
    }

    public final void recordPermissionEnabledEvent() {
        this.geolocationEventRecorder.locationServices(new DineCheckInGeolocationEventRecorder.LocationServices.LocationEnabled(null, null, null, 7, null));
    }

    @Override // com.disney.wdpro.dinecheckin.dine.adapter.da.LocationServicesDA.ActionListener
    public void requestPermission() {
        this.stateLiveData.setValue(WalkUpListState.RequestLocationPermission.INSTANCE);
        this.walkUpAnalyticsHelper.trackEnableLocationServices();
    }

    public final void setWaitTimesEvent(@Nullable com.disney.wdpro.facilityui.event.i iVar) {
        this.waitTimesEvent = iVar;
    }

    public final void setWaitTimesSnapshotLocked(boolean z) {
        this.waitTimesSnapshotLocked = z;
    }

    public final void startFlow(boolean isLocationPermissionGranted, @Nullable Integer partySize) {
        this.waitTimesSnapshotLocked = false;
        this.selectedPartySize = partySize;
        this.isLocationPermissionGranted = isLocationPermissionGranted;
        this.stateLiveData.setValue(WalkUpListState.DisplayProgressWheel.INSTANCE);
        r0<Integer> r0Var = this.fetchWaitTimesRequest;
        Integer num = (Integer) r0Var.getValue();
        r0Var.setValue(Integer.valueOf((num != null ? num.intValue() : 0) + 1));
        com.disney.wdpro.facilityui.event.i iVar = (com.disney.wdpro.facilityui.event.i) this.fetchWaitTimesLiveData.getValue();
        if (iVar != null) {
            handleWaitTimesEvent$dinecheckin_release(iVar);
        }
    }

    public final void trackUserAlertAction(@NotNull String errorTitle, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(errorTitle, "errorTitle");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.walkUpAnalyticsHelper.trackUserAlert(errorTitle, errorMessage, this.affiliations);
    }

    @NotNull
    public final m0<WalkUpListState> getStateLiveData$dinecheckin_release() {
        return this.stateLiveData;
    }

    public /* synthetic */ WalkUpListFragmentViewModel(WalkUpListActivityNavigator walkUpListActivityNavigator, p pVar, l lVar, FacilityFacetUtil facilityFacetUtil, DiningReservationWalkUpManager diningReservationWalkUpManager, DineReservationDataProvider dineReservationDataProvider, LiveConfigurations liveConfigurations, WalkUpAnalyticsHelper walkUpAnalyticsHelper, WalkUpListScreenAnalyticsManager walkUpListScreenAnalyticsManager, DestinationCode destinationCode, DineCheckInConfiguration dineCheckInConfiguration, DineCheckInGeolocationEventRecorder dineCheckInGeolocationEventRecorder, DineCheckInCopyProvider dineCheckInCopyProvider, WalkUpListUseCases walkUpListUseCases, DispatcherProvider dispatcherProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(walkUpListActivityNavigator, pVar, lVar, facilityFacetUtil, diningReservationWalkUpManager, dineReservationDataProvider, liveConfigurations, walkUpAnalyticsHelper, walkUpListScreenAnalyticsManager, destinationCode, dineCheckInConfiguration, dineCheckInGeolocationEventRecorder, dineCheckInCopyProvider, walkUpListUseCases, (i & 16384) != 0 ? new DefaultDispatcherProvider() : dispatcherProvider);
    }
}
