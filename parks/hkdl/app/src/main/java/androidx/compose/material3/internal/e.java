package androidx.compose.material3.internal;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.m;
import androidx.compose.ui.layout.v;
import com.baidu.location.LocationConst;
import h1.e1;
import h1.x;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import p002c0.j1;
import u2.c0;
import u3.r;
import w2.e0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\u00020\u0003Bg\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012H\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001d\u001a\u00020\u001a*\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#Rd\u0010\u000f\u001aD\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0016\u0012\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e\u0012\u0004\u0012\u00028\u00000\r0\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/compose/material3/internal/e;", "T", "Landroidx/compose/ui/Modifier$c;", "Lw2/e0;", "Lh1/x;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "Lkotlin/Function2;", "Lu3/r;", "Lkotlin/ParameterName;", "name", "size", "Lu3/b;", "constraints", "Lkotlin/Pair;", "Lh1/e1;", "anchors", "Lc0/j1;", "orientation", "<init>", "(Lh1/x;Lkotlin/jvm/functions/Function2;Lc0/j1;)V", "", "w2", "()V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "a", "Lh1/x;", "getState", "()Lh1/x;", "S2", "(Lh1/x;)V", "b", "Lkotlin/jvm/functions/Function2;", "getAnchors", "()Lkotlin/jvm/functions/Function2;", "Q2", "(Lkotlin/jvm/functions/Function2;)V", "c", "Lc0/j1;", "getOrientation", "()Lc0/j1;", "R2", "(Lc0/j1;)V", "", "d", "Z", "didLookahead", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAnchoredDraggable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/DraggableAnchorsNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,868:1\n30#2:869\n80#3:870\n*S KotlinDebug\n*F\n+ 1 AnchoredDraggable.kt\nandroidx/compose/material3/internal/DraggableAnchorsNode\n*L\n842#1:869\n842#1:870\n*E\n"})
final class e<T> extends Modifier.c implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private x<T> state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private Function2<? super r, ? super u3.b, ? extends Pair<? extends e1<T>, ? extends T>> anchors;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private j1 orientation;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private boolean didLookahead;

    public e(x<T> xVar, Function2<? super r, ? super u3.b, ? extends Pair<? extends e1<T>, ? extends T>> function2, j1 j1Var) {
        this.state = xVar;
        this.anchors = function2;
        this.orientation = j1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(m mVar, e eVar, final v vVar, v.a aVar) {
        final float fC = mVar.i1() ? eVar.state.p().c(eVar.state.y()) : eVar.state.C();
        j1 j1Var = eVar.orientation;
        final float f6 = j1Var == j1.Horizontal ? fC : 0.0f;
        if (j1Var != j1.Vertical) {
            fC = 0.0f;
        }
        aVar.n0(new Function1() { // from class: androidx.compose.material3.internal.d
            public final Object invoke(Object obj) {
                return e.P2(vVar, f6, fC, (v.a) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P2(v vVar, float f6, float f7, v.a aVar) {
        v.a.J(aVar, vVar, MathKt.roundToInt(f6), MathKt.roundToInt(f7), 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    public final void Q2(Function2<? super r, ? super u3.b, ? extends Pair<? extends e1<T>, ? extends T>> function2) {
        this.anchors = function2;
    }

    public final void R2(j1 j1Var) {
        this.orientation = j1Var;
    }

    public final void S2(x<T> xVar) {
        this.state = xVar;
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(final m mVar, c0 c0Var, long j6) {
        final v vVarN0 = c0Var.n0(j6);
        if (!mVar.i1() || !this.didLookahead) {
            Pair pair = (Pair) this.anchors.invoke(r.b(r.c((((long) vVarN0.getHeight()) & 4294967295L) | (((long) vVarN0.getWidth()) << 32))), u3.b.a(j6));
            this.state.M((e1) pair.getFirst(), (T) pair.getSecond());
        }
        this.didLookahead = mVar.i1() || this.didLookahead;
        return m.q1(mVar, vVarN0.getWidth(), vVarN0.getHeight(), null, new Function1() { // from class: androidx.compose.material3.internal.c
            public final Object invoke(Object obj) {
                return e.O2(mVar, this, vVarN0, (v.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.ui.Modifier.c
    public void w2() {
        this.didLookahead = false;
    }
}
