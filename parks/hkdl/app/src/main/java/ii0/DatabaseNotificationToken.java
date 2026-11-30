package ii0;

import com.salesforce.android.smi.network.data.domain.auth.Auth;
import com.salesforce.android.smi.network.data.model.DeviceRegistrationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: ii0.n, reason: from toString */
/* JADX INFO: loaded from: hkdl-dex\classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u001a\u0010\n\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001f\u001a\u0004\b\u001e\u0010 ¨\u0006!"}, d2 = {"Lii0/n;", "", "", "deviceId", "deviceToken", "appVersion", "Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;", "status", Auth.CAPABILITIES_KEY, "", "id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;Ljava/lang/String;J)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "d", "Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;", "f", "()Lcom/salesforce/android/smi/network/data/model/DeviceRegistrationStatus;", "e", "J", "()J", "database_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DatabaseNotificationToken {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String deviceId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String deviceToken;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final String appVersion;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final DeviceRegistrationStatus status;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String capabilitiesVersion;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final long id;

    public DatabaseNotificationToken(String str, String str2, String str3, DeviceRegistrationStatus deviceRegistrationStatus, String str4, long j) {
        Intrinsics.checkNotNullParameter(str, "deviceId");
        Intrinsics.checkNotNullParameter(str2, "deviceToken");
        Intrinsics.checkNotNullParameter(deviceRegistrationStatus, "status");
        Intrinsics.checkNotNullParameter(str4, Auth.CAPABILITIES_KEY);
        this.deviceId = str;
        this.deviceToken = str2;
        this.appVersion = str3;
        this.status = deviceRegistrationStatus;
        this.capabilitiesVersion = str4;
        this.id = j;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAppVersion() {
        return this.appVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCapabilitiesVersion() {
        return this.capabilitiesVersion;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getDeviceToken() {
        return this.deviceToken;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DatabaseNotificationToken)) {
            return false;
        }
        DatabaseNotificationToken databaseNotificationToken = (DatabaseNotificationToken) other;
        return Intrinsics.areEqual(this.deviceId, databaseNotificationToken.deviceId) && Intrinsics.areEqual(this.deviceToken, databaseNotificationToken.deviceToken) && Intrinsics.areEqual(this.appVersion, databaseNotificationToken.appVersion) && this.status == databaseNotificationToken.status && Intrinsics.areEqual(this.capabilitiesVersion, databaseNotificationToken.capabilitiesVersion) && this.id == databaseNotificationToken.id;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final DeviceRegistrationStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((this.deviceId.hashCode() * 31) + this.deviceToken.hashCode()) * 31;
        String str = this.appVersion;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.status.hashCode()) * 31) + this.capabilitiesVersion.hashCode()) * 31) + Long.hashCode(this.id);
    }

    public String toString() {
        return "DatabaseNotificationToken(deviceId=" + this.deviceId + ", deviceToken=" + this.deviceToken + ", appVersion=" + this.appVersion + ", status=" + this.status + ", capabilitiesVersion=" + this.capabilitiesVersion + ", id=" + this.id + ")";
    }

    public /* synthetic */ DatabaseNotificationToken(String str, String str2, String str3, DeviceRegistrationStatus deviceRegistrationStatus, String str4, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? DeviceRegistrationStatus.Unregistered : deviceRegistrationStatus, (i & 16) != 0 ? aj0.f.a.getCapabilitiesVersion() : str4, (i & 32) != 0 ? 1L : j);
    }
}
