package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.r0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class b<MessageType extends r0> implements z0<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final o f7687a = o.b();

    private MessageType c(MessageType messagetype) throws a0 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw d(messagetype).a().k(messagetype);
    }

    private m1 d(MessageType messagetype) {
        return messagetype instanceof a ? ((a) messagetype).g() : new m1(messagetype);
    }

    @Override // androidx.datastore.preferences.protobuf.z0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType b(g gVar, o oVar) throws a0 {
        return (MessageType) c(f(gVar, oVar));
    }

    public MessageType f(g gVar, o oVar) throws a0 {
        h hVarO = gVar.o();
        MessageType messagetypeA = a(hVarO, oVar);
        try {
            hVarO.a(0);
            return messagetypeA;
        } catch (a0 e7) {
            throw e7.k(messagetypeA);
        }
    }
}
