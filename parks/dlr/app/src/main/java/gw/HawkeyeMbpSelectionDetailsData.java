package gw;

import com.disney.wdpro.hawkeye.domain.HawkeyeMbpBaseInfoWithPhysicalDevice;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gw.i, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001:\u0001\u001bB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lgw/i;", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "magicBandPlus", "", "guestSwid", "ownerName", "Lgw/i$a;", "analyticsPassThrough", "<init>", "(Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;Ljava/lang/String;Ljava/lang/String;Lgw/i$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "c", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "Ljava/lang/String;", "b", "d", "Lgw/i$a;", "a", "()Lgw/i$a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeMbpSelectionDetailsData {
    public static final int $stable = 8;

    @NotNull
    private final HawkeyeMbpDetailsAnalyticsPassThrough analyticsPassThrough;

    @NotNull
    private final String guestSwid;

    @NotNull
    private final HawkeyeMbpBaseInfoWithPhysicalDevice magicBandPlus;

    @NotNull
    private final String ownerName;

    /* JADX INFO: renamed from: gw.i$a, reason: from toString */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0018\u0010\u000e¨\u0006\u0019"}, d2 = {"Lgw/i$a;", "", "", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeMbpBaseInfoWithPhysicalDevice;", "mbpDevicesInfo", "", "guestCount", "currentGuestPosition", "<init>", "(Ljava/util/List;II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "c", "()Ljava/util/List;", "I", "b", "a", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeMbpDetailsAnalyticsPassThrough {
        public static final int $stable = 8;
        private final int currentGuestPosition;
        private final int guestCount;

        @NotNull
        private final List<HawkeyeMbpBaseInfoWithPhysicalDevice> mbpDevicesInfo;

        public HawkeyeMbpDetailsAnalyticsPassThrough(@NotNull List<HawkeyeMbpBaseInfoWithPhysicalDevice> list, int i, int i2) {
            Intrinsics.checkNotNullParameter(list, "mbpDevicesInfo");
            this.mbpDevicesInfo = list;
            this.guestCount = i;
            this.currentGuestPosition = i2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCurrentGuestPosition() {
            return this.currentGuestPosition;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getGuestCount() {
            return this.guestCount;
        }

        @NotNull
        public final List<HawkeyeMbpBaseInfoWithPhysicalDevice> c() {
            return this.mbpDevicesInfo;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeMbpDetailsAnalyticsPassThrough)) {
                return false;
            }
            HawkeyeMbpDetailsAnalyticsPassThrough hawkeyeMbpDetailsAnalyticsPassThrough = (HawkeyeMbpDetailsAnalyticsPassThrough) other;
            return Intrinsics.areEqual(this.mbpDevicesInfo, hawkeyeMbpDetailsAnalyticsPassThrough.mbpDevicesInfo) && this.guestCount == hawkeyeMbpDetailsAnalyticsPassThrough.guestCount && this.currentGuestPosition == hawkeyeMbpDetailsAnalyticsPassThrough.currentGuestPosition;
        }

        public int hashCode() {
            return (((this.mbpDevicesInfo.hashCode() * 31) + Integer.hashCode(this.guestCount)) * 31) + Integer.hashCode(this.currentGuestPosition);
        }

        @NotNull
        public String toString() {
            return "HawkeyeMbpDetailsAnalyticsPassThrough(mbpDevicesInfo=" + this.mbpDevicesInfo + ", guestCount=" + this.guestCount + ", currentGuestPosition=" + this.currentGuestPosition + ")";
        }
    }

    public HawkeyeMbpSelectionDetailsData(@NotNull HawkeyeMbpBaseInfoWithPhysicalDevice hawkeyeMbpBaseInfoWithPhysicalDevice, @NotNull String str, @NotNull String str2, @NotNull HawkeyeMbpDetailsAnalyticsPassThrough hawkeyeMbpDetailsAnalyticsPassThrough) {
        Intrinsics.checkNotNullParameter(hawkeyeMbpBaseInfoWithPhysicalDevice, "magicBandPlus");
        Intrinsics.checkNotNullParameter(str, "guestSwid");
        Intrinsics.checkNotNullParameter(str2, "ownerName");
        Intrinsics.checkNotNullParameter(hawkeyeMbpDetailsAnalyticsPassThrough, "analyticsPassThrough");
        this.magicBandPlus = hawkeyeMbpBaseInfoWithPhysicalDevice;
        this.guestSwid = str;
        this.ownerName = str2;
        this.analyticsPassThrough = hawkeyeMbpDetailsAnalyticsPassThrough;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeMbpDetailsAnalyticsPassThrough getAnalyticsPassThrough() {
        return this.analyticsPassThrough;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getGuestSwid() {
        return this.guestSwid;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeMbpBaseInfoWithPhysicalDevice getMagicBandPlus() {
        return this.magicBandPlus;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getOwnerName() {
        return this.ownerName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeMbpSelectionDetailsData)) {
            return false;
        }
        HawkeyeMbpSelectionDetailsData hawkeyeMbpSelectionDetailsData = (HawkeyeMbpSelectionDetailsData) other;
        return Intrinsics.areEqual(this.magicBandPlus, hawkeyeMbpSelectionDetailsData.magicBandPlus) && Intrinsics.areEqual(this.guestSwid, hawkeyeMbpSelectionDetailsData.guestSwid) && Intrinsics.areEqual(this.ownerName, hawkeyeMbpSelectionDetailsData.ownerName) && Intrinsics.areEqual(this.analyticsPassThrough, hawkeyeMbpSelectionDetailsData.analyticsPassThrough);
    }

    public int hashCode() {
        return (((((this.magicBandPlus.hashCode() * 31) + this.guestSwid.hashCode()) * 31) + this.ownerName.hashCode()) * 31) + this.analyticsPassThrough.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeMbpSelectionDetailsData(magicBandPlus=" + this.magicBandPlus + ", guestSwid=" + this.guestSwid + ", ownerName=" + this.ownerName + ", analyticsPassThrough=" + this.analyticsPassThrough + ")";
    }
}
