package com.disney.id.android;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.dagger.OneIDDagger;
import com.disney.id.android.tracker.EventAction;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import com.onetrust.otpublishers.headless.Public.Response.OTResponseCode;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: PeriodicSCALPBundlerWorker.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000e\u0010\u001f\u001a\u00020 H\u0096@¢\u0006\u0002\u0010!R\u001e\u0010\u0007\u001a\u00020\b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\r\u001a\u00020\u000e8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0013\u001a\u00020\u00148\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0019\u001a\u00020\u001a8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\""}, d2 = {"Lcom/disney/id/android/PeriodicSCALPBundlerWorker;", "Landroidx/work/CoroutineWorker;", "appContext", "Landroid/content/Context;", "workerParameters", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "initializationCallbackHolder", "Lcom/disney/id/android/InitializationCallbackHolder;", "getInitializationCallbackHolder$OneID_release", "()Lcom/disney/id/android/InitializationCallbackHolder;", "setInitializationCallbackHolder$OneID_release", "(Lcom/disney/id/android/InitializationCallbackHolder;)V", "oneIDSCALPBundle", "Lcom/disney/id/android/SCALPBundle;", "getOneIDSCALPBundle$OneID_release", "()Lcom/disney/id/android/SCALPBundle;", "setOneIDSCALPBundle$OneID_release", "(Lcom/disney/id/android/SCALPBundle;)V", "swid", "Lcom/disney/id/android/SWID;", "getSwid$OneID_release", "()Lcom/disney/id/android/SWID;", "setSwid$OneID_release", "(Lcom/disney/id/android/SWID;)V", "tracker", "Lcom/disney/id/android/tracker/Tracker;", "getTracker$OneID_release", "()Lcom/disney/id/android/tracker/Tracker;", "setTracker$OneID_release", "(Lcom/disney/id/android/tracker/Tracker;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "OneID_release"}, k = 1, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class PeriodicSCALPBundlerWorker extends CoroutineWorker {

    @Inject
    public InitializationCallbackHolder initializationCallbackHolder;

    @Inject
    public SCALPBundle oneIDSCALPBundle;

    @Inject
    public SWID swid;

    @Inject
    public Tracker tracker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PeriodicSCALPBundlerWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        OneIDDagger.getComponent().inject(this);
    }

    public final Tracker getTracker$OneID_release() {
        Tracker tracker = this.tracker;
        if (tracker != null) {
            return tracker;
        }
        Intrinsics.throwUninitializedPropertyAccessException("tracker");
        return null;
    }

    public final void setTracker$OneID_release(Tracker tracker) {
        Intrinsics.checkNotNullParameter(tracker, "<set-?>");
        this.tracker = tracker;
    }

    public final SWID getSwid$OneID_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    public final void setSwid$OneID_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final InitializationCallbackHolder getInitializationCallbackHolder$OneID_release() {
        InitializationCallbackHolder initializationCallbackHolder = this.initializationCallbackHolder;
        if (initializationCallbackHolder != null) {
            return initializationCallbackHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("initializationCallbackHolder");
        return null;
    }

    public final void setInitializationCallbackHolder$OneID_release(InitializationCallbackHolder initializationCallbackHolder) {
        Intrinsics.checkNotNullParameter(initializationCallbackHolder, "<set-?>");
        this.initializationCallbackHolder = initializationCallbackHolder;
    }

    public final SCALPBundle getOneIDSCALPBundle$OneID_release() {
        SCALPBundle sCALPBundle = this.oneIDSCALPBundle;
        if (sCALPBundle != null) {
            return sCALPBundle;
        }
        Intrinsics.throwUninitializedPropertyAccessException("oneIDSCALPBundle");
        return null;
    }

    public final void setOneIDSCALPBundle$OneID_release(SCALPBundle sCALPBundle) {
        Intrinsics.checkNotNullParameter(sCALPBundle, "<set-?>");
        this.oneIDSCALPBundle = sCALPBundle;
    }

    /* JADX INFO: renamed from: com.disney.id.android.PeriodicSCALPBundlerWorker$doWork$2, reason: invalid class name */
    /* JADX INFO: compiled from: PeriodicSCALPBundlerWorker.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Landroidx/work/ListenableWorker$Result;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, OTResponseCode.MULTI_PROFILE_DATA_PARSED_WITH_EXISTING_DATA, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
    @DebugMetadata(c = "com.disney.id.android.PeriodicSCALPBundlerWorker$doWork$2", f = "PeriodicSCALPBundlerWorker.kt", i = {0}, l = {51, 59}, m = "invokeSuspend", n = {"conversationEventKey"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object> {
        Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PeriodicSCALPBundlerWorker.this.new AnonymousClass2(continuation);
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ListenableWorker.Result> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:32:0x0094  */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        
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
            ListenableWorker.Result resultFailure;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Tracker tracker$OneID_release = PeriodicSCALPBundlerWorker.this.getTracker$OneID_release();
                    TrackerEventKey trackerEventKey2 = PeriodicSCALPBundlerWorker.this.getInitializationCallbackHolder$OneID_release().getTrackerEventKey();
                    TrackerEventKey trackerEventKeyStartConversationEvent$default = Tracker.DefaultImpls.startConversationEvent$default(tracker$OneID_release, trackerEventKey2 != null ? trackerEventKey2.getId() : null, EventAction.LOG_GET_CONFIG_DATA, PeriodicSCALPBundlerWorker.this.getSwid$OneID_release().get(), "from(periodicworker)", null, 16, null);
                    this.L$0 = trackerEventKeyStartConversationEvent$default;
                    this.label = 1;
                    obj = PeriodicSCALPBundlerWorker.this.getOneIDSCALPBundle$OneID_release().loadSCALP(trackerEventKeyStartConversationEvent$default, (Continuation) this);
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
                if (((Boolean) obj).booleanValue()) {
                    resultFailure = ListenableWorker.Result.success();
                } else {
                    resultFailure = ListenableWorker.Result.failure();
                }
                if (resultFailure == null) {
                    resultFailure = ListenableWorker.Result.failure();
                }
                Intrinsics.checkNotNull(resultFailure);
                return resultFailure;
                configData = (ConfigData) obj;
                trackerEventKey = i;
            } catch (Throwable unused) {
                configData = null;
                trackerEventKey = i;
            }
            if (configData != null) {
                SCALPBundle oneIDSCALPBundle$OneID_release = PeriodicSCALPBundlerWorker.this.getOneIDSCALPBundle$OneID_release();
                this.L$0 = null;
                this.label = 2;
                obj = oneIDSCALPBundle$OneID_release.initializeBundle(trackerEventKey, configData, this);
            } else {
                resultFailure = ListenableWorker.Result.failure();
            }
            Intrinsics.checkNotNull(resultFailure);
            return resultFailure;
        }
    }

    public Object doWork(Continuation<? super ListenableWorker.Result> continuation) {
        return BuildersKt.withContext(Dispatchers.getMain(), new AnonymousClass2(null), continuation);
    }
}
