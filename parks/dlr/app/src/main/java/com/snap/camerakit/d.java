package com.snap.camerakit;

import android.location.Location;
import com.snap.camerakit.common.Consumer;
import dk0.k;
import java.io.Closeable;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001:\u0001\u0007J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/snap/camerakit/d;", "Ldk0/k;", "Lcom/snap/camerakit/d$a;", "input", "Ljava/io/Closeable;", "connectInput", "(Lcom/snap/camerakit/d$a;)Ljava/io/Closeable;", "a", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public interface d extends k {

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\bJ%\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H'¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/snap/camerakit/d$a;", "", "Lcom/snap/camerakit/d$a$a;", "trackingRequirements", "Lcom/snap/camerakit/common/Consumer;", "Landroid/location/Location;", "onLocationAvailable", "Ljava/io/Closeable;", "a", "(Lcom/snap/camerakit/d$a$a;Lcom/snap/camerakit/common/Consumer;)Ljava/io/Closeable;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface a {

        /* JADX INFO: renamed from: com.snap.camerakit.d$a$a, reason: collision with other inner class name and from toString */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/snap/camerakit/d$a$a;", "", "", "updateInterval", "Ljava/util/concurrent/TimeUnit;", "updateIntervalTimeUnit", "<init>", "(JLjava/util/concurrent/TimeUnit;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "()J", "b", "Ljava/util/concurrent/TimeUnit;", "()Ljava/util/concurrent/TimeUnit;", "camera-kit-api_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class TrackingRequirements {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            private final long updateInterval;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            private final TimeUnit updateIntervalTimeUnit;

            public TrackingRequirements(long j, TimeUnit timeUnit) {
                this.updateInterval = j;
                this.updateIntervalTimeUnit = timeUnit;
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final long getUpdateInterval() {
                return this.updateInterval;
            }

            /* JADX INFO: renamed from: b, reason: from getter */
            public final TimeUnit getUpdateIntervalTimeUnit() {
                return this.updateIntervalTimeUnit;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!TrackingRequirements.class.equals(other != null ? other.getClass() : null)) {
                    return false;
                }
                TrackingRequirements trackingRequirements = (TrackingRequirements) other;
                return this.updateInterval == trackingRequirements.updateInterval && Objects.equals(this.updateIntervalTimeUnit, trackingRequirements.updateIntervalTimeUnit);
            }

            public int hashCode() {
                return (Long.hashCode(this.updateInterval) * 31) + this.updateIntervalTimeUnit.hashCode();
            }

            public String toString() {
                return "TrackingRequirements(updateInterval=" + this.updateInterval + ", updateIntervalTimeUnit=" + this.updateIntervalTimeUnit + ')';
            }
        }

        Closeable a(TrackingRequirements trackingRequirements, Consumer<Location> onLocationAvailable);
    }

    Closeable connectInput(a input);
}
