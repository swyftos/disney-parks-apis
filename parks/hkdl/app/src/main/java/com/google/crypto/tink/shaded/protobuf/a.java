package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.a;
import com.google.crypto.tink.shaded.protobuf.a.AbstractC0029a;
import java.io.IOException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0029a<MessageType, BuilderType>> implements s0 {
    protected int memoizedHashCode = 0;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0029a<MessageType extends a<MessageType, BuilderType>, BuilderType extends AbstractC0029a<MessageType, BuilderType>> implements s0.a {
        protected static m1 d(s0 s0Var) {
            return new m1(s0Var);
        }

        protected abstract BuilderType b(MessageType messagetype);

        @Override // com.google.crypto.tink.shaded.protobuf.s0.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public BuilderType l0(s0 s0Var) {
            if (getDefaultInstanceForType().getClass().isInstance(s0Var)) {
                return (BuilderType) b((a) s0Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }

    private String d(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    int b() {
        throw new UnsupportedOperationException();
    }

    int c(g1 g1Var) {
        int iB = b();
        if (iB != -1) {
            return iB;
        }
        int iD = g1Var.d(this);
        g(iD);
        return iD;
    }

    m1 e() {
        return new m1(this);
    }

    void g(int i) {
        throw new UnsupportedOperationException();
    }

    public byte[] h() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            k kVarC0 = k.c0(bArr);
            a(kVarC0);
            kVarC0.c();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(d("byte array"), e);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.s0
    public h toByteString() {
        try {
            h.C0030h c0030hN = h.n(getSerializedSize());
            a(c0030hN.b());
            return c0030hN.a();
        } catch (IOException e) {
            throw new RuntimeException(d("ByteString"), e);
        }
    }
}
