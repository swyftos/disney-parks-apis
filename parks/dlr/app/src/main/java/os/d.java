package os;

import ct.HawkeyePeripheralDeviceStatus;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001\u000fJ1\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ9\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000f\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Los/d;", StringUtils.EMPTY, StringUtils.EMPTY, "guestId", "mbpVid", "Lct/f;", "deviceStatus", "Los/d$a;", "updateInformation", StringUtils.EMPTY, "b", "(Ljava/lang/String;Ljava/lang/String;Lct/f;Los/d$a;)V", "failureReason", "c", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lct/f;Los/d$a;)V", "a", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface d {

    /* JADX INFO: renamed from: os.d$a, reason: from toString */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0013B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Los/d$a;", StringUtils.EMPTY, StringUtils.EMPTY, "desiredAssetVersion", "desiredFirmwareVersion", "Los/d$a$a;", "updateType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Los/d$a$a;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "Los/d$a$a;", "c", "()Los/d$a$a;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeOTAUpdateReportingInformation {

        @Nullable
        private final String desiredAssetVersion;

        @Nullable
        private final String desiredFirmwareVersion;

        @NotNull
        private final EnumC0106a updateType;

        /* JADX INFO: renamed from: os.d$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Los/d$a$a;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "FIRMWARE", "ASSET", "FIRMWARE_ASSET", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public enum EnumC0106a {
            FIRMWARE,
            ASSET,
            FIRMWARE_ASSET;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

            @NotNull
            public static EnumEntries<EnumC0106a> getEntries() {
                return $ENTRIES;
            }
        }

        public HawkeyeOTAUpdateReportingInformation(@Nullable String str, @Nullable String str2, @NotNull EnumC0106a enumC0106a) {
            Intrinsics.checkNotNullParameter(enumC0106a, "updateType");
            this.desiredAssetVersion = str;
            this.desiredFirmwareVersion = str2;
            this.updateType = enumC0106a;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDesiredAssetVersion() {
            return this.desiredAssetVersion;
        }

        @Nullable
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDesiredFirmwareVersion() {
            return this.desiredFirmwareVersion;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final EnumC0106a getUpdateType() {
            return this.updateType;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeOTAUpdateReportingInformation)) {
                return false;
            }
            HawkeyeOTAUpdateReportingInformation hawkeyeOTAUpdateReportingInformation = (HawkeyeOTAUpdateReportingInformation) other;
            return Intrinsics.areEqual(this.desiredAssetVersion, hawkeyeOTAUpdateReportingInformation.desiredAssetVersion) && Intrinsics.areEqual(this.desiredFirmwareVersion, hawkeyeOTAUpdateReportingInformation.desiredFirmwareVersion) && this.updateType == hawkeyeOTAUpdateReportingInformation.updateType;
        }

        public int hashCode() {
            String str = this.desiredAssetVersion;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.desiredFirmwareVersion;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.updateType.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeOTAUpdateReportingInformation(desiredAssetVersion=" + this.desiredAssetVersion + ", desiredFirmwareVersion=" + this.desiredFirmwareVersion + ", updateType=" + this.updateType + ")";
        }
    }

    void a(@NotNull String guestId, @NotNull String mbpVid, @Nullable HawkeyePeripheralDeviceStatus deviceStatus, @NotNull HawkeyeOTAUpdateReportingInformation updateInformation);

    void b(@NotNull String guestId, @NotNull String mbpVid, @Nullable HawkeyePeripheralDeviceStatus deviceStatus, @NotNull HawkeyeOTAUpdateReportingInformation updateInformation);

    void c(@NotNull String failureReason, @NotNull String guestId, @NotNull String mbpVid, @Nullable HawkeyePeripheralDeviceStatus deviceStatus, @NotNull HawkeyeOTAUpdateReportingInformation updateInformation);
}
