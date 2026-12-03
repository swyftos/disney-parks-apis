package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC0825w;
import androidx.datastore.preferences.protobuf.AbstractC0825w.a;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: GeneratedMessageLite.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class AbstractC0825w<MessageType extends AbstractC0825w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC0804a<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC0825w<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize = -1;
    protected m0 unknownFields = m0.c();

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$a */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class a<MessageType extends AbstractC0825w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> extends AbstractC0804a.AbstractC0093a<MessageType, BuilderType> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final MessageType f8987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected MessageType f8988b;

        protected a(MessageType messagetype) {
            this.f8987a = messagetype;
            if (messagetype.B()) {
                throw new IllegalArgumentException("Default instance must be immutable.");
            }
            this.f8988b = (MessageType) w();
        }

        private static <MessageType> void v(MessageType messagetype, MessageType messagetype2) {
            b0.a().d(messagetype).a(messagetype, messagetype2);
        }

        private MessageType w() {
            return (MessageType) this.f8987a.I();
        }

        @Override // androidx.datastore.preferences.protobuf.Q
        public final boolean isInitialized() {
            return AbstractC0825w.A(this.f8988b, false);
        }

        @Override // androidx.datastore.preferences.protobuf.P.a
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final MessageType build() {
            MessageType messagetype = (MessageType) G();
            if (messagetype.isInitialized()) {
                return messagetype;
            }
            throw AbstractC0804a.AbstractC0093a.l(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.P.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public MessageType G() {
            if (!this.f8988b.B()) {
                return this.f8988b;
            }
            this.f8988b.C();
            return this.f8988b;
        }

        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public BuilderType clone() {
            BuilderType buildertype = (BuilderType) getDefaultInstanceForType().newBuilderForType();
            buildertype.f8988b = (MessageType) G();
            return buildertype;
        }

        protected final void p() {
            if (this.f8988b.B()) {
                return;
            }
            q();
        }

        protected void q() {
            MessageType messagetype = (MessageType) w();
            v(messagetype, this.f8988b);
            this.f8988b = messagetype;
        }

        @Override // androidx.datastore.preferences.protobuf.Q
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public MessageType getDefaultInstanceForType() {
            return this.f8987a;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // androidx.datastore.preferences.protobuf.AbstractC0804a.AbstractC0093a
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public BuilderType g(MessageType messagetype) {
            return (BuilderType) u(messagetype);
        }

        @Override // androidx.datastore.preferences.protobuf.P.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public BuilderType O(AbstractC0811h abstractC0811h, C0817n c0817n) throws IOException {
            p();
            try {
                b0.a().d(this.f8988b).b(this.f8988b, C0812i.Q(abstractC0811h), c0817n);
                return this;
            } catch (RuntimeException e5) {
                if (e5.getCause() instanceof IOException) {
                    throw ((IOException) e5.getCause());
                }
                throw e5;
            }
        }

        public BuilderType u(MessageType messagetype) {
            if (getDefaultInstanceForType().equals(messagetype)) {
                return this;
            }
            p();
            v(this.f8988b, messagetype);
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$b */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    protected static class b<T extends AbstractC0825w<T, ?>> extends AbstractC0805b<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final T f8989b;

        public b(T t5) {
            this.f8989b = t5;
        }

        @Override // androidx.datastore.preferences.protobuf.Y
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public T b(AbstractC0811h abstractC0811h, C0817n c0817n) throws InvalidProtocolBufferException {
            return (T) AbstractC0825w.K(this.f8989b, abstractC0811h, c0817n);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$c */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static abstract class c<MessageType extends c<MessageType, BuilderType>, BuilderType> extends AbstractC0825w<MessageType, BuilderType> implements Q {
        protected C0821s<d> extensions = C0821s.h();

        C0821s<d> P() {
            if (this.extensions.o()) {
                this.extensions = this.extensions.clone();
            }
            return this.extensions;
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0825w, androidx.datastore.preferences.protobuf.Q
        public /* bridge */ /* synthetic */ P getDefaultInstanceForType() {
            return super.getDefaultInstanceForType();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0825w, androidx.datastore.preferences.protobuf.P
        public /* bridge */ /* synthetic */ P.a newBuilderForType() {
            return super.newBuilderForType();
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC0825w, androidx.datastore.preferences.protobuf.P
        public /* bridge */ /* synthetic */ P.a toBuilder() {
            return super.toBuilder();
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$d */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    static final class d implements C0821s.b<d> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f8990a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final q0.b f8991b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f8992c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f8993d;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.datastore.preferences.protobuf.C0821s.b
        public P.a B(P.a aVar, P p5) {
            return ((a) aVar).u((AbstractC0825w) p5);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(d dVar) {
            return this.f8990a - dVar.f8990a;
        }

        public C0827y.d<?> b() {
            return null;
        }

        @Override // androidx.datastore.preferences.protobuf.C0821s.b
        public q0.c getLiteJavaType() {
            return this.f8991b.a();
        }

        @Override // androidx.datastore.preferences.protobuf.C0821s.b
        public q0.b getLiteType() {
            return this.f8991b;
        }

        @Override // androidx.datastore.preferences.protobuf.C0821s.b
        public int getNumber() {
            return this.f8990a;
        }

        @Override // androidx.datastore.preferences.protobuf.C0821s.b
        public boolean isPacked() {
            return this.f8993d;
        }

        @Override // androidx.datastore.preferences.protobuf.C0821s.b
        public boolean isRepeated() {
            return this.f8992c;
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.w$e */
    /* JADX INFO: compiled from: GeneratedMessageLite.java */
    public static class e<ContainingType extends P, Type> extends AbstractC0815l<ContainingType, Type> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final P f8994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final d f8995b;

        public q0.b a() {
            return this.f8995b.getLiteType();
        }

        public P b() {
            return this.f8994a;
        }

        public int c() {
            return this.f8995b.getNumber();
        }

        public boolean d() {
            return this.f8995b.f8992c;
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

    protected static final <T extends AbstractC0825w<T, ?>> boolean A(T t5, boolean z4) {
        byte bByteValue = ((Byte) t5.r(f.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zD = b0.a().d(t5).d(t5);
        if (z4) {
            t5.s(f.SET_MEMOIZED_IS_INITIALIZED, zD ? t5 : null);
        }
        return zD;
    }

    protected static <E> C0827y.i<E> E(C0827y.i<E> iVar) {
        int size = iVar.size();
        return iVar.H(size == 0 ? 10 : size * 2);
    }

    protected static Object H(P p5, String str, Object[] objArr) {
        return new d0(p5, str, objArr);
    }

    protected static <T extends AbstractC0825w<T, ?>> T J(T t5, InputStream inputStream) throws InvalidProtocolBufferException {
        return (T) l(K(t5, AbstractC0811h.g(inputStream), C0817n.b()));
    }

    static <T extends AbstractC0825w<T, ?>> T K(T t5, AbstractC0811h abstractC0811h, C0817n c0817n) throws InvalidProtocolBufferException {
        T t6 = (T) t5.I();
        try {
            f0 f0VarD = b0.a().d(t6);
            f0VarD.b(t6, C0812i.Q(abstractC0811h), c0817n);
            f0VarD.c(t6);
            return t6;
        } catch (InvalidProtocolBufferException e5) {
            e = e5;
            if (e.a()) {
                e = new InvalidProtocolBufferException(e);
            }
            throw e.k(t6);
        } catch (UninitializedMessageException e6) {
            throw e6.a().k(t6);
        } catch (IOException e7) {
            if (e7.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e7.getCause());
            }
            throw new InvalidProtocolBufferException(e7).k(t6);
        } catch (RuntimeException e8) {
            if (e8.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e8.getCause());
            }
            throw e8;
        }
    }

    protected static <T extends AbstractC0825w<?, ?>> void L(Class<T> cls, T t5) {
        t5.D();
        defaultInstanceMap.put(cls, t5);
    }

    private static <T extends AbstractC0825w<T, ?>> T l(T t5) throws InvalidProtocolBufferException {
        if (t5 == null || t5.isInitialized()) {
            return t5;
        }
        throw t5.h().a().k(t5);
    }

    private int p(f0<?> f0Var) {
        return f0Var == null ? b0.a().d(this).e(this) : f0Var.e(this);
    }

    protected static <E> C0827y.i<E> u() {
        return c0.g();
    }

    static <T extends AbstractC0825w<?, ?>> T v(Class<T> cls) {
        T t5 = (T) defaultInstanceMap.get(cls);
        if (t5 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                t5 = (T) defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e5) {
                throw new IllegalStateException("Class initialization cannot fail.", e5);
            }
        }
        if (t5 != null) {
            return t5;
        }
        T t6 = (T) ((AbstractC0825w) o0.i(cls)).getDefaultInstanceForType();
        if (t6 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, t6);
        return t6;
    }

    static Object z(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e5) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e5);
        } catch (InvocationTargetException e6) {
            Throwable cause = e6.getCause();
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

    MessageType I() {
        return (MessageType) r(f.NEW_MUTABLE_INSTANCE);
    }

    void M(int i5) {
        this.memoizedHashCode = i5;
    }

    @Override // androidx.datastore.preferences.protobuf.P
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final BuilderType toBuilder() {
        return (BuilderType) ((a) r(f.NEW_BUILDER)).u(this);
    }

    @Override // androidx.datastore.preferences.protobuf.P
    public void d(CodedOutputStream codedOutputStream) throws IOException {
        b0.a().d(this).h(this, C0813j.P(codedOutputStream));
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0804a
    int e() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return b0.a().d(this).i(this, (AbstractC0825w) obj);
        }
        return false;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0804a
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
            M(o());
        }
        return x();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC0804a
    void i(int i5) {
        if (i5 >= 0) {
            this.memoizedSerializedSize = (i5 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i5);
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

    protected final <MessageType extends AbstractC0825w<MessageType, BuilderType>, BuilderType extends a<MessageType, BuilderType>> BuilderType q() {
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
