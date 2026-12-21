package com.disney.cruise.disneycruise.onetrust;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchConsentTokenTriggerUseCase;
import com.go.disney.disneycruise.athome.ewcs.EwcsFetchTrigger;
import com.go.disney.disneycruise.athome.profile.usecase.ReinitOneTrustWithCountryUseCase;
import com.go.disney.disneycruise.athome.vendomatic.AtHomeConfigPreference;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.ConsentTokenData;
import com.go.disney.disneycruise.util.ConsentTokenStorage;
import com.go.disney.disneycruise.util.OneTrustContextStorage;
import com.go.disney.disneycruise.util.OneTrustEmbarkInitializer;
import com.go.disney.disneycruise.util.OneTrustHelper;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: OneTrustInitializer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 62\u00020\u0001:\u00016BS\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J!\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001aH\u0082@¢\u0006\u0004\b \u0010!J!\u0010\"\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\"\u0010\u001fJ!\u0010#\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007¢\u0006\u0004\b#\u0010\u001fJ\u000f\u0010$\u001a\u00020\u0016H\u0016¢\u0006\u0004\b$\u0010\u0018J\u000f\u0010%\u001a\u00020\u0016H\u0016¢\u0006\u0004\b%\u0010\u0018J\u000f\u0010&\u001a\u00020\u0016H\u0016¢\u0006\u0004\b&\u0010\u0018J\r\u0010'\u001a\u00020\u0016¢\u0006\u0004\b'\u0010\u0018J\u0015\u0010(\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010/R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00100R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00101R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00102R\u0016\u00104\u001a\u0002038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105¨\u00067"}, d2 = {"Lcom/disney/cruise/disneycruise/onetrust/OneTrustInitializer;", "Lcom/go/disney/disneycruise/util/OneTrustEmbarkInitializer;", "Lcom/go/disney/disneycruise/util/OneTrustHelper;", "oneTrustHelper", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "networkConnectionHelper", "Lcom/go/disney/disneycruise/cache/GuestData;", "guestData", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "remoteConfig", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase;", "ewcsFetchConsentTokenTriggerUseCase", "Lcom/go/disney/disneycruise/util/ConsentTokenStorage;", "consentTokenStorage", "Lcom/go/disney/disneycruise/util/OneTrustContextStorage;", "oneTrustContextStorage", "Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;", "reinitOneTrustWithCountryUseCase", "Lkotlinx/coroutines/CoroutineScope;", "coroutineScope", "<init>", "(Lcom/go/disney/disneycruise/util/OneTrustHelper;Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;Lcom/go/disney/disneycruise/cache/GuestData;Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase;Lcom/go/disney/disneycruise/util/ConsentTokenStorage;Lcom/go/disney/disneycruise/util/OneTrustContextStorage;Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;Lkotlinx/coroutines/CoroutineScope;)V", "", "clearAtHomeConsentIfMovedToOnboard", "()V", "initOnboardIfEnabled", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "atHomeConfigPreference", "", "swid", "initAtHomeIfEnabled", "(Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Ljava/lang/String;)V", "recoverFromReinitFailure", "(Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "waitForVendomaticAndInit", "initOnColdStart", "initOnEmbarkToOnboard", "onOnboardExperienceStarted", "onAtHomeExperienceStarted", "onRemoteConfigFetched", "recoverSdkForBanner", "(Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;)V", "Lcom/go/disney/disneycruise/util/OneTrustHelper;", "Lcom/go/disney/disneycruise/network/NetworkConnectionHelper;", "Lcom/go/disney/disneycruise/cache/GuestData;", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "Lcom/go/disney/disneycruise/athome/ewcs/EwcsFetchConsentTokenTriggerUseCase;", "Lcom/go/disney/disneycruise/util/ConsentTokenStorage;", "Lcom/go/disney/disneycruise/util/OneTrustContextStorage;", "Lcom/go/disney/disneycruise/athome/profile/usecase/ReinitOneTrustWithCountryUseCase;", "Lkotlinx/coroutines/CoroutineScope;", "", "upgradeReinitInFlight", "Z", "Companion", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class OneTrustInitializer implements OneTrustEmbarkInitializer {
    private final ConsentTokenStorage consentTokenStorage;
    private final CoroutineScope coroutineScope;
    private final EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase;
    private final GuestData guestData;
    private final NetworkConnectionHelper networkConnectionHelper;
    private final OneTrustContextStorage oneTrustContextStorage;
    private final OneTrustHelper oneTrustHelper;
    private final ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase;
    private final RemoteConfig remoteConfig;
    private volatile boolean upgradeReinitInFlight;

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.onetrust.OneTrustInitializer$recoverFromReinitFailure$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OneTrustInitializer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.onetrust.OneTrustInitializer", f = "OneTrustInitializer.kt", i = {}, l = {236}, m = "recoverFromReinitFailure", n = {}, s = {})
    static final class C02851 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        C02851(Continuation<? super C02851> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return OneTrustInitializer.this.recoverFromReinitFailure(null, this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public OneTrustInitializer(OneTrustHelper oneTrustHelper, NetworkConnectionHelper networkConnectionHelper, GuestData guestData, RemoteConfig remoteConfig, EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase, ConsentTokenStorage consentTokenStorage, OneTrustContextStorage oneTrustContextStorage, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase) {
        this(oneTrustHelper, networkConnectionHelper, guestData, remoteConfig, ewcsFetchConsentTokenTriggerUseCase, consentTokenStorage, oneTrustContextStorage, reinitOneTrustWithCountryUseCase, null, 256, null);
        Intrinsics.checkNotNullParameter(oneTrustHelper, "oneTrustHelper");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(ewcsFetchConsentTokenTriggerUseCase, "ewcsFetchConsentTokenTriggerUseCase");
        Intrinsics.checkNotNullParameter(consentTokenStorage, "consentTokenStorage");
        Intrinsics.checkNotNullParameter(oneTrustContextStorage, "oneTrustContextStorage");
        Intrinsics.checkNotNullParameter(reinitOneTrustWithCountryUseCase, "reinitOneTrustWithCountryUseCase");
    }

    @JvmOverloads
    public OneTrustInitializer(OneTrustHelper oneTrustHelper, NetworkConnectionHelper networkConnectionHelper, GuestData guestData, RemoteConfig remoteConfig, EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase, ConsentTokenStorage consentTokenStorage, OneTrustContextStorage oneTrustContextStorage, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(oneTrustHelper, "oneTrustHelper");
        Intrinsics.checkNotNullParameter(networkConnectionHelper, "networkConnectionHelper");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(ewcsFetchConsentTokenTriggerUseCase, "ewcsFetchConsentTokenTriggerUseCase");
        Intrinsics.checkNotNullParameter(consentTokenStorage, "consentTokenStorage");
        Intrinsics.checkNotNullParameter(oneTrustContextStorage, "oneTrustContextStorage");
        Intrinsics.checkNotNullParameter(reinitOneTrustWithCountryUseCase, "reinitOneTrustWithCountryUseCase");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.oneTrustHelper = oneTrustHelper;
        this.networkConnectionHelper = networkConnectionHelper;
        this.guestData = guestData;
        this.remoteConfig = remoteConfig;
        this.ewcsFetchConsentTokenTriggerUseCase = ewcsFetchConsentTokenTriggerUseCase;
        this.consentTokenStorage = consentTokenStorage;
        this.oneTrustContextStorage = oneTrustContextStorage;
        this.reinitOneTrustWithCountryUseCase = reinitOneTrustWithCountryUseCase;
        this.coroutineScope = coroutineScope;
    }

    public /* synthetic */ OneTrustInitializer(OneTrustHelper oneTrustHelper, NetworkConnectionHelper networkConnectionHelper, GuestData guestData, RemoteConfig remoteConfig, EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase, ConsentTokenStorage consentTokenStorage, OneTrustContextStorage oneTrustContextStorage, ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase, CoroutineScope coroutineScope, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(oneTrustHelper, networkConnectionHelper, guestData, remoteConfig, ewcsFetchConsentTokenTriggerUseCase, consentTokenStorage, oneTrustContextStorage, reinitOneTrustWithCountryUseCase, (i & 256) != 0 ? CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO())) : coroutineScope);
    }

    @JvmOverloads
    public final void initOnColdStart(AtHomeConfigPreference atHomeConfigPreference, String swid) {
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(swid, "swid");
        clearAtHomeConsentIfMovedToOnboard();
        boolean z = (StringsKt.isBlank(swid) || this.networkConnectionHelper.isConnectedToShipNetwork()) ? false : true;
        if (!this.guestData.isAuthenticated() && !z) {
            this.oneTrustHelper.startSdkWithDefaultRegion();
            return;
        }
        if (this.networkConnectionHelper.isConnectedToShipNetwork()) {
            initOnboardIfEnabled();
            return;
        }
        initAtHomeIfEnabled(atHomeConfigPreference, swid);
        if (this.oneTrustHelper.isNotIdle() || this.upgradeReinitInFlight) {
            return;
        }
        waitForVendomaticAndInit(atHomeConfigPreference, swid);
    }

    public void initOnEmbarkToOnboard() {
        if (this.networkConnectionHelper.isConnectedToShipNetwork()) {
            this.oneTrustHelper.clearData();
            this.oneTrustContextStorage.set(OneTrustContextStorage.Context.ONBOARD);
            initOnboardIfEnabled();
        }
    }

    public void onOnboardExperienceStarted() {
        OneTrustContextStorage.Context context = this.oneTrustContextStorage.get();
        OneTrustContextStorage.Context context2 = OneTrustContextStorage.Context.ONBOARD;
        if (context == context2) {
            return;
        }
        if (context == OneTrustContextStorage.Context.AT_HOME) {
            this.oneTrustHelper.clearData();
            this.oneTrustContextStorage.set(context2);
            if (this.guestData.isAuthenticated()) {
                initOnboardIfEnabled();
                return;
            } else {
                this.oneTrustHelper.startSdkWithDefaultRegion();
                return;
            }
        }
        this.oneTrustContextStorage.set(context2);
    }

    public void onAtHomeExperienceStarted() {
        this.oneTrustContextStorage.set(OneTrustContextStorage.Context.AT_HOME);
    }

    private final void clearAtHomeConsentIfMovedToOnboard() {
        if (this.networkConnectionHelper.isConnectedToShipNetwork()) {
            if (this.oneTrustContextStorage.get() == OneTrustContextStorage.Context.AT_HOME) {
                this.oneTrustHelper.clearData();
            }
            this.oneTrustContextStorage.set(OneTrustContextStorage.Context.ONBOARD);
        }
    }

    public final void onRemoteConfigFetched() {
        if (this.networkConnectionHelper.isConnectedToShipNetwork() && this.guestData.isAuthenticated()) {
            initOnboardIfEnabled();
        }
    }

    public final void recoverSdkForBanner(AtHomeConfigPreference atHomeConfigPreference) {
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        if (this.oneTrustHelper.isNotIdle()) {
            return;
        }
        if (!this.guestData.isAuthenticated()) {
            this.oneTrustHelper.startSdkWithDefaultRegion();
            return;
        }
        if (this.networkConnectionHelper.isConnectedToShipNetwork()) {
            this.oneTrustHelper.startSdkWithRegion(this.guestData.getRegion());
            return;
        }
        String countryCode = atHomeConfigPreference.getCountryCode();
        if (countryCode == null || countryCode.length() == 0) {
            countryCode = "FR";
        }
        OneTrustHelper.startSdkWithCountryCode$default(this.oneTrustHelper, countryCode, this.consentTokenStorage.get(), false, 4, (Object) null);
    }

    private final void initOnboardIfEnabled() {
        if (this.remoteConfig.isDoNotSellMyPersonalInformation() && !this.oneTrustHelper.isNotIdle()) {
            this.oneTrustHelper.startSdkWithRegion(this.guestData.getRegion());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initAtHomeIfEnabled(AtHomeConfigPreference atHomeConfigPreference, String swid) {
        if (!atHomeConfigPreference.isSellOrShareMyPersonalInformationEnabled() || this.oneTrustHelper.isNotIdle() || this.upgradeReinitInFlight) {
            return;
        }
        ConsentTokenData consentTokenData = this.consentTokenStorage.get();
        String countryCode = atHomeConfigPreference.getCountryCode();
        boolean z = (countryCode == null || countryCode.length() == 0) && consentTokenData == null;
        boolean z2 = Intrinsics.areEqual(countryCode, "US") && consentTokenData == null;
        if (z && !StringsKt.isBlank(swid)) {
            this.upgradeReinitInFlight = true;
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass1(swid, atHomeConfigPreference, null), 3, (Object) null);
            return;
        }
        if (countryCode == null || countryCode.length() == 0) {
            if (consentTokenData != null) {
                countryCode = "US";
            } else {
                countryCode = "FR";
            }
        }
        this.oneTrustHelper.startSdkWithCountryCode(countryCode, consentTokenData, consentTokenData != null);
        if (z2) {
            atHomeConfigPreference.setAuthenticatedOneTrustInitFailed(true);
            BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass2(null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.onetrust.OneTrustInitializer$initAtHomeIfEnabled$1, reason: invalid class name */
    /* JADX INFO: compiled from: OneTrustInitializer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.onetrust.OneTrustInitializer$initAtHomeIfEnabled$1", f = "OneTrustInitializer.kt", i = {}, l = {194, 198}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AtHomeConfigPreference $atHomeConfigPreference;
        final /* synthetic */ String $swid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, AtHomeConfigPreference atHomeConfigPreference, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$swid = str;
            this.$atHomeConfigPreference = atHomeConfigPreference;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneTrustInitializer.this.new AnonymousClass1(this.$swid, this.$atHomeConfigPreference, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
        
            if (r7.execute(r1, r5, r6) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0069, code lost:
        
            if (r7.recoverFromReinitFailure(r1, r6) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
        
            return r0;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        ReinitOneTrustWithCountryUseCase reinitOneTrustWithCountryUseCase = OneTrustInitializer.this.reinitOneTrustWithCountryUseCase;
                        String str = this.$swid;
                        EwcsFetchTrigger ewcsFetchTrigger = EwcsFetchTrigger.COLD_START;
                        this.label = 1;
                    } else {
                        if (i == 1) {
                            ResultKt.throwOnFailure(obj);
                        } else {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj);
                        }
                        this = OneTrustInitializer.this;
                        ((OneTrustInitializer) this).upgradeReinitInFlight = false;
                        return Unit.INSTANCE;
                    }
                } catch (Exception e) {
                    DLog.e("upgrade reinit failed: " + e.getMessage(), new Object[0]);
                    this.$atHomeConfigPreference.setAuthenticatedOneTrustInitFailed(true);
                    OneTrustInitializer oneTrustInitializer = OneTrustInitializer.this;
                    AtHomeConfigPreference atHomeConfigPreference = this.$atHomeConfigPreference;
                    this.label = 2;
                }
                this = OneTrustInitializer.this;
                ((OneTrustInitializer) this).upgradeReinitInFlight = false;
                return Unit.INSTANCE;
            } catch (Throwable th) {
                OneTrustInitializer.this.upgradeReinitInFlight = false;
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.onetrust.OneTrustInitializer$initAtHomeIfEnabled$2, reason: invalid class name */
    /* JADX INFO: compiled from: OneTrustInitializer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.onetrust.OneTrustInitializer$initAtHomeIfEnabled$2", f = "OneTrustInitializer.kt", i = {}, l = {221}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OneTrustInitializer.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase = OneTrustInitializer.this.ewcsFetchConsentTokenTriggerUseCase;
                EwcsFetchTrigger ewcsFetchTrigger = EwcsFetchTrigger.COLD_START;
                this.label = 1;
                if (ewcsFetchConsentTokenTriggerUseCase.execute(ewcsFetchTrigger, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object recoverFromReinitFailure(AtHomeConfigPreference atHomeConfigPreference, Continuation<? super Unit> continuation) {
        C02851 c02851;
        if (continuation instanceof C02851) {
            c02851 = (C02851) continuation;
            int i = c02851.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02851.label = i - Integer.MIN_VALUE;
            } else {
                c02851 = new C02851(continuation);
            }
        } else {
            c02851 = new C02851(continuation);
        }
        Object obj = c02851.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02851.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                this.oneTrustHelper.resetInitIfInProgress();
                String countryCode = atHomeConfigPreference.getCountryCode();
                if (countryCode != null && countryCode.length() != 0) {
                    OneTrustHelper.startSdkWithCountryCode$default(this.oneTrustHelper, countryCode, this.consentTokenStorage.get(), false, 4, (Object) null);
                } else {
                    EwcsFetchConsentTokenTriggerUseCase ewcsFetchConsentTokenTriggerUseCase = this.ewcsFetchConsentTokenTriggerUseCase;
                    EwcsFetchTrigger ewcsFetchTrigger = EwcsFetchTrigger.COLD_START;
                    c02851.label = 1;
                    if (ewcsFetchConsentTokenTriggerUseCase.execute(ewcsFetchTrigger, c02851) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
        } catch (Exception e) {
            DLog.e("reinit recovery failed: " + e.getMessage(), new Object[0]);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.disney.cruise.disneycruise.onetrust.OneTrustInitializer$waitForVendomaticAndInit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: OneTrustInitializer.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.cruise.disneycruise.onetrust.OneTrustInitializer$waitForVendomaticAndInit$1", f = "OneTrustInitializer.kt", i = {}, l = {281}, m = "invokeSuspend", n = {}, s = {})
    static final class C02861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AtHomeConfigPreference $atHomeConfigPreference;
        final /* synthetic */ String $swid;
        int label;
        final /* synthetic */ OneTrustInitializer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C02861(AtHomeConfigPreference atHomeConfigPreference, OneTrustInitializer oneTrustInitializer, String str, Continuation<? super C02861> continuation) {
            super(2, continuation);
            this.$atHomeConfigPreference = atHomeConfigPreference;
            this.this$0 = oneTrustInitializer;
            this.$swid = str;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C02861(this.$atHomeConfigPreference, this.this$0, this.$swid, continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            while (!this.$atHomeConfigPreference.getVendomaticFetchSuccessful()) {
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (!this.this$0.oneTrustHelper.isNotIdle() && !this.this$0.oneTrustHelper.isInitialized() && !this.this$0.upgradeReinitInFlight) {
                this.this$0.initAtHomeIfEnabled(this.$atHomeConfigPreference, this.$swid);
            }
            return Unit.INSTANCE;
        }
    }

    private final void waitForVendomaticAndInit(AtHomeConfigPreference atHomeConfigPreference, String swid) {
        BuildersKt.launch$default(this.coroutineScope, (CoroutineContext) null, (CoroutineStart) null, new C02861(atHomeConfigPreference, this, swid, null), 3, (Object) null);
    }
}
