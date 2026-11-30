package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import p008k1.d3;
import p008k1.h2;
import p008k1.i2;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 x2\u00020\u0001:\u0001xJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\bJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0004H'¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H'¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H'¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\u0004H'¢\u0006\u0004\b\u001c\u0010\bJ#\u0010\u001f\u001a\u00020\u0004\"\u0004\b\u0000\u0010\f2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001dH'¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0004H'¢\u0006\u0004\b!\u0010\bJ\u000f\u0010\"\u001a\u00020\u0004H'¢\u0006\u0004\b\"\u0010\bJ!\u0010#\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b#\u0010\rJ\u000f\u0010$\u001a\u00020\u0004H'¢\u0006\u0004\b$\u0010\bJ\u000f\u0010%\u001a\u00020\u0004H'¢\u0006\u0004\b%\u0010\bJ\u000f\u0010&\u001a\u00020\u0004H'¢\u0006\u0004\b&\u0010\bJ\u0017\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020\u0002H'¢\u0006\u0004\b(\u0010\u0006JB\u0010-\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u001f\"\u0004\b\u0001\u0010\f2\u0006\u0010)\u001a\u00028\u00002\u001d\u0010,\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040*¢\u0006\u0002\b+H'¢\u0006\u0004\b-\u0010.J\u0011\u0010/\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b/\u00100J\u0019\u00101\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b1\u00102J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0018\u00103J\u0017\u00104\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0017H\u0017¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00172\u0006\u0010)\u001a\u000206H\u0017¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u0002H\u0017¢\u0006\u0004\b9\u0010:J\u0017\u0010<\u001a\u00020\u00172\u0006\u0010)\u001a\u00020;H\u0017¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u00172\u0006\u0010)\u001a\u00020>H\u0017¢\u0006\u0004\b?\u0010@J\u0019\u0010A\u001a\u00020\u00172\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u0017¢\u0006\u0004\bA\u00103J\u0017\u0010D\u001a\u00020\u00042\u0006\u0010C\u001a\u00020BH'¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u00172\u0006\u0010F\u001a\u00020\u00172\u0006\u0010G\u001a\u00020\u0002H'¢\u0006\u0004\bH\u0010IJ\u001d\u0010K\u001a\u00020\u00042\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00040\u001dH'¢\u0006\u0004\bK\u0010 J#\u0010M\u001a\u00028\u0000\"\u0004\b\u0000\u0010\f2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000LH'¢\u0006\u0004\bM\u0010NJ#\u0010R\u001a\u00020\u00042\u0012\u0010Q\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030P0OH'¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\u0004H'¢\u0006\u0004\bT\u0010\bJ\u001b\u0010U\u001a\u00020\u00042\n\u0010)\u001a\u0006\u0012\u0002\b\u00030PH'¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0004H'¢\u0006\u0004\bW\u0010\bJ\u000f\u0010X\u001a\u00020\u0004H&¢\u0006\u0004\bX\u0010\bJ\u000f\u0010Z\u001a\u00020YH'¢\u0006\u0004\bZ\u0010[R\u001e\u0010`\u001a\u0006\u0012\u0002\b\u00030\\8&X§\u0004¢\u0006\f\u0012\u0004\b_\u0010\b\u001a\u0004\b]\u0010^R\u001a\u0010d\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\bc\u0010\b\u001a\u0004\ba\u0010bR\u001a\u0010g\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\bf\u0010\b\u001a\u0004\be\u0010bR\u001a\u0010j\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\bi\u0010\b\u001a\u0004\bh\u0010bR\u001c\u0010n\u001a\u0004\u0018\u00010B8&X§\u0004¢\u0006\f\u0012\u0004\bm\u0010\b\u001a\u0004\bk\u0010lR\u001a\u0010r\u001a\u00020\u00028VX\u0097\u0004¢\u0006\f\u0012\u0004\bq\u0010\b\u001a\u0004\bo\u0010pR\u001e\u0010w\u001a\u00060>j\u0002`s8&X§\u0004¢\u0006\f\u0012\u0004\bv\u0010\b\u001a\u0004\bt\u0010uR\u001a\u0010z\u001a\u00020\u00028&X§\u0004¢\u0006\f\u0012\u0004\by\u0010\b\u001a\u0004\bx\u0010pR\u0014\u0010~\u001a\u00020{8&X¦\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}R\u0017\u0010\u0082\u0001\u001a\u00020\u007f8&X¦\u0004¢\u0006\b\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0087\u0001\u001a\u00030\u0083\u00018gX§\u0004¢\u0006\u000f\u0012\u0005\b\u0086\u0001\u0010\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\u0082\u0001\u0002\u0088\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0089\u0001À\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/Composer;", "", "", "key", "", "N", "(I)V", "Z", "()V", "v", "t", "dataKey", "T", "(ILjava/lang/Object;)V", "Y", "S", "J", "D", "(I)Landroidx/compose/runtime/Composer;", "Lk1/d3;", "F", "()Lk1/d3;", "r", "", "changed", "b", "(Z)V", "G", "n", "Lkotlin/Function0;", "factory", "V", "(Lkotlin/jvm/functions/Function0;)V", "j", "l", "q", "M", "U", "y", "marker", "h", "value", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "O", "()Ljava/lang/Object;", "I", "(Ljava/lang/Object;)V", "(Ljava/lang/Object;)Z", "w", "(Z)Z", "", "B", "(C)Z", "z", "(I)Z", "", "x", "(F)Z", "", "A", "(J)Z", "R", "Lk1/i2;", "scope", "P", "(Lk1/i2;)V", "parametersChanged", "flags", "g", "(ZI)Z", "effect", "m", "Lk1/x;", "p", "(Lk1/x;)Ljava/lang/Object;", "", "Lk1/h2;", "values", "d", "([Lk1/h2;)V", "W", "o", "(Lk1/h2;)V", "k", "K", "Lk1/t;", "u", "()Lk1/t;", "Lk1/c;", "E", "()Lk1/c;", "getApplier$annotations", "applier", "C", "()Z", "getInserting$annotations", "inserting", "c", "getSkipping$annotations", "skipping", "s", "getDefaultsInvalid$annotations", "defaultsInvalid", "L", "()Lk1/i2;", "getRecomposeScope$annotations", "recomposeScope", "X", "()I", "getCompoundKeyHash$annotations", "compoundKeyHash", "Landroidx/compose/runtime/CompositeKeyHashCode;", "f", "()J", "getCompositeKeyHashCode$annotations", "compositeKeyHashCode", "a", "getCurrentMarker$annotations", "currentMarker", "Lk1/c0;", "i", "()Lk1/c0;", "currentCompositionLocalMap", "Lx1/e;", "Q", "()Lx1/e;", "compositionData", "Lkotlin/coroutines/CoroutineContext;", "H", "()Lkotlin/coroutines/CoroutineContext;", "getApplyCoroutineContext$annotations", "applyCoroutineContext", "Landroidx/compose/runtime/b;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface Composer {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f4516a;

    /* JADX INFO: renamed from: androidx.compose.runtime.Composer$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/runtime/Composer$a;", "", "<init>", "()V", "b", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "Empty", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f4516a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private static final Object Empty = new C0052a();

        /* JADX INFO: renamed from: androidx.compose.runtime.Composer$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/runtime/Composer$a$a", "", "", "toString", "()Ljava/lang/String;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0052a {
            C0052a() {
            }

            public String toString() {
                return "Empty";
            }
        }

        private Companion() {
        }

        public final Object a() {
            return Empty;
        }
    }

    default boolean A(long value) {
        return A(value);
    }

    default boolean B(char value) {
        return B(value);
    }

    boolean C();

    Composer D(int key);

    p008k1.c<?> E();

    d3 F();

    void G();

    CoroutineContext H();

    void I(Object value);

    void J();

    void K();

    i2 L();

    void M();

    void N(int key);

    Object O();

    void P(i2 scope);

    x1.e Q();

    default boolean R(Object value) {
        return changed(value);
    }

    void S();

    void T(int key, Object dataKey);

    void U();

    <T> void V(Function0<? extends T> factory);

    void W();

    default int X() {
        return Long.hashCode(f());
    }

    void Y();

    void Z();

    int a();

    void b(boolean changed);

    boolean c();

    boolean changed(Object value);

    void d(h2<?>[] values);

    <V, T> void e(V value, Function2<? super T, ? super V, Unit> block);

    long f();

    boolean g(boolean parametersChanged, int flags);

    void h(int marker);

    p008k1.c0 i();

    void j();

    void k();

    void l();

    void m(Function0<Unit> effect);

    void n();

    void o(h2<?> value);

    <T> T p(p008k1.x<T> key);

    void q(int key, Object dataKey);

    void r();

    boolean s();

    void t();

    p008k1.t u();

    void v(int key);

    default boolean w(boolean value) {
        return w(value);
    }

    default boolean x(float value) {
        return x(value);
    }

    void y();

    default boolean z(int value) {
        return z(value);
    }
}
