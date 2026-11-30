package androidx.compose.ui.layout;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\n8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\f\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\"\u0010\u001e\u001a\u00020\u00118\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b\u001d\u0010\u0016¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/layout/y;", "Landroidx/compose/ui/layout/x;", "", "name", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "b", "Ljava/lang/String;", "Landroidx/compose/ui/layout/i0;", "c", "Landroidx/compose/ui/layout/i0;", "()Landroidx/compose/ui/layout/i0;", "setLeft", "(Landroidx/compose/ui/layout/i0;)V", "left", "Landroidx/compose/ui/layout/d;", "d", "Landroidx/compose/ui/layout/d;", "()Landroidx/compose/ui/layout/d;", "setTop", "(Landroidx/compose/ui/layout/d;)V", "top", "e", "a", "setRight", "right", "f", "setBottom", "bottom", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class y implements x {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i0 left = new i0();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private d top = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private i0 right = new i0();

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private d bottom = new d();

    public y(@Nullable String str) {
        this.name = str;
    }

    @Override // androidx.compose.ui.layout.x
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public i0 getRight() {
        return this.right;
    }

    @Override // androidx.compose.ui.layout.x
    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public i0 getLeft() {
        return this.left;
    }

    @Override // androidx.compose.ui.layout.x
    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public d getBottom() {
        return this.bottom;
    }

    @Override // androidx.compose.ui.layout.x
    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public d getTop() {
        return this.top;
    }

    @NotNull
    public String toString() {
        if (this.name == null) {
            return super.toString();
        }
        return "RectRulers(" + this.name + ')';
    }
}
