package com.couchbase.lite.internal.sockets;

import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.couchbase.lite.internal.sockets.MessageFraming, still in use, count: 1, list:
  (r0v0 com.couchbase.lite.internal.sockets.MessageFraming) from 0x002d: INVOKE (r5v2 java.util.HashMap), (r0v0 com.couchbase.lite.internal.sockets.MessageFraming), (0 int) INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)] (LINE:51)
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
public final class MessageFraming {
    CLIENT_FRAMING,
    NO_FRAMING,
    SERVER_FRAMING;

    public static final int C4_NO_FRAMING = 1;
    public static final int C4_WEB_SOCKET_CLIENT_FRAMING = 0;
    public static final int C4_WEB_SOCKET_SERVER_FRAMING = 2;
    private static final Map<MessageFraming, Integer> FRAMINGS;

    private MessageFraming() {
        super(str, i);
    }

    public static MessageFraming valueOf(String str) {
        return (MessageFraming) Enum.valueOf(MessageFraming.class, str);
    }

    public static MessageFraming[] values() {
        return (MessageFraming[]) $VALUES.clone();
    }

    static {
        HashMap map = new HashMap();
        map.put(new MessageFraming(), 0);
        map.put(new MessageFraming(), 1);
        map.put(new MessageFraming(), 2);
        FRAMINGS = Collections.unmodifiableMap(map);
    }

    public static int getC4Framing(MessageFraming messageFraming) {
        return ((Integer) Preconditions.assertNotNull(FRAMINGS.get(messageFraming), "framing")).intValue();
    }
}
