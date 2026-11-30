package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.x3;
import x2.w0;
import z2.j2;
import z2.k2;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0012\u0015B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J%\u0010\f\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0011\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R1\u0010\u001f\u001a\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\u0002\b\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR1\u0010\"\u001a\u0019\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\t0\u0018¢\u0006\u0002\b\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u001c\u001a\u0004\b!\u0010\u001eRH\u0010'\u001a0\u0012\u0004\u0012\u00020\u0019\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020%0\u0018¢\u0006\u0002\b\u001a\u0012\u0004\u0012\u00020\t0\u0018¢\u0006\u0002\b\u001a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b&\u0010\u001eR\u0014\u0010*\u001a\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006+"}, d2 = {"Landroidx/compose/ui/layout/g0;", "", "Landroidx/compose/ui/layout/h0;", "slotReusePolicy", "<init>", "(Landroidx/compose/ui/layout/h0;)V", "()V", "slotId", "Lkotlin/Function0;", "", "content", "Landroidx/compose/ui/layout/g0$b;", "j", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/g0$b;", "Landroidx/compose/ui/layout/g0$a;", "d", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/g0$a;", "e", "a", "Landroidx/compose/ui/layout/h0;", "Landroidx/compose/ui/layout/k;", "b", "Landroidx/compose/ui/layout/k;", "_state", "Lkotlin/Function2;", "Lz2/j0;", "Lkotlin/ExtensionFunctionType;", "c", "Lkotlin/jvm/functions/Function2;", "h", "()Lkotlin/jvm/functions/Function2;", "setRoot", "Ln1/y;", "f", "setCompositionContext", "Lx2/w0;", "Lx3/b;", "Lx2/e0;", "g", "setMeasurePolicy", "i", "()Landroidx/compose/ui/layout/k;", "state", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeLayoutState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1351:1\n1#2:1352\n*E\n"})
public final class g0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f5376f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final h0 slotReusePolicy;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private k _state;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function2<z2.j0, g0, Unit> setRoot;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function2<z2.j0, p008n1.y, Unit> setCompositionContext;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function2<z2.j0, Function2<? super w0, ? super x3.b, ? extends x2.e0>, Unit> setMeasurePolicy;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bv\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/g0$a;", "", "Ln1/x3;", "shouldPause", "", "b", "(Ln1/x3;)Z", "Landroidx/compose/ui/layout/g0$b;", "apply", "()Landroidx/compose/ui/layout/g0$b;", "", "cancel", "()V", "a", "()Z", "isComplete", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface a {
        /* JADX INFO: renamed from: a */
        boolean getIsComplete();

        @NotNull
        b apply();

        boolean b(@NotNull x3 shouldPause);

        void cancel();
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/g0$b;", "", "", "dispose", "()V", "", "index", "Lx3/b;", "constraints", "d", "(IJ)V", "key", "Lkotlin/Function1;", "Lz2/k2;", "Lz2/j2;", "block", "a", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lx3/r;", "c", "(I)J", "b", "()I", "placeablesCount", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface b {
        default void a(@Nullable Object key, @NotNull Function1<? super k2, ? extends j2> block) {
        }

        default int b() {
            return 0;
        }

        default long c(int index) {
            return x3.r.INSTANCE.a();
        }

        default void d(int index, long constraints) {
        }

        void dispose();
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/j0;", "Ln1/y;", "it", "", "a", "(Lz2/j0;Ln1/y;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function2<z2.j0, p008n1.y, Unit> {
        c() {
            super(2);
        }

        public final void a(z2.j0 j0Var, p008n1.y yVar) {
            g0.this.i().R(yVar);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((z2.j0) obj, (p008n1.y) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00020\u00002\u001d\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001¢\u0006\u0002\b\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lz2/j0;", "Lkotlin/Function2;", "Lx2/w0;", "Lx3/b;", "Lx2/e0;", "Lkotlin/ExtensionFunctionType;", "it", "", "a", "(Lz2/j0;Lkotlin/jvm/functions/Function2;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function2<z2.j0, Function2<? super w0, ? super x3.b, ? extends x2.e0>, Unit> {
        d() {
            super(2);
        }

        public final void a(z2.j0 j0Var, Function2<? super w0, ? super x3.b, ? extends x2.e0> function2) {
            j0Var.k(g0.this.i().x(function2));
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((z2.j0) obj, (Function2) obj2);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lz2/j0;", "Landroidx/compose/ui/layout/g0;", "it", "", "a", "(Lz2/j0;Landroidx/compose/ui/layout/g0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function2<z2.j0, g0, Unit> {
        e() {
            super(2);
        }

        public final void a(z2.j0 j0Var, g0 g0Var) {
            g0 g0Var2 = g0.this;
            k subcompositionsState = j0Var.getSubcompositionsState();
            if (subcompositionsState == null) {
                subcompositionsState = new k(j0Var, g0.this.slotReusePolicy);
                j0Var.c2(subcompositionsState);
            }
            g0Var2._state = subcompositionsState;
            g0.this.i().I();
            g0.this.i().S(g0.this.slotReusePolicy);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((z2.j0) obj, (g0) obj2);
            return Unit.INSTANCE;
        }
    }

    public g0(@NotNull h0 h0Var) {
        this.slotReusePolicy = h0Var;
        this.setRoot = new e();
        this.setCompositionContext = new c();
        this.setMeasurePolicy = new d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final k i() {
        k kVar = this._state;
        if (kVar != null) {
            return kVar;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }

    @NotNull
    public final a d(@Nullable Object slotId, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> content) {
        return i().O(slotId, content);
    }

    public final void e() {
        i().F();
    }

    @NotNull
    public final Function2<z2.j0, p008n1.y, Unit> f() {
        return this.setCompositionContext;
    }

    @NotNull
    public final Function2<z2.j0, Function2<? super w0, ? super x3.b, ? extends x2.e0>, Unit> g() {
        return this.setMeasurePolicy;
    }

    @NotNull
    public final Function2<z2.j0, g0, Unit> h() {
        return this.setRoot;
    }

    @NotNull
    public final b j(@Nullable Object slotId, @NotNull Function2<? super p008n1.m, ? super Integer, Unit> content) {
        return i().M(slotId, content);
    }

    public g0() {
        this(n.f5482a);
    }
}
