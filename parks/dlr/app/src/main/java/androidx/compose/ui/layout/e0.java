package androidx.compose.ui.layout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0003\u001a\u00020\u00028\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00020\u00048\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\b\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/layout/e0;", "Landroidx/compose/ui/layout/v$a;", "", "parentWidth", "Lx3/t;", "parentLayoutDirection", "", "density", "fontScale", "<init>", "(ILx3/t;FF)V", "b", "I", "x", "()I", "c", "Lx3/t;", "v", "()Lx3/t;", "d", "F", "getDensity", "()F", "e", "Q1", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class e0 extends v.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final int parentWidth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final x3.t parentLayoutDirection;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final float density;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final float fontScale;

    public e0(int i6, @NotNull x3.t tVar, float f6, float f7) {
        this.parentWidth = i6;
        this.parentLayoutDirection = tVar;
        this.density = f6;
        this.fontScale = f7;
    }

    @Override // androidx.compose.ui.layout.v.a, x3.l
    /* JADX INFO: renamed from: Q1, reason: from getter */
    public float getFontScale() {
        return this.fontScale;
    }

    @Override // androidx.compose.ui.layout.v.a, x3.d
    public float getDensity() {
        return this.density;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v.a
    @NotNull
    /* JADX INFO: renamed from: v, reason: from getter */
    public x3.t getParentLayoutDirection() {
        return this.parentLayoutDirection;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.compose.ui.layout.v.a
    /* JADX INFO: renamed from: x, reason: from getter */
    public int getParentWidth() {
        return this.parentWidth;
    }
}
