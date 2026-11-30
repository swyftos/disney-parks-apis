package com.couchbase.lite.internal;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.f;
import androidx.work.z;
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
import com.couchbase.lite.internal.core.C4Constants;
import com.couchbase.lite.internal.logging.Log;
import com.disney.id.android.uxproxy.UXProxyConstants;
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
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import po0.i;
import po0.j;
import po0.k;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0011\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0011\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u0016H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"}, d2 = {"Lcom/couchbase/lite/internal/ReplicatorWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", UXProxyConstants.FlowControl.PARAMS_KEY, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", C4Constants.LogDomain.DEFAULT, "factoryClass", "Lcom/couchbase/lite/WorkManagerReplicatorFactory;", "getFactory", "(Ljava/lang/String;)Lcom/couchbase/lite/WorkManagerReplicatorFactory;", "tag", "Lcom/couchbase/lite/ReplicatorStatus;", UXProxyConstants.SemanticAction.STATUS_KEY, "Landroidx/work/f;", "buildData", "(Ljava/lang/String;Lcom/couchbase/lite/ReplicatorStatus;)Landroidx/work/f;", C4Constants.LogDomain.DEFAULT, "err", "(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/work/f;", "Landroidx/work/z$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ReplicatorWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String KEY_REPLICATION_ACTIVITY_LEVEL = "com.couchbase.mobile.android.replicator.ACTIVITY_LEVEL";

    @NotNull
    public static final String KEY_REPLICATION_COMPLETED = "com.couchbase.mobile.android.replicator.progress.COMPLETED";

    @NotNull
    public static final String KEY_REPLICATION_ERROR_CODE = "com.couchbase.mobile.android.replicator.error.CODE";

    @NotNull
    public static final String KEY_REPLICATION_ERROR_MESSAGE = "com.couchbase.mobile.android.replicator.error.MESSAGE";

    @NotNull
    public static final String KEY_REPLICATION_TOTAL = "com.couchbase.mobile.android.replicator.progress.TOTAL";

    @NotNull
    public static final String KEY_REPLICATOR = "com.couchbase.mobile.android.replicator.ID";

    @NotNull
    private static final Map<String, ReplicatorActivityLevel> activityLevelFromString;

    @NotNull
    private static final List<ReplicatorActivityLevel> stopStates;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/couchbase/lite/internal/ReplicatorWorker$Companion;", C4Constants.LogDomain.DEFAULT, "()V", "KEY_REPLICATION_ACTIVITY_LEVEL", C4Constants.LogDomain.DEFAULT, "KEY_REPLICATION_COMPLETED", "KEY_REPLICATION_ERROR_CODE", "KEY_REPLICATION_ERROR_MESSAGE", "KEY_REPLICATION_TOTAL", "KEY_REPLICATOR", "activityLevelFromString", C4Constants.LogDomain.DEFAULT, "Lcom/couchbase/lite/ReplicatorActivityLevel;", "getActivityLevelFromString", "()Ljava/util/Map;", "stopStates", C4Constants.LogDomain.DEFAULT, "getStopStates", "()Ljava/util/List;", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 1, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Map<String, ReplicatorActivityLevel> getActivityLevelFromString() {
            return ReplicatorWorker.activityLevelFromString;
        }

        @NotNull
        public final List<ReplicatorActivityLevel> getStopStates() {
            return ReplicatorWorker.stopStates;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.couchbase.lite.internal.ReplicatorWorker$doWork$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.couchbase.lite.internal.ReplicatorWorker$doWork$2", f = "ReplicatorWorker.kt", i = {}, l = {154}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ i<ReplicatorChange> $flow;
        final /* synthetic */ Ref.BooleanRef $ok;
        final /* synthetic */ Ref.ObjectRef<Replicator> $repl;
        final /* synthetic */ Ref.ObjectRef<String> $tag;
        int label;
        final /* synthetic */ ReplicatorWorker this$0;

        /* JADX INFO: renamed from: com.couchbase.lite.internal.ReplicatorWorker$doWork$2$1, reason: invalid class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "change", "Lcom/couchbase/lite/ReplicatorChange;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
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

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$tag, this.$ok, this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Nullable
            public final Object invoke(@NotNull ReplicatorChange replicatorChange, @Nullable Continuation<? super Unit> continuation) {
                return create(replicatorChange, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ReplicatorStatus status = ((ReplicatorChange) this.L$0).getStatus();
                Intrinsics.checkNotNullExpressionValue(status, "getStatus(...)");
                Log.i(LogDomain.REPLICATOR, "Background replicator " + ((String) this.$tag.element) + " changed state: " + status);
                Ref.BooleanRef booleanRef = this.$ok;
                booleanRef.element = booleanRef.element && status.getError() == null;
                ReplicatorWorker replicatorWorker = this.this$0;
                replicatorWorker.setProgressAsync(replicatorWorker.buildData((String) this.$tag.element, status));
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.couchbase.lite.internal.ReplicatorWorker$doWork$2$2, reason: invalid class name and collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", C4Constants.LogDomain.DEFAULT, "change", "Lcom/couchbase/lite/ReplicatorChange;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        @DebugMetadata(c = "com.couchbase.lite.internal.ReplicatorWorker$doWork$2$2", f = "ReplicatorWorker.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00072 extends SuspendLambda implements Function2<ReplicatorChange, Continuation<? super Boolean>, Object> {
            /* synthetic */ Object L$0;
            int label;

            C00072(Continuation<? super C00072> continuation) {
                super(2, continuation);
            }

            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                C00072 c00072 = new C00072(continuation);
                c00072.L$0 = obj;
                return c00072;
            }

            @Nullable
            public final Object invoke(@NotNull ReplicatorChange replicatorChange, @Nullable Continuation<? super Boolean> continuation) {
                return create(replicatorChange, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(!ReplicatorWorker.INSTANCE.getStopStates().contains(((ReplicatorChange) this.L$0).getStatus().getActivityLevel()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<Replicator> objectRef, Ref.ObjectRef<String> objectRef2, i<ReplicatorChange> iVar, Ref.BooleanRef booleanRef, ReplicatorWorker replicatorWorker, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$repl = objectRef;
            this.$tag = objectRef2;
            this.$flow = iVar;
            this.$ok = booleanRef;
            this.this$0 = replicatorWorker;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$repl, this.$tag, this.$flow, this.$ok, this.this$0, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                ((Replicator) this.$repl.element).start();
                Log.i(LogDomain.REPLICATOR, "Background replicator " + ((String) this.$tag.element) + " started");
                i iVarG0 = k.g0(k.U(this.$flow, new AnonymousClass1(this.$tag, this.$ok, this.this$0, null)), new C00072(null));
                j jVar = new j() { // from class: com.couchbase.lite.internal.ReplicatorWorker.doWork.2.3
                    @Nullable
                    public final Object emit(@NotNull ReplicatorChange replicatorChange, @NotNull Continuation<? super Unit> continuation) {
                        return Unit.INSTANCE;
                    }

                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((ReplicatorChange) obj2, (Continuation<? super Unit>) continuation);
                    }
                };
                this.label = 1;
                if (iVarG0.collect(jVar, this) == coroutine_suspended) {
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

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    static {
        ReplicatorActivityLevel replicatorActivityLevel = ReplicatorActivityLevel.OFFLINE;
        ReplicatorActivityLevel replicatorActivityLevel2 = ReplicatorActivityLevel.IDLE;
        ReplicatorActivityLevel replicatorActivityLevel3 = ReplicatorActivityLevel.STOPPED;
        stopStates = CollectionsKt.listOf(new ReplicatorActivityLevel[]{replicatorActivityLevel, replicatorActivityLevel2, replicatorActivityLevel3});
        Pair pair = TuplesKt.to(replicatorActivityLevel3.toString(), replicatorActivityLevel3);
        Pair pair2 = TuplesKt.to(replicatorActivityLevel.toString(), replicatorActivityLevel);
        ReplicatorActivityLevel replicatorActivityLevel4 = ReplicatorActivityLevel.CONNECTING;
        Pair pair3 = TuplesKt.to(replicatorActivityLevel4.toString(), replicatorActivityLevel4);
        Pair pair4 = TuplesKt.to(replicatorActivityLevel2.toString(), replicatorActivityLevel2);
        ReplicatorActivityLevel replicatorActivityLevel5 = ReplicatorActivityLevel.BUSY;
        activityLevelFromString = MapsKt.mapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to(replicatorActivityLevel5.toString(), replicatorActivityLevel5)});
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplicatorWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, UXProxyConstants.FlowControl.PARAMS_KEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final f buildData(String tag, ReplicatorStatus status) {
        f.a aVarI = new f.a().i(KEY_REPLICATOR, tag).i(KEY_REPLICATION_ACTIVITY_LEVEL, status.getActivityLevel().toString());
        Intrinsics.checkNotNullExpressionValue(aVarI, "putString(...)");
        ReplicatorProgress progress = status.getProgress();
        aVarI.h(KEY_REPLICATION_COMPLETED, progress.getCompleted()).h(KEY_REPLICATION_TOTAL, progress.getTotal());
        CouchbaseLiteException error = status.getError();
        if (error != null) {
            aVarI.g(KEY_REPLICATION_ERROR_CODE, error.getCode()).i(KEY_REPLICATION_ERROR_MESSAGE, error.getMessage());
        }
        f fVarA = aVarI.a();
        Intrinsics.checkNotNullExpressionValue(fVarA, "build(...)");
        return fVarA;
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

    @Nullable
    public Object doWork(@NotNull Continuation<? super z.a> continuation) {
        ReplicatorConfiguration config;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            String strG = getInputData().g(KEY_REPLICATOR);
            LogDomain logDomain = LogDomain.REPLICATOR;
            Log.i(logDomain, "Background replicator " + strG + " started");
            WorkManagerReplicatorFactory factory = getFactory(strG);
            objectRef2.element = factory.getTag();
            Log.i(logDomain, "Background replicator " + strG + " has tag: " + ((String) objectRef2.element));
            WorkManagerReplicatorConfiguration config2 = factory.getConfig();
            try {
                if (config2 == null || (config = config2.getConfig()) == null) {
                    throw new IllegalArgumentException("Could not get configuration from factory");
                }
                config.setContinuous(false);
                config.setHeartbeat(AbstractReplicatorConfiguration.DISABLE_HEARTBEAT);
                config.setMaxAttempts(1);
                config.setMaxAttemptWaitTime(1);
                Replicator replicator = new Replicator(config);
                objectRef.element = replicator;
                i iVarReplicatorChangesFlow$default = CommonFlowsKt.replicatorChangesFlow$default(replicator, null, 1, null);
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                kotlinx.coroutines.i.f((CoroutineContext) null, new AnonymousClass2(objectRef, objectRef2, iVarReplicatorChangesFlow$default, booleanRef, this, null), 1, (Object) null);
                Log.i(logDomain, "Background replicator " + ((String) objectRef2.element) + " finished " + booleanRef.element);
                z.a aVarD = booleanRef.element ? z.a.d() : z.a.a();
                Intrinsics.checkNotNull(aVarD);
                Replicator replicator2 = (Replicator) objectRef.element;
                if (replicator2 != null) {
                    replicator2.stop();
                }
                return aVarD;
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
            z.a aVarA = z.a.a();
            Intrinsics.checkNotNull(aVarA);
            return aVarA;
        } finally {
            Replicator replicator3 = (Replicator) objectRef.element;
            if (replicator3 != null) {
                replicator3.stop();
            }
        }
    }

    private final f buildData(String tag, Throwable err) {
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
        f.a aVar = new f.a();
        if (tag == null) {
            tag = UXProxyConstants.Telemetry.UNKNOWN_VALUE;
        }
        f.a aVarG = aVar.i(KEY_REPLICATOR, tag).i(KEY_REPLICATION_ACTIVITY_LEVEL, ReplicatorActivityLevel.STOPPED.toString()).g(KEY_REPLICATION_ERROR_CODE, code);
        if (message == null || message.length() == 0) {
            message = "error";
        }
        f fVarA = aVarG.i(KEY_REPLICATION_ERROR_MESSAGE, message).a();
        Intrinsics.checkNotNullExpressionValue(fVarA, "build(...)");
        return fVarA;
    }
}
