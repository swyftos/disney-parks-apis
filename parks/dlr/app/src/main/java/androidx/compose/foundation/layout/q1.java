package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.q4;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\u0010\u001a\u00020\r*\u00020\b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR+\u0010%\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010\u0007R+\u0010)\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u00048B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\"\u001a\u0004\b'\u0010#\"\u0004\b(\u0010\u0007R\u001a\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00040*8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b&\u0010#¨\u0006/"}, d2 = {"Landroidx/compose/foundation/layout/q1;", "Lx2/x;", "Ly2/d;", "Ly2/j;", "Landroidx/compose/foundation/layout/u3;", "insets", "<init>", "(Landroidx/compose/foundation/layout/u3;)V", "Landroidx/compose/ui/layout/m;", "Lx2/c0;", "measurable", "Lx3/b;", "constraints", "Lx2/e0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m;Lx2/c0;J)Lx2/e0;", "measure", "Ly2/k;", "scope", "", "o", "(Ly2/k;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "d", "Landroidx/compose/foundation/layout/u3;", "<set-?>", "e", "Ln1/b2;", "()Landroidx/compose/foundation/layout/u3;", "l", "unconsumedInsets", "f", "c", "k", "consumedInsets", "Ly2/l;", "getKey", "()Ly2/l;", "key", "value", "foundation-layout"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWindowInsetsPadding.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsPaddingModifier\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,623:1\n85#2:624\n117#2,2:625\n85#2:627\n117#2,2:628\n*S KotlinDebug\n*F\n+ 1 WindowInsetsPadding.kt\nandroidx/compose/foundation/layout/InsetsPaddingModifier\n*L\n371#1:624\n371#1:625,2\n372#1:627\n372#1:628,2\n*E\n"})
public final class q1 implements x2.x, y2.d, y2.j<u3> {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final u3 insets;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 unconsumedInsets;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final p008n1.b2 consumedInsets;

    public q1(@NotNull u3 u3Var) {
        this.insets = u3Var;
        this.unconsumedInsets = q4.d(u3Var, null, 2, null);
        this.consumedInsets = q4.d(u3Var, null, 2, null);
    }

    private final u3 c() {
        return (u3) this.consumedInsets.getValue();
    }

    private final u3 e() {
        return (u3) this.unconsumedInsets.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(androidx.compose.ui.layout.v vVar, int i6, int i7, androidx.compose.ui.layout.v.a aVar) {
        androidx.compose.ui.layout.v.a.K(aVar, vVar, i6, i7, 0.0f, 4, null);
        return Unit.INSTANCE;
    }

    private final void k(u3 u3Var) {
        this.consumedInsets.setValue(u3Var);
    }

    private final void l(u3 u3Var) {
        this.unconsumedInsets.setValue(u3Var);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof q1) {
            return Intrinsics.areEqual(((q1) other).insets, this.insets);
        }
        return false;
    }

    @Override // y2.j
    @NotNull
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public u3 getValue() {
        return c();
    }

    @Override // y2.j
    @NotNull
    public y2.l<u3> getKey() {
        return z3.e();
    }

    public int hashCode() {
        return this.insets.hashCode();
    }

    @Override // x2.x
    @NotNull
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public x2.e0 mo11measure3p2s80s(@NotNull androidx.compose.ui.layout.m mVar, @NotNull x2.c0 c0Var, long j6) {
        final int iD = e().d(mVar, mVar.getLayoutDirection());
        final int iA = e().a(mVar);
        int iB = e().b(mVar, mVar.getLayoutDirection()) + iD;
        int iC = e().c(mVar) + iA;
        final androidx.compose.ui.layout.v vVarU0 = c0Var.u0(x3.c.i(j6, -iB, -iC));
        return androidx.compose.ui.layout.m.s1(mVar, x3.c.g(j6, vVarU0.getWidth() + iB), x3.c.f(j6, vVarU0.getHeight() + iC), null, new Function1() { // from class: androidx.compose.foundation.layout.p1
            public final Object invoke(Object obj) {
                return q1.j(vVarU0, iD, iA, (androidx.compose.ui.layout.v.a) obj);
            }
        }, 4, null);
    }

    @Override // y2.d
    public void o(@NotNull y2.k scope) {
        u3 u3Var = (u3) scope.j(z3.e());
        l(x3.h(this.insets, u3Var));
        k(x3.j(u3Var, this.insets));
    }
}
