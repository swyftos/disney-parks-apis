package com.disney.wdpro.transportation.car_finder_ui.detail;

import androidx.lifecycle.d0;
import androidx.lifecycle.m0;
import androidx.lifecycle.r1;
import androidx.lifecycle.s1;
import com.disney.wdpro.commons.monitor.v;
import com.disney.wdpro.transportation.car_finder_ui.data.LocationRepository;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.CarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GarageModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.GuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LevelModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.LocationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkListCopiesModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.ParkingStatus;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.SavedParkInformationModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.model.SectionModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetCarFinderModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetFacility;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetGuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.GetParkModel;
import com.disney.wdpro.transportation.car_finder_ui.domain.usecase.SaveGuestParkingModel;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorAnalyticsUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.CarLocatorNewRelicUtils;
import com.disney.wdpro.transportation.car_finder_ui.util.Result;
import com.disney.wdpro.transportation.car_finder_ui.util.TransformationUtilsKt;
import com.disney.wdpro.transportation.car_finder_ui.util.ValidationUtilsKt;
import gp.x;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes29.dex */
@Metadata(d1 = {"\u0000¾\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b<\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u009e\u00012\u00020\u00012\u00020\u0002:\u0006\u009f\u0001 \u0001\u009e\u0001BQ\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010\u001eJ!\u0010$\u001a\u00020#2\u0010\b\u0002\u0010\"\u001a\n\u0018\u00010 j\u0004\u0018\u0001`!H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u001cH\u0002¢\u0006\u0004\b)\u0010\u001eJ=\u0010/\u001a\u00020\u00192\b\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010-\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020&2\b\u00102\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\b3\u00104JZ\u0010<\u001a\u00020\u001c2%\u00108\u001a!\u0012\u0017\u0012\u00150 j\u0002`!¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(\"\u0012\u0004\u0012\u00020\u001c052!\u0010;\u001a\u001d\u0012\u0013\u0012\u001109¢\u0006\f\b6\u0012\b\b7\u0012\u0004\b\b(:\u0012\u0004\u0012\u00020\u001c05H\u0082@¢\u0006\u0004\b<\u0010=J\u0011\u0010>\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010C\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u000109H\u0001¢\u0006\u0004\bA\u0010BJ\u0019\u0010F\u001a\u00020\u001c2\b\u0010+\u001a\u0004\u0018\u00010*H\u0001¢\u0006\u0004\bD\u0010EJ\u0017\u0010K\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020GH\u0001¢\u0006\u0004\bI\u0010JJ\u0017\u0010O\u001a\u00020\u001c2\u0006\u0010L\u001a\u00020&H\u0001¢\u0006\u0004\bM\u0010NJ\u0017\u0010T\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020PH\u0001¢\u0006\u0004\bR\u0010SJ\u0015\u0010V\u001a\u00020\u001c2\u0006\u0010U\u001a\u00020\u0017¢\u0006\u0004\bV\u0010WJ\u0015\u0010Y\u001a\u00020\u001c2\u0006\u0010X\u001a\u00020\u0017¢\u0006\u0004\bY\u0010WJ\u0015\u0010Z\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u0017¢\u0006\u0004\bZ\u0010WJ\u0017\u0010[\u001a\u00020\u001c2\b\u0010-\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b[\u0010WJ\u0015\u0010]\u001a\u00020\u001c2\u0006\u0010\\\u001a\u00020\u0017¢\u0006\u0004\b]\u0010WJ\r\u0010^\u001a\u00020\u001c¢\u0006\u0004\b^\u0010\u001eJ\r\u0010_\u001a\u00020\u001c¢\u0006\u0004\b_\u0010\u001eJ\r\u0010`\u001a\u00020\u001c¢\u0006\u0004\b`\u0010\u001eJ\r\u0010a\u001a\u00020\u001c¢\u0006\u0004\ba\u0010\u001eJ\r\u0010b\u001a\u00020\u001c¢\u0006\u0004\bb\u0010\u001eJ\u0015\u0010d\u001a\u00020\u001c2\u0006\u0010c\u001a\u00020\u0017¢\u0006\u0004\bd\u0010WJ\r\u0010e\u001a\u00020\u001c¢\u0006\u0004\be\u0010\u001eJ\r\u0010f\u001a\u00020\u001c¢\u0006\u0004\bf\u0010\u001eJ\r\u0010g\u001a\u00020\u001c¢\u0006\u0004\bg\u0010\u001eJ\r\u0010h\u001a\u00020\u001c¢\u0006\u0004\bh\u0010\u001eJ\u0015\u0010i\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\bi\u0010WJ\u0017\u0010j\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u000109¢\u0006\u0004\bj\u0010BJ)\u0010k\u001a\u00020\u001c2\b\u0010@\u001a\u0004\u0018\u0001092\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\u0017¢\u0006\u0004\bk\u0010lJ\r\u0010m\u001a\u00020\u001c¢\u0006\u0004\bm\u0010\u001eJ\r\u0010n\u001a\u00020\u001c¢\u0006\u0004\bn\u0010\u001eJ\u0017\u0010p\u001a\u00020\u001c2\b\u0010o\u001a\u0004\u0018\u000101¢\u0006\u0004\bp\u0010qJ\r\u0010r\u001a\u00020\u001c¢\u0006\u0004\br\u0010\u001eJ\r\u0010s\u001a\u00020\u001c¢\u0006\u0004\bs\u0010\u001eJ!\u0010v\u001a\u00020\u001c2\b\u0010t\u001a\u0004\u0018\u00010\u00172\b\u0010u\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\bv\u0010wJ\r\u0010x\u001a\u00020\u001c¢\u0006\u0004\bx\u0010\u001eJ\r\u0010y\u001a\u00020\u001c¢\u0006\u0004\by\u0010\u001eJ\r\u0010z\u001a\u00020\u001c¢\u0006\u0004\bz\u0010\u001eJ\r\u0010{\u001a\u00020\u001c¢\u0006\u0004\b{\u0010\u001eJ\r\u0010|\u001a\u00020\u001c¢\u0006\u0004\b|\u0010\u001eJ!\u0010\u007f\u001a\u00020\u001c2\b\u0010}\u001a\u0004\u0018\u00010\u00172\b\u0010~\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u007f\u0010wJ\u000f\u0010\u0080\u0001\u001a\u00020\u001c¢\u0006\u0005\b\u0080\u0001\u0010\u001eJ\u000f\u0010\u0081\u0001\u001a\u00020\u001c¢\u0006\u0005\b\u0081\u0001\u0010\u001eJ\u000f\u0010\u0082\u0001\u001a\u00020\u001c¢\u0006\u0005\b\u0082\u0001\u0010\u001eJ\u000f\u0010\u0083\u0001\u001a\u00020\u001c¢\u0006\u0005\b\u0083\u0001\u0010\u001eR\u0015\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0004\u0010\u0084\u0001R\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0006\u0010\u0085\u0001R\u0015\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u0086\u0001R\u0015\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\n\u0010\u0087\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\f\u0010\u0088\u0001R\u0015\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u000e\u0010\u0089\u0001R\u0015\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0010\u0010\u008a\u0001R\u0015\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0012\u0010\u008b\u0001R\u0015\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0014\u0010\u008c\u0001R\u001e\u0010\u008e\u0001\u001a\t\u0012\u0004\u0012\u00020\u00190\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0019\u0010@\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b@\u0010\u0090\u0001R\u0019\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b+\u0010\u0091\u0001R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0017\u0010L\u001a\u00020&8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bL\u0010\u0094\u0001R\u0017\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bQ\u0010\u0095\u0001R\u001f\u0010\u0097\u0001\u001a\n\u0012\u0005\u0012\u00030\u0096\u00010\u008d\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u008f\u0001R\u001b\u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\u00190\u0098\u00018F¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u0096\u00010\u0098\u00018F¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009a\u0001¨\u0006¡\u0001"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel;", "Landroidx/lifecycle/r1;", "Landroidx/lifecycle/d0;", "Lcom/disney/wdpro/commons/monitor/v;", "reachabilityMonitor", "Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepository;", "locationRepository", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetFacility;", "getFacility", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetCarFinderModel;", "getCarFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetParkModel;", "getParkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetGuestParkingModel;", "getGuestParkingModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/SaveGuestParkingModel;", "saveGuestParkingModel", "Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils;", "newRelicUtils", "Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorAnalyticsUtils;", "analyticsUtils", "<init>", "(Lcom/disney/wdpro/commons/monitor/v;Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepository;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetFacility;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetCarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetGuestParkingModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/SaveGuestParkingModel;Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils;Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorAnalyticsUtils;)V", "", "parkId", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "callParkModel", "(Ljava/lang/String;)Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "", "reloadHubScreen", "()V", "onTrackAnalytics", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ex", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$Error;", "checkFail", "(Ljava/lang/Exception;)Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$Error;", "", "hasNetworkConnection", "()Z", "loadLocation", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "parkModel", "garageId", "levelId", "sectionId", "onLoadLocation", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "garage", "shouldSelectLevel", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;)Z", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onError", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "data", "onSuccess", "getCarFinder", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGarageId", "()Ljava/lang/String;", "carFinderModel", "setCarFinderModel$car_locator_ui_release", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;)V", "setCarFinderModel", "setParkModel$car_locator_ui_release", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;)V", "setParkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "locationModel", "setLocationModel$car_locator_ui_release", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;)V", "setLocationModel", "locationCalled", "setLocationCalled$car_locator_ui_release", "(Z)V", "setLocationCalled", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "guestParkingModel", "setGuestParkingModel$car_locator_ui_release", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;)V", "setGuestParkingModel", "id", "setPropertyId", "(Ljava/lang/String;)V", "lotId", "setLotId", "setGarageId", "setLevelId", "rowValue", "setRowValue", "onInitMainScreen", "onLoadHubScreen", "onAutoLocation", "onHubScreenResume", "onHubScreenPause", "facilityId", "onLearnMoreButtonClicked", "onSaveGuestParking", "startTracking", "stopTracking", "onCreateManualFragment", "onParkClicked", "onChangeParkClicked", "onGarageSelected", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Ljava/lang/String;)V", "onChangeGarageClicked", "onRowConfirmed", "garageModel", "onLevelChangeClicked", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;)V", "trackNoPropertySelectedState", "trackNoRowSelectedState", "trackId", "trackTier", "trackPropertySelectionOptionsState", "(Ljava/lang/String;Ljava/lang/String;)V", "trackBackCTAAction", "trackCloseCTAAction", "trackDismissCTAAction", "trackContinueCTAAction", "trackSelectLevelAction", "header", "message", "trackTooFarAwayState", "trackTFAManuallyEntryAction", "trackTFAExitAction", "trackSavedState", "trackSelectRowAction", "Lcom/disney/wdpro/commons/monitor/v;", "Lcom/disney/wdpro/transportation/car_finder_ui/data/LocationRepository;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetFacility;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetCarFinderModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetParkModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/GetGuestParkingModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/usecase/SaveGuestParkingModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorNewRelicUtils;", "Lcom/disney/wdpro/transportation/car_finder_ui/util/CarLocatorAnalyticsUtils;", "Lcom/disney/wdpro/commons/livedata/b;", "carFinderStatesMutableLiveData", "Lcom/disney/wdpro/commons/livedata/b;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "location", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LocationModel;", "Z", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GuestParkingModel;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;", "carFinderEventsMutableLiveData", "Landroidx/lifecycle/m0;", "getCarFinderStatesLiveData", "()Landroidx/lifecycle/m0;", "carFinderStatesLiveData", "getCarFinderEventsLiveData", "carFinderEventsLiveData", "Companion", "State", "Events", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
@SourceDebugExtension({"SMAP\nCarFinderViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarFinderViewModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,663:1\n1#2:664\n*E\n"})
public final class CarFinderViewModel extends r1 implements d0 {
    public static final int EXCEPTION_ERROR = 2;
    public static final int NETWORK_ERROR = 0;

    @NotNull
    private final CarLocatorAnalyticsUtils analyticsUtils;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<Events> carFinderEventsMutableLiveData;

    @Nullable
    private CarFinderModel carFinderModel;

    @NotNull
    private final com.disney.wdpro.commons.livedata.b<State> carFinderStatesMutableLiveData;

    @NotNull
    private final GetCarFinderModel getCarFinderModel;

    @NotNull
    private final GetFacility getFacility;

    @NotNull
    private final GetGuestParkingModel getGuestParkingModel;

    @NotNull
    private final GetParkModel getParkModel;

    @NotNull
    private GuestParkingModel guestParkingModel;

    @Nullable
    private LocationModel location;
    private boolean locationCalled;

    @NotNull
    private final LocationRepository locationRepository;

    @NotNull
    private final CarLocatorNewRelicUtils newRelicUtils;

    @Nullable
    private ParkModel parkModel;

    @NotNull
    private final v reachabilityMonitor;

    @NotNull
    private final SaveGuestParkingModel saveGuestParkingModel;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0006\u0004\u0005\u0006\u0007\b\tB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0006\n\u000b\f\r\u000e\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;", "", "<init>", "()V", "OnChangeParkClicked", "OnGarageSelected", "OnChangeGarageClicked", "OnRowConfirmed", "OnLevelConfirmed", "OnLevelChangeClicked", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnChangeGarageClicked;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnChangeParkClicked;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnGarageSelected;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnLevelChangeClicked;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnLevelConfirmed;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnRowConfirmed;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static abstract class Events {

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnChangeGarageClicked;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "parkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "getParkModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class OnChangeGarageClicked extends Events {

            @Nullable
            private final CarFinderModel carFinderModel;

            @Nullable
            private final ParkModel parkModel;

            public OnChangeGarageClicked(@Nullable CarFinderModel carFinderModel, @Nullable ParkModel parkModel) {
                super(null);
                this.carFinderModel = carFinderModel;
                this.parkModel = parkModel;
            }

            @Nullable
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }

            @Nullable
            public final ParkModel getParkModel() {
                return this.parkModel;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnChangeParkClicked;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class OnChangeParkClicked extends Events {

            @Nullable
            private final CarFinderModel carFinderModel;

            public OnChangeParkClicked(@Nullable CarFinderModel carFinderModel) {
                super(null);
                this.carFinderModel = carFinderModel;
            }

            @Nullable
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnGarageSelected;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "parkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "garageModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "getParkModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "getGarageModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class OnGarageSelected extends Events {

            @Nullable
            private final CarFinderModel carFinderModel;

            @Nullable
            private final GarageModel garageModel;

            @Nullable
            private final ParkModel parkModel;

            public OnGarageSelected(@Nullable CarFinderModel carFinderModel, @Nullable ParkModel parkModel, @Nullable GarageModel garageModel) {
                super(null);
                this.carFinderModel = carFinderModel;
                this.parkModel = parkModel;
                this.garageModel = garageModel;
            }

            @Nullable
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }

            @Nullable
            public final GarageModel getGarageModel() {
                return this.garageModel;
            }

            @Nullable
            public final ParkModel getParkModel() {
                return this.parkModel;
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnLevelChangeClicked;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "parkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "garageModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "getParkModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "getGarageModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class OnLevelChangeClicked extends Events {

            @Nullable
            private final CarFinderModel carFinderModel;

            @Nullable
            private final GarageModel garageModel;

            @Nullable
            private final ParkModel parkModel;

            public OnLevelChangeClicked(@Nullable CarFinderModel carFinderModel, @Nullable ParkModel parkModel, @Nullable GarageModel garageModel) {
                super(null);
                this.carFinderModel = carFinderModel;
                this.parkModel = parkModel;
                this.garageModel = garageModel;
            }

            @Nullable
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }

            @Nullable
            public final GarageModel getGarageModel() {
                return this.garageModel;
            }

            @Nullable
            public final ParkModel getParkModel() {
                return this.parkModel;
            }
        }

        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnLevelConfirmed;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "parkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "garageModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "list", "", "", "sectionModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "key", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;Ljava/util/List;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;Ljava/lang/String;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "getParkModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "getGarageModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "getList", "()Ljava/util/List;", "getSectionModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "getKey", "()Ljava/lang/String;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class OnLevelConfirmed extends Events {

            @Nullable
            private final CarFinderModel carFinderModel;

            @Nullable
            private final GarageModel garageModel;

            @Nullable
            private final String key;

            @Nullable
            private final List<String> list;

            @Nullable
            private final ParkModel parkModel;

            @Nullable
            private final SectionModel sectionModel;

            public OnLevelConfirmed(@Nullable CarFinderModel carFinderModel, @Nullable ParkModel parkModel, @Nullable GarageModel garageModel, @Nullable List<String> list, @Nullable SectionModel sectionModel, @Nullable String str) {
                super(null);
                this.carFinderModel = carFinderModel;
                this.parkModel = parkModel;
                this.garageModel = garageModel;
                this.list = list;
                this.sectionModel = sectionModel;
                this.key = str;
            }

            @Nullable
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }

            @Nullable
            public final GarageModel getGarageModel() {
                return this.garageModel;
            }

            @Nullable
            public final String getKey() {
                return this.key;
            }

            @Nullable
            public final List<String> getList() {
                return this.list;
            }

            @Nullable
            public final ParkModel getParkModel() {
                return this.parkModel;
            }

            @Nullable
            public final SectionModel getSectionModel() {
                return this.sectionModel;
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events$OnRowConfirmed;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$Events;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "parkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "getParkModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class OnRowConfirmed extends Events {

            @Nullable
            private final CarFinderModel carFinderModel;

            @Nullable
            private final ParkModel parkModel;

            public OnRowConfirmed(@Nullable CarFinderModel carFinderModel, @Nullable ParkModel parkModel) {
                super(null);
                this.carFinderModel = carFinderModel;
                this.parkModel = parkModel;
            }

            @Nullable
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }

            @Nullable
            public final ParkModel getParkModel() {
                return this.parkModel;
            }
        }

        public /* synthetic */ Events(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Events() {
        }
    }

    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\r\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\r\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "", "<init>", "()V", "LoadingInitialData", "InitialDataLoaded", "InitialDataError", "Loading", "ActionLoading", "Error", "SavedLocationState", "LoadedState", "FinderItemLoaded", "LocationLoaded", "LocationNotFound", "ManualLoadedState", "ManualError", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$ActionLoading;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$Error;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$FinderItemLoaded;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$InitialDataError;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$InitialDataLoaded;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$LoadedState;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$Loading;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$LoadingInitialData;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$LocationLoaded;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$LocationNotFound;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$ManualError;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$ManualLoadedState;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$SavedLocationState;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    public static abstract class State {

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$ActionLoading;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "<init>", "()V", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class ActionLoading extends State {

            @NotNull
            public static final ActionLoading INSTANCE = new ActionLoading();

            private ActionLoading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$Error;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "type", "", "<init>", "(Ljava/lang/Integer;)V", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class Error extends State {

            @Nullable
            private final Integer type;

            public Error(@Nullable Integer num) {
                super(null);
                this.type = num;
            }

            @Nullable
            public final Integer getType() {
                return this.type;
            }
        }

        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$FinderItemLoaded;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "Lgp/x;", "finderItem", "<init>", "(Lgp/x;)V", "Lgp/x;", "getFinderItem", "()Lgp/x;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class FinderItemLoaded extends State {

            @NotNull
            private final x finderItem;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public FinderItemLoaded(@NotNull x xVar) {
                super(null);
                Intrinsics.checkNotNullParameter(xVar, "finderItem");
                this.finderItem = xVar;
            }

            @NotNull
            public final x getFinderItem() {
                return this.finderItem;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$InitialDataError;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "type", "", "<init>", "(Ljava/lang/Integer;)V", "getType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class InitialDataError extends State {

            @Nullable
            private final Integer type;

            public InitialDataError(@Nullable Integer num) {
                super(null);
                this.type = num;
            }

            @Nullable
            public final Integer getType() {
                return this.type;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$InitialDataLoaded;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class InitialDataLoaded extends State {

            @NotNull
            private final CarFinderModel carFinderModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public InitialDataLoaded(@NotNull CarFinderModel carFinderModel) {
                super(null);
                Intrinsics.checkNotNullParameter(carFinderModel, "carFinderModel");
                this.carFinderModel = carFinderModel;
            }

            @NotNull
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$LoadedState;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class LoadedState extends State {

            @Nullable
            private final CarFinderModel carFinderModel;

            public LoadedState(@Nullable CarFinderModel carFinderModel) {
                super(null);
                this.carFinderModel = carFinderModel;
            }

            @Nullable
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$Loading;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "<init>", "()V", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class Loading extends State {

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$LoadingInitialData;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "<init>", "()V", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class LoadingInitialData extends State {

            @NotNull
            public static final LoadingInitialData INSTANCE = new LoadingInitialData();

            private LoadingInitialData() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$LocationLoaded;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class LocationLoaded extends State {

            @Nullable
            private final CarFinderModel carFinderModel;

            public LocationLoaded(@Nullable CarFinderModel carFinderModel) {
                super(null);
                this.carFinderModel = carFinderModel;
            }

            @Nullable
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$LocationNotFound;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class LocationNotFound extends State {

            @Nullable
            private final CarFinderModel carFinderModel;

            public LocationNotFound(@Nullable CarFinderModel carFinderModel) {
                super(null);
                this.carFinderModel = carFinderModel;
            }

            @Nullable
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }
        }

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$ManualError;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "<init>", "()V", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class ManualError extends State {

            @NotNull
            public static final ManualError INSTANCE = new ManualError();

            private ManualError() {
                super(null);
            }
        }

        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$SavedLocationState;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "savedParkInformation", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SavedParkInformationModel;", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SavedParkInformationModel;)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "getSavedParkInformation", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SavedParkInformationModel;", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class SavedLocationState extends State {

            @NotNull
            private final CarFinderModel carFinderModel;

            @Nullable
            private final SavedParkInformationModel savedParkInformation;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public SavedLocationState(@NotNull CarFinderModel carFinderModel, @Nullable SavedParkInformationModel savedParkInformationModel) {
                super(null);
                Intrinsics.checkNotNullParameter(carFinderModel, "carFinderModel");
                this.carFinderModel = carFinderModel;
                this.savedParkInformation = savedParkInformationModel;
            }

            @NotNull
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }

            @Nullable
            public final SavedParkInformationModel getSavedParkInformation() {
                return this.savedParkInformation;
            }
        }

        public /* synthetic */ State(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private State() {
        }

        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State$ManualLoadedState;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "carFinderModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "parkModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "garageModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "levelModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LevelModel;", "sectionModel", "Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "isManualEnter", "", "itShouldSelectLevel", "<init>", "(Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LevelModel;Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;ZZ)V", "getCarFinderModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/CarFinderModel;", "getParkModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/ParkModel;", "getGarageModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/GarageModel;", "getLevelModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/LevelModel;", "getSectionModel", "()Lcom/disney/wdpro/transportation/car_finder_ui/domain/model/SectionModel;", "()Z", "getItShouldSelectLevel", "car-locator-ui_release"}, k = 1, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
        public static final class ManualLoadedState extends State {

            @NotNull
            private final CarFinderModel carFinderModel;

            @Nullable
            private final GarageModel garageModel;
            private final boolean isManualEnter;
            private final boolean itShouldSelectLevel;

            @Nullable
            private final LevelModel levelModel;

            @Nullable
            private final ParkModel parkModel;

            @Nullable
            private final SectionModel sectionModel;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ManualLoadedState(@NotNull CarFinderModel carFinderModel, @Nullable ParkModel parkModel, @Nullable GarageModel garageModel, @Nullable LevelModel levelModel, @Nullable SectionModel sectionModel, boolean z, boolean z2) {
                super(null);
                Intrinsics.checkNotNullParameter(carFinderModel, "carFinderModel");
                this.carFinderModel = carFinderModel;
                this.parkModel = parkModel;
                this.garageModel = garageModel;
                this.levelModel = levelModel;
                this.sectionModel = sectionModel;
                this.isManualEnter = z;
                this.itShouldSelectLevel = z2;
            }

            @NotNull
            public final CarFinderModel getCarFinderModel() {
                return this.carFinderModel;
            }

            @Nullable
            public final GarageModel getGarageModel() {
                return this.garageModel;
            }

            public final boolean getItShouldSelectLevel() {
                return this.itShouldSelectLevel;
            }

            @Nullable
            public final LevelModel getLevelModel() {
                return this.levelModel;
            }

            @Nullable
            public final ParkModel getParkModel() {
                return this.parkModel;
            }

            @Nullable
            public final SectionModel getSectionModel() {
                return this.sectionModel;
            }

            /* JADX INFO: renamed from: isManualEnter, reason: from getter */
            public final boolean getIsManualEnter() {
                return this.isManualEnter;
            }

            public /* synthetic */ ManualLoadedState(CarFinderModel carFinderModel, ParkModel parkModel, GarageModel garageModel, LevelModel levelModel, SectionModel sectionModel, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(carFinderModel, parkModel, (i & 4) != 0 ? null : garageModel, (i & 8) != 0 ? null : levelModel, (i & 16) != 0 ? null : sectionModel, (i & 32) != 0 ? false : z, (i & 64) != 0 ? false : z2);
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$callParkModel$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$State;"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX})
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$callParkModel$1", f = "CarFinderViewModel.kt", i = {}, l = {165}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super State>, Object> {
        final /* synthetic */ String $parkId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$parkId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarFinderViewModel.this.new AnonymousClass1(this.$parkId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                GetParkModel getParkModel = CarFinderViewModel.this.getParkModel;
                String str = this.$parkId;
                this.label = 1;
                obj = getParkModel.invoke(str, (Continuation<? super Result<? extends ParkModel>>) this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Result result = (Result) obj;
            if (!(result instanceof Result.Success)) {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure = (Result.Failure) result;
                State.Error errorCheckFail = CarFinderViewModel.this.checkFail(failure.getException());
                CarFinderViewModel.this.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.DATA_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.COPIES, failure.getException());
                return errorCheckFail;
            }
            CarFinderModel carFinderModel = CarFinderViewModel.this.carFinderModel;
            if (carFinderModel == null) {
                return CarFinderViewModel.checkFail$default(CarFinderViewModel.this, null, 1, null);
            }
            GuestParkingModel guestParkingModel = carFinderModel.getGuestParkingModel();
            if (guestParkingModel != null) {
                guestParkingModel.setDLR(Boxing.boxBoolean(((ParkModel) ((Result.Success) result).getData()).isDLR()));
            }
            return new State.SavedLocationState(carFinderModel, TransformationUtilsKt.toSaveParkingModel((ParkModel) ((Result.Success) result).getData(), carFinderModel.getGuestParkingModel()));
        }

        public final Object invoke(p0 p0Var, Continuation<? super State> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$getCarFinder$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, LocationModel.PARK_INDEX}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel", f = "CarFinderViewModel.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {508}, m = "getCarFinder", n = {"onError", "onSuccess"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00061 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00061(Continuation<? super C00061> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CarFinderViewModel.this.getCarFinder(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onAutoLocation$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX})
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onAutoLocation$1", f = "CarFinderViewModel.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {225}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-with-CarFinderViewModel$onAutoLocation$1$1"}, s = {"L$1", "I$0"}, v = 1)
    @SourceDebugExtension({"SMAP\nCarFinderViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CarFinderViewModel.kt\ncom/disney/wdpro/transportation/car_finder_ui/detail/CarFinderViewModel$onAutoLocation$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,663:1\n1#2:664\n*E\n"})
    static final class C00071 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C00071(Continuation<? super C00071> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarFinderViewModel.this.new C00071(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.commons.livedata.b bVar;
            CarFinderViewModel carFinderViewModel;
            Object locationLoaded;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.commons.livedata.b bVar2 = CarFinderViewModel.this.carFinderStatesMutableLiveData;
                CarFinderViewModel carFinderViewModel2 = CarFinderViewModel.this;
                Object value = bVar2.getValue();
                State.ActionLoading actionLoading = State.ActionLoading.INSTANCE;
                if (!Intrinsics.areEqual(value, actionLoading)) {
                    bVar2.setValue(actionLoading);
                    carFinderViewModel2.location = null;
                    carFinderViewModel2.locationCalled = true;
                    LocationRepository locationRepository = carFinderViewModel2.locationRepository;
                    this.L$0 = carFinderViewModel2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(bVar2);
                    this.L$2 = bVar2;
                    this.I$0 = 0;
                    this.label = 1;
                    Object location = locationRepository.getLocation(this);
                    if (location == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = bVar2;
                    obj = location;
                    carFinderViewModel = carFinderViewModel2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (com.disney.wdpro.commons.livedata.b) this.L$2;
            carFinderViewModel = (CarFinderViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                Result.Success success = (Result.Success) result;
                LocationModel locationModel = (LocationModel) success.getData();
                carFinderViewModel.newRelicUtils.logAutoLocate(locationModel);
                Unit unit = Unit.INSTANCE;
                carFinderViewModel.location = locationModel;
                locationLoaded = !(success.getData() instanceof LocationModel.Empty) ? new State.LocationLoaded(carFinderViewModel.carFinderModel) : new State.LocationNotFound(carFinderViewModel.carFinderModel);
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure = (Result.Failure) result;
                State.Error errorCheckFail = carFinderViewModel.checkFail(failure.getException());
                carFinderViewModel.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.LOCATION_EXCEPTION, null, failure.getException());
                locationLoaded = errorCheckFail;
            }
            bVar.setValue(locationLoaded);
            carFinderViewModel.onTrackAnalytics();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onInitMainScreen$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX})
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onInitMainScreen$1", f = "CarFinderViewModel.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {125}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-with-CarFinderViewModel$onInitMainScreen$1$1"}, s = {"L$1", "I$0"}, v = 1)
    static final class C00081 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        int label;

        C00081(Continuation<? super C00081> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0(com.disney.wdpro.commons.livedata.b bVar, Exception exc) {
            bVar.setValue(new State.InitialDataError(2));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$1(com.disney.wdpro.commons.livedata.b bVar, CarFinderModel carFinderModel) {
            bVar.setValue(new State.InitialDataLoaded(carFinderModel));
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarFinderViewModel.this.new C00081(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            CarFinderViewModel carFinderViewModel;
            CarFinderViewModel carFinderViewModel2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final com.disney.wdpro.commons.livedata.b bVar = CarFinderViewModel.this.carFinderStatesMutableLiveData;
                carFinderViewModel = CarFinderViewModel.this;
                Object value = bVar.getValue();
                State.LoadingInitialData loadingInitialData = State.LoadingInitialData.INSTANCE;
                if (!Intrinsics.areEqual(value, loadingInitialData)) {
                    if (carFinderViewModel.carFinderModel == null) {
                        bVar.setValue(loadingInitialData);
                        Function1 function1 = new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.i
                            public final Object invoke(Object obj2) {
                                return CarFinderViewModel.C00081.invokeSuspend$lambda$0$0(bVar, (Exception) obj2);
                            }
                        };
                        Function1 function2 = new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.j
                            public final Object invoke(Object obj2) {
                                return CarFinderViewModel.C00081.invokeSuspend$lambda$0$1(bVar, (CarFinderModel) obj2);
                            }
                        };
                        this.L$0 = carFinderViewModel;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
                        this.I$0 = 0;
                        this.label = 1;
                        if (carFinderViewModel.getCarFinder(function1, function2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        carFinderViewModel2 = carFinderViewModel;
                    } else {
                        CarFinderModel carFinderModel = carFinderViewModel.carFinderModel;
                        bVar.setValue(carFinderModel != null ? new State.InitialDataLoaded(carFinderModel) : new State.InitialDataError(Boxing.boxInt(2)));
                    }
                }
                carFinderViewModel.analyticsUtils.trackGetStartedState();
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            carFinderViewModel2 = (CarFinderViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            carFinderViewModel = carFinderViewModel2;
            carFinderViewModel.analyticsUtils.trackGetStartedState();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onLearnMoreButtonClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX})
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onLearnMoreButtonClicked$1", f = "CarFinderViewModel.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {273}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-with-CarFinderViewModel$onLearnMoreButtonClicked$1$1"}, s = {"L$1", "I$0"}, v = 1)
    static final class C00091 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $facilityId;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00091(String str, Continuation<? super C00091> continuation) {
            super(2, continuation);
            this.$facilityId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarFinderViewModel.this.new C00091(this.$facilityId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.commons.livedata.b bVar;
            CarFinderViewModel carFinderViewModel;
            Object objCheckFail;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.commons.livedata.b bVar2 = CarFinderViewModel.this.carFinderStatesMutableLiveData;
                CarFinderViewModel carFinderViewModel2 = CarFinderViewModel.this;
                String str = this.$facilityId;
                if (!Intrinsics.areEqual(bVar2.getValue(), State.Loading.INSTANCE)) {
                    GetFacility getFacility = carFinderViewModel2.getFacility;
                    this.L$0 = carFinderViewModel2;
                    this.L$1 = SpillingKt.nullOutSpilledVariable(bVar2);
                    this.L$2 = bVar2;
                    this.I$0 = 0;
                    this.label = 1;
                    Object objInvoke = getFacility.invoke(str, (Continuation<? super Result<? extends x>>) this);
                    if (objInvoke == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bVar = bVar2;
                    obj = objInvoke;
                    carFinderViewModel = carFinderViewModel2;
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar = (com.disney.wdpro.commons.livedata.b) this.L$2;
            carFinderViewModel = (CarFinderViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                objCheckFail = new State.FinderItemLoaded((x) ((Result.Success) result).getData());
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                objCheckFail = carFinderViewModel.checkFail(((Result.Failure) result).getException());
            }
            bVar.setValue(objCheckFail);
            carFinderViewModel.analyticsUtils.trackGetStartedClick(CarLocatorAnalyticsUtils.LEARNMORE_ACTION);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onLoadHubScreen$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX})
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onLoadHubScreen$1", f = "CarFinderViewModel.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {147}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-with-CarFinderViewModel$onLoadHubScreen$1$1"}, s = {"L$0", "I$0"}, v = 1)
    static final class C00101 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        int label;

        C00101(Continuation<? super C00101> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$0(com.disney.wdpro.commons.livedata.b bVar, CarFinderViewModel carFinderViewModel, Exception exc) {
            bVar.setValue(carFinderViewModel.checkFail(exc));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$0$1(com.disney.wdpro.commons.livedata.b bVar, CarFinderModel carFinderModel) {
            bVar.setValue(new State.LoadedState(carFinderModel));
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarFinderViewModel.this.new C00101(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final com.disney.wdpro.commons.livedata.b bVar = CarFinderViewModel.this.carFinderStatesMutableLiveData;
                final CarFinderViewModel carFinderViewModel = CarFinderViewModel.this;
                Object value = bVar.getValue();
                State.Loading loading = State.Loading.INSTANCE;
                if (!Intrinsics.areEqual(value, loading)) {
                    bVar.setValue(loading);
                    if (carFinderViewModel.carFinderModel == null) {
                        Function1 function1 = new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.k
                            public final Object invoke(Object obj2) {
                                return CarFinderViewModel.C00101.invokeSuspend$lambda$0$0(bVar, carFinderViewModel, (Exception) obj2);
                            }
                        };
                        Function1 function2 = new Function1() { // from class: com.disney.wdpro.transportation.car_finder_ui.detail.l
                            public final Object invoke(Object obj2) {
                                return CarFinderViewModel.C00101.invokeSuspend$lambda$0$1(bVar, (CarFinderModel) obj2);
                            }
                        };
                        this.L$0 = SpillingKt.nullOutSpilledVariable(bVar);
                        this.I$0 = 0;
                        this.label = 1;
                        if (carFinderViewModel.getCarFinder(function1, function2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        CarFinderModel carFinderModel = carFinderViewModel.carFinderModel;
                        if (carFinderModel != null) {
                            bVar.setValue(new State.LoadedState(carFinderModel));
                        } else {
                            CarFinderViewModel.checkFail$default(carFinderViewModel, null, 1, null);
                        }
                    }
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onParkClicked$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX})
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onParkClicked$1", f = "CarFinderViewModel.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {356}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-with-CarFinderViewModel$onParkClicked$1$1"}, s = {"L$1", "I$0"}, v = 1)
    static final class C00111 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $parkId;
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00111(String str, Continuation<? super C00111> continuation) {
            super(2, continuation);
            this.$parkId = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarFinderViewModel.this.new C00111(this.$parkId, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.commons.livedata.b bVar;
            CarFinderViewModel carFinderViewModel;
            Object obj2;
            ParkListCopiesModel parkListCopiesModel;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.commons.livedata.b bVar2 = CarFinderViewModel.this.carFinderStatesMutableLiveData;
                CarFinderViewModel carFinderViewModel2 = CarFinderViewModel.this;
                String str = this.$parkId;
                GetParkModel getParkModel = carFinderViewModel2.getParkModel;
                this.L$0 = carFinderViewModel2;
                this.L$1 = SpillingKt.nullOutSpilledVariable(bVar2);
                this.L$2 = bVar2;
                this.I$0 = 0;
                this.label = 1;
                Object objInvoke = getParkModel.invoke(str, (Continuation<? super Result<? extends ParkModel>>) this);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
                bVar = bVar2;
                obj = objInvoke;
                carFinderViewModel = carFinderViewModel2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bVar = (com.disney.wdpro.commons.livedata.b) this.L$2;
                carFinderViewModel = (CarFinderViewModel) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                Result.Success success = (Result.Success) result;
                ParkModel parkModel = (ParkModel) success.getData();
                CarFinderModel carFinderModel = carFinderViewModel.carFinderModel;
                obj2 = null;
                carFinderViewModel.parkModel = TransformationUtilsKt.prependPleaseSelectRow(parkModel, (carFinderModel == null || (parkListCopiesModel = carFinderModel.getParkListCopiesModel()) == null) ? null : parkListCopiesModel.getPleaseSelectText());
                CarFinderModel carFinderModel2 = carFinderViewModel.carFinderModel;
                if (carFinderModel2 != null) {
                    State.ManualLoadedState manualLoadedState = new State.ManualLoadedState(carFinderModel2, (ParkModel) success.getData(), null, null, null, true, false, 92, null);
                    carFinderViewModel.newRelicUtils.logManualEnter(carFinderViewModel.parkModel);
                    CarLocatorAnalyticsUtils carLocatorAnalyticsUtils = carFinderViewModel.analyticsUtils;
                    ParkModel parkModel2 = carFinderViewModel.parkModel;
                    carLocatorAnalyticsUtils.trackPropertyClickCTA(parkModel2 != null ? parkModel2.getId() : null);
                    CarLocatorAnalyticsUtils carLocatorAnalyticsUtils2 = carFinderViewModel.analyticsUtils;
                    ParkModel parkModel3 = carFinderViewModel.parkModel;
                    carLocatorAnalyticsUtils2.trackNoLotSelectedState(parkModel3 != null ? parkModel3.getId() : null);
                    obj2 = manualLoadedState;
                }
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                obj2 = State.ManualError.INSTANCE;
                carFinderViewModel.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.DATA_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.PROPERTIES, ((Result.Failure) result).getException());
            }
            bVar.setValue(obj2);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onSaveGuestParking$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX})
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$onSaveGuestParking$1", f = "CarFinderViewModel.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {291}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "$i$a$-with-CarFinderViewModel$onSaveGuestParking$1$1"}, s = {"L$1", "I$0"}, v = 1)
    static final class C00121 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C00121(Continuation<? super C00121> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarFinderViewModel.this.new C00121(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:25:0x00b3  */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.commons.livedata.b bVar;
            com.disney.wdpro.commons.livedata.b bVar2;
            CarFinderViewModel carFinderViewModel;
            Object objCheckFail;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bVar = CarFinderViewModel.this.carFinderStatesMutableLiveData;
                CarFinderViewModel carFinderViewModel2 = CarFinderViewModel.this;
                Object value = bVar.getValue();
                State.ActionLoading actionLoading = State.ActionLoading.INSTANCE;
                if (!Intrinsics.areEqual(value, actionLoading)) {
                    bVar.setValue(actionLoading);
                    if (ValidationUtilsKt.isNullOrEmpty(carFinderViewModel2.guestParkingModel)) {
                        objCheckFail = carFinderViewModel2.checkFail(new NullPointerException("guestParkingModel is null or empty"));
                    } else {
                        SaveGuestParkingModel saveGuestParkingModel = carFinderViewModel2.saveGuestParkingModel;
                        GuestParkingModel guestParkingModel = carFinderViewModel2.guestParkingModel;
                        this.L$0 = carFinderViewModel2;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
                        this.L$2 = bVar;
                        this.I$0 = 0;
                        this.label = 1;
                        Object objInvoke2 = saveGuestParkingModel.invoke2(guestParkingModel, (Continuation<? super Result<Unit>>) this);
                        if (objInvoke2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bVar2 = bVar;
                        obj = objInvoke2;
                        carFinderViewModel = carFinderViewModel2;
                    }
                    bVar.setValue(objCheckFail);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar2 = (com.disney.wdpro.commons.livedata.b) this.L$2;
            carFinderViewModel = (CarFinderViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                CarFinderModel carFinderModel = carFinderViewModel.carFinderModel;
                if (carFinderModel != null) {
                    carFinderViewModel.analyticsUtils.trackConfirmationState(carFinderViewModel.guestParkingModel, carFinderModel.hasSavedParkingInfo());
                    carFinderViewModel.analyticsUtils.trackConfirmButtonCTA(carFinderViewModel.guestParkingModel);
                    carFinderModel.setGuestParkingModel(carFinderViewModel.guestParkingModel);
                    objCheckFail = carFinderViewModel.callParkModel(carFinderViewModel.guestParkingModel.getParkId());
                    if (objCheckFail == null) {
                        objCheckFail = new State.Error(Boxing.boxInt(2));
                    }
                } else {
                    objCheckFail = new State.Error(Boxing.boxInt(2));
                }
                bVar = bVar2;
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure = (Result.Failure) result;
                State.Error errorCheckFail = carFinderViewModel.checkFail(failure.getException());
                carFinderViewModel.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.SERVICE_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.POST, failure.getException());
                bVar = bVar2;
                objCheckFail = errorCheckFail;
            }
            bVar.setValue(objCheckFail);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$reloadHubScreen$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, LocationModel.PARK_INDEX})
    @DebugMetadata(c = "com.disney.wdpro.transportation.car_finder_ui.detail.CarFinderViewModel$reloadHubScreen$1", f = "CarFinderViewModel.kt", i = {LocationModel.PARK_INDEX, LocationModel.PARK_INDEX, LocationModel.PARK_INDEX, LocationModel.PARK_INDEX}, l = {194}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u240", "it", "$i$a$-with-CarFinderViewModel$reloadHubScreen$1$1", "$i$a$-let-CarFinderViewModel$reloadHubScreen$1$1$1"}, s = {"L$1", "L$2", "I$0", "I$1"}, v = 1)
    static final class C00131 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        C00131(Continuation<? super C00131> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CarFinderViewModel.this.new C00131(continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            com.disney.wdpro.commons.livedata.b bVar;
            CarFinderViewModel carFinderViewModel;
            com.disney.wdpro.commons.livedata.b bVar2;
            CarFinderViewModel carFinderViewModel2;
            CarFinderModel carFinderModel;
            Object objCheckFail$default;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                bVar = CarFinderViewModel.this.carFinderStatesMutableLiveData;
                carFinderViewModel = CarFinderViewModel.this;
                Object value = bVar.getValue();
                State.ActionLoading actionLoading = State.ActionLoading.INSTANCE;
                if (!Intrinsics.areEqual(value, actionLoading)) {
                    bVar.setValue(actionLoading);
                    CarFinderModel carFinderModel2 = carFinderViewModel.carFinderModel;
                    if (carFinderModel2 != null) {
                        GetGuestParkingModel getGuestParkingModel = carFinderViewModel.getGuestParkingModel;
                        this.L$0 = carFinderViewModel;
                        this.L$1 = SpillingKt.nullOutSpilledVariable(bVar);
                        this.L$2 = carFinderModel2;
                        this.L$3 = bVar;
                        this.I$0 = 0;
                        this.I$1 = 0;
                        this.label = 1;
                        Object objInvoke = getGuestParkingModel.invoke(this);
                        if (objInvoke == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bVar2 = bVar;
                        obj = objInvoke;
                        carFinderViewModel2 = carFinderViewModel;
                        carFinderModel = carFinderModel2;
                    } else {
                        bVar2 = bVar;
                        objCheckFail$default = CarFinderViewModel.checkFail$default(carFinderViewModel, null, 1, null);
                    }
                    bVar2.setValue(objCheckFail$default);
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bVar2 = (com.disney.wdpro.commons.livedata.b) this.L$3;
            carFinderModel = (CarFinderModel) this.L$2;
            carFinderViewModel2 = (CarFinderViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            Result result = (Result) obj;
            if (result instanceof Result.Success) {
                Result.Success success = (Result.Success) result;
                carFinderModel.setGuestParkingModel((GuestParkingModel) success.getData());
                objCheckFail$default = !ValidationUtilsKt.isNullOrEmpty(success.getData()) ? carFinderViewModel2.callParkModel(((GuestParkingModel) success.getData()).getParkId()) : new State.SavedLocationState(carFinderModel, null);
            } else {
                if (!(result instanceof Result.Failure)) {
                    throw new NoWhenBranchMatchedException();
                }
                Result.Failure failure = (Result.Failure) result;
                State.Error errorCheckFail = carFinderViewModel2.checkFail(failure.getException());
                carFinderViewModel2.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.SERVICE_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.GET, failure.getException());
                objCheckFail$default = errorCheckFail;
            }
            if (objCheckFail$default == null) {
                carFinderViewModel = carFinderViewModel2;
                bVar = bVar2;
                bVar2 = bVar;
                objCheckFail$default = CarFinderViewModel.checkFail$default(carFinderViewModel, null, 1, null);
            }
            bVar2.setValue(objCheckFail$default);
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Inject
    public CarFinderViewModel(@NotNull v vVar, @NotNull LocationRepository locationRepository, @NotNull GetFacility getFacility, @NotNull GetCarFinderModel getCarFinderModel, @NotNull GetParkModel getParkModel, @NotNull GetGuestParkingModel getGuestParkingModel, @NotNull SaveGuestParkingModel saveGuestParkingModel, @NotNull CarLocatorNewRelicUtils carLocatorNewRelicUtils, @NotNull CarLocatorAnalyticsUtils carLocatorAnalyticsUtils) {
        Intrinsics.checkNotNullParameter(vVar, "reachabilityMonitor");
        Intrinsics.checkNotNullParameter(locationRepository, "locationRepository");
        Intrinsics.checkNotNullParameter(getFacility, "getFacility");
        Intrinsics.checkNotNullParameter(getCarFinderModel, "getCarFinderModel");
        Intrinsics.checkNotNullParameter(getParkModel, "getParkModel");
        Intrinsics.checkNotNullParameter(getGuestParkingModel, "getGuestParkingModel");
        Intrinsics.checkNotNullParameter(saveGuestParkingModel, "saveGuestParkingModel");
        Intrinsics.checkNotNullParameter(carLocatorNewRelicUtils, "newRelicUtils");
        Intrinsics.checkNotNullParameter(carLocatorAnalyticsUtils, "analyticsUtils");
        this.reachabilityMonitor = vVar;
        this.locationRepository = locationRepository;
        this.getFacility = getFacility;
        this.getCarFinderModel = getCarFinderModel;
        this.getParkModel = getParkModel;
        this.getGuestParkingModel = getGuestParkingModel;
        this.saveGuestParkingModel = saveGuestParkingModel;
        this.newRelicUtils = carLocatorNewRelicUtils;
        this.analyticsUtils = carLocatorAnalyticsUtils;
        this.carFinderStatesMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
        this.guestParkingModel = new GuestParkingModel(null, null, null, null, null, null, null, null, null, 511, null);
        this.carFinderEventsMutableLiveData = new com.disney.wdpro.commons.livedata.b<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final State callParkModel(String parkId) {
        return (State) kotlinx.coroutines.i.f((CoroutineContext) null, new AnonymousClass1(parkId, null), 1, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final State.Error checkFail(Exception ex) {
        if (!hasNetworkConnection()) {
            return new State.Error(0);
        }
        if (ex != null) {
            ex.getMessage();
        }
        return new State.Error(2);
    }

    static /* synthetic */ State.Error checkFail$default(CarFinderViewModel carFinderViewModel, Exception exc, int i, Object obj) {
        if ((i & 1) != 0) {
            exc = null;
        }
        return carFinderViewModel.checkFail(exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getCarFinder(Function1<? super Exception, Unit> function1, Function1<? super CarFinderModel, Unit> function2, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00061 c00061;
        if (continuation instanceof C00061) {
            c00061 = (C00061) continuation;
            int i = c00061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00061.label = i - Integer.MIN_VALUE;
            } else {
                c00061 = new C00061(continuation);
            }
        } else {
            c00061 = new C00061(continuation);
        }
        Object objInvoke = c00061.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00061.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            GetCarFinderModel getCarFinderModel = this.getCarFinderModel;
            c00061.L$0 = function1;
            c00061.L$1 = function2;
            c00061.label = 1;
            objInvoke = getCarFinderModel.invoke(c00061);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function2 = (Function1) c00061.L$1;
            function1 = (Function1) c00061.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        Result result = (Result) objInvoke;
        if (result instanceof Result.Success) {
            Result.Success success = (Result.Success) result;
            this.carFinderModel = (CarFinderModel) success.getData();
            function2.invoke(success.getData());
        } else {
            if (!(result instanceof Result.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
            Result.Failure failure = (Result.Failure) result;
            function1.invoke(failure.getException());
            Unit unit = Unit.INSTANCE;
            this.newRelicUtils.logError(CarLocatorNewRelicUtils.ErrorType.DATA_EXCEPTION, CarLocatorNewRelicUtils.ErrorCode.COPIES, failure.getException());
        }
        return Unit.INSTANCE;
    }

    private final String getGarageId() {
        return ValidationUtilsKt.isNullOrEmpty(this.guestParkingModel.getLotId()) ? this.guestParkingModel.getGarageId() : this.guestParkingModel.getLotId();
    }

    private final boolean hasNetworkConnection() {
        return this.reachabilityMonitor.r() != null && this.reachabilityMonitor.r().b();
    }

    private final void loadLocation() {
        LocationModel locationModel = this.location;
        if (locationModel != null) {
            kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new CarFinderViewModel$loadLocation$1$1(this, locationModel, null), 3, (Object) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final State onLoadLocation(ParkModel parkModel, String garageId, String levelId, String sectionId) {
        GarageModel garageModel;
        LevelModel levelModel;
        List<SectionModel> sections;
        List<SectionModel> sections2;
        List<SectionModel> sections3;
        List<LevelModel> levels;
        Object next;
        List<GarageModel> garages;
        Object next2;
        CarFinderModel carFinderModel = this.carFinderModel;
        if (carFinderModel == null) {
            return State.ManualError.INSTANCE;
        }
        Object obj = null;
        if (parkModel == null || (garages = parkModel.getGarages()) == null) {
            garageModel = null;
        } else {
            Iterator<T> it = garages.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!Intrinsics.areEqual(((GarageModel) next2).getId(), garageId));
            garageModel = (GarageModel) next2;
        }
        if (garageModel == null || (levels = garageModel.getLevels()) == null) {
            levelModel = null;
        } else {
            Iterator<T> it2 = levels.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!Intrinsics.areEqual(((LevelModel) next).getId(), levelId));
            levelModel = (LevelModel) next;
        }
        if ((parkModel != null ? parkModel.getType() : null) == ParkModel.Type.THREE_TIER_PARK) {
            if ((garageModel != null ? garageModel.getType() : null) == GarageModel.Type.LOT || parkModel.isDLR()) {
                if (garageModel != null && (sections2 = garageModel.getSections()) != null) {
                    for (Object obj2 : sections2) {
                        if (Intrinsics.areEqual(((SectionModel) obj2).getId(), sectionId)) {
                            obj = obj2;
                            break;
                        }
                    }
                    obj = (SectionModel) obj;
                }
            } else if (levelModel != null && (sections3 = levelModel.getSections()) != null) {
                for (Object obj3 : sections3) {
                    if (Intrinsics.areEqual(((SectionModel) obj3).getId(), sectionId)) {
                        obj = obj3;
                        break;
                    }
                }
                obj = (SectionModel) obj;
            }
        } else if ((parkModel != null ? parkModel.getType() : null) == ParkModel.Type.TWO_TIER_PARK && (sections = parkModel.getSections()) != null) {
            for (Object obj4 : sections) {
                if (Intrinsics.areEqual(((SectionModel) obj4).getId(), sectionId)) {
                    obj = obj4;
                    break;
                }
            }
            obj = (SectionModel) obj;
        }
        return new State.ManualLoadedState(carFinderModel, parkModel, garageModel, levelModel, obj, false, shouldSelectLevel(garageModel), 32, null);
    }

    static /* synthetic */ State onLoadLocation$default(CarFinderViewModel carFinderViewModel, ParkModel parkModel, String str, String str2, String str3, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        return carFinderViewModel.onLoadLocation(parkModel, str, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onTrackAnalytics() {
        GuestParkingModel guestParkingModel;
        CarFinderModel carFinderModel = this.carFinderModel;
        if ((carFinderModel != null ? carFinderModel.getStatus() : null) == ParkingStatus.NO_DATA_LOCATION) {
            this.analyticsUtils.trackGetStartedClick(CarLocatorAnalyticsUtils.START_AUTOLOCATION_ACTION);
            return;
        }
        CarFinderModel carFinderModel2 = this.carFinderModel;
        if (carFinderModel2 == null || (guestParkingModel = carFinderModel2.getGuestParkingModel()) == null) {
            return;
        }
        this.analyticsUtils.trackSavedStateAction(guestParkingModel);
    }

    private final void reloadHubScreen() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00131(null), 3, (Object) null);
    }

    private final boolean shouldSelectLevel(GarageModel garage) {
        List<SectionModel> sections;
        SectionModel sectionModel;
        List<String> rows;
        List<LevelModel> levels;
        List<SectionModel> sections2;
        if (((garage == null || (sections2 = garage.getSections()) == null) ? 0 : sections2.size()) <= 1) {
            if (((garage == null || (levels = garage.getLevels()) == null) ? 0 : levels.size()) <= 1) {
                if (!((garage == null || (sections = garage.getSections()) == null || (sectionModel = (SectionModel) CollectionsKt.first(sections)) == null || (rows = sectionModel.getRows()) == null || !(rows.isEmpty() ^ true)) ? false : true)) {
                    return false;
                }
            }
        }
        return true;
    }

    @NotNull
    public final m0<Events> getCarFinderEventsLiveData() {
        return this.carFinderEventsMutableLiveData;
    }

    @NotNull
    public final m0<State> getCarFinderStatesLiveData() {
        return this.carFinderStatesMutableLiveData;
    }

    public final void onAutoLocation() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00071(null), 3, (Object) null);
    }

    public final void onChangeGarageClicked() {
        this.analyticsUtils.trackChangeSectionClickCTA(this.guestParkingModel);
        this.carFinderEventsMutableLiveData.setValue(new Events.OnChangeGarageClicked(this.carFinderModel, this.parkModel));
    }

    public final void onChangeParkClicked(@Nullable CarFinderModel carFinderModel) {
        this.analyticsUtils.trackChangePropertyClickCTA(this.guestParkingModel);
        this.carFinderEventsMutableLiveData.setValue(new Events.OnChangeParkClicked(carFinderModel));
    }

    public final void onCreateManualFragment() {
        CarFinderModel carFinderModel = this.carFinderModel;
        if (carFinderModel != null) {
            if (this.locationCalled && !(this.location instanceof LocationModel.Empty)) {
                loadLocation();
                this.locationCalled = false;
                return;
            }
            this.carFinderStatesMutableLiveData.setValue(new State.ManualLoadedState(carFinderModel, null, null, null, null, true, false, 92, null));
            CarLocatorNewRelicUtils carLocatorNewRelicUtils = this.newRelicUtils;
            CarFinderModel carFinderModel2 = this.carFinderModel;
            carLocatorNewRelicUtils.logManualEnter(carFinderModel2 != null ? carFinderModel2.getParkingList() : null);
            this.analyticsUtils.trackGetStartedClick(CarLocatorAnalyticsUtils.START_MANUALENTRY_ACTION);
        }
    }

    public final void onGarageSelected(@Nullable CarFinderModel carFinderModel, @Nullable ParkModel parkModel, @NotNull String garageId) {
        GarageModel garageModel;
        List<GarageModel> garages;
        Object next;
        Intrinsics.checkNotNullParameter(garageId, "garageId");
        com.disney.wdpro.commons.livedata.b<Events> bVar = this.carFinderEventsMutableLiveData;
        if (parkModel == null || (garages = parkModel.getGarages()) == null) {
            garageModel = null;
        } else {
            Iterator<T> it = garages.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((GarageModel) next).getId(), garageId));
            garageModel = (GarageModel) next;
        }
        Events.OnGarageSelected onGarageSelected = new Events.OnGarageSelected(carFinderModel, parkModel, garageModel);
        this.newRelicUtils.logManualEnter(onGarageSelected.getParkModel(), onGarageSelected.getGarageModel());
        CarLocatorAnalyticsUtils carLocatorAnalyticsUtils = this.analyticsUtils;
        ParkModel parkModel2 = onGarageSelected.getParkModel();
        carLocatorAnalyticsUtils.trackLotClickCTA(parkModel2 != null ? parkModel2.getId() : null, garageId);
        bVar.setValue(onGarageSelected);
    }

    public final void onHubScreenPause() {
        this.reachabilityMonitor.A();
    }

    public final void onHubScreenResume() {
        this.reachabilityMonitor.z();
        reloadHubScreen();
    }

    public final void onInitMainScreen() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00081(null), 3, (Object) null);
    }

    public final void onLearnMoreButtonClicked(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00091(facilityId, null), 3, (Object) null);
    }

    public final void onLevelChangeClicked(@Nullable GarageModel garageModel) {
        this.analyticsUtils.trackChangeLevelClickCTA(this.guestParkingModel.getParkId(), getGarageId(), this.guestParkingModel.getLevelId());
        this.carFinderEventsMutableLiveData.setValue(new Events.OnLevelChangeClicked(this.carFinderModel, this.parkModel, garageModel));
    }

    public final void onLoadHubScreen() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00101(null), 3, (Object) null);
    }

    public final void onParkClicked(@NotNull String parkId) {
        Intrinsics.checkNotNullParameter(parkId, "parkId");
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00111(parkId, null), 3, (Object) null);
    }

    public final void onRowConfirmed() {
        onSaveGuestParking();
        this.carFinderEventsMutableLiveData.setValue(new Events.OnRowConfirmed(this.carFinderModel, this.parkModel));
    }

    public final void onSaveGuestParking() {
        kotlinx.coroutines.i.d(s1.a(this), (CoroutineContext) null, (r0) null, new C00121(null), 3, (Object) null);
    }

    public final void setCarFinderModel$car_locator_ui_release(@Nullable CarFinderModel carFinderModel) {
        this.carFinderModel = carFinderModel;
    }

    public final void setGarageId(@NotNull String garageId) {
        Intrinsics.checkNotNullParameter(garageId, "garageId");
        this.guestParkingModel.setGarage(garageId);
    }

    public final void setGuestParkingModel$car_locator_ui_release(@NotNull GuestParkingModel guestParkingModel) {
        Intrinsics.checkNotNullParameter(guestParkingModel, "guestParkingModel");
        CarFinderModel carFinderModel = this.carFinderModel;
        if (carFinderModel != null) {
            carFinderModel.setGuestParkingModel(guestParkingModel);
        }
        this.guestParkingModel = guestParkingModel;
    }

    public final void setLevelId(@Nullable String levelId) {
        this.guestParkingModel.setLevel(levelId);
    }

    public final void setLocationCalled$car_locator_ui_release(boolean locationCalled) {
        this.locationCalled = locationCalled;
    }

    public final void setLocationModel$car_locator_ui_release(@NotNull LocationModel locationModel) {
        Intrinsics.checkNotNullParameter(locationModel, "locationModel");
        this.location = locationModel;
    }

    public final void setLotId(@NotNull String lotId) {
        Intrinsics.checkNotNullParameter(lotId, "lotId");
        this.guestParkingModel.setLot(lotId);
    }

    public final void setParkModel$car_locator_ui_release(@Nullable ParkModel parkModel) {
        this.parkModel = parkModel;
    }

    public final void setPropertyId(@NotNull String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        GuestParkingModel guestParkingModel = this.guestParkingModel;
        ParkModel parkModel = this.parkModel;
        guestParkingModel.setDLR(parkModel != null ? Boolean.valueOf(parkModel.isDLR()) : null);
        this.guestParkingModel.setParkId(id);
    }

    public final void setRowValue(@NotNull String rowValue) {
        Intrinsics.checkNotNullParameter(rowValue, "rowValue");
        this.guestParkingModel.setRow(rowValue);
    }

    public final void startTracking() {
        if (this.locationRepository.isLocationTracking()) {
            return;
        }
        this.locationRepository.startLocationTracking();
    }

    public final void stopTracking() {
        if (this.locationRepository.isLocationTracking()) {
            this.locationRepository.stopLocationTracking();
        }
    }

    public final void trackBackCTAAction() {
        this.analyticsUtils.trackCarLocatorBackAction();
    }

    public final void trackCloseCTAAction() {
        this.analyticsUtils.trackCarLocatorCloseAction();
    }

    public final void trackContinueCTAAction() {
        this.analyticsUtils.trackContinueButtonCTA();
    }

    public final void trackDismissCTAAction() {
        this.analyticsUtils.trackCarLocatorDismissAction();
    }

    public final void trackNoPropertySelectedState() {
        this.analyticsUtils.trackNoPropertySelectedState();
    }

    public final void trackNoRowSelectedState() {
        this.analyticsUtils.trackNoRowSelectedState(this.guestParkingModel, this.locationCalled ? String.valueOf(this.location) : null);
        this.locationCalled = false;
    }

    public final void trackPropertySelectionOptionsState(@Nullable String trackId, @Nullable String trackTier) {
        CarLocatorAnalyticsUtils carLocatorAnalyticsUtils = this.analyticsUtils;
        if (trackTier == null) {
            trackTier = "";
        }
        if (trackId == null) {
            trackId = "";
        }
        carLocatorAnalyticsUtils.trackPropertySelectionOptionsState(trackTier, trackId);
    }

    public final void trackSavedState() {
        GuestParkingModel guestParkingModel;
        CarFinderModel carFinderModel = this.carFinderModel;
        if (carFinderModel == null || (guestParkingModel = carFinderModel.getGuestParkingModel()) == null) {
            return;
        }
        this.analyticsUtils.trackSavedState(guestParkingModel);
    }

    public final void trackSelectLevelAction() {
        this.analyticsUtils.trackSelectLevelAction();
    }

    public final void trackSelectRowAction() {
        this.analyticsUtils.trackSelectRowAction(this.guestParkingModel.getParkId(), Intrinsics.areEqual(this.guestParkingModel.getIsDLR(), Boolean.FALSE) ? getGarageId() : this.guestParkingModel.getLevelId());
    }

    public final void trackTFAExitAction() {
        this.analyticsUtils.trackErrorExitCTA();
    }

    public final void trackTFAManuallyEntryAction() {
        this.analyticsUtils.trackErrorManuallyEnterCTA();
    }

    public final void trackTooFarAwayState(@Nullable String header, @Nullable String message) {
        this.analyticsUtils.trackTooFarAwayState(header, message);
    }
}
