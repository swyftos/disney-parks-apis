package com.couchbase.lite.internal.sockets;

import com.couchbase.lite.LogDomain;
import com.couchbase.lite.internal.utils.StateMachine;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v2 com.couchbase.lite.internal.sockets.SocketState, still in use, count: 1, list:
  (r5v2 com.couchbase.lite.internal.sockets.SocketState) from 0x003e: CONSTRUCTOR 
  (wrap java.lang.Class:0x003a: CONST_CLASS  A[WRAPPED] com.couchbase.lite.internal.sockets.SocketState.class)
  (wrap com.couchbase.lite.LogDomain:0x003c: SGET  A[WRAPPED] com.couchbase.lite.LogDomain.NETWORK com.couchbase.lite.LogDomain)
  (r0v0 com.couchbase.lite.internal.sockets.SocketState)
  (r5v2 com.couchbase.lite.internal.sockets.SocketState)
 A[MD:(java.lang.Class<S extends java.lang.Enum<S>>, com.couchbase.lite.LogDomain, S extends java.lang.Enum<S>, S extends java.lang.Enum<S>):void (m), WRAPPED] (LINE:31) call: com.couchbase.lite.internal.utils.StateMachine.Builder.<init>(java.lang.Class, com.couchbase.lite.LogDomain, java.lang.Enum, java.lang.Enum):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public final class SocketState {
    UNOPENED,
    OPENING,
    OPEN,
    CLOSING,
    CLOSED;

    private static final StateMachine.Builder<SocketState> WS_STATE_BUILDER;

    private SocketState() {
        super(str, i);
    }

    public static SocketState valueOf(String str) {
        return (SocketState) Enum.valueOf(SocketState.class, str);
    }

    public static SocketState[] values() {
        return (SocketState[]) $VALUES.clone();
    }

    static {
        SocketState socketState = UNOPENED;
        SocketState socketState2 = OPENING;
        SocketState socketState3 = OPEN;
        SocketState socketState4 = CLOSING;
        WS_STATE_BUILDER = new StateMachine.Builder(SocketState.class, LogDomain.NETWORK, socketState, socketState).addTransition(socketState, socketState2, socketState4).addTransition(socketState2, socketState3, socketState4).addTransition(socketState3, socketState4, new SocketState[0]);
    }

    public static StateMachine<SocketState> getSocketStateMachine() {
        return WS_STATE_BUILDER.build();
    }
}
