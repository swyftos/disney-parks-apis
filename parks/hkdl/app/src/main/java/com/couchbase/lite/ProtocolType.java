package com.couchbase.lite;

import com.couchbase.lite.internal.sockets.MessageFraming;
import com.couchbase.lite.internal.utils.Preconditions;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v0 com.couchbase.lite.ProtocolType, still in use, count: 1, list:
  (r0v0 com.couchbase.lite.ProtocolType) from 0x0023: INVOKE 
  (r2v3 java.util.EnumMap)
  (r0v0 com.couchbase.lite.ProtocolType)
  (wrap com.couchbase.lite.internal.sockets.MessageFraming:0x0021: SGET  A[WRAPPED] com.couchbase.lite.internal.sockets.MessageFraming.NO_FRAMING com.couchbase.lite.internal.sockets.MessageFraming)
 INTERFACE call: java.util.Map.put(java.lang.Object, java.lang.Object):java.lang.Object A[MD:(K, V):V (c)]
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
/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public final class ProtocolType {
    MESSAGE_STREAM,
    BYTE_STREAM;

    private static final Map<ProtocolType, MessageFraming> PROTOCOL_TYPES;

    static {
        EnumMap enumMap = new EnumMap(ProtocolType.class);
        enumMap.put(new ProtocolType(), MessageFraming.NO_FRAMING);
        enumMap.put(new ProtocolType(), MessageFraming.CLIENT_FRAMING);
        PROTOCOL_TYPES = Collections.unmodifiableMap(enumMap);
    }

    private ProtocolType() {
        super(str, i);
    }

    static MessageFraming getFramingForProtocol(ProtocolType protocolType) {
        return (MessageFraming) Preconditions.assertNotNull(PROTOCOL_TYPES.get(protocolType), "protocol");
    }

    public static ProtocolType valueOf(String str) {
        return (ProtocolType) Enum.valueOf(ProtocolType.class, str);
    }

    public static ProtocolType[] values() {
        return (ProtocolType[]) $VALUES.clone();
    }
}
