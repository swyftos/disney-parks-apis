package com.disney.hkdlar.activities;

import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlar.R;
import com.disney.hkdlprofile.utils.HKDLProfileUtils;
import kotlin.Metadata;
import kotlin.Result;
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

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.hkdlar.activities.HKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1", f = "HKDLARUnityActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class HKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<HKDLARUnityActivity> $activity;
    final /* synthetic */ String $world;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ HKDLARUnityActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1(Ref.ObjectRef<HKDLARUnityActivity> objectRef, HKDLARUnityActivity hKDLARUnityActivity, String str, Continuation<? super HKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1> continuation) {
        super(2, continuation);
        this.$activity = objectRef;
        this.this$0 = hKDLARUnityActivity;
        this.$world = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0$0(HKDLARUnityActivity hKDLARUnityActivity, String str, Ref.ObjectRef objectRef) {
        if (hKDLARUnityActivity.getSupportFragmentManager().R0()) {
            return;
        }
        HKDLARUnityActivity.Companion companion = HKDLARUnityActivity.INSTANCE;
        companion.setArWorld(str);
        companion.getArWorld();
        if (hKDLARUnityActivity.getSupportFragmentManager().o0(HKDLARLoadingFragment.TAG) == null) {
            hKDLARUnityActivity.getSupportFragmentManager().r().c(R.id.fragment_content_unity, hKDLARUnityActivity.loadingFragment, HKDLARLoadingFragment.TAG).l();
        }
        if (!Intrinsics.areEqual(companion.getArWorld(), "frozenV2")) {
            hKDLARUnityActivity.startUnity();
        } else if (HKDLProfileUtils.isLoggedIn((Context) objectRef.element).booleanValue()) {
            hKDLARUnityActivity.startUnity();
        } else {
            hKDLARUnityActivity.showPopUpFragment();
        }
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1 hKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1 = new HKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1(this.$activity, this.this$0, this.$world, continuation);
        hKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1.L$0 = obj;
        return hKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1;
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        final Ref.ObjectRef<HKDLARUnityActivity> objectRef = this.$activity;
        final HKDLARUnityActivity hKDLARUnityActivity = this.this$0;
        final String str = this.$world;
        try {
            Result.Companion companion = Result.Companion;
            ((HKDLARUnityActivity) objectRef.element).runOnUiThread(new Runnable() { // from class: com.disney.hkdlar.activities.k
                @Override // java.lang.Runnable
                public final void run() {
                    HKDLARUnityActivity$onStart$2$1$1$1$1$onSuccess$1.invokeSuspend$lambda$0$0(hKDLARUnityActivity, str, objectRef);
                }
            });
            Result.constructor-impl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.constructor-impl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
