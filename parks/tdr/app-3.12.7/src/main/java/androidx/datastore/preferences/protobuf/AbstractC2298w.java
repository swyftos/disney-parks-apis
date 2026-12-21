package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC2298w;
import androidx.datastore.preferences.protobuf.AbstractC2298w.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class AbstractC2298w<MessageType extends AbstractC2298w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2277a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC2298w<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected m0 unknownFields = m0.c();

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$a */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class a<MessageType extends AbstractC2298w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC2277a.AbstractC0209a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f18339a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f18340b;

        protected a(MessageType messagetype) {
            this.f18339a = messagetype;
            if (messagetype.B()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f18340b = (MessageType) w();
        }

        private static <MessageType> void v(MessageType messagetype, MessageType messagetype2) {
            b0.a().d(messagetype).a(messagetype, messagetype2);
        }

        private MessageType w() {
            return (MessageType) this.f18339a.J();
        }

        @Override // androidx.datastore.preferences.protobuf.Q
        public final boolean isInitialized() {
            return AbstractC2298w.A(this.f18340b, false);
        }

        @Override // androidx.datastore.preferences.protobuf.P.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) H();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw AbstractC2277a.AbstractC0209a.l(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.P.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public MessageType H() {
            if (!this.f18340b.B()) {
                return this.f18340b;
            }
            this.f18340b.C();
            return this.f18340b;
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.f18340b = (MessageType) H();
            return buildertype;
        }

        protected final void p() {
            if (this.f18340b.B()) {
                return;
            }
            q();
        }

        protected void q() {
            MessageType messagetype = (MessageType) w();
            v(messagetype, this.f18340b);
            this.f18340b = messagetype;
        }

        @Override // androidx.datastore.preferences.protobuf.Q
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.f18339a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.datastore.preferences.protobuf.AbstractC2277a.AbstractC0209a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public BuilderType g(MessageType messagetype) {
            return (BuilderType) u(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.P.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public BuilderType I(AbstractC2284h abstractC2284h, C2290n c2290n) throws IOException {
            p();
            try {
                b0.a().d(this.f18340b).b(this.f18340b, C2285i.Q(abstractC2284h), c2290n);
                return this;
            } catch (RuntimeException e10) {
                if (e10.getCause() instanceof IOException) {
                    throw ((IOException) e10.getCause());
                }
                throw e10;
            }
        }

        public BuilderType u(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            p();
            v(this.f18340b, messagetype);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$b */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    protected static class b<T extends AbstractC2298w<T, ?>> extends AbstractC2278b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f18341b;

        public b(T t10) {
            this.f18341b = t10;
        }

        @Override // androidx.datastore.preferences.protobuf.Y
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T b(AbstractC2284h abstractC2284h, C2290n c2290n) throws InvalidProtocolBufferException {
            return (T) AbstractC2298w.L(this.f18341b, abstractC2284h, c2290n);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$c */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC2298w<MessageType, BuilderType> implements Q {
        protected C2294s<d> extensions = C2294s.h();

        C2294s<d> P() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2298w, androidx.datastore.preferences.protobuf.Q
        public /* bridge */ /* synthetic */ P getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2298w, androidx.datastore.preferences.protobuf.P
        public /* bridge */ /* synthetic */ P.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC2298w, androidx.datastore.preferences.protobuf.P
        public /* bridge */ /* synthetic */ P.a toBuilder() {
            return super.toBuilder();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$d */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class d implements C2294s.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f18342a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final q0.b f18343b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f18344c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f18345d;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.C2294s.b
        public P.a A(P.a aVar, P p10) {
            return ((a) aVar).u((AbstractC2298w) p10);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f18342a - dVar.f18342a;
        }

        public C2300y.d<?> b() {
            return null;
        }

        @Override // androidx.datastore.preferences.protobuf.C2294s.b
        public q0.c getLiteJavaType() {
            return this.f18343b.a();
        }

        @Override // androidx.datastore.preferences.protobuf.C2294s.b
        public q0.b getLiteType() {
            return this.f18343b;
        }

        @Override // androidx.datastore.preferences.protobuf.C2294s.b
        public int getNumber() {
            return this.f18342a;
        }

        @Override // androidx.datastore.preferences.protobuf.C2294s.b
        public boolean isPacked() {
            return this.f18345d;
        }

        @Override // androidx.datastore.preferences.protobuf.C2294s.b
        public boolean isRepeated() {
            return this.f18344c;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$e */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class e<ContainingType extends P, Type> extends AbstractC2288l<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final P f18346a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f18347b;

        public q0.b a() {
            return this.f18347b.getLiteType();
        }

        public P b() {
            return this.f18346a;
        }

        public int c() {
            return this.f18347b.getNumber();
        }

        public boolean d() {
            return this.f18347b.f18344c;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$f */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public enum f {
        GET_MEMOIZED_IS_INITIALIZED,
        SET_MEMOIZED_IS_INITIALIZED,
        BUILD_MESSAGE_INFO,
        NEW_MUTABLE_INSTANCE,
        NEW_BUILDER,
        GET_DEFAULT_INSTANCE,
        GET_PARSER
    }

    protected static final <T extends AbstractC2298w<T, ?>> boolean A(T t10, boolean z10) {
        byte bByteValue = ((Byte) t10.r(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = b0.a().d(t10).d(t10);
        if (z10) {
            t10.s(f.SET_MEMOIZED_IS_INITIALIZED, zD ? t10 : null);
        }
        return zD;
    }

    protected static <E> C2300y.i<E> E(C2300y.i<E> iVar) {
        int size = iVar.size();
        return iVar.F(size == 0 ? 10 : size * 2);
    }

    protected static Object G(P p10, String str, Object[] objArr) {
        return new d0(p10, str, objArr);
    }

    protected static <T extends AbstractC2298w<T, ?>> T K(T t10, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) l(L(t10, AbstractC2284h.g(inputStream), C2290n.b()));
    }

    static <T extends AbstractC2298w<T, ?>> T L(T t10, AbstractC2284h abstractC2284h, C2290n c2290n) throws InvalidProtocolBufferException {
        T t11 = (T) t10.J();
        try {
            f0 f0VarD = b0.a().d(t11);
            f0VarD.b(t11, C2285i.Q(abstractC2284h), c2290n);
            f0VarD.c(t11);
            return t11;
        } catch (InvalidProtocolBufferException e10) {
            e = e10;
            if (e.a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.k(t11);
        } catch (UninitializedMessageException e11) {
            throw e11.a().k(t11);
        } catch (IOException e12) {
            if (e12.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e12.getCause());
            }
            throw new InvalidProtocolBufferException(e12).k(t11);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e13.getCause());
            }
            throw e13;
        }
    }

    protected static <T extends AbstractC2298w<?, ?>> void M(Class<T> cls, T t10) {
        t10.D();
        defaultInstanceMap.put(cls, t10);
    }

    private static <T extends AbstractC2298w<T, ?>> T l(T t10) throws InvalidProtocolBufferException {
        if (t10 == null || t10.isInitialized()) {
            return t10;
        }
        throw t10.h().a().k(t10);
    }

    private int p(f0<?> f0Var) {
        return f0Var == null ? b0.a().d(this).e(this) : f0Var.e(this);
    }

    protected static <E> C2300y.i<E> u() {
        return c0.g();
    }

    static <T extends AbstractC2298w<?, ?>> T v(Class<T> cls) {
        T t10 = (T) defaultInstanceMap.get(cls);
        if (t10 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t10 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (t10 != null) {
            return t10;
        }
        T t11 = (T) ((AbstractC2298w) o0.i(cls)).getDefaultInstanceForType();
        if (t11 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t11);
        return t11;
    }

    static Object z(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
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
        b0.a().d(this).c(this);
        D();
    }

    void D() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    @Override // androidx.datastore.preferences.protobuf.P
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public final BuilderType newBuilderForType() {
        return (BuilderType) r(f.NEW_BUILDER);
    }

    MessageType J() {
        return (MessageType) r(f.NEW_MUTABLE_INSTANCE);
    }

    void N(int i10) {
        this.memoizedHashCode = i10;
    }

    @Override // androidx.datastore.preferences.protobuf.P
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) r(f.NEW_BUILDER)).u(this);
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public void d(CodedOutputStream codedOutputStream) throws IOException {
        b0.a().d(this).h(this, C2286j.P(codedOutputStream));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2277a
    int e() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return b0.a().d(this).i(this, (AbstractC2298w) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2277a
    int f(f0 f0Var) {
        if (!B()) {
            if (e() != Integer.MAX_VALUE) {
                return e();
            }
            int iP = p(f0Var);
            i(iP);
            return iP;
        }
        int iP2 = p(f0Var);
        if (iP2 >= 0) {
            return iP2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iP2);
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public final Y<MessageType> getParserForType() {
        return (Y) r(f.GET_PARSER);
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public int getSerializedSize() {
        return f(null);
    }

    public int hashCode() {
        if (B()) {
            return o();
        }
        if (y()) {
            N(o());
        }
        return x();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC2277a
    void i(int i10) {
        if (i10 >= 0) {
            this.memoizedSerializedSize = (i10 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i10);
        }
    }

    @Override // androidx.datastore.preferences.protobuf.Q
    public final boolean isInitialized() {
        return A(this, true);
    }

    Object k() throws Exception {
        return r(f.BUILD_MESSAGE_INFO);
    }

    void m() {
        this.memoizedHashCode = 0;
    }

    void n() {
        i(Integer.MAX_VALUE);
    }

    int o() {
        return b0.a().d(this).g(this);
    }

    protected final <MessageType extends AbstractC2298w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType q() {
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
        return S.f(this, super.toString());
    }

    @Override // androidx.datastore.preferences.protobuf.Q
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
