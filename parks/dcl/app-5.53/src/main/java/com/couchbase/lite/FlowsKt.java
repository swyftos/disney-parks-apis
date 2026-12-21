package com.couchbase.lite;

import com.couchbase.lite.internal.core.C4Constants;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: Flows.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¨\u0006\u0006"}, d2 = {"messageEndpointChangeFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/couchbase/lite/MessageEndpointListenerChange;", "Lcom/couchbase/lite/MessageEndpointListener;", "executor", "Ljava/util/concurrent/Executor;", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FlowsKt {

    /* JADX INFO: renamed from: com.couchbase.lite.FlowsKt$messageEndpointChangeFlow$1, reason: invalid class name */
    /* JADX INFO: compiled from: Flows.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/couchbase/lite/MessageEndpointListenerChange;"}, k = 3, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.couchbase.lite.FlowsKt$messageEndpointChangeFlow$1", f = "Flows.kt", i = {}, l = {31}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<ProducerScope<? super MessageEndpointListenerChange>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Executor $executor;
        final /* synthetic */ MessageEndpointListener $this_messageEndpointChangeFlow;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(MessageEndpointListener messageEndpointListener, Executor executor, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$this_messageEndpointChangeFlow = messageEndpointListener;
            this.$executor = executor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_messageEndpointChangeFlow, this.$executor, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        public final Object invoke(ProducerScope<? super MessageEndpointListenerChange> producerScope, Continuation<? super Unit> continuation) {
            return create(producerScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                MessageEndpointListener messageEndpointListener = this.$this_messageEndpointChangeFlow;
                Executor executorAsExecutor = this.$executor;
                if (executorAsExecutor == null) {
                    CoroutineDispatcher coroutineDispatcher = producerScope.getCoroutineContext().get(ContinuationInterceptor.Key);
                    CoroutineDispatcher coroutineDispatcher2 = coroutineDispatcher instanceof CoroutineDispatcher ? coroutineDispatcher : null;
                    executorAsExecutor = coroutineDispatcher2 != null ? ExecutorsKt.asExecutor(coroutineDispatcher2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = messageEndpointListener.addChangeListener(executorAsExecutor, new MessageEndpointListenerChangeListener() { // from class: com.couchbase.lite.FlowsKt$messageEndpointChangeFlow$1$$ExternalSyntheticLambda0
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.MessageEndpointListenerChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(MessageEndpointListenerChange messageEndpointListenerChange) {
                        producerScope.trySend-JP2dKIU(messageEndpointListenerChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddChangeListener, "addChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.FlowsKt.messageEndpointChangeFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m436invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m436invoke() {
                        listenerTokenAddChangeListener.remove();
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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

    public static final Flow<MessageEndpointListenerChange> messageEndpointChangeFlow(MessageEndpointListener messageEndpointListener, Executor executor) {
        Intrinsics.checkNotNullParameter(messageEndpointListener, "<this>");
        return FlowKt.callbackFlow(new AnonymousClass1(messageEndpointListener, executor, null));
    }

    public static /* synthetic */ Flow messageEndpointChangeFlow$default(MessageEndpointListener messageEndpointListener, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return messageEndpointChangeFlow(messageEndpointListener, executor);
    }
}
