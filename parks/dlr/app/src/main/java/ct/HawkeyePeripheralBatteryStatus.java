package ct;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: ct.d, reason: from toString */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lct/d;", StringUtils.EMPTY, StringUtils.EMPTY, "chargePercentage", StringUtils.EMPTY, "isCharging", "<init>", "(IZ)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "I", "a", "Z", "b", "()Z", "hawkeye-headless-agt_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyePeripheralBatteryStatus {
    private final int chargePercentage;
    private final boolean isCharging;

    public HawkeyePeripheralBatteryStatus(int i, boolean z) {
        this.chargePercentage = i;
        this.isCharging = z;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getChargePercentage() {
        return this.chargePercentage;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsCharging() {
        return this.isCharging;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyePeripheralBatteryStatus)) {
            return false;
        }
        HawkeyePeripheralBatteryStatus hawkeyePeripheralBatteryStatus = (HawkeyePeripheralBatteryStatus) other;
        return this.chargePercentage == hawkeyePeripheralBatteryStatus.chargePercentage && this.isCharging == hawkeyePeripheralBatteryStatus.isCharging;
    }

    public int hashCode() {
        return (Integer.hashCode(this.chargePercentage) * 31) + Boolean.hashCode(this.isCharging);
    }

    @NotNull
    public String toString() {
        return "HawkeyePeripheralBatteryStatus(chargePercentage=" + this.chargePercentage + ", isCharging=" + this.isCharging + ")";
    }
}
