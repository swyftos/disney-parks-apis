package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.s0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class b<MessageType extends s0> implements a1<MessageType> {
    private static final p a = p.b();

    private MessageType c(MessageType messagetype) throws b0 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw d(messagetype).a().k(messagetype);
    }

    private m1 d(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).e() : new m1(messagetype);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a1
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType a(h hVar, p pVar) throws b0 {
        return (MessageType) c(f(hVar, pVar));
    }

    public MessageType f(h hVar, p pVar) throws b0 {
        i iVarO = hVar.o();
        MessageType messagetypeB = b(iVarO, pVar);
        try {
            iVarO.a(0);
            return messagetypeB;
        } catch (b0 e) {
            throw e.k(messagetypeB);
        }
    }
}
