package androidx.compose.foundation;

import androidx.compose.ui.Modifier;
import com.baidu.location.LocationConst;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import p004d3.ScrollAxisRange;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ#\u0010\u0013\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0018\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001b\u0010\u0019J#\u0010\u001c\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u0019J#\u0010\u001d\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\r\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u0019J\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010)\u001a\u0004\b\b\u0010+\"\u0004\b/\u0010-¨\u00060"}, d2 = {"Landroidx/compose/foundation/p2;", "Lw2/e0;", "Lw2/c2;", "Landroidx/compose/ui/Modifier$c;", "Landroidx/compose/foundation/v2;", LocationConst.HDYawConst.KEY_HD_YAW_STATE, "", "reverseScrolling", "isVertical", "<init>", "(Landroidx/compose/foundation/v2;ZZ)V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "Lu2/o;", "Lu2/n;", "", "height", "minIntrinsicWidth", "(Lu2/o;Lu2/n;I)I", "width", "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "Ld3/f0;", "", "D0", "(Ld3/f0;)V", "a", "Landroidx/compose/foundation/v2;", "getState", "()Landroidx/compose/foundation/v2;", "V2", "(Landroidx/compose/foundation/v2;)V", "b", "Z", "getReverseScrolling", "()Z", "U2", "(Z)V", "c", "W2", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollNode\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n*L\n1#1,485:1\n101#2,10:486\n*S KotlinDebug\n*F\n+ 1 Scroll.kt\nandroidx/compose/foundation/ScrollNode\n*L\n428#1:486,10\n*E\n"})
public final class p2 extends Modifier.c implements w2.e0, w2.c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private v2 state;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean reverseScrolling;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private boolean isVertical;

    public p2(v2 v2Var, boolean z6, boolean z7) {
        this.state = v2Var;
        this.reverseScrolling = z6;
        this.isVertical = z7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Q2(p2 p2Var) {
        return p2Var.state.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float R2(p2 p2Var) {
        return p2Var.state.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S2(p2 p2Var, int i6, final androidx.compose.ui.layout.v vVar, androidx.compose.ui.layout.v.a aVar) {
        int iN = p2Var.state.n();
        if (iN < 0) {
            iN = 0;
        }
        if (iN > i6) {
            iN = i6;
        }
        int i7 = p2Var.reverseScrolling ? iN - i6 : -iN;
        boolean z6 = p2Var.isVertical;
        final int i8 = z6 ? 0 : i7;
        final int i9 = z6 ? i7 : 0;
        aVar.n0(new Function1() { // from class: androidx.compose.foundation.o2
            public final Object invoke(Object obj) {
                return p2.T2(vVar, i8, i9, (androidx.compose.ui.layout.v.a) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T2(androidx.compose.ui.layout.v vVar, int i6, int i7, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.V(aVar, vVar, i6, i7, 0.0f, null, 12, null);
        return Unit.INSTANCE;
    }

    @Override // w2.c2
    public void D0(p004d3.f0 f0Var) {
        p004d3.d0.B0(f0Var, true);
        ScrollAxisRange scrollAxisRange = new ScrollAxisRange(new Function0() { // from class: androidx.compose.foundation.m2
            public final Object invoke() {
                return Float.valueOf(p2.Q2(this.f4009a));
            }
        }, new Function0() { // from class: androidx.compose.foundation.n2
            public final Object invoke() {
                return Float.valueOf(p2.R2(this.f4013a));
            }
        }, this.reverseScrolling);
        if (this.isVertical) {
            p004d3.d0.D0(f0Var, scrollAxisRange);
        } else {
            p004d3.d0.h0(f0Var, scrollAxisRange);
        }
    }

    public final void U2(boolean z6) {
        this.reverseScrolling = z6;
    }

    public final void V2(v2 v2Var) {
        this.state = v2Var;
    }

    public final void W2(boolean z6) {
        this.isVertical = z6;
    }

    @Override // w2.e0
    public int maxIntrinsicHeight(u2.o oVar, u2.n nVar, int i6) {
        if (!this.isVertical) {
            i6 = Integer.MAX_VALUE;
        }
        return nVar.S(i6);
    }

    @Override // w2.e0
    public int maxIntrinsicWidth(u2.o oVar, u2.n nVar, int i6) {
        if (this.isVertical) {
            i6 = Integer.MAX_VALUE;
        }
        return nVar.m0(i6);
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        x.a(j6, this.isVertical ? p002c0.j1.Vertical : p002c0.j1.Horizontal);
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.b.d(j6, 0, this.isVertical ? u3.b.l(j6) : Integer.MAX_VALUE, 0, this.isVertical ? Integer.MAX_VALUE : u3.b.k(j6), 5, null));
        int iCoerceAtMost = RangesKt.coerceAtMost(vVarN0.getWidth(), u3.b.l(j6));
        int iCoerceAtMost2 = RangesKt.coerceAtMost(vVarN0.getHeight(), u3.b.k(j6));
        final int height = vVarN0.getHeight() - iCoerceAtMost2;
        int width = vVarN0.getWidth() - iCoerceAtMost;
        if (!this.isVertical) {
            height = width;
        }
        this.state.q(height);
        this.state.s(this.isVertical ? iCoerceAtMost2 : iCoerceAtMost);
        return androidx.compose.ui.layout.m.q1(mVar, iCoerceAtMost, iCoerceAtMost2, null, new Function1() { // from class: androidx.compose.foundation.l2
            public final Object invoke(Object obj) {
                return p2.S2(this.f3236a, height, vVarN0, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // w2.e0
    public int minIntrinsicHeight(u2.o oVar, u2.n nVar, int i6) {
        if (!this.isVertical) {
            i6 = Integer.MAX_VALUE;
        }
        return nVar.a0(i6);
    }

    @Override // w2.e0
    public int minIntrinsicWidth(u2.o oVar, u2.n nVar, int i6) {
        if (this.isVertical) {
            i6 = Integer.MAX_VALUE;
        }
        return nVar.k0(i6);
    }
}
