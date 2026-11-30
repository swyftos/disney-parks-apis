package fu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.u, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lfu/u;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "rawLightSequenceString", "Ljava/lang/String;", "a", "Lfu/v;", "personalizedColorGroup", "Lfu/v;", "getPersonalizedColorGroup", "()Lfu/v;", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MBV3Asset {

    @Nullable
    private final MBV3PersonalizedColorGroup personalizedColorGroup;

    @Nullable
    private final String rawLightSequenceString;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getRawLightSequenceString() {
        return this.rawLightSequenceString;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MBV3Asset)) {
            return false;
        }
        MBV3Asset mBV3Asset = (MBV3Asset) other;
        return Intrinsics.areEqual(this.rawLightSequenceString, mBV3Asset.rawLightSequenceString) && Intrinsics.areEqual(this.personalizedColorGroup, mBV3Asset.personalizedColorGroup);
    }

    public int hashCode() {
        String str = this.rawLightSequenceString;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MBV3PersonalizedColorGroup mBV3PersonalizedColorGroup = this.personalizedColorGroup;
        return iHashCode + (mBV3PersonalizedColorGroup != null ? mBV3PersonalizedColorGroup.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MBV3Asset(rawLightSequenceString=" + this.rawLightSequenceString + ", personalizedColorGroup=" + this.personalizedColorGroup + ")";
    }
}
