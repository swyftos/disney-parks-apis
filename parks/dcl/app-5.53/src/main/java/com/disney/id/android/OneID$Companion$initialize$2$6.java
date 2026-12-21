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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OneID.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@DebugMetadata(c = "com.disney.id.android.OneID$Companion$initialize$2$6", f = "OneID.kt", i = {}, l = {576, 590}, m = "invokeSuspend", n = {}, s = {})
final class OneID$Companion$initialize$2$6 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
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

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OneID$Companion$initialize$2$6(this.$this_apply, this.$initializationEventKey, this.$delayWorker, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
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
}
