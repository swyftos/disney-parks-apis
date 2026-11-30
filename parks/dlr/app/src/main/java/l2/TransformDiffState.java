package l2;

import d0.k2;
import h2.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.o;

/* JADX INFO: renamed from: zi0.d0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0082\b\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001f\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0019R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, d2 = {"Lzi0/d0;", "", "Lt2/o;", "event", "<init>", "(Lt2/o;)V", "", "zoomChange", "rotationChange", "Lh2/e;", "panChange", "(FFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "c", "()F", "b", "J", "()J", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class TransformDiffState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float zoomChange;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final float rotationChange;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final long panChange;

    public /* synthetic */ TransformDiffState(float f, float f2, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, f2, j);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final long getPanChange() {
        return this.panChange;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final float getRotationChange() {
        return this.rotationChange;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final float getZoomChange() {
        return this.zoomChange;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransformDiffState)) {
            return false;
        }
        TransformDiffState transformDiffState = (TransformDiffState) other;
        return Float.compare(this.zoomChange, transformDiffState.zoomChange) == 0 && Float.compare(this.rotationChange, transformDiffState.rotationChange) == 0 && e.j(this.panChange, transformDiffState.panChange);
    }

    public int hashCode() {
        return (((Float.hashCode(this.zoomChange) * 31) + Float.hashCode(this.rotationChange)) * 31) + e.o(this.panChange);
    }

    @NotNull
    public String toString() {
        return "TransformDiffState(zoomChange=" + this.zoomChange + ", rotationChange=" + this.rotationChange + ", panChange=" + e.s(this.panChange) + ")";
    }

    private TransformDiffState(float f, float f2, long j) {
        this.zoomChange = f;
        this.rotationChange = f2;
        this.panChange = j;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TransformDiffState(@NotNull o oVar) {
        this(k2.f(oVar), k2.e(oVar), k2.d(oVar), null);
        Intrinsics.checkNotNullParameter(oVar, "event");
    }
}
