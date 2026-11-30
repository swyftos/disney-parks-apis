package androidx.compose.ui.layout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import z2.s0;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0019\u001a\u00020\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/layout/l;", "Landroidx/compose/ui/layout/v$a;", "Lz2/s0;", "within", "<init>", "(Lz2/s0;)V", "Landroidx/compose/ui/layout/b0;", "", "defaultValue", "t", "(Landroidx/compose/ui/layout/b0;F)F", "b", "Lz2/s0;", "", "x", "()I", "parentWidth", "Lx3/t;", "v", "()Lx3/t;", "parentLayoutDirection", "getDensity", "()F", "density", "Q1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class l extends v.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s0 within;

    public l(@NotNull s0 s0Var) {
        this.within = s0Var;
    }

    @Override // androidx.compose.ui.layout.v.a, x3.l
    /* JADX INFO: renamed from: Q1 */
    public float getFontScale() {
        return this.within.getFontScale();
    }

    @Override // androidx.compose.ui.layout.v.a, x3.d
    public float getDensity() {
        return this.within.getDensity();
    }

    @Override // androidx.compose.ui.layout.v.a
    public float t(@NotNull b0 b0Var, float f6) {
        return b0Var.b() != null ? ((Number) b0Var.b().invoke(this, Float.valueOf(f6))).floatValue() : this.within.x1(b0Var, f6);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v.a
    @NotNull
    /* JADX INFO: renamed from: v */
    public x3.t getParentLayoutDirection() {
        return this.within.getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v.a
    /* JADX INFO: renamed from: x */
    public int getParentWidth() {
        return this.within.P0();
    }
}
