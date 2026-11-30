package hp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: hp.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0010\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0010\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Lhp/a;", StringUtils.EMPTY, StringUtils.EMPTY, "headerSection", "restaurantName", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "b", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class AnalyticsImpressionModule {
    public static final int $stable = 0;

    @NotNull
    private final String headerSection;

    @NotNull
    private final String restaurantName;

    public AnalyticsImpressionModule(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(str, "headerSection");
        Intrinsics.checkNotNullParameter(str2, "restaurantName");
        this.headerSection = str;
        this.restaurantName = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getHeaderSection() {
        return this.headerSection;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getRestaurantName() {
        return this.restaurantName;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnalyticsImpressionModule)) {
            return false;
        }
        AnalyticsImpressionModule analyticsImpressionModule = (AnalyticsImpressionModule) other;
        return Intrinsics.areEqual(this.headerSection, analyticsImpressionModule.headerSection) && Intrinsics.areEqual(this.restaurantName, analyticsImpressionModule.restaurantName);
    }

    public int hashCode() {
        return (this.headerSection.hashCode() * 31) + this.restaurantName.hashCode();
    }

    @NotNull
    public String toString() {
        return "AnalyticsImpressionModule(headerSection=" + this.headerSection + ", restaurantName=" + this.restaurantName + ")";
    }
}
