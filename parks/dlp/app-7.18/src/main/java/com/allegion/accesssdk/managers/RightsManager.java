package com.allegion.accesssdk.managers;

import android.util.Pair;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.assemblies.RightsManagerDependenciesAssembly;
import com.allegion.accesssdk.delegates.RetrieveRightsDelegate;
import com.allegion.accesssdk.enums.CacheBehavior;
import com.allegion.accesssdk.enums.MobileAccessBLEState;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.BLEConnectedAccountRightPersistence;
import com.allegion.accesssdk.interfaces.InitializableAccountManagement;
import com.allegion.accesssdk.interfaces.InitializableRightsManagement;
import com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement;
import com.allegion.accesssdk.interfaces.RightsProvidable;
import com.allegion.accesssdk.models.BLEConnectedAccountRight;
import com.allegion.accesssdk.models.BLERight;
import com.allegion.accesssdk.models.ConnectedAccount;
import com.allegion.accesssdk.models.requests.RetrieveRightsRequest;
import com.allegion.accesssdk.models.responses.RetrieveRightsResponse;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.analytics.appcenter.tracker.IAlEventTracker;
import com.allegion.logging.AlLog;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 52\u00020\u0001:\u00015B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0082@¢\u0006\u0002\u0010\u0014J)\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010\u0019J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\u0018\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0018\u0010!\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020\u001bH\u0016J\u0018\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u001eH\u0016J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0002¢\u0006\u0002\u0010*J\u0018\u0010+\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u001eH\u0002J\u0016\u0010,\u001a\u00020\u001b2\f\b\u0002\u0010-\u001a\u00060.j\u0002`/H\u0002J\b\u00100\u001a\u00020\u001bH\u0002J\u0010\u00101\u001a\u00020\u001b2\u0006\u00102\u001a\u000203H\u0002J\b\u00104\u001a\u00020\u001bH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/allegion/accesssdk/managers/RightsManager;", "Lcom/allegion/accesssdk/interfaces/InitializableRightsManagement;", "dependencies", "Lcom/allegion/accesssdk/assemblies/RightsManagerDependenciesAssembly;", "(Lcom/allegion/accesssdk/assemblies/RightsManagerDependenciesAssembly;)V", "accountManager", "Lcom/allegion/accesssdk/interfaces/InitializableAccountManagement;", "analyticsProvider", "Lcom/allegion/analytics/appcenter/tracker/IAlEventTracker;", "bleRightsPersister", "Lcom/allegion/accesssdk/interfaces/BLEConnectedAccountRightPersistence;", "rightsProvidable", "Lcom/allegion/accesssdk/interfaces/RightsProvidable;", "stateManager", "Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "executeRetrieveRightsFromNetwork", "", "Lcom/allegion/accesssdk/models/BLEConnectedAccountRight;", "accountID", "Ljava/util/UUID;", "(Ljava/util/UUID;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filterRightsByConnectedAccountID", "Lcom/allegion/accesssdk/models/BLERight;", "rights", "connectedAccountID", "([Lcom/allegion/accesssdk/models/BLEConnectedAccountRight;Ljava/util/UUID;)[Lcom/allegion/accesssdk/models/BLERight;", "initialize", "", "notifyDelegateOfError", "rightsDelegate", "Lcom/allegion/accesssdk/delegates/RetrieveRightsDelegate;", "error", "Lcom/allegion/accesssdk/exceptions/MobileAccessException;", "notifyDelegateOfSuccess", "response", "Lcom/allegion/accesssdk/models/responses/RetrieveRightsResponse;", "removeLegacyData", "retrieveRights", "request", "Lcom/allegion/accesssdk/models/requests/RetrieveRightsRequest;", "completion", "retrieveRightsFromCache", "()[Lcom/allegion/accesssdk/models/BLEConnectedAccountRight;", "retrieveRightsFromNetwork", "transitionToIdle", "originalException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "transitionToRetrievingAccessRightsIfValid", "transitionToState", "state", "Lcom/allegion/accesssdk/enums/MobileAccessBLEState;", "uninitialize", "Companion", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRightsManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RightsManager.kt\ncom/allegion/accesssdk/managers/RightsManager\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,310:1\n37#2,2:311\n37#2,2:317\n11065#3:313\n11400#3,3:314\n*S KotlinDebug\n*F\n+ 1 RightsManager.kt\ncom/allegion/accesssdk/managers/RightsManager\n*L\n188#1:311,2\n197#1:317,2\n192#1:313\n192#1:314,3\n*E\n"})
public final class RightsManager implements InitializableRightsManagement {

    @NotNull
    public static final String ANALYTIC_TAG = "RightsManager";

    @NotNull
    private final InitializableAccountManagement accountManager;

    @NotNull
    private final IAlEventTracker analyticsProvider;

    @NotNull
    private final BLEConnectedAccountRightPersistence bleRightsPersister;

    @NotNull
    private final RightsProvidable rightsProvidable;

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

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.RightsManager$executeRetrieveRightsFromNetwork$1, reason: invalid class name */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.RightsManager", f = "RightsManager.kt", i = {0}, l = {169}, m = "executeRetrieveRightsFromNetwork", n = {"this"}, s = {"L$0"})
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
            return RightsManager.this.executeRetrieveRightsFromNetwork(null, this);
        }
    }

    public RightsManager(@NotNull RightsManagerDependenciesAssembly rightsManagerDependenciesAssembly) {
        Intrinsics.checkNotNullParameter(rightsManagerDependenciesAssembly, "dependencies");
        this.rightsProvidable = rightsManagerDependenciesAssembly.getRightsProvidable();
        this.bleRightsPersister = rightsManagerDependenciesAssembly.getBleRightsPersister();
        this.analyticsProvider = rightsManagerDependenciesAssembly.getAnalyticsProvider().track();
        this.stateManager = rightsManagerDependenciesAssembly.getStateManager();
        this.accountManager = rightsManagerDependenciesAssembly.getAccountManager();
    }

    @Override // com.allegion.accesssdk.interfaces.Initializable
    public void initialize() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "initialize", null, 2, null);
        try {
            this.bleRightsPersister.readBLEConnectedAccountRightsFromPersistentStorage();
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
        this.bleRightsPersister.clear();
        LoggingUtility.Companion.logMethodExit$default(companion, "uninitialize", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.Initializable
    public void removeLegacyData() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "removeLegacyData", null, 2, null);
        this.bleRightsPersister.removeLegacyData();
        LoggingUtility.Companion.logMethodExit$default(companion, "removeLegacyData", null, null, 6, null);
    }

    @Override // com.allegion.accesssdk.interfaces.RightsManagement
    public synchronized void retrieveRights(@NotNull RetrieveRightsRequest request, @NotNull RetrieveRightsDelegate completion) {
        try {
            Intrinsics.checkNotNullParameter(request, "request");
            Intrinsics.checkNotNullParameter(completion, "completion");
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "retrieveRights", null, 2, null);
            transitionToRetrievingAccessRightsIfValid();
            ConnectedAccount selectedConnectedAccount = this.accountManager.getSelectedConnectedAccount();
            UUID id = selectedConnectedAccount != null ? selectedConnectedAccount.getID() : null;
            if (id == null) {
                AlLog.e("An attempt was made to retrieve rights without a selected connected account", new Object[0]);
                Exception exc = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.retrieve_ble_rights_failed_error_description), companion2.getString(R.string.not_authenticated_failure_reason), companion2.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
                this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_RIGHTS_FAILURE_ACTION, new Pair("Description", "The SDK has not selected a connected account prior to a request to retrieve rights"));
                transitionToIdle(mobileAccessException);
                throw mobileAccessException;
            }
            int i = WhenMappings.$EnumSwitchMapping$0[request.getCacheBehavior().ordinal()];
            if (i == 1) {
                notifyDelegateOfSuccess(completion, new RetrieveRightsResponse(filterRightsByConnectedAccountID(retrieveRightsFromCache(), id)));
                transitionToIdle$default(this, null, 1, null);
                LoggingUtility.Companion.logMethodExit$default(companion, "retrieveRights", null, null, 6, null);
            } else if (i == 2) {
                retrieveRightsFromNetwork(id, completion);
            } else if (i == 3) {
                BLERight[] bLERightArrFilterRightsByConnectedAccountID = filterRightsByConnectedAccountID(retrieveRightsFromCache(), id);
                if (bLERightArrFilterRightsByConnectedAccountID.length == 0) {
                    retrieveRightsFromNetwork(id, completion);
                } else {
                    notifyDelegateOfSuccess(completion, new RetrieveRightsResponse(bLERightArrFilterRightsByConnectedAccountID));
                    transitionToIdle$default(this, null, 1, null);
                    LoggingUtility.Companion.logMethodExit$default(companion, "retrieveRights", null, null, 6, null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void retrieveRightsFromNetwork(UUID connectedAccountID, RetrieveRightsDelegate completion) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            objectRef.element = this.accountManager.retrieveAccount().getAccountID();
            BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getDefault()), (CoroutineContext) null, (CoroutineStart) null, new C00691(objectRef, connectedAccountID, completion, null), 3, (Object) null);
        } catch (Exception e) {
            AlLog.e("An attempt was made to retrieve rights without account details", new Object[0]);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_RIGHTS_FAILURE_ACTION, new Pair("Description", "The SDK failed to retrieve account prior to a request to retrieve rights"));
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.retrieve_ble_rights_failed_error_description), companion.getString(R.string.not_authenticated_failure_reason), companion.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
            transitionToIdle(mobileAccessException);
            throw mobileAccessException;
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.RightsManager$retrieveRightsFromNetwork$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.RightsManager$retrieveRightsFromNetwork$1", f = "RightsManager.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    static final class C00691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<UUID> $accountID;
        final /* synthetic */ RetrieveRightsDelegate $completion;
        final /* synthetic */ UUID $connectedAccountID;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00691(Ref.ObjectRef<UUID> objectRef, UUID uuid, RetrieveRightsDelegate retrieveRightsDelegate, Continuation<? super C00691> continuation) {
            super(2, continuation);
            this.$accountID = objectRef;
            this.$connectedAccountID = uuid;
            this.$completion = retrieveRightsDelegate;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return RightsManager.this.new C00691(this.$accountID, this.$connectedAccountID, this.$completion, continuation);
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
                    RightsManager rightsManager = RightsManager.this;
                    Object obj2 = this.$accountID.element;
                    if (obj2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("accountID");
                        uuid = null;
                    } else {
                        uuid = (UUID) obj2;
                    }
                    this.label = 1;
                    obj = rightsManager.executeRetrieveRightsFromNetwork(uuid, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                RightsManager.this.notifyDelegateOfSuccess(this.$completion, new RetrieveRightsResponse(RightsManager.this.filterRightsByConnectedAccountID((BLEConnectedAccountRight[]) obj, this.$connectedAccountID)));
            } catch (MobileAccessException e) {
                AlLog.e("Failed to retrieve rights from server", new Object[0]);
                RightsManager.this.analyticsProvider.failureEvent(RightsManager.ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_RIGHTS_FAILURE_ACTION, new Pair("Description", "The SDK failed to retrieve rights from server"));
                RightsManager.this.notifyDelegateOfError(this.$completion, e);
            }
            try {
                RightsManager.transitionToIdle$default(RightsManager.this, null, 1, null);
            } catch (MobileAccessException e2) {
                RightsManager.this.notifyDelegateOfError(this.$completion, e2);
            }
            LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "retrieveRights", null, null, 6, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object executeRetrieveRightsFromNetwork(UUID uuid, Continuation<? super BLEConnectedAccountRight[]> continuation) {
        AnonymousClass1 anonymousClass1;
        BLEConnectedAccountRight[] bLEConnectedAccountRightArr;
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
        Object objRetrieveRights = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objRetrieveRights);
                RightsProvidable rightsProvidable = this.rightsProvidable;
                anonymousClass1.L$0 = this;
                anonymousClass1.label = 1;
                objRetrieveRights = rightsProvidable.retrieveRights(uuid, anonymousClass1);
                if (objRetrieveRights == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (RightsManager) anonymousClass1.L$0;
                ResultKt.throwOnFailure(objRetrieveRights);
            }
            BLEConnectedAccountRight[] bLEConnectedAccountRightArr2 = (BLEConnectedAccountRight[]) objRetrieveRights;
            ArrayList<BLEConnectedAccountRight> arrayList = new ArrayList<>();
            if (bLEConnectedAccountRightArr2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bleRights");
                bLEConnectedAccountRightArr = null;
            } else {
                bLEConnectedAccountRightArr = bLEConnectedAccountRightArr2;
            }
            CollectionsKt.addAll(arrayList, bLEConnectedAccountRightArr);
            this.bleRightsPersister.storeBLEConnectedAccountRights(arrayList);
            return bLEConnectedAccountRightArr2;
        } catch (Exception e) {
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(e, mobileAccessExceptionType, companion.getString(R.string.retrieve_ble_rights_failed_error_description), companion.getString(R.string.retrieve_rights_from_server_failed_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
    }

    private final BLEConnectedAccountRight[] retrieveRightsFromCache() {
        return (BLEConnectedAccountRight[]) this.bleRightsPersister.retrieveBLEConnectedAccountRights().toArray(new BLEConnectedAccountRight[0]);
    }

    private final void transitionToRetrievingAccessRightsIfValid() {
        transitionToState(MobileAccessBLEState.RETRIEVING_ACCESS_RIGHTS);
        if (!this.stateManager.getLocalIsInitialized()) {
            AlLog.e("An attempt was made to retrieve rights prior to initialization", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            MobileAccessException mobileAccessException = new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.retrieve_ble_rights_failed_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.initialize_the_sdk_recovery_suggestion), null, 32, null);
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_RIGHTS_FAILURE_ACTION, new Pair("Description", "The SDK was not initialized prior to a request to retrieve rights"));
            transitionToIdle(mobileAccessException);
            throw mobileAccessException;
        }
        if (this.stateManager.getLocalIsAuthenticated()) {
            return;
        }
        AlLog.e("An attempt was made to retrieve rights prior to authentication", new Object[0]);
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        MobileAccessException mobileAccessException2 = new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.retrieve_ble_rights_failed_error_description), companion2.getString(R.string.not_authenticated_failure_reason), companion2.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
        this.analyticsProvider.failureEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_RIGHTS_FAILURE_ACTION, new Pair("Description", "The SDK was not authenticated prior to a request to retrieve rights"));
        transitionToIdle(mobileAccessException2);
        throw mobileAccessException2;
    }

    static /* synthetic */ void transitionToIdle$default(RightsManager rightsManager, Exception exc, int i, Object obj) {
        if ((i & 1) != 0) {
            exc = new Exception();
        }
        rightsManager.transitionToIdle(exc);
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
            this.analyticsProvider.failureEvent(ANALYTIC_TAG, state.name(), new Pair("Description", "Already in the " + state.name() + " state."));
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.REQUESTED_OPERATION_IN_PROGRESS;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_transition_states_error_description), companion.getString(R.string.already_in_selected_state_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        if (transitionResultTransitionToState.getTransitionResult()) {
            return;
        }
        AlLog.e("Failed to transition to " + state.name() + " state.", new Object[0]);
        this.analyticsProvider.failureEvent(ANALYTIC_TAG, state.name(), new Pair("Description", "Failed to transition to the " + state.name() + " state."));
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.ILLEGAL_STATE;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.transition_to_specific_state_failed_error_description, state.name()), companion2.getString(R.string.transition_to_specific_state_failed_failure_reason, state.name()), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDelegateOfSuccess(RetrieveRightsDelegate rightsDelegate, RetrieveRightsResponse response) {
        this.analyticsProvider.successEvent(ANALYTIC_TAG, AnalyticsConstants.RETRIEVE_RIGHTS_SUCCEEDED_ACTION, new Pair("Description", "Successfully retrieved rights"));
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00681(rightsDelegate, response, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.RightsManager$notifyDelegateOfSuccess$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.RightsManager$notifyDelegateOfSuccess$1", f = "RightsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ RetrieveRightsResponse $response;
        final /* synthetic */ RetrieveRightsDelegate $rightsDelegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00681(RetrieveRightsDelegate retrieveRightsDelegate, RetrieveRightsResponse retrieveRightsResponse, Continuation<? super C00681> continuation) {
            super(2, continuation);
            this.$rightsDelegate = retrieveRightsDelegate;
            this.$response = retrieveRightsResponse;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C00681(this.$rightsDelegate, this.$response, continuation);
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
            this.$rightsDelegate.retrieveRights(this.$response);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.managers.RightsManager$notifyDelegateOfError$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.managers.RightsManager$notifyDelegateOfError$1", f = "RightsManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ MobileAccessException $error;
        final /* synthetic */ RetrieveRightsDelegate $rightsDelegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00671(RetrieveRightsDelegate retrieveRightsDelegate, MobileAccessException mobileAccessException, Continuation<? super C00671> continuation) {
            super(2, continuation);
            this.$rightsDelegate = retrieveRightsDelegate;
            this.$error = mobileAccessException;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C00671(this.$rightsDelegate, this.$error, continuation);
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
            this.$rightsDelegate.retrieveRights(this.$error);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyDelegateOfError(RetrieveRightsDelegate rightsDelegate, MobileAccessException error) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00671(rightsDelegate, error, null), 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BLERight[] filterRightsByConnectedAccountID(BLEConnectedAccountRight[] rights, UUID connectedAccountID) {
        ArrayList arrayList = new ArrayList(rights.length);
        for (BLEConnectedAccountRight bLEConnectedAccountRight : rights) {
            arrayList.add(Intrinsics.areEqual(bLEConnectedAccountRight.getConnectedAccountID(), connectedAccountID) ? bLEConnectedAccountRight.getBleRight() : null);
        }
        return (BLERight[]) CollectionsKt.filterNotNull(arrayList).toArray(new BLERight[0]);
    }
}
