package com.disney.cruise.disneycruise.viewmodels;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.cruise.disneycruise.crypto.CryptoHelper;
import com.disney.cruise.disneycruise.model.TroubleShootQrChatConnectionData;
import com.disney.cruise.disneycruise.model.TroubleShootQrConnectivityData;
import com.disney.cruise.disneycruise.model.TroubleShootQrData;
import com.disney.cruise.disneycruise.model.TroubleShootQrDeviceInfoData;
import com.disney.cruise.disneycruise.model.TroubleShootQrMetricsBaseData;
import com.disney.cruise.disneycruise.model.TroubleShootQrReachabilityData;
import com.disney.cruise.disneycruise.model.TroubleShootQrUserInfoData;
import com.disney.id.android.Guest;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.app.state.AppVoyageState;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.chat.data.remote.smack.providers.SmackConfigValues;
import com.go.disney.disneycruise.chat.utils.ChatConnectionStatus;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.network.NetworkPreferences;
import com.go.disney.disneycruise.network.ServiceResponseData;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.data.globaleagle.GlobalEagleRepository;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRegistrationState;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.DeviceHelper;
import com.google.gson.Gson;
import com.newrelic.agent.android.SavedState;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: TroubleshootQrViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 G2\u00020\u0001:\u0001GBk\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ*\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u001e2\b\u0010-\u001a\u0004\u0018\u00010\u001e2\u0006\u0010.\u001a\u00020'2\u0006\u0010/\u001a\u000200J\u0010\u00101\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001eH\u0002J \u00103\u001a\u0002042\b\u0010,\u001a\u0004\u0018\u00010\u001e2\u0006\u00105\u001a\u00020\u0019H\u0082@¢\u0006\u0002\u00106J\u0010\u00107\u001a\u0002082\u0006\u0010/\u001a\u000200H\u0002J\u0010\u00109\u001a\n\u0012\u0004\u0012\u00020;\u0018\u00010:H\u0002J\b\u0010<\u001a\u00020=H\u0002J\b\u0010>\u001a\u00020?H\u0002J\u0012\u0010@\u001a\u00020A2\b\u0010-\u001a\u0004\u0018\u00010\u001eH\u0002J\u0010\u0010B\u001a\u00020C2\u0006\u0010.\u001a\u00020'H\u0002J\u0014\u0010D\u001a\u0004\u0018\u00010\u001e2\b\u0010E\u001a\u0004\u0018\u00010\u001eH\u0002J\b\u0010F\u001a\u00020'H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001e0 8F¢\u0006\u0006\u001a\u0004\b%\u0010\"R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020'0 8F¢\u0006\u0006\u001a\u0004\b)\u0010\"¨\u0006H"}, d2 = {"Lcom/disney/cruise/disneycruise/viewmodels/TroubleshootQrViewModel;", "Landroidx/lifecycle/ViewModel;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "globalEagleRepository", "Lcom/go/disney/disneycruise/onboard/data/globaleagle/GlobalEagleRepository;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "smackConfigValues", "Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;", "networkPreferences", "Lcom/go/disney/disneycruise/network/NetworkPreferences;", "chatConnectionStatus", "Lcom/go/disney/disneycruise/chat/utils/ChatConnectionStatus;", "fcmTokenData", "Lcom/go/disney/disneycruise/fcm/FcmTokenData;", "voyageShipData", "Lcom/go/disney/disneycruise/cache/VoyageShipData;", "voyageState", "Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;", "cryptoHelper", "Lcom/disney/cruise/disneycruise/crypto/CryptoHelper;", "defaultDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/data/globaleagle/GlobalEagleRepository;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/go/disney/disneycruise/chat/data/remote/smack/providers/SmackConfigValues;Lcom/go/disney/disneycruise/network/NetworkPreferences;Lcom/go/disney/disneycruise/chat/utils/ChatConnectionStatus;Lcom/go/disney/disneycruise/fcm/FcmTokenData;Lcom/go/disney/disneycruise/cache/VoyageShipData;Lcom/go/disney/disneycruise/onboard/app/state/VoyageStateManager;Lcom/disney/cruise/disneycruise/crypto/CryptoHelper;Lkotlinx/coroutines/CoroutineDispatcher;)V", "troubleshootQrLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "getTroubleshootQrLiveData", "Landroidx/lifecycle/LiveData;", "getGetTroubleshootQrLiveData", "()Landroidx/lifecycle/LiveData;", "networkQrLiveData", "getNetworkQrLiveData", "getGetNetworkQrLiveData", "loadingLiveData", "", "getLoadingLiveData", "getGetLoadingLiveData", "fetchQrData", "", "networkName", "carrier", "isPowerSaveMode", "context", "Landroid/content/Context;", "encryptData", Guest.DATA, "getConnectivityData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrConnectivityData;", "dispatcher", "(Ljava/lang/String;Lkotlinx/coroutines/CoroutineDispatcher;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDeviceInfoData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrDeviceInfoData;", "getDeviceHistoricalFailedData", "", "Lcom/go/disney/disneycruise/network/ServiceResponseData;", "getReachabilityData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrReachabilityData;", "getChatConnectionData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrChatConnectionData;", "getUserInfoData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrUserInfoData;", "getMetricsBaseData", "Lcom/disney/cruise/disneycruise/model/TroubleShootQrMetricsBaseData;", "getStringOrNull", "value", "isAtHome", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class TroubleshootQrViewModel extends ViewModel {
    private final ChatConnectionStatus chatConnectionStatus;
    private final CryptoHelper cryptoHelper;
    private final CoroutineDispatcher defaultDispatcher;
    private final FcmTokenData fcmTokenData;
    private final GlobalEagleRepository globalEagleRepository;
    private final GuestData guestData;
    private final MutableLiveData<Boolean> loadingLiveData;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final NetworkPreferences networkPreferences;
    private final MutableLiveData<String> networkQrLiveData;
    private final ParkAppConfiguration parkAppConfiguration;
    private final SmackConfigValues smackConfigValues;
    private final MutableLiveData<String> troubleshootQrLiveData;
    private final VoyageShipData voyageShipData;
    private final VoyageStateManager voyageState;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.viewmodels.TroubleshootQrViewModel$getConnectivityData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: TroubleshootQrViewModel.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.viewmodels.TroubleshootQrViewModel", f = "TroubleshootQrViewModel.kt", i = {0, 0}, l = {98}, m = "getConnectivityData", n = {"this", "networkName"}, s = {"L$0", "L$1"})
    static final class C03131 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C03131(Continuation<? super C03131> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TroubleshootQrViewModel.this.getConnectivityData(null, null, this);
        }
    }

    public /* synthetic */ TroubleshootQrViewModel(GuestData guestData, GlobalEagleRepository globalEagleRepository, NetworkConnectionHelper networkConnectionHelper, ParkAppConfiguration parkAppConfiguration, SmackConfigValues smackConfigValues, NetworkPreferences networkPreferences, ChatConnectionStatus chatConnectionStatus, FcmTokenData fcmTokenData, VoyageShipData voyageShipData, VoyageStateManager voyageStateManager, CryptoHelper cryptoHelper, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(guestData, globalEagleRepository, networkConnectionHelper, parkAppConfiguration, smackConfigValues, networkPreferences, chatConnectionStatus, fcmTokenData, voyageShipData, voyageStateManager, cryptoHelper, (i & 2048) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    @Inject
    public TroubleshootQrViewModel(GuestData guestData, GlobalEagleRepository globalEagleRepository, NetworkConnectionHelper networkConnectionHelper, ParkAppConfiguration parkAppConfiguration, SmackConfigValues smackConfigValues, NetworkPreferences networkPreferences, ChatConnectionStatus chatConnectionStatus, FcmTokenData fcmTokenData, VoyageShipData voyageShipData, VoyageStateManager voyageStateManager, CryptoHelper cryptoHelper, CoroutineDispatcher coroutineDispatcher) {
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(globalEagleRepository, "globalEagleRepository");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(smackConfigValues, "smackConfigValues");
        Intrinsics.checkNotNullParameter(networkPreferences, "networkPreferences");
        Intrinsics.checkNotNullParameter(chatConnectionStatus, "chatConnectionStatus");
        Intrinsics.checkNotNullParameter(fcmTokenData, "fcmTokenData");
        Intrinsics.checkNotNullParameter(voyageShipData, "voyageShipData");
        Intrinsics.checkNotNullParameter(voyageStateManager, "voyageState");
        Intrinsics.checkNotNullParameter(cryptoHelper, "cryptoHelper");
        Intrinsics.checkNotNullParameter(coroutineDispatcher, "defaultDispatcher");
        this.guestData = guestData;
        this.globalEagleRepository = globalEagleRepository;
        this.networkConnectionHelper = networkConnectionHelper;
        this.parkAppConfiguration = parkAppConfiguration;
        this.smackConfigValues = smackConfigValues;
        this.networkPreferences = networkPreferences;
        this.chatConnectionStatus = chatConnectionStatus;
        this.fcmTokenData = fcmTokenData;
        this.voyageShipData = voyageShipData;
        this.voyageState = voyageStateManager;
        this.cryptoHelper = cryptoHelper;
        this.defaultDispatcher = coroutineDispatcher;
        this.troubleshootQrLiveData = new MutableLiveData<>();
        this.networkQrLiveData = new MutableLiveData<>();
        this.loadingLiveData = new MutableLiveData<>();
    }

    public final LiveData<String> getGetTroubleshootQrLiveData() {
        return this.troubleshootQrLiveData;
    }

    public final LiveData<String> getGetNetworkQrLiveData() {
        return this.networkQrLiveData;
    }

    public final LiveData<Boolean> getGetLoadingLiveData() {
        return this.loadingLiveData;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.viewmodels.TroubleshootQrViewModel$fetchQrData$1, reason: invalid class name */
    /* JADX INFO: compiled from: TroubleshootQrViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.viewmodels.TroubleshootQrViewModel$fetchQrData$1", f = "TroubleshootQrViewModel.kt", i = {}, l = {74}, m = "invokeSuspend", n = {}, s = {})
    @Instrumented
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $carrier;
        final /* synthetic */ Context $context;
        final /* synthetic */ boolean $isPowerSaveMode;
        final /* synthetic */ String $networkName;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, String str, boolean z, String str2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$carrier = str;
            this.$isPowerSaveMode = z;
            this.$networkName = str2;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = TroubleshootQrViewModel.this.new AnonymousClass1(this.$context, this.$carrier, this.$isPowerSaveMode, this.$networkName, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Deferred deferredAsync$default = BuildersKt.async$default((CoroutineScope) this.L$0, (CoroutineContext) null, (CoroutineStart) null, new TroubleshootQrViewModel$fetchQrData$1$connectivityData$1(TroubleshootQrViewModel.this, this.$networkName, null), 3, (Object) null);
                this.label = 1;
                obj = deferredAsync$default.await(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            TroubleShootQrData troubleShootQrData = new TroubleShootQrData((TroubleShootQrConnectivityData) obj, TroubleshootQrViewModel.this.getDeviceInfoData(this.$context), null, TroubleshootQrViewModel.this.getChatConnectionData(), TroubleshootQrViewModel.this.getUserInfoData(this.$carrier), TroubleshootQrViewModel.this.getMetricsBaseData(this.$isPowerSaveMode), null, 68, null);
            Object[] objArr = 0 == true ? 1 : 0;
            TroubleShootQrData troubleShootQrData2 = new TroubleShootQrData(null, objArr, TroubleshootQrViewModel.this.getReachabilityData(), null, null, 0 == true ? 1 : 0, TroubleshootQrViewModel.this.getDeviceHistoricalFailedData(), 59, null);
            MutableLiveData mutableLiveData = TroubleshootQrViewModel.this.troubleshootQrLiveData;
            TroubleshootQrViewModel troubleshootQrViewModel = TroubleshootQrViewModel.this;
            String json = GsonInstrumentation.toJson(new Gson(), troubleShootQrData);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            mutableLiveData.postValue(troubleshootQrViewModel.encryptData(json));
            MutableLiveData mutableLiveData2 = TroubleshootQrViewModel.this.networkQrLiveData;
            TroubleshootQrViewModel troubleshootQrViewModel2 = TroubleshootQrViewModel.this;
            String json2 = GsonInstrumentation.toJson(new Gson(), troubleShootQrData2);
            Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
            mutableLiveData2.postValue(troubleshootQrViewModel2.encryptData(json2));
            TroubleshootQrViewModel.this.loadingLiveData.postValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    public final void fetchQrData(String networkName, String carrier, boolean isPowerSaveMode, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.loadingLiveData.postValue(Boolean.TRUE);
        BuildersKt.launch$default(ViewModelKt.getViewModelScope(this), this.defaultDispatcher, (CoroutineStart) null, new AnonymousClass1(context, carrier, isPowerSaveMode, networkName, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String encryptData(String data) {
        String strEncryptWithRSA = this.cryptoHelper.encryptWithRSA(data);
        return strEncryptWithRSA == null ? data : strEncryptWithRSA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getConnectivityData(String str, CoroutineDispatcher coroutineDispatcher, Continuation<? super TroubleShootQrConnectivityData> continuation) {
        C03131 c03131;
        TroubleshootQrViewModel troubleshootQrViewModel;
        Boolean bool;
        if (continuation instanceof C03131) {
            c03131 = (C03131) continuation;
            int i = c03131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c03131.label = i - Integer.MIN_VALUE;
            } else {
                c03131 = new C03131(continuation);
            }
        } else {
            c03131 = new C03131(continuation);
        }
        Object obj = c03131.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c03131.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Boolean boolBoxBoolean = Boxing.boxBoolean(this.networkConnectionHelper.isConnectedToShipNetwork());
            DeviceHelper deviceHelper = DeviceHelper.INSTANCE;
            String host = this.smackConfigValues.getHost();
            Intrinsics.checkNotNullExpressionValue(host, "getHost(...)");
            Integer port = this.smackConfigValues.getPort();
            Intrinsics.checkNotNullExpressionValue(port, "getPort(...)");
            int iIntValue = port.intValue();
            c03131.L$0 = this;
            c03131.L$1 = str;
            c03131.L$2 = boolBoxBoolean;
            c03131.label = 1;
            Object objIsUrlReachable = deviceHelper.isUrlReachable(host, iIntValue, coroutineDispatcher, c03131);
            if (objIsUrlReachable == coroutine_suspended) {
                return coroutine_suspended;
            }
            troubleshootQrViewModel = this;
            bool = boolBoxBoolean;
            obj = objIsUrlReachable;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bool = (Boolean) c03131.L$2;
            str = (String) c03131.L$1;
            troubleshootQrViewModel = (TroubleshootQrViewModel) c03131.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Boolean bool2 = (Boolean) obj;
        if (str == null || str.length() == 0 || StringsKt.contains$default(str, "unknown", false, 2, (Object) null) || troubleshootQrViewModel.isAtHome()) {
            str = null;
        }
        return new TroubleShootQrConnectivityData(bool, bool2, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TroubleShootQrDeviceInfoData getDeviceInfoData(Context context) {
        DeviceHelper deviceHelper = DeviceHelper.INSTANCE;
        return new TroubleShootQrDeviceInfoData(deviceHelper.getDeviceModel(), this.parkAppConfiguration.getAppVersionName(), deviceHelper.getOsVersion(), deviceHelper.getTimeZone(), "Android", deviceHelper.getDeviceDate(), new SavedState(context).getDeviceId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ServiceResponseData> getDeviceHistoricalFailedData() {
        return this.networkPreferences.getHistoricalFailedCalls();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TroubleShootQrReachabilityData getReachabilityData() {
        return new TroubleShootQrReachabilityData(this.networkPreferences.getConfigSuccessCall(), this.networkPreferences.getConfigFailedCall(), this.networkPreferences.getContentSuccessCall(), this.networkPreferences.getContentFailedCall(), this.networkPreferences.getFutureCruiseContentSuccessCall(), this.networkPreferences.getFutureCruiseContentFailedCall());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TroubleShootQrChatConnectionData getChatConnectionData() {
        String nameForValue;
        if (isAtHome()) {
            nameForValue = "offline";
        } else {
            ChatConnectionStatus chatConnectionStatus = this.chatConnectionStatus;
            nameForValue = chatConnectionStatus.getNameForValue(chatConnectionStatus.getConnectionStatus());
        }
        return new TroubleShootQrChatConnectionData(nameForValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TroubleShootQrUserInfoData getUserInfoData(String carrier) {
        return new TroubleShootQrUserInfoData(getStringOrNull(carrier), getStringOrNull(this.guestData.getJid()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TroubleShootQrMetricsBaseData getMetricsBaseData(boolean isPowerSaveMode) {
        String str;
        String str2;
        String strValueOf;
        String localDateTime;
        String localDateTime2;
        GlobalEagleRegistrationState globalEagleRegistrationState;
        Integer numValueOf = null;
        if (this.voyageState.isStateRollover()) {
            str = null;
            str2 = null;
            strValueOf = null;
            localDateTime = null;
            localDateTime2 = null;
        } else {
            String stringOrNull = getStringOrNull(this.voyageShipData.getShipName());
            String stringOrNull2 = getStringOrNull(this.voyageShipData.getVoyageNumber());
            str = stringOrNull;
            str2 = stringOrNull2;
            strValueOf = this.guestData.getStateroom() != -1 ? String.valueOf(this.guestData.getStateroom()) : null;
            localDateTime = (this.voyageShipData.getEmbarkationDate() == null || Intrinsics.areEqual(DateUtils.formatLocalDateTime(this.voyageShipData.getEmbarkationDate()), "1987-09-23 00:00:00")) ? null : DateUtils.formatLocalDateTime(this.voyageShipData.getEmbarkationDate());
            localDateTime2 = (this.voyageShipData.getDebarkationDate() == null || Intrinsics.areEqual(DateUtils.formatLocalDateTime(this.voyageShipData.getEmbarkationDate()), "1987-09-23 00:00:00")) ? null : DateUtils.formatLocalDateTime(this.voyageShipData.getDebarkationDate());
        }
        LiveData registrationStateLiveData = this.globalEagleRepository.getRegistrationStateLiveData();
        if (registrationStateLiveData != null && (globalEagleRegistrationState = (GlobalEagleRegistrationState) registrationStateLiveData.getValue()) != null) {
            numValueOf = Integer.valueOf(globalEagleRegistrationState.ordinal());
        }
        Integer num = numValueOf;
        String token = this.fcmTokenData.getToken();
        return new TroubleShootQrMetricsBaseData(num, Boolean.valueOf(!(token == null || token.length() == 0)), Boolean.valueOf(isPowerSaveMode), str, this.voyageState.getState().name(), str2, strValueOf, localDateTime, localDateTime2);
    }

    private final String getStringOrNull(String value) {
        if (value == null || value.length() == 0) {
            return null;
        }
        return value;
    }

    private final boolean isAtHome() {
        return AppVoyageState.PRE_VOYAGE == this.voyageState.getState();
    }
}
