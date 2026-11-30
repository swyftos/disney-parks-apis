package com.google.protobuf;

import com.google.protobuf.k1;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class c<MessageType extends k1> implements y1<MessageType> {
    private static final z EMPTY_REGISTRY = z.b();

    private MessageType n(MessageType messagetype) throws n0 {
        if (messagetype == null || messagetype.isInitialized()) {
            return messagetype;
        }
        throw o(messagetype).a().k(messagetype);
    }

    private v2 o(MessageType messagetype) {
        return messagetype instanceof b ? ((b) messagetype).newUninitializedMessageException() : new v2(messagetype);
    }

    public MessageType A(byte[] bArr, int i, int i2, z zVar) throws n0 {
        return (MessageType) n(F(bArr, i, i2, zVar));
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public MessageType m(byte[] bArr, z zVar) throws n0 {
        return (MessageType) A(bArr, 0, bArr.length, zVar);
    }

    public MessageType C(InputStream inputStream, z zVar) throws n0 {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            return (MessageType) E(new b.a.C0008a(inputStream, k.E(i, inputStream)), zVar);
        } catch (IOException e) {
            throw new n0(e);
        }
    }

    public MessageType D(j jVar, z zVar) throws n0 {
        k kVarB = jVar.B();
        MessageType messagetypeJ = j(kVarB, zVar);
        try {
            kVarB.a(0);
            return messagetypeJ;
        } catch (n0 e) {
            throw e.k(messagetypeJ);
        }
    }

    public MessageType E(InputStream inputStream, z zVar) throws n0 {
        k kVarH = k.h(inputStream);
        MessageType messagetypeJ = j(kVarH, zVar);
        try {
            kVarH.a(0);
            return messagetypeJ;
        } catch (n0 e) {
            throw e.k(messagetypeJ);
        }
    }

    public MessageType F(byte[] bArr, int i, int i2, z zVar) throws n0 {
        k kVarN = k.n(bArr, i, i2);
        MessageType messagetypeJ = j(kVarN, zVar);
        try {
            kVarN.a(0);
            return messagetypeJ;
        } catch (n0 e) {
            throw e.k(messagetypeJ);
        }
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public MessageType k(InputStream inputStream) throws n0 {
        return (MessageType) e(inputStream, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public MessageType e(InputStream inputStream, z zVar) throws n0 {
        return (MessageType) n(C(inputStream, zVar));
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public MessageType c(j jVar) throws n0 {
        return (MessageType) b(jVar, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public MessageType b(j jVar, z zVar) throws n0 {
        return (MessageType) n(D(jVar, zVar));
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public MessageType d(k kVar) throws n0 {
        return (MessageType) f(kVar, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public MessageType f(k kVar, z zVar) throws n0 {
        return (MessageType) n(j(kVar, zVar));
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public MessageType g(InputStream inputStream) throws n0 {
        return (MessageType) h(inputStream, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public MessageType h(InputStream inputStream, z zVar) throws n0 {
        return (MessageType) n(E(inputStream, zVar));
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public MessageType i(ByteBuffer byteBuffer) throws n0 {
        return (MessageType) l(byteBuffer, EMPTY_REGISTRY);
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public MessageType l(ByteBuffer byteBuffer, z zVar) throws n0 {
        k kVarK = k.k(byteBuffer);
        MessageType messagetypeJ = j(kVarK, zVar);
        try {
            kVarK.a(0);
            return (MessageType) n(messagetypeJ);
        } catch (n0 e) {
            throw e.k(messagetypeJ);
        }
    }

    @Override // com.google.protobuf.y1
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public MessageType a(byte[] bArr) throws n0 {
        return (MessageType) m(bArr, EMPTY_REGISTRY);
    }
}
