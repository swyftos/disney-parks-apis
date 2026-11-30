package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0016\u001a\u00020\u0013*\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R4\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(¨\u0006)"}, d2 = {"Landroidx/compose/foundation/layout/h4;", "Lz2/e0;", "Landroidx/compose/ui/e$c;", "Landroidx/compose/foundation/layout/l0;", "direction", "", "unbounded", "Lkotlin/Function2;", "Lx3/r;", "Lx3/t;", "Lx3/n;", "alignmentCallback", "<init>", "(Landroidx/compose/foundation/layout/l0;ZLkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "a", "Landroidx/compose/foundation/layout/l0;", "getDirection", "()Landroidx/compose/foundation/layout/l0;", "P2", "(Landroidx/compose/foundation/layout/l0;)V", "b", "Z", "getUnbounded", "()Z", "Q2", "(Z)V", "c", "Lkotlin/jvm/functions/Function2;", "getAlignmentCallback", "()Lkotlin/jvm/functions/Function2;", "O2", "(Lkotlin/jvm/functions/Function2;)V", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentNode\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1134:1\n30#2:1135\n80#3:1136\n*S KotlinDebug\n*F\n+ 1 Size.kt\nandroidx/compose/foundation/layout/WrapContentNode\n*L\n1035#1:1135\n1035#1:1136\n*E\n"})
final class h4 extends androidx.compose.ui.e.c implements z2.e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private l0 direction;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private boolean unbounded;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private Function2<? super x3.r, ? super x3.t, x3.n> alignmentCallback;

    public h4(@NotNull l0 l0Var, boolean z5, @NotNull Function2<? super x3.r, ? super x3.t, x3.n> function2) {
        this.direction = l0Var;
        this.unbounded = z5;
        this.alignmentCallback = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(h4 h4Var, int i6, androidx.compose.ui.layout.v vVar, int i7, androidx.compose.ui.layout.m mVar, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.M(aVar, vVar, ((x3.n) h4Var.alignmentCallback.invoke(x3.r.b(x3.r.c((((long) (i6 - vVar.getWidth())) << 32) | (((long) (i7 - vVar.getHeight())) & 4294967295L))), mVar.getLayoutDirection())).getPackedValue(), 0.0f, 2, null);
        return Unit.INSTANCE;
    }

    public final void O2(@NotNull Function2<? super x3.r, ? super x3.t, x3.n> function2) {
        this.alignmentCallback = function2;
    }

    public final void P2(@NotNull l0 l0Var) {
        this.direction = l0Var;
    }

    public final void Q2(boolean z5) {
        this.unbounded = z5;
    }

    @Override // z2.e0
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s */
    public x2.e0 mo0measure3p2s80s(@NotNull final androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        l0 l0Var = this.direction;
        l0 l0Var2 = l0.Vertical;
        int iN = l0Var != l0Var2 ? 0 : x3.b.n(j6);
        l0 l0Var3 = this.direction;
        l0 l0Var4 = l0.Horizontal;
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(x3.c.a(iN, (this.direction == l0Var2 || !this.unbounded) ? x3.b.l(j6) : Integer.MAX_VALUE, l0Var3 == l0Var4 ? x3.b.m(j6) : 0, (this.direction == l0Var4 || !this.unbounded) ? x3.b.k(j6) : Integer.MAX_VALUE));
        final int iCoerceIn = RangesKt.coerceIn(vVarU0.getWidth(), x3.b.n(j6), x3.b.l(j6));
        final int iCoerceIn2 = RangesKt.coerceIn(vVarU0.getHeight(), x3.b.m(j6), x3.b.k(j6));
        return androidx.compose.ui.layout.m.s1(mVar, iCoerceIn, iCoerceIn2, null, new Function1() { // from class: androidx.compose.foundation.layout.g4
            public final Object invoke(Object obj) {
                return h4.N2(this.f3575a, iCoerceIn, vVarU0, iCoerceIn2, mVar, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }
}
