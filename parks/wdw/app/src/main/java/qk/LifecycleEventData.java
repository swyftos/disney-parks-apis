package qk;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: qk.h, reason: from toString */
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\b\u0018\u0000 \u001c2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lqk/h;", C4Constants.LogDomain.DEFAULT, "Lqk/g;", "event", C4Constants.LogDomain.DEFAULT, OneIDTrackerEvent.EVENT_PARAM_TIMESTAMP, "<init>", "(Lqk/g;J)V", C4Constants.LogDomain.DEFAULT, "a", "()Ljava/util/List;", "other", C4Constants.LogDomain.DEFAULT, "equals", "(Ljava/lang/Object;)Z", C4Constants.LogDomain.DEFAULT, "hashCode", "()I", C4Constants.LogDomain.DEFAULT, "toString", "()Ljava/lang/String;", "Lqk/g;", "getEvent", "()Lqk/g;", "b", "J", "getTimestamp", "()J", "c", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final /* data */ class LifecycleEventData {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    private final g event;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final long timestamp;

    /* JADX INFO: renamed from: qk.h$a, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lqk/h$a;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", C4Constants.LogDomain.DEFAULT, "pigeonVar_list", "Lqk/h;", "a", "(Ljava/util/List;)Lqk/h;", "dpep_lifecycle_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final LifecycleEventData a(@NotNull List<? extends Object> pigeonVar_list) {
            Intrinsics.checkNotNullParameter(pigeonVar_list, "pigeonVar_list");
            Object obj = pigeonVar_list.get(0);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.disney.dpep_lifecycle.LifecycleEvent");
            Object obj2 = pigeonVar_list.get(1);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Long");
            return new LifecycleEventData((g) obj, ((Long) obj2).longValue());
        }

        private Companion() {
        }
    }

    public LifecycleEventData(@NotNull g gVar, long j) {
        Intrinsics.checkNotNullParameter(gVar, "event");
        this.event = gVar;
        this.timestamp = j;
    }

    @NotNull
    public final List<Object> a() {
        return CollectionsKt.listOf(new Object[]{this.event, Long.valueOf(this.timestamp)});
    }

    public boolean equals(@Nullable Object other) {
        if (other != null && Intrinsics.areEqual(other.getClass(), LifecycleEventData.class)) {
            if (this == other) {
                return true;
            }
            LifecycleEventData lifecycleEventData = (LifecycleEventData) other;
            e eVar = e.a;
            if (eVar.a(this.event, lifecycleEventData.event) && eVar.a(Long.valueOf(this.timestamp), Long.valueOf(lifecycleEventData.timestamp))) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = LifecycleEventData.class.hashCode() * 31;
        e eVar = e.a;
        return ((iHashCode + eVar.b(this.event)) * 31) + eVar.b(Long.valueOf(this.timestamp));
    }

    @NotNull
    public String toString() {
        return "LifecycleEventData(event=" + this.event + ", timestamp=" + this.timestamp + ")";
    }
}
