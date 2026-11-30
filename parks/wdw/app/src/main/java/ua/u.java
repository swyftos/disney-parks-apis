package ua;

import androidx.p000work.OverwritingInputMerger;
import androidx.p000work.j0;
import androidx.p000work.s0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.security.crypto.MasterKey;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b3\b\u0087\b\u0018\u0000 \\2\u00020\u0001:\u0003<>0Bõ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000b\u0012\b\b\u0002\u0010 \u001a\u00020\u0011\u0012\b\b\u0002\u0010!\u001a\u00020\u0011\u0012\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b#\u0010$B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010%\u001a\u00020\u0002¢\u0006\u0004\b#\u0010&B\u0019\b\u0016\u0012\u0006\u0010'\u001a\u00020\u0002\u0012\u0006\u0010(\u001a\u00020\u0000¢\u0006\u0004\b#\u0010)J\u0015\u0010+\u001a\u00020*2\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b+\u0010,J\u0015\u0010-\u001a\u00020*2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b-\u0010,J\u001d\u0010.\u001a\u00020*2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u000b¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0019¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0002H\u0016¢\u0006\u0004\b4\u00105J\u0082\u0002\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0003\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u00112\b\b\u0002\u0010!\u001a\u00020\u00112\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b6\u00107J\u0010\u00108\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b8\u00109J\u001a\u0010:\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0016\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b0\u0010=R\u0016\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b6\u0010=R\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bB\u0010AR\u0016\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bC\u0010DR\u0016\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bE\u0010DR\u0016\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bF\u0010DR\u0016\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u0016\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b2\u0010KR\u0016\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bL\u0010DR\u0016\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bM\u0010DR\u0016\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b+\u0010DR\u0016\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bN\u0010DR\u0016\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b-\u0010QR\"\u0010\u001d\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010J\u001a\u0004\bF\u00109\"\u0004\bR\u0010SR\u001a\u0010\u001e\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\bT\u0010J\u001a\u0004\bB\u00109R\"\u0010\u001f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010D\u001a\u0004\bC\u00101\"\u0004\bN\u0010,R\"\u0010 \u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bV\u0010J\u001a\u0004\bE\u00109\"\u0004\bO\u0010SR\u001a\u0010!\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\bW\u0010J\u001a\u0004\bG\u00109R$\u0010\"\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bX\u0010=\u001a\u0004\bI\u00105\"\u0004\bT\u0010YR\u0011\u0010Z\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bM\u00103R\u0011\u0010[\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bL\u00103¨\u0006]"}, d2 = {"Lua/u;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "id", "Landroidx/work/s0$c;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "workerClassName", "inputMergerClassName", "Landroidx/work/f;", "input", "output", ResidentOffersDataFactory.EMPTY_STRING, "initialDelay", "intervalDuration", "flexDuration", "Landroidx/work/e;", "constraints", ResidentOffersDataFactory.EMPTY_STRING, "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", "backoffDelayDuration", "lastEnqueueTime", "minimumRetentionDuration", "scheduleRequestedAt", ResidentOffersDataFactory.EMPTY_STRING, "expedited", "Landroidx/work/j0;", "outOfQuotaPolicy", "periodCount", "generation", "nextScheduleTimeOverride", "nextScheduleTimeOverrideGeneration", "stopReason", "traceTag", "<init>", "(Ljava/lang/String;Landroidx/work/s0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/f;Landroidx/work/f;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/j0;IIJIILjava/lang/String;)V", "workerClassName_", "(Ljava/lang/String;Ljava/lang/String;)V", "newId", "other", "(Ljava/lang/String;Lua/u;)V", ResidentOffersDataFactory.EMPTY_STRING, "o", "(J)V", "r", "s", "(JJ)V", "c", "()J", "l", "()Z", "toString", "()Ljava/lang/String;", "d", "(Ljava/lang/String;Landroidx/work/s0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/f;Landroidx/work/f;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/j0;IIJIILjava/lang/String;)Lua/u;", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Landroidx/work/s0$c;", "e", "Landroidx/work/f;", "f", "g", "J", "h", "i", "j", "Landroidx/work/e;", "k", "I", "Landroidx/work/a;", "m", "n", "p", "q", "Z", "Landroidx/work/j0;", "setPeriodCount", "(I)V", "t", "u", "v", "w", "x", "(Ljava/lang/String;)V", "isPeriodic", "isBackedOff", "y", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWorkSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkSpec.kt\nandroidx/work/impl/model/WorkSpec\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,463:1\n1549#2:464\n1620#2,3:465\n*S KotlinDebug\n*F\n+ 1 WorkSpec.kt\nandroidx/work/impl/model/WorkSpec\n*L\n402#1:464\n402#1:465,3\n*E\n"})
public final /* data */ class u {

    @JvmField
    @NotNull
    public static final q.a<List<WorkInfoPojo>, List<s0>> A;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String z;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final String id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public s0.c state;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public String workerClassName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public String inputMergerClassName;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public androidx.p000work.f input;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public androidx.p000work.f output;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @JvmField
    public long initialDelay;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @JvmField
    public long intervalDuration;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @JvmField
    public long flexDuration;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public androidx.p000work.e constraints;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @JvmField
    public int runAttemptCount;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public androidx.p000work.a backoffPolicy;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @JvmField
    public long backoffDelayDuration;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @JvmField
    public long lastEnqueueTime;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    @JvmField
    public long minimumRetentionDuration;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @JvmField
    public long scheduleRequestedAt;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    @JvmField
    public boolean expedited;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public j0 outOfQuotaPolicy;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private int periodCount;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final int generation;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private long nextScheduleTimeOverride;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private int nextScheduleTimeOverrideGeneration;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final int stopReason;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    @Nullable
    private String traceTag;

    /* JADX INFO: renamed from: ua.u$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R,\u0010\u001e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001b0\u001a8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lua/u$a;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "()V", ResidentOffersDataFactory.EMPTY_STRING, "isBackedOff", ResidentOffersDataFactory.EMPTY_STRING, "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", ResidentOffersDataFactory.EMPTY_STRING, "backoffDelayDuration", "lastEnqueueTime", "periodCount", "isPeriodic", "initialDelay", "flexDuration", "intervalDuration", "nextScheduleTimeOverride", "a", "(ZILandroidx/work/a;JJIZJJJJ)J", "SCHEDULE_NOT_REQUESTED_YET", "J", ResidentOffersDataFactory.EMPTY_STRING, "TAG", "Ljava/lang/String;", "Lq/a;", ResidentOffersDataFactory.EMPTY_STRING, "Lua/u$c;", "Landroidx/work/s0;", "WORK_INFO_MAPPER", "Lq/a;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final long a(boolean isBackedOff, int runAttemptCount, @NotNull androidx.p000work.a backoffPolicy, long backoffDelayDuration, long lastEnqueueTime, int periodCount, boolean isPeriodic, long initialDelay, long flexDuration, long intervalDuration, long nextScheduleTimeOverride) {
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            if (nextScheduleTimeOverride != Long.MAX_VALUE && isPeriodic) {
                return periodCount == 0 ? nextScheduleTimeOverride : RangesKt.coerceAtLeast(nextScheduleTimeOverride, 900000 + lastEnqueueTime);
            }
            if (isBackedOff) {
                return RangesKt.coerceAtMost(backoffPolicy == androidx.p000work.a.LINEAR ? backoffDelayDuration * ((long) runAttemptCount) : (long) Math.scalb(backoffDelayDuration, runAttemptCount - 1), 18000000L) + lastEnqueueTime;
            }
            if (isPeriodic) {
                long j = periodCount == 0 ? lastEnqueueTime + initialDelay : lastEnqueueTime + intervalDuration;
                return (flexDuration == intervalDuration || periodCount != 0) ? j : j + (intervalDuration - flexDuration);
            }
            if (lastEnqueueTime == -1) {
                return Long.MAX_VALUE;
            }
            return lastEnqueueTime + initialDelay;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: ua.u$b, reason: from toString */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lua/u$b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "id", "Landroidx/work/s0$c;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "<init>", "(Ljava/lang/String;Landroidx/work/s0$c;)V", "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Landroidx/work/s0$c;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class IdAndState {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @JvmField
        @NotNull
        public String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @JvmField
        @NotNull
        public s0.c state;

        public IdAndState(@NotNull String str, @NotNull s0.c cVar) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(cVar, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
            this.id = str;
            this.state = cVar;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdAndState)) {
                return false;
            }
            IdAndState idAndState = (IdAndState) other;
            return Intrinsics.areEqual(this.id, idAndState.id) && this.state == idAndState.state;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.state.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdAndState(id=" + this.id + ", state=" + this.state + ')';
        }
    }

    /* JADX INFO: renamed from: ua.u$c, reason: from toString */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b9\b\u0086\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\u000e\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010-\u001a\u0004\b.\u0010&R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010!R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u00107\u001a\u0004\b9\u0010!R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u0010!R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010(R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u00107\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010LR\"\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u00107\u001a\u0004\bN\u0010!\"\u0004\bO\u0010LR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010A\u001a\u0004\bQ\u0010(\"\u0004\bR\u0010SR\u001a\u0010\u0015\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bT\u0010A\u001a\u0004\bU\u0010(R\u001a\u0010\u0016\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bV\u00107\u001a\u0004\bW\u0010!R\u001a\u0010\u0017\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bX\u0010A\u001a\u0004\bY\u0010(R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b^\u0010[\u001a\u0004\b_\u0010]R\u0011\u0010a\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b6\u0010`R\u0011\u0010b\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b2\u0010`¨\u0006c"}, d2 = {"Lua/u$c;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "id", "Landroidx/work/s0$c;", com.disney.wdpro.analytics.f.KEY_TRACK_STATE, "Landroidx/work/f;", "output", ResidentOffersDataFactory.EMPTY_STRING, "initialDelay", "intervalDuration", "flexDuration", "Landroidx/work/e;", "constraints", ResidentOffersDataFactory.EMPTY_STRING, "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", "backoffDelayDuration", "lastEnqueueTime", "periodCount", "generation", "nextScheduleTimeOverride", "stopReason", ResidentOffersDataFactory.EMPTY_STRING, "tags", "progress", "<init>", "(Ljava/lang/String;Landroidx/work/s0$c;Landroidx/work/f;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V", "Landroidx/work/s0$b;", "b", "()Landroidx/work/s0$b;", "a", "()J", "Landroidx/work/s0;", "e", "()Landroidx/work/s0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Landroidx/work/s0$c;", "getState", "()Landroidx/work/s0$c;", "c", "Landroidx/work/f;", "getOutput", "()Landroidx/work/f;", "d", "J", "getInitialDelay", "getIntervalDuration", "f", "getFlexDuration", "g", "Landroidx/work/e;", "getConstraints", "()Landroidx/work/e;", "h", "I", "getRunAttemptCount", "i", "Landroidx/work/a;", "getBackoffPolicy", "()Landroidx/work/a;", "setBackoffPolicy", "(Landroidx/work/a;)V", "j", "getBackoffDelayDuration", "setBackoffDelayDuration", "(J)V", "k", "getLastEnqueueTime", "setLastEnqueueTime", "l", "getPeriodCount", "setPeriodCount", "(I)V", "m", "getGeneration", "n", "getNextScheduleTimeOverride", "o", "getStopReason", "p", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "q", "getProgress", "()Z", "isPeriodic", "isBackedOff", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final /* data */ class WorkInfoPojo {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        private final String id;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        private final s0.c state;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        private final androidx.p000work.f output;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        private final long initialDelay;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        private final long intervalDuration;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        private final long flexDuration;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        private final androidx.p000work.e constraints;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
        private final int runAttemptCount;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        private androidx.p000work.a backoffPolicy;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
        private long backoffDelayDuration;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
        private long lastEnqueueTime;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
        private int periodCount;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata and from toString */
        private final int generation;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata and from toString */
        private final long nextScheduleTimeOverride;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata and from toString */
        private final int stopReason;

        /* JADX INFO: renamed from: p, reason: from kotlin metadata and from toString */
        @NotNull
        private final List<String> tags;

        /* JADX INFO: renamed from: q, reason: from kotlin metadata and from toString */
        @NotNull
        private final List<androidx.p000work.f> progress;

        public WorkInfoPojo(@NotNull String str, @NotNull s0.c cVar, @NotNull androidx.p000work.f fVar, long j, long j2, long j3, @NotNull androidx.p000work.e eVar, int i, @NotNull androidx.p000work.a aVar, long j4, long j5, int i2, int i3, long j10, int i4, @NotNull List<String> list, @NotNull List<androidx.p000work.f> list2) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(cVar, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
            Intrinsics.checkNotNullParameter(fVar, "output");
            Intrinsics.checkNotNullParameter(eVar, "constraints");
            Intrinsics.checkNotNullParameter(aVar, "backoffPolicy");
            Intrinsics.checkNotNullParameter(list, "tags");
            Intrinsics.checkNotNullParameter(list2, "progress");
            this.id = str;
            this.state = cVar;
            this.output = fVar;
            this.initialDelay = j;
            this.intervalDuration = j2;
            this.flexDuration = j3;
            this.constraints = eVar;
            this.runAttemptCount = i;
            this.backoffPolicy = aVar;
            this.backoffDelayDuration = j4;
            this.lastEnqueueTime = j5;
            this.periodCount = i2;
            this.generation = i3;
            this.nextScheduleTimeOverride = j10;
            this.stopReason = i4;
            this.tags = list;
            this.progress = list2;
        }

        private final long a() {
            if (this.state == s0.c.ENQUEUED) {
                return u.INSTANCE.a(c(), this.runAttemptCount, this.backoffPolicy, this.backoffDelayDuration, this.lastEnqueueTime, this.periodCount, d(), this.initialDelay, this.flexDuration, this.intervalDuration, this.nextScheduleTimeOverride);
            }
            return Long.MAX_VALUE;
        }

        private final s0.b b() {
            long j = this.intervalDuration;
            if (j != 0) {
                return new s0.b(j, this.flexDuration);
            }
            return null;
        }

        public final boolean c() {
            return this.state == s0.c.ENQUEUED && this.runAttemptCount > 0;
        }

        public final boolean d() {
            return this.intervalDuration != 0;
        }

        @NotNull
        public final s0 e() {
            androidx.p000work.f fVar = !this.progress.isEmpty() ? this.progress.get(0) : androidx.p000work.f.c;
            UUID uuidFromString = UUID.fromString(this.id);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(id)");
            return new s0(uuidFromString, this.state, new HashSet(this.tags), this.output, fVar, this.runAttemptCount, this.generation, this.constraints, this.initialDelay, b(), a(), this.stopReason);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WorkInfoPojo)) {
                return false;
            }
            WorkInfoPojo workInfoPojo = (WorkInfoPojo) other;
            return Intrinsics.areEqual(this.id, workInfoPojo.id) && this.state == workInfoPojo.state && Intrinsics.areEqual(this.output, workInfoPojo.output) && this.initialDelay == workInfoPojo.initialDelay && this.intervalDuration == workInfoPojo.intervalDuration && this.flexDuration == workInfoPojo.flexDuration && Intrinsics.areEqual(this.constraints, workInfoPojo.constraints) && this.runAttemptCount == workInfoPojo.runAttemptCount && this.backoffPolicy == workInfoPojo.backoffPolicy && this.backoffDelayDuration == workInfoPojo.backoffDelayDuration && this.lastEnqueueTime == workInfoPojo.lastEnqueueTime && this.periodCount == workInfoPojo.periodCount && this.generation == workInfoPojo.generation && this.nextScheduleTimeOverride == workInfoPojo.nextScheduleTimeOverride && this.stopReason == workInfoPojo.stopReason && Intrinsics.areEqual(this.tags, workInfoPojo.tags) && Intrinsics.areEqual(this.progress, workInfoPojo.progress);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.state.hashCode()) * 31) + this.output.hashCode()) * 31) + Long.hashCode(this.initialDelay)) * 31) + Long.hashCode(this.intervalDuration)) * 31) + Long.hashCode(this.flexDuration)) * 31) + this.constraints.hashCode()) * 31) + Integer.hashCode(this.runAttemptCount)) * 31) + this.backoffPolicy.hashCode()) * 31) + Long.hashCode(this.backoffDelayDuration)) * 31) + Long.hashCode(this.lastEnqueueTime)) * 31) + Integer.hashCode(this.periodCount)) * 31) + Integer.hashCode(this.generation)) * 31) + Long.hashCode(this.nextScheduleTimeOverride)) * 31) + Integer.hashCode(this.stopReason)) * 31) + this.tags.hashCode()) * 31) + this.progress.hashCode();
        }

        @NotNull
        public String toString() {
            return "WorkInfoPojo(id=" + this.id + ", state=" + this.state + ", output=" + this.output + ", initialDelay=" + this.initialDelay + ", intervalDuration=" + this.intervalDuration + ", flexDuration=" + this.flexDuration + ", constraints=" + this.constraints + ", runAttemptCount=" + this.runAttemptCount + ", backoffPolicy=" + this.backoffPolicy + ", backoffDelayDuration=" + this.backoffDelayDuration + ", lastEnqueueTime=" + this.lastEnqueueTime + ", periodCount=" + this.periodCount + ", generation=" + this.generation + ", nextScheduleTimeOverride=" + this.nextScheduleTimeOverride + ", stopReason=" + this.stopReason + ", tags=" + this.tags + ", progress=" + this.progress + ')';
        }
    }

    static {
        String strI = androidx.p000work.a0.i("WorkSpec");
        Intrinsics.checkNotNullExpressionValue(strI, "tagWithPrefix(\"WorkSpec\")");
        z = strI;
        A = new q.a() { // from class: ua.t
            public final Object apply(Object obj) {
                return u.b((List) obj);
            }
        };
    }

    public u(@NotNull String str, @NotNull s0.c cVar, @NotNull String str2, @NotNull String str3, @NotNull androidx.p000work.f fVar, @NotNull androidx.p000work.f fVar2, long j, long j2, long j3, @NotNull androidx.p000work.e eVar, int i, @NotNull androidx.p000work.a aVar, long j4, long j5, long j10, long j11, boolean z2, @NotNull j0 j0Var, int i2, int i3, long j12, int i4, int i5, @Nullable String str4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(cVar, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
        Intrinsics.checkNotNullParameter(str2, "workerClassName");
        Intrinsics.checkNotNullParameter(str3, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(fVar, "input");
        Intrinsics.checkNotNullParameter(fVar2, "output");
        Intrinsics.checkNotNullParameter(eVar, "constraints");
        Intrinsics.checkNotNullParameter(aVar, "backoffPolicy");
        Intrinsics.checkNotNullParameter(j0Var, "outOfQuotaPolicy");
        this.id = str;
        this.state = cVar;
        this.workerClassName = str2;
        this.inputMergerClassName = str3;
        this.input = fVar;
        this.output = fVar2;
        this.initialDelay = j;
        this.intervalDuration = j2;
        this.flexDuration = j3;
        this.constraints = eVar;
        this.runAttemptCount = i;
        this.backoffPolicy = aVar;
        this.backoffDelayDuration = j4;
        this.lastEnqueueTime = j5;
        this.minimumRetentionDuration = j10;
        this.scheduleRequestedAt = j11;
        this.expedited = z2;
        this.outOfQuotaPolicy = j0Var;
        this.periodCount = i2;
        this.generation = i3;
        this.nextScheduleTimeOverride = j12;
        this.nextScheduleTimeOverrideGeneration = i4;
        this.stopReason = i5;
        this.traceTag = str4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List b(List list) {
        if (list == null) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((WorkInfoPojo) it.next()).e());
        }
        return arrayList;
    }

    public static /* synthetic */ u e(u uVar, String str, s0.c cVar, String str2, String str3, androidx.p000work.f fVar, androidx.p000work.f fVar2, long j, long j2, long j3, androidx.p000work.e eVar, int i, androidx.p000work.a aVar, long j4, long j5, long j10, long j11, boolean z2, j0 j0Var, int i2, int i3, long j12, int i4, int i5, String str4, int i10, Object obj) {
        String str5;
        int i11;
        String str6 = (i10 & 1) != 0 ? uVar.id : str;
        s0.c cVar2 = (i10 & 2) != 0 ? uVar.state : cVar;
        String str7 = (i10 & 4) != 0 ? uVar.workerClassName : str2;
        String str8 = (i10 & 8) != 0 ? uVar.inputMergerClassName : str3;
        androidx.p000work.f fVar3 = (i10 & 16) != 0 ? uVar.input : fVar;
        androidx.p000work.f fVar4 = (i10 & 32) != 0 ? uVar.output : fVar2;
        long j13 = (i10 & 64) != 0 ? uVar.initialDelay : j;
        long j14 = (i10 & 128) != 0 ? uVar.intervalDuration : j2;
        long j15 = (i10 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? uVar.flexDuration : j3;
        androidx.p000work.e eVar2 = (i10 & 512) != 0 ? uVar.constraints : eVar;
        int i12 = (i10 & 1024) != 0 ? uVar.runAttemptCount : i;
        String str9 = str6;
        androidx.p000work.a aVar2 = (i10 & RecyclerView.n.FLAG_MOVED) != 0 ? uVar.backoffPolicy : aVar;
        s0.c cVar3 = cVar2;
        long j16 = (i10 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? uVar.backoffDelayDuration : j4;
        long j17 = (i10 & 8192) != 0 ? uVar.lastEnqueueTime : j5;
        long j18 = (i10 & 16384) != 0 ? uVar.minimumRetentionDuration : j10;
        long j19 = (i10 & 32768) != 0 ? uVar.scheduleRequestedAt : j11;
        boolean z3 = (i10 & 65536) != 0 ? uVar.expedited : z2;
        long j20 = j19;
        j0 j0Var2 = (i10 & 131072) != 0 ? uVar.outOfQuotaPolicy : j0Var;
        int i13 = (i10 & 262144) != 0 ? uVar.periodCount : i2;
        j0 j0Var3 = j0Var2;
        int i14 = (i10 & 524288) != 0 ? uVar.generation : i3;
        int i15 = i13;
        long j21 = (i10 & 1048576) != 0 ? uVar.nextScheduleTimeOverride : j12;
        int i16 = (i10 & 2097152) != 0 ? uVar.nextScheduleTimeOverrideGeneration : i4;
        int i17 = (i10 & 4194304) != 0 ? uVar.stopReason : i5;
        if ((i10 & 8388608) != 0) {
            i11 = i16;
            str5 = uVar.traceTag;
        } else {
            str5 = str4;
            i11 = i16;
        }
        return uVar.d(str9, cVar3, str7, str8, fVar3, fVar4, j13, j14, j15, eVar2, i12, aVar2, j16, j17, j18, j20, z3, j0Var3, i15, i14, j21, i11, i17, str5);
    }

    public final long c() {
        return INSTANCE.a(m(), this.runAttemptCount, this.backoffPolicy, this.backoffDelayDuration, this.lastEnqueueTime, this.periodCount, n(), this.initialDelay, this.flexDuration, this.intervalDuration, this.nextScheduleTimeOverride);
    }

    @NotNull
    public final u d(@NotNull String id, @NotNull s0.c state, @NotNull String workerClassName, @NotNull String inputMergerClassName, @NotNull androidx.p000work.f input, @NotNull androidx.p000work.f output, long initialDelay, long intervalDuration, long flexDuration, @NotNull androidx.p000work.e constraints, int runAttemptCount, @NotNull androidx.p000work.a backoffPolicy, long backoffDelayDuration, long lastEnqueueTime, long minimumRetentionDuration, long scheduleRequestedAt, boolean expedited, @NotNull j0 outOfQuotaPolicy, int periodCount, int generation, long nextScheduleTimeOverride, int nextScheduleTimeOverrideGeneration, int stopReason, @Nullable String traceTag) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(state, com.disney.wdpro.analytics.f.KEY_TRACK_STATE);
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new u(id, state, workerClassName, inputMergerClassName, input, output, initialDelay, intervalDuration, flexDuration, constraints, runAttemptCount, backoffPolicy, backoffDelayDuration, lastEnqueueTime, minimumRetentionDuration, scheduleRequestedAt, expedited, outOfQuotaPolicy, periodCount, generation, nextScheduleTimeOverride, nextScheduleTimeOverrideGeneration, stopReason, traceTag);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof u)) {
            return false;
        }
        u uVar = (u) other;
        return Intrinsics.areEqual(this.id, uVar.id) && this.state == uVar.state && Intrinsics.areEqual(this.workerClassName, uVar.workerClassName) && Intrinsics.areEqual(this.inputMergerClassName, uVar.inputMergerClassName) && Intrinsics.areEqual(this.input, uVar.input) && Intrinsics.areEqual(this.output, uVar.output) && this.initialDelay == uVar.initialDelay && this.intervalDuration == uVar.intervalDuration && this.flexDuration == uVar.flexDuration && Intrinsics.areEqual(this.constraints, uVar.constraints) && this.runAttemptCount == uVar.runAttemptCount && this.backoffPolicy == uVar.backoffPolicy && this.backoffDelayDuration == uVar.backoffDelayDuration && this.lastEnqueueTime == uVar.lastEnqueueTime && this.minimumRetentionDuration == uVar.minimumRetentionDuration && this.scheduleRequestedAt == uVar.scheduleRequestedAt && this.expedited == uVar.expedited && this.outOfQuotaPolicy == uVar.outOfQuotaPolicy && this.periodCount == uVar.periodCount && this.generation == uVar.generation && this.nextScheduleTimeOverride == uVar.nextScheduleTimeOverride && this.nextScheduleTimeOverrideGeneration == uVar.nextScheduleTimeOverrideGeneration && this.stopReason == uVar.stopReason && Intrinsics.areEqual(this.traceTag, uVar.traceTag);
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final int getGeneration() {
        return this.generation;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final long getNextScheduleTimeOverride() {
        return this.nextScheduleTimeOverride;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getNextScheduleTimeOverrideGeneration() {
        return this.nextScheduleTimeOverrideGeneration;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.state.hashCode()) * 31) + this.workerClassName.hashCode()) * 31) + this.inputMergerClassName.hashCode()) * 31) + this.input.hashCode()) * 31) + this.output.hashCode()) * 31) + Long.hashCode(this.initialDelay)) * 31) + Long.hashCode(this.intervalDuration)) * 31) + Long.hashCode(this.flexDuration)) * 31) + this.constraints.hashCode()) * 31) + Integer.hashCode(this.runAttemptCount)) * 31) + this.backoffPolicy.hashCode()) * 31) + Long.hashCode(this.backoffDelayDuration)) * 31) + Long.hashCode(this.lastEnqueueTime)) * 31) + Long.hashCode(this.minimumRetentionDuration)) * 31) + Long.hashCode(this.scheduleRequestedAt)) * 31) + Boolean.hashCode(this.expedited)) * 31) + this.outOfQuotaPolicy.hashCode()) * 31) + Integer.hashCode(this.periodCount)) * 31) + Integer.hashCode(this.generation)) * 31) + Long.hashCode(this.nextScheduleTimeOverride)) * 31) + Integer.hashCode(this.nextScheduleTimeOverrideGeneration)) * 31) + Integer.hashCode(this.stopReason)) * 31;
        String str = this.traceTag;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final int getPeriodCount() {
        return this.periodCount;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final int getStopReason() {
        return this.stopReason;
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final String getTraceTag() {
        return this.traceTag;
    }

    public final boolean l() {
        return !Intrinsics.areEqual(androidx.p000work.e.k, this.constraints);
    }

    public final boolean m() {
        return this.state == s0.c.ENQUEUED && this.runAttemptCount > 0;
    }

    public final boolean n() {
        return this.intervalDuration != 0;
    }

    public final void o(long backoffDelayDuration) {
        if (backoffDelayDuration > 18000000) {
            androidx.p000work.a0.e().k(z, "Backoff delay duration exceeds maximum value");
        }
        if (backoffDelayDuration < ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT) {
            androidx.p000work.a0.e().k(z, "Backoff delay duration less than minimum value");
        }
        this.backoffDelayDuration = RangesKt.coerceIn(backoffDelayDuration, ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT, 18000000L);
    }

    public final void p(long j) {
        this.nextScheduleTimeOverride = j;
    }

    public final void q(int i) {
        this.nextScheduleTimeOverrideGeneration = i;
    }

    public final void r(long intervalDuration) {
        if (intervalDuration < 900000) {
            androidx.p000work.a0.e().k(z, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        s(RangesKt.coerceAtLeast(intervalDuration, 900000L), RangesKt.coerceAtLeast(intervalDuration, 900000L));
    }

    public final void s(long intervalDuration, long flexDuration) {
        if (intervalDuration < 900000) {
            androidx.p000work.a0.e().k(z, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        this.intervalDuration = RangesKt.coerceAtLeast(intervalDuration, 900000L);
        if (flexDuration < 300000) {
            androidx.p000work.a0.e().k(z, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (flexDuration > this.intervalDuration) {
            androidx.p000work.a0.e().k(z, "Flex duration greater than interval duration; Changed to " + intervalDuration);
        }
        this.flexDuration = RangesKt.coerceIn(flexDuration, 300000L, this.intervalDuration);
    }

    public final void t(@Nullable String str) {
        this.traceTag = str;
    }

    @NotNull
    public String toString() {
        return "{WorkSpec: " + this.id + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ u(String str, s0.c cVar, String str2, String str3, androidx.p000work.f fVar, androidx.p000work.f fVar2, long j, long j2, long j3, androidx.p000work.e eVar, int i, androidx.p000work.a aVar, long j4, long j5, long j10, long j11, boolean z2, j0 j0Var, int i2, int i3, long j12, int i4, int i5, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        String str5;
        s0.c cVar2 = (i10 & 2) != 0 ? s0.c.ENQUEUED : cVar;
        if ((i10 & 8) != 0) {
            String name = OverwritingInputMerger.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "OverwritingInputMerger::class.java.name");
            str5 = name;
        } else {
            str5 = str3;
        }
        this(str, cVar2, str2, str5, (i10 & 16) != 0 ? androidx.p000work.f.c : fVar, (i10 & 32) != 0 ? androidx.p000work.f.c : fVar2, (i10 & 64) != 0 ? 0L : j, (i10 & 128) != 0 ? 0L : j2, (i10 & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0L : j3, (i10 & 512) != 0 ? androidx.p000work.e.k : eVar, (i10 & 1024) != 0 ? 0 : i, (i10 & RecyclerView.n.FLAG_MOVED) != 0 ? androidx.p000work.a.EXPONENTIAL : aVar, (i10 & RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT) != 0 ? 30000L : j4, (i10 & 8192) != 0 ? -1L : j5, (i10 & 16384) == 0 ? j10 : 0L, (32768 & i10) != 0 ? -1L : j11, (65536 & i10) != 0 ? false : z2, (131072 & i10) != 0 ? j0.RUN_AS_NON_EXPEDITED_WORK_REQUEST : j0Var, (262144 & i10) != 0 ? 0 : i2, (524288 & i10) != 0 ? 0 : i3, (1048576 & i10) != 0 ? Long.MAX_VALUE : j12, (2097152 & i10) != 0 ? 0 : i4, (4194304 & i10) != 0 ? -256 : i5, (i10 & 8388608) != 0 ? null : str4);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(@NotNull String str, @NotNull String str2) {
        this(str, null, str2, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777210, null);
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public u(@NotNull String str, @NotNull u uVar) {
        this(str, uVar.state, uVar.workerClassName, uVar.inputMergerClassName, new androidx.p000work.f(uVar.input), new androidx.p000work.f(uVar.output), uVar.initialDelay, uVar.intervalDuration, uVar.flexDuration, new androidx.p000work.e(uVar.constraints), uVar.runAttemptCount, uVar.backoffPolicy, uVar.backoffDelayDuration, uVar.lastEnqueueTime, uVar.minimumRetentionDuration, uVar.scheduleRequestedAt, uVar.expedited, uVar.outOfQuotaPolicy, uVar.periodCount, 0, uVar.nextScheduleTimeOverride, uVar.nextScheduleTimeOverrideGeneration, uVar.stopReason, uVar.traceTag, 524288, null);
        Intrinsics.checkNotNullParameter(str, "newId");
        Intrinsics.checkNotNullParameter(uVar, "other");
    }
}
