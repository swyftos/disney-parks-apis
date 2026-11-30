package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import p002g3.ScrollAxisRange;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0013\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J#\u0010\u001c\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J#\u0010\u001d\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b\b\u0010+\"\u0004\b/\u0010-¨\u00060"}, d2 = {"Landroidx/compose/foundation/q2;", "Lz2/e0;", "Lz2/c2;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/foundation/w2;", "state", "", "reverseScrolling", "isVertical", "<init>", "(Landroidx/compose/foundation/w2;ZZ)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Lx2/o;", "Lx2/n;", "", "height", "minIntrinsicWidth", "(Lx2/o;Lx2/n;I)I", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "Lg3/g0;", "", "C0", "(Lg3/g0;)V", "a", "Landroidx/compose/foundation/w2;", "getState", "()Landroidx/compose/foundation/w2;", "V2", "(Landroidx/compose/foundation/w2;)V", "b", "Z", "getReverseScrolling", "()Z", "U2", "(Z)V", "c", "W2", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollNode\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,485:1\n101#2,10:486\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollNode\n*L\n428#1:486,10\n*E\n"})
public final class q2 extends androidx.compose.ui.e.c implements z2.e0, z2.c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private w2 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean reverseScrolling;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isVertical;

    public q2(@NotNull w2 w2Var, boolean z5, boolean z6) {
        this.state = w2Var;
        this.reverseScrolling = z5;
        this.isVertical = z6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Q2(q2 q2Var) {
        return q2Var.state.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R2(q2 q2Var) {
        return q2Var.state.o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(q2 q2Var, int i6, final androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        int iP = q2Var.state.p();
        if (iP < 0) {
            iP = 0;
        }
        if (iP > i6) {
            iP = i6;
        }
        int i7 = q2Var.reverseScrolling ? iP - i6 : -iP;
        boolean z5 = q2Var.isVertical;
        final int i8 = z5 ? 0 : i7;
        final int i9 = z5 ? i7 : 0;
        aVar.s0(new Function1() { // from class: androidx.compose.foundation.p2
            public final Object invoke(Object obj) {
                return q2.T2(vVar, i8, i9, (androidx.compose.ui.layout.v.a) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(androidx.compose.ui.layout.v vVar, int i6, int i7, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.Y(aVar, vVar, i6, i7, 0.0f, null, 12, null);
        return Unit.INSTANCE;
    }

    @Override // z2.c2
    public void C0(@NotNull p002g3.g0 g0Var) {
        p002g3.d0.F0(g0Var, true);
        ScrollAxisRange scrollAxisRange = new ScrollAxisRange(new Function0() { // from class: androidx.compose.foundation.n2
            public final Object invoke() {
                return Float.valueOf(q2.Q2(this.f4202a));
            }
        }, new Function0() { // from class: androidx.compose.foundation.o2
            public final Object invoke() {
                return Float.valueOf(q2.R2(this.f4214a));
            }
        }, this.reverseScrolling);
        if (this.isVertical) {
            p002g3.d0.H0(g0Var, scrollAxisRange);
        } else {
            p002g3.d0.j0(g0Var, scrollAxisRange);
        }
    }

    public final void U2(boolean z5) {
        this.reverseScrolling = z5;
    }

    public final void V2(@NotNull w2 w2Var) {
        this.state = w2Var;
    }

    public final void W2(boolean z5) {
        this.isVertical = z5;
    }

    @Override // z2.e0
    public int maxIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        if (!this.isVertical) {
            i6 = Integer.MAX_VALUE;
        }
        return nVar.X(i6);
    }

    @Override // z2.e0
    public int maxIntrinsicWidth(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        if (this.isVertical) {
            i6 = Integer.MAX_VALUE;
        }
        return nVar.t0(i6);
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        x.a(j6, this.isVertical ? p001d0.j1.Vertical : p001d0.j1.Horizontal);
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(x3.b.d(j6, 0, this.isVertical ? x3.b.l(j6) : Integer.MAX_VALUE, 0, this.isVertical ? Integer.MAX_VALUE : x3.b.k(j6), 5, null));
        int iCoerceAtMost = RangesKt.coerceAtMost(vVarU0.getWidth(), x3.b.l(j6));
        int iCoerceAtMost2 = RangesKt.coerceAtMost(vVarU0.getHeight(), x3.b.k(j6));
        final int height = vVarU0.getHeight() - iCoerceAtMost2;
        int width = vVarU0.getWidth() - iCoerceAtMost;
        if (!this.isVertical) {
            height = width;
        }
        this.state.s(height);
        this.state.u(this.isVertical ? iCoerceAtMost2 : iCoerceAtMost);
        return androidx.compose.ui.layout.m.s1(mVar, iCoerceAtMost, iCoerceAtMost2, null, new Function1() { // from class: androidx.compose.foundation.m2
            public final Object invoke(Object obj) {
                return q2.S2(this.f4196a, height, vVarU0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // z2.e0
    public int minIntrinsicHeight(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        if (!this.isVertical) {
            i6 = Integer.MAX_VALUE;
        }
        return nVar.m0(i6);
    }

    @Override // z2.e0
    public int minIntrinsicWidth(@NotNull x2.o oVar, @NotNull x2.n nVar, int i6) {
        if (this.isVertical) {
            i6 = Integer.MAX_VALUE;
        }
        return nVar.s0(i6);
    }
}
