package r2;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import u3.y;
import u3.z;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0003R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001f\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001e\u0010\u001c¨\u0006 "}, d2 = {"Lr2/d;", "", "<init>", "()V", "", "timeMillis", "Le2/e;", "position", "", "a", "(JJ)V", "Lu3/y;", "maximumVelocity", "b", "(J)J", "e", "Lr2/c$a;", "Lr2/c$a;", "strategy", "Lr2/c;", "Lr2/c;", "xVelocityTracker", "c", "yVelocityTracker", "d", "J", "()J", "f", "(J)V", "currentPointerPositionAccumulator", "g", "lastMoveEventTimeStamp", "ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nVelocityTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTracker\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,725:1\n65#2:726\n69#2:729\n60#3:727\n70#3:730\n22#4:728\n22#4:731\n57#5,4:732\n*S KotlinDebug\n*F\n+ 1 VelocityTracker.kt\nandroidx/compose/ui/input/pointer/util/VelocityTracker\n*L\n75#1:726\n76#1:729\n75#1:727\n76#1:730\n75#1:728\n76#1:731\n103#1:732,4\n*E\n"})
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final c.a strategy;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final c xVelocityTracker;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final c yVelocityTracker;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private long currentPointerPositionAccumulator;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private long lastMoveEventTimeStamp;

    public d() {
        c.a aVar = e.i() ? c.a.Impulse : c.a.Lsq2;
        this.strategy = aVar;
        this.xVelocityTracker = new c(false, aVar, 1, null);
        this.yVelocityTracker = new c(false, aVar, 1, null);
        this.currentPointerPositionAccumulator = e2.e.INSTANCE.c();
    }

    public final void a(long timeMillis, long position) {
        this.xVelocityTracker.a(timeMillis, Float.intBitsToFloat((int) (position >> 32)));
        this.yVelocityTracker.a(timeMillis, Float.intBitsToFloat((int) (position & 4294967295L)));
    }

    public final long b(long maximumVelocity) {
        if (!(y.h(maximumVelocity) > 0.0f && y.i(maximumVelocity) > 0.0f)) {
            t2.a.b("maximumVelocity should be a positive value. You specified=" + ((Object) y.n(maximumVelocity)));
        }
        return z.a(this.xVelocityTracker.d(y.h(maximumVelocity)), this.yVelocityTracker.d(y.i(maximumVelocity)));
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getCurrentPointerPositionAccumulator() {
        return this.currentPointerPositionAccumulator;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final long getLastMoveEventTimeStamp() {
        return this.lastMoveEventTimeStamp;
    }

    public final void e() {
        this.xVelocityTracker.e();
        this.yVelocityTracker.e();
        this.lastMoveEventTimeStamp = 0L;
    }

    public final void f(long j6) {
        this.currentPointerPositionAccumulator = j6;
    }

    public final void g(long j6) {
        this.lastMoveEventTimeStamp = j6;
    }
}
