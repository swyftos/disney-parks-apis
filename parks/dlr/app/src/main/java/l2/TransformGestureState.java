package l2;

import h2.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: zi0.e0, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001c\b\u0082\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0004\u0012\b\b\u0002\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b \u0010\u001fR\"\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010$R\"\u0010\b\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010$R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010'\u001a\u0004\b\u001c\u0010(\"\u0004\b)\u0010*R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b!\u0010\u001f\"\u0004\b+\u0010,R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010\u001d\u001a\u0004\b\u0018\u0010\u001f\"\u0004\b-\u0010,¨\u0006."}, d2 = {"Lzi0/e0;", "", "", "touchSlop", "", "shouldConsume", "panZoomLock", "rotation", "zoom", "Lh2/e;", "pan", "pastTouchSlop", "lockedToPanZoom", "<init>", "(FZZFFJZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "g", "()F", "b", "Z", "f", "()Z", "c", "d", "e", "l", "(F)V", "h", "m", "J", "()J", "j", "(J)V", "k", "(Z)V", "i", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final /* data */ class TransformGestureState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float touchSlop;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean shouldConsume;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean panZoomLock;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private float rotation;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private float zoom;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private long pan;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private boolean pastTouchSlop;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    private boolean lockedToPanZoom;

    public /* synthetic */ TransformGestureState(float f, boolean z, boolean z2, float f2, float f3, long j, boolean z3, boolean z4, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, z, z2, f2, f3, j, z3, z4);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getLockedToPanZoom() {
        return this.lockedToPanZoom;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getPan() {
        return this.pan;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getPanZoomLock() {
        return this.panZoomLock;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getPastTouchSlop() {
        return this.pastTouchSlop;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final float getRotation() {
        return this.rotation;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TransformGestureState)) {
            return false;
        }
        TransformGestureState transformGestureState = (TransformGestureState) other;
        return Float.compare(this.touchSlop, transformGestureState.touchSlop) == 0 && this.shouldConsume == transformGestureState.shouldConsume && this.panZoomLock == transformGestureState.panZoomLock && Float.compare(this.rotation, transformGestureState.rotation) == 0 && Float.compare(this.zoom, transformGestureState.zoom) == 0 && e.j(this.pan, transformGestureState.pan) && this.pastTouchSlop == transformGestureState.pastTouchSlop && this.lockedToPanZoom == transformGestureState.lockedToPanZoom;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final boolean getShouldConsume() {
        return this.shouldConsume;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final float getTouchSlop() {
        return this.touchSlop;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final float getZoom() {
        return this.zoom;
    }

    public int hashCode() {
        return (((((((((((((Float.hashCode(this.touchSlop) * 31) + Boolean.hashCode(this.shouldConsume)) * 31) + Boolean.hashCode(this.panZoomLock)) * 31) + Float.hashCode(this.rotation)) * 31) + Float.hashCode(this.zoom)) * 31) + e.o(this.pan)) * 31) + Boolean.hashCode(this.pastTouchSlop)) * 31) + Boolean.hashCode(this.lockedToPanZoom);
    }

    public final void i(boolean z) {
        this.lockedToPanZoom = z;
    }

    public final void j(long j) {
        this.pan = j;
    }

    public final void k(boolean z) {
        this.pastTouchSlop = z;
    }

    public final void l(float f) {
        this.rotation = f;
    }

    public final void m(float f) {
        this.zoom = f;
    }

    @NotNull
    public String toString() {
        return "TransformGestureState(touchSlop=" + this.touchSlop + ", shouldConsume=" + this.shouldConsume + ", panZoomLock=" + this.panZoomLock + ", rotation=" + this.rotation + ", zoom=" + this.zoom + ", pan=" + e.s(this.pan) + ", pastTouchSlop=" + this.pastTouchSlop + ", lockedToPanZoom=" + this.lockedToPanZoom + ")";
    }

    private TransformGestureState(float f, boolean z, boolean z2, float f2, float f3, long j, boolean z3, boolean z4) {
        this.touchSlop = f;
        this.shouldConsume = z;
        this.panZoomLock = z2;
        this.rotation = f2;
        this.zoom = f3;
        this.pan = j;
        this.pastTouchSlop = z3;
        this.lockedToPanZoom = z4;
    }

    public /* synthetic */ TransformGestureState(float f, boolean z, boolean z2, float f2, float f3, long j, boolean z3, boolean z4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(f, z, z2, (i & 8) != 0 ? 0.0f : f2, (i & 16) != 0 ? 1.0f : f3, (i & 32) != 0 ? e.b.c() : j, (i & 64) != 0 ? false : z3, (i & 128) != 0 ? false : z4, null);
    }
}
