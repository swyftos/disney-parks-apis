package com.google.protobuf;

import com.google.protobuf.b;
import com.google.protobuf.b.a;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class b<MessageType extends b<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements k1 {
    protected int memoizedHashCode = 0;

    protected static <T> void addAll(Iterable<T> iterable, List<? super T> list) {
        a.a(iterable, list);
    }

    protected static void checkByteStringIsUtf8(j jVar) throws IllegalArgumentException {
        if (!jVar.y()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    private String getSerializingExceptionMessage(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    int getMemoizedSerializedSize() {
        throw new UnsupportedOperationException();
    }

    int getSerializedSize(i2 i2Var) {
        int memoizedSerializedSize = getMemoizedSerializedSize();
        if (memoizedSerializedSize != -1) {
            return memoizedSerializedSize;
        }
        int iD = i2Var.d(this);
        setMemoizedSerializedSize(iD);
        return iD;
    }

    v2 newUninitializedMessageException() {
        return new v2(this);
    }

    void setMemoizedSerializedSize(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.k1
    public byte[] toByteArray() {
        try {
            byte[] bArr = new byte[getSerializedSize()];
            m mVarH0 = m.h0(bArr);
            writeTo(mVarH0);
            mVarH0.d();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("byte array"), e);
        }
    }

    @Override // com.google.protobuf.k1
    public j toByteString() {
        try {
            j.h hVarA = j.A(getSerializedSize());
            writeTo(hVarA.b());
            return hVarA.a();
        } catch (IOException e) {
            throw new RuntimeException(getSerializingExceptionMessage("ByteString"), e);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream) throws IOException {
        int serializedSize = getSerializedSize();
        m mVarG0 = m.g0(outputStream, m.K(m.Y(serializedSize) + serializedSize));
        mVarG0.a1(serializedSize);
        writeTo(mVarG0);
        mVarG0.d0();
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        m mVarG0 = m.g0(outputStream, m.K(getSerializedSize()));
        writeTo(mVarG0);
        mVarG0.d0();
    }

    public static abstract class a<MessageType extends b<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> implements k1.a {
        protected static <T> void a(Iterable<T> iterable, List<? super T> list) {
            m0.a(iterable);
            if (!(iterable instanceof u0)) {
                if (iterable instanceof z1) {
                    list.addAll((Collection) iterable);
                    return;
                } else {
                    b(iterable, list);
                    return;
                }
            }
            List<?> underlyingElements = ((u0) iterable).getUnderlyingElements();
            u0 u0Var = (u0) list;
            int size = list.size();
            for (Object obj : underlyingElements) {
                if (obj == null) {
                    String str = "Element at index " + (u0Var.size() - size) + " is null.";
                    for (int size2 = u0Var.size() - 1; size2 >= size; size2--) {
                        u0Var.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                if (obj instanceof j) {
                    u0Var.w((j) obj);
                } else {
                    u0Var.add((String) obj);
                }
            }
        }

        private static <T> void b(Iterable<T> iterable, List<? super T> list) {
            if ((list instanceof ArrayList) && (iterable instanceof Collection)) {
                ((ArrayList) list).ensureCapacity(list.size() + ((Collection) iterable).size());
            }
            int size = list.size();
            for (T t : iterable) {
                if (t == null) {
                    String str = "Element at index " + (list.size() - size) + " is null.";
                    for (int size2 = list.size() - 1; size2 >= size; size2--) {
                        list.remove(size2);
                    }
                    throw new NullPointerException(str);
                }
                list.add(t);
            }
        }

        private String c(String str) {
            return "Reading " + getClass().getName() + " from a " + str + " threw an IOException (should never happen).";
        }

        protected static v2 e(k1 k1Var) {
            return new v2(k1Var);
        }

        @Override // 
        /* JADX INFO: renamed from: clone */
        public abstract BuilderType mo348clone();

        protected abstract BuilderType d(MessageType messagetype);

        public boolean mergeDelimitedFrom(InputStream inputStream, z zVar) throws IOException {
            int i = inputStream.read();
            if (i == -1) {
                return false;
            }
            mo357mergeFrom((InputStream) new C0008a(inputStream, k.E(i, inputStream)), zVar);
            return true;
        }

        @Override // com.google.protobuf.k1.a
        public abstract BuilderType mergeFrom(k kVar, z zVar) throws IOException;

        /* JADX INFO: renamed from: com.google.protobuf.b$a$a, reason: collision with other inner class name */
        static final class C0008a extends FilterInputStream {
            private int a;

            C0008a(InputStream inputStream, int i) {
                super(inputStream);
                this.a = i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int available() throws IOException {
                return Math.min(super.available(), this.a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read() throws IOException {
                if (this.a <= 0) {
                    return -1;
                }
                int i = super.read();
                if (i >= 0) {
                    this.a--;
                }
                return i;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public long skip(long j) throws IOException {
                int iSkip = (int) super.skip(Math.min(j, this.a));
                if (iSkip >= 0) {
                    this.a -= iSkip;
                }
                return iSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public int read(byte[] bArr, int i, int i2) throws IOException {
                int i3 = this.a;
                if (i3 <= 0) {
                    return -1;
                }
                int i4 = super.read(bArr, i, Math.min(i2, i3));
                if (i4 >= 0) {
                    this.a -= i4;
                }
                return i4;
            }
        }

        public boolean mergeDelimitedFrom(InputStream inputStream) throws IOException {
            return mergeDelimitedFrom(inputStream, z.b());
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo355mergeFrom(k kVar) throws IOException {
            return (BuilderType) mergeFrom(kVar, z.b());
        }

        public BuilderType mergeFrom(j jVar) throws n0 {
            try {
                k kVarB = jVar.B();
                mo355mergeFrom(kVarB);
                kVarB.a(0);
                return this;
            } catch (n0 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(c("ByteString"), e2);
            }
        }

        public BuilderType mergeFrom(j jVar, z zVar) throws n0 {
            try {
                k kVarB = jVar.B();
                mergeFrom(kVarB, zVar);
                kVarB.a(0);
                return this;
            } catch (n0 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(c("ByteString"), e2);
            }
        }

        @Override // com.google.protobuf.k1.a, com.google.protobuf.h1.a
        public BuilderType mergeFrom(byte[] bArr) throws n0 {
            return (BuilderType) mo349mergeFrom(bArr, 0, bArr.length);
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo349mergeFrom(byte[] bArr, int i, int i2) throws n0 {
            try {
                k kVarN = k.n(bArr, i, i2);
                mo355mergeFrom(kVarN);
                kVarN.a(0);
                return this;
            } catch (n0 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(c("byte array"), e2);
            }
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo358mergeFrom(byte[] bArr, z zVar) throws n0 {
            return (BuilderType) mo350mergeFrom(bArr, 0, bArr.length, zVar);
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom */
        public BuilderType mo350mergeFrom(byte[] bArr, int i, int i2, z zVar) throws n0 {
            try {
                k kVarN = k.n(bArr, i, i2);
                mergeFrom(kVarN, zVar);
                kVarN.a(0);
                return this;
            } catch (n0 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException(c("byte array"), e2);
            }
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo356mergeFrom(InputStream inputStream) throws IOException {
            k kVarH = k.h(inputStream);
            mo355mergeFrom(kVarH);
            kVarH.a(0);
            return this;
        }

        @Override // 
        /* JADX INFO: renamed from: mergeFrom, reason: merged with bridge method [inline-methods] */
        public BuilderType mo357mergeFrom(InputStream inputStream, z zVar) throws IOException {
            k kVarH = k.h(inputStream);
            mergeFrom(kVarH, zVar);
            kVarH.a(0);
            return this;
        }

        @Override // com.google.protobuf.k1.a
        public BuilderType mergeFrom(k1 k1Var) {
            if (getDefaultInstanceForType().getClass().isInstance(k1Var)) {
                return (BuilderType) d((b) k1Var);
            }
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
    }
}
