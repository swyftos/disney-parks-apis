package com.disney.wdpro.sag.store_list_uplift.presentation.components;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import n1.b2;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0})
@DebugMetadata(c = "com.disney.wdpro.sag.store_list_uplift.presentation.components.StoreListScreenKt$StoreListScreen$1$2$1$4$1$1$1", f = "StoreListScreen.kt", i = {}, l = {253, 256, 260, 263}, m = "invokeSuspend", n = {}, s = {}, v = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX)
final class StoreListScreenKt$StoreListScreen$1$2$1$4$1$1$1 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ b2<Boolean> $expanded$delegate;
    final /* synthetic */ b2<Boolean> $hasInteracted$delegate;
    final /* synthetic */ androidx.compose.ui.focus.k $needHelpFocusRequester;
    final /* synthetic */ androidx.compose.ui.focus.k $secondSectionFocusRequester;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreListScreenKt$StoreListScreen$1$2$1$4$1$1$1(androidx.compose.ui.focus.k kVar, androidx.compose.ui.focus.k kVar2, b2<Boolean> b2Var, b2<Boolean> b2Var2, Continuation<? super StoreListScreenKt$StoreListScreen$1$2$1$4$1$1$1> continuation) {
        super(2, continuation);
        this.$secondSectionFocusRequester = kVar;
        this.$needHelpFocusRequester = kVar2;
        this.$expanded$delegate = b2Var;
        this.$hasInteracted$delegate = b2Var2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new StoreListScreenKt$StoreListScreen$1$2$1$4$1$1$1(this.$secondSectionFocusRequester, this.$needHelpFocusRequester, this.$expanded$delegate, this.$hasInteracted$delegate, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0051, code lost:
    
        if (kotlinx.coroutines.z0.b(100, r12) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006e, code lost:
    
        if (kotlinx.coroutines.z0.b(100, r12) == r0) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (StoreListScreenKt.StoreListScreen$lambda$1(this.$expanded$delegate)) {
                this.label = 1;
                if (kotlinx.coroutines.z0.b(500L, this) != coroutine_suspended) {
                    androidx.compose.ui.focus.k.g(this.$secondSectionFocusRequester, 0, 1, (Object) null);
                    this.label = 2;
                }
            } else {
                this.label = 3;
                if (kotlinx.coroutines.z0.b(500L, this) != coroutine_suspended) {
                    androidx.compose.ui.focus.k.g(this.$needHelpFocusRequester, 0, 1, (Object) null);
                    this.label = 4;
                }
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
            androidx.compose.ui.focus.k.g(this.$secondSectionFocusRequester, 0, 1, (Object) null);
            this.label = 2;
        } else if (i != 2) {
            if (i == 3) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.ui.focus.k.g(this.$needHelpFocusRequester, 0, 1, (Object) null);
                this.label = 4;
            } else {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            StoreListScreenKt.StoreListScreen$lambda$5(this.$hasInteracted$delegate, false);
        } else {
            ResultKt.throwOnFailure(obj);
        }
        StoreListScreenKt.StoreListScreen$lambda$5(this.$hasInteracted$delegate, false);
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
