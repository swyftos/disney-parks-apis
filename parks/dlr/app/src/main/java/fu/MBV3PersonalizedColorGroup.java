package fu;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: fu.v, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000fR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u000fR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001d\u0010\u000fR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001f\u0010\u000f¨\u0006 "}, d2 = {"Lfu/v;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "red_0", "Ljava/lang/Integer;", "g", "()Ljava/lang/Integer;", "green_0", "d", "blue_0", "a", "red_1", "h", "green_1", "e", "blue_1", "b", "red_2", "i", "green_2", "f", "blue_2", "c", "hawkeye-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MBV3PersonalizedColorGroup {

    @Nullable
    private final Integer blue_0;

    @Nullable
    private final Integer blue_1;

    @Nullable
    private final Integer blue_2;

    @Nullable
    private final Integer green_0;

    @Nullable
    private final Integer green_1;

    @Nullable
    private final Integer green_2;

    @Nullable
    private final Integer red_0;

    @Nullable
    private final Integer red_1;

    @Nullable
    private final Integer red_2;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getBlue_0() {
        return this.blue_0;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final Integer getBlue_1() {
        return this.blue_1;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Integer getBlue_2() {
        return this.blue_2;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Integer getGreen_0() {
        return this.green_0;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final Integer getGreen_1() {
        return this.green_1;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MBV3PersonalizedColorGroup)) {
            return false;
        }
        MBV3PersonalizedColorGroup mBV3PersonalizedColorGroup = (MBV3PersonalizedColorGroup) other;
        return Intrinsics.areEqual(this.red_0, mBV3PersonalizedColorGroup.red_0) && Intrinsics.areEqual(this.green_0, mBV3PersonalizedColorGroup.green_0) && Intrinsics.areEqual(this.blue_0, mBV3PersonalizedColorGroup.blue_0) && Intrinsics.areEqual(this.red_1, mBV3PersonalizedColorGroup.red_1) && Intrinsics.areEqual(this.green_1, mBV3PersonalizedColorGroup.green_1) && Intrinsics.areEqual(this.blue_1, mBV3PersonalizedColorGroup.blue_1) && Intrinsics.areEqual(this.red_2, mBV3PersonalizedColorGroup.red_2) && Intrinsics.areEqual(this.green_2, mBV3PersonalizedColorGroup.green_2) && Intrinsics.areEqual(this.blue_2, mBV3PersonalizedColorGroup.blue_2);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Integer getGreen_2() {
        return this.green_2;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Integer getRed_0() {
        return this.red_0;
    }

    @Nullable
    /* JADX INFO: renamed from: h, reason: from getter */
    public final Integer getRed_1() {
        return this.red_1;
    }

    public int hashCode() {
        Integer num = this.red_0;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.green_0;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.blue_0;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.red_1;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.green_1;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.blue_1;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.red_2;
        int iHashCode7 = (iHashCode6 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.green_2;
        int iHashCode8 = (iHashCode7 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.blue_2;
        return iHashCode8 + (num9 != null ? num9.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Integer getRed_2() {
        return this.red_2;
    }

    @NotNull
    public String toString() {
        return "MBV3PersonalizedColorGroup(red_0=" + this.red_0 + ", green_0=" + this.green_0 + ", blue_0=" + this.blue_0 + ", red_1=" + this.red_1 + ", green_1=" + this.green_1 + ", blue_1=" + this.blue_1 + ", red_2=" + this.red_2 + ", green_2=" + this.green_2 + ", blue_2=" + this.blue_2 + ")";
    }
}
