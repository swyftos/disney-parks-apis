package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.fnb.commons.compose.ui.components.location.n, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0014\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0014\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/n;", StringUtils.EMPTY, StringUtils.EMPTY, "title", "subtitle", "mealPeriodName", StringUtils.EMPTY, "withClockIcon", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/o;", "accessibility", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/fnb/commons/compose/ui/components/location/o;)V", "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "c", "b", "Z", "e", "()Z", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/o;", "a", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/o;", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationBannerModel {
    public static final int $stable = 0;

    @NotNull
    private final LocationBannerModelAccessibility accessibility;

    @Nullable
    private final String mealPeriodName;

    @NotNull
    private final String subtitle;

    @NotNull
    private final String title;
    private final boolean withClockIcon;

    public LocationBannerModel() {
        this(null, null, null, false, null, 31, null);
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final LocationBannerModelAccessibility getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getMealPeriodName() {
        return this.mealPeriodName;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getWithClockIcon() {
        return this.withClockIcon;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationBannerModel)) {
            return false;
        }
        LocationBannerModel locationBannerModel = (LocationBannerModel) other;
        return Intrinsics.areEqual(this.title, locationBannerModel.title) && Intrinsics.areEqual(this.subtitle, locationBannerModel.subtitle) && Intrinsics.areEqual(this.mealPeriodName, locationBannerModel.mealPeriodName) && this.withClockIcon == locationBannerModel.withClockIcon && Intrinsics.areEqual(this.accessibility, locationBannerModel.accessibility);
    }

    public int hashCode() {
        int iHashCode = ((this.title.hashCode() * 31) + this.subtitle.hashCode()) * 31;
        String str = this.mealPeriodName;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.withClockIcon)) * 31) + this.accessibility.hashCode();
    }

    @NotNull
    public String toString() {
        return "LocationBannerModel(title=" + this.title + ", subtitle=" + this.subtitle + ", mealPeriodName=" + this.mealPeriodName + ", withClockIcon=" + this.withClockIcon + ", accessibility=" + this.accessibility + ")";
    }

    public LocationBannerModel(@NotNull String str, @NotNull String str2, @Nullable String str3, boolean z, @NotNull LocationBannerModelAccessibility locationBannerModelAccessibility) {
        Intrinsics.checkNotNullParameter(str, "title");
        Intrinsics.checkNotNullParameter(str2, "subtitle");
        Intrinsics.checkNotNullParameter(locationBannerModelAccessibility, "accessibility");
        this.title = str;
        this.subtitle = str2;
        this.mealPeriodName = str3;
        this.withClockIcon = z;
        this.accessibility = locationBannerModelAccessibility;
    }

    public /* synthetic */ LocationBannerModel(String str, String str2, String str3, boolean z, LocationBannerModelAccessibility locationBannerModelAccessibility, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? StringUtils.EMPTY : str, (i & 2) != 0 ? StringUtils.EMPTY : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? true : z, (i & 16) != 0 ? new LocationBannerModelAccessibility(null, null, null, 7, null) : locationBannerModelAccessibility);
    }
}
