package com.google.protobuf;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.GeneratedMessageLite.a;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.b<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected y2 unknownFields = y2.c();

    public static abstract class ExtendableMessage<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType> extends GeneratedMessageLite<MessageType, BuilderType> implements l1 {
        protected f0<c> extensions = f0.p();

        f0<c> a() {
            if (this.extensions.A()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.l1
        public /* bridge */ /* synthetic */ k1 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.k1
        public /* bridge */ /* synthetic */ k1.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // com.google.protobuf.GeneratedMessageLite, com.google.protobuf.k1
        public /* bridge */ /* synthetic */ k1.a toBuilder() {
            return super.toBuilder();
        }
    }

    public static abstract class a<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.protobuf.b.a<MessageType, BuilderType> {
        private final MessageType a;
        protected MessageType b;

        protected a(MessageType messagetype) {
            this.a = messagetype;
            if (messagetype.isMutable()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.b = (MessageType) t();
        }

        private static <MessageType> void s(MessageType messagetype, MessageType messagetype2) {
            b2.a().e(messagetype).a(messagetype, messagetype2);
        }

        private MessageType t() {
            return (MessageType) this.a.newMutableInstance();
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw com.google.protobuf.b.a.e(messagetype);
        }

        @Override // com.google.protobuf.k1.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public MessageType buildPartial() {
            if (!this.b.isMutable()) {
                return this.b;
            }
            this.b.makeImmutable();
            return this.b;
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo348clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.b = (MessageType) buildPartial();
            return buildertype;
        }

        protected final void i() {
            if (this.b.isMutable()) {
                return;
            }
            j();
        }

        @Override // com.google.protobuf.l1
        public final boolean isInitialized() {
            return GeneratedMessageLite.isInitialized(this.b, false);
        }

        protected void j() {
            MessageType messagetype = (MessageType) t();
            s(messagetype, this.b);
            this.b = messagetype;
        }

        @Override // com.google.protobuf.l1
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public BuilderType d(MessageType messagetype) {
            return (BuilderType) o(messagetype);
        }

        @Override // com.google.protobuf.b.a, com.google.protobuf.k1.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public BuilderType mergeFrom(k kVar, z zVar) throws IOException {
            i();
            try {
                b2.a().e(this.b).g(this.b, l.Q(kVar), zVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        public BuilderType o(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            i();
            s(this.b, messagetype);
            return this;
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo349mergeFrom(byte[] bArr, int i, int i2) throws n0 {
            return (BuilderType) mergeFrom(bArr, i, i2, z.b());
        }

        @Override // com.google.protobuf.b.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public BuilderType mo350mergeFrom(byte[] bArr, int i, int i2, z zVar) throws n0 {
            i();
            try {
                b2.a().e(this.b).f(this.b, bArr, i, i + i2, new com.google.protobuf.f.b(zVar));
                return this;
            } catch (n0 e) {
                throw e;
            } catch (IOException e2) {
                throw new RuntimeException("Reading from byte array should not throw IOException.", e2);
            } catch (IndexOutOfBoundsException unused) {
                throw n0.m();
            }
        }
    }

    protected static class b<T extends GeneratedMessageLite<T, ?>> extends com.google.protobuf.c<T> {
        private final T a;

        public b(T t) {
            this.a = t;
        }

        @Override // com.google.protobuf.y1
        /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
        public T j(k kVar, z zVar) throws n0 {
            return (T) GeneratedMessageLite.parsePartialFrom(this.a, kVar, zVar);
        }

        @Override // com.google.protobuf.c
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public T F(byte[] bArr, int i, int i2, z zVar) throws n0 {
            return (T) GeneratedMessageLite.parsePartialFrom(this.a, bArr, i, i2, zVar);
        }
    }

    static final class c implements f0.c<c> {
        final m0.d<?> a;
        final int b;
        final e3.b c;
        final boolean d;
        final boolean e;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            return this.b - cVar.b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.f0.c
        public k1.a b(k1.a aVar, k1 k1Var) {
            return ((a) aVar).o((GeneratedMessageLite) k1Var);
        }

        public m0.d<?> c() {
            return this.a;
        }

        @Override // com.google.protobuf.f0.c
        public e3.c getLiteJavaType() {
            return this.c.getJavaType();
        }

        @Override // com.google.protobuf.f0.c
        public e3.b getLiteType() {
            return this.c;
        }

        @Override // com.google.protobuf.f0.c
        public int getNumber() {
            return this.b;
        }

        @Override // com.google.protobuf.f0.c
        public boolean isPacked() {
            return this.e;
        }

        @Override // com.google.protobuf.f0.c
        public boolean isRepeated() {
            return this.d;
        }
    }

    public static class d<ContainingType extends k1, Type> extends w<ContainingType, Type> {
        final k1 a;
        final c b;

        public e3.b a() {
            return this.b.getLiteType();
        }

        public k1 b() {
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

    protected static final class f implements Serializable {
        private static final long serialVersionUID = 0;
        private final Class<?> a;
        private final String b;
        private final byte[] c;

        f(k1 k1Var) {
            this.a = k1Var.getClass();
            this.b = k1Var.getClass().getName();
            this.c = k1Var.toByteArray();
        }

        @Deprecated
        private Object a() throws ObjectStreamException {
            try {
                Field declaredField = b().getDeclaredField("defaultInstance");
                declaredField.setAccessible(true);
                return ((k1) declaredField.get(null)).newBuilderForType().mergeFrom(this.c).buildPartial();
            } catch (n0 e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.b, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException e4) {
                throw new RuntimeException("Unable to find defaultInstance in " + this.b, e4);
            } catch (SecurityException e5) {
                throw new RuntimeException("Unable to call defaultInstance in " + this.b, e5);
            }
        }

        private Class<?> b() throws ClassNotFoundException {
            Class<?> cls = this.a;
            return cls != null ? cls : Class.forName(this.b);
        }

        protected Object readResolve() throws ObjectStreamException {
            try {
                Field declaredField = b().getDeclaredField("DEFAULT_INSTANCE");
                declaredField.setAccessible(true);
                return ((k1) declaredField.get(null)).newBuilderForType().mergeFrom(this.c).buildPartial();
            } catch (n0 e) {
                throw new RuntimeException("Unable to understand proto buffer", e);
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException("Unable to find proto buffer class: " + this.b, e2);
            } catch (IllegalAccessException e3) {
                throw new RuntimeException("Unable to call parsePartialFrom", e3);
            } catch (NoSuchFieldException unused) {
                return a();
            } catch (SecurityException e4) {
                throw new RuntimeException("Unable to call DEFAULT_INSTANCE in " + this.b, e4);
            }
        }
    }

    private static <T extends GeneratedMessageLite<T, ?>> T checkMessageInitialized(T t) throws n0 {
        if (t == null || t.isInitialized()) {
            return t;
        }
        throw t.newUninitializedMessageException().a().k(t);
    }

    private int computeSerializedSize(i2<?> i2Var) {
        return i2Var == null ? b2.a().e(this).d(this) : i2Var.d(this);
    }

    protected static m0.g emptyIntList() {
        return l0.g();
    }

    protected static m0.i emptyLongList() {
        return w0.h();
    }

    protected static <E> m0.j<E> emptyProtobufList() {
        return c2.e();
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
        T t2 = (T) ((GeneratedMessageLite) c3.l(cls)).getDefaultInstanceForType();
        if (t2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t2);
        return t2;
    }

    static Object invokeOrDie(Method method, Object obj, Object... objArr) {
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

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.m0$g] */
    protected static m0.g mutableCopy(m0.g gVar) {
        int size = gVar.size();
        return gVar.b2(size == 0 ? 10 : size * 2);
    }

    protected static Object newMessageInfo(k1 k1Var, String str, Object[] objArr) {
        return new e2(k1Var, str, objArr);
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T t, InputStream inputStream) throws n0 {
        return (T) checkMessageInitialized(parsePartialDelimitedFrom(t, inputStream, z.b()));
    }

    protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T t, byte[] bArr) throws n0 {
        return (T) checkMessageInitialized(parsePartialFrom(t, bArr, 0, bArr.length, z.b()));
    }

    private static <T extends GeneratedMessageLite<T, ?>> T parsePartialDelimitedFrom(T t, InputStream inputStream, z zVar) throws n0 {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            k kVarH = k.h(new com.google.protobuf.b.a.C0008a(inputStream, k.E(i, inputStream)));
            T t2 = (T) parsePartialFrom(t, kVarH, zVar);
            try {
                kVarH.a(0);
                return t2;
            } catch (n0 e2) {
                throw e2.k(t2);
            }
        } catch (n0 e3) {
            if (e3.a()) {
                throw new n0(e3);
            }
            throw e3;
        } catch (IOException e4) {
            throw new n0(e4);
        }
    }

    static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T t, k kVar, z zVar) throws n0 {
        T t2 = (T) t.newMutableInstance();
        try {
            i2 i2VarE = b2.a().e(t2);
            i2VarE.g(t2, l.Q(kVar), zVar);
            i2VarE.c(t2);
            return t2;
        } catch (n0 e2) {
            e = e2;
            if (e.a()) {
                e = new n0(e);
            }
            throw e.k(t2);
        } catch (v2 e3) {
            throw e3.a().k(t2);
        } catch (IOException e4) {
            if (e4.getCause() instanceof n0) {
                throw ((n0) e4.getCause());
            }
            throw new n0(e4).k(t2);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof n0) {
                throw ((n0) e5.getCause());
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
        return b2.a().e(this).hashCode(this);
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
            return b2.a().e(this).equals(this, (GeneratedMessageLite) obj);
        }
        return false;
    }

    int getMemoizedHashCode() {
        return this.memoizedHashCode;
    }

    @Override // com.google.protobuf.b
    int getMemoizedSerializedSize() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.protobuf.k1
    public final y1<MessageType> getParserForType() {
        return (y1) dynamicMethod(e.GET_PARSER);
    }

    @Override // com.google.protobuf.b
    int getSerializedSize(i2 i2Var) {
        if (!isMutable()) {
            if (getMemoizedSerializedSize() != Integer.MAX_VALUE) {
                return getMemoizedSerializedSize();
            }
            int iComputeSerializedSize = computeSerializedSize(i2Var);
            setMemoizedSerializedSize(iComputeSerializedSize);
            return iComputeSerializedSize;
        }
        int iComputeSerializedSize2 = computeSerializedSize(i2Var);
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

    @Override // com.google.protobuf.l1
    public final boolean isInitialized() {
        return isInitialized(this, true);
    }

    boolean isMutable() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    protected void makeImmutable() {
        b2.a().e(this).c(this);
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

    @Override // com.google.protobuf.b
    void setMemoizedSerializedSize(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
    }

    public String toString() {
        return m1.f(this, super.toString());
    }

    @Override // com.google.protobuf.k1
    public void writeTo(m mVar) throws IOException {
        b2.a().e(this).e(this, n.T(mVar));
    }

    protected static final <T extends GeneratedMessageLite<T, ?>> boolean isInitialized(T t, boolean z) {
        byte bByteValue = ((Byte) t.dynamicMethod(e.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zB = b2.a().e(t).b(t);
        if (z) {
            t.dynamicMethod(e.SET_MEMOIZED_IS_INITIALIZED, zB ? t : null);
        }
        return zB;
    }

    protected Object dynamicMethod(e eVar) {
        return dynamicMethod(eVar, null, null);
    }

    @Override // com.google.protobuf.l1
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) dynamicMethod(e.GET_DEFAULT_INSTANCE);
    }

    @Override // com.google.protobuf.k1
    public final BuilderType newBuilderForType() {
        return (BuilderType) dynamicMethod(e.NEW_BUILDER);
    }

    @Override // com.google.protobuf.k1
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) dynamicMethod(e.NEW_BUILDER)).o(this);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.google.protobuf.m0$i] */
    protected static m0.i mutableCopy(m0.i iVar) {
        int size = iVar.size();
        return iVar.b2(size == 0 ? 10 : size * 2);
    }

    protected static <E> m0.j<E> mutableCopy(m0.j<E> jVar) {
        int size = jVar.size();
        return jVar.b2(size == 0 ? 10 : size * 2);
    }

    @Override // com.google.protobuf.k1
    public int getSerializedSize() {
        return getSerializedSize(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T t, byte[] bArr, int i, int i2, z zVar) throws n0 {
        T t2 = (T) t.newMutableInstance();
        try {
            i2 i2VarE = b2.a().e(t2);
            i2VarE.f(t2, bArr, i, i + i2, new com.google.protobuf.f.b(zVar));
            i2VarE.c(t2);
            return t2;
        } catch (n0 e2) {
            n0 n0Var = e2;
            if (n0Var.a()) {
                n0Var = new n0(n0Var);
            }
            throw n0Var.k(t2);
        } catch (v2 e3) {
            throw e3.a().k(t2);
        } catch (IOException e4) {
            if (e4.getCause() instanceof n0) {
                throw ((n0) e4.getCause());
            }
            throw new n0(e4).k(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw n0.m().k(t2);
        }
    }
}
