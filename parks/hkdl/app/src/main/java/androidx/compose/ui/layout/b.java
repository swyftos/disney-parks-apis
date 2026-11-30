package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import w2.f1;
import w2.j1;
import w2.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\n\u001a\u00020\u0004*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u0014\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J#\u0010\u0016\u001a\u00020\u0011*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001c\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010\u001f\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ#\u0010 \u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b \u0010\u001dJ#\u0010!\u001a\u00020\u001a*\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001dø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\"À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/b;", "Lw2/e0;", "Lu3/r;", "lookaheadSize", "", "y1", "(J)Z", "Landroidx/compose/ui/layout/v$a;", "Lu2/r;", "lookaheadCoordinates", "p0", "(Landroidx/compose/ui/layout/v$a;Lu2/r;)Z", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "Lu2/d;", "v1", "(Lu2/d;Lu2/c0;J)Lu2/e0;", "Lu2/c;", "Lu2/n;", "", "height", "g1", "(Lu2/c;Lu2/n;I)I", "width", "j0", "H1", "Z", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nApproachLayoutModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ApproachLayoutModifierNode.kt\nandroidx/compose/ui/layout/ApproachLayoutModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,221:1\n1#2:222\n*E\n"})
public interface b extends w2.e0 {

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lu2/d;", "Lu2/c0;", "intrinsicMeasurable", "Lu3/b;", "constraints", "Lu2/e0;", "a", "(Lu2/d;Lu2/c0;J)Lu2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class a implements j1.a {
        a() {
        }

        @Override // w2.j1.a
        public final u2.e0 a(u2.d dVar, u2.c0 c0Var, long j6) {
            return b.this.v1(dVar, c0Var, j6);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.layout.b$b, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lu2/d;", "Lu2/c0;", "intrinsicMeasurable", "Lu3/b;", "constraints", "Lu2/e0;", "a", "(Lu2/d;Lu2/c0;J)Lu2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class C0062b implements j1.a {
        C0062b() {
        }

        @Override // w2.j1.a
        public final u2.e0 a(u2.d dVar, u2.c0 c0Var, long j6) {
            return b.this.v1(dVar, c0Var, j6);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/v$a;", "", "a", "(Landroidx/compose/ui/layout/v$a;)V"}, k = 3, mv = {2, 0, 0})
    static final class c extends Lambda implements Function1<v.a, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v f5269a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(v vVar) {
            super(1);
            this.f5269a = vVar;
        }

        public final void a(v.a aVar) {
            v.a.J(aVar, this.f5269a, 0, 0, 0.0f, 4, null);
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((v.a) obj);
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lu2/d;", "Lu2/c0;", "intrinsicMeasurable", "Lu3/b;", "constraints", "Lu2/e0;", "a", "(Lu2/d;Lu2/c0;J)Lu2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class d implements j1.a {
        d() {
        }

        @Override // w2.j1.a
        public final u2.e0 a(u2.d dVar, u2.c0 c0Var, long j6) {
            return b.this.v1(dVar, c0Var, j6);
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lu2/d;", "Lu2/c0;", "intrinsicMeasurable", "Lu3/b;", "constraints", "Lu2/e0;", "a", "(Lu2/d;Lu2/c0;J)Lu2/e0;"}, k = 3, mv = {2, 0, 0})
    static final class e implements j1.a {
        e() {
        }

        @Override // w2.j1.a
        public final u2.e0 a(u2.d dVar, u2.c0 c0Var, long j6) {
            return b.this.v1(dVar, c0Var, j6);
        }
    }

    default int H1(u2.c cVar, u2.n nVar, int i6) {
        f1 coordinator = getNode().getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        t0 lookaheadDelegate = coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.z1() ? j1.f22538a.c(new C0062b(), cVar, nVar, i6) : nVar.m0(i6);
    }

    default int Z(u2.c cVar, u2.n nVar, int i6) {
        f1 coordinator = getNode().getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        t0 lookaheadDelegate = coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.z1() ? j1.f22538a.a(new a(), cVar, nVar, i6) : nVar.S(i6);
    }

    default int g1(u2.c cVar, u2.n nVar, int i6) {
        f1 coordinator = getNode().getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        t0 lookaheadDelegate = coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.z1() ? j1.f22538a.g(new e(), cVar, nVar, i6) : nVar.k0(i6);
    }

    default int j0(u2.c cVar, u2.n nVar, int i6) {
        f1 coordinator = getNode().getCoordinator();
        Intrinsics.checkNotNull(coordinator);
        t0 lookaheadDelegate = coordinator.getLookaheadDelegate();
        Intrinsics.checkNotNull(lookaheadDelegate);
        return lookaheadDelegate.z1() ? j1.f22538a.e(new d(), cVar, nVar, i6) : nVar.a0(i6);
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    default u2.e0 mo3measure3p2s80s(m mVar, u2.c0 c0Var, long j6) {
        v vVarN0 = c0Var.n0(j6);
        return m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new c(vVarN0), 4, null);
    }

    default boolean p0(v.a aVar, u2.r rVar) {
        return false;
    }

    u2.e0 v1(u2.d dVar, u2.c0 c0Var, long j6);

    boolean y1(long lookaheadSize);
}
