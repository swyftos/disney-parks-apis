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
import kotlinx.coroutines.v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/couchbase/lite/MessageEndpointListener;", "Ljava/util/concurrent/Executor;", "executor", "Lpo0/i;", "Lcom/couchbase/lite/MessageEndpointListenerChange;", "messageEndpointChangeFlow", "(Lcom/couchbase/lite/MessageEndpointListener;Ljava/util/concurrent/Executor;)Lpo0/i;", "couchbase-lite-android-ee-ktx-3.2.4-2_release"}, k = 2, mv = {1, 9, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class FlowsKt {

    /* JADX INFO: renamed from: com.couchbase.lite.FlowsKt$messageEndpointChangeFlow$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Loo0/v;", "Lcom/couchbase/lite/MessageEndpointListenerChange;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Loo0/v;)V"}, k = 3, mv = {1, 9, 0})
    @DebugMetadata(c = "com.couchbase.lite.FlowsKt$messageEndpointChangeFlow$1", f = "Flows.kt", i = {}, l = {C4Constants.LiteCoreError.DELTA_BASE_UNKNOWN}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<oo0.v<? super MessageEndpointListenerChange>, Continuation<? super Unit>, Object> {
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

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_messageEndpointChangeFlow, this.$executor, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final oo0.v vVar = (oo0.v) this.L$0;
                MessageEndpointListener messageEndpointListener = this.$this_messageEndpointChangeFlow;
                Executor executorA = this.$executor;
                if (executorA == null) {
                    kotlinx.coroutines.l0 l0Var = vVar.getCoroutineContext().get(ContinuationInterceptor.Key);
                    kotlinx.coroutines.l0 l0Var2 = l0Var instanceof kotlinx.coroutines.l0 ? l0Var : null;
                    executorA = l0Var2 != null ? v1.a(l0Var2) : null;
                }
                final ListenerToken listenerTokenAddChangeListener = messageEndpointListener.addChangeListener(executorA, new MessageEndpointListenerChangeListener() { // from class: com.couchbase.lite.b1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.couchbase.lite.MessageEndpointListenerChangeListener, com.couchbase.lite.ChangeListener
                    public final void changed(MessageEndpointListenerChange messageEndpointListenerChange) {
                        vVar.e(messageEndpointListenerChange);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(listenerTokenAddChangeListener, "addChangeListener(...)");
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.couchbase.lite.FlowsKt.messageEndpointChangeFlow.1.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m7invoke();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m7invoke() {
                        listenerTokenAddChangeListener.remove();
                    }
                };
                this.label = 1;
                if (oo0.t.b(vVar, function0, this) == coroutine_suspended) {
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

        @Nullable
        public final Object invoke(@NotNull oo0.v<? super MessageEndpointListenerChange> vVar, @Nullable Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @NotNull
    public static final po0.i<MessageEndpointListenerChange> messageEndpointChangeFlow(@NotNull MessageEndpointListener messageEndpointListener, @Nullable Executor executor) {
        Intrinsics.checkNotNullParameter(messageEndpointListener, "<this>");
        return po0.k.f(new AnonymousClass1(messageEndpointListener, executor, null));
    }

    public static /* synthetic */ po0.i messageEndpointChangeFlow$default(MessageEndpointListener messageEndpointListener, Executor executor, int i, Object obj) {
        if ((i & 1) != 0) {
            executor = null;
        }
        return messageEndpointChangeFlow(messageEndpointListener, executor);
    }
}
