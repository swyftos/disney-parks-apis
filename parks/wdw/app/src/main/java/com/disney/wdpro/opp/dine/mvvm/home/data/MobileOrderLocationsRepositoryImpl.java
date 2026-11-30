package com.disney.wdpro.opp.dine.mvvm.home.data;

import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facilityui.manager.p;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.UseCaseConstantsKt;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.utils.HomeScreenUtils;
import com.disney.wdpro.fnb.commons.util.y;
import com.disney.wdpro.fnb.commons.util.z;
import com.disney.wdpro.opp.dine.common.OppConfiguration;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.monitoring.list.MobileOrderHomeListEventRecorder;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.core.di.MobileOrderLocationsRepositoryModule;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.GetAvailabilityApi;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.ext.ApiExtensionsKt;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiLocation;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiMedia;
import com.disney.wdpro.opp.dine.mvvm.home.data.api.availability.model.AvailabilityApiResponse;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.dao.HomeScreenDao;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBArrivalWindow;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBAvailabilityMedia;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBToggleArrivalWindows;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.entities.DBToggleArrivalWindowsType;
import com.disney.wdpro.opp.dine.mvvm.home.data.db.ext.DBExtensionsKt;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderAvailabilityResponse;
import com.disney.wdpro.opp.dine.mvvm.home.domain.entity.MobileOrderLocation;
import com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderLocationsRepository;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuCategoryHeaderDA;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import gp.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutionException;
import javax.inject.Inject;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xq.c;
import xq.e;

/* JADX INFO: loaded from: classes15.dex */
@Singleton
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001MBC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0016\u001a\u00020\u00152\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ,\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001b0\u0012H\u0082@¢\u0006\u0004\b\"\u0010#J\u001e\u0010$\u001a\b\u0012\u0004\u0012\u00020!0\u00122\u0006\u0010\u001f\u001a\u00020\u001eH\u0082@¢\u0006\u0004\b$\u0010%J#\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u00122\f\u0010&\u001a\b\u0012\u0004\u0012\u00020!0\u0012H\u0002¢\u0006\u0004\b(\u0010\u001dJ\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b)\u0010*J#\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00122\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b-\u0010\u001dJ\u0013\u00100\u001a\u00020/*\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u00020.*\u00020/H\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0015H\u0002¢\u0006\u0004\b4\u00105J+\u0010;\u001a\u00020\u00152\u0006\u00107\u001a\u0002062\b\u00109\u001a\u0004\u0018\u0001082\b\b\u0002\u0010:\u001a\u000208H\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0015H\u0002¢\u0006\u0004\b=\u00105J \u0010@\u001a\u00020?2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010>\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b@\u0010AJ\u0016\u0010B\u001a\b\u0012\u0004\u0012\u00020'0\u0012H\u0096@¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ER\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010FR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010GR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010HR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010JR\u001c\u0010K\u001a\b\u0012\u0004\u0012\u00020,0\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010L¨\u0006N"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderLocationsRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/repository/MobileOrderLocationsRepository;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "oppConfiguration", "Lcom/disney/wdpro/facilityui/manager/p;", "facilityManager", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/GetAvailabilityApi;", "apiClient", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "dao", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;", "eventRecorder", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", "utils", "<init>", "(Lcom/disney/wdpro/opp/dine/common/OppConfiguration;Lcom/disney/wdpro/facilityui/manager/p;Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/GetAvailabilityApi;Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/facility/model/Facility;", "gatedLocations", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "checkFinderItems", "(Ljava/util/List;)V", "moLocations", "buildCompleteListOfFacilities", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiLocation;", "getFacilitiesForGatedLocations", "(Ljava/util/List;)Ljava/util/List;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "next", "availabilityApiLocations", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBToggleArrivalWindows;", "cacheArrivalTimeWindows", "(ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getToggleArrivalWindowsFromDatabase", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dbToggleArrivalWindows", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "buildMobileOrderLocations", "fetchFacilities", "()Ljava/util/List;", "facilitiesList", "Lgp/x;", "transformFacilityList", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBArrivalWindow;", "toDBModel", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;)Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBArrivalWindow;", "fromDBModel", "(Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/entities/DBArrivalWindow;)Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/model/AvailabilityApiArrivalWindow;", "recordLoadDataSuccess", "()V", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder$LoadDataErrorType;", "errorType", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "errorMessage", "stackTrace", "recordLoadDataFailure", "(Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder$LoadDataErrorType;Ljava/lang/String;Ljava/lang/String;)V", "recordLoadDataBegin", "fetchFromRemote", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderAvailabilityResponse;", "list", "(ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllLocationWithNoArrivalWindows", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/common/OppConfiguration;", "Lcom/disney/wdpro/facilityui/manager/p;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/api/availability/GetAvailabilityApi;", "Lcom/disney/wdpro/opp/dine/mvvm/home/data/db/dao/HomeScreenDao;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "Lcom/disney/wdpro/opp/dine/monitoring/list/MobileOrderHomeListEventRecorder;", "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/use_case/utils/HomeScreenUtils;", "finderItemList", "Ljava/util/List;", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderLocationsRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderLocationsRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderLocationsRepositoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,262:1\n1#2:263\n1056#3:264\n1563#3:265\n1634#3,3:266\n774#3:269\n865#3,2:270\n1563#3:272\n1634#3,3:273\n1563#3:276\n1634#3,2:277\n1563#3:279\n1634#3,3:280\n1636#3:283\n1563#3:284\n1634#3,3:285\n1208#3,2:288\n1236#3,4:290\n1563#3:294\n1634#3,2:295\n1563#3:297\n1634#3,3:298\n1636#3:301\n*S KotlinDebug\n*F\n+ 1 MobileOrderLocationsRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/home/data/MobileOrderLocationsRepositoryImpl\n*L\n100#1:264\n115#1:265\n115#1:266,3\n117#1:269\n117#1:270,2\n131#1:272\n131#1:273,3\n140#1:276\n140#1:277,2\n143#1:279\n143#1:280,3\n140#1:283\n173#1:284\n173#1:285,3\n183#1:288,2\n183#1:290,4\n184#1:294\n184#1:295,2\n187#1:297\n187#1:298,3\n184#1:301\n*E\n"})
public final class MobileOrderLocationsRepositoryImpl implements MobileOrderLocationsRepository {

    @NotNull
    private static final String EMPTY_LIST_ERROR_MESSAGE = "Unable to load restaurants from database";

    @NotNull
    private static final String ENTITY_TYPE_RESTAURANT = ";entityType=restaurant";

    @NotNull
    private final GetAvailabilityApi apiClient;

    @NotNull
    private final HomeScreenDao dao;

    @NotNull
    private final MobileOrderHomeListEventRecorder eventRecorder;

    @NotNull
    private final p facilityManager;

    @NotNull
    private List<? extends x> finderItemList;

    @NotNull
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;

    @NotNull
    private final OppConfiguration oppConfiguration;

    @NotNull
    private final HomeScreenUtils utils;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderLocationsRepositoryImpl$cacheArrivalTimeWindows$1, reason: invalid class name */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderLocationsRepositoryImpl", f = "MobileOrderLocationsRepositoryImpl.kt", i = {0, 0, 0}, l = {149}, m = "cacheArrivalTimeWindows", n = {"availabilityApiLocations", "dbToggleArrivalWindows", "next"}, s = {"L$0", "L$1", "Z$0"}, v = 1)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileOrderLocationsRepositoryImpl.this.cacheArrivalTimeWindows(false, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderLocationsRepositoryImpl$getToggleArrivalWindowsFromDatabase$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderLocationsRepositoryImpl", f = "MobileOrderLocationsRepositoryImpl.kt", i = {0}, l = {157}, m = "getToggleArrivalWindowsFromDatabase", n = {"next"}, s = {"Z$0"}, v = 1)
    static final class C00291 extends ContinuationImpl {
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C00291(Continuation<? super C00291> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileOrderLocationsRepositoryImpl.this.getToggleArrivalWindowsFromDatabase(false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderLocationsRepositoryImpl$list$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderLocationsRepositoryImpl", f = "MobileOrderLocationsRepositoryImpl.kt", i = {0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {54, 58, 64}, m = "list", n = {"cachedToggleAW", "next", "fetchFromRemote", "cachedToggleAW", "ioException", "gatedLocations", "next", "fetchFromRemote", "cachedToggleAW", "ioException", "gatedLocations", "availabilityApiLocations", "payload", "it", "allRestaurants", "next", "fetchFromRemote", "$i$a$-let-MobileOrderLocationsRepositoryImpl$list$2"}, s = {"L$0", "Z$0", "Z$1", "L$0", "L$1", "L$2", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "Z$1", "I$0"}, v = 1)
    static final class C00301 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        C00301(Continuation<? super C00301> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MobileOrderLocationsRepositoryImpl.this.list(false, false, this);
        }
    }

    @Inject
    public MobileOrderLocationsRepositoryImpl(@NotNull OppConfiguration oppConfiguration, @Named(MobileOrderLocationsRepositoryModule.SYNCHRONOUS_FACILITY_UI_MANAGER_NAME) @NotNull p pVar, @NotNull GetAvailabilityApi getAvailabilityApi, @NotNull HomeScreenDao homeScreenDao, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull MobileOrderHomeListEventRecorder mobileOrderHomeListEventRecorder, @NotNull HomeScreenUtils homeScreenUtils) {
        Intrinsics.checkNotNullParameter(oppConfiguration, "oppConfiguration");
        Intrinsics.checkNotNullParameter(pVar, "facilityManager");
        Intrinsics.checkNotNullParameter(getAvailabilityApi, "apiClient");
        Intrinsics.checkNotNullParameter(homeScreenDao, "dao");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        Intrinsics.checkNotNullParameter(mobileOrderHomeListEventRecorder, "eventRecorder");
        Intrinsics.checkNotNullParameter(homeScreenUtils, "utils");
        this.oppConfiguration = oppConfiguration;
        this.facilityManager = pVar;
        this.apiClient = getAvailabilityApi;
        this.dao = homeScreenDao;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.eventRecorder = mobileOrderHomeListEventRecorder;
        this.utils = homeScreenUtils;
        this.finderItemList = CollectionsKt.emptyList();
    }

    private final List<Facility> buildCompleteListOfFacilities(List<? extends Facility> moLocations, List<? extends Facility> gatedLocations) {
        List<? extends Facility> list = moLocations;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Facility) it.next()).getId());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : gatedLocations) {
            if (!arrayList.contains(((Facility) obj).getId())) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.plus(moLocations, arrayList2);
    }

    private final List<MobileOrderLocation> buildMobileOrderLocations(List<DBToggleArrivalWindows> dbToggleArrivalWindows) {
        List listEmptyList;
        DBAvailabilityMedia media;
        List<DBArrivalWindow> arrivalWindows;
        List<DBToggleArrivalWindows> list = dbToggleArrivalWindows;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(((DBToggleArrivalWindows) obj).getLocationId(), obj);
        }
        List<? extends x> list2 = this.finderItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        for (x xVar : list2) {
            DBToggleArrivalWindows dBToggleArrivalWindows = (DBToggleArrivalWindows) linkedHashMap.get(xVar.getId());
            if (dBToggleArrivalWindows == null || (arrivalWindows = dBToggleArrivalWindows.getArrivalWindows()) == null) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                List<DBArrivalWindow> list3 = arrivalWindows;
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(fromDBModel((DBArrivalWindow) it.next()));
                }
            }
            List list4 = listEmptyList;
            DBToggleArrivalWindows dBToggleArrivalWindows2 = (DBToggleArrivalWindows) linkedHashMap.get(xVar.getId());
            arrayList.add(new MobileOrderLocation(xVar, list4, (dBToggleArrivalWindows2 == null || (media = dBToggleArrivalWindows2.getMedia()) == null) ? null : DBExtensionsKt.fromDBModel(media), this.utils.isLocationClosed(xVar), this.utils.isLocationClosedForRefurbishment(xVar)));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object cacheArrivalTimeWindows(boolean z, List<AvailabilityApiLocation> list, Continuation<? super List<DBToggleArrivalWindows>> continuation) {
        AnonymousClass1 anonymousClass1;
        List listEmptyList;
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            List list2 = (List) anonymousClass1.L$1;
            ResultKt.throwOnFailure(obj);
            return list2;
        }
        ResultKt.throwOnFailure(obj);
        List<AvailabilityApiLocation> list3 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
        for (AvailabilityApiLocation availabilityApiLocation : list3) {
            String str = availabilityApiLocation.getRestaurantId() + ENTITY_TYPE_RESTAURANT;
            List<AvailabilityApiArrivalWindow> availableWindows = availabilityApiLocation.getAvailableWindows();
            if (availableWindows != null) {
                List<AvailabilityApiArrivalWindow> list4 = availableWindows;
                listEmptyList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it = list4.iterator();
                while (it.hasNext()) {
                    listEmptyList.add(toDBModel((AvailabilityApiArrivalWindow) it.next()));
                }
            } else {
                listEmptyList = CollectionsKt.emptyList();
            }
            List list5 = listEmptyList;
            DBToggleArrivalWindowsType dBToggleArrivalWindowsType = DBExtensionsKt.toDBToggleArrivalWindowsType(z);
            AvailabilityApiMedia media = availabilityApiLocation.getMedia();
            arrayList.add(new DBToggleArrivalWindows(0, str, list5, dBToggleArrivalWindowsType, 0L, media != null ? ApiExtensionsKt.toDBModel(media) : null, 17, null));
        }
        HomeScreenDao homeScreenDao = this.dao;
        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(list);
        anonymousClass1.L$1 = arrayList;
        anonymousClass1.Z$0 = z;
        anonymousClass1.label = 1;
        return homeScreenDao.saveArrivalWindows(z, arrayList, anonymousClass1) == coroutine_suspended ? coroutine_suspended : arrayList;
    }

    private final void checkFinderItems(List<? extends Facility> gatedLocations) {
        MobileOrderLocationsRepositoryImpl mobileOrderLocationsRepositoryImpl;
        if (this.finderItemList.isEmpty()) {
            List<Facility> listBuildCompleteListOfFacilities = buildCompleteListOfFacilities(fetchFacilities(), gatedLocations);
            if (listBuildCompleteListOfFacilities.isEmpty()) {
                mobileOrderLocationsRepositoryImpl = this;
                recordLoadDataFailure$default(mobileOrderLocationsRepositoryImpl, MobileOrderHomeListEventRecorder.LoadDataErrorType.EMPTY_LIST, EMPTY_LIST_ERROR_MESSAGE, null, 4, null);
            } else {
                mobileOrderLocationsRepositoryImpl = this;
            }
            mobileOrderLocationsRepositoryImpl.finderItemList = CollectionsKt.sortedWith(mobileOrderLocationsRepositoryImpl.transformFacilityList(listBuildCompleteListOfFacilities), new Comparator() { // from class: com.disney.wdpro.opp.dine.mvvm.home.data.MobileOrderLocationsRepositoryImpl$checkFinderItems$$inlined$sortedBy$1
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    RegexOption regexOption = RegexOption.IGNORE_CASE;
                    Regex regex = new Regex(UseCaseConstantsKt.FINDER_LIST_SORTER_REGEX, regexOption);
                    String name = ((x) t).getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    String strReplace = regex.replace(name, FetchHomeLocationsUseCaseImpl.EMPTY_STRING);
                    Locale locale = Locale.ROOT;
                    String lowerCase = strReplace.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    String strI = y.i(StringsKt.trim(lowerCase).toString());
                    Regex regex2 = new Regex(UseCaseConstantsKt.FINDER_LIST_SORTER_REGEX, regexOption);
                    String name2 = ((x) t2).getName();
                    Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                    String lowerCase2 = regex2.replace(name2, FetchHomeLocationsUseCaseImpl.EMPTY_STRING).toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    return ComparisonsKt.compareValues(strI, y.i(StringsKt.trim(lowerCase2).toString()));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void checkFinderItems$default(MobileOrderLocationsRepositoryImpl mobileOrderLocationsRepositoryImpl, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        mobileOrderLocationsRepositoryImpl.checkFinderItems(list);
    }

    private final List<Facility> fetchFacilities() throws ExecutionException, InterruptedException {
        Object obj = this.facilityManager.w(Facility.FacilityDataType.DINING, this.oppConfiguration.getMobileOrderFacetId()).get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (List) obj;
    }

    private final AvailabilityApiArrivalWindow fromDBModel(DBArrivalWindow dBArrivalWindow) {
        return new AvailabilityApiArrivalWindow(dBArrivalWindow.getId(), dBArrivalWindow.getStartDateTime(), dBArrivalWindow.getEndDateTime(), Integer.valueOf(dBArrivalWindow.getEarlyGracePeriod()), Integer.valueOf(dBArrivalWindow.getLateGracePeriod()));
    }

    private final List<Facility> getFacilitiesForGatedLocations(List<AvailabilityApiLocation> gatedLocations) {
        if (gatedLocations.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        p pVar = this.facilityManager;
        List<AvailabilityApiLocation> list = gatedLocations;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((AvailabilityApiLocation) it.next()).getRestaurantId() + ENTITY_TYPE_RESTAURANT);
        }
        List list2 = (List) pVar.f(arrayList).getPayload();
        List<Facility> list3 = list2 != null ? CollectionsKt.toList(list2) : null;
        return list3 == null ? CollectionsKt.emptyList() : list3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getToggleArrivalWindowsFromDatabase(boolean z, Continuation<? super List<DBToggleArrivalWindows>> continuation) {
        C00291 c00291;
        if (continuation instanceof C00291) {
            c00291 = (C00291) continuation;
            int i = c00291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00291.label = i - Integer.MIN_VALUE;
            } else {
                c00291 = new C00291(continuation);
            }
        } else {
            c00291 = new C00291(continuation);
        }
        Object toggleArrivalWindows = c00291.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00291.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(toggleArrivalWindows);
            HomeScreenDao homeScreenDao = this.dao;
            c00291.Z$0 = z;
            c00291.label = 1;
            toggleArrivalWindows = homeScreenDao.getToggleArrivalWindows(z, c00291);
            if (toggleArrivalWindows == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(toggleArrivalWindows);
        }
        List list = (List) toggleArrivalWindows;
        DBToggleArrivalWindows dBToggleArrivalWindows = (DBToggleArrivalWindows) CollectionsKt.firstOrNull(list);
        Long lBoxLong = dBToggleArrivalWindows != null ? Boxing.boxLong(dBToggleArrivalWindows.getUpdatedAt()) : null;
        List listEmptyList = CollectionsKt.emptyList();
        if (lBoxLong != null) {
            if ((System.currentTimeMillis() - lBoxLong.longValue()) / ((long) MenuCategoryHeaderDA.VIEW_TYPE) > this.mobileOrderLiveConfigurations.getMobileOrderAvailabilityTTLinSeconds()) {
                list = listEmptyList;
            }
            listEmptyList = list;
        }
        if (!listEmptyList.isEmpty()) {
            recordLoadDataSuccess();
        }
        return listEmptyList;
    }

    private final void recordLoadDataBegin() {
        this.eventRecorder.loadData(new MobileOrderHomeListEventRecorder.LoadDataParams.Begin((c) null, (e) null, 3, (DefaultConstructorMarker) null));
    }

    private final void recordLoadDataFailure(MobileOrderHomeListEventRecorder.LoadDataErrorType errorType, String errorMessage, String stackTrace) {
        this.eventRecorder.loadData(new MobileOrderHomeListEventRecorder.LoadDataParams.Failure((c) null, (e) null, errorType, errorMessage, stackTrace, 3, (DefaultConstructorMarker) null));
    }

    static /* synthetic */ void recordLoadDataFailure$default(MobileOrderLocationsRepositoryImpl mobileOrderLocationsRepositoryImpl, MobileOrderHomeListEventRecorder.LoadDataErrorType loadDataErrorType, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        mobileOrderLocationsRepositoryImpl.recordLoadDataFailure(loadDataErrorType, str, str2);
    }

    private final void recordLoadDataSuccess() {
        this.eventRecorder.loadData(new MobileOrderHomeListEventRecorder.LoadDataParams.Success((c) null, (e) null, 3, (DefaultConstructorMarker) null));
    }

    private final DBArrivalWindow toDBModel(AvailabilityApiArrivalWindow availabilityApiArrivalWindow) {
        String id = availabilityApiArrivalWindow.getId();
        if (id == null) {
            id = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String startDateTime = availabilityApiArrivalWindow.getStartDateTime();
        if (startDateTime == null) {
            startDateTime = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String endDateTime = availabilityApiArrivalWindow.getEndDateTime();
        if (endDateTime == null) {
            endDateTime = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        Integer earlyGracePeriod = availabilityApiArrivalWindow.getEarlyGracePeriod();
        int iIntValue = earlyGracePeriod != null ? earlyGracePeriod.intValue() : 0;
        Integer lateGracePeriod = availabilityApiArrivalWindow.getLateGracePeriod();
        return new DBArrivalWindow(id, startDateTime, endDateTime, iIntValue, lateGracePeriod != null ? lateGracePeriod.intValue() : 0);
    }

    private final List<x> transformFacilityList(List<? extends Facility> facilitiesList) {
        List<x> listC = this.facilityManager.C(facilitiesList);
        Intrinsics.checkNotNullExpressionValue(listC, "transformFacilities(...)");
        return listC;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderLocationsRepository
    @Nullable
    public Object getAllLocationWithNoArrivalWindows(@NotNull Continuation<? super List<MobileOrderLocation>> continuation) {
        List<? extends x> list = this.finderItemList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (x xVar : list) {
            arrayList.add(new MobileOrderLocation(xVar, null, null, this.utils.isLocationClosed(xVar), this.utils.isLocationClosedForRefurbishment(xVar), 6, null));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:42:0x0105  */
    /* JADX WARN: Code duplicated, block: B:46:0x0135  */
    /* JADX WARN: Code duplicated, block: B:48:0x0140  */
    /* JADX WARN: Code duplicated, block: B:51:0x014e  */
    /* JADX WARN: Code duplicated, block: B:53:0x0161  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.wdpro.opp.dine.mvvm.home.domain.repository.MobileOrderLocationsRepository
    @Nullable
    public Object list(boolean z, boolean z2, @NotNull Continuation<? super MobileOrderAvailabilityResponse> continuation) {
        C00301 c00301;
        Ref.ObjectRef objectRef;
        Ref.ObjectRef objectRef2;
        Ref.ObjectRef objectRef3;
        List<AvailabilityApiLocation> listEmptyList;
        Object availability;
        Ref.ObjectRef objectRef4;
        boolean z3;
        Ref.ObjectRef objectRef5;
        OppResponse oppResponse;
        AvailabilityApiResponse availabilityApiResponse;
        List<AvailabilityApiLocation> listEmptyList2;
        List<AvailabilityApiLocation> restaurants;
        List<AvailabilityApiLocation> gatedRestaurants;
        Ref.ObjectRef objectRef6;
        Ref.ObjectRef objectRef7;
        AvailabilityApiResponse availabilityApiResponse2;
        List<AvailabilityApiLocation> list;
        IOException iOException;
        if (continuation instanceof C00301) {
            c00301 = (C00301) continuation;
            int i = c00301.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00301.label = i - Integer.MIN_VALUE;
            } else {
                c00301 = new C00301(continuation);
            }
        } else {
            c00301 = new C00301(continuation);
        }
        Object toggleArrivalWindowsFromDatabase = c00301.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00301.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(toggleArrivalWindowsFromDatabase);
            recordLoadDataBegin();
            objectRef = new Ref.ObjectRef();
            c00301.L$0 = objectRef;
            c00301.L$1 = objectRef;
            c00301.Z$0 = z;
            c00301.Z$1 = z2;
            c00301.label = 1;
            toggleArrivalWindowsFromDatabase = getToggleArrivalWindowsFromDatabase(z, c00301);
            if (toggleArrivalWindowsFromDatabase != coroutine_suspended) {
                objectRef2 = objectRef;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            z2 = c00301.Z$1;
            z = c00301.Z$0;
            objectRef = (Ref.ObjectRef) c00301.L$1;
            objectRef2 = (Ref.ObjectRef) c00301.L$0;
            ResultKt.throwOnFailure(toggleArrivalWindowsFromDatabase);
        } else {
            if (i2 == 2) {
                boolean z4 = c00301.Z$1;
                boolean z5 = c00301.Z$0;
                Ref.ObjectRef objectRef8 = (Ref.ObjectRef) c00301.L$1;
                Ref.ObjectRef objectRef9 = (Ref.ObjectRef) c00301.L$0;
                ResultKt.throwOnFailure(toggleArrivalWindowsFromDatabase);
                z2 = z4;
                objectRef5 = objectRef9;
                objectRef4 = objectRef8;
                availability = toggleArrivalWindowsFromDatabase;
                z3 = z5;
                oppResponse = (OppResponse) availability;
                availabilityApiResponse = (AvailabilityApiResponse) oppResponse.getPayload();
                if (availabilityApiResponse != null || (listEmptyList2 = availabilityApiResponse.getGatedRestaurants()) == null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                if (availabilityApiResponse != null) {
                    restaurants = availabilityApiResponse.getRestaurants();
                    if (restaurants == null) {
                        restaurants = CollectionsKt.emptyList();
                    }
                    ArrayList arrayList = new ArrayList(restaurants);
                    gatedRestaurants = availabilityApiResponse.getGatedRestaurants();
                    if (gatedRestaurants == null) {
                        gatedRestaurants = CollectionsKt.emptyList();
                    }
                    arrayList.addAll(gatedRestaurants);
                    c00301.L$0 = objectRef5;
                    c00301.L$1 = objectRef4;
                    c00301.L$2 = listEmptyList2;
                    c00301.L$3 = oppResponse;
                    c00301.L$4 = availabilityApiResponse;
                    c00301.L$5 = SpillingKt.nullOutSpilledVariable(availabilityApiResponse);
                    c00301.L$6 = SpillingKt.nullOutSpilledVariable(arrayList);
                    c00301.L$7 = objectRef5;
                    c00301.Z$0 = z3;
                    c00301.Z$1 = z2;
                    c00301.I$0 = 0;
                    c00301.label = 3;
                    toggleArrivalWindowsFromDatabase = cacheArrivalTimeWindows(z3, arrayList, c00301);
                    if (toggleArrivalWindowsFromDatabase != coroutine_suspended) {
                        objectRef6 = objectRef5;
                        objectRef7 = objectRef4;
                        availabilityApiResponse2 = availabilityApiResponse;
                        list = listEmptyList2;
                    }
                    return coroutine_suspended;
                }
                objectRef4.element = oppResponse.getError();
                objectRef3 = objectRef4;
                listEmptyList = listEmptyList2;
                iOException = (IOException) objectRef3.element;
                if (iOException != null) {
                    recordLoadDataFailure(MobileOrderHomeListEventRecorder.LoadDataErrorType.AVAILABILITY, iOException.getMessage(), z.a(iOException.getCause()));
                }
                if (availabilityApiResponse != null) {
                    recordLoadDataSuccess();
                }
                objectRef2 = objectRef5;
                checkFinderItems(getFacilitiesForGatedLocations(listEmptyList));
                return new MobileOrderAvailabilityResponse(buildMobileOrderLocations((List) objectRef2.element), (IOException) objectRef3.element);
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef5 = (Ref.ObjectRef) c00301.L$7;
            availabilityApiResponse2 = (AvailabilityApiResponse) c00301.L$4;
            list = (List) c00301.L$2;
            objectRef7 = (Ref.ObjectRef) c00301.L$1;
            objectRef6 = (Ref.ObjectRef) c00301.L$0;
            ResultKt.throwOnFailure(toggleArrivalWindowsFromDatabase);
        }
        objectRef5.element = toggleArrivalWindowsFromDatabase;
        availabilityApiResponse = availabilityApiResponse2;
        objectRef5 = objectRef6;
        objectRef3 = objectRef7;
        listEmptyList = list;
        iOException = (IOException) objectRef3.element;
        if (iOException != null) {
            recordLoadDataFailure(MobileOrderHomeListEventRecorder.LoadDataErrorType.AVAILABILITY, iOException.getMessage(), z.a(iOException.getCause()));
        }
        if (availabilityApiResponse != null) {
            recordLoadDataSuccess();
        }
        objectRef2 = objectRef5;
        checkFinderItems(getFacilitiesForGatedLocations(listEmptyList));
        return new MobileOrderAvailabilityResponse(buildMobileOrderLocations((List) objectRef2.element), (IOException) objectRef3.element);
        objectRef.element = toggleArrivalWindowsFromDatabase;
        objectRef3 = new Ref.ObjectRef();
        listEmptyList = CollectionsKt.emptyList();
        if (((List) objectRef2.element).isEmpty() || z2) {
            GetAvailabilityApi getAvailabilityApi = this.apiClient;
            c00301.L$0 = objectRef2;
            c00301.L$1 = objectRef3;
            c00301.L$2 = SpillingKt.nullOutSpilledVariable(listEmptyList);
            c00301.Z$0 = z;
            c00301.Z$1 = z2;
            c00301.label = 2;
            availability = getAvailabilityApi.getAvailability(z, c00301);
            if (availability != coroutine_suspended) {
                objectRef4 = objectRef3;
                z3 = z;
                objectRef5 = objectRef2;
                oppResponse = (OppResponse) availability;
                availabilityApiResponse = (AvailabilityApiResponse) oppResponse.getPayload();
                if (availabilityApiResponse != null) {
                    listEmptyList2 = CollectionsKt.emptyList();
                } else {
                    listEmptyList2 = CollectionsKt.emptyList();
                }
                if (availabilityApiResponse != null) {
                    restaurants = availabilityApiResponse.getRestaurants();
                    if (restaurants == null) {
                        restaurants = CollectionsKt.emptyList();
                    }
                    ArrayList arrayList2 = new ArrayList(restaurants);
                    gatedRestaurants = availabilityApiResponse.getGatedRestaurants();
                    if (gatedRestaurants == null) {
                        gatedRestaurants = CollectionsKt.emptyList();
                    }
                    arrayList2.addAll(gatedRestaurants);
                    c00301.L$0 = objectRef5;
                    c00301.L$1 = objectRef4;
                    c00301.L$2 = listEmptyList2;
                    c00301.L$3 = oppResponse;
                    c00301.L$4 = availabilityApiResponse;
                    c00301.L$5 = SpillingKt.nullOutSpilledVariable(availabilityApiResponse);
                    c00301.L$6 = SpillingKt.nullOutSpilledVariable(arrayList2);
                    c00301.L$7 = objectRef5;
                    c00301.Z$0 = z3;
                    c00301.Z$1 = z2;
                    c00301.I$0 = 0;
                    c00301.label = 3;
                    toggleArrivalWindowsFromDatabase = cacheArrivalTimeWindows(z3, arrayList2, c00301);
                    if (toggleArrivalWindowsFromDatabase != coroutine_suspended) {
                        objectRef6 = objectRef5;
                        objectRef7 = objectRef4;
                        availabilityApiResponse2 = availabilityApiResponse;
                        list = listEmptyList2;
                        objectRef5.element = toggleArrivalWindowsFromDatabase;
                        availabilityApiResponse = availabilityApiResponse2;
                        objectRef5 = objectRef6;
                        objectRef3 = objectRef7;
                        listEmptyList = list;
                    }
                } else {
                    objectRef4.element = oppResponse.getError();
                    objectRef3 = objectRef4;
                    listEmptyList = listEmptyList2;
                }
                iOException = (IOException) objectRef3.element;
                if (iOException != null) {
                    recordLoadDataFailure(MobileOrderHomeListEventRecorder.LoadDataErrorType.AVAILABILITY, iOException.getMessage(), z.a(iOException.getCause()));
                }
                if (availabilityApiResponse != null) {
                    recordLoadDataSuccess();
                }
                objectRef2 = objectRef5;
            }
            return coroutine_suspended;
        }
        checkFinderItems(getFacilitiesForGatedLocations(listEmptyList));
        return new MobileOrderAvailabilityResponse(buildMobileOrderLocations((List) objectRef2.element), (IOException) objectRef3.element);
    }
}
