package kotlin;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.d;
import androidx.compose.runtime.d0;
import androidx.compose.ui.graphics.i0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p008k1.n3;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0003\u0010\fJ\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0004\u0010\fJ\u001a\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lb1/n0;", "Lb1/w;", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "disabledBackgroundColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Lk1/n3;", "(ZLandroidx/compose/runtime/Composer;I)Lk1/n3;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "b", "c", "d", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class n0 implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long backgroundColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long contentColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long disabledBackgroundColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long disabledContentColor;

    public /* synthetic */ n0(long j6, long j7, long j8, long j9, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9);
    }

    @Override // kotlin.w
    public n3<i0> backgroundColor(boolean z6, Composer composer, int i6) {
        composer.v(-655254499);
        if (d.P()) {
            d.Y(-655254499, i6, -1, "androidx.compose.material.DefaultButtonColors.backgroundColor (Button.kt:581)");
        }
        n3<i0> n3VarO = d0.o(i0.l(z6 ? this.backgroundColor : this.disabledBackgroundColor), composer, 0);
        if (d.P()) {
            d.X();
        }
        composer.t();
        return n3VarO;
    }

    @Override // kotlin.w
    public n3<i0> contentColor(boolean z6, Composer composer, int i6) {
        composer.v(-2133647540);
        if (d.P()) {
            d.Y(-2133647540, i6, -1, "androidx.compose.material.DefaultButtonColors.contentColor (Button.kt:586)");
        }
        n3<i0> n3VarO = d0.o(i0.l(z6 ? this.contentColor : this.disabledContentColor), composer, 0);
        if (d.P()) {
            d.X();
        }
        composer.t();
        return n3VarO;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || n0.class != other.getClass()) {
            return false;
        }
        n0 n0Var = (n0) other;
        return i0.r(this.backgroundColor, n0Var.backgroundColor) && i0.r(this.contentColor, n0Var.contentColor) && i0.r(this.disabledBackgroundColor, n0Var.disabledBackgroundColor) && i0.r(this.disabledContentColor, n0Var.disabledContentColor);
    }

    public int hashCode() {
        return (((((i0.x(this.backgroundColor) * 31) + i0.x(this.contentColor)) * 31) + i0.x(this.disabledBackgroundColor)) * 31) + i0.x(this.disabledContentColor);
    }

    private n0(long j6, long j7, long j8, long j9) {
        this.backgroundColor = j6;
        this.contentColor = j7;
        this.disabledBackgroundColor = j8;
        this.disabledContentColor = j9;
    }
}
