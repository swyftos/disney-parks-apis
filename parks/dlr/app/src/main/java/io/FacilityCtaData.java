package io;

import com.disney.wdpro.aligator.NavigationEntry;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: io.a, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes35.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0015\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n\u0012\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0018\u001a\u0004\b\u001a\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0018\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001f\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b \u0010\u0011R#\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f8\u0006¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lio/a;", "", "", "icon", "title", "", "titleBold", "subtitle", "subtitleBold", "ctaAnalytics", "", "ctaAnalyticsContext", "Lcom/disney/wdpro/aligator/NavigationEntry;", "deeplink", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZLjava/lang/String;Ljava/util/Map;Lcom/disney/wdpro/aligator/NavigationEntry;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "c", "f", "Z", "g", "()Z", "d", "e", "a", "Ljava/util/Map;", "getCtaAnalyticsContext", "()Ljava/util/Map;", "Lcom/disney/wdpro/aligator/NavigationEntry;", "b", "()Lcom/disney/wdpro/aligator/NavigationEntry;", "facility-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FacilityCtaData {

    @NotNull
    private final String ctaAnalytics;

    @NotNull
    private final Map<String, String> ctaAnalyticsContext;

    @NotNull
    private final NavigationEntry<?> deeplink;

    @NotNull
    private final String icon;

    @NotNull
    private final String subtitle;
    private final boolean subtitleBold;

    @NotNull
    private final String title;
    private final boolean titleBold;

    public FacilityCtaData(@NotNull String str, @NotNull String str2, boolean z, @NotNull String str3, boolean z2, @NotNull String str4, @NotNull Map<String, String> map, @NotNull NavigationEntry<?> navigationEntry) {
        Intrinsics.checkNotNullParameter(str, "icon");
        Intrinsics.checkNotNullParameter(str2, "title");
        Intrinsics.checkNotNullParameter(str3, "subtitle");
        Intrinsics.checkNotNullParameter(str4, "ctaAnalytics");
        Intrinsics.checkNotNullParameter(map, "ctaAnalyticsContext");
        Intrinsics.checkNotNullParameter(navigationEntry, "deeplink");
        this.icon = str;
        this.title = str2;
        this.titleBold = z;
        this.subtitle = str3;
        this.subtitleBold = z2;
        this.ctaAnalytics = str4;
        this.ctaAnalyticsContext = map;
        this.deeplink = navigationEntry;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCtaAnalytics() {
        return this.ctaAnalytics;
    }

    @NotNull
    public final NavigationEntry<?> b() {
        return this.deeplink;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final boolean getSubtitleBold() {
        return this.subtitleBold;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityCtaData)) {
            return false;
        }
        FacilityCtaData facilityCtaData = (FacilityCtaData) other;
        return Intrinsics.areEqual(this.icon, facilityCtaData.icon) && Intrinsics.areEqual(this.title, facilityCtaData.title) && this.titleBold == facilityCtaData.titleBold && Intrinsics.areEqual(this.subtitle, facilityCtaData.subtitle) && this.subtitleBold == facilityCtaData.subtitleBold && Intrinsics.areEqual(this.ctaAnalytics, facilityCtaData.ctaAnalytics) && Intrinsics.areEqual(this.ctaAnalyticsContext, facilityCtaData.ctaAnalyticsContext) && Intrinsics.areEqual(this.deeplink, facilityCtaData.deeplink);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getTitleBold() {
        return this.titleBold;
    }

    public int hashCode() {
        return (((((((((((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + Boolean.hashCode(this.titleBold)) * 31) + this.subtitle.hashCode()) * 31) + Boolean.hashCode(this.subtitleBold)) * 31) + this.ctaAnalytics.hashCode()) * 31) + this.ctaAnalyticsContext.hashCode()) * 31) + this.deeplink.hashCode();
    }

    @NotNull
    public String toString() {
        return "FacilityCtaData(icon=" + this.icon + ", title=" + this.title + ", titleBold=" + this.titleBold + ", subtitle=" + this.subtitle + ", subtitleBold=" + this.subtitleBold + ", ctaAnalytics=" + this.ctaAnalytics + ", ctaAnalyticsContext=" + this.ctaAnalyticsContext + ", deeplink=" + this.deeplink + ")";
    }
}
