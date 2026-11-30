package com.disney.id.android;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.logging.Logger;
import com.disney.id.android.tracker.TrackerEventKey;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.disney.id.android.OneID$Companion$initialize$2$6", f = "OneID.kt", i = {}, l = {576, 590}, m = "invokeSuspend", n = {}, s = {})
final class OneID$Companion$initialize$2$6 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $delayWorker;
    final /* synthetic */ TrackerEventKey $initializationEventKey;
    final /* synthetic */ OneID $this_apply;
    Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OneID$Companion$initialize$2$6(OneID oneID, TrackerEventKey trackerEventKey, Ref.BooleanRef booleanRef, Continuation<? super OneID$Companion$initialize$2$6> continuation) {
        super(2, continuation);
        this.$this_apply = oneID;
        this.$initializationEventKey = trackerEventKey;
        this.$delayWorker = booleanRef;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OneID$Companion$initialize$2$6(this.$this_apply, this.$initializationEventKey, this.$delayWorker, continuation);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ConfigData configData;
        Ref.BooleanRef booleanRef;
        boolean zBooleanValue;
        Ref.BooleanRef booleanRef2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SCALPBundle scalpBundleDownloader$OneID_release = this.$this_apply.getScalpBundleDownloader$OneID_release();
                TrackerEventKey trackerEventKey = this.$initializationEventKey;
                this.label = 1;
                obj = scalpBundleDownloader$OneID_release.loadSCALP(trackerEventKey, this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                booleanRef2 = (Ref.BooleanRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            zBooleanValue = ((Boolean) obj).booleanValue();
            booleanRef = booleanRef2;
            booleanRef.element = zBooleanValue;
            this.$this_apply.startPeriodicWorker$OneID_release(this.$delayWorker.element);
            return Unit.INSTANCE;
            configData = (ConfigData) obj;
        } catch (Throwable th) {
            Logger logger$OneID_release = this.$this_apply.getLogger$OneID_release();
            String str = OneID.TAG;
            Intrinsics.checkNotNullExpressionValue(str, "access$getTAG$cp(...)");
            logger$OneID_release.e(str, "SCALP refresh failed", th);
            configData = null;
        }
        booleanRef = this.$delayWorker;
        if (configData != null) {
            SCALPBundle scalpBundleDownloader$OneID_release2 = this.$this_apply.getScalpBundleDownloader$OneID_release();
            TrackerEventKey trackerEventKey2 = this.$initializationEventKey;
            this.L$0 = booleanRef;
            this.label = 2;
            obj = scalpBundleDownloader$OneID_release2.initializeBundle(trackerEventKey2, configData, this);
            if (obj != coroutine_suspended) {
                booleanRef2 = booleanRef;
                zBooleanValue = ((Boolean) obj).booleanValue();
                booleanRef = booleanRef2;
            }
            return coroutine_suspended;
        }
        zBooleanValue = false;
        booleanRef.element = zBooleanValue;
        this.$this_apply.startPeriodicWorker$OneID_release(this.$delayWorker.element);
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull p0 p0Var, @Nullable Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
