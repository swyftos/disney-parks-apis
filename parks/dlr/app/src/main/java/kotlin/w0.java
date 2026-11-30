package kotlin;

import androidx.compose.ui.graphics.i0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p008n1.j4;
import p008n1.m;
import p008n1.v4;
import p008n1.w;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0003\u0010\fJ\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0017¢\u0006\u0004\b\u0004\u0010\fJ\u001a\u0010\u000f\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Lc1/w0;", "Lc1/e0;", "Landroidx/compose/ui/graphics/i0;", "backgroundColor", "contentColor", "disabledBackgroundColor", "disabledContentColor", "<init>", "(JJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "enabled", "Ln1/v4;", "(ZLn1/m;I)Ln1/v4;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "b", "c", "d", "material"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class w0 implements e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long backgroundColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long contentColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final long disabledBackgroundColor;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final long disabledContentColor;

    public /* synthetic */ w0(long j6, long j7, long j8, long j9, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, j8, j9);
    }

    @Override // kotlin.e0
    @NotNull
    public v4<i0> backgroundColor(boolean z5, @Nullable m mVar, int i6) {
        mVar.s(-655254499);
        if (w.P()) {
            w.Y(-655254499, i6, -1, "androidx.compose.material.DefaultButtonColors.backgroundColor (Button.kt:581)");
        }
        v4<i0> v4VarO = j4.o(i0.m(z5 ? this.backgroundColor : this.disabledBackgroundColor), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    @Override // kotlin.e0
    @NotNull
    public v4<i0> contentColor(boolean z5, @Nullable m mVar, int i6) {
        mVar.s(-2133647540);
        if (w.P()) {
            w.Y(-2133647540, i6, -1, "androidx.compose.material.DefaultButtonColors.contentColor (Button.kt:586)");
        }
        v4<i0> v4VarO = j4.o(i0.m(z5 ? this.contentColor : this.disabledContentColor), mVar, 0);
        if (w.P()) {
            w.X();
        }
        mVar.q();
        return v4VarO;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || w0.class != other.getClass()) {
            return false;
        }
        w0 w0Var = (w0) other;
        return i0.s(this.backgroundColor, w0Var.backgroundColor) && i0.s(this.contentColor, w0Var.contentColor) && i0.s(this.disabledBackgroundColor, w0Var.disabledBackgroundColor) && i0.s(this.disabledContentColor, w0Var.disabledContentColor);
    }

    public int hashCode() {
        return (((((i0.y(this.backgroundColor) * 31) + i0.y(this.contentColor)) * 31) + i0.y(this.disabledBackgroundColor)) * 31) + i0.y(this.disabledContentColor);
    }

    private w0(long j6, long j7, long j8, long j9) {
        this.backgroundColor = j6;
        this.contentColor = j7;
        this.disabledBackgroundColor = j8;
        this.disabledContentColor = j9;
    }
}
