package androidx.compose.material;

import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.i1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.p;
import org.jetbrains.annotations.NotNull;
import p001d0.j1;
import x2.c0;
import x3.r;
import z2.e0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003Bg\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012H\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001d\u001a\u00020\u001a*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#Rd\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/compose/material/d;", "T", "Landroidx/compose/ui/e$c;", "Lz2/e0;", "Lc1/p;", "state", "Lkotlin/Function2;", "Lx3/r;", "Lkotlin/ParameterName;", "name", "size", "Lx3/b;", "constraints", "Lkotlin/Pair;", "Lc1/i1;", "anchors", "Ld0/j1;", "orientation", "<init>", "(Lc1/p;Lkotlin/jvm/functions/Function2;Ld0/j1;)V", "", "w2", "()V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "a", "Lc1/p;", "getState", "()Lc1/p;", "Q2", "(Lc1/p;)V", "b", "Lkotlin/jvm/functions/Function2;", "getAnchors", "()Lkotlin/jvm/functions/Function2;", "O2", "(Lkotlin/jvm/functions/Function2;)V", "c", "Ld0/j1;", "getOrientation", "()Ld0/j1;", "P2", "(Ld0/j1;)V", "", "d", "Z", "didLookahead", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/DraggableAnchorsNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,875:1\n30#2:876\n80#3:877\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material/DraggableAnchorsNode\n*L\n856#1:876\n856#1:877\n*E\n"})
final class d<T> extends androidx.compose.ui.e.c implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private p<T> state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function2<? super r, ? super x3.b, ? extends Pair<? extends i1<T>, ? extends T>> anchors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private j1 orientation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean didLookahead;

    public d(@NotNull p<T> pVar, @NotNull Function2<? super r, ? super x3.b, ? extends Pair<? extends i1<T>, ? extends T>> function2, @NotNull j1 j1Var) {
        this.state = pVar;
        this.anchors = function2;
        this.orientation = j1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(m mVar, d dVar, v vVar, v.a aVar) {
        float fC = mVar.m1() ? dVar.state.r().c(dVar.state.A()) : dVar.state.E();
        j1 j1Var = dVar.orientation;
        float f6 = j1Var == j1.Horizontal ? fC : 0.0f;
        if (j1Var != j1.Vertical) {
            fC = 0.0f;
        }
        v.a.K(aVar, vVar, MathKt.roundToInt(f6), MathKt.roundToInt(fC), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void O2(@NotNull Function2<? super r, ? super x3.b, ? extends Pair<? extends i1<T>, ? extends T>> function2) {
        this.anchors = function2;
    }

    public final void P2(@NotNull j1 j1Var) {
        this.orientation = j1Var;
    }

    public final void Q2(@NotNull p<T> pVar) {
        this.state = pVar;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull final m mVar, @NotNull c0 c0Var, long j6) {
        final v vVarU0 = c0Var.u0(j6);
        if (!mVar.m1() || !this.didLookahead) {
            Pair pair = (Pair) this.anchors.invoke(r.b(r.c((((long) vVarU0.getHeight()) & 4294967295L) | (((long) vVarU0.getWidth()) << 32))), x3.b.a(j6));
            this.state.O((i1) pair.getFirst(), (T) pair.getSecond());
        }
        this.didLookahead = mVar.m1() || this.didLookahead;
        return m.s1(mVar, vVarU0.getWidth(), vVarU0.getHeight(), null, new Function1() { // from class: androidx.compose.material.c
            public final Object invoke(Object obj) {
                return d.N2(mVar, this, vVarU0, (v.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.e.c
    public void w2() {
        this.didLookahead = false;
    }
}
