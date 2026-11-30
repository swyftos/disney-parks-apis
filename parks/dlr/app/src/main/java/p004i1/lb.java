package p004i1;

import androidx.compose.ui.graphics.i0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0013\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Li1/lb;", "", "Landroidx/compose/ui/graphics/i0;", "containerColor", "dividerColor", "Li1/nf;", "inputFieldColors", "<init>", "(JJLi1/nf;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "J", "()J", "b", "c", "Li1/nf;", "getInputFieldColors", "()Li1/nf;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class lb {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final long containerColor;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final long dividerColor;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final nf inputFieldColors;

    public /* synthetic */ lb(long j6, long j7, nf nfVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j6, j7, nfVar);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getContainerColor() {
        return this.containerColor;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getDividerColor() {
        return this.dividerColor;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof lb)) {
            return false;
        }
        lb lbVar = (lb) other;
        return i0.s(this.containerColor, lbVar.containerColor) && i0.s(this.dividerColor, lbVar.dividerColor) && Intrinsics.areEqual(this.inputFieldColors, lbVar.inputFieldColors);
    }

    public int hashCode() {
        return (((i0.y(this.containerColor) * 31) + i0.y(this.dividerColor)) * 31) + this.inputFieldColors.hashCode();
    }

    private lb(long j6, long j7, nf nfVar) {
        this.containerColor = j6;
        this.dividerColor = j7;
        this.inputFieldColors = nfVar;
    }
}
