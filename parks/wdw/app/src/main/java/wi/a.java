package wi;

import com.contentsquare.proto.mobilestacktrace.v1.MobileStacktrace$Crash;
import com.disney.wdpro.ticket_sales_managers.ResidentOffersDataFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, d2 = {"Lwi/a;", ResidentOffersDataFactory.EMPTY_STRING, ResidentOffersDataFactory.EMPTY_STRING, "timestamp", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "data", "<init>", "(JLcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;)V", ResidentOffersDataFactory.EMPTY_STRING, "toString", "()Ljava/lang/String;", ResidentOffersDataFactory.EMPTY_STRING, "hashCode", "()I", "other", ResidentOffersDataFactory.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "()J", "Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "()Lcom/contentsquare/proto/mobilestacktrace/v1/MobileStacktrace$Crash;", "core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long timestamp;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final MobileStacktrace$Crash data;

    public a(long j, MobileStacktrace$Crash mobileStacktrace$Crash) {
        Intrinsics.checkNotNullParameter(mobileStacktrace$Crash, "data");
        this.timestamp = j;
        this.data = mobileStacktrace$Crash;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final MobileStacktrace$Crash getData() {
        return this.data;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof a)) {
            return false;
        }
        a aVar = (a) other;
        return this.timestamp == aVar.timestamp && Intrinsics.areEqual(this.data, aVar.data);
    }

    public int hashCode() {
        return this.data.hashCode() + (Long.hashCode(this.timestamp) * 31);
    }

    @NotNull
    public String toString() {
        return "CrashWrapped(timestamp=" + this.timestamp + ", data=" + this.data + ')';
    }
}
