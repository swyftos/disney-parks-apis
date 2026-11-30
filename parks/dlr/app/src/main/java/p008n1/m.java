package p008n1;

import a2.e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\f\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H'¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\u0006J\u000f\u0010\n\u001a\u00020\u0004H'¢\u0006\u0004\b\n\u0010\bJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H'¢\u0006\u0004\b\u000e\u0010\bJ\u000f\u0010\u000f\u001a\u00020\u0004H'¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0004H'¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0014\u001a\u0004\u0018\u00010\u0013H'¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0004H'¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0004H'¢\u0006\u0004\b\u001b\u0010\bJ\u000f\u0010\u001c\u001a\u00020\u0004H'¢\u0006\u0004\b\u001c\u0010\bJ#\u0010\u001d\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001eH'¢\u0006\u0004\b\u001d\u0010 J\u000f\u0010!\u001a\u00020\u0004H'¢\u0006\u0004\b!\u0010\bJ\u000f\u0010\"\u001a\u00020\u0004H'¢\u0006\u0004\b\"\u0010\bJ!\u0010#\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b#\u0010\rJ\u000f\u0010$\u001a\u00020\u0004H'¢\u0006\u0004\b$\u0010\bJ\u000f\u0010%\u001a\u00020\u0004H'¢\u0006\u0004\b%\u0010\bJ\u000f\u0010&\u001a\u00020\u0004H'¢\u0006\u0004\b&\u0010\bJB\u0010,\u001a\u00020\u0004\"\u0004\b\u0000\u0010'\"\u0004\b\u0001\u0010\u001d2\u0006\u0010(\u001a\u00028\u00002\u001d\u0010+\u001a\u0019\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040)¢\u0006\u0002\b*H'¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b.\u0010/J\u0019\u00100\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b0\u00101J\u0019\u0010\u0018\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0001H'¢\u0006\u0004\b\u0018\u00102J\u0017\u00103\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0017H\u0017¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00172\u0006\u0010(\u001a\u000205H\u0017¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u00172\u0006\u0010(\u001a\u00020\u0002H\u0017¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020\u00172\u0006\u0010(\u001a\u00020:H\u0017¢\u0006\u0004\b;\u0010<J\u0017\u0010>\u001a\u00020\u00172\u0006\u0010(\u001a\u00020=H\u0017¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0017¢\u0006\u0004\b@\u00102J\u0017\u0010C\u001a\u00020\u00042\u0006\u0010B\u001a\u00020AH'¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020\u00172\u0006\u0010E\u001a\u00020\u00172\u0006\u0010F\u001a\u00020\u0002H'¢\u0006\u0004\bG\u0010HJ\u001d\u0010J\u001a\u00020\u00042\f\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00040\u001eH'¢\u0006\u0004\bJ\u0010 J#\u0010L\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000KH'¢\u0006\u0004\bL\u0010MJ#\u0010Q\u001a\u00020\u00042\u0012\u0010P\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030O0NH'¢\u0006\u0004\bQ\u0010RJ\u000f\u0010S\u001a\u00020\u0004H'¢\u0006\u0004\bS\u0010\bJ\u001b\u0010T\u001a\u00020\u00042\n\u0010(\u001a\u0006\u0012\u0002\b\u00030OH'¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0004H'¢\u0006\u0004\bV\u0010\bJ\u000f\u0010W\u001a\u00020\u0004H&¢\u0006\u0004\bW\u0010\bJ\u000f\u0010Y\u001a\u00020XH'¢\u0006\u0004\bY\u0010ZR\u001e\u0010_\u001a\u0006\u0012\u0002\b\u00030[8&X§\u0004¢\u0006\f\u0012\u0004\b^\u0010\b\u001a\u0004\b\\\u0010]R\u001a\u0010c\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\bb\u0010\b\u001a\u0004\b`\u0010aR\u001a\u0010f\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\be\u0010\b\u001a\u0004\bd\u0010aR\u001a\u0010i\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\bh\u0010\b\u001a\u0004\bg\u0010aR\u001c\u0010m\u001a\u0004\u0018\u00010A8&X§\u0004¢\u0006\f\u0012\u0004\bl\u0010\b\u001a\u0004\bj\u0010kR\u001a\u0010p\u001a\u00020\u00028VX\u0097\u0004¢\u0006\f\u0012\u0004\bo\u0010\b\u001a\u0004\b'\u0010nR\u001e\u0010u\u001a\u00060=j\u0002`q8&X§\u0004¢\u0006\f\u0012\u0004\bt\u0010\b\u001a\u0004\br\u0010sR\u0014\u0010y\u001a\u00020v8&X¦\u0004¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0014\u0010}\u001a\u00020z8&X¦\u0004¢\u0006\u0006\u001a\u0004\b{\u0010|R\u001d\u0010\u0082\u0001\u001a\u00020~8gX§\u0004¢\u0006\u000e\u0012\u0005\b\u0081\u0001\u0010\b\u001a\u0005\b\u007f\u0010\u0080\u0001\u0082\u0001\u0002\u0083\u0001ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0084\u0001À\u0006\u0001"}, d2 = {"Ln1/m;", "", "", "key", "", "L", "(I)V", "X", "()V", "s", "q", "dataKey", "R", "(ILjava/lang/Object;)V", "W", "Q", "H", "A", "(I)Ln1/m;", "Ln1/w3;", "C", "()Ln1/w3;", "n", "", "changed", "a", "(Z)V", "D", "k", "T", "Lkotlin/Function0;", "factory", "(Lkotlin/jvm/functions/Function0;)V", "g", "i", "m", "K", "S", "v", "V", "value", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "N", "()Ljava/lang/Object;", "G", "(Ljava/lang/Object;)V", "(Ljava/lang/Object;)Z", "t", "(Z)Z", "", "y", "(C)Z", "w", "(I)Z", "", "u", "(F)Z", "", "x", "(J)Z", "P", "Ln1/y2;", "scope", "M", "(Ln1/y2;)V", "parametersChanged", "flags", "e", "(ZI)Z", "effect", "j", "Ln1/d0;", "l", "(Ln1/d0;)Ljava/lang/Object;", "", "Ln1/x2;", "values", "E", "([Ln1/x2;)V", "U", "o", "(Ln1/x2;)V", "h", "I", "Ln1/y;", "r", "()Ln1/y;", "Ln1/d;", "B", "()Ln1/d;", "getApplier$annotations", "applier", "z", "()Z", "getInserting$annotations", "inserting", "b", "getSkipping$annotations", "skipping", "p", "getDefaultsInvalid$annotations", "defaultsInvalid", "J", "()Ln1/y2;", "getRecomposeScope$annotations", "recomposeScope", "()I", "getCompoundKeyHash$annotations", "compoundKeyHash", "Landroidx/compose/runtime/CompositeKeyHashCode;", "d", "()J", "getCompositeKeyHashCode$annotations", "compositeKeyHashCode", "Ln1/i0;", "f", "()Ln1/i0;", "currentCompositionLocalMap", "La2/e;", "O", "()La2/e;", "compositionData", "Lkotlin/coroutines/CoroutineContext;", "F", "()Lkotlin/coroutines/CoroutineContext;", "getApplyCoroutineContext$annotations", "applyCoroutineContext", "Ln1/s;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface m {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f19670a;

    /* JADX INFO: renamed from: n1.m$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\b\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Ln1/m$a;", "", "<init>", "()V", "b", "Ljava/lang/Object;", "a", "()Ljava/lang/Object;", "Empty", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f19670a = new Companion();

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private static final Object Empty = new C0230a();

        /* JADX INFO: renamed from: n1.m$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"n1/m$a$a", "", "", "toString", "()Ljava/lang/String;", "runtime"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0230a {
            C0230a() {
            }

            public String toString() {
                return "Empty";
            }
        }

        private Companion() {
        }

        @NotNull
        public final Object a() {
            return Empty;
        }
    }

    @NotNull
    m A(int key);

    @NotNull
    d<?> B();

    @Nullable
    w3 C();

    void D();

    void E(@NotNull x2<?>[] values);

    @NotNull
    CoroutineContext F();

    void G(@Nullable Object value);

    void H();

    void I();

    @Nullable
    y2 J();

    void K();

    void L(int key);

    void M(@NotNull y2 scope);

    @Nullable
    Object N();

    @NotNull
    e O();

    default boolean P(@Nullable Object value) {
        return changed(value);
    }

    void Q();

    void R(int key, @Nullable Object dataKey);

    void S();

    <T> void T(@NotNull Function0<? extends T> factory);

    void U();

    default int V() {
        return Long.hashCode(d());
    }

    void W();

    void X();

    void a(boolean changed);

    boolean b();

    <V, T> void c(V value, @NotNull Function2<? super T, ? super V, Unit> block);

    boolean changed(@Nullable Object value);

    long d();

    boolean e(boolean parametersChanged, int flags);

    @NotNull
    i0 f();

    void g();

    void h();

    void i();

    void j(@NotNull Function0<Unit> effect);

    void k();

    <T> T l(@NotNull d0<T> key);

    void m(int key, @Nullable Object dataKey);

    void n();

    void o(@NotNull x2<?> value);

    boolean p();

    void q();

    @NotNull
    y r();

    void s(int key);

    default boolean t(boolean value) {
        return t(value);
    }

    default boolean u(float value) {
        return u(value);
    }

    void v();

    default boolean w(int value) {
        return w(value);
    }

    default boolean x(long value) {
        return x(value);
    }

    default boolean y(char value) {
        return y(value);
    }

    boolean z();
}
