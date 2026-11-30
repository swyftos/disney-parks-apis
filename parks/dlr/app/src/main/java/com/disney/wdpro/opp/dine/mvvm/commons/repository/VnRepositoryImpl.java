package com.disney.wdpro.opp.dine.mvvm.commons.repository;

import android.app.Application;
import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;
import com.disney.wdpro.opp.dine.common.MobileOrderEnvironment;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.data.services.order.OrderPlatformApiClient;
import com.disney.wdpro.opp.dine.data.services.order.mappers.VnOrderMapper;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.manager.VnWebSocketListener;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import com.google.common.base.p;
import com.google.gson.Gson;
import com.venuenext.vndisneywrapper.FMDataFacade;
import com.venuenext.vndisneywrapper.FMDataFacadeInitializer;
import com.venuenext.vndisneywrapper.FMDataFacadeListener;
import com.venuenext.vnfmdata.data.Order;
import com.venuenext.vnfmdata.data.Orders;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\b\f\b\u0007\u0018\u0000 b2\u00020\u0001:\u0001bBC\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0019\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010!J\u0017\u0010&\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u00122\b\u0010\u001b\u001a\u0004\u0018\u00010\f2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0012H\u0016¢\u0006\u0004\b/\u0010\u0014J\u000f\u00100\u001a\u00020\u0012H\u0016¢\u0006\u0004\b0\u0010\u0014J\u0016\u00103\u001a\b\u0012\u0004\u0012\u00020201H\u0096@¢\u0006\u0004\b3\u00104J\u0019\u00107\u001a\u00020(2\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00122\b\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0012H\u0007¢\u0006\u0004\b;\u0010\u0014J\u0019\u0010<\u001a\u00020$2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0007¢\u0006\u0004\b<\u0010=R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010>R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010?R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010@R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010AR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010BR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0018\u0010F\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010H\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010K\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR(\u0010M\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bM\u0010N\u0012\u0004\bR\u0010\u0014\u001a\u0004\bO\u0010*\"\u0004\bP\u0010QR(\u0010S\u001a\u00020(8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bS\u0010N\u0012\u0004\bV\u0010\u0014\u001a\u0004\bT\u0010*\"\u0004\bU\u0010QR.\u0010X\u001a\b\u0012\u0004\u0012\u0002050W8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bX\u0010Y\u0012\u0004\b^\u0010\u0014\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\u0014\u0010a\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b_\u0010`¨\u0006c"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepositoryImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository;", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/opp/dine/common/MobileOrderEnvironment;", "environment", "Lcom/disney/wdpro/opp/dine/data/services/order/OrderPlatformApiClient;", "orderPlatformApiClient", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/httpclient/authentication/f;", "authenticationManager", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "destinationCode", "Landroid/app/Application;", "application", "<init>", "(Lcom/google/gson/Gson;Lcom/disney/wdpro/opp/dine/common/MobileOrderEnvironment;Lcom/disney/wdpro/opp/dine/data/services/order/OrderPlatformApiClient;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;Lcom/disney/wdpro/httpclient/authentication/f;Ljava/lang/String;Landroid/app/Application;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "initializeClientListener", "()V", "Lcom/venuenext/vndisneywrapper/FMDataFacade$InitStatus;", "initStatus", "Lcom/venuenext/vndisneywrapper/FMDataFacade$InitFailReason;", "reason", "onStatusChanged", "(Lcom/venuenext/vndisneywrapper/FMDataFacade$InitStatus;Lcom/venuenext/vndisneywrapper/FMDataFacade$InitFailReason;)V", "jwtToken", "initializeFMDataFacade", "(Ljava/lang/String;)V", "Lcom/venuenext/vnfmdata/data/Order;", "addedOrder", "onOrderAdded", "(Lcom/venuenext/vnfmdata/data/Order;)V", "updatedOrder", "onOrderUpdated", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "newStatus", "onOrdersListStatusChanged", "(I)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isInitialized", "()Z", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;", "callback", "initPlatform", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;)V", "pauseVNPlatform", "resumeVNPlatform", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/data/services/order/model/OppOrder;", "fetchOrders", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/opp/dine/service/manager/VnWebSocketListener;", "listener", "addListener", "(Lcom/disney/wdpro/opp/dine/service/manager/VnWebSocketListener;)Z", "removeListener", "(Lcom/disney/wdpro/opp/dine/service/manager/VnWebSocketListener;)V", "registerListenerToVn", "mapVnInitFailedReasonToOppErrorType", "(Lcom/venuenext/vndisneywrapper/FMDataFacade$InitFailReason;)I", "Lcom/google/gson/Gson;", "Lcom/disney/wdpro/opp/dine/common/MobileOrderEnvironment;", "Lcom/disney/wdpro/opp/dine/data/services/order/OrderPlatformApiClient;", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "Lcom/disney/wdpro/httpclient/authentication/f;", "Ljava/lang/String;", "Landroid/app/Application;", "Lcom/venuenext/vndisneywrapper/FMDataFacadeListener;", "fmDataFacadeListener", "Lcom/venuenext/vndisneywrapper/FMDataFacadeListener;", "initializationCallback", "Lcom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepository$InitializationCallback;", "Lcom/venuenext/vndisneywrapper/FMDataFacade$FMDataFacadeClientInitListener;", "vnClientInitListener", "Lcom/venuenext/vndisneywrapper/FMDataFacade$FMDataFacadeClientInitListener;", "initialized", "Z", "getInitialized", "setInitialized", "(Z)V", "getInitialized$annotations", "shouldCallOnResume", "getShouldCallOnResume", "setShouldCallOnResume", "getShouldCallOnResume$annotations", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "webSocketListeners", "Ljava/util/Set;", "getWebSocketListeners", "()Ljava/util/Set;", "setWebSocketListeners", "(Ljava/util/Set;)V", "getWebSocketListeners$annotations", "getOrderListStatus", "()I", "orderListStatus", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVnRepositoryImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VnRepositoryImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/commons/repository/VnRepositoryImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,301:1\n1#2:302\n*E\n"})
public final class VnRepositoryImpl implements VnRepository {

    @NotNull
    private static final String DECRYPTION_MODE_GCM = "aes-256-gcm";

    @NotNull
    private static final String VN_TARGETS_FILE_SUFFIX = "_targets.dat";

    @NotNull
    private final Application application;

    @NotNull
    private final f authenticationManager;

    @NotNull
    private final String destinationCode;

    @NotNull
    private final MobileOrderEnvironment environment;

    @Nullable
    private FMDataFacadeListener fmDataFacadeListener;

    @NotNull
    private final Gson gson;

    @Nullable
    private VnRepository.InitializationCallback initializationCallback;
    private boolean initialized;

    @NotNull
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;

    @NotNull
    private final OrderPlatformApiClient orderPlatformApiClient;
    private boolean shouldCallOnResume;

    @Nullable
    private FMDataFacade.FMDataFacadeClientInitListener vnClientInitListener;

    @NotNull
    private Set<VnWebSocketListener> webSocketListeners;
    public static final int $stable = 8;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FMDataFacade.InitFailReason.values().length];
            try {
                iArr[FMDataFacade.InitFailReason.USER_LOGIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FMDataFacade.InitFailReason.CONNECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FMDataFacade.InitFailReason.CORE_MODULE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FMDataFacade.InitFailReason.LOCATION_MODULE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FMDataFacade.InitFailReason.FM_MODULE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public VnRepositoryImpl(@NotNull Gson gson, @NotNull MobileOrderEnvironment mobileOrderEnvironment, @NotNull OrderPlatformApiClient orderPlatformApiClient, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations, @NotNull f fVar, @Named("DESTINATION_CODE_INJECT_NAME") @NotNull String str, @NotNull Application application) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(mobileOrderEnvironment, "environment");
        Intrinsics.checkNotNullParameter(orderPlatformApiClient, "orderPlatformApiClient");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        Intrinsics.checkNotNullParameter(fVar, "authenticationManager");
        Intrinsics.checkNotNullParameter(str, "destinationCode");
        Intrinsics.checkNotNullParameter(application, "application");
        this.gson = gson;
        this.environment = mobileOrderEnvironment;
        this.orderPlatformApiClient = orderPlatformApiClient;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
        this.authenticationManager = fVar;
        this.destinationCode = str;
        this.application = application;
        Set<VnWebSocketListener> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        Intrinsics.checkNotNullExpressionValue(setSynchronizedSet, "synchronizedSet(...)");
        this.webSocketListeners = setSynchronizedSet;
    }

    public static /* synthetic */ void getInitialized$annotations() {
    }

    public static /* synthetic */ void getShouldCallOnResume$annotations() {
    }

    public static /* synthetic */ void getWebSocketListeners$annotations() {
    }

    private final void initializeClientListener() {
        if (this.vnClientInitListener == null) {
            this.vnClientInitListener = new FMDataFacade.FMDataFacadeClientInitListener() { // from class: com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepositoryImpl.initializeClientListener.1
                public void onInitStatusChanged(FMDataFacade.InitStatus initStatus, FMDataFacade.InitFailReason reason) {
                    super.onInitStatusChanged(initStatus, reason);
                    VnRepositoryImpl.this.onStatusChanged(initStatus, reason);
                }
            };
        } else if (FMDataFacade.getInstance() != null) {
            FMDataFacade.getInstance().removeClientInitListener(this.vnClientInitListener);
        }
    }

    private final void initializeFMDataFacade(String jwtToken) {
        try {
            InputStream inputStreamOpen = this.application.getAssets().open(this.destinationCode + VN_TARGETS_FILE_SUFFIX);
            Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
            FMDataFacadeInitializer.init(this.application, this.environment.getMobileOrderVenueNextEnvName(), inputStreamOpen, DECRYPTION_MODE_GCM, jwtToken, this.vnClientInitListener);
        } catch (IOException unused) {
            VnRepository.InitializationCallback initializationCallback = this.initializationCallback;
            if (initializationCallback == null || initializationCallback == null) {
                return;
            }
            initializationCallback.onError(-1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOrderAdded(Order addedOrder) {
        if (!this.initialized || addedOrder == null) {
            return;
        }
        OppOrder oppOrderMapVnOrderToOppOrder = VnOrderMapper.mapVnOrderToOppOrder(addedOrder, this.gson);
        Iterator<VnWebSocketListener> it = this.webSocketListeners.iterator();
        while (it.hasNext()) {
            it.next().onOrderAdded(oppOrderMapVnOrderToOppOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOrderUpdated(Order updatedOrder) {
        if (!this.initialized || updatedOrder == null) {
            return;
        }
        OppOrder oppOrderMapVnOrderToOppOrder = VnOrderMapper.mapVnOrderToOppOrder(updatedOrder, this.gson);
        Iterator<VnWebSocketListener> it = this.webSocketListeners.iterator();
        while (it.hasNext()) {
            it.next().onOrderUpdated(oppOrderMapVnOrderToOppOrder);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOrdersListStatusChanged(int newStatus) {
        if (this.initialized) {
            Iterator<VnWebSocketListener> it = this.webSocketListeners.iterator();
            while (it.hasNext()) {
                it.next().onOrdersListStatusChanged(newStatus);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onStatusChanged(FMDataFacade.InitStatus initStatus, FMDataFacade.InitFailReason reason) {
        VnRepository.InitializationCallback initializationCallback;
        if (initStatus != FMDataFacade.InitStatus.READY) {
            if (initStatus != FMDataFacade.InitStatus.FAILED || (initializationCallback = this.initializationCallback) == null || initializationCallback == null) {
                return;
            }
            initializationCallback.onError(mapVnInitFailedReasonToOppErrorType(reason));
            return;
        }
        this.initialized = true;
        VnRepository.InitializationCallback initializationCallback2 = this.initializationCallback;
        if (initializationCallback2 == null || initializationCallback2 == null) {
            return;
        }
        initializationCallback2.onSuccess();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository
    public boolean addListener(@Nullable VnWebSocketListener listener) {
        if (listener == null) {
            return false;
        }
        this.webSocketListeners.add(listener);
        if (this.webSocketListeners.size() == 1) {
            registerListenerToVn();
        }
        return true;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository
    @Nullable
    public Object fetchOrders(@NotNull Continuation<? super List<OppOrder>> continuation) {
        if (!this.initialized) {
            throw new IllegalStateException("VenueNext SDK is not initialized.");
        }
        p pVarFetchOrders = this.mobileOrderLiveConfigurations.isMobileOrderJwtTokenEnabled() ? this.orderPlatformApiClient.fetchOrders() : this.orderPlatformApiClient.fetchOrdersForUser(a.a(this.authenticationManager));
        if (!pVarFetchOrders.d()) {
            return new ArrayList();
        }
        Object objC = pVarFetchOrders.c();
        Intrinsics.checkNotNull(objC);
        return (List) objC;
    }

    public final boolean getInitialized() {
        return this.initialized;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository
    public int getOrderListStatus() {
        if (!this.initialized) {
            return -1;
        }
        try {
            return Orders.getInstance().getOrdersStatus();
        } catch (Exception e) {
            e.getMessage();
            return -1;
        }
    }

    public final boolean getShouldCallOnResume() {
        return this.shouldCallOnResume;
    }

    @NotNull
    public final Set<VnWebSocketListener> getWebSocketListeners() {
        return this.webSocketListeners;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository
    public void initPlatform(@Nullable String jwtToken, @NotNull VnRepository.InitializationCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.initializationCallback = callback;
        initializeClientListener();
        initializeFMDataFacade(jwtToken);
        if (this.shouldCallOnResume && FMDataFacade.getInstance() != null) {
            FMDataFacade.getInstance().onResume();
            this.shouldCallOnResume = false;
        }
        registerListenerToVn();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository
    public boolean isInitialized() {
        return this.initialized;
    }

    public final int mapVnInitFailedReasonToOppErrorType(@Nullable FMDataFacade.InitFailReason reason) {
        if (reason == null) {
            return -1;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (i != 2) {
                i2 = 3;
                if (i != 3) {
                    i2 = 4;
                    if (i != 4) {
                        i2 = 5;
                        if (i != 5) {
                            return -1;
                        }
                    }
                }
            }
        }
        return i2;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository
    public void pauseVNPlatform() {
        if (FMDataFacade.getInstance() != null) {
            FMDataFacade.getInstance().onPause();
        }
        this.shouldCallOnResume = false;
    }

    public final void registerListenerToVn() {
        FMDataFacade fMDataFacade = FMDataFacade.getInstance();
        if (fMDataFacade == null || this.webSocketListeners.isEmpty() || this.fmDataFacadeListener != null) {
            return;
        }
        this.fmDataFacadeListener = new FMDataFacadeListener() { // from class: com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepositoryImpl.registerListenerToVn.1
            public void onOrderAdded(Order addedOrder) {
                VnRepositoryImpl.this.onOrderAdded(addedOrder);
            }

            public void onOrderUpdated(Order updatedOrder) {
                VnRepositoryImpl.this.onOrderUpdated(updatedOrder);
            }

            public /* bridge */ /* synthetic */ void onOrdersListStatusChanged(Integer num) {
                onOrdersListStatusChanged(num.intValue());
            }

            public void onOrdersListStatusChanged(int newStatus) {
                VnRepositoryImpl.this.onOrdersListStatusChanged(newStatus);
            }
        };
        fMDataFacade.setWebSocketEnabled(true);
        fMDataFacade.addListener(this.fmDataFacadeListener);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository
    public void removeListener(@Nullable VnWebSocketListener listener) {
        if (listener == null) {
            return;
        }
        this.webSocketListeners.remove(listener);
        if (this.webSocketListeners.isEmpty()) {
            FMDataFacade fMDataFacade = FMDataFacade.getInstance();
            FMDataFacadeListener fMDataFacadeListener = this.fmDataFacadeListener;
            if (fMDataFacadeListener == null || fMDataFacade == null) {
                return;
            }
            fMDataFacade.removeListener(fMDataFacadeListener);
            fMDataFacade.setWebSocketEnabled(false);
            this.fmDataFacadeListener = null;
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.commons.repository.VnRepository
    public void resumeVNPlatform() {
        if (FMDataFacade.getInstance() != null) {
            FMDataFacade.getInstance().onResume();
        } else {
            this.shouldCallOnResume = true;
        }
    }

    public final void setInitialized(boolean z) {
        this.initialized = z;
    }

    public final void setShouldCallOnResume(boolean z) {
        this.shouldCallOnResume = z;
    }

    public final void setWebSocketListeners(@NotNull Set<VnWebSocketListener> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.webSocketListeners = set;
    }
}
