package com.disney.id.android;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.z;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096@¢\u0006\u0004\b\t\u0010\nR\"\u0010\f\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001a\u001a\u00020\u00198\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010!\u001a\u00020 8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/id/android/PeriodicSCALPBundlerWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/z$a;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/tracker/Tracker;", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "Lcom/disney/id/android/SWID;", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "Lcom/disney/id/android/InitializationCallbackHolder;", "initializationCallbackHolder", "Lcom/disney/id/android/InitializationCallbackHolder;", "getInitializationCallbackHolder$OneID_release", "()Lcom/disney/id/android/InitializationCallbackHolder;", "setInitializationCallbackHolder$OneID_release", "(Lcom/disney/id/android/InitializationCallbackHolder;)V", "Lcom/disney/id/android/SCALPBundle;", "oneIDSCALPBundle", "Lcom/disney/id/android/SCALPBundle;", "getOneIDSCALPBundle$OneID_release", "()Lcom/disney/id/android/SCALPBundle;", "setOneIDSCALPBundle$OneID_release", "(Lcom/disney/id/android/SCALPBundle;)V", "OneID_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PeriodicSCALPBundlerWorker extends CoroutineWorker {

    @Inject
    public InitializationCallbackHolder initializationCallbackHolder;

    @Inject
    public SCALPBundle oneIDSCALPBundle;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;

    /* JADX INFO: renamed from: com.disney.id.android.PeriodicSCALPBundlerWorker$doWork$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "Landroidx/work/z$a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Landroidx/work/z$a;"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.disney.id.android.PeriodicSCALPBundlerWorker$doWork$2", f = "PeriodicSCALPBundlerWorker.kt", i = {0}, l = {51, 59}, m = "invokeSuspend", n = {"conversationEventKey"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<p0, Continuation<? super z.a>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PeriodicSCALPBundlerWorker.this.new AnonymousClass2(continuation);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0090  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
        
            if (r14 == r0) goto L26;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            ConfigData configData;
            TrackerEventKey trackerEventKey;
            z.a aVarA;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Tracker tracker$OneID_release = PeriodicSCALPBundlerWorker.this.getTracker$OneID_release();
                    TrackerEventKey trackerEventKey2 = PeriodicSCALPBundlerWorker.this.getInitializationCallbackHolder$OneID_release().getTrackerEventKey();
                    TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(tracker$OneID_release, trackerEventKey2 != null ? trackerEventKey2.getId() : null, EventAction.LOG_GET_CONFIG_DATA, PeriodicSCALPBundlerWorker.this.getSwid$OneID_release().get(), "from(periodicworker)", null, 16, null);
                    SCALPBundle oneIDSCALPBundle$OneID_release = PeriodicSCALPBundlerWorker.this.getOneIDSCALPBundle$OneID_release();
                    this.L$0 = trackerEventKeyStartConversationEvent$default;
                    this.label = 1;
                    obj = oneIDSCALPBundle$OneID_release.loadSCALP(trackerEventKeyStartConversationEvent$default, this);
                    i = trackerEventKeyStartConversationEvent$default;
                    if (obj == coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i == 1) {
                    TrackerEventKey trackerEventKey3 = (TrackerEventKey) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    i = trackerEventKey3;
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                aVarA = ((Boolean) obj).booleanValue() ? z.a.c() : z.a.a();
                if (aVarA == null) {
                    aVarA = z.a.a();
                }
                Intrinsics.checkNotNull(aVarA);
                return aVarA;
                configData = (ConfigData) obj;
                trackerEventKey = i;
            } catch (Throwable unused) {
                configData = null;
                trackerEventKey = i;
            }
            if (configData != null) {
                SCALPBundle oneIDSCALPBundle$OneID_release2 = PeriodicSCALPBundlerWorker.this.getOneIDSCALPBundle$OneID_release();
                this.L$0 = null;
                this.label = 2;
                obj = oneIDSCALPBundle$OneID_release2.initializeBundle(trackerEventKey, configData, this);
            } else {
                aVarA = z.a.a();
            }
            Intrinsics.checkNotNull(aVarA);
            return aVarA;
        }

        public final Object invoke(p0 p0Var, Continuation<? super z.a> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicSCALPBundlerWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        OneIDDagger.getComponent().inject(this);
    }

    public Object doWork(Continuation<? super z.a> continuation) {
        return i.g(g1.c(), new AnonymousClass2(null), continuation);
    }

    public final InitializationCallbackHolder getInitializationCallbackHolder$OneID_release() {
        InitializationCallbackHolder initializationCallbackHolder = this.initializationCallbackHolder;
        if (initializationCallbackHolder != null) {
            return initializationCallbackHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("initializationCallbackHolder");
        return null;
    }

    public final SCALPBundle getOneIDSCALPBundle$OneID_release() {
        SCALPBundle sCALPBundle = this.oneIDSCALPBundle;
        if (sCALPBundle != null) {
            return sCALPBundle;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oneIDSCALPBundle");
        return null;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final void setInitializationCallbackHolder$OneID_release(InitializationCallbackHolder initializationCallbackHolder) {
        Intrinsics.checkNotNullParameter(initializationCallbackHolder, "<set-?>");
        this.initializationCallbackHolder = initializationCallbackHolder;
    }

    public final void setOneIDSCALPBundle$OneID_release(SCALPBundle sCALPBundle) {
        Intrinsics.checkNotNullParameter(sCALPBundle, "<set-?>");
        this.oneIDSCALPBundle = sCALPBundle;
    }

    public final void setSwid$OneID_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTracker$OneID_release(Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }
}
