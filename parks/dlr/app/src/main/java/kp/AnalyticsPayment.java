package kp;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: kp.c, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0016\u0013B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lkp/c;", StringUtils.EMPTY, "Lkp/c$b;", "type", "Lkp/c$a;", "status", "<init>", "(Lkp/c$b;Lkp/c$a;)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Lkp/c$b;", "b", "()Lkp/c$b;", "Lkp/c$a;", "a", "()Lkp/c$a;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnalyticsPayment {
    public static final int $stable = 0;

    @NotNull
    private final a status;

    @NotNull
    private final b type;

    /* JADX INFO: renamed from: kp.c$a */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lkp/c$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "New", "Stored", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum a {
        New,
        Stored;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: kp.c$b */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lkp/c$b;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "GC", "RC", "DISNEY_VISA", "VIS", "MAS", "AMX", "DNN", "DIN", "JCB", "CUP", "MAE", "CB", "KTTW", "KTTMCARD", "APPLE_PAY", "DINE_PLAN", "DVIC", "Unknown", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        GC,
        RC,
        DISNEY_VISA,
        VIS,
        MAS,
        AMX,
        DNN,
        DIN,
        JCB,
        CUP,
        MAE,
        CB,
        KTTW,
        KTTMCARD,
        APPLE_PAY,
        DINE_PLAN,
        DVIC,
        Unknown;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    public AnalyticsPayment(@NotNull b bVar, @NotNull a aVar) {
        Intrinsics.checkNotNullParameter(bVar, "type");
        Intrinsics.checkNotNullParameter(aVar, "status");
        this.type = bVar;
        this.status = aVar;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getType() {
        return this.type;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsPayment)) {
            return false;
        }
        AnalyticsPayment analyticsPayment = (AnalyticsPayment) other;
        return this.type == analyticsPayment.type && this.status == analyticsPayment.status;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "AnalyticsPayment(type=" + this.type + ", status=" + this.status + ")";
    }
}
