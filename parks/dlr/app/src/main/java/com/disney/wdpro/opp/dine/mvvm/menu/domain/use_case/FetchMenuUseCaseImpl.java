package com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case;

import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.opp.dine.common.ArrivalWindow;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.OppSession;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowOffer;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityWrapper;
import com.disney.wdpro.opp.dine.data.services.order.moo.model.DinePlan;
import com.disney.wdpro.opp.dine.monitoring.utils.LoadMenuErrorType;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderArrivalWindowsRepository;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.models.FetchMenuResponse;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.models.MobileOrderMenuErrorModel;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.models.MobileOrderTutorialModel;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MenuErrorException;
import com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepository;
import com.disney.wdpro.opp.dine.mvvm.menu.monitoring.MenuEventRecorderWrapper;
import com.disney.wdpro.opp.dine.mvvm.wasabi.analytics.WasabiAnalyticsHelper;
import com.disney.wdpro.opp.dine.service.manager.OppDataStorageManager;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.disney.wdpro.opp.dine.ui.model.MenuErrorRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.TutorialInterstitialRecyclerModel;
import com.disney.wdpro.opp.dine.util.AuthenticationUtils;
import com.disney.wdpro.opp.dine.util.OppAnalyticsHelper;
import com.disney.wdpro.opp.dine.util.OppTimeFormatter;
import com.disney.wdpro.opp.dine.util.crash_helper.OppCrashHelper;
import java.util.Date;
import java.util.List;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ro.x;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0001\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010$\u001a\u00020#2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 H\u0082@¢\u0006\u0004\b$\u0010%J\u0010\u0010'\u001a\u00020&H\u0082@¢\u0006\u0004\b'\u0010(J\u0017\u0010+\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00022\u0006\u0010*\u001a\u00020)H\u0002¢\u0006\u0004\b-\u0010,J\u001e\u00100\u001a\u00020#2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0 H\u0082@¢\u0006\u0004\b0\u0010%J\u0010\u00101\u001a\u00020#H\u0096B¢\u0006\u0004\b1\u0010(J\u001a\u00103\u001a\u00020#2\b\u00102\u001a\u0004\u0018\u00010.H\u0087@¢\u0006\u0004\b3\u00104J\u001d\u00108\u001a\b\u0012\u0004\u0012\u00020.0 2\u0006\u00105\u001a\u00020!H\u0007¢\u0006\u0004\b6\u00107J\u001a\u0010:\u001a\u00020#2\b\u0010/\u001a\u0004\u0018\u000109H\u0087@¢\u0006\u0004\b:\u0010;J\u001e\u0010>\u001a\u00020#2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0 H\u0087@¢\u0006\u0004\b>\u0010%J\u0017\u0010?\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b?\u0010@J)\u0010E\u001a\u00020D2\u0006\u0010*\u001a\u00020)2\u0010\b\u0002\u0010C\u001a\n\u0012\u0004\u0012\u00020B\u0018\u00010AH\u0007¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020&2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\bG\u0010HJ\u000f\u0010I\u001a\u00020&H\u0016¢\u0006\u0004\bI\u0010JR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010KR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010LR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010MR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010NR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010OR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010PR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010QR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010RR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010SR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010TR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010UR\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010VR\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010WR\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010XR\u0018\u00102\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010Y¨\u0006Z"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "facilityId", "Lro/x;", "finderItem", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "oppSession", "Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;", "menuEventRecorderWrapper", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepository;", "menuRepository", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "arrivalWindowRepository", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "oppTimeFormatter", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "mobileOrderCopyProvider", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "oppAnalyticsHelper", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "oppCrashHelper", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "oppDataStorageManager", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", "Lyp/b;", "dispatcherProvider", "<init>", "(Ljava/lang/String;Lro/x;Lcom/disney/wdpro/opp/dine/common/OppSession;Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepository;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;Lcom/disney/wdpro/httpclient/authentication/f;Lyp/b;)V", "Lkotlin/Result;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityWrapper;", "facilityWrapperResult", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/FetchMenuResponse;", "onFacilityMenuResult", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "thawSelectedArrivalWindow", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorType", "getErrorMessage", "(I)Ljava/lang/String;", "getErrorCtaName", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "event", "onVNFacilityResult", "invoke", "facility", "onFacilityMenuSuccess", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "facilityWrapper", "validateFacilityWrapper-IoAF18A", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityWrapper;)Ljava/lang/Object;", "validateFacilityWrapper", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MenuErrorException;", "onFacilityMenuFailure", "(Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MenuErrorException;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/data/services/order/moo/model/DinePlan;", WasabiAnalyticsHelper.KEY_RESULT, "onDinePlanResult", "appendPreviewToFacilityId", "(Ljava/lang/String;)Ljava/lang/String;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/httpclient/h0$a;", "menuGatingErrors", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/MobileOrderMenuErrorModel;", "getMobileOrderMenuErrorAndTrackState", "(ILjava/util/List;)Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/models/MobileOrderMenuErrorModel;", "trackActionMenuError", "(I)V", "trackStartOrderFromTutorial", "()V", "Ljava/lang/String;", "Lro/x;", "Lcom/disney/wdpro/opp/dine/common/OppSession;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/monitoring/MenuEventRecorderWrapper;", "Lcom/disney/wdpro/opp/dine/mvvm/menu/domain/repository/MobileOrderMenuRepository;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderArrivalWindowsRepository;", "Lcom/disney/wdpro/opp/dine/util/OppTimeFormatter;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "Lcom/disney/wdpro/opp/dine/util/OppAnalyticsHelper;", "Lcom/disney/wdpro/opp/dine/util/crash_helper/OppCrashHelper;", "Lcom/disney/wdpro/opp/dine/service/manager/OppDataStorageManager;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Lyp/b;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFetchMenuUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FetchMenuUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCaseImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,385:1\n1#2:386\n37#3,2:387\n*S KotlinDebug\n*F\n+ 1 FetchMenuUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/menu/domain/use_case/FetchMenuUseCaseImpl\n*L\n309#1:387,2\n*E\n"})
public final class FetchMenuUseCaseImpl implements FetchMenuUseCase {
    public static final int $stable = 8;

    @NotNull
    private final MobileOrderArrivalWindowsRepository arrivalWindowRepository;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final yp.b dispatcherProvider;

    @Nullable
    private Facility facility;

    @Nullable
    private final String facilityId;

    @Nullable
    private final x finderItem;

    @NotNull
    private final MenuEventRecorderWrapper menuEventRecorderWrapper;

    @NotNull
    private final MobileOrderMenuRepository menuRepository;

    @NotNull
    private final MobileOrderCopyProvider mobileOrderCopyProvider;

    @NotNull
    private final OppAnalyticsHelper oppAnalyticsHelper;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final OppCrashHelper oppCrashHelper;

    @NotNull
    private final OppDataStorageManager oppDataStorageManager;

    @NotNull
    private final OppSession oppSession;

    @NotNull
    private final OppTimeFormatter oppTimeFormatter;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl$invoke$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl", f = "FetchMenuUseCaseImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR}, l = {63, 69, 79, 82}, m = "invoke", n = {"updatedFacilityId", "arrivalWindow", "offer", "updatedFacilityId", "arrivalWindow", "offer", "facilityWrapperResult", "updatedFacilityId", "updatedFacilityId", "facilityWrapperResult"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$0", "L$1"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchMenuUseCaseImpl.this.invoke(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl$onDinePlanResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl", f = "FetchMenuUseCaseImpl.kt", i = {0, 0}, l = {248}, m = "onDinePlanResult", n = {WasabiAnalyticsHelper.KEY_RESULT, "fetchMenuResponse"}, s = {"L$0", "L$1"}, v = 1)
    static final class C00441 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C00441(Continuation<? super C00441> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchMenuUseCaseImpl.this.onDinePlanResult(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl$onFacilityMenuFailure$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl", f = "FetchMenuUseCaseImpl.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {209, 210}, m = "onFacilityMenuFailure", n = {"event", "eventThrowable", "fetchMenuResponse", "event", "eventThrowable", "fetchMenuResponse", "resultFacility"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, v = 1)
    static final class C00451 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00451(Continuation<? super C00451> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchMenuUseCaseImpl.this.onFacilityMenuFailure(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl$onFacilityMenuSuccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl", f = "FetchMenuUseCaseImpl.kt", i = {0, 1, 1, 2, 2, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR, OppVnInitErrorType.VN_CORE_MODULE_ERROR}, l = {107, 121, 140, 145}, m = "onFacilityMenuSuccess", n = {"facility", "facility", "facilityMenu", "facility", "facilityMenu", "facility", "facilityMenu", "dinePlanResult"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2"}, v = 1)
    static final class C00461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00461(Continuation<? super C00461> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchMenuUseCaseImpl.this.onFacilityMenuSuccess(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl$onVNFacilityResult$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl", f = "FetchMenuUseCaseImpl.kt", i = {0}, l = {370}, m = "onVNFacilityResult", n = {"event"}, s = {"L$0"}, v = 1)
    static final class C00471 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00471(Continuation<? super C00471> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FetchMenuUseCaseImpl.this.onVNFacilityResult(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl$thawSelectedArrivalWindow$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCaseImpl$thawSelectedArrivalWindow$2", f = "FetchMenuUseCaseImpl.kt", i = {}, l = {301}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return FetchMenuUseCaseImpl.this.new AnonymousClass2(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository = FetchMenuUseCaseImpl.this.arrivalWindowRepository;
                String offerRequestId = FetchMenuUseCaseImpl.this.oppSession.getArrivalWindow().getOfferRequestId();
                this.label = 1;
                if (mobileOrderArrivalWindowsRepository.thawArrivalWindow(offerRequestId, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            FetchMenuUseCaseImpl.this.menuEventRecorderWrapper.recordThawArrivalWindowEvent();
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public FetchMenuUseCaseImpl(@Nullable String str, @Nullable x xVar, @NotNull OppSession oppSession, @NotNull MenuEventRecorderWrapper menuEventRecorderWrapper, @NotNull MobileOrderMenuRepository mobileOrderMenuRepository, @NotNull MobileOrderArrivalWindowsRepository mobileOrderArrivalWindowsRepository, @NotNull OppTimeFormatter oppTimeFormatter, @NotNull OppConfiguration oppConfiguration, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull OppAnalyticsHelper oppAnalyticsHelper, @NotNull OppCrashHelper oppCrashHelper, @NotNull OppDataStorageManager oppDataStorageManager, @NotNull f fVar, @Named(MobileOrderLocationsRepositoryModule.MO_DISPATCHER_PROVIDER) @NotNull yp.b bVar) {
        Intrinsics.checkNotNullParameter(oppSession, "oppSession");
        Intrinsics.checkNotNullParameter(menuEventRecorderWrapper, "menuEventRecorderWrapper");
        Intrinsics.checkNotNullParameter(mobileOrderMenuRepository, "menuRepository");
        Intrinsics.checkNotNullParameter(mobileOrderArrivalWindowsRepository, "arrivalWindowRepository");
        Intrinsics.checkNotNullParameter(oppTimeFormatter, "oppTimeFormatter");
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "mobileOrderCopyProvider");
        Intrinsics.checkNotNullParameter(oppAnalyticsHelper, "oppAnalyticsHelper");
        Intrinsics.checkNotNullParameter(oppCrashHelper, "oppCrashHelper");
        Intrinsics.checkNotNullParameter(oppDataStorageManager, "oppDataStorageManager");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(bVar, "dispatcherProvider");
        this.facilityId = str;
        this.finderItem = xVar;
        this.oppSession = oppSession;
        this.menuEventRecorderWrapper = menuEventRecorderWrapper;
        this.menuRepository = mobileOrderMenuRepository;
        this.arrivalWindowRepository = mobileOrderArrivalWindowsRepository;
        this.oppTimeFormatter = oppTimeFormatter;
        this.oppConfiguration = oppConfiguration;
        this.mobileOrderCopyProvider = mobileOrderCopyProvider;
        this.oppAnalyticsHelper = oppAnalyticsHelper;
        this.oppCrashHelper = oppCrashHelper;
        this.oppDataStorageManager = oppDataStorageManager;
        this.authenticationManager = fVar;
        this.dispatcherProvider = bVar;
    }

    private final String getErrorCtaName(int errorType) {
        return errorType == 4 ? this.mobileOrderCopyProvider.getBuildYourOrderLoadFailedButton() : this.mobileOrderCopyProvider.getBuildYourOrderSelectAnotherLocationButton();
    }

    private final String getErrorMessage(int errorType) {
        if (errorType == 0) {
            return this.mobileOrderCopyProvider.getLocationClosedMessage();
        }
        if (errorType == 1) {
            return this.mobileOrderCopyProvider.getBuildYourOrderOrderDisableError();
        }
        if (errorType == 2) {
            return this.mobileOrderCopyProvider.getBuildYourOrderNoArrivalWindowError();
        }
        if (errorType == 3) {
            return this.mobileOrderCopyProvider.getBuildYourOrderRestaurantClosedError();
        }
        if (errorType != 4) {
            return errorType != 5 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : this.mobileOrderCopyProvider.getBuildYourOrderGatedAffiliationsErrorMessage();
        }
        return this.mobileOrderCopyProvider.getBuildYourOrderLoadFailedButton();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderMenuErrorModel getMobileOrderMenuErrorAndTrackState$default(FetchMenuUseCaseImpl fetchMenuUseCaseImpl, int i, List list, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            list = null;
        }
        return fetchMenuUseCaseImpl.getMobileOrderMenuErrorAndTrackState(i, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object onFacilityMenuResult(Object obj, Continuation<? super FetchMenuResponse> continuation) {
        if (!Result.isSuccess-impl(obj)) {
            Throwable th = Result.exceptionOrNull-impl(obj);
            return onFacilityMenuFailure(th instanceof MenuErrorException ? (MenuErrorException) th : null, continuation);
        }
        if (Result.isFailure-impl(obj)) {
            obj = null;
        }
        FacilityWrapper facilityWrapper = (FacilityWrapper) obj;
        Result result = facilityWrapper != null ? Result.box-impl(m221validateFacilityWrapperIoAF18A(facilityWrapper)) : null;
        if (result == null || !Result.isSuccess-impl(result.unbox-impl())) {
            Throwable th2 = result != null ? Result.exceptionOrNull-impl(result.unbox-impl()) : null;
            return onFacilityMenuFailure(th2 instanceof MenuErrorException ? (MenuErrorException) th2 : null, continuation);
        }
        Object obj2 = result.unbox-impl();
        return onFacilityMenuSuccess((Facility) (Result.isFailure-impl(obj2) ? null : obj2), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object onVNFacilityResult(Object obj, Continuation<? super FetchMenuResponse> continuation) {
        C00471 c00471;
        if (continuation instanceof C00471) {
            c00471 = (C00471) continuation;
            int i = c00471.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00471.label = i - Integer.MIN_VALUE;
            } else {
                c00471 = new C00471(continuation);
            }
        } else {
            c00471 = new C00471(continuation);
        }
        Object obj2 = c00471.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00471.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (Result.isSuccess-impl(obj)) {
                Facility facility = (Facility) (Result.isFailure-impl(obj) ? null : obj);
                this.facility = facility;
                this.oppSession.setFacility(facility);
            }
            c00471.L$0 = SpillingKt.nullOutSpilledVariable(obj);
            c00471.label = 1;
            if (thawSelectedArrivalWindow(c00471) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return new FetchMenuResponse(null, null, getMobileOrderMenuErrorAndTrackState$default(this, 1, null, 2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object thawSelectedArrivalWindow(Continuation<? super Unit> continuation) {
        Object objG = i.g(this.dispatcherProvider.io(), new AnonymousClass2(null), continuation);
        return objG == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objG : Unit.INSTANCE;
    }

    @NotNull
    public final String appendPreviewToFacilityId(@NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        if (!this.oppConfiguration.isPreviewMenuEnabled() || facilityId.length() <= 0) {
            return facilityId;
        }
        String[] strArr = (String[]) new Regex(FetchHomeLocationsUseCaseImpl.EMPTY_STRING).split(facilityId, 2).toArray(new String[0]);
        return strArr[0] + "PREVIEW" + strArr[1];
    }

    @NotNull
    public final MobileOrderMenuErrorModel getMobileOrderMenuErrorAndTrackState(int errorType, @Nullable List<? extends h0.a> menuGatingErrors) {
        String errorMessage = getErrorMessage(errorType);
        String errorCtaName = getErrorCtaName(errorType);
        List<? extends h0.a> list = menuGatingErrors;
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (list != null && !list.isEmpty()) {
            MobileOrderCopyProvider mobileOrderCopyProvider = this.mobileOrderCopyProvider;
            h0.a aVar = (h0.a) CollectionsKt.firstOrNull(menuGatingErrors);
            String systemErrorCode = aVar != null ? aVar.getSystemErrorCode() : null;
            if (systemErrorCode != null) {
                str = systemErrorCode;
            }
            Pair pairMenuGatingErrorCopy = mobileOrderCopyProvider.menuGatingErrorCopy(str);
            str = (String) pairMenuGatingErrorCopy.getFirst();
            errorMessage = (String) pairMenuGatingErrorCopy.getSecond();
        }
        this.oppAnalyticsHelper.trackStateMenuError(this.finderItem, errorMessage);
        return new MobileOrderMenuErrorModel(this.mobileOrderCopyProvider.getBuildYourOrderScreenHeader(), new MenuErrorRecyclerModel(errorType, errorMessage, errorCtaName, str));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ee A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x012f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCase
    @Nullable
    public Object invoke(@NotNull Continuation<? super FetchMenuResponse> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objM216getFacilityMenuWrapperBWLJW6A$default;
        String str;
        ArrivalWindow arrivalWindow;
        ArrivalWindowOffer arrivalWindowOffer;
        String str2;
        Object obj;
        Object objOnFacilityMenuResult;
        Object objOnFacilityMenuResult2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj2 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            String str3 = this.facilityId;
            if (str3 == null) {
                str3 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
            }
            String strAppendPreviewToFacilityId = appendPreviewToFacilityId(str3);
            if (this.oppSession.getFeatureToggle().isATWEnabled()) {
                arrivalWindow = this.oppSession.getArrivalWindow();
                Intrinsics.checkNotNullExpressionValue(arrivalWindow, "getArrivalWindow(...)");
                if (!arrivalWindow.hasArrivalWindowOffer()) {
                    return new FetchMenuResponse(null, null, getMobileOrderMenuErrorAndTrackState$default(this, 2, null, 2, null), 3, null);
                }
                arrivalWindowOffer = arrivalWindow.getFrozenArrivalWindow().getArrivalWindowOffer();
                MobileOrderMenuRepository mobileOrderMenuRepository = this.menuRepository;
                String startDateTime = arrivalWindowOffer.getStartDateTime();
                String endDateTime = arrivalWindowOffer.getEndDateTime();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(strAppendPreviewToFacilityId);
                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(arrivalWindow);
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(arrivalWindowOffer);
                anonymousClass2.label = 1;
                Object objMo219getFacilityMenuWrapperBWLJW6A = mobileOrderMenuRepository.mo219getFacilityMenuWrapperBWLJW6A(strAppendPreviewToFacilityId, startDateTime, endDateTime, anonymousClass2);
                if (objMo219getFacilityMenuWrapperBWLJW6A != coroutine_suspended) {
                    str2 = strAppendPreviewToFacilityId;
                    obj = objMo219getFacilityMenuWrapperBWLJW6A;
                    this.menuEventRecorderWrapper.recordChooseArrivalWindowLoadMenuBegin();
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(arrivalWindow);
                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(arrivalWindowOffer);
                    anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(obj);
                    anonymousClass2.label = 2;
                    objOnFacilityMenuResult = onFacilityMenuResult(obj, anonymousClass2);
                    if (objOnFacilityMenuResult == coroutine_suspended) {
                        return objOnFacilityMenuResult;
                    }
                }
            } else {
                this.menuEventRecorderWrapper.recordChooseArrivalWindowLoadMenuBegin();
                MobileOrderMenuRepository mobileOrderMenuRepository2 = this.menuRepository;
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(strAppendPreviewToFacilityId);
                anonymousClass2.label = 3;
                objM216getFacilityMenuWrapperBWLJW6A$default = MobileOrderMenuRepository.m216getFacilityMenuWrapperBWLJW6A$default(mobileOrderMenuRepository2, strAppendPreviewToFacilityId, null, null, anonymousClass2, 6, null);
                if (objM216getFacilityMenuWrapperBWLJW6A$default != coroutine_suspended) {
                    str = strAppendPreviewToFacilityId;
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(objM216getFacilityMenuWrapperBWLJW6A$default);
                    anonymousClass2.label = 4;
                    objOnFacilityMenuResult2 = onFacilityMenuResult(objM216getFacilityMenuWrapperBWLJW6A$default, anonymousClass2);
                    if (objOnFacilityMenuResult2 == coroutine_suspended) {
                        return objOnFacilityMenuResult2;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                } else if (i2 == 3) {
                    str = (String) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(obj2);
                    objM216getFacilityMenuWrapperBWLJW6A$default = ((Result) obj2).unbox-impl();
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(objM216getFacilityMenuWrapperBWLJW6A$default);
                    anonymousClass2.label = 4;
                    objOnFacilityMenuResult2 = onFacilityMenuResult(objM216getFacilityMenuWrapperBWLJW6A$default, anonymousClass2);
                    if (objOnFacilityMenuResult2 == coroutine_suspended) {
                        return objOnFacilityMenuResult2;
                    }
                } else if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
                return obj2;
            }
            arrivalWindowOffer = (ArrivalWindowOffer) anonymousClass2.L$2;
            arrivalWindow = (ArrivalWindow) anonymousClass2.L$1;
            str2 = (String) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj2);
            obj = ((Result) obj2).unbox-impl();
            this.menuEventRecorderWrapper.recordChooseArrivalWindowLoadMenuBegin();
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(str2);
            anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(arrivalWindow);
            anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(arrivalWindowOffer);
            anonymousClass2.L$3 = SpillingKt.nullOutSpilledVariable(obj);
            anonymousClass2.label = 2;
            objOnFacilityMenuResult = onFacilityMenuResult(obj, anonymousClass2);
            if (objOnFacilityMenuResult == coroutine_suspended) {
                return objOnFacilityMenuResult;
            }
        }
        return coroutine_suspended;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Nullable
    public final Object onDinePlanResult(@NotNull Object obj, @NotNull Continuation<? super FetchMenuResponse> continuation) {
        C00441 c00441;
        FetchMenuResponse fetchMenuResponseCopy$default;
        if (continuation instanceof C00441) {
            c00441 = (C00441) continuation;
            int i = c00441.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00441.label = i - Integer.MIN_VALUE;
            } else {
                c00441 = new C00441(continuation);
            }
        } else {
            c00441 = new C00441(continuation);
        }
        Object obj2 = c00441.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00441.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            FetchMenuResponse fetchMenuResponse = new FetchMenuResponse(null, null, null, 7, null);
            Facility facility = this.facility;
            if (facility != null) {
                if ((facility != null ? facility.getFacilityMenu() : null) != null) {
                    if (Result.isSuccess-impl(obj)) {
                        OppSession oppSession = this.oppSession;
                        if (Result.isFailure-impl(obj)) {
                            obj = null;
                        }
                        oppSession.setDinePlan((DinePlan) obj);
                        if (!this.oppSession.getDinePlanStatus().isAccepted() || this.oppDataStorageManager.containsKeyInSharedPreferences(AuthenticationUtils.obtainSwidHash(this.authenticationManager))) {
                            this.oppAnalyticsHelper.endTimeTrackingAction();
                            Facility facility2 = this.facility;
                            fetchMenuResponseCopy$default = FetchMenuResponse.copy$default(fetchMenuResponse, facility2 != null ? facility2.getFacilityMenu() : null, null, null, 6, null);
                        } else {
                            this.oppAnalyticsHelper.trackStateTutorial(this.oppSession);
                            fetchMenuResponseCopy$default = FetchMenuResponse.copy$default(fetchMenuResponse, null, new MobileOrderTutorialModel(this.mobileOrderCopyProvider.getBuildYourOrderTutorialHeader(), new TutorialInterstitialRecyclerModel(this.mobileOrderCopyProvider.getBuildYourOrderStartOrderButton(), this.mobileOrderCopyProvider.getBuildYourOrderTutorialDisclaimer())), null, 5, null);
                        }
                        this.menuEventRecorderWrapper.recordDDPBalanceSuccess(this.oppSession.getDinePlanStatus());
                    } else {
                        this.oppCrashHelper.recordDinePlanEligibilityErrorEvent(Result.exceptionOrNull-impl(obj), this.oppSession);
                        this.oppAnalyticsHelper.endTimeTrackingAction();
                        this.menuEventRecorderWrapper.recordDDPBalanceFailure(Result.exceptionOrNull-impl(obj), this.oppSession.getDinePlanStatus());
                        Facility facility3 = this.facility;
                        fetchMenuResponseCopy$default = FetchMenuResponse.copy$default(fetchMenuResponse, facility3 != null ? facility3.getFacilityMenu() : null, null, null, 6, null);
                    }
                    this.menuEventRecorderWrapper.recordLoadMenuSuccess(this.oppSession.getDinePlanStatus(), this.oppSession.isInventoryCheckEnabled());
                    return fetchMenuResponseCopy$default;
                }
            }
            this.menuEventRecorderWrapper.recordDDPBalanceFailure(new Throwable(this.mobileOrderCopyProvider.getBuildYourOrderOrderDisableError()), this.oppSession.getDinePlanStatus());
            c00441.L$0 = SpillingKt.nullOutSpilledVariable(obj);
            c00441.L$1 = SpillingKt.nullOutSpilledVariable(fetchMenuResponse);
            c00441.label = 1;
            if (thawSelectedArrivalWindow(c00441) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj2);
        }
        return new FetchMenuResponse(null, null, getMobileOrderMenuErrorAndTrackState$default(this, 1, null, 2, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0148, code lost:
    
        if (r1 == r3) goto L44;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onFacilityMenuFailure(@Nullable MenuErrorException menuErrorException, @NotNull Continuation<? super FetchMenuResponse> continuation) {
        C00451 c00451;
        Object objMo218getFacilityByIdgIAlus;
        MenuErrorException menuErrorException2;
        Throwable th;
        FetchMenuResponse fetchMenuResponse;
        if (continuation instanceof C00451) {
            c00451 = (C00451) continuation;
            int i = c00451.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00451.label = i - Integer.MIN_VALUE;
            } else {
                c00451 = new C00451(continuation);
            }
        } else {
            c00451 = new C00451(continuation);
        }
        Object objOnVNFacilityResult = c00451.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00451.label;
        if (i2 != 0) {
            if (i2 == 1) {
                fetchMenuResponse = (FetchMenuResponse) c00451.L$2;
                th = (Throwable) c00451.L$1;
                menuErrorException2 = (MenuErrorException) c00451.L$0;
                ResultKt.throwOnFailure(objOnVNFacilityResult);
                objMo218getFacilityByIdgIAlus = ((Result) objOnVNFacilityResult).unbox-impl();
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objOnVNFacilityResult);
            }
            return (FetchMenuResponse) objOnVNFacilityResult;
        }
        ResultKt.throwOnFailure(objOnVNFacilityResult);
        if (menuErrorException == null) {
            return new FetchMenuResponse(null, null, getMobileOrderMenuErrorAndTrackState$default(this, 4, null, 2, null), 3, null);
        }
        Throwable throwable = menuErrorException.getThrowable();
        FetchMenuResponse fetchMenuResponse2 = new FetchMenuResponse(null, null, null, 7, null);
        OppCrashHelper.recordInitializationLoadMenuErrorEvent$default(this.oppCrashHelper, throwable, this.oppSession.getFacility().getId(), (String) null, 4, (Object) null);
        if (!menuErrorException.isInvalidParametersErrorCode() && !menuErrorException.isOrdersDisabled()) {
            if (menuErrorException.isMenuGating()) {
                this.menuEventRecorderWrapper.recordLoadMenuFailure(LoadMenuErrorType.MenuGated);
                return FetchMenuResponse.copy$default(fetchMenuResponse2, null, null, getMobileOrderMenuErrorAndTrackState(5, menuErrorException.getMenuGatingErrors()), 3, null);
            }
            Integer errorCode = menuErrorException.getErrorCode();
            if (errorCode != null && errorCode.intValue() == -2) {
                this.menuEventRecorderWrapper.recordLoadMenuFailure(throwable, LoadMenuErrorType.ParsingMenu);
                return FetchMenuResponse.copy$default(fetchMenuResponse2, null, null, getMobileOrderMenuErrorAndTrackState$default(this, 4, null, 2, null), 3, null);
            }
            this.menuEventRecorderWrapper.recordLoadMenuFailure(throwable);
            return FetchMenuResponse.copy$default(fetchMenuResponse2, null, null, getMobileOrderMenuErrorAndTrackState$default(this, 4, null, 2, null), 3, null);
        }
        this.menuEventRecorderWrapper.recordLoadMenuFailure(LoadMenuErrorType.LocationDisabled);
        MobileOrderMenuRepository mobileOrderMenuRepository = this.menuRepository;
        String id = this.oppSession.getFacility().getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        c00451.L$0 = SpillingKt.nullOutSpilledVariable(menuErrorException);
        c00451.L$1 = SpillingKt.nullOutSpilledVariable(throwable);
        c00451.L$2 = SpillingKt.nullOutSpilledVariable(fetchMenuResponse2);
        c00451.label = 1;
        objMo218getFacilityByIdgIAlus = mobileOrderMenuRepository.mo218getFacilityByIdgIAlus(id, c00451);
        if (objMo218getFacilityByIdgIAlus != coroutine_suspended) {
            menuErrorException2 = menuErrorException;
            th = throwable;
            fetchMenuResponse = fetchMenuResponse2;
        }
        return coroutine_suspended;
        c00451.L$0 = SpillingKt.nullOutSpilledVariable(menuErrorException2);
        c00451.L$1 = SpillingKt.nullOutSpilledVariable(th);
        c00451.L$2 = SpillingKt.nullOutSpilledVariable(fetchMenuResponse);
        c00451.L$3 = SpillingKt.nullOutSpilledVariable(objMo218getFacilityByIdgIAlus);
        c00451.label = 2;
        objOnVNFacilityResult = onVNFacilityResult(objMo218getFacilityByIdgIAlus, c00451);
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0154 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (thawSelectedArrivalWindow(r3) == r4) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c3, code lost:
    
        if (thawSelectedArrivalWindow(r3) == r4) goto L50;
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object onFacilityMenuSuccess(@Nullable Facility facility, @NotNull Continuation<? super FetchMenuResponse> continuation) {
        C00461 c00461;
        FacilityMenu facilityMenu;
        Object objMo217getDinePlanEligibilitygIAlus;
        Object objOnDinePlanResult;
        Facility facility2 = facility;
        if (continuation instanceof C00461) {
            c00461 = (C00461) continuation;
            int i = c00461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00461.label = i - Integer.MIN_VALUE;
            } else {
                c00461 = new C00461(continuation);
            }
        } else {
            c00461 = new C00461(continuation);
        }
        Object obj = c00461.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00461.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            this.facility = facility2;
            if (facility2 == null || facility2.hasActiveMealPeriod()) {
                facilityMenu = facility2 != null ? facility2.getFacilityMenu() : null;
                if (facilityMenu == null) {
                    c00461.L$0 = SpillingKt.nullOutSpilledVariable(facility2);
                    c00461.L$1 = SpillingKt.nullOutSpilledVariable(facilityMenu);
                    c00461.label = 2;
                } else {
                    if (this.oppSession.getCart().isInitialized()) {
                        this.oppSession.setFacility(facility2);
                    } else {
                        this.oppSession.initializeCart(facility2);
                    }
                    this.menuEventRecorderWrapper.recordChooseArrivalWindowLoadMenuSuccess(this.oppSession.getDinePlanStatus(), this.oppSession.isInventoryCheckEnabled());
                    if (!this.oppSession.getFeatureToggle().isDinePlanEnabled()) {
                        this.oppSession.getDinePlanStatus().disableDinePlan();
                        this.oppAnalyticsHelper.endTimeTrackingAction();
                        return new FetchMenuResponse(facilityMenu, null, null, 6, null);
                    }
                    this.menuEventRecorderWrapper.recordDDPBalanceBegin();
                    MobileOrderMenuRepository mobileOrderMenuRepository = this.menuRepository;
                    Date time = this.oppTimeFormatter.getDestinationTimeObj().i().getTime();
                    Intrinsics.checkNotNullExpressionValue(time, "getTime(...)");
                    c00461.L$0 = SpillingKt.nullOutSpilledVariable(facility2);
                    c00461.L$1 = SpillingKt.nullOutSpilledVariable(facilityMenu);
                    c00461.label = 3;
                    objMo217getDinePlanEligibilitygIAlus = mobileOrderMenuRepository.mo217getDinePlanEligibilitygIAlus(time, c00461);
                    if (objMo217getDinePlanEligibilitygIAlus != coroutine_suspended) {
                        c00461.L$0 = SpillingKt.nullOutSpilledVariable(facility2);
                        c00461.L$1 = SpillingKt.nullOutSpilledVariable(facilityMenu);
                        c00461.L$2 = SpillingKt.nullOutSpilledVariable(objMo217getDinePlanEligibilitygIAlus);
                        c00461.label = 4;
                        objOnDinePlanResult = onDinePlanResult(objMo217getDinePlanEligibilitygIAlus, c00461);
                        if (objOnDinePlanResult == coroutine_suspended) {
                            return objOnDinePlanResult;
                        }
                    }
                }
            } else {
                c00461.L$0 = facility2;
                c00461.label = 1;
            }
        } else {
            if (i2 == 1) {
                facility2 = (Facility) c00461.L$0;
                ResultKt.throwOnFailure(obj);
                this.oppSession.setFacility(facility2);
                this.menuEventRecorderWrapper.recordLoadMenuFailure(LoadMenuErrorType.LocationNotServing);
                return new FetchMenuResponse(null, null, getMobileOrderMenuErrorAndTrackState$default(this, 0, null, 2, null), 3, null);
            }
            if (i2 == 2) {
                ResultKt.throwOnFailure(obj);
                return new FetchMenuResponse(null, null, getMobileOrderMenuErrorAndTrackState$default(this, 1, null, 2, null), 3, null);
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            FacilityMenu facilityMenu2 = (FacilityMenu) c00461.L$1;
            Facility facility3 = (Facility) c00461.L$0;
            ResultKt.throwOnFailure(obj);
            objMo217getDinePlanEligibilitygIAlus = ((Result) obj).unbox-impl();
            facilityMenu = facilityMenu2;
            facility2 = facility3;
            c00461.L$0 = SpillingKt.nullOutSpilledVariable(facility2);
            c00461.L$1 = SpillingKt.nullOutSpilledVariable(facilityMenu);
            c00461.L$2 = SpillingKt.nullOutSpilledVariable(objMo217getDinePlanEligibilitygIAlus);
            c00461.label = 4;
            objOnDinePlanResult = onDinePlanResult(objMo217getDinePlanEligibilitygIAlus, c00461);
            if (objOnDinePlanResult == coroutine_suspended) {
                return objOnDinePlanResult;
            }
        }
        return coroutine_suspended;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCase
    public void trackActionMenuError(int errorType) {
        this.oppAnalyticsHelper.trackActionMenuError(this.finderItem, getErrorCtaName(errorType));
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.menu.domain.use_case.FetchMenuUseCase
    public void trackStartOrderFromTutorial() {
        this.oppAnalyticsHelper.trackActionStartOrder();
        this.oppDataStorageManager.storeInSharedPreferences(AuthenticationUtils.obtainSwidHash(this.authenticationManager));
    }

    @NotNull
    /* JADX INFO: renamed from: validateFacilityWrapper-IoAF18A, reason: not valid java name */
    public final Object m221validateFacilityWrapperIoAF18A(@NotNull FacilityWrapper facilityWrapper) {
        Intrinsics.checkNotNullParameter(facilityWrapper, "facilityWrapper");
        Result.Companion companion = Result.Companion;
        Object obj = Result.constructor-impl(ResultKt.createFailure(new Throwable()));
        Integer errorCode = facilityWrapper.getErrorCode();
        if (errorCode != null && errorCode.intValue() == -2) {
            obj = Result.constructor-impl(ResultKt.createFailure(new MenuErrorException(-2, facilityWrapper.getErrorThrowable())));
        }
        Facility facility = facilityWrapper.getFacility();
        if (facility == null) {
            return obj;
        }
        if (facility.hasActiveMealPeriod() && !facility.getFacilityMenu().isOrdersEnabled()) {
            return Result.constructor-impl(ResultKt.createFailure(new MenuErrorException(103, new Throwable("Orders are not enabled for this menu"))));
        }
        return Result.constructor-impl(facility);
    }
}
