package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.P;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: AbstractParser.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0805b<MessageType extends P> implements Y<MessageType> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0817n f8739a = C0817n.b();

    private MessageType c(MessageType messagetype) throws InvalidProtocolBufferException {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw d(messagetype).a().k(messagetype);
    }

    private UninitializedMessageException d(MessageType messagetype) {
        return messagetype instanceof AbstractC0804a ? ((AbstractC0804a) messagetype).h() : new UninitializedMessageException(messagetype);
    }

    @Override // androidx.datastore.preferences.protobuf.Y
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public MessageType a(AbstractC0810g abstractC0810g, C0817n c0817n) throws InvalidProtocolBufferException {
        return (MessageType) c(f(abstractC0810g, c0817n));
    }

    public MessageType f(AbstractC0810g abstractC0810g, C0817n c0817n) throws InvalidProtocolBufferException {
        AbstractC0811h abstractC0811hU = abstractC0810g.u();
        MessageType messagetypeB = b(abstractC0811hU, c0817n);
        try {
            abstractC0811hU.a(0);
            return messagetypeB;
        } catch (InvalidProtocolBufferException e5) {
            throw e5.k(messagetypeB);
        }
    }
}
