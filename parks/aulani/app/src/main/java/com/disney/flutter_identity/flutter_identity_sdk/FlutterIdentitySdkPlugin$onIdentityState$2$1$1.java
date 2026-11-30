package com.disney.flutter_identity.flutter_identity_sdk;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.id.android.Identity;
import com.disney.id.android.core.state.IdentityEvent;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;

/* JADX INFO: compiled from: FlutterIdentitySdkPlugin.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$onIdentityState$2$1$1", f = "FlutterIdentitySdkPlugin.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
final class FlutterIdentitySdkPlugin$onIdentityState$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Identity $identity;
    int label;
    final /* synthetic */ FlutterIdentitySdkPlugin this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlutterIdentitySdkPlugin$onIdentityState$2$1$1(Identity identity, FlutterIdentitySdkPlugin flutterIdentitySdkPlugin, Continuation<? super FlutterIdentitySdkPlugin$onIdentityState$2$1$1> continuation) {
        super(2, continuation);
        this.$identity = identity;
        this.this$0 = flutterIdentitySdkPlugin;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlutterIdentitySdkPlugin$onIdentityState$2$1$1(this.$identity, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
    public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SharedFlow<IdentityEvent> eventFlow = this.$identity.getEventFlow();
            final FlutterIdentitySdkPlugin flutterIdentitySdkPlugin = this.this$0;
            this.label = 1;
            if (eventFlow.collect(new FlowCollector() { // from class: com.disney.flutter_identity.flutter_identity_sdk.FlutterIdentitySdkPlugin$onIdentityState$2$1$1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((IdentityEvent) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(IdentityEvent identityEvent, Continuation<? super Unit> continuation) {
                    flutterIdentitySdkPlugin.onIdentityEventChange(identityEvent);
                    return Unit.INSTANCE;
                }
            }, (Continuation) this) == coroutine_suspended) {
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
}
