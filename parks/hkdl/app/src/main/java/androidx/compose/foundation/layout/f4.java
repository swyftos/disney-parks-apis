package androidx.compose.foundation.layout;

import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0016\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R4\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Landroidx/compose/foundation/layout/f4;", "Lw2/e0;", "Landroidx/compose/ui/Modifier$c;", "Landroidx/compose/foundation/layout/k0;", "direction", "", "unbounded", "Lkotlin/Function2;", "Lu3/r;", "Lu3/t;", "Lu3/n;", "alignmentCallback", "<init>", "(Landroidx/compose/foundation/layout/k0;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "a", "Landroidx/compose/foundation/layout/k0;", "getDirection", "()Landroidx/compose/foundation/layout/k0;", "P2", "(Landroidx/compose/foundation/layout/k0;)V", "b", "Z", "getUnbounded", "()Z", "Q2", "(Z)V", "c", "Lkotlin/jvm/functions/Function2;", "getAlignmentCallback", "()Lkotlin/jvm/functions/Function2;", "O2", "(Lkotlin/jvm/functions/Function2;)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1134:1\n30#2:1135\n80#3:1136\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentNode\n*L\n1035#1:1135\n1035#1:1136\n*E\n"})
final class f4 extends Modifier.c implements w2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private k0 direction;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean unbounded;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private Function2<? super u3.r, ? super u3.t, u3.n> alignmentCallback;

    public f4(k0 k0Var, boolean z6, Function2<? super u3.r, ? super u3.t, u3.n> function2) {
        this.direction = k0Var;
        this.unbounded = z6;
        this.alignmentCallback = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(f4 f4Var, int i6, androidx.compose.ui.layout.v vVar, int i7, androidx.compose.ui.layout.m mVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.N(aVar, vVar, ((u3.n) f4Var.alignmentCallback.invoke(u3.r.b(u3.r.c((((long) (i6 - vVar.getWidth())) << 32) | (((long) (i7 - vVar.getHeight())) & 4294967295L))), mVar.getLayoutDirection())).getPackedValue(), 0.0f, 2, null);
        return Unit.INSTANCE;
    }

    public final void O2(Function2<? super u3.r, ? super u3.t, u3.n> function2) {
        this.alignmentCallback = function2;
    }

    public final void P2(k0 k0Var) {
        this.direction = k0Var;
    }

    public final void Q2(boolean z6) {
        this.unbounded = z6;
    }

    @Override // w2.e0
    /* JADX INFO: renamed from: measure-3p2s80s */
    public u2.e0 mo3measure3p2s80s(final androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        k0 k0Var = this.direction;
        k0 k0Var2 = k0.Vertical;
        int iN = k0Var != k0Var2 ? 0 : u3.b.n(j6);
        k0 k0Var3 = this.direction;
        k0 k0Var4 = k0.Horizontal;
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.c.a(iN, (this.direction == k0Var2 || !this.unbounded) ? u3.b.l(j6) : Integer.MAX_VALUE, k0Var3 == k0Var4 ? u3.b.m(j6) : 0, (this.direction == k0Var4 || !this.unbounded) ? u3.b.k(j6) : Integer.MAX_VALUE));
        final int iCoerceIn = RangesKt.coerceIn(vVarN0.getWidth(), u3.b.n(j6), u3.b.l(j6));
        final int iCoerceIn2 = RangesKt.coerceIn(vVarN0.getHeight(), u3.b.m(j6), u3.b.k(j6));
        return androidx.compose.ui.layout.m.q1(mVar, iCoerceIn, iCoerceIn2, null, new Function1() { // from class: androidx.compose.foundation.layout.e4
            public final Object invoke(Object obj) {
                return f4.N2(this.f3374a, iCoerceIn, vVarN0, iCoerceIn2, mVar, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }
}
