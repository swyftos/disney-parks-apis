package androidx.p000work;

import com.disney.wdpro.analytics.f;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b,\u0018\u0000 E2\u00020\u0001:\u0003!%'B\u0083\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b!\u0010.R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b/\u0010-\u001a\u0004\b%\u0010.R\u0017\u0010\r\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b4\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0017\u0010\u0015\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bA\u0010:\u001a\u0004\bB\u0010<R\u0017\u0010\u0016\u001a\u00020\f8\u0007¢\u0006\f\n\u0004\bC\u00101\u001a\u0004\bD\u0010\u001e¨\u0006F"}, d2 = {"Landroidx/work/s0;", ResidentOffersDataFactory.EMPTY_STRING, "Ljava/util/UUID;", "id", "Landroidx/work/s0$c;", f.KEY_TRACK_STATE, ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "tags", "Landroidx/work/f;", "outputData", "progress", ResidentOffersDataFactory.EMPTY_STRING, "runAttemptCount", "generation", "Landroidx/work/e;", "constraints", ResidentOffersDataFactory.EMPTY_STRING, "initialDelayMillis", "Landroidx/work/s0$b;", "periodicityInfo", "nextScheduleTimeMillis", "stopReason", "<init>", "(Ljava/util/UUID;Landroidx/work/s0$c;Ljava/util/Set;Landroidx/work/f;Landroidx/work/f;IILandroidx/work/e;JLandroidx/work/s0$b;JI)V", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "a", "Ljava/util/UUID;", "getId", "()Ljava/util/UUID;", "b", "Landroidx/work/s0$c;", "c", "()Landroidx/work/s0$c;", "Ljava/util/Set;", "getTags", "()Ljava/util/Set;", "d", "Landroidx/work/f;", "()Landroidx/work/f;", "e", "f", "I", "getRunAttemptCount", "g", "getGeneration", "h", "Landroidx/work/e;", "getConstraints", "()Landroidx/work/e;", "i", "J", "getInitialDelayMillis", "()J", "j", "Landroidx/work/s0$b;", "getPeriodicityInfo", "()Landroidx/work/s0$b;", "k", "getNextScheduleTimeMillis", "l", "getStopReason", "m", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class s0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final UUID id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    private final c state;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    private final Set<String> tags;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    private final f outputData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    private final f progress;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final int runAttemptCount;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final int generation;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    private final e constraints;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata and from toString */
    private final long initialDelayMillis;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata and from toString */
    @Nullable
    private final b periodicityInfo;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata and from toString */
    private final long nextScheduleTimeMillis;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata and from toString */
    private final int stopReason;

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, d2 = {"Landroidx/work/s0$b;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "repeatIntervalMillis", "flexIntervalMillis", "<init>", "(JJ)V", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", "a", "J", "getRepeatIntervalMillis", "()J", "b", "getFlexIntervalMillis", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final long repeatIntervalMillis;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final long flexIntervalMillis;

        public b(long j, long j2) {
            this.repeatIntervalMillis = j;
            this.flexIntervalMillis = j2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (other != null && Intrinsics.areEqual(b.class, other.getClass())) {
                b bVar = (b) other;
                if (bVar.repeatIntervalMillis == this.repeatIntervalMillis && bVar.flexIntervalMillis == this.flexIntervalMillis) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return (Long.hashCode(this.repeatIntervalMillis) * 31) + Long.hashCode(this.flexIntervalMillis);
        }

        @NotNull
        public String toString() {
            return "PeriodicityInfo{repeatIntervalMillis=" + this.repeatIntervalMillis + ", flexIntervalMillis=" + this.flexIntervalMillis + '}';
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Landroidx/work/s0$c;", ResidentOffersDataFactory.EMPTY_STRING, "<init>", "(Ljava/lang/String;I)V", ResidentOffersDataFactory.EMPTY_STRING, "isFinished", "()Z", "ENQUEUED", "RUNNING", "SUCCEEDED", "FAILED", "BLOCKED", "CANCELLED", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum c {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public final boolean isFinished() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    @JvmOverloads
    public s0(@NotNull UUID uuid, @NotNull c cVar, @NotNull Set<String> set, @NotNull f fVar, @NotNull f fVar2, int i, int i2, @NotNull e eVar, long j, @Nullable b bVar, long j2, int i3) {
        Intrinsics.checkNotNullParameter(uuid, "id");
        Intrinsics.checkNotNullParameter(cVar, f.KEY_TRACK_STATE);
        Intrinsics.checkNotNullParameter(set, "tags");
        Intrinsics.checkNotNullParameter(fVar, "outputData");
        Intrinsics.checkNotNullParameter(fVar2, "progress");
        Intrinsics.checkNotNullParameter(eVar, "constraints");
        this.id = uuid;
        this.state = cVar;
        this.tags = set;
        this.outputData = fVar;
        this.progress = fVar2;
        this.runAttemptCount = i;
        this.generation = i2;
        this.constraints = eVar;
        this.initialDelayMillis = j;
        this.periodicityInfo = bVar;
        this.nextScheduleTimeMillis = j2;
        this.stopReason = i3;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final f getOutputData() {
        return this.outputData;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final f getProgress() {
        return this.progress;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final c getState() {
        return this.state;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !Intrinsics.areEqual(s0.class, other.getClass())) {
            return false;
        }
        s0 s0Var = (s0) other;
        if (this.runAttemptCount == s0Var.runAttemptCount && this.generation == s0Var.generation && Intrinsics.areEqual(this.id, s0Var.id) && this.state == s0Var.state && Intrinsics.areEqual(this.outputData, s0Var.outputData) && Intrinsics.areEqual(this.constraints, s0Var.constraints) && this.initialDelayMillis == s0Var.initialDelayMillis && Intrinsics.areEqual(this.periodicityInfo, s0Var.periodicityInfo) && this.nextScheduleTimeMillis == s0Var.nextScheduleTimeMillis && this.stopReason == s0Var.stopReason && Intrinsics.areEqual(this.tags, s0Var.tags)) {
            return Intrinsics.areEqual(this.progress, s0Var.progress);
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.id.hashCode() * 31) + this.state.hashCode()) * 31) + this.outputData.hashCode()) * 31) + this.tags.hashCode()) * 31) + this.progress.hashCode()) * 31) + this.runAttemptCount) * 31) + this.generation) * 31) + this.constraints.hashCode()) * 31) + Long.hashCode(this.initialDelayMillis)) * 31;
        b bVar = this.periodicityInfo;
        return ((((iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31) + Long.hashCode(this.nextScheduleTimeMillis)) * 31) + Integer.hashCode(this.stopReason);
    }

    @NotNull
    public String toString() {
        return "WorkInfo{id='" + this.id + "', state=" + this.state + ", outputData=" + this.outputData + ", tags=" + this.tags + ", progress=" + this.progress + ", runAttemptCount=" + this.runAttemptCount + ", generation=" + this.generation + ", constraints=" + this.constraints + ", initialDelayMillis=" + this.initialDelayMillis + ", periodicityInfo=" + this.periodicityInfo + ", nextScheduleTimeMillis=" + this.nextScheduleTimeMillis + "}, stopReason=" + this.stopReason;
    }
}
