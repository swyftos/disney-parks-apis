package gw;

import com.disney.wdpro.ma.support.core.common.TextWithAccessibility;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: gw.k, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0013\u001a\u0004\b\u0016\u0010\u0015R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lgw/k;", "", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "magicBandPlusName", "magicBandVid", "Lgw/a;", "batteryLevelInfo", "<init>", "(Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;Lgw/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "a", "()Lcom/disney/wdpro/ma/support/core/common/TextWithAccessibility;", "getMagicBandVid", "Lgw/a;", "getBatteryLevelInfo", "()Lgw/a;", "hawkeye-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class SelectedMbpBaseInfo {
    public static final int $stable = 8;

    @Nullable
    private final HawkeyeMagicBandPlusBatteryInformation batteryLevelInfo;

    @NotNull
    private final TextWithAccessibility magicBandPlusName;

    @NotNull
    private final TextWithAccessibility magicBandVid;

    public SelectedMbpBaseInfo(@NotNull TextWithAccessibility textWithAccessibility, @NotNull TextWithAccessibility textWithAccessibility2, @Nullable HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation) {
        Intrinsics.checkNotNullParameter(textWithAccessibility, "magicBandPlusName");
        Intrinsics.checkNotNullParameter(textWithAccessibility2, "magicBandVid");
        this.magicBandPlusName = textWithAccessibility;
        this.magicBandVid = textWithAccessibility2;
        this.batteryLevelInfo = hawkeyeMagicBandPlusBatteryInformation;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final TextWithAccessibility getMagicBandPlusName() {
        return this.magicBandPlusName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedMbpBaseInfo)) {
            return false;
        }
        SelectedMbpBaseInfo selectedMbpBaseInfo = (SelectedMbpBaseInfo) other;
        return Intrinsics.areEqual(this.magicBandPlusName, selectedMbpBaseInfo.magicBandPlusName) && Intrinsics.areEqual(this.magicBandVid, selectedMbpBaseInfo.magicBandVid) && Intrinsics.areEqual(this.batteryLevelInfo, selectedMbpBaseInfo.batteryLevelInfo);
    }

    public int hashCode() {
        int iHashCode = ((this.magicBandPlusName.hashCode() * 31) + this.magicBandVid.hashCode()) * 31;
        HawkeyeMagicBandPlusBatteryInformation hawkeyeMagicBandPlusBatteryInformation = this.batteryLevelInfo;
        return iHashCode + (hawkeyeMagicBandPlusBatteryInformation == null ? 0 : hawkeyeMagicBandPlusBatteryInformation.hashCode());
    }

    @NotNull
    public String toString() {
        return "SelectedMbpBaseInfo(magicBandPlusName=" + this.magicBandPlusName + ", magicBandVid=" + this.magicBandVid + ", batteryLevelInfo=" + this.batteryLevelInfo + ")";
    }
}
