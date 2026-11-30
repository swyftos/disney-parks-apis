package com.go.disney.disneycruise.athome.vendomatic;

import android.content.Context;
import android.content.Intent;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import com.go.disney.disneycruise.vendomatic.VendomaticApiClient;
import com.go.disney.flutter.managers.FlutterEngineManager;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: VendomaticWorker.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fBI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0016\u001a\u00020\u0017H\u0096@¢\u0006\u0002\u0010\u0018J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u001aH\u0002J\b\u0010\u001d\u001a\u00020\u001aH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticWorker;", "Landroidx/work/CoroutineWorker;", "appContext", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "vendomaticApiClient", "Lcom/go/disney/disneycruise/vendomatic/VendomaticApiClient;", "vendomaticConfigEnvironment", "Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticConfigEnvironment;", "vendomaticErrorConfigEnvironment", "Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticErrorConfigEnvironment;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "flutterManager", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/go/disney/disneycruise/vendomatic/VendomaticApiClient;Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticConfigEnvironment;Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticErrorConfigEnvironment;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/flutter/managers/FlutterEngineManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "localBroadcastManager", "Landroidx/localbroadcastmanager/content/LocalBroadcastManager;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchVendomaticConfigSettings", "", "validateFlutterStatus", "fetchVendomaticErrorSettings", "notifyVendomaticFetchingFinished", "Companion", "Factory", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class VendomaticWorker extends CoroutineWorker {
    public static final String VENDOMATIC_FETCH_EXECUTED = "vendomatic_fetch_executed";
    private final AtHomeConfigPreference atHomeConfigPreference;
    private final CoroutineDispatcher dispatcher;
    private final FlutterEngineManager flutterManager;
    private final LocalBroadcastManager localBroadcastManager;
    private final VendomaticApiClient vendomaticApiClient;
    private final VendomaticConfigEnvironment vendomaticConfigEnvironment;
    private final VendomaticErrorConfigEnvironment vendomaticErrorConfigEnvironment;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: VendomaticWorker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker", f = "VendomaticWorker.kt", i = {}, l = {35}, m = "doWork", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VendomaticWorker.this.doWork(this);
        }
    }

    public /* synthetic */ VendomaticWorker(Context context, WorkerParameters workerParameters, VendomaticApiClient vendomaticApiClient, VendomaticConfigEnvironment vendomaticConfigEnvironment, VendomaticErrorConfigEnvironment vendomaticErrorConfigEnvironment, AtHomeConfigPreference atHomeConfigPreference, FlutterEngineManager flutterEngineManager, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, workerParameters, vendomaticApiClient, vendomaticConfigEnvironment, vendomaticErrorConfigEnvironment, atHomeConfigPreference, flutterEngineManager, (i & 128) != 0 ? Dispatchers.getIO() : coroutineDispatcher);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VendomaticWorker(Context appContext, WorkerParameters workerParams, VendomaticApiClient vendomaticApiClient, VendomaticConfigEnvironment vendomaticConfigEnvironment, VendomaticErrorConfigEnvironment vendomaticErrorConfigEnvironment, AtHomeConfigPreference atHomeConfigPreference, FlutterEngineManager flutterManager, CoroutineDispatcher dispatcher) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        Intrinsics.checkNotNullParameter(vendomaticApiClient, "vendomaticApiClient");
        Intrinsics.checkNotNullParameter(vendomaticConfigEnvironment, "vendomaticConfigEnvironment");
        Intrinsics.checkNotNullParameter(vendomaticErrorConfigEnvironment, "vendomaticErrorConfigEnvironment");
        Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
        Intrinsics.checkNotNullParameter(flutterManager, "flutterManager");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.vendomaticApiClient = vendomaticApiClient;
        this.vendomaticConfigEnvironment = vendomaticConfigEnvironment;
        this.vendomaticErrorConfigEnvironment = vendomaticErrorConfigEnvironment;
        this.atHomeConfigPreference = atHomeConfigPreference;
        this.flutterManager = flutterManager;
        this.dispatcher = dispatcher;
        LocalBroadcastManager localBroadcastManager = LocalBroadcastManager.getInstance(appContext);
        Intrinsics.checkNotNullExpressionValue(localBroadcastManager, "getInstance(...)");
        this.localBroadcastManager = localBroadcastManager;
    }

    /* JADX INFO: renamed from: com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker$doWork$2, reason: invalid class name */
    /* JADX INFO: compiled from: VendomaticWorker.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00070\u0001¢\u0006\u0002\b\u0002*\u00020\u0003H\n"}, d2 = {"<anonymous>", "Landroidx/work/ListenableWorker$Result;", "Lkotlin/jvm/internal/EnhancedNullability;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker$doWork$2", f = "VendomaticWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return VendomaticWorker.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ListenableWorker.Result> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                VendomaticWorker.this.fetchVendomaticConfigSettings();
                return ListenableWorker.Result.success();
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objWithContext = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcher = this.dispatcher;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            anonymousClass1.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcher, anonymousClass2, anonymousClass1);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchVendomaticConfigSettings() {
        this.vendomaticApiClient.getConfiguration(this.vendomaticConfigEnvironment, new VendomaticApiClient.Callback() { // from class: com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker.fetchVendomaticConfigSettings.1
            @Override // com.go.disney.disneycruise.vendomatic.VendomaticApiClient.Callback
            public void onSuccess(Map<String, String> settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                VendomaticWorker.this.atHomeConfigPreference.putSettings(settings);
                VendomaticWorker.this.atHomeConfigPreference.setVendomaticFetchSuccessful(true);
                VendomaticWorker.this.fetchVendomaticErrorSettings();
                VendomaticWorker.this.validateFlutterStatus();
            }

            @Override // com.go.disney.disneycruise.vendomatic.VendomaticApiClient.Callback
            public void onFailure() {
                VendomaticWorker.this.fetchVendomaticErrorSettings();
                VendomaticWorker.this.validateFlutterStatus();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void validateFlutterStatus() {
        if (this.atHomeConfigPreference.isFlutterSupportEnabled()) {
            FlutterEngineManager flutterEngineManager = this.flutterManager;
            Context applicationContext = getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            flutterEngineManager.warmUpDefaultEngine(applicationContext);
            return;
        }
        this.flutterManager.tearDownDefaultEngine();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fetchVendomaticErrorSettings() {
        this.vendomaticApiClient.getConfiguration(this.vendomaticErrorConfigEnvironment, new VendomaticApiClient.Callback() { // from class: com.go.disney.disneycruise.athome.vendomatic.VendomaticWorker.fetchVendomaticErrorSettings.1
            @Override // com.go.disney.disneycruise.vendomatic.VendomaticApiClient.Callback
            public void onSuccess(Map<String, String> settings) {
                Intrinsics.checkNotNullParameter(settings, "settings");
                VendomaticWorker.this.atHomeConfigPreference.putSettings(settings);
                VendomaticWorker.this.notifyVendomaticFetchingFinished();
            }

            @Override // com.go.disney.disneycruise.vendomatic.VendomaticApiClient.Callback
            public void onFailure() {
                VendomaticWorker.this.notifyVendomaticFetchingFinished();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyVendomaticFetchingFinished() {
        Intent intent = new Intent(VENDOMATIC_FETCH_EXECUTED);
        intent.putExtra(VENDOMATIC_FETCH_EXECUTED, true);
        this.localBroadcastManager.sendBroadcast(intent);
    }

    /* JADX INFO: compiled from: VendomaticWorker.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticWorker$Factory;", "Lcom/go/disney/disneycruise/factories/ListenableWorkerFactory;", "vendomaticApiClient", "Lcom/go/disney/disneycruise/vendomatic/VendomaticApiClient;", "vendomaticConfigEnvironment", "Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticConfigEnvironment;", "vendomaticErrorConfigEnvironment", "Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticErrorConfigEnvironment;", "atHomeConfigPreference", "Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;", "flutterManager", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "<init>", "(Lcom/go/disney/disneycruise/vendomatic/VendomaticApiClient;Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticConfigEnvironment;Lcom/go/disney/disneycruise/athome/vendomatic/VendomaticErrorConfigEnvironment;Lcom/go/disney/disneycruise/athome/vendomatic/AtHomeConfigPreference;Lcom/go/disney/flutter/managers/FlutterEngineManager;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Landroidx/work/ListenableWorker;", "appContext", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "dcl-athome_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory implements ListenableWorkerFactory {
        public static final int $stable = 8;
        private final AtHomeConfigPreference atHomeConfigPreference;
        private final FlutterEngineManager flutterManager;
        private final VendomaticApiClient vendomaticApiClient;
        private final VendomaticConfigEnvironment vendomaticConfigEnvironment;
        private final VendomaticErrorConfigEnvironment vendomaticErrorConfigEnvironment;

        @Inject
        public Factory(VendomaticApiClient vendomaticApiClient, VendomaticConfigEnvironment vendomaticConfigEnvironment, VendomaticErrorConfigEnvironment vendomaticErrorConfigEnvironment, AtHomeConfigPreference atHomeConfigPreference, FlutterEngineManager flutterManager) {
            Intrinsics.checkNotNullParameter(vendomaticApiClient, "vendomaticApiClient");
            Intrinsics.checkNotNullParameter(vendomaticConfigEnvironment, "vendomaticConfigEnvironment");
            Intrinsics.checkNotNullParameter(vendomaticErrorConfigEnvironment, "vendomaticErrorConfigEnvironment");
            Intrinsics.checkNotNullParameter(atHomeConfigPreference, "atHomeConfigPreference");
            Intrinsics.checkNotNullParameter(flutterManager, "flutterManager");
            this.vendomaticApiClient = vendomaticApiClient;
            this.vendomaticConfigEnvironment = vendomaticConfigEnvironment;
            this.vendomaticErrorConfigEnvironment = vendomaticErrorConfigEnvironment;
            this.atHomeConfigPreference = atHomeConfigPreference;
            this.flutterManager = flutterManager;
        }

        @Override // com.go.disney.disneycruise.factories.ListenableWorkerFactory
        public ListenableWorker create(Context appContext, WorkerParameters params) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(params, "params");
            return new VendomaticWorker(appContext, params, this.vendomaticApiClient, this.vendomaticConfigEnvironment, this.vendomaticErrorConfigEnvironment, this.atHomeConfigPreference, this.flutterManager, null, 128, null);
        }
    }
}
