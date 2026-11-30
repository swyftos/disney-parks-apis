package com.google.crypto.tink.shaded.protobuf;

import com.google.crypto.tink.shaded.protobuf.y;
import com.google.crypto.tink.shaded.protobuf.y.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes35.dex */
public abstract class y<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, y<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected o1 unknownFields = o1.c();

    public static abstract class a<MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends com.google.crypto.tink.shaded.protobuf.a.AbstractC0029a<MessageType, BuilderType> {
        private final MessageType a;
        protected MessageType b;

        protected a(MessageType messagetype) {
            this.a = messagetype;
            if (messagetype.z()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.b = (MessageType) p();
        }

        private static <MessageType> void o(MessageType messagetype, MessageType messagetype2) {
            c1.a().d(messagetype).a(messagetype, messagetype2);
        }

        private MessageType p() {
            return (MessageType) this.a.F();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s0.a
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw com.google.crypto.tink.shaded.protobuf.a.AbstractC0029a.d(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s0.a
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public MessageType buildPartial() {
            if (!this.b.z()) {
                return this.b;
            }
            this.b.A();
            return this.b;
        }

        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.b = (MessageType) buildPartial();
            return buildertype;
        }

        protected final void h() {
            if (this.b.z()) {
                return;
            }
            i();
        }

        protected void i() {
            MessageType messagetype = (MessageType) p();
            o(messagetype, this.b);
            this.b = messagetype;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t0
        public final boolean isInitialized() {
            return y.y(this.b, false);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.t0
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.crypto.tink.shaded.protobuf.a.AbstractC0029a
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public BuilderType b(MessageType messagetype) {
            return (BuilderType) n(messagetype);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.s0.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public BuilderType A1(i iVar, p pVar) throws IOException {
            h();
            try {
                c1.a().d(this.b).f(this.b, j.P(iVar), pVar);
                return this;
            } catch (RuntimeException e) {
                if (e.getCause() instanceof IOException) {
                    throw ((IOException) e.getCause());
                }
                throw e;
            }
        }

        public BuilderType n(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            h();
            o(this.b, messagetype);
            return this;
        }
    }

    protected static class b<T extends y<T, ?>> extends com.google.crypto.tink.shaded.protobuf.b<T> {
        private final T b;

        public b(T t) {
            this.b = t;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.a1
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T b(i iVar, p pVar) throws b0 {
            return (T) y.K(this.b, iVar, pVar);
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends y<MessageType, BuilderType> implements t0 {
        protected u<d> extensions = u.h();

        u<d> P() {
            if (this.extensions.n()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y, com.google.crypto.tink.shaded.protobuf.t0
        public /* bridge */ /* synthetic */ s0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y, com.google.crypto.tink.shaded.protobuf.s0
        public /* bridge */ /* synthetic */ s0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.y, com.google.crypto.tink.shaded.protobuf.s0
        public /* bridge */ /* synthetic */ s0.a toBuilder() {
            return super.toBuilder();
        }
    }

    static final class d implements u.b<d> {
        final a0.d<?> a;
        final int b;
        final s1.b c;
        final boolean d;
        final boolean e;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.b - dVar.b;
        }

        public a0.d<?> c() {
            return this.a;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.b
        public s1.c getLiteJavaType() {
            return this.c.getJavaType();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.b
        public s1.b getLiteType() {
            return this.c;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.b
        public int getNumber() {
            return this.b;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.b
        public boolean isPacked() {
            return this.e;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.u.b
        public boolean isRepeated() {
            return this.d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.crypto.tink.shaded.protobuf.u.b
        public s0.a l(s0.a aVar, s0 s0Var) {
            return ((a) aVar).n((y) s0Var);
        }
    }

    public static class e<ContainingType extends s0, Type> extends n<ContainingType, Type> {
        final s0 a;
        final d b;

        public s1.b a() {
            return this.b.getLiteType();
        }

        public s0 b() {
            return this.a;
        }

        public int c() {
            return this.b.getNumber();
        }

        public boolean d() {
            return this.b.d;
        }
    }

    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static <E> a0.i<E> C(a0.i<E> iVar) {
        int size = iVar.size();
        return iVar.b(size == 0 ? 10 : size * 2);
    }

    protected static Object E(s0 s0Var, String str, Object[] objArr) {
        return new e1(s0Var, str, objArr);
    }

    protected static <T extends y<T, ?>> T G(T t, h hVar, p pVar) throws b0 {
        return (T) i(J(t, hVar, pVar));
    }

    protected static <T extends y<T, ?>> T H(T t, InputStream inputStream, p pVar) throws b0 {
        return (T) i(K(t, i.g(inputStream), pVar));
    }

    protected static <T extends y<T, ?>> T I(T t, byte[] bArr, p pVar) throws b0 {
        return (T) i(L(t, bArr, UNINITIALIZED_HASH_CODE, bArr.length, pVar));
    }

    private static <T extends y<T, ?>> T J(T t, h hVar, p pVar) throws b0 {
        i iVarP = hVar.p();
        T t2 = (T) K(t, iVarP, pVar);
        try {
            iVarP.a(UNINITIALIZED_HASH_CODE);
            return t2;
        } catch (b0 e2) {
            throw e2.k(t2);
        }
    }

    static <T extends y<T, ?>> T K(T t, i iVar, p pVar) throws b0 {
        T t2 = (T) t.F();
        try {
            g1 g1VarD = c1.a().d(t2);
            g1VarD.f(t2, j.P(iVar), pVar);
            g1VarD.c(t2);
            return t2;
        } catch (b0 e2) {
            e = e2;
            if (e.a()) {
                e = new b0(e);
            }
            throw e.k(t2);
        } catch (m1 e3) {
            throw e3.a().k(t2);
        } catch (IOException e4) {
            if (e4.getCause() instanceof b0) {
                throw ((b0) e4.getCause());
            }
            throw new b0(e4).k(t2);
        } catch (RuntimeException e5) {
            if (e5.getCause() instanceof b0) {
                throw ((b0) e5.getCause());
            }
            throw e5;
        }
    }

    private static <T extends y<T, ?>> T L(T t, byte[] bArr, int i, int i2, p pVar) throws b0 {
        if (i2 == 0) {
            return t;
        }
        T t2 = (T) t.F();
        try {
            g1 g1VarD = c1.a().d(t2);
            g1VarD.e(t2, bArr, i, i + i2, new com.google.crypto.tink.shaded.protobuf.e.b(pVar));
            g1VarD.c(t2);
            return t2;
        } catch (b0 e2) {
            b0 b0Var = e2;
            if (b0Var.a()) {
                b0Var = new b0(b0Var);
            }
            throw b0Var.k(t2);
        } catch (m1 e3) {
            throw e3.a().k(t2);
        } catch (IOException e4) {
            if (e4.getCause() instanceof b0) {
                throw ((b0) e4.getCause());
            }
            throw new b0(e4).k(t2);
        } catch (IndexOutOfBoundsException unused) {
            throw b0.m().k(t2);
        }
    }

    protected static <T extends y<?, ?>> void M(Class<T> cls, T t) {
        t.B();
        defaultInstanceMap.put(cls, t);
    }

    private static <T extends y<T, ?>> T i(T t) throws b0 {
        if (t == null || t.isInitialized()) {
            return t;
        }
        throw t.e().a().k(t);
    }

    private int m(g1<?> g1Var) {
        return g1Var == null ? c1.a().d(this).d(this) : g1Var.d(this);
    }

    protected static <E> a0.i<E> s() {
        return d1.e();
    }

    static <T extends y<?, ?>> T t(Class<T> cls) {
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
        T t2 = (T) ((y) q1.k(cls)).getDefaultInstanceForType();
        if (t2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t2);
        return t2;
    }

    static Object x(Method method, Object obj, Object... objArr) {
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

    protected static final <T extends y<T, ?>> boolean y(T t, boolean z) {
        byte bByteValue = ((Byte) t.p(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zB = c1.a().d(t).b(t);
        if (z) {
            t.q(f.SET_MEMOIZED_IS_INITIALIZED, zB ? t : null);
        }
        return zB;
    }

    protected void A() {
        c1.a().d(this).c(this);
        B();
    }

    void B() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.s0
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public final BuilderType newBuilderForType() {
        return (BuilderType) p(f.NEW_BUILDER);
    }

    MessageType F() {
        return (MessageType) p(f.NEW_MUTABLE_INSTANCE);
    }

    void N(int i) {
        this.memoizedHashCode = i;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.s0
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) p(f.NEW_BUILDER)).n(this);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.s0
    public void a(k kVar) throws IOException {
        c1.a().d(this).g(this, l.P(kVar));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    int b() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    int c(g1 g1Var) {
        if (!z()) {
            if (b() != Integer.MAX_VALUE) {
                return b();
            }
            int iM = m(g1Var);
            f(iM);
            return iM;
        }
        int iM2 = m(g1Var);
        if (iM2 >= 0) {
            return iM2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return c1.a().d(this).equals(this, (y) obj);
        }
        return false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.a
    void f(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.s0
    public final a1<MessageType> getParserForType() {
        return (a1) p(f.GET_PARSER);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.s0
    public int getSerializedSize() {
        return c(null);
    }

    Object h() throws Exception {
        return p(f.BUILD_MESSAGE_INFO);
    }

    public int hashCode() {
        if (z()) {
            return l();
        }
        if (w()) {
            N(l());
        }
        return v();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    public final boolean isInitialized() {
        return y(this, true);
    }

    void j() {
        this.memoizedHashCode = UNINITIALIZED_HASH_CODE;
    }

    void k() {
        f(Integer.MAX_VALUE);
    }

    int l() {
        return c1.a().d(this).hashCode(this);
    }

    protected final <MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType n() {
        return (BuilderType) p(f.NEW_BUILDER);
    }

    protected final <MessageType extends y<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType o(MessageType messagetype) {
        return (BuilderType) n().n(messagetype);
    }

    protected Object p(f fVar) {
        return r(fVar, null, null);
    }

    protected Object q(f fVar, Object obj) {
        return r(fVar, obj, null);
    }

    protected abstract Object r(f fVar, Object obj, Object obj2);

    public String toString() {
        return u0.f(this, super.toString());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.t0
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) p(f.GET_DEFAULT_INSTANCE);
    }

    int v() {
        return this.memoizedHashCode;
    }

    boolean w() {
        return v() == 0;
    }

    boolean z() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }
}
