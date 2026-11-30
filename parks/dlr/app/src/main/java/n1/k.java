package n1;

import androidx.compose.ui.graphics.j0;
import apptentive.com.android.feedback.Apptentive;
import j2.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.time.TimeMark;
import kotlin.time.TimeSource;
import l2.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import x2.h;
import x2.v0;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001BM\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0017\u001a\u00020\u0016*\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0016*\u00020\u0012H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\n2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\f\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b:\u00108R+\u0010B\u001a\u00020;2\u0006\u0010<\u001a\u00020;8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\u0018\u0010E\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010DR\u0016\u0010F\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u00106R\u0016\u0010H\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010GR\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010IR(\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\u0010J\u001a\u0004\u0018\u00010\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b@\u0010&\u001a\u0004\bK\u0010(R\u001a\u0010M\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010.\u001a\u0004\b5\u00100¨\u0006N"}, d2 = {"Lib/k;", "Ll2/d;", "start", "end", "Lx2/h;", "contentScale", "Lkotlin/time/Duration;", "duration", "Lkotlin/time/TimeSource;", "timeSource", "", "fadeStart", "preferExactIntrinsicSize", "<init>", "(Ll2/d;Ll2/d;Lx2/h;JLkotlin/time/TimeSource;ZZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lh2/k;", "o", "(Ll2/d;Ll2/d;)J", "Lj2/f;", "painter", "", "alpha", "", "p", "(Lj2/f;Ll2/d;F)V", "srcSize", "dstSize", "n", "(JJ)J", "m", "(Lj2/f;)V", "a", "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/j0;)Z", "g", "Ll2/d;", "getEnd", "()Ll2/d;", "h", "Lx2/h;", "getContentScale", "()Lx2/h;", "i", "J", "getDuration-UwyO8pc", "()J", "j", "Lkotlin/time/TimeSource;", "getTimeSource", "()Lkotlin/time/TimeSource;", "k", "Z", "getFadeStart", "()Z", "l", "getPreferExactIntrinsicSize", "", "<set-?>", "Ln1/z1;", "q", "()I", "r", "(I)V", "invalidateTick", "Lkotlin/time/TimeMark;", "Lkotlin/time/TimeMark;", "startTime", "isDone", "F", "maxAlpha", "Landroidx/compose/ui/graphics/j0;", "value", "getStart", "s", "intrinsicSize", "coil-compose-core_release"}, k = 1, mv = {2, 2, Apptentive.PUSH_PROVIDER_APPTENTIVE}, xi = 48)
@SourceDebugExtension({"SMAP\nCrossfadePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CrossfadePainter.kt\ncoil3/compose/CrossfadePainter\n+ 2 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 5 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 8 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,141:1\n78#2:142\n107#2,2:143\n1#3:145\n148#4:146\n148#4:147\n33#4:154\n153#4:158\n153#4:173\n153#4:174\n57#5:148\n61#5:151\n57#5:159\n61#5:162\n60#6:149\n70#6:152\n53#6,3:155\n60#6:160\n70#6:163\n22#7:150\n22#7:153\n22#7:161\n22#7:164\n108#8:165\n68#8,7:166\n*S KotlinDebug\n*F\n+ 1 CrossfadePainter.kt\ncoil3/compose/CrossfadePainter\n*L\n50#1:142\n50#1:143,2\n100#1:146\n101#1:147\n103#1:154\n122#1:158\n136#1:173\n137#1:174\n104#1:148\n105#1:151\n126#1:159\n127#1:162\n104#1:149\n105#1:152\n103#1:155,3\n126#1:160\n127#1:163\n104#1:150\n105#1:153\n126#1:161\n127#1:164\n125#1:165\n125#1:166,7\n*E\n"})
public final class k extends d {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private final d end;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final h contentScale;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final long duration;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final TimeSource timeSource;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final boolean fadeStart;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final boolean preferExactIntrinsicSize;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final z1 invalidateTick;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private TimeMark startTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private boolean isDone;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private float maxAlpha;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @Nullable
    private j0 colorFilter;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    private d start;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final long intrinsicSize;

    public /* synthetic */ k(d dVar, d dVar2, h hVar, long j, TimeSource timeSource, boolean z, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(dVar, dVar2, hVar, j, timeSource, z, z2);
    }

    private final long n(long srcSize, long dstSize) {
        return (srcSize == 9205357640488583168L || h2.k.m(srcSize) || dstSize == 9205357640488583168L || h2.k.m(dstSize)) ? dstSize : v0.a(srcSize, this.contentScale.a(srcSize, dstSize));
    }

    private final long o(d start, d end) {
        long jK = start != null ? start.k() : h2.k.b.b();
        long jK2 = end != null ? end.k() : h2.k.b.b();
        boolean z = jK != 9205357640488583168L;
        boolean z2 = jK2 != 9205357640488583168L;
        if (z && z2) {
            float fMax = Math.max(Float.intBitsToFloat((int) (jK >> 32)), Float.intBitsToFloat((int) (jK2 >> 32)));
            return h2.k.d((((long) Float.floatToRawIntBits(Math.max(Float.intBitsToFloat((int) (jK & 4294967295L)), Float.intBitsToFloat((int) (jK2 & 4294967295L))))) & 4294967295L) | (((long) Float.floatToRawIntBits(fMax)) << 32));
        }
        if (this.preferExactIntrinsicSize) {
            if (z) {
                return jK;
            }
            if (z2) {
                return jK2;
            }
        }
        return h2.k.b.a();
    }

    private final void p(f fVar, d dVar, float f) {
        if (dVar == null || f <= 0.0f) {
            return;
        }
        long jB = fVar.b();
        long jN = n(dVar.k(), jB);
        if (jB == 9205357640488583168L || h2.k.m(jB)) {
            dVar.j(fVar, jN, f, this.colorFilter);
            return;
        }
        float f2 = 2;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (jB >> 32)) - Float.intBitsToFloat((int) (jN >> 32))) / f2;
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (jB & 4294967295L)) - Float.intBitsToFloat((int) (jN & 4294967295L))) / f2;
        fVar.D0().h().j(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat, fIntBitsToFloat2);
        try {
            dVar.j(fVar, jN, f, this.colorFilter);
        } finally {
            float f3 = -fIntBitsToFloat;
            float f4 = -fIntBitsToFloat2;
            fVar.D0().h().j(f3, f4, f3, f4);
        }
    }

    private final int q() {
        return this.invalidateTick.c();
    }

    private final void r(int i) {
        this.invalidateTick.f(i);
    }

    protected boolean a(float alpha) {
        this.maxAlpha = alpha;
        return true;
    }

    protected boolean b(@Nullable j0 colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public long getIntrinsicSize() {
        return this.intrinsicSize;
    }

    protected void m(@NotNull f fVar) {
        if (this.isDone) {
            p(fVar, this.end, this.maxAlpha);
            return;
        }
        TimeMark timeMarkMarkNow = this.startTime;
        if (timeMarkMarkNow == null) {
            timeMarkMarkNow = this.timeSource.markNow();
            this.startTime = timeMarkMarkNow;
        }
        float f = Duration.getInWholeMilliseconds-impl(timeMarkMarkNow.elapsedNow-UwyO8pc()) / Duration.getInWholeMilliseconds-impl(this.duration);
        float fCoerceIn = RangesKt.coerceIn(f, 0.0f, 1.0f);
        float f2 = this.maxAlpha;
        float f3 = fCoerceIn * f2;
        if (this.fadeStart) {
            f2 -= f3;
        }
        this.isDone = f >= 1.0f;
        p(fVar, this.start, f2);
        p(fVar, this.end, f3);
        if (this.isDone) {
            this.start = null;
        } else {
            r(q() + 1);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ k(d dVar, d dVar2, h hVar, long j, TimeSource timeSource, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        long duration;
        h hVarE = (i & 4) != 0 ? h.a.e() : hVar;
        if ((i & 8) != 0) {
            Duration.Companion companion = Duration.Companion;
            duration = DurationKt.toDuration(200, DurationUnit.MILLISECONDS);
        } else {
            duration = j;
        }
        this(dVar, dVar2, hVarE, duration, (i & 16) != 0 ? TimeSource.Monotonic.INSTANCE : timeSource, (i & 32) != 0 ? true : z, (i & 64) != 0 ? false : z2, null);
    }

    private k(d dVar, d dVar2, h hVar, long j, TimeSource timeSource, boolean z, boolean z2) {
        this.end = dVar2;
        this.contentScale = hVar;
        this.duration = j;
        this.timeSource = timeSource;
        this.fadeStart = z;
        this.preferExactIntrinsicSize = z2;
        this.invalidateTick = e4.a(0);
        this.maxAlpha = 1.0f;
        this.start = dVar;
        this.intrinsicSize = o(dVar, dVar2);
    }
}
