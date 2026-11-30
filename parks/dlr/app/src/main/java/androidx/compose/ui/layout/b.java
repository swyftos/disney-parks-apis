package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import z2.f1;
import z2.j1;
import z2.t0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\u0011*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ#\u0010 \u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010\u001dJ#\u0010!\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\"À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/b;", "Lz2/e0;", "Lx3/r;", "lookaheadSize", "", "y1", "(J)Z", "Landroidx/compose/ui/layout/v$a;", "Lx2/r;", "lookaheadCoordinates", "Q", "(Landroidx/compose/ui/layout/v$a;Lx2/r;)Z", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Lx2/d;", "R1", "(Lx2/d;Lx2/c0;J)Lx2/e0;", "Lx2/c;", "Lx2/n;", "", "height", "R", "(Lx2/c;Lx2/n;I)I", "width", "Y0", "i1", "w1", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApproachLayoutModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApproachLayoutModifierNode.kt\nandroidx/compose/ui/layout/ApproachLayoutModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public interface b extends z2.e0 {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lx2/d;", "Lx2/c0;", "intrinsicMeasurable", "Lx3/b;", "constraints", "Lx2/e0;", "a", "(Lx2/d;Lx2/c0;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class a implements j1.a {
        a() {
        }

        @Override // z2.j1.a
        public final x2.e0 a(x2.d dVar, x2.c0 c0Var, long j6) {
            return b.this.R1(dVar, c0Var, j6);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.layout.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lx2/d;", "Lx2/c0;", "intrinsicMeasurable", "Lx3/b;", "constraints", "Lx2/e0;", "a", "(Lx2/d;Lx2/c0;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class C0059b implements j1.a {
        C0059b() {
        }

        @Override // z2.j1.a
        public final x2.e0 a(x2.d dVar, x2.c0 c0Var, long j6) {
            return b.this.R1(dVar, c0Var, j6);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        final /* synthetic */ v f5322l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(v vVar) {
            super(1);
            this.f5322l = vVar;
        }

        public final void a(v.a aVar) {
            v.a.K(aVar, this.f5322l, 0, 0, 0.0f, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lx2/d;", "Lx2/c0;", "intrinsicMeasurable", "Lx3/b;", "constraints", "Lx2/e0;", "a", "(Lx2/d;Lx2/c0;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class d implements j1.a {
        d() {
        }

        @Override // z2.j1.a
        public final x2.e0 a(x2.d dVar, x2.c0 c0Var, long j6) {
            return b.this.R1(dVar, c0Var, j6);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lx2/d;", "Lx2/c0;", "intrinsicMeasurable", "Lx3/b;", "constraints", "Lx2/e0;", "a", "(Lx2/d;Lx2/c0;J)Lx2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class e implements j1.a {
        e() {
        }

        @Override // z2.j1.a
        public final x2.e0 a(x2.d dVar, x2.c0 c0Var, long j6) {
            return b.this.R1(dVar, c0Var, j6);
        }
    }

    default boolean Q(@NotNull v.a aVar, @NotNull x2.r rVar) {
        return false;
    }

    default int R(@NotNull x2.c cVar, @NotNull x2.n nVar, int i6) {
        f1 coordinator = getNode().getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        t0 lookaheadDelegate = coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.B1() ? j1.f23397a.g(new e(), cVar, nVar, i6) : nVar.s0(i6);
    }

    @NotNull
    x2.e0 R1(@NotNull x2.d dVar, @NotNull x2.c0 c0Var, long j6);

    default int Y0(@NotNull x2.c cVar, @NotNull x2.n nVar, int i6) {
        f1 coordinator = getNode().getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        t0 lookaheadDelegate = coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.B1() ? j1.f23397a.e(new d(), cVar, nVar, i6) : nVar.m0(i6);
    }

    default int i1(@NotNull x2.c cVar, @NotNull x2.n nVar, int i6) {
        f1 coordinator = getNode().getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        t0 lookaheadDelegate = coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.B1() ? j1.f23397a.c(new C0059b(), cVar, nVar, i6) : nVar.t0(i6);
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    default x2.e0 mo0measure3p2s80s(@NotNull m mVar, @NotNull x2.c0 c0Var, long j6) {
        v vVarU0 = c0Var.u0(j6);
        return m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new c(vVarU0), 4, null);
    }

    default int w1(@NotNull x2.c cVar, @NotNull x2.n nVar, int i6) {
        f1 coordinator = getNode().getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        t0 lookaheadDelegate = coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.B1() ? j1.f23397a.a(new a(), cVar, nVar, i6) : nVar.X(i6);
    }

    boolean y1(long lookaheadSize);
}
