package com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel;

import com.go.disney.disneycruise.onboard.data.childpermission.ChildPermissionManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChildPermissionBaseViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.onboard.childpermission.ui.viewmodel.ChildPermissionBaseViewModel$getUserAcceptance$1$1$1", f = "ChildPermissionBaseViewModel.kt", i = {}, l = {51}, m = "invokeSuspend", n = {}, s = {})
final class ChildPermissionBaseViewModel$getUserAcceptance$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ ChildPermissionManager $childPermissionManager;
    int label;
    final /* synthetic */ ChildPermissionBaseViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChildPermissionBaseViewModel$getUserAcceptance$1$1$1(ChildPermissionBaseViewModel childPermissionBaseViewModel, ChildPermissionManager childPermissionManager, Continuation<? super ChildPermissionBaseViewModel$getUserAcceptance$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = childPermissionBaseViewModel;
        this.$childPermissionManager = childPermissionManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChildPermissionBaseViewModel$getUserAcceptance$1$1$1(this.this$0, this.$childPermissionManager, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ChildPermissionBaseViewModel$getUserAcceptance$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ChildPermissionBaseViewModel childPermissionBaseViewModel = this.this$0;
            ChildPermissionManager childPermissionManager = this.$childPermissionManager;
            this.label = 1;
            if (childPermissionBaseViewModel.fetchChildPermission(childPermissionManager, this) == coroutine_suspended) {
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
}
