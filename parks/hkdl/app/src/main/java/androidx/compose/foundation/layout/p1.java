package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u0010\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR+\u0010&\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0007R+\u0010*\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010\u0007R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00040+8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u0010$¨\u00061"}, d2 = {"Landroidx/compose/foundation/layout/p1;", "Lu2/x;", "Lv2/d;", "Lv2/j;", "Landroidx/compose/foundation/layout/s3;", "insets", "<init>", "(Landroidx/compose/foundation/layout/s3;)V", "Landroidx/compose/ui/layout/m;", "Lu2/c0;", "measurable", "Lu3/b;", "constraints", "Lu2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lu2/c0;J)Lu2/e0;", "measure", "Lv2/k;", "scope", "", "n", "(Lv2/k;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Landroidx/compose/foundation/layout/s3;", "<set-?>", "e", "Lk1/o1;", "h", "()Landroidx/compose/foundation/layout/s3;", "o", "unconsumedInsets", "f", "g", "m", "consumedInsets", "Lv2/l;", "getKey", "()Lv2/l;", "key", "i", "value", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsPaddingModifier\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,623:1\n85#2:624\n117#2,2:625\n85#2:627\n117#2,2:628\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsPaddingModifier\n*L\n371#1:624\n371#1:625,2\n372#1:627\n372#1:628,2\n*E\n"})
public final class p1 implements u2.x, v2.d, v2.j<s3> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final s3 insets;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 unconsumedInsets;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final p008k1.o1 consumedInsets;

    public p1(s3 s3Var) {
        this.insets = s3Var;
        this.unconsumedInsets = androidx.compose.runtime.k0.d(s3Var, null, 2, null);
        this.consumedInsets = androidx.compose.runtime.k0.d(s3Var, null, 2, null);
    }

    private final s3 g() {
        return (s3) this.consumedInsets.getValue();
    }

    private final s3 h() {
        return (s3) this.unconsumedInsets.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit k(androidx.compose.ui.layout.v vVar, int i6, int i7, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.J(aVar, vVar, i6, i7, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private final void m(s3 s3Var) {
        this.consumedInsets.setValue(s3Var);
    }

    private final void o(s3 s3Var) {
        this.unconsumedInsets.setValue(s3Var);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof p1) {
            return Intrinsics.areEqual(((p1) other).insets, this.insets);
        }
        return false;
    }

    @Override // v2.j
    public v2.l<s3> getKey() {
        return x3.e();
    }

    public int hashCode() {
        return this.insets.hashCode();
    }

    @Override // v2.j
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public s3 getValue() {
        return g();
    }

    @Override // u2.x
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public u2.e0 mo7measure3p2s80s(androidx.compose.ui.layout.m mVar, u2.c0 c0Var, long j6) {
        final int iA = h().a(mVar, mVar.getLayoutDirection());
        final int iB = h().b(mVar);
        int iC = h().c(mVar, mVar.getLayoutDirection()) + iA;
        int iD = h().d(mVar) + iB;
        final androidx.compose.ui.layout.v vVarN0 = c0Var.n0(u3.c.i(j6, -iC, -iD));
        return androidx.compose.ui.layout.m.q1(mVar, u3.c.g(j6, vVarN0.getWidth() + iC), u3.c.f(j6, vVarN0.getHeight() + iD), null, new Function1() { // from class: androidx.compose.foundation.layout.o1
            public final Object invoke(Object obj) {
                return p1.k(vVarN0, iA, iB, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // v2.d
    public void n(v2.k scope) {
        s3 s3Var = (s3) scope.t(x3.e());
        o(v3.i(this.insets, s3Var));
        m(v3.k(s3Var, this.insets));
    }
}
