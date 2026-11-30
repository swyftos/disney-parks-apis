package com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel;

import androidx.lifecycle.s1;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.couchbase.HKDLConfigInfo;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Ldp/g;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "it", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Ldp/g;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$handleInitialisation$2$1", f = "OnePlatformListViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OnePlatformListViewModel$handleInitialisation$2$1 extends SuspendLambda implements Function2<dp.g<HKDLConfigInfo>, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $existingListingsId;
    final /* synthetic */ String $keyPoi;
    final /* synthetic */ String $subFeature;
    final /* synthetic */ OnePlatformListViewModel $this_runCatching;
    final /* synthetic */ String $type;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$handleInitialisation$2$1$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.commerce.hkdlcommercelib.features.oneplatform.list.viewmodel.OnePlatformListViewModel$handleInitialisation$2$1$1", f = "OnePlatformListViewModel.kt", i = {0, 0, 0}, l = {393}, m = "invokeSuspend", n = {"$this$launch", "$this$invokeSuspend_u24lambda_u240", "$i$a$-runCatching-OnePlatformListViewModel$handleInitialisation$2$1$1$1"}, s = {"L$0", "L$1", "I$0"}, v = 1)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $existingListingsId;
        final /* synthetic */ dp.g<HKDLConfigInfo> $it;
        final /* synthetic */ String $keyPoi;
        final /* synthetic */ String $subFeature;
        final /* synthetic */ OnePlatformListViewModel $this_runCatching;
        final /* synthetic */ String $type;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(OnePlatformListViewModel onePlatformListViewModel, dp.g<HKDLConfigInfo> gVar, String str, String str2, String str3, String str4, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_runCatching = onePlatformListViewModel;
            this.$it = gVar;
            this.$keyPoi = str;
            this.$existingListingsId = str2;
            this.$subFeature = str3;
            this.$type = str4;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_runCatching, this.$it, this.$keyPoi, this.$existingListingsId, this.$subFeature, this.$type, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invokeSuspend(Object obj) {
            AnonymousClass1 anonymousClass1;
            Throwable th;
            Object obj2;
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                OnePlatformListViewModel onePlatformListViewModel = this.$this_runCatching;
                dp.g<HKDLConfigInfo> gVar = this.$it;
                String str = this.$keyPoi;
                String str2 = this.$existingListingsId;
                String str3 = this.$subFeature;
                String str4 = this.$type;
                try {
                    Result.Companion companion = Result.Companion;
                    HKDLConfigInfo hKDLConfigInfo = (HKDLConfigInfo) CollectionsKt.firstOrNull(gVar);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(p0Var);
                    this.I$0 = 0;
                    this.label = 1;
                    anonymousClass1 = this;
                    try {
                        if (onePlatformListViewModel.proceedWhileReady(hKDLConfigInfo, str, str2, str3, str4, anonymousClass1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        Result.Companion companion2 = Result.Companion;
                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                    }
                } catch (Throwable th3) {
                    th = th3;
                    anonymousClass1 = this;
                    th = th;
                    Result.Companion companion3 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    ResultKt.throwOnFailure(obj);
                    anonymousClass1 = this;
                } catch (Throwable th4) {
                    th = th4;
                    anonymousClass1 = this;
                    Result.Companion companion4 = Result.Companion;
                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                }
            }
            obj2 = Result.constructor-impl(Unit.INSTANCE);
            OnePlatformListViewModel onePlatformListViewModel2 = anonymousClass1.$this_runCatching;
            Throwable th5 = Result.exceptionOrNull-impl(obj2);
            if (th5 != null) {
                onePlatformListViewModel2.showSystemErrorView(th5);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnePlatformListViewModel$handleInitialisation$2$1(OnePlatformListViewModel onePlatformListViewModel, String str, String str2, String str3, String str4, Continuation<? super OnePlatformListViewModel$handleInitialisation$2$1> continuation) {
        super(2, continuation);
        this.$this_runCatching = onePlatformListViewModel;
        this.$keyPoi = str;
        this.$existingListingsId = str2;
        this.$subFeature = str3;
        this.$type = str4;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        OnePlatformListViewModel$handleInitialisation$2$1 onePlatformListViewModel$handleInitialisation$2$1 = new OnePlatformListViewModel$handleInitialisation$2$1(this.$this_runCatching, this.$keyPoi, this.$existingListingsId, this.$subFeature, this.$type, continuation);
        onePlatformListViewModel$handleInitialisation$2$1.L$0 = obj;
        return onePlatformListViewModel$handleInitialisation$2$1;
    }

    public final Object invoke(dp.g<HKDLConfigInfo> gVar, Continuation<? super Unit> continuation) {
        return create(gVar, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        dp.g gVar = (dp.g) this.L$0;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        i.d(s1.a(this.$this_runCatching), (CoroutineContext) null, (r0) null, new AnonymousClass1(this.$this_runCatching, gVar, this.$keyPoi, this.$existingListingsId, this.$subFeature, this.$type, null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
