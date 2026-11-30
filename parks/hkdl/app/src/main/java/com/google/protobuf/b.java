package com.google.protobuf;

import com.google.protobuf.q0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class b<MessageType extends q0> implements y0<MessageType> {
    private static final p a = p.b();

    private MessageType c(MessageType messagetype) throws a0 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw d(messagetype).a().k(messagetype);
    }

    private l1 d(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).newUninitializedMessageException() : new l1(messagetype);
    }

    @Override // com.google.protobuf.y0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType a(h hVar, p pVar) throws a0 {
        return (MessageType) c(f(hVar, pVar));
    }

    public MessageType f(h hVar, p pVar) throws a0 {
        i iVarQ = hVar.q();
        MessageType messagetypeB = b(iVarQ, pVar);
        try {
            iVarQ.a(0);
            return messagetypeB;
        } catch (a0 e) {
            throw e.k(messagetypeB);
        }
    }
}
