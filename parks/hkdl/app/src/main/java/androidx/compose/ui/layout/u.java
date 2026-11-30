package androidx.compose.ui.layout;

import kotlin.Metadata;
import w2.r1;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/layout/u;", "Landroidx/compose/ui/layout/v$a;", "Lw2/r1;", "owner", "<init>", "(Lw2/r1;)V", "b", "Lw2/r1;", "getOwner", "()Lw2/r1;", "", "x", "()I", "parentWidth", "Lu3/t;", "u", "()Lu3/t;", "parentLayoutDirection", "", "getDensity", "()F", "density", "R1", "fontScale", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class u extends v.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final r1 owner;

    public u(r1 r1Var) {
        this.owner = r1Var;
    }

    @Override // androidx.compose.ui.layout.v.a, u3.l
    /* JADX INFO: renamed from: R1 */
    public float getFontScale() {
        return this.owner.getDensity().getFontScale();
    }

    @Override // androidx.compose.ui.layout.v.a, u3.d
    public float getDensity() {
        return this.owner.getDensity().getDensity();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v.a
    /* JADX INFO: renamed from: u */
    public u3.t getParentLayoutDirection() {
        return this.owner.getLayoutDirection();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v.a
    /* JADX INFO: renamed from: x */
    public int getParentWidth() {
        return this.owner.getRoot().F0();
    }
}
