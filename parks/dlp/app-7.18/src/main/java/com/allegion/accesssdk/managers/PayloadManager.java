package com.allegion.accesssdk.managers;

import com.allegion.accesssdk.R;
import com.allegion.accesssdk.assemblies.PayloadManagerDependenciesAssembly;
import com.allegion.accesssdk.delegates.RetrieveAccessPayloadsDelegate;
import com.allegion.accesssdk.enums.CacheBehavior;
import com.allegion.accesssdk.enums.MobileAccessBLEState;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.AccountManagement;
import com.allegion.accesssdk.interfaces.BLEPayloadPersistence;
import com.allegion.accesssdk.interfaces.InitializableNoTourPayloadManagement;
import com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement;
import com.allegion.accesssdk.interfaces.PayloadsProvidable;
import com.allegion.accesssdk.models.AccessPayload;
import com.allegion.accesssdk.models.ConnectedAccount;
import com.allegion.accesssdk.models.NoTourPayload;
import com.allegion.accesssdk.models.Payload;
import com.allegion.accesssdk.models.PayloadRequestMetadata;
import com.allegion.accesssdk.models.requests.PayloadsProvidableRequest;
import com.allegion.accesssdk.models.requests.RetrieveAccessPayloadRequest;
import com.allegion.accesssdk.models.responses.RetrieveAccessPayloadsResponse;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.analytics.appcenter.tracker.IAlEventTracker;
import com.allegion.logging.AlLog;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.bouncycastle.util.encoders.Hex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 82\u00020\u0001:\u00018B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J$\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0082@¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0012H\u0016J\u0018\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0018\u0010#\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020\u0012H\u0016J#\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00140\u00162\u0006\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010*J\u0018\u0010+\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020,2\u0006\u0010-\u001a\u00020 H\u0016J\u0018\u0010.\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010-\u001a\u00020 H\u0002J\u0016\u0010/\u001a\u00020\u00122\f\b\u0002\u00100\u001a\u000601j\u0002`2H\u0002J\b\u00103\u001a\u00020\u0012H\u0002J\u0010\u00104\u001a\u00020\u00122\u0006\u00105\u001a\u000206H\u0002J\b\u00107\u001a\u00020\u0012H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/allegion/accesssdk/managers/PayloadManager;", "Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "dependencies", "Lcom/allegion/accesssdk/assemblies/PayloadManagerDependenciesAssembly;", "(Lcom/allegion/accesssdk/assemblies/PayloadManagerDependenciesAssembly;)V", "accountManager", "Lcom/allegion/accesssdk/interfaces/AccountManagement;", "analyticsProvider", "Lcom/allegion/analytics/appcenter/tracker/IAlEventTracker;", "blePayloadPersister", "Lcom/allegion/accesssdk/interfaces/BLEPayloadPersistence;", "payloadsProvidable", "Lcom/allegion/accesssdk/interfaces/PayloadsProvidable;", "publicKey", "", "stateManager", "Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "deleteNoTourPayload", "", "noTourPayload", "Lcom/allegion/accesssdk/models/NoTourPayload;", "executeRetrievePayloadsFromNetwork", "", "Lcom/allegion/accesssdk/models/Payload;", "request", "Lcom/allegion/accesssdk/models/requests/PayloadsProvidableRequest;", "accountID", "Ljava/util/UUID;", "(Lcom/allegion/accesssdk/models/requests/PayloadsProvidableRequest;Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "initialize", "notifyDelegateOfError", "payloadsDelegate", "Lcom/allegion/accesssdk/delegates/RetrieveAccessPayloadsDelegate;", "error", "Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "notifyDelegateOfSuccess", "response", "Lcom/allegion/accesssdk/models/responses/RetrieveAccessPayloadsResponse;", "removeLegacyData", "retrieveNoTourPayloads", "accessRightID", "deviceID", "(Ljava/util/UUID;Ljava/lang/String;)[Lcom/allegion/accesssdk/models/NoTourPayload;", "retrievePayloads", "Lcom/allegion/accesssdk/models/requests/RetrieveAccessPayloadRequest;", "delegate", "retrievePayloadsFromNetwork", "transitionToIdle", "originalException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "transitionToRetrievingAccessPayloadsIfValid", "transitionToState", "state", "Lcom/allegion/accesssdk/enums/MobileAccessBLEState;", "uninitialize", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPayloadManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayloadManager.kt\ncom/allegion/accesssdk/managers/PayloadManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,381:1\n766#2:382\n857#2,2:383\n37#3,2:385\n37#3,2:389\n37#3,2:394\n37#3,2:396\n37#3,2:401\n37#3,2:414\n37#3,2:427\n13309#4,2:387\n3792#4:391\n4307#4,2:392\n3792#4:398\n4307#4,2:399\n4098#4,11:403\n4098#4,11:416\n*S KotlinDebug\n*F\n+ 1 PayloadManager.kt\ncom/allegion/accesssdk/managers/PayloadManager\n*L\n88#1:382\n88#1:383,2\n94#1:385,2\n138#1:389,2\n141#1:394,2\n157#1:396,2\n160#1:401,2\n238#1:414,2\n239#1:427,2\n113#1:387,2\n139#1:391\n139#1:392,2\n158#1:398\n158#1:399,2\n238#1:403,11\n239#1:416,11\n*E\n"})
public final class PayloadManager implements InitializableNoTourPayloadManagement {

    @NotNull
    public static final String ANALYTIC_TAG = "PayloadManager";

    @NotNull
    private final AccountManagement accountManager;

    @NotNull
    private final IAlEventTracker analyticsProvider;

    @NotNull
    private final BLEPayloadPersistence blePayloadPersister;

    @NotNull
    private final PayloadsProvidable payloadsProvidable;

    @NotNull
    private final String publicKey;

    @NotNull
    private final MobileAccessBLEStateManagement stateManager;

    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CacheBehavior.values().length];
            try {
                iArr[CacheBehavior.RETRIEVE_FROM_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CacheBehavior.RETRIEVE_FROM_NETWORK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CacheBehavior.RETRIEVE_FROM_NETWORK_ON_EMPTY_CACHE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.PayloadManager$executeRetrievePayloadsFromNetwork$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.PayloadManager", f = "PayloadManager.kt", i = {0}, l = {227}, m = "executeRetrievePayloadsFromNetwork", n = {"this"}, s = {"L$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PayloadManager.this.executeRetrievePayloadsFromNetwork(null, null, this);
        }
    }

    public PayloadManager(@NotNull PayloadManagerDependenciesAssembly payloadManagerDependenciesAssembly) {
        Intrinsics.checkNotNullParameter(payloadManagerDependenciesAssembly, "dependencies");
        this.payloadsProvidable = payloadManagerDependenciesAssembly.getPayloadsProvidable();
        this.blePayloadPersister = payloadManagerDependenciesAssembly.getPayloadsPersister();
        this.analyticsProvider = payloadManagerDependenciesAssembly.getAnalyticsProvider().track();
        this.stateManager = payloadManagerDependenciesAssembly.getStateManager();
        this.accountManager = payloadManagerDependenciesAssembly.getInitializableAccountManager();
        String hexString = Hex.toHexString(payloadManagerDependenciesAssembly.getSdkConfiguration().exportEccDevicePublicKeyUncompressed());
        Intrinsics.checkNotNullExpressionValue(hexString, "toHexString(...)");
        this.publicKey = hexString;
    }

    @Override // com.allegion.accesssdk.interfaces.Initializable
    public void initialize() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "initialize", null, 2, null);
        try {
            this.blePayloadPersister.readAccessPayloadsFromPersistentStorage();
            this.blePayloadPersister.readNoTourPayloadsFromPersistentStorage();
            LoggingUtility.Companion.logMethodExit$default(companion, "initialize", null, null, 6, null);
        } catch (MobileAccessException e) {
            AlLog.e("Failed to initialize PayloadManager with exception: " + e.getLocalizedMessage(), new Object[0]);
            throw e;
        }
    }

    @Override // com.allegion.accesssdk.interfaces.Initializable
    public void uninitialize() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "uninitialize", null, 2, null);
        this.blePayloadPersister.clear();
        LoggingUtility.Companion.logMethodExit$default(companion, "uninitialize", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.Initializable
    public void removeLegacyData() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeLegacyData", null, 2, null);
        this.blePayloadPersister.removeLegacyData();
        LoggingUtility.Companion.logMethodExit$default(companion, "removeLegacyData", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.InitializableNoTourPayloadManagement
    @NotNull
    public NoTourPayload[] retrieveNoTourPayloads(@NotNull UUID accessRightID, @NotNull String deviceID) {
        Intrinsics.checkNotNullParameter(accessRightID, "accessRightID");
        Intrinsics.checkNotNullParameter(deviceID, "deviceID");
        LoggingUtility.INSTANCE.logMethodEntry("retrieveNoTourPayloads", MapsKt.mapOf(new Pair[]{TuplesKt.to("accessRightID", accessRightID.toString()), TuplesKt.to("deviceID", deviceID)}));
        ArrayList<NoTourPayload> arrayListRetrieveNoTourPayloads = this.blePayloadPersister.retrieveNoTourPayloads();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListRetrieveNoTourPayloads) {
            NoTourPayload noTourPayload = (NoTourPayload) obj;
            AlLog.d("filtering NoTour payloads using a rightID of " + noTourPayload.getRightID() + ", and " + noTourPayload.getDeviceID(), new Object[0]);
            if (Intrinsics.areEqual(noTourPayload.getRightID(), accessRightID) && Intrinsics.areEqual(noTourPayload.getDeviceID(), deviceID)) {
                arrayList.add(obj);
            }
        }
        AlLog.d("value of noTourPayloads after filtering is " + arrayList, new Object[0]);
        LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "retrieveNoTourPayloads", null, null, 6, null);
        return (NoTourPayload[]) arrayList.toArray(new NoTourPayload[0]);
    }

    @Override // com.allegion.accesssdk.interfaces.InitializableNoTourPayloadManagement
    public void deleteNoTourPayload(@NotNull NoTourPayload noTourPayload) {
        Intrinsics.checkNotNullParameter(noTourPayload, "noTourPayload");
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "deleteNoTourPayload", null, 2, null);
        ArrayList<NoTourPayload> arrayListRetrieveNoTourPayloads = this.blePayloadPersister.retrieveNoTourPayloads();
        arrayListRetrieveNoTourPayloads.remove(noTourPayload);
        this.blePayloadPersister.storeNoTourPayloads(arrayListRetrieveNoTourPayloads);
        LoggingUtility.Companion.logMethodExit$default(companion, "deleteNoTourPayload", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.PayloadManagement
    public synchronized void retrievePayloads(@NotNull RetrieveAccessPayloadRequest request, @NotNull RetrieveAccessPayloadsDelegate delegate) {
        try {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(delegate, "delegate");
            LoggingUtility.Companion.logMethodEntry$default(LoggingUtility.INSTANCE, "retrievePayloads", null, 2, null);
            transitionToRetrievingAccessPayloadsIfValid();
            for (PayloadRequestMetadata payloadRequestMetadata : request.getPayloadRequestMetadata()) {
                payloadRequestMetadata.updatePayloadArgsWithPublicKey$AccessSdk_prodRelease(this.publicKey);
            }
            ConnectedAccount selectedConnectedAccount = this.accountManager.getSelectedConnectedAccount();
            String accessToken = selectedConnectedAccount != null ? selectedConnectedAccount.getAccessToken() : null;
            if (accessToken == null) {
                AlLog.e("An attempt was made to retrieve payloads without a selected connected account", new Object[0]);
                Exception exc = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                StringHelper.Companion companion = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.retrieve_access_payloads_failed_error_description), companion.getString(R.string.not_authenticated_failure_reason), companion.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
                this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_PAYLOADS_FAILURE_ACTION, new android.util.Pair("Description", "The SDK has not selected a connected account prior to a request to retrieve payloads"));
                transitionToIdle(mobileAccessException);
                throw mobileAccessException;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[request.getCacheBehavior().ordinal()];
            if (i == 1) {
                AccessPayload[] accessPayloadArr = (AccessPayload[]) this.blePayloadPersister.retrieveAccessPayloads().toArray(new AccessPayload[0]);
                ArrayList arrayList = new ArrayList();
                for (AccessPayload accessPayload : accessPayloadArr) {
                    if (Intrinsics.areEqual(accessPayload.getRightID(), request.getRight().getId())) {
                        arrayList.add(accessPayload);
                    }
                }
                notifyDelegateOfSuccess(delegate, new RetrieveAccessPayloadsResponse((AccessPayload[]) arrayList.toArray(new AccessPayload[0])));
                transitionToIdle$default(this, null, 1, null);
                LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "retrievePayloads", null, null, 6, null);
            } else if (i == 2) {
                retrievePayloadsFromNetwork(new PayloadsProvidableRequest(request.getRight(), request.getPayloadRequestMetadata(), accessToken), delegate);
            } else if (i == 3) {
                AccessPayload[] accessPayloadArr2 = (AccessPayload[]) this.blePayloadPersister.retrieveAccessPayloads().toArray(new AccessPayload[0]);
                ArrayList arrayList2 = new ArrayList();
                for (AccessPayload accessPayload2 : accessPayloadArr2) {
                    if (Intrinsics.areEqual(accessPayload2.getRightID(), request.getRight().getId())) {
                        arrayList2.add(accessPayload2);
                    }
                }
                AccessPayload[] accessPayloadArr3 = (AccessPayload[]) arrayList2.toArray(new AccessPayload[0]);
                if (accessPayloadArr3.length == 0) {
                    retrievePayloadsFromNetwork(new PayloadsProvidableRequest(request.getRight(), request.getPayloadRequestMetadata(), accessToken), delegate);
                } else {
                    notifyDelegateOfSuccess(delegate, new RetrieveAccessPayloadsResponse(accessPayloadArr3));
                    transitionToIdle$default(this, null, 1, null);
                    LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "retrievePayloads", null, null, 6, null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void retrievePayloadsFromNetwork(PayloadsProvidableRequest request, RetrieveAccessPayloadsDelegate delegate) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            objectRef.element = this.accountManager.retrieveAccount().getAccountID();
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new C00661(request, objectRef, delegate, null), 3, (Object) null);
        } catch (Exception e) {
            AlLog.e("An attempt was made to retrieve payloads without account details", new Object[0]);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_PAYLOADS_FAILURE_ACTION, new android.util.Pair("Description", "The SDK failed to retrieve account prior to a request to retrieve payloads"));
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.retrieve_access_payloads_failed_error_description), companion.getString(R.string.not_authenticated_failure_reason), companion.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
            transitionToIdle(mobileAccessException);
            throw mobileAccessException;
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.PayloadManager$retrievePayloadsFromNetwork$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.PayloadManager$retrievePayloadsFromNetwork$1", f = "PayloadManager.kt", i = {}, l = {204}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nPayloadManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PayloadManager.kt\ncom/allegion/accesssdk/managers/PayloadManager$retrievePayloadsFromNetwork$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,381:1\n3792#2:382\n4307#2,2:383\n800#3,11:385\n37#4,2:396\n*S KotlinDebug\n*F\n+ 1 PayloadManager.kt\ncom/allegion/accesssdk/managers/PayloadManager$retrievePayloadsFromNetwork$1\n*L\n205#1:382\n205#1:383,2\n207#1:385,11\n207#1:396,2\n*E\n"})
    static final class C00661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<UUID> $accountID;
        final /* synthetic */ RetrieveAccessPayloadsDelegate $delegate;
        final /* synthetic */ PayloadsProvidableRequest $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00661(PayloadsProvidableRequest payloadsProvidableRequest, Ref.ObjectRef<UUID> objectRef, RetrieveAccessPayloadsDelegate retrieveAccessPayloadsDelegate, Continuation<? super C00661> continuation) {
            super(2, continuation);
            this.$request = payloadsProvidableRequest;
            this.$accountID = objectRef;
            this.$delegate = retrieveAccessPayloadsDelegate;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PayloadManager.this.new C00661(this.$request, this.$accountID, this.$delegate, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            UUID uuid;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    PayloadManager payloadManager = PayloadManager.this;
                    PayloadsProvidableRequest payloadsProvidableRequest = this.$request;
                    Object obj2 = this.$accountID.element;
                    if (obj2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("accountID");
                        uuid = null;
                    } else {
                        uuid = (UUID) obj2;
                    }
                    this.label = 1;
                    obj = payloadManager.executeRetrievePayloadsFromNetwork(payloadsProvidableRequest, uuid, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                PayloadsProvidableRequest payloadsProvidableRequest2 = this.$request;
                ArrayList arrayList = new ArrayList();
                for (Payload payload : (Payload[]) obj) {
                    if (Intrinsics.areEqual(payload.getRightID(), payloadsProvidableRequest2.getRight().getId())) {
                        arrayList.add(payload);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : arrayList) {
                    if (obj3 instanceof AccessPayload) {
                        arrayList2.add(obj3);
                    }
                }
                PayloadManager.this.notifyDelegateOfSuccess(this.$delegate, new RetrieveAccessPayloadsResponse((AccessPayload[]) arrayList2.toArray(new AccessPayload[0])));
            } catch (MobileAccessException e) {
                AlLog.e("Failed to retrieve payloads from server", new Object[0]);
                PayloadManager.this.analyticsProvider.failureEvent(PayloadManager.ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_PAYLOADS_FAILURE_ACTION, new android.util.Pair("Description", "The SDK failed to retrieve payloads from server"));
                PayloadManager.this.notifyDelegateOfError(this.$delegate, e);
            }
            PayloadManager.transitionToIdle$default(PayloadManager.this, null, 1, null);
            LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "retrievePayloads", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeRetrievePayloadsFromNetwork(PayloadsProvidableRequest payloadsProvidableRequest, UUID uuid, Continuation<? super Payload[]> continuation) {
        AnonymousClass1 anonymousClass1;
        Payload[] payloadArr;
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
        Object objRetrievePayloads = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objRetrievePayloads);
                PayloadsProvidable payloadsProvidable = this.payloadsProvidable;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objRetrievePayloads = payloadsProvidable.retrievePayloads(payloadsProvidableRequest, uuid, anonymousClass1);
                if (objRetrievePayloads == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (PayloadManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objRetrievePayloads);
            }
            Payload[] payloadArr2 = (Payload[]) objRetrievePayloads;
            if (payloadArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("retrievedNetworkPayloads");
                payloadArr = null;
            } else {
                payloadArr = payloadArr2;
            }
            ArrayList arrayList = new ArrayList();
            for (Payload payload : payloadArr) {
                if (payload instanceof AccessPayload) {
                    arrayList.add(payload);
                }
            }
            final AccessPayload[] accessPayloadArr = (AccessPayload[]) arrayList.toArray(new AccessPayload[0]);
            ArrayList arrayList2 = new ArrayList();
            for (Payload payload2 : payloadArr2) {
                if (payload2 instanceof NoTourPayload) {
                    arrayList2.add(payload2);
                }
            }
            final NoTourPayload[] noTourPayloadArr = (NoTourPayload[]) arrayList2.toArray(new NoTourPayload[0]);
            ArrayList<AccessPayload> arrayList3 = new ArrayList<>();
            for (AccessPayload accessPayload : accessPayloadArr) {
                arrayList3.add(accessPayload);
            }
            ArrayList<NoTourPayload> arrayList4 = new ArrayList<>();
            for (NoTourPayload noTourPayload : noTourPayloadArr) {
                arrayList4.add(noTourPayload);
            }
            ArrayList<AccessPayload> arrayListRetrieveAccessPayloads = this.blePayloadPersister.retrieveAccessPayloads();
            ArrayList<NoTourPayload> arrayListRetrieveNoTourPayloads = this.blePayloadPersister.retrieveNoTourPayloads();
            CollectionsKt.removeAll(arrayListRetrieveAccessPayloads, new Function1<AccessPayload, Boolean>() { // from class: com.allegion.accesssdk.managers.PayloadManager.executeRetrievePayloadsFromNetwork.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @NotNull
                public final Boolean invoke(@NotNull AccessPayload accessPayload2) {
                    Intrinsics.checkNotNullParameter(accessPayload2, "currentPersistenceAccessPayload");
                    boolean z = false;
                    for (AccessPayload accessPayload3 : accessPayloadArr) {
                        if (Intrinsics.areEqual(accessPayload3.getRightID(), accessPayload2.getRightID())) {
                            z = true;
                            break;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            });
            CollectionsKt.removeAll(arrayListRetrieveNoTourPayloads, new Function1<NoTourPayload, Boolean>() { // from class: com.allegion.accesssdk.managers.PayloadManager.executeRetrievePayloadsFromNetwork.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @NotNull
                public final Boolean invoke(@NotNull NoTourPayload noTourPayload2) {
                    Intrinsics.checkNotNullParameter(noTourPayload2, "currentPersistenceNoTourPayload");
                    boolean z = false;
                    for (NoTourPayload noTourPayload3 : noTourPayloadArr) {
                        if (Intrinsics.areEqual(noTourPayload3.getRightID(), noTourPayload2.getRightID())) {
                            z = true;
                            break;
                        }
                    }
                    return Boolean.valueOf(z);
                }
            });
            this.blePayloadPersister.storeAccessPayloads(arrayList3);
            this.blePayloadPersister.storeNoTourPayloads(arrayList4);
            return payloadArr2;
        } catch (Exception e) {
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.retrieve_access_payloads_failed_error_description), companion.getString(R.string.retrieve_payloads_from_server_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    private final void transitionToRetrievingAccessPayloadsIfValid() {
        transitionToState(MobileAccessBLEState.RETRIEVING_ACCESS_PAYLOADS);
        if (!this.stateManager.getLocalIsInitialized()) {
            AlLog.e("An attempt was made to retrieve payloads prior to initialization", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.retrieve_access_payloads_failed_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.initialize_the_sdk_recovery_suggestion), null, 32, null);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_PAYLOADS_FAILURE_ACTION, new android.util.Pair("Description", "The SDK was not initialized prior to a request to retrieve payloads"));
            transitionToIdle(mobileAccessException);
            throw mobileAccessException;
        }
        if (this.stateManager.getLocalIsAuthenticated()) {
            return;
        }
        AlLog.e("An attempt was made to retrieve payloads prior to authentication", new Object[0]);
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        MobileAccessException mobileAccessException2 = new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.retrieve_access_payloads_failed_error_description), companion2.getString(R.string.not_authenticated_failure_reason), companion2.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
        this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_PAYLOADS_FAILURE_ACTION, new android.util.Pair("Description", "The SDK was not authenticated prior to a request to retrieve payloads"));
        transitionToIdle(mobileAccessException2);
        throw mobileAccessException2;
    }

    static /* synthetic */ void transitionToIdle$default(PayloadManager payloadManager, Exception exc, int i, Object obj) {
        if ((i & 1) != 0) {
            exc = new Exception();
        }
        payloadManager.transitionToIdle(exc);
    }

    private final void transitionToIdle(Exception originalException) {
        MobileAccessBLEStateManagement mobileAccessBLEStateManagement = this.stateManager;
        MobileAccessBLEState mobileAccessBLEState = MobileAccessBLEState.IDLE;
        StateManager.TransitionResult transitionResultTransitionToState = mobileAccessBLEStateManagement.transitionToState(mobileAccessBLEState);
        if (!transitionResultTransitionToState.getTransitionResult() || transitionResultTransitionToState.getPreTransitionState() == mobileAccessBLEState) {
            AlLog.e("Failed to transition to idle state.", new Object[0]);
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.ILLEGAL_STATE;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(originalException, mobileAccessExceptionType, companion.getString(R.string.unable_to_transition_to_idle_error_description), companion.getString(R.string.unable_to_transition_to_idle_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    private final void transitionToState(MobileAccessBLEState state) {
        StateManager.TransitionResult transitionResultTransitionToState = this.stateManager.transitionToState(state);
        if (transitionResultTransitionToState.getPreTransitionState() == state) {
            AlLog.e("Already in the " + state.name() + " state.", new Object[0]);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, state.name(), new android.util.Pair("Description", "Already in the " + state.name() + " state."));
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.REQUESTED_OPERATION_IN_PROGRESS;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_transition_states_error_description), companion.getString(R.string.already_in_selected_state_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        if (transitionResultTransitionToState.getTransitionResult()) {
            return;
        }
        AlLog.e("Failed to transition to " + state.name() + " state.", new Object[0]);
        this.analyticsProvider.failureEvent(ANALYTIC_TAG, state.name(), new android.util.Pair("Description", "Failed to transition to the " + state.name() + " state."));
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.ILLEGAL_STATE;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.transition_to_specific_state_failed_error_description, state.name()), companion2.getString(R.string.transition_to_specific_state_failed_failure_reason, state.name()), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDelegateOfSuccess(RetrieveAccessPayloadsDelegate payloadsDelegate, RetrieveAccessPayloadsResponse response) {
        this.analyticsProvider.successEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_PAYLOADS_SUCCEEDED_ACTION, new android.util.Pair("Description", "Successfully retrieved payloads"));
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00651(payloadsDelegate, response, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.PayloadManager$notifyDelegateOfSuccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.PayloadManager$notifyDelegateOfSuccess$1", f = "PayloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RetrieveAccessPayloadsDelegate $payloadsDelegate;
        final /* synthetic */ RetrieveAccessPayloadsResponse $response;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00651(RetrieveAccessPayloadsDelegate retrieveAccessPayloadsDelegate, RetrieveAccessPayloadsResponse retrieveAccessPayloadsResponse, Continuation<? super C00651> continuation) {
            super(2, continuation);
            this.$payloadsDelegate = retrieveAccessPayloadsDelegate;
            this.$response = retrieveAccessPayloadsResponse;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C00651(this.$payloadsDelegate, this.$response, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$payloadsDelegate.retrieveAccessPayloads(this.$response);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.PayloadManager$notifyDelegateOfError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.PayloadManager$notifyDelegateOfError$1", f = "PayloadManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MobileAccessException $error;
        final /* synthetic */ RetrieveAccessPayloadsDelegate $payloadsDelegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00641(RetrieveAccessPayloadsDelegate retrieveAccessPayloadsDelegate, MobileAccessException mobileAccessException, Continuation<? super C00641> continuation) {
            super(2, continuation);
            this.$payloadsDelegate = retrieveAccessPayloadsDelegate;
            this.$error = mobileAccessException;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C00641(this.$payloadsDelegate, this.$error, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$payloadsDelegate.retrieveAccessPayloads(this.$error);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDelegateOfError(RetrieveAccessPayloadsDelegate payloadsDelegate, MobileAccessException error) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00641(payloadsDelegate, error, null), 2, (Object) null);
    }
}
