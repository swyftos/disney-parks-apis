package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.P;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2278b<MessageType extends P> implements Y<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C2290n f18091a = C2290n.b();

    private MessageType c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw d(messagetype).a().k(messagetype);
    }

    private UninitializedMessageException d(MessageType messagetype) {
        return messagetype instanceof AbstractC2277a ? ((AbstractC2277a) messagetype).h() : new UninitializedMessageException(messagetype);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType a(AbstractC2283g abstractC2283g, C2290n c2290n) throws InvalidProtocolBufferException {
        return (MessageType) c(f(abstractC2283g, c2290n));
    }

    public MessageType f(AbstractC2283g abstractC2283g, C2290n c2290n) throws InvalidProtocolBufferException {
        AbstractC2284h abstractC2284hU = abstractC2283g.u();
        MessageType messagetypeB = b(abstractC2284hU, c2290n);
        try {
            abstractC2284hU.a(0);
            return messagetypeB;
        } catch (InvalidProtocolBufferException e10) {
            throw e10.k(messagetypeB);
        }
    }
}
