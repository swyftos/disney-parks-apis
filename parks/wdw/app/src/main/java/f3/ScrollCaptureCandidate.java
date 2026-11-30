package f3;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p002g3.v;
import x2.r;
import x3.p;

/* JADX INFO: renamed from: f3.i, reason: from toString */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u000f\u0010\u001a¨\u0006\u001b"}, d2 = {"Lf3/i;", "", "Lg3/v;", "node", "", "depth", "Lx3/p;", "viewportBoundsInWindow", "Lx2/r;", "coordinates", "<init>", "(Lg3/v;ILx3/p;Lx2/r;)V", "", "toString", "()Ljava/lang/String;", "a", "Lg3/v;", "c", "()Lg3/v;", "b", "I", "()I", "Lx3/p;", "d", "()Lx3/p;", "Lx2/r;", "()Lx2/r;", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class ScrollCaptureCandidate {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final v node;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int depth;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final p viewportBoundsInWindow;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final r coordinates;

    public ScrollCaptureCandidate(@NotNull v vVar, int i6, @NotNull p pVar, @NotNull r rVar) {
        this.node = vVar;
        this.depth = i6;
        this.viewportBoundsInWindow = pVar;
        this.coordinates = rVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final r getCoordinates() {
        return this.coordinates;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getDepth() {
        return this.depth;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final v getNode() {
        return this.node;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final p getViewportBoundsInWindow() {
        return this.viewportBoundsInWindow;
    }

    @NotNull
    public String toString() {
        return "ScrollCaptureCandidate(node=" + this.node + ", depth=" + this.depth + ", viewportBoundsInWindow=" + this.viewportBoundsInWindow + ", coordinates=" + this.coordinates + ')';
    }
}
