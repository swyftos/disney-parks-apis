package com.twilio.twilsock.client;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: Twilsock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/twilio/twilsock/client/TwilsockImpl$notifyObservers$1"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.twilsock.client.TwilsockImpl$stateMachine$1$5$1$invoke$$inlined$notifyObservers$1", f = "Twilsock.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTwilsock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockImpl$notifyObservers$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockImpl$stateMachine$1$5$1\n*L\n1#1,983:1\n1855#2:984\n1856#2:986\n341#3:985\n*S KotlinDebug\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockImpl$notifyObservers$1\n*L\n602#1:984\n602#1:986\n*E\n"})
public final class TwilsockImpl$stateMachine$1$5$1$invoke$$inlined$notifyObservers$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TwilsockImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwilsockImpl$stateMachine$1$5$1$invoke$$inlined$notifyObservers$1(TwilsockImpl twilsockImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = twilsockImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TwilsockImpl$stateMachine$1$5$1$invoke$$inlined$notifyObservers$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TwilsockImpl$stateMachine$1$5$1$invoke$$inlined$notifyObservers$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        Iterator it = this.this$0.observers.iterator();
        while (it.hasNext()) {
            ((TwilsockObserver) it.next()).getOnDisconnected().invoke("wait and reconnect");
        }
        return Unit.INSTANCE;
    }
}
