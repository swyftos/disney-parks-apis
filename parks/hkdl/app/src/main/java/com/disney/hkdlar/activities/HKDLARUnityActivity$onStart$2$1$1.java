package com.disney.hkdlar.activities;

import androidx.lifecycle.c0;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.helper.HKDLARDeepLinkCallback;
import com.disney.hkdlar.utils.HKDLARUtils;
import com.disney.hkdlcore.di.managers.HKDLCoreManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlar.activities.HKDLARUnityActivity$onStart$2$1$1", f = "HKDLARUnityActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class HKDLARUnityActivity$onStart$2$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<HKDLARUnityActivity> $activity;
    int label;
    final /* synthetic */ HKDLARUnityActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HKDLARUnityActivity$onStart$2$1$1(Ref.ObjectRef<HKDLARUnityActivity> objectRef, HKDLARUnityActivity hKDLARUnityActivity, Continuation<? super HKDLARUnityActivity$onStart$2$1$1> continuation) {
        super(2, continuation);
        this.$activity = objectRef;
        this.this$0 = hKDLARUnityActivity;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(final HKDLARUnityActivity hKDLARUnityActivity, final Ref.ObjectRef objectRef) {
        HKDLARUtils.Companion companion = HKDLARUtils.INSTANCE;
        HKDLCoreManager hKDLCoreManager = hKDLARUnityActivity.coreManager;
        Intrinsics.checkNotNull(hKDLCoreManager);
        HKDLARUnityActivity.Companion companion2 = HKDLARUnityActivity.INSTANCE;
        companion.getDeepLinkIntent(hKDLCoreManager, companion2.getEntryPt(), companion2.getPOI(), companion2.getName(), new HKDLARDeepLinkCallback() { // from class: com.disney.hkdlar.activities.HKDLARUnityActivity$onStart$2$1$1$1$1
            @Override // com.disney.hkdlar.helper.HKDLARDeepLinkCallback
            public void onFailure(String error) {
                Intrinsics.checkNotNullParameter(error, "error");
                kotlinx.coroutines.i.d(c0.a(hKDLARUnityActivity.getLifecycle()), (CoroutineContext) null, (r0) null, new HKDLARUnityActivity$onStart$2$1$1$1$1$onFailure$1(objectRef, hKDLARUnityActivity, null), 3, (Object) null);
            }

            @Override // com.disney.hkdlar.helper.HKDLARDeepLinkCallback
            public void onSuccess(String world) {
                Intrinsics.checkNotNullParameter(world, "world");
                kotlinx.coroutines.i.d(c0.a(hKDLARUnityActivity.getLifecycle()), (CoroutineContext) null, (r0) null, new HKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1(objectRef, hKDLARUnityActivity, world, null), 3, (Object) null);
            }
        });
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HKDLARUnityActivity$onStart$2$1$1(this.$activity, this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final Ref.ObjectRef<HKDLARUnityActivity> objectRef = this.$activity;
        com.disney.wdpro.commons.d dVar = (HKDLARUnityActivity) objectRef.element;
        final HKDLARUnityActivity hKDLARUnityActivity = this.this$0;
        dVar.runOnUiThread(new Runnable() { // from class: com.disney.hkdlar.activities.i
            @Override // java.lang.Runnable
            public final void run() {
                HKDLARUnityActivity$onStart$2$1$1.invokeSuspend$lambda$0(hKDLARUnityActivity, objectRef);
            }
        });
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
