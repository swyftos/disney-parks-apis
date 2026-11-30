package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.input.nestedscroll.NestedScrollSource;
import androidx.compose.ui.unit.Velocity;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Pager.kt */
/* JADX INFO: loaded from: C:\Users\elia\Documents\disney-parks-apis\parks\aulani\app\src\main\dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\f\u001a\u00020\r*\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ \u0010\u001b\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u001f*\u00020\u0011H\u0002¢\u0006\u0004\b \u0010!R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\""}, d2 = {"Landroidx/compose/foundation/pager/DefaultPagerNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "state", "Landroidx/compose/foundation/pager/PagerState;", "orientation", "Landroidx/compose/foundation/gestures/Orientation;", "<init>", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/Orientation;)V", "getState", "()Landroidx/compose/foundation/pager/PagerState;", "getOrientation", "()Landroidx/compose/foundation/gestures/Orientation;", "consumeOnOrientation", "Landroidx/compose/ui/unit/Velocity;", "consumeOnOrientation-QWom1Mo", "(JLandroidx/compose/foundation/gestures/Orientation;)J", "onPreScroll", "Landroidx/compose/ui/geometry/Offset;", "available", "source", "Landroidx/compose/ui/input/nestedscroll/NestedScrollSource;", "onPreScroll-OzD1aCk", "(JI)J", "onPostScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mainAxis", "", "mainAxis-k-4lQ0M", "(J)F", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class DefaultPagerNestedScrollConnection implements NestedScrollConnection {
    private final Orientation orientation;
    private final PagerState state;

    public DefaultPagerNestedScrollConnection(PagerState r1, Orientation r2) {
        this.state = r1;
        this.orientation = r2;
    }

    public final PagerState getState() {
        return this.state;
    }

    public final Orientation getOrientation() {
        return this.orientation;
    }

    /* JADX INFO: renamed from: consumeOnOrientation-QWom1Mo, reason: not valid java name */
    public final long m1365consumeOnOrientationQWom1Mo(long r7, Orientation r9) {
        if (r9 != Orientation.Vertical) goto L7;
        return Velocity.copy-OhffZ5M$default(r7, 0.0f, 0.0f, 2, null);
    L7:
        return Velocity.copy-OhffZ5M$default(r7, 0.0f, 0.0f, 1, null);
    }

    /* JADX INFO: renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    public long m1368onPreScrollOzD1aCk(long r8, int r10) {
        if (NestedScrollSource.equals-impl0(r10, NestedScrollSource.Companion.getUserInput-WNlRxjI()) == false) goto L24;
        if (Math.abs(this.state.getCurrentPageOffsetFraction()) <= 1.0E-6d) goto L24;
        float r11 = this.state.getCurrentPageOffsetFraction() * this.state.getPageSize$foundation_release();
        float r0 = ((this.state.getLayoutInfo().getPageSize() + this.state.getLayoutInfo().getPageSpacing()) * (-Math.signum(this.state.getCurrentPageOffsetFraction()))) + r11;
        if (this.state.getCurrentPageOffsetFraction() <= 0.0f) goto L10;
        r0 = r11;
        r11 = r0;
    L10:
        if (this.orientation != Orientation.Horizontal) goto L12;
        long r1 = r8 >> 32;
    L13:
        float r12 = -this.state.dispatchRawDelta(-RangesKt.coerceIn(Float.intBitsToFloat((int) r1), r11, r0));
        if (this.orientation != Orientation.Horizontal) goto L16;
        float r2 = r12;
    L18:
        if (this.orientation == Orientation.Vertical) goto L22;
        r12 = Float.intBitsToFloat((int) (r8 & 4294967295L));
    L22:
        return Offset.copy-dBAh8RU(r8, r2, r12);
    L16:
        r2 = Float.intBitsToFloat((int) (r8 >> 32));
        goto L18
    L12:
        r1 = r8 & 4294967295L;
    L24:
        return Offset.Companion.getZero-F1C5BW0();
    }

    /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
    public long m1367onPostScrollDzOQY0M(long r1, long r3, int r5) {
        if (NestedScrollSource.equals-impl0(r5, NestedScrollSource.Companion.getSideEffect-WNlRxjI()) == false) goto L10;
        if (m1364mainAxisk4lQ0M(r3) == 0.0f) goto L10;
        throw new CancellationException("Scroll cancelled");
    L10:
        return Offset.Companion.getZero-F1C5BW0();
    }

    /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
    public Object m1366onPostFlingRZ2iAVY(long r1, long r3, Continuation<? super Velocity> r5) {
        return Velocity.box-impl(m1365consumeOnOrientationQWom1Mo(r3, this.orientation));
    }

    /* JADX INFO: renamed from: mainAxis-k-4lQ0M, reason: not valid java name */
    private final float m1364mainAxisk4lQ0M(long r3) {
        if (this.orientation != Orientation.Horizontal) goto L7;
        long r2 = r3 >> 32;
    L6:
        return Float.intBitsToFloat((int) r2);
    L7:
        r2 = r3 & 4294967295L;
        goto L6
    }
}
