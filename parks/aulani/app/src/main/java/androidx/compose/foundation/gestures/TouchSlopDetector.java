package androidx.compose.foundation.gestures;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: DragGestureDetector.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\n\u001a\u00020\u000b*\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u00020\u000b*\u00020\u0005¢\u0006\u0004\b\u000f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b\u0016\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\u0010\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0011¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/gestures/TouchSlopDetector;", "", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "initialPositionChange", "Landroidx/compose/ui/geometry/Offset;", "<init>", "(Landroidx/compose/foundation/gestures/Orientation;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "mainAxis", "", "mainAxis-k-4lQ0M", "(J)F", "crossAxis", "crossAxis-k-4lQ0M", "totalPositionChange", "J", "addPointerInputChange", "dragEvent", "Landroidx/compose/ui/input/pointer/PointerInputChange;", "touchSlop", "addPointerInputChange-dBAh8RU", "(Landroidx/compose/ui/input/pointer/PointerInputChange;F)J", "reset", "", "calculatePostSlopOffset", "calculatePostSlopOffset-tuRUvjQ", "(F)J", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TouchSlopDetector {
    public static final int $stable = 8;
    private final Orientation orientation;
    private long totalPositionChange;

    static {
    }

    public /* synthetic */ TouchSlopDetector(Orientation r1, long r2, DefaultConstructorMarker r4) {
        this(r1, r2);
    }

    private TouchSlopDetector(Orientation r1, long r2) {
        this.orientation = r1;
        this.totalPositionChange = r2;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    public /* synthetic */ TouchSlopDetector(Orientation r2, long r3, int r5, DefaultConstructorMarker r6) {
        DefaultConstructorMarker r0 = null;
        if ((r5 & 1) == 0) goto L6;
        r2 = null;
    L6:
        if ((r5 & 2) == 0) goto L8;
        r3 = Offset.Companion.getZero-F1C5BW0();
    L8:
        this(r2, r3, r0);
    }

    /* JADX INFO: renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    public final float m756mainAxisk4lQ0M(long r3) {
        if (this.orientation != Orientation.Horizontal) goto L7;
        long r2 = r3 >> 32;
    L6:
        return Float.intBitsToFloat((int) r2);
    L7:
        r2 = r3 & 4294967295L;
        goto L6
    }

    /* JADX INFO: renamed from: crossAxis-k-4lQ0M, reason: not valid java name */
    public final float m755crossAxisk4lQ0M(long r3) {
        if (this.orientation != Orientation.Horizontal) goto L7;
        long r2 = r3 & 4294967295L;
    L6:
        return Float.intBitsToFloat((int) r2);
    L7:
        r2 = r3 >> 32;
        goto L6
    }

    /* JADX INFO: renamed from: addPointerInputChange-dBAh8RU, reason: not valid java name */
    public final long m754addPointerInputChangedBAh8RU(PointerInputChange r5, float r6) {
        long r0 = Offset.minus-MK-Hz9U(r5.getPosition-F1C5BW0(), r5.getPreviousPosition-F1C5BW0());
        long r1 = Offset.plus-MK-Hz9U(this.totalPositionChange, r0);
        this.totalPositionChange = r1;
        if (this.orientation != null) goto L5;
        float r7 = Offset.getDistance-impl(r1);
    L7:
        if (r7 < r6) goto L11;
        return m753calculatePostSlopOffsettuRUvjQ(r6);
    L11:
        return Offset.Companion.getUnspecified-F1C5BW0();
    L5:
        r7 = Math.abs(m756mainAxisk4lQ0M(r1));
        goto L7
    }

    public final void reset() {
        this.totalPositionChange = Offset.Companion.getZero-F1C5BW0();
    }

    /* JADX INFO: renamed from: calculatePostSlopOffset-tuRUvjQ, reason: not valid java name */
    private final long m753calculatePostSlopOffsettuRUvjQ(float r6) {
        if (this.orientation != null) goto L6;
        long r0 = this.totalPositionChange;
        return Offset.minus-MK-Hz9U(this.totalPositionChange, Offset.times-tuRUvjQ(Offset.div-tuRUvjQ(r0, Offset.getDistance-impl(r0)), r6));
    L6:
        float r1 = m756mainAxisk4lQ0M(this.totalPositionChange) - (Math.signum(m756mainAxisk4lQ0M(this.totalPositionChange)) * r6);
        float r7 = m755crossAxisk4lQ0M(this.totalPositionChange);
        if (this.orientation != Orientation.Horizontal) goto L11;
        long r2 = Float.floatToRawIntBits(r1);
        return Offset.constructor-impl((((long) Float.floatToRawIntBits(r7)) & 4294967295L) | (r2 << 32));
    L11:
        return Offset.constructor-impl((Float.floatToRawIntBits(r7) << 32) | (((long) Float.floatToRawIntBits(r1)) & 4294967295L));
    }
}
