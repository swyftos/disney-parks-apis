package com.couchbase.lite.internal;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.couchbase.lite.AbstractReplicatorConfiguration;
import com.couchbase.lite.CommonFlowsKt;
import com.couchbase.lite.CouchbaseLiteError;
import com.couchbase.lite.CouchbaseLiteException;
import com.couchbase.lite.LogDomain;
import com.couchbase.lite.Replicator;
import com.couchbase.lite.ReplicatorActivityLevel;
import com.couchbase.lite.ReplicatorChange;
import com.couchbase.lite.ReplicatorConfiguration;
import com.couchbase.lite.ReplicatorProgress;
import com.couchbase.lite.ReplicatorStatus;
import com.couchbase.lite.WorkManagerReplicatorConfiguration;
import com.couchbase.lite.WorkManagerReplicatorFactory;
import com.couchbase.lite.internal.logging.Log;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: ReplicatorWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0011\u0010\u000f\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011J\u0012\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0002\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, d2 = {"Lcom/couchbase/lite/internal/ReplicatorWorker;", "Landroidx/work/CoroutineWorker;", "appContext", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "buildData", "Landroidx/work/Data;", "tag", "", "status", "Lcom/couchbase/lite/ReplicatorStatus;", "err", "", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFactory", "Lcom/couchbase/lite/WorkManagerReplicatorFactory;", "factoryClass", "Companion", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ReplicatorWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KEY_REPLICATION_ACTIVITY_LEVEL = "com.couchbase.mobile.android.replicator.ACTIVITY_LEVEL";
    public static final String KEY_REPLICATION_COMPLETED = "com.couchbase.mobile.android.replicator.progress.COMPLETED";
    public static final String KEY_REPLICATION_ERROR_CODE = "com.couchbase.mobile.android.replicator.error.CODE";
    public static final String KEY_REPLICATION_ERROR_MESSAGE = "com.couchbase.mobile.android.replicator.error.MESSAGE";
    public static final String KEY_REPLICATION_TOTAL = "com.couchbase.mobile.android.replicator.progress.TOTAL";
    public static final String KEY_REPLICATOR = "com.couchbase.mobile.android.replicator.ID";
    private static final Map<String, ReplicatorActivityLevel> activityLevelFromString;
    private static final List<ReplicatorActivityLevel> stopStates;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplicatorWorker(Context appContext, WorkerParameters params) {
        super(appContext, params);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v7, types: [T, com.couchbase.lite.Replicator] */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.String] */
    @Override // androidx.work.CoroutineWorker
    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        ReplicatorConfiguration config;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            String string = getInputData().getString(KEY_REPLICATOR);
            LogDomain logDomain = LogDomain.REPLICATOR;
            Log.i(logDomain, "Background replicator " + string + " started");
            WorkManagerReplicatorFactory factory = getFactory(string);
            objectRef2.element = factory.getTag();
            Log.i(logDomain, "Background replicator " + string + " has tag: " + ((String) objectRef2.element));
            WorkManagerReplicatorConfiguration config2 = factory.getConfig();
            try {
                if (config2 == null || (config = config2.getConfig()) == null) {
                    throw new IllegalArgumentException("Could not get configuration from factory");
                }
                config.setContinuous(false);
                config.setHeartbeat(AbstractReplicatorConfiguration.DISABLE_HEARTBEAT);
                config.setMaxAttempts(1);
                config.setMaxAttemptWaitTime(1);
                ?? replicator = new Replicator(config);
                objectRef.element = replicator;
                Flow flowReplicatorChangesFlow$default = CommonFlowsKt.replicatorChangesFlow$default(replicator, null, 1, null);
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                BuildersKt__BuildersKt.runBlocking$default(null, new AnonymousClass2(objectRef, objectRef2, flowReplicatorChangesFlow$default, booleanRef, this, null), 1, null);
                Log.i(logDomain, "Background replicator " + ((String) objectRef2.element) + " finished " + booleanRef.element);
                ListenableWorker.Result resultSuccess = booleanRef.element ? ListenableWorker.Result.success() : ListenableWorker.Result.failure();
                Intrinsics.checkNotNull(resultSuccess);
                Replicator replicator2 = (Replicator) objectRef.element;
                if (replicator2 != null) {
                    replicator2.stop();
                }
                return resultSuccess;
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Throwable th3 = th;
        try {
            setProgressAsync(buildData((String) objectRef2.element, th3));
            Log.w(LogDomain.REPLICATOR, "Background replicator " + ((String) objectRef2.element) + " failed", th3);
            ListenableWorker.Result resultFailure = ListenableWorker.Result.failure();
            Intrinsics.checkNotNull(resultFailure);
            return resultFailure;
        } finally {
            Replicator replicator3 = (Replicator) objectRef.element;
            if (replicator3 != null) {
                replicator3.stop();
            }
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.internal.ReplicatorWorker$doWork$2, reason: invalid class name */
    /* JADX INFO: compiled from: ReplicatorWorker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.couchbase.lite.internal.ReplicatorWorker$doWork$2", f = "ReplicatorWorker.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Flow<ReplicatorChange> $flow;
        final /* synthetic */ Ref.BooleanRef $ok;
        final /* synthetic */ Ref.ObjectRef<Replicator> $repl;
        final /* synthetic */ Ref.ObjectRef<String> $tag;
        int label;
        final /* synthetic */ ReplicatorWorker this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<Replicator> objectRef, Ref.ObjectRef<String> objectRef2, Flow<ReplicatorChange> flow, Ref.BooleanRef booleanRef, ReplicatorWorker replicatorWorker, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$repl = objectRef;
            this.$tag = objectRef2;
            this.$flow = flow;
            this.$ok = booleanRef;
            this.this$0 = replicatorWorker;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$repl, this.$tag, this.$flow, this.$ok, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$repl.element.start();
                Log.i(LogDomain.REPLICATOR, "Background replicator " + this.$tag.element + " started");
                Flow flowTakeWhile = FlowKt.takeWhile(FlowKt.onEach(this.$flow, new AnonymousClass1(this.$tag, this.$ok, this.this$0, null)), new C01192(null));
                FlowCollector flowCollector = new FlowCollector() { // from class: com.couchbase.lite.internal.ReplicatorWorker.doWork.2.3
                    public final Object emit(ReplicatorChange replicatorChange, Continuation<? super Unit> continuation) {
                        return Unit.INSTANCE;
                    }

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ReplicatorChange) obj2, (Continuation<? super Unit>) continuation);
                    }
                };
                this.label = 1;
                if (flowTakeWhile.collect(flowCollector, this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.couchbase.lite.internal.ReplicatorWorker$doWork$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: ReplicatorWorker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "change", "Lcom/couchbase/lite/ReplicatorChange;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.couchbase.lite.internal.ReplicatorWorker$doWork$2$1", f = "ReplicatorWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class AnonymousClass1 extends SuspendLambda implements Function2<ReplicatorChange, Continuation<? super Unit>, Object> {
            final /* synthetic */ Ref.BooleanRef $ok;
            final /* synthetic */ Ref.ObjectRef<String> $tag;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ReplicatorWorker this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(Ref.ObjectRef<String> objectRef, Ref.BooleanRef booleanRef, ReplicatorWorker replicatorWorker, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$tag = objectRef;
                this.$ok = booleanRef;
                this.this$0 = replicatorWorker;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$tag, this.$ok, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ReplicatorChange replicatorChange, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(replicatorChange, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ReplicatorStatus status = ((ReplicatorChange) this.L$0).getStatus();
                Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
                Log.i(LogDomain.REPLICATOR, "Background replicator " + this.$tag.element + " changed state: " + status);
                Ref.BooleanRef booleanRef = this.$ok;
                booleanRef.element = booleanRef.element && status.getError() == null;
                ReplicatorWorker replicatorWorker = this.this$0;
                replicatorWorker.setProgressAsync(replicatorWorker.buildData(this.$tag.element, status));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.couchbase.lite.internal.ReplicatorWorker$doWork$2$2, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: ReplicatorWorker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "change", "Lcom/couchbase/lite/ReplicatorChange;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "com.couchbase.lite.internal.ReplicatorWorker$doWork$2$2", f = "ReplicatorWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C01192 extends SuspendLambda implements Function2<ReplicatorChange, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C01192(Continuation<? super C01192> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C01192 c01192 = new C01192(continuation);
                c01192.L$0 = obj;
                return c01192;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ReplicatorChange replicatorChange, Continuation<? super Boolean> continuation) {
                return ((C01192) create(replicatorChange, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!ReplicatorWorker.INSTANCE.getStopStates().contains(((ReplicatorChange) this.L$0).getStatus().getActivityLevel()));
            }
        }
    }

    private final WorkManagerReplicatorFactory getFactory(String factoryClass) {
        if (factoryClass == null) {
            throw new IllegalArgumentException("Factory class name is null");
        }
        try {
            Object objNewInstance = Class.forName(factoryClass).getDeclaredConstructor(null).newInstance(null);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type com.couchbase.lite.WorkManagerReplicatorFactory");
            return (WorkManagerReplicatorFactory) objNewInstance;
        } catch (Exception e) {
            throw new CouchbaseLiteError("Failed creating factory " + factoryClass, e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Data buildData(String tag, ReplicatorStatus status) throws Throwable {
        Data.Builder builderPutString = new Data.Builder().putString(KEY_REPLICATOR, tag).putString(KEY_REPLICATION_ACTIVITY_LEVEL, status.getActivityLevel().toString());
        Intrinsics.checkNotNullExpressionValue(builderPutString, "putString(...)");
        ReplicatorProgress progress = status.getProgress();
        builderPutString.putLong(KEY_REPLICATION_COMPLETED, progress.getCompleted()).putLong(KEY_REPLICATION_TOTAL, progress.getTotal());
        CouchbaseLiteException error = status.getError();
        if (error != null) {
            builderPutString.putInt(KEY_REPLICATION_ERROR_CODE, error.getCode()).putString(KEY_REPLICATION_ERROR_MESSAGE, error.getMessage());
        }
        Data dataBuild = builderPutString.build();
        Intrinsics.checkNotNullExpressionValue(dataBuild, "build(...)");
        return dataBuild;
    }

    private final Data buildData(String tag, Throwable err) throws Throwable {
        int code;
        String message;
        Throwable cause = err;
        while (cause != null && !(cause instanceof CouchbaseLiteException)) {
            cause = cause.getCause();
        }
        if (!(cause instanceof CouchbaseLiteException)) {
            message = err.getMessage();
            code = 10;
        } else {
            CouchbaseLiteException couchbaseLiteException = (CouchbaseLiteException) cause;
            String message2 = couchbaseLiteException.getMessage();
            code = couchbaseLiteException.getCode();
            message = message2;
        }
        Data.Builder builder = new Data.Builder();
        if (tag == null) {
            tag = "unknown";
        }
        Data.Builder builderPutInt = builder.putString(KEY_REPLICATOR, tag).putString(KEY_REPLICATION_ACTIVITY_LEVEL, ReplicatorActivityLevel.STOPPED.toString()).putInt(KEY_REPLICATION_ERROR_CODE, code);
        if (message == null || message.length() == 0) {
            message = "error";
        }
        Data dataBuild = builderPutInt.putString(KEY_REPLICATION_ERROR_MESSAGE, message).build();
        Intrinsics.checkNotNullExpressionValue(dataBuild, "build(...)");
        return dataBuild;
    }

    /* JADX INFO: compiled from: ReplicatorWorker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/couchbase/lite/internal/ReplicatorWorker$Companion;", "", "()V", "KEY_REPLICATION_ACTIVITY_LEVEL", "", "KEY_REPLICATION_COMPLETED", "KEY_REPLICATION_ERROR_CODE", "KEY_REPLICATION_ERROR_MESSAGE", "KEY_REPLICATION_TOTAL", "KEY_REPLICATOR", "activityLevelFromString", "", "Lcom/couchbase/lite/ReplicatorActivityLevel;", "getActivityLevelFromString", "()Ljava/util/Map;", "stopStates", "", "getStopStates", "()Ljava/util/List;", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<ReplicatorActivityLevel> getStopStates() {
            return ReplicatorWorker.stopStates;
        }

        public final Map<String, ReplicatorActivityLevel> getActivityLevelFromString() {
            return ReplicatorWorker.activityLevelFromString;
        }
    }

    static {
        ReplicatorActivityLevel replicatorActivityLevel = ReplicatorActivityLevel.OFFLINE;
        ReplicatorActivityLevel replicatorActivityLevel2 = ReplicatorActivityLevel.IDLE;
        ReplicatorActivityLevel replicatorActivityLevel3 = ReplicatorActivityLevel.STOPPED;
        stopStates = CollectionsKt.listOf((Object[]) new ReplicatorActivityLevel[]{replicatorActivityLevel, replicatorActivityLevel2, replicatorActivityLevel3});
        Pair pair = TuplesKt.to(replicatorActivityLevel3.toString(), replicatorActivityLevel3);
        Pair pair2 = TuplesKt.to(replicatorActivityLevel.toString(), replicatorActivityLevel);
        ReplicatorActivityLevel replicatorActivityLevel4 = ReplicatorActivityLevel.CONNECTING;
        Pair pair3 = TuplesKt.to(replicatorActivityLevel4.toString(), replicatorActivityLevel4);
        Pair pair4 = TuplesKt.to(replicatorActivityLevel2.toString(), replicatorActivityLevel2);
        ReplicatorActivityLevel replicatorActivityLevel5 = ReplicatorActivityLevel.BUSY;
        activityLevelFromString = MapsKt.mapOf(pair, pair2, pair3, pair4, TuplesKt.to(replicatorActivityLevel5.toString(), replicatorActivityLevel5));
    }
}
