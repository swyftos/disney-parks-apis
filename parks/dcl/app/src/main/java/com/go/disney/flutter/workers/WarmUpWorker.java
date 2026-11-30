package com.go.disney.flutter.workers;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.adobe.marketing.mobile.assurance.internal.AssuranceConstants;
import com.go.disney.disneycruise.factories.ListenableWorkerFactory;
import com.go.disney.flutter.managers.FlutterEngineManager;
import io.flutter.embedding.engine.dart.DartExecutor;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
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

/* JADX INFO: compiled from: WarmUpWorker.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000e\u0010\u000e\u001a\u00020\u000fH\u0096@¢\u0006\u0002\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/go/disney/flutter/workers/WarmUpWorker;", "Landroidx/work/CoroutineWorker;", "appContext", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "flutterManager", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "dispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/go/disney/flutter/managers/FlutterEngineManager;Lkotlinx/coroutines/CoroutineDispatcher;)V", "getFlutterManager", "()Lcom/go/disney/flutter/managers/FlutterEngineManager;", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Factory", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WarmUpWorker extends CoroutineWorker {
    private final CoroutineDispatcher dispatcher;
    private final FlutterEngineManager flutterManager;

    /* JADX INFO: renamed from: com.go.disney.flutter.workers.WarmUpWorker$doWork$1, reason: invalid class name */
    /* JADX INFO: compiled from: WarmUpWorker.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.flutter.workers.WarmUpWorker", f = "WarmUpWorker.kt", i = {}, l = {29}, m = "doWork", n = {}, s = {})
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
            return WarmUpWorker.this.doWork(this);
        }
    }

    public final FlutterEngineManager getFlutterManager() {
        return this.flutterManager;
    }

    public /* synthetic */ WarmUpWorker(Context context, WorkerParameters workerParameters, FlutterEngineManager flutterEngineManager, CoroutineDispatcher coroutineDispatcher, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, workerParameters, flutterEngineManager, (i & 8) != 0 ? Dispatchers.getMain() : coroutineDispatcher);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WarmUpWorker(Context appContext, WorkerParameters workerParams, FlutterEngineManager flutterManager, CoroutineDispatcher dispatcher) {
        super(appContext, workerParams);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerParams, "workerParams");
        Intrinsics.checkNotNullParameter(flutterManager, "flutterManager");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.flutterManager = flutterManager;
        this.dispatcher = dispatcher;
    }

    /* JADX INFO: renamed from: com.go.disney.flutter.workers.WarmUpWorker$doWork$2, reason: invalid class name */
    /* JADX INFO: compiled from: WarmUpWorker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.go.disney.flutter.workers.WarmUpWorker$doWork$2", f = "WarmUpWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return WarmUpWorker.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            FlutterEngineManager flutterManager = WarmUpWorker.this.getFlutterManager();
            Context applicationContext = WarmUpWorker.this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            flutterManager.warmUpDefaultEngine(applicationContext);
            FlutterEngineManager flutterManager2 = WarmUpWorker.this.getFlutterManager();
            Context applicationContext2 = WarmUpWorker.this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            DartExecutor.DartEntrypoint dartEntrypointCreateDefault = DartExecutor.DartEntrypoint.createDefault();
            Intrinsics.checkNotNullExpressionValue(dartEntrypointCreateDefault, "createDefault(...)");
            flutterManager2.createEngine(applicationContext2, "dcl-journey-dashboard", dartEntrypointCreateDefault, "journey-dasboard");
            FlutterEngineManager flutterManager3 = WarmUpWorker.this.getFlutterManager();
            Context applicationContext3 = WarmUpWorker.this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            DartExecutor.DartEntrypoint dartEntrypointCreateDefault2 = DartExecutor.DartEntrypoint.createDefault();
            Intrinsics.checkNotNullExpressionValue(dartEntrypointCreateDefault2, "createDefault(...)");
            flutterManager3.createEngine(applicationContext3, "dcl-contextual-dashboard", dartEntrypointCreateDefault2, "contextual-dashboard");
            FlutterEngineManager flutterManager4 = WarmUpWorker.this.getFlutterManager();
            Context applicationContext4 = WarmUpWorker.this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
            DartExecutor.DartEntrypoint dartEntrypointCreateDefault3 = DartExecutor.DartEntrypoint.createDefault();
            Intrinsics.checkNotNullExpressionValue(dartEntrypointCreateDefault3, "createDefault(...)");
            flutterManager4.createEngine(applicationContext4, "finder/search", dartEntrypointCreateDefault3, "");
            FlutterEngineManager flutterManager5 = WarmUpWorker.this.getFlutterManager();
            Context applicationContext5 = WarmUpWorker.this.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
            DartExecutor.DartEntrypoint dartEntrypointCreateDefault4 = DartExecutor.DartEntrypoint.createDefault();
            Intrinsics.checkNotNullExpressionValue(dartEntrypointCreateDefault4, "createDefault(...)");
            return Boxing.boxBoolean(flutterManager5.createEngine(applicationContext5, "screens/page", dartEntrypointCreateDefault4, "screens/page"));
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
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcher = this.dispatcher;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
            anonymousClass1.label = 1;
            if (BuildersKt.withContext(coroutineDispatcher, anonymousClass2, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ListenableWorker.Result resultSuccess = ListenableWorker.Result.success();
        Intrinsics.checkNotNullExpressionValue(resultSuccess, "success(...)");
        return resultSuccess;
    }

    /* JADX INFO: compiled from: WarmUpWorker.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/go/disney/flutter/workers/WarmUpWorker$Factory;", "Lcom/go/disney/disneycruise/factories/ListenableWorkerFactory;", "flutterManager", "Lcom/go/disney/flutter/managers/FlutterEngineManager;", "<init>", "(Lcom/go/disney/flutter/managers/FlutterEngineManager;)V", AssuranceConstants.QuickConnect.DEVICE_API_PATH_CREATE, "Landroidx/work/ListenableWorker;", "appContext", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "dcl-flutter_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Factory implements ListenableWorkerFactory {
        private final FlutterEngineManager flutterManager;

        @Inject
        public Factory(FlutterEngineManager flutterManager) {
            Intrinsics.checkNotNullParameter(flutterManager, "flutterManager");
            this.flutterManager = flutterManager;
        }

        @Override // com.go.disney.disneycruise.factories.ListenableWorkerFactory
        public ListenableWorker create(Context appContext, WorkerParameters params) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Intrinsics.checkNotNullParameter(params, "params");
            return new WarmUpWorker(appContext, params, this.flutterManager, null, 8, null);
        }
    }
}
