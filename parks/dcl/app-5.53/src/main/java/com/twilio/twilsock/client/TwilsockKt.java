package com.twilio.twilsock.client;

import com.inmobile.MMEConstants;
import com.twilio.util.ErrorInfo;
import com.twilio.util.ErrorReason;
import com.twilio.util.StateMachine;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Twilsock.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a<\u0010\u0002\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0005*(\u0012\u0004\u0012\u0002H\u00040\u0006R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\b\u0012\u0004\u0012\u0002H\u0004`\nH\u0002\u001a<\u0010\u000b\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0005*(\u0012\u0004\u0012\u0002H\u00040\u0006R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\b\u0012\u0004\u0012\u0002H\u0004`\nH\u0002\u001a<\u0010\f\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0005*(\u0012\u0004\u0012\u0002H\u00040\u0006R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\b\u0012\u0004\u0012\u0002H\u0004`\nH\u0002\u001a<\u0010\r\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0005*(\u0012\u0004\u0012\u0002H\u00040\u0006R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\b\u0012\u0004\u0012\u0002H\u0004`\nH\u0002\u001a<\u0010\u000e\u001a\u00020\u0003\"\b\b\u0000\u0010\u0004*\u00020\u0005*(\u0012\u0004\u0012\u0002H\u00040\u0006R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007j\b\u0012\u0004\u0012\u0002H\u0004`\nH\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000*J\b\u0002\u0010\u000f\u001a\u0004\b\u0000\u0010\u0010\"\u001e\u0012\u0004\u0012\u0002H\u00100\u0006R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u001e\u0012\u0004\u0012\u0002H\u00100\u0006R\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¨\u0006\u0011"}, d2 = {"kTokenExpiredCode", "", "defaultOnDisconnect", "", "S", "Lcom/twilio/twilsock/client/TwilsockState;", "Lcom/twilio/util/StateMachine$GraphBuilder$StateDefinitionBuilder;", "Lcom/twilio/util/StateMachine$GraphBuilder;", "Lcom/twilio/twilsock/client/TwilsockEvent;", "Lcom/twilio/twilsock/client/SideEffect;", "Lcom/twilio/twilsock/client/TwilsockStateDefinitionBuilder;", "defaultOnFatalError", "defaultOnMessageReceived", "defaultOnNetworkBecameUnreachable", "defaultOnNonFatalError", "TwilsockStateDefinitionBuilder", "STATE", "twilsock_release"}, k = 2, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTwilsock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockKt\n+ 2 StateMachine.kt\ncom/twilio/util/StateMachine$GraphBuilder$StateDefinitionBuilder\n+ 3 StateMachine.kt\ncom/twilio/util/StateMachine$Matcher$Companion\n*L\n1#1,983:1\n195#2:984\n177#2:985\n195#2:987\n177#2:988\n195#2:990\n177#2:991\n195#2:993\n177#2:994\n195#2:996\n177#2:997\n132#3:986\n132#3:989\n132#3:992\n132#3:995\n132#3:998\n*S KotlinDebug\n*F\n+ 1 Twilsock.kt\ncom/twilio/twilsock/client/TwilsockKt\n*L\n961#1:984\n961#1:985\n966#1:987\n966#1:988\n969#1:990\n969#1:991\n974#1:993\n974#1:994\n980#1:996\n980#1:997\n961#1:986\n966#1:989\n969#1:992\n974#1:995\n980#1:998\n*E\n"})
public final class TwilsockKt {
    private static final int kTokenExpiredCode = 20104;

    /* JADX INFO: Access modifiers changed from: private */
    public static final <S extends TwilsockState> void defaultOnMessageReceived(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S> stateDefinitionBuilder) {
        stateDefinitionBuilder.on((StateMachine.Matcher) StateMachine.Matcher.INSTANCE.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnMessageReceived.class)), new Function2<S, TwilsockEvent.OnMessageReceived, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockKt.defaultOnMessageReceived.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Incorrect types in method signature: (TS;Lcom/twilio/twilsock/client/TwilsockEvent$OnMessageReceived;)Lcom/twilio/util/StateMachine$Graph$State$TransitionTo<Lcom/twilio/twilsock/client/TwilsockState;Lcom/twilio/twilsock/client/SideEffect;>; */
            public final StateMachine.Graph.State.TransitionTo invoke(TwilsockState twilsockState, TwilsockEvent.OnMessageReceived onMessageReceived) {
                Intrinsics.checkNotNullParameter(twilsockState, "$this$on");
                Intrinsics.checkNotNullParameter(onMessageReceived, MMEConstants.CUSTOM_INFO_LOG);
                return stateDefinitionBuilder.dontTransition(twilsockState, new SideEffect.HandleMessageReceived(onMessageReceived.getMessage()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <S extends TwilsockState> void defaultOnDisconnect(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S> stateDefinitionBuilder) {
        stateDefinitionBuilder.on((StateMachine.Matcher) StateMachine.Matcher.INSTANCE.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnDisconnect.class)), new Function2<S, TwilsockEvent.OnDisconnect, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockKt.defaultOnDisconnect.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Incorrect types in method signature: (TS;Lcom/twilio/twilsock/client/TwilsockEvent$OnDisconnect;)Lcom/twilio/util/StateMachine$Graph$State$TransitionTo<Lcom/twilio/twilsock/client/TwilsockState;Lcom/twilio/twilsock/client/SideEffect;>; */
            public final StateMachine.Graph.State.TransitionTo invoke(TwilsockState twilsockState, TwilsockEvent.OnDisconnect onDisconnect) {
                Intrinsics.checkNotNullParameter(twilsockState, "$this$on");
                Intrinsics.checkNotNullParameter(onDisconnect, "it");
                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, twilsockState, new TwilsockState.Disconnected(new ErrorInfo((ErrorReason) null, 0, 0, "disconnect called", (String) null, 23, (DefaultConstructorMarker) null)), null, false, 6, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <S extends TwilsockState> void defaultOnNonFatalError(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S> stateDefinitionBuilder) {
        stateDefinitionBuilder.on((StateMachine.Matcher) StateMachine.Matcher.INSTANCE.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnNonFatalError.class)), new Function2<S, TwilsockEvent.OnNonFatalError, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockKt.defaultOnNonFatalError.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Incorrect types in method signature: (TS;Lcom/twilio/twilsock/client/TwilsockEvent$OnNonFatalError;)Lcom/twilio/util/StateMachine$Graph$State$TransitionTo<Lcom/twilio/twilsock/client/TwilsockState;Lcom/twilio/twilsock/client/SideEffect;>; */
            public final StateMachine.Graph.State.TransitionTo invoke(TwilsockState twilsockState, final TwilsockEvent.OnNonFatalError onNonFatalError) {
                Intrinsics.checkNotNullParameter(twilsockState, "$this$on");
                Intrinsics.checkNotNullParameter(onNonFatalError, MMEConstants.CUSTOM_INFO_LOG);
                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, twilsockState, new TwilsockState.WaitAndReconnect(null, 1, null), new SideEffect.NotifyObservers(new Function1<TwilsockObserver, Unit>() { // from class: com.twilio.twilsock.client.TwilsockKt.defaultOnNonFatalError.1.1
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((TwilsockObserver) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(TwilsockObserver twilsockObserver) {
                        Intrinsics.checkNotNullParameter(twilsockObserver, "$this$$receiver");
                        twilsockObserver.getOnNonFatalError().invoke(onNonFatalError.getErrorInfo());
                    }
                }), false, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <S extends TwilsockState> void defaultOnNetworkBecameUnreachable(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S> stateDefinitionBuilder) {
        stateDefinitionBuilder.on((StateMachine.Matcher) StateMachine.Matcher.INSTANCE.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnNetworkBecameUnreachable.class)), new Function2<S, TwilsockEvent.OnNetworkBecameUnreachable, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockKt.defaultOnNetworkBecameUnreachable.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Incorrect types in method signature: (TS;Lcom/twilio/twilsock/client/TwilsockEvent$OnNetworkBecameUnreachable;)Lcom/twilio/util/StateMachine$Graph$State$TransitionTo<Lcom/twilio/twilsock/client/TwilsockState;Lcom/twilio/twilsock/client/SideEffect;>; */
            public final StateMachine.Graph.State.TransitionTo invoke(TwilsockState twilsockState, TwilsockEvent.OnNetworkBecameUnreachable onNetworkBecameUnreachable) {
                Intrinsics.checkNotNullParameter(twilsockState, "$this$on");
                Intrinsics.checkNotNullParameter(onNetworkBecameUnreachable, "it");
                final ErrorInfo errorInfo = new ErrorInfo(ErrorReason.NetworkBecameUnreachable, 0, 0, "Network became unreachable", (String) null, 22, (DefaultConstructorMarker) null);
                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, twilsockState, new TwilsockState.WaitAndReconnect(null, 1, null), new SideEffect.NotifyObservers(new Function1<TwilsockObserver, Unit>() { // from class: com.twilio.twilsock.client.TwilsockKt.defaultOnNetworkBecameUnreachable.1.1
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((TwilsockObserver) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(TwilsockObserver twilsockObserver) {
                        Intrinsics.checkNotNullParameter(twilsockObserver, "$this$$receiver");
                        twilsockObserver.getOnNonFatalError().invoke(errorInfo);
                    }
                }), false, 4, null);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <S extends TwilsockState> void defaultOnFatalError(final StateMachine.GraphBuilder<TwilsockState, TwilsockEvent, SideEffect>.StateDefinitionBuilder<S> stateDefinitionBuilder) {
        stateDefinitionBuilder.on((StateMachine.Matcher) StateMachine.Matcher.INSTANCE.any(Reflection.getOrCreateKotlinClass(TwilsockEvent.OnFatalError.class)), new Function2<S, TwilsockEvent.OnFatalError, StateMachine.Graph.State.TransitionTo<? extends TwilsockState, ? extends SideEffect>>() { // from class: com.twilio.twilsock.client.TwilsockKt.defaultOnFatalError.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            /* JADX WARN: Incorrect types in method signature: (TS;Lcom/twilio/twilsock/client/TwilsockEvent$OnFatalError;)Lcom/twilio/util/StateMachine$Graph$State$TransitionTo<Lcom/twilio/twilsock/client/TwilsockState;Lcom/twilio/twilsock/client/SideEffect;>; */
            public final StateMachine.Graph.State.TransitionTo invoke(TwilsockState twilsockState, final TwilsockEvent.OnFatalError onFatalError) {
                Intrinsics.checkNotNullParameter(twilsockState, "$this$on");
                Intrinsics.checkNotNullParameter(onFatalError, MMEConstants.CUSTOM_INFO_LOG);
                return StateMachine.GraphBuilder.StateDefinitionBuilder.transitionTo$default(stateDefinitionBuilder, twilsockState, new TwilsockState.Disconnected(onFatalError.getErrorInfo()), new SideEffect.NotifyObservers(new Function1<TwilsockObserver, Unit>() { // from class: com.twilio.twilsock.client.TwilsockKt.defaultOnFatalError.1.1
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((TwilsockObserver) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(TwilsockObserver twilsockObserver) {
                        Intrinsics.checkNotNullParameter(twilsockObserver, "$this$$receiver");
                        twilsockObserver.getOnFatalError().invoke(onFatalError.getErrorInfo());
                    }
                }), false, 4, null);
            }
        });
    }
}
