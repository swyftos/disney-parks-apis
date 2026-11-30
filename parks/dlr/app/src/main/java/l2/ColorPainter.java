package l2;

import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.graphics.j0;
import h2.k;
import j2.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: l2.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020%8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010 ¨\u0006)"}, d2 = {"Ll2/c;", "Ll2/d;", "Landroidx/compose/ui/graphics/i0;", "color", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lj2/f;", "", "m", "(Lj2/f;)V", "", "alpha", "", "a", "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/j0;)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "g", "J", "getColor-0d7_KjU", "()J", "h", "F", "i", "Landroidx/compose/ui/graphics/j0;", "Lh2/k;", "j", "k", "intrinsicSize", "ui-graphics_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ColorPainter extends d {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final long color;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private float alpha;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private j0 colorFilter;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private final long intrinsicSize;

    public /* synthetic */ ColorPainter(long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6);
    }

    @Override // l2.d
    protected boolean a(float alpha) {
        this.alpha = alpha;
        return true;
    }

    @Override // l2.d
    protected boolean b(@Nullable j0 colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ColorPainter) && i0.s(this.color, ((ColorPainter) other).color);
    }

    public int hashCode() {
        return i0.y(this.color);
    }

    @Override // l2.d
    /* JADX INFO: renamed from: k, reason: from getter */
    public long getIntrinsicSize() {
        return this.intrinsicSize;
    }

    @Override // l2.d
    protected void m(@NotNull f fVar) {
        f.O1(fVar, this.color, 0L, 0L, this.alpha, null, this.colorFilter, 0, 86, null);
    }

    @NotNull
    public String toString() {
        return "ColorPainter(color=" + ((Object) i0.z(this.color)) + ')';
    }

    private ColorPainter(long j6) {
        this.color = j6;
        this.alpha = 1.0f;
        this.intrinsicSize = k.INSTANCE.a();
    }
}
