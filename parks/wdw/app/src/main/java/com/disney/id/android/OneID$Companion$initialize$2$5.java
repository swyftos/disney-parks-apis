package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bundler.Bundler;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.tracker.Tracker;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.disney.id.android.OneID$Companion$initialize$2$5", f = "OneID.kt", i = {}, l = {537}, m = "invokeSuspend", n = {}, s = {})
final class OneID$Companion$initialize$2$5 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $delayWorker;
    final /* synthetic */ TrackerEventKey $initializationEventKey;
    final /* synthetic */ OneID $this_apply;
    final /* synthetic */ TrackerEventKey $transactionEventKey;
    int label;

    /* JADX INFO: renamed from: com.disney.id.android.OneID$Companion$initialize$2$5$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.disney.id.android.OneID$Companion$initialize$2$5$1", f = "OneID.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.BooleanRef $delayWorker;
        final /* synthetic */ OneID $this_apply;
        final /* synthetic */ TrackerEventKey $transactionEventKey;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Ref.BooleanRef booleanRef, OneID oneID, TrackerEventKey trackerEventKey, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$delayWorker = booleanRef;
            this.$this_apply = oneID;
            this.$transactionEventKey = trackerEventKey;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$delayWorker, this.$this_apply, this.$transactionEventKey, continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$delayWorker.element = SCALPBundle.DefaultImpls.loadBundleIntoWebview$default(this.$this_apply.getScalpBundleDownloader$OneID_release(), this.$transactionEventKey, false, false, 6, null);
            return Unit.INSTANCE;
        }

        @Nullable
        public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OneID$Companion$initialize$2$5(OneID oneID, TrackerEventKey trackerEventKey, TrackerEventKey trackerEventKey2, Ref.BooleanRef booleanRef, Continuation<? super OneID$Companion$initialize$2$5> continuation) {
        super(2, continuation);
        this.$this_apply = oneID;
        this.$transactionEventKey = trackerEventKey;
        this.$initializationEventKey = trackerEventKey2;
        this.$delayWorker = booleanRef;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OneID$Companion$initialize$2$5(this.$this_apply, this.$transactionEventKey, this.$initializationEventKey, this.$delayWorker, continuation);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Bundler.DefaultImpls.initialize$default(this.$this_apply.getBundler$OneID_release(), this.$transactionEventKey.getId(), this.$this_apply.getScalpController$OneID_release().getBundleVersion(), this.$this_apply.getScalpController$OneID_release().getBundlerURL(), null, 8, null);
            if (this.$this_apply.getBundler$OneID_release().hasBundle()) {
                OneIDTrackerEvent event = this.$this_apply.getTracker$OneID_release().getEvent(this.$initializationEventKey);
                if (event != null) {
                    OneIDTrackerEvent.appendCodes$OneID_release$default(event, null, null, "bundle(cached)", 3, null);
                }
                CoroutineContext coroutineContext = OneID.INSTANCE.getMainScope().getCoroutineContext();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$delayWorker, this.$this_apply, this.$transactionEventKey, null);
                this.label = 1;
                if (i.g(coroutineContext, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                Tracker.DefaultImpls.finishEvent$default(this.$this_apply.getTracker$OneID_release(), this.$transactionEventKey, false, OneIDTrackerEvent.ERROR_CODE_BUNDLE_READ_ERROR, OneIDTrackerEvent.ERROR_CATEGORY_CLIENT_FAILURE, "missing(bundle)", false, 32, null);
                this.$delayWorker.element = false;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.$this_apply.startPeriodicWorker$OneID_release(this.$delayWorker.element);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
