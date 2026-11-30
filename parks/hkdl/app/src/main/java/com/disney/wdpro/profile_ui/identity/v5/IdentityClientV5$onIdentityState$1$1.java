package com.disney.wdpro.profile_ui.identity.v5;

import com.disney.id.android.Identity;
import com.disney.id.android.core.state.IdentityEvent;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;
import ln0.h0;
import ln0.j;

/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5$onIdentityState$1$1", f = "IdentityClientV5.kt", i = {}, l = {309}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class IdentityClientV5$onIdentityState$1$1 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Identity $identity;
    int label;
    final /* synthetic */ IdentityClientV5 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    IdentityClientV5$onIdentityState$1$1(Identity identity, IdentityClientV5 identityClientV5, Continuation<? super IdentityClientV5$onIdentityState$1$1> continuation) {
        super(2, continuation);
        this.$identity = identity;
        this.this$0 = identityClientV5;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new IdentityClientV5$onIdentityState$1$1(this.$identity, this.this$0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            h0 eventFlow = this.$identity.getEventFlow();
            final IdentityClientV5 identityClientV5 = this.this$0;
            j jVar = new j() { // from class: com.disney.wdpro.profile_ui.identity.v5.IdentityClientV5$onIdentityState$1$1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((IdentityEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object emit(IdentityEvent identityEvent, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                    identityClientV5.onIdentityEvent(identityEvent);
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (eventFlow.collect(jVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
