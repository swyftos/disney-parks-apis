package p007l0;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import p001d0.s;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\t\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Ll0/r;", "Ld0/s;", "Ll0/d1;", "pagerState", "defaultBringIntoViewSpec", "<init>", "(Ll0/d1;Ld0/s;)V", "", "proposedOffsetMove", "c", "(F)F", "offset", "size", "containerSize", "b", "(FFF)F", "Ll0/d1;", "getPagerState", "()Ll0/d1;", "Ld0/s;", "getDefaultBringIntoViewSpec", "()Ld0/s;", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class r implements s {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final d1 pagerState;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final s defaultBringIntoViewSpec;

    public r(@NotNull d1 d1Var, @NotNull s sVar) {
        this.pagerState = d1Var;
        this.defaultBringIntoViewSpec = sVar;
    }

    private final float c(float proposedOffsetMove) {
        float firstVisiblePageOffset = this.pagerState.getFirstVisiblePageOffset() * (-1);
        while (proposedOffsetMove > 0.0f && firstVisiblePageOffset < proposedOffsetMove) {
            firstVisiblePageOffset += this.pagerState.G();
        }
        while (proposedOffsetMove < 0.0f && firstVisiblePageOffset > proposedOffsetMove) {
            firstVisiblePageOffset -= this.pagerState.G();
        }
        return firstVisiblePageOffset;
    }

    @Override // p001d0.s
    public float b(float offset, float size, float containerSize) {
        float fB = this.defaultBringIntoViewSpec.b(offset, size, containerSize);
        boolean z5 = false;
        if (offset <= 0.0f ? offset + size <= 0.0f : offset + size > containerSize) {
            z5 = true;
        }
        if (Math.abs(fB) != 0.0f && z5) {
            return c(fB);
        }
        if (Math.abs(this.pagerState.getFirstVisiblePageOffset()) < 1.0E-6d) {
            return 0.0f;
        }
        float firstVisiblePageOffset = this.pagerState.getFirstVisiblePageOffset() * (-1.0f);
        if (this.pagerState.getLastScrolledForward()) {
            firstVisiblePageOffset += this.pagerState.G();
        }
        return RangesKt.coerceIn(firstVisiblePageOffset, -containerSize, containerSize);
    }
}
