package z2;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001B0\u0012'\u0010\b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\t\u0010\nJ/\u0010\u0010\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J/\u0010\u0012\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0012\u0010\u0011J/\u0010\u0013\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0011J%\u0010\u0014\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0014\u0010\u0015JC\u0010\u001a\u001a\u00020\u0004\"\b\b\u0000\u0010\u0017*\u00020\u00162\u0006\u0010\u0018\u001a\u00028\u00002\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0004H\u0000¢\u0006\u0004\b \u0010\u001dJ\u000f\u0010!\u001a\u00020\u0004H\u0000¢\u0006\u0004\b!\u0010\u001dR\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010#R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R \u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010%R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010%R \u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010%R \u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010%R \u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R \u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010%¨\u00060"}, d2 = {"Lz2/t1;", "", "Lkotlin/Function1;", "Lkotlin/Function0;", "", "Lkotlin/ParameterName;", "name", "callback", "onChangedExecutor", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lz2/j0;", "node", "", "affectsLookahead", "block", "e", "(Lz2/j0;ZLkotlin/jvm/functions/Function0;)V", "c", "g", "j", "(Lz2/j0;Lkotlin/jvm/functions/Function0;)V", "Lz2/s1;", "T", "target", "onChanged", "i", "(Lz2/s1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "b", "()V", "a", "(Ljava/lang/Object;)V", "k", "l", "Landroidx/compose/runtime/snapshots/k;", "Landroidx/compose/runtime/snapshots/k;", "observer", "Lkotlin/jvm/functions/Function1;", "onCommitAffectingLookaheadMeasure", "onCommitAffectingMeasure", "d", "onCommitAffectingSemantics", "onCommitAffectingLayout", "f", "onCommitAffectingLayoutModifier", "onCommitAffectingLayoutModifierInLookahead", "h", "onCommitAffectingLookahead", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class t1 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f23486i = androidx.compose.runtime.snapshots.k.f4870l;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final androidx.compose.runtime.snapshots.k observer;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j0, Unit> onCommitAffectingLookaheadMeasure = f.f23500l;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j0, Unit> onCommitAffectingMeasure = g.f23501l;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j0, Unit> onCommitAffectingSemantics = h.f23502l;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j0, Unit> onCommitAffectingLayout = b.f23496l;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j0, Unit> onCommitAffectingLayoutModifier = c.f23497l;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j0, Unit> onCommitAffectingLayoutModifierInLookahead = d.f23498l;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function1<j0, Unit> onCommitAffectingLookahead = e.f23499l;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, k = 3, mv = {2, 0, 0})
    static final class a extends Lambda implements Function1<Object, Boolean> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final a f23495l = new a();

        a() {
            super(1);
        }

        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Object obj) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.compose.ui.node.OwnerScope");
            return Boolean.valueOf(!((s1) obj).p0());
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/j0;", "layoutNode", "", "a", "(Lz2/j0;)V"}, k = 3, mv = {2, 0, 0})
    static final class b extends Lambda implements Function1<j0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final b f23496l = new b();

        b() {
            super(1);
        }

        public final void a(j0 j0Var) {
            if (j0Var.p0()) {
                j0.G1(j0Var, false, 1, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/j0;", "layoutNode", "", "a", "(Lz2/j0;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<j0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final c f23497l = new c();

        c() {
            super(1);
        }

        public final void a(j0 j0Var) {
            if (j0Var.p0()) {
                j0.G1(j0Var, false, 1, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/j0;", "layoutNode", "", "a", "(Lz2/j0;)V"}, k = 3, mv = {2, 0, 0})
    static final class d extends Lambda implements Function1<j0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final d f23498l = new d();

        d() {
            super(1);
        }

        public final void a(j0 j0Var) {
            if (j0Var.p0()) {
                j0.C1(j0Var, false, 1, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/j0;", "layoutNode", "", "a", "(Lz2/j0;)V"}, k = 3, mv = {2, 0, 0})
    static final class e extends Lambda implements Function1<j0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final e f23499l = new e();

        e() {
            super(1);
        }

        public final void a(j0 j0Var) {
            if (j0Var.p0()) {
                j0.C1(j0Var, false, 1, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/j0;", "layoutNode", "", "a", "(Lz2/j0;)V"}, k = 3, mv = {2, 0, 0})
    static final class f extends Lambda implements Function1<j0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final f f23500l = new f();

        f() {
            super(1);
        }

        public final void a(j0 j0Var) {
            if (j0Var.p0()) {
                j0.E1(j0Var, false, false, false, 7, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/j0;", "layoutNode", "", "a", "(Lz2/j0;)V"}, k = 3, mv = {2, 0, 0})
    static final class g extends Lambda implements Function1<j0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final g f23501l = new g();

        g() {
            super(1);
        }

        public final void a(j0 j0Var) {
            if (j0Var.p0()) {
                j0.I1(j0Var, false, false, false, 7, null);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((j0) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lz2/j0;", "layoutNode", "", "a", "(Lz2/j0;)V"}, k = 3, mv = {2, 0, 0})
    static final class h extends Lambda implements Function1<j0, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public static final h f23502l = new h();

        h() {
            super(1);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final void a(j0 j0Var) throws KotlinNothingValueException {
            if (j0Var.p0()) {
                j0Var.U0();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws KotlinNothingValueException {
            a((j0) obj);
            return Unit.INSTANCE;
        }
    }

    public t1(@NotNull Function1<? super Function0<Unit>, Unit> function1) {
        this.observer = new androidx.compose.runtime.snapshots.k(function1);
    }

    public static /* synthetic */ void d(t1 t1Var, j0 j0Var, boolean z5, Function0 function0, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        t1Var.c(j0Var, z5, function0);
    }

    public static /* synthetic */ void f(t1 t1Var, j0 j0Var, boolean z5, Function0 function0, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        t1Var.e(j0Var, z5, function0);
    }

    public static /* synthetic */ void h(t1 t1Var, j0 j0Var, boolean z5, Function0 function0, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z5 = true;
        }
        t1Var.g(j0Var, z5, function0);
    }

    public final void a(@NotNull Object target) {
        this.observer.g(target);
    }

    public final void b() {
        this.observer.h(a.f23495l);
    }

    public final void c(@NotNull j0 node, boolean affectsLookahead, @NotNull Function0<Unit> block) {
        if (!affectsLookahead || node.getLookaheadRoot() == null) {
            i(node, this.onCommitAffectingLayoutModifier, block);
        } else {
            i(node, this.onCommitAffectingLayoutModifierInLookahead, block);
        }
    }

    public final void e(@NotNull j0 node, boolean affectsLookahead, @NotNull Function0<Unit> block) {
        if (!affectsLookahead || node.getLookaheadRoot() == null) {
            i(node, this.onCommitAffectingLayout, block);
        } else {
            i(node, this.onCommitAffectingLookahead, block);
        }
    }

    public final void g(@NotNull j0 node, boolean affectsLookahead, @NotNull Function0<Unit> block) {
        if (!affectsLookahead || node.getLookaheadRoot() == null) {
            i(node, this.onCommitAffectingMeasure, block);
        } else {
            i(node, this.onCommitAffectingLookaheadMeasure, block);
        }
    }

    public final <T extends s1> void i(@NotNull T target, @NotNull Function1<? super T, Unit> onChanged, @NotNull Function0<Unit> block) {
        this.observer.k(target, onChanged, block);
    }

    public final void j(@NotNull j0 node, @NotNull Function0<Unit> block) {
        i(node, this.onCommitAffectingSemantics, block);
    }

    public final void k() {
        this.observer.q();
    }

    public final void l() {
        this.observer.r();
        this.observer.f();
    }
}
