package p001d0;

import h2.e;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import t2.PointerInputChange;

/* JADX INFO: loaded from: dlr-dex\classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000e\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001a\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u0019¨\u0006\u001b"}, d2 = {"Ld0/j2;", "", "Ld0/j1;", "orientation", "Lh2/e;", "initialPositionChange", "<init>", "(Ld0/j1;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "touchSlop", "b", "(F)J", "d", "(J)F", "c", "Lt2/a0;", "dragEvent", "a", "(Lt2/a0;F)J", "", "e", "()V", "Ld0/j1;", "getOrientation", "()Ld0/j1;", "J", "totalPositionChange", "foundation_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/TouchSlopDetector\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,1089:1\n65#2:1090\n69#2:1093\n69#2:1095\n65#2:1098\n60#3:1091\n70#3:1094\n70#3:1096\n60#3:1099\n53#3,3:1101\n53#3,3:1105\n22#4:1092\n22#4:1097\n30#5:1100\n30#5:1104\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/TouchSlopDetector\n*L\n925#1:1090\n925#1:1093\n927#1:1095\n927#1:1098\n925#1:1091\n925#1:1094\n927#1:1096\n927#1:1099\n975#1:1101,3\n977#1:1105,3\n925#1:1092\n927#1:1097\n975#1:1100\n977#1:1104\n*E\n"})
public final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final j1 orientation;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private long totalPositionChange;

    public /* synthetic */ j2(j1 j1Var, long j6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j1Var, j6);
    }

    private final long b(float touchSlop) {
        if (this.orientation == null) {
            long j6 = this.totalPositionChange;
            return e.p(this.totalPositionChange, e.r(e.h(j6, e.k(j6)), touchSlop));
        }
        float fD = d(this.totalPositionChange) - (Math.signum(d(this.totalPositionChange)) * touchSlop);
        float fC = c(this.totalPositionChange);
        if (this.orientation != j1.Horizontal) {
            return e.e((((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fD)) & 4294967295L));
        }
        return e.e((((long) Float.floatToRawIntBits(fC)) & 4294967295L) | (Float.floatToRawIntBits(fD) << 32));
    }

    public final long a(@NotNull PointerInputChange dragEvent, float touchSlop) {
        long jQ = e.q(this.totalPositionChange, e.p(dragEvent.getPosition(), dragEvent.getPreviousPosition()));
        this.totalPositionChange = jQ;
        return (this.orientation == null ? e.k(jQ) : Math.abs(d(jQ))) >= touchSlop ? b(touchSlop) : e.INSTANCE.b();
    }

    public final float c(long j6) {
        return Float.intBitsToFloat((int) (this.orientation == j1.Horizontal ? j6 & 4294967295L : j6 >> 32));
    }

    public final float d(long j6) {
        return Float.intBitsToFloat((int) (this.orientation == j1.Horizontal ? j6 >> 32 : j6 & 4294967295L));
    }

    public final void e() {
        this.totalPositionChange = e.INSTANCE.c();
    }

    private j2(j1 j1Var, long j6) {
        this.orientation = j1Var;
        this.totalPositionChange = j6;
    }
}
