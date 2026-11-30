package com.disney.wdpro.ma.orion.domain.repositories.tipboard.wait_time;

import com.disney.wdpro.facility.model.WaitTimeInfo;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u000bJ3\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH&¢\u0006\u0002\u0010\n¨\u0006\fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider;", "", "getWaitTimes", "", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider$OrionWaitTimeInfo;", "facilityIds", "", "partySize", "", "(Ljava/util/List;Ljava/lang/Integer;)Ljava/util/Map;", "OrionWaitTimeInfo", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface OrionWaitTimeProvider {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider$OrionWaitTimeInfo;", "", "status", "Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "waitTime", "", "<init>", "(Lcom/disney/wdpro/facility/model/WaitTimeInfo;Ljava/lang/Integer;)V", "getStatus", "()Lcom/disney/wdpro/facility/model/WaitTimeInfo;", "getWaitTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/disney/wdpro/facility/model/WaitTimeInfo;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/wait_time/OrionWaitTimeProvider$OrionWaitTimeInfo;", "equals", "", "other", "hashCode", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class OrionWaitTimeInfo {

        @NotNull
        private final WaitTimeInfo status;

        @Nullable
        private final Integer waitTime;

        public OrionWaitTimeInfo(@NotNull WaitTimeInfo waitTimeInfo, @Nullable Integer num) {
            Intrinsics.checkNotNullParameter(waitTimeInfo, "status");
            this.status = waitTimeInfo;
            this.waitTime = num;
        }

        public static /* synthetic */ OrionWaitTimeInfo copy$default(OrionWaitTimeInfo orionWaitTimeInfo, WaitTimeInfo waitTimeInfo, Integer num, int i, Object obj) {
            if ((i & 1) != 0) {
                waitTimeInfo = orionWaitTimeInfo.status;
            }
            if ((i & 2) != 0) {
                num = orionWaitTimeInfo.waitTime;
            }
            return orionWaitTimeInfo.copy(waitTimeInfo, num);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final WaitTimeInfo getStatus() {
            return this.status;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Integer getWaitTime() {
            return this.waitTime;
        }

        @NotNull
        public final OrionWaitTimeInfo copy(@NotNull WaitTimeInfo status, @Nullable Integer waitTime) {
            Intrinsics.checkNotNullParameter(status, "status");
            return new OrionWaitTimeInfo(status, waitTime);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OrionWaitTimeInfo)) {
                return false;
            }
            OrionWaitTimeInfo orionWaitTimeInfo = (OrionWaitTimeInfo) other;
            return Intrinsics.areEqual(this.status, orionWaitTimeInfo.status) && Intrinsics.areEqual(this.waitTime, orionWaitTimeInfo.waitTime);
        }

        @NotNull
        public final WaitTimeInfo getStatus() {
            return this.status;
        }

        @Nullable
        public final Integer getWaitTime() {
            return this.waitTime;
        }

        public int hashCode() {
            int iHashCode = this.status.hashCode() * 31;
            Integer num = this.waitTime;
            return iHashCode + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public String toString() {
            return "OrionWaitTimeInfo(status=" + this.status + ", waitTime=" + this.waitTime + ")";
        }
    }

    static /* synthetic */ Map getWaitTimes$default(OrionWaitTimeProvider orionWaitTimeProvider, List list, Integer num, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWaitTimes");
        }
        if ((i & 2) != 0) {
            num = null;
        }
        return orionWaitTimeProvider.getWaitTimes(list, num);
    }

    @NotNull
    Map<String, OrionWaitTimeInfo> getWaitTimes(@NotNull List<String> facilityIds, @Nullable Integer partySize);
}
