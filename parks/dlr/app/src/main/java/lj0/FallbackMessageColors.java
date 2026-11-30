package lj0;

import androidx.compose.ui.graphics.i0;
import i1.q0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: lj0.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, d2 = {"Llj0/a;", "", "Landroidx/compose/ui/graphics/i0;", "containerColor", "contentColor", "Li1/q0;", "leaveButtonColors", "<init>", "(JJLi1/q0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "()J", "b", "c", "Li1/q0;", "()Li1/q0;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FallbackMessageColors {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final long containerColor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long contentColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final q0 leaveButtonColors;

    public /* synthetic */ FallbackMessageColors(long j, long j2, q0 q0Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, q0Var);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getContainerColor() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getContentColor() {
        return this.contentColor;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final q0 getLeaveButtonColors() {
        return this.leaveButtonColors;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FallbackMessageColors)) {
            return false;
        }
        FallbackMessageColors fallbackMessageColors = (FallbackMessageColors) other;
        return i0.s(this.containerColor, fallbackMessageColors.containerColor) && i0.s(this.contentColor, fallbackMessageColors.contentColor) && Intrinsics.areEqual(this.leaveButtonColors, fallbackMessageColors.leaveButtonColors);
    }

    public int hashCode() {
        return (((i0.y(this.containerColor) * 31) + i0.y(this.contentColor)) * 31) + this.leaveButtonColors.hashCode();
    }

    @NotNull
    public String toString() {
        return "FallbackMessageColors(containerColor=" + i0.z(this.containerColor) + ", contentColor=" + i0.z(this.contentColor) + ", leaveButtonColors=" + this.leaveButtonColors + ")";
    }

    private FallbackMessageColors(long j, long j2, q0 q0Var) {
        Intrinsics.checkNotNullParameter(q0Var, "leaveButtonColors");
        this.containerColor = j;
        this.contentColor = j2;
        this.leaveButtonColors = q0Var;
    }
}
