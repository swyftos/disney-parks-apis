package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.x.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class x<MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends androidx.datastore.preferences.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, x<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected o1 unknownFields = o1.c();

    public static abstract class a<MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends androidx.datastore.preferences.protobuf.a.AbstractC0102a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f7891a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f7892b;

        protected a(MessageType messagetype) {
            this.f7891a = messagetype;
            if (messagetype.B()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f7892b = (MessageType) t();
        }

        private static <MessageType> void s(MessageType messagetype, MessageType messagetype2) {
            c1.a().d(messagetype).a(messagetype, messagetype2);
        }

        private MessageType t() {
            return (MessageType) this.f7891a.H();
        }

        @Override // androidx.datastore.preferences.protobuf.r0.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) f();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw androidx.datastore.preferences.protobuf.a.AbstractC0102a.g(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.s0
        public final boolean isInitialized() {
            return x.A(this.f7892b, false);
        }

        @Override // androidx.datastore.preferences.protobuf.r0.a
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public MessageType f() {
            if (!this.f7892b.B()) {
                return this.f7892b;
            }
            this.f7892b.C();
            return this.f7892b;
        }

        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.f7892b = (MessageType) f();
            return buildertype;
        }

        protected final void l() {
            if (this.f7892b.B()) {
                return;
            }
            m();
        }

        protected void m() {
            MessageType messagetype = (MessageType) t();
            s(messagetype, this.f7892b);
            this.f7892b = messagetype;
        }

        @Override // androidx.datastore.preferences.protobuf.s0
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.f7891a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0102a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public BuilderType d(MessageType messagetype) {
            return (BuilderType) r(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.r0.a
        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public BuilderType a0(h hVar, o oVar) throws IOException {
            l();
            try {
                c1.a().d(this.f7892b).f(this.f7892b, i.P(hVar), oVar);
                return this;
            } catch (RuntimeException e7) {
                if (e7.getCause() instanceof IOException) {
                    throw ((IOException) e7.getCause());
                }
                throw e7;
            }
        }

        public BuilderType r(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            l();
            s(this.f7892b, messagetype);
            return this;
        }
    }

    protected static class b<T extends x<T, ?>> extends androidx.datastore.preferences.protobuf.b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f7893b;

        public b(T t6) {
            this.f7893b = t6;
        }

        @Override // androidx.datastore.preferences.protobuf.z0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T a(h hVar, o oVar) throws a0 {
            return (T) x.J(this.f7893b, hVar, oVar);
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends x<MessageType, BuilderType> implements s0 {
        protected t<d> extensions = t.h();

        t<d> N() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // androidx.datastore.preferences.protobuf.x, androidx.datastore.preferences.protobuf.s0
        public /* bridge */ /* synthetic */ r0 getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // androidx.datastore.preferences.protobuf.x, androidx.datastore.preferences.protobuf.r0
        public /* bridge */ /* synthetic */ r0.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // androidx.datastore.preferences.protobuf.x, androidx.datastore.preferences.protobuf.r0
        public /* bridge */ /* synthetic */ r0.a toBuilder() {
            return super.toBuilder();
        }
    }

    static final class d implements t.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f7894a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s1.b f7895b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f7896c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f7897d;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f7894a - dVar.f7894a;
        }

        public z.b<?> c() {
            return null;
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public s1.c getLiteJavaType() {
            return this.f7895b.getJavaType();
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public s1.b getLiteType() {
            return this.f7895b;
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public int getNumber() {
            return this.f7894a;
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public boolean isPacked() {
            return this.f7897d;
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public boolean isRepeated() {
            return this.f7896c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.t.b
        public r0.a k(r0.a aVar, r0 r0Var) {
            return ((a) aVar).r((x) r0Var);
        }
    }

    public static class e<ContainingType extends r0, Type> extends m<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r0 f7898a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f7899b;

        public s1.b a() {
            return this.f7899b.getLiteType();
        }

        public r0 b() {
            return this.f7898a;
        }

        public int c() {
            return this.f7899b.getNumber();
        }

        public boolean d() {
            return this.f7899b.f7896c;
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

    protected static final <T extends x<T, ?>> boolean A(T t6, boolean z6) {
        byte bByteValue = ((Byte) t6.r(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zB = c1.a().d(t6).b(t6);
        if (z6) {
            t6.s(f.SET_MEMOIZED_IS_INITIALIZED, zB ? t6 : null);
        }
        return zB;
    }

    protected static <E> z.f<E> E(z.f<E> fVar) {
        int size = fVar.size();
        return fVar.b(size == 0 ? 10 : size * 2);
    }

    protected static Object G(r0 r0Var, String str, Object[] objArr) {
        return new e1(r0Var, str, objArr);
    }

    protected static <T extends x<T, ?>> T I(T t6, InputStream inputStream) throws a0 {
        return (T) k(J(t6, h.g(inputStream), o.b()));
    }

    static <T extends x<T, ?>> T J(T t6, h hVar, o oVar) throws a0 {
        T t7 = (T) t6.H();
        try {
            g1 g1VarD = c1.a().d(t7);
            g1VarD.f(t7, i.P(hVar), oVar);
            g1VarD.c(t7);
            return t7;
        } catch (a0 e7) {
            e = e7;
            if (e.a()) {
                e = new a0(e);
            }
            throw e.k(t7);
        } catch (m1 e8) {
            throw e8.a().k(t7);
        } catch (IOException e9) {
            if (e9.getCause() instanceof a0) {
                throw ((a0) e9.getCause());
            }
            throw new a0(e9).k(t7);
        } catch (RuntimeException e10) {
            if (e10.getCause() instanceof a0) {
                throw ((a0) e10.getCause());
            }
            throw e10;
        }
    }

    protected static <T extends x<?, ?>> void K(Class<T> cls, T t6) {
        t6.D();
        defaultInstanceMap.put(cls, t6);
    }

    private static <T extends x<T, ?>> T k(T t6) throws a0 {
        if (t6 == null || t6.isInitialized()) {
            return t6;
        }
        throw t6.g().a().k(t6);
    }

    private int o(g1<?> g1Var) {
        return g1Var == null ? c1.a().d(this).d(this) : g1Var.d(this);
    }

    protected static <E> z.f<E> u() {
        return d1.d();
    }

    static <T extends x<?, ?>> T v(Class<T> cls) {
        T t6 = (T) defaultInstanceMap.get(cls);
        if (t6 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t6 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e7) {
                throw new IllegalStateException("Class initialization cannot fail.", e7);
            }
        }
        if (t6 != null) {
            return t6;
        }
        T t7 = (T) ((x) q1.i(cls)).getDefaultInstanceForType();
        if (t7 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t7);
        return t7;
    }

    static Object z(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e7) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e7);
        } catch (InvocationTargetException e8) {
            Throwable cause = e8.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    boolean B() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    protected void C() {
        c1.a().d(this).c(this);
        D();
    }

    void D() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final BuilderType newBuilderForType() {
        return (BuilderType) r(f.NEW_BUILDER);
    }

    MessageType H() {
        return (MessageType) r(f.NEW_MUTABLE_INSTANCE);
    }

    void L(int i6) {
        this.memoizedHashCode = i6;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) r(f.NEW_BUILDER)).r(this);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public void a(j jVar) throws IOException {
        c1.a().d(this).e(this, k.P(jVar));
    }

    @Override // androidx.datastore.preferences.protobuf.a
    int c() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.a
    int d(g1 g1Var) {
        if (!B()) {
            if (c() != Integer.MAX_VALUE) {
                return c();
            }
            int iO = o(g1Var);
            h(iO);
            return iO;
        }
        int iO2 = o(g1Var);
        if (iO2 >= 0) {
            return iO2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iO2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return c1.a().d(this).equals(this, (x) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public final z0<MessageType> getParserForType() {
        return (z0) r(f.GET_PARSER);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public int getSerializedSize() {
        return d(null);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    void h(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i6);
        }
    }

    public int hashCode() {
        if (B()) {
            return n();
        }
        if (y()) {
            L(n());
        }
        return x();
    }

    @Override // androidx.datastore.preferences.protobuf.s0
    public final boolean isInitialized() {
        return A(this, true);
    }

    Object j() throws Exception {
        return r(f.BUILD_MESSAGE_INFO);
    }

    void l() {
        this.memoizedHashCode = 0;
    }

    void m() {
        h(Integer.MAX_VALUE);
    }

    int n() {
        return c1.a().d(this).hashCode(this);
    }

    protected final <MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType p() {
        return (BuilderType) r(f.NEW_BUILDER);
    }

    protected Object r(f fVar) {
        return t(fVar, null, null);
    }

    protected Object s(f fVar, Object obj) {
        return t(fVar, obj, null);
    }

    protected abstract Object t(f fVar, Object obj, Object obj2);

    public String toString() {
        return t0.f(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.s0
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) r(f.GET_DEFAULT_INSTANCE);
    }

    int x() {
        return this.memoizedHashCode;
    }

    boolean y() {
        return x() == 0;
    }
}
