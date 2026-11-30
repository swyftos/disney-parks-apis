package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.x.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
public abstract class x<MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends androidx.datastore.preferences.protobuf.a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, x<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected o1 unknownFields = o1.c();

    public static abstract class a<MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends androidx.datastore.preferences.protobuf.a.AbstractC0099a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f7809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f7810b;

        protected a(MessageType messagetype) {
            this.f7809a = messagetype;
            if (messagetype.A()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f7810b = (MessageType) s();
        }

        private static <MessageType> void r(MessageType messagetype, MessageType messagetype2) {
            c1.a().d(messagetype).a(messagetype, messagetype2);
        }

        private MessageType s() {
            return (MessageType) this.f7809a.G();
        }

        @Override // androidx.datastore.preferences.protobuf.r0.a
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) buildPartial();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw androidx.datastore.preferences.protobuf.a.AbstractC0099a.f(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.r0.a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public MessageType buildPartial() {
            if (!this.f7810b.A()) {
                return this.f7810b;
            }
            this.f7810b.B();
            return this.f7810b;
        }

        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.f7810b = (MessageType) buildPartial();
            return buildertype;
        }

        @Override // androidx.datastore.preferences.protobuf.s0
        public final boolean isInitialized() {
            return x.z(this.f7810b, false);
        }

        protected final void j() {
            if (this.f7810b.A()) {
                return;
            }
            k();
        }

        protected void k() {
            MessageType messagetype = (MessageType) s();
            r(messagetype, this.f7810b);
            this.f7810b = messagetype;
        }

        @Override // androidx.datastore.preferences.protobuf.s0
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.f7809a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.datastore.preferences.protobuf.a.AbstractC0099a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public BuilderType d(MessageType messagetype) {
            return (BuilderType) p(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.r0.a
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public BuilderType c0(h hVar, o oVar) throws IOException {
            j();
            try {
                c1.a().d(this.f7810b).f(this.f7810b, i.P(hVar), oVar);
                return this;
            } catch (RuntimeException e6) {
                if (e6.getCause() instanceof IOException) {
                    throw ((IOException) e6.getCause());
                }
                throw e6;
            }
        }

        public BuilderType p(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            j();
            r(this.f7810b, messagetype);
            return this;
        }
    }

    protected static class b<T extends x<T, ?>> extends androidx.datastore.preferences.protobuf.b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f7811b;

        public b(T t5) {
            this.f7811b = t5;
        }

        @Override // androidx.datastore.preferences.protobuf.z0
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T a(h hVar, o oVar) throws a0 {
            return (T) x.I(this.f7811b, hVar, oVar);
        }
    }

    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends x<MessageType, BuilderType> implements s0 {
        protected t<d> extensions = t.h();

        t<d> M() {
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
        final int f7812a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final s1.b f7813b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f7814c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f7815d;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f7812a - dVar.f7812a;
        }

        public z.b<?> c() {
            return null;
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public s1.c getLiteJavaType() {
            return this.f7813b.getJavaType();
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public s1.b getLiteType() {
            return this.f7813b;
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public int getNumber() {
            return this.f7812a;
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public boolean isPacked() {
            return this.f7815d;
        }

        @Override // androidx.datastore.preferences.protobuf.t.b
        public boolean isRepeated() {
            return this.f7814c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.t.b
        public r0.a n(r0.a aVar, r0 r0Var) {
            return ((a) aVar).p((x) r0Var);
        }
    }

    public static class e<ContainingType extends r0, Type> extends m<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final r0 f7816a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f7817b;

        public s1.b a() {
            return this.f7817b.getLiteType();
        }

        public r0 b() {
            return this.f7816a;
        }

        public int c() {
            return this.f7817b.getNumber();
        }

        public boolean d() {
            return this.f7817b.f7814c;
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

    protected static <E> z.f<E> D(z.f<E> fVar) {
        int size = fVar.size();
        return fVar.b(size == 0 ? 10 : size * 2);
    }

    protected static Object F(r0 r0Var, String str, Object[] objArr) {
        return new e1(r0Var, str, objArr);
    }

    protected static <T extends x<T, ?>> T H(T t5, InputStream inputStream) throws a0 {
        return (T) j(I(t5, h.g(inputStream), o.b()));
    }

    static <T extends x<T, ?>> T I(T t5, h hVar, o oVar) throws a0 {
        T t6 = (T) t5.G();
        try {
            g1 g1VarD = c1.a().d(t6);
            g1VarD.f(t6, i.P(hVar), oVar);
            g1VarD.c(t6);
            return t6;
        } catch (a0 e6) {
            e = e6;
            if (e.a()) {
                e = new a0(e);
            }
            throw e.k(t6);
        } catch (m1 e7) {
            throw e7.a().k(t6);
        } catch (IOException e8) {
            if (e8.getCause() instanceof a0) {
                throw ((a0) e8.getCause());
            }
            throw new a0(e8).k(t6);
        } catch (RuntimeException e9) {
            if (e9.getCause() instanceof a0) {
                throw ((a0) e9.getCause());
            }
            throw e9;
        }
    }

    protected static <T extends x<?, ?>> void J(Class<T> cls, T t5) {
        t5.C();
        defaultInstanceMap.put(cls, t5);
    }

    private static <T extends x<T, ?>> T j(T t5) throws a0 {
        if (t5 == null || t5.isInitialized()) {
            return t5;
        }
        throw t5.f().a().k(t5);
    }

    private int o(g1<?> g1Var) {
        return g1Var == null ? c1.a().d(this).d(this) : g1Var.d(this);
    }

    protected static <E> z.f<E> t() {
        return d1.e();
    }

    static <T extends x<?, ?>> T u(Class<T> cls) {
        T t5 = (T) defaultInstanceMap.get(cls);
        if (t5 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t5 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e6) {
                throw new IllegalStateException("Class initialization cannot fail.", e6);
            }
        }
        if (t5 != null) {
            return t5;
        }
        T t6 = (T) ((x) q1.i(cls)).getDefaultInstanceForType();
        if (t6 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t6);
        return t6;
    }

    static Object y(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e6) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e6);
        } catch (InvocationTargetException e7) {
            Throwable cause = e7.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static final <T extends x<T, ?>> boolean z(T t5, boolean z5) {
        byte bByteValue = ((Byte) t5.q(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zB = c1.a().d(t5).b(t5);
        if (z5) {
            t5.r(f.SET_MEMOIZED_IS_INITIALIZED, zB ? t5 : null);
        }
        return zB;
    }

    boolean A() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    protected void B() {
        c1.a().d(this).c(this);
        C();
    }

    void C() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public final BuilderType newBuilderForType() {
        return (BuilderType) q(f.NEW_BUILDER);
    }

    MessageType G() {
        return (MessageType) q(f.NEW_MUTABLE_INSTANCE);
    }

    void K(int i6) {
        this.memoizedHashCode = i6;
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) q(f.NEW_BUILDER)).p(this);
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
        if (!A()) {
            if (c() != Integer.MAX_VALUE) {
                return c();
            }
            int iO = o(g1Var);
            g(iO);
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

    @Override // androidx.datastore.preferences.protobuf.a
    void g(int i6) {
        if (i6 >= 0) {
            this.memoizedSerializedSize = (i6 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i6);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public final z0<MessageType> getParserForType() {
        return (z0) q(f.GET_PARSER);
    }

    @Override // androidx.datastore.preferences.protobuf.r0
    public int getSerializedSize() {
        return d(null);
    }

    public int hashCode() {
        if (A()) {
            return n();
        }
        if (x()) {
            K(n());
        }
        return w();
    }

    Object i() throws Exception {
        return q(f.BUILD_MESSAGE_INFO);
    }

    @Override // androidx.datastore.preferences.protobuf.s0
    public final boolean isInitialized() {
        return z(this, true);
    }

    void k() {
        this.memoizedHashCode = 0;
    }

    void l() {
        g(Integer.MAX_VALUE);
    }

    int n() {
        return c1.a().d(this).hashCode(this);
    }

    protected final <MessageType extends x<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType p() {
        return (BuilderType) q(f.NEW_BUILDER);
    }

    protected Object q(f fVar) {
        return s(fVar, null, null);
    }

    protected Object r(f fVar, Object obj) {
        return s(fVar, obj, null);
    }

    protected abstract Object s(f fVar, Object obj, Object obj2);

    public String toString() {
        return t0.f(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.s0
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public final MessageType getDefaultInstanceForType() {
        return (MessageType) q(f.GET_DEFAULT_INSTANCE);
    }

    int w() {
        return this.memoizedHashCode;
    }

    boolean x() {
        return w() == 0;
    }
}
