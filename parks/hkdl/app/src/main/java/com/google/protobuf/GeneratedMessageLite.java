package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.GeneratedMessageLite.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected n1 unknownFields = n1.c();

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType> extends GeneratedMessageLite<MessageType, BuilderType> implements r0 {
        protected u<c> extensions = u.h();

        u<c> a() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }
    }

    public static abstract class a<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.a.AbstractC0036a<MessageType, BuilderType> {
        private final MessageType a;
        protected MessageType b;

        protected a(MessageType messagetype) {
            this.a = messagetype;
            if (messagetype.isMutable()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.b = (MessageType) s();
        }

        private static <MessageType> void r(MessageType messagetype, MessageType messagetype2) {
            b1.a().d(messagetype).a(messagetype, messagetype2);
        }

        private MessageType s() {
            return (MessageType) this.a.newMutableInstance();
        }

        @Override // com.google.protobuf.q0.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) f();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw com.google.protobuf.a.AbstractC0036a.e(messagetype);
        }

        @Override // com.google.protobuf.q0.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public MessageType f() {
            if (!this.b.isMutable()) {
                return this.b;
            }
            this.b.makeImmutable();
            return this.b;
        }

        @Override // com.google.protobuf.r0
        public final boolean isInitialized() {
            return GeneratedMessageLite.isInitialized(this.b, false);
        }

        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.b = (MessageType) f();
            return buildertype;
        }

        protected final void k() {
            if (this.b.isMutable()) {
                return;
            }
            l();
        }

        protected void l() {
            MessageType messagetype = (MessageType) s();
            r(messagetype, this.b);
            this.b = messagetype;
        }

        @Override // com.google.protobuf.r0
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.a.AbstractC0036a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public BuilderType c(MessageType messagetype) {
            return (BuilderType) p(messagetype);
        }

        @Override // com.google.protobuf.q0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public BuilderType X(i iVar, p pVar) throws IOException {
            k();
            try {
                b1.a().d(this.b).g(this.b, j.P(iVar), pVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        public BuilderType p(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            k();
            r(this.b, messagetype);
            return this;
        }
    }

    protected static class b<T extends GeneratedMessageLite<T, ?>> extends com.google.protobuf.b<T> {
        private final T b;

        public b(T t) {
            this.b = t;
        }

        @Override // com.google.protobuf.y0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T b(i iVar, p pVar) throws a0 {
            return (T) GeneratedMessageLite.parsePartialFrom(this.b, iVar, pVar);
        }
    }

    static final class c implements u.b<c> {
        final z.d<?> a;
        final int b;
        final s1.b c;
        final boolean d;
        final boolean e;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.u.b
        public q0.a a(q0.a aVar, q0 q0Var) {
            return ((a) aVar).p((GeneratedMessageLite) q0Var);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.b - cVar.b;
        }

        public z.d<?> c() {
            return this.a;
        }

        @Override // com.google.protobuf.u.b
        public s1.c getLiteJavaType() {
            return this.c.getJavaType();
        }

        @Override // com.google.protobuf.u.b
        public s1.b getLiteType() {
            return this.c;
        }

        @Override // com.google.protobuf.u.b
        public int getNumber() {
            return this.b;
        }

        @Override // com.google.protobuf.u.b
        public boolean isPacked() {
            return this.e;
        }

        @Override // com.google.protobuf.u.b
        public boolean isRepeated() {
            return this.d;
        }
    }

    public static class d<ContainingType extends q0, Type> extends n<ContainingType, Type> {
        final q0 a;
        final c b;

        public s1.b a() {
            return this.b.getLiteType();
        }

        public q0 b() {
            return this.a;
        }

        public int c() {
            return this.b.getNumber();
        }

        public boolean d() {
            return this.b.d;
        }
    }

    public enum e {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    private static <T extends GeneratedMessageLite<T, ?>> T checkMessageInitialized(T t) throws a0 {
        if (t == null || t.isInitialized()) {
            return t;
        }
        throw t.newUninitializedMessageException().a().k(t);
    }

    private int computeSerializedSize(f1<?> f1Var) {
        return f1Var == null ? b1.a().d(this).d(this) : f1Var.d(this);
    }

    protected static z.g emptyIntList() {
        return y.g();
    }

    protected static z.h emptyLongList() {
        return h0.g();
    }

    protected static <E> z.i<E> emptyProtobufList() {
        return c1.d();
    }

    static <T extends GeneratedMessageLite<?, ?>> T getDefaultInstance(Class<T> cls) {
        T t = (T) defaultInstanceMap.get(cls);
        if (t == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (t != null) {
            return t;
        }
        T t2 = (T) ((GeneratedMessageLite) q1.k(cls)).getDefaultInstanceForType();
        if (t2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t2);
        return t2;
    }

    static Object invokeOrDie(java.lang.reflect.Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.z$g] */
    protected static z.g mutableCopy(z.g gVar) {
        int size = gVar.size();
        return gVar.b2(size == 0 ? 10 : size * 2);
    }

    protected static Object newMessageInfo(q0 q0Var, String str, Object[] objArr) {
        return new d1(q0Var, str, objArr);
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T t, InputStream inputStream) throws a0 {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, p.b()));
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T t, byte[] bArr) throws a0 {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, p.b()));
    }

    private static <T extends GeneratedMessageLite<T, ?>> T parsePartialDelimitedFrom(T t, InputStream inputStream, p pVar) throws a0 {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            i iVarF = i.f(new com.google.protobuf.a.AbstractC0036a.C0037a(inputStream, i.v(i, inputStream)));
            T t2 = (T) parsePartialFrom(t, iVarF, pVar);
            try {
                iVarF.a(0);
                return t2;
            } catch (a0 e2) {
                throw e2.k(t2);
            }
        } catch (a0 e3) {
            if (e3.a()) {
                throw new a0(e3);
            }
            throw e3;
        } catch (IOException e4) {
            throw new a0(e4);
        }
    }

    static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T t, i iVar, p pVar) throws a0 {
        T t2 = (T) t.newMutableInstance();
        try {
            f1 f1VarD = b1.a().d(t2);
            f1VarD.g(t2, j.P(iVar), pVar);
            f1VarD.c(t2);
            return t2;
        } catch (a0 e2) {
            e = e2;
            if (e.a()) {
                e = new a0(e);
            }
            throw e.k(t2);
        } catch (l1 e3) {
            throw e3.a().k(t2);
        } catch (IOException e4) {
            if (e4.getCause() instanceof a0) {
                throw ((a0) e4.getCause());
            }
            throw new a0(e4).k(t2);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof a0) {
                throw ((a0) e5.getCause());
            }
            throw e5;
        }
    }

    protected static <T extends GeneratedMessageLite<?, ?>> void registerDefaultInstance(Class<T> cls, T t) {
        t.markImmutable();
        defaultInstanceMap.put(cls, t);
    }

    Object buildMessageInfo() throws Exception {
        return dynamicMethod(e.BUILD_MESSAGE_INFO);
    }

    void clearMemoizedHashCode() {
        this.memoizedHashCode = 0;
    }

    void clearMemoizedSerializedSize() {
        setMemoizedSerializedSize(Integer.MAX_VALUE);
    }

    int computeHashCode() {
        return b1.a().d(this).hashCode(this);
    }

    protected final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType createBuilder() {
        return (BuilderType) dynamicMethod(e.NEW_BUILDER);
    }

    protected Object dynamicMethod(e eVar, Object obj) {
        return dynamicMethod(eVar, obj, null);
    }

    protected abstract Object dynamicMethod(e eVar, Object obj, Object obj2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return b1.a().d(this).equals(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    @Override // com.google.protobuf.a
    int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.protobuf.q0
    public final y0<MessageType> getParserForType() {
        return (y0) dynamicMethod(e.GET_PARSER);
    }

    @Override // com.google.protobuf.a
    int getSerializedSize(f1 f1Var) {
        if (!isMutable()) {
            if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
                return getMemoizedSerializedSize();
            }
            int iComputeSerializedSize = computeSerializedSize(f1Var);
            setMemoizedSerializedSize(iComputeSerializedSize);
            return iComputeSerializedSize;
        }
        int iComputeSerializedSize2 = computeSerializedSize(f1Var);
        if (iComputeSerializedSize2 >= 0) {
            return iComputeSerializedSize2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iComputeSerializedSize2);
    }

    public int hashCode() {
        if (isMutable()) {
            return computeHashCode();
        }
        if (hashCodeIsNotMemoized()) {
            setMemoizedHashCode(computeHashCode());
        }
        return getMemoizedHashCode();
    }

    boolean hashCodeIsNotMemoized() {
        return getMemoizedHashCode() == 0;
    }

    @Override // com.google.protobuf.r0
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    boolean isMutable() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    protected void makeImmutable() {
        b1.a().d(this).c(this);
        markImmutable();
    }

    void markImmutable() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    MessageType newMutableInstance() {
        return (MessageType) dynamicMethod(e.NEW_MUTABLE_INSTANCE);
    }

    void setMemoizedHashCode(int i) {
        this.memoizedHashCode = i;
    }

    @Override // com.google.protobuf.a
    void setMemoizedSerializedSize(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
    }

    public String toString() {
        return s0.f(this, super.toString());
    }

    @Override // com.google.protobuf.q0
    public void writeTo(k kVar) throws IOException {
        b1.a().d(this).e(this, l.P(kVar));
    }

    protected static final <T extends GeneratedMessageLite<T, ?>> boolean isInitialized(T t, boolean z) {
        byte bByteValue = ((Byte) t.dynamicMethod(e.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zB = b1.a().d(t).b(t);
        if (z) {
            t.dynamicMethod(e.SET_MEMOIZED_IS_INITIALIZED, zB ? t : null);
        }
        return zB;
    }

    protected Object dynamicMethod(e eVar) {
        return dynamicMethod(eVar, null, null);
    }

    @Override // com.google.protobuf.r0
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) dynamicMethod(e.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.protobuf.q0
    public final BuilderType newBuilderForType() {
        return (BuilderType) dynamicMethod(e.NEW_BUILDER);
    }

    @Override // com.google.protobuf.q0
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) dynamicMethod(e.NEW_BUILDER)).p(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.z$h] */
    protected static z.h mutableCopy(z.h hVar) {
        int size = hVar.size();
        return hVar.b2(size == 0 ? 10 : size * 2);
    }

    protected static <E> z.i<E> mutableCopy(z.i<E> iVar) {
        int size = iVar.size();
        return iVar.b2(size == 0 ? 10 : size * 2);
    }

    @Override // com.google.protobuf.q0
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    private static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T t, byte[] bArr, int i, int i2, p pVar) throws a0 {
        T t2 = (T) t.newMutableInstance();
        try {
            f1 f1VarD = b1.a().d(t2);
            f1VarD.f(t2, bArr, i, i + i2, new com.google.protobuf.e.b(pVar));
            f1VarD.c(t2);
            return t2;
        } catch (a0 e2) {
            a0 a0Var = e2;
            if (a0Var.a()) {
                a0Var = new a0(a0Var);
            }
            throw a0Var.k(t2);
        } catch (l1 e3) {
            throw e3.a().k(t2);
        } catch (IOException e4) {
            if (e4.getCause() instanceof a0) {
                throw ((a0) e4.getCause());
            }
            throw new a0(e4).k(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw a0.m().k(t2);
        }
    }
}
