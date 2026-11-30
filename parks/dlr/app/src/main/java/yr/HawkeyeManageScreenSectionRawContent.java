package yr;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: yr.f, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0014\u0010\u0004R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0016\u0010\u0004R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0018\u0010\u0004R\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u001a\u0010\u0004R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lyr/f;", StringUtils.EMPTY, StringUtils.EMPTY, "toString", "()Ljava/lang/String;", StringUtils.EMPTY, "hashCode", "()I", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "title", "Ljava/lang/String;", "f", "titleAccessibility", "g", "subtitle", "d", "subtitleAccessibility", "e", "ctaText", "a", "ctaTextAccessibility", "b", "assetId", "getAssetId", "Lyr/z;", "secondaryCta", "Lyr/z;", "c", "()Lyr/z;", "hawkeye-cms_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeManageScreenSectionRawContent {

    @Nullable
    private final String assetId;

    @Nullable
    private final String ctaText;

    @Nullable
    private final String ctaTextAccessibility;

    @Nullable
    private final HawkeyeRawSecondaryCta secondaryCta;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String subtitleAccessibility;

    @Nullable
    private final String title;

    @Nullable
    private final String titleAccessibility;

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getCtaText() {
        return this.ctaText;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getCtaTextAccessibility() {
        return this.ctaTextAccessibility;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeRawSecondaryCta getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getSubtitleAccessibility() {
        return this.subtitleAccessibility;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeManageScreenSectionRawContent)) {
            return false;
        }
        HawkeyeManageScreenSectionRawContent hawkeyeManageScreenSectionRawContent = (HawkeyeManageScreenSectionRawContent) other;
        return Intrinsics.areEqual(this.title, hawkeyeManageScreenSectionRawContent.title) && Intrinsics.areEqual(this.titleAccessibility, hawkeyeManageScreenSectionRawContent.titleAccessibility) && Intrinsics.areEqual(this.subtitle, hawkeyeManageScreenSectionRawContent.subtitle) && Intrinsics.areEqual(this.subtitleAccessibility, hawkeyeManageScreenSectionRawContent.subtitleAccessibility) && Intrinsics.areEqual(this.ctaText, hawkeyeManageScreenSectionRawContent.ctaText) && Intrinsics.areEqual(this.ctaTextAccessibility, hawkeyeManageScreenSectionRawContent.ctaTextAccessibility) && Intrinsics.areEqual(this.assetId, hawkeyeManageScreenSectionRawContent.assetId) && Intrinsics.areEqual(this.secondaryCta, hawkeyeManageScreenSectionRawContent.secondaryCta);
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.titleAccessibility;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subtitleAccessibility;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.ctaText;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.ctaTextAccessibility;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.assetId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        HawkeyeRawSecondaryCta hawkeyeRawSecondaryCta = this.secondaryCta;
        return iHashCode7 + (hawkeyeRawSecondaryCta != null ? hawkeyeRawSecondaryCta.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeManageScreenSectionRawContent(title=" + this.title + ", titleAccessibility=" + this.titleAccessibility + ", subtitle=" + this.subtitle + ", subtitleAccessibility=" + this.subtitleAccessibility + ", ctaText=" + this.ctaText + ", ctaTextAccessibility=" + this.ctaTextAccessibility + ", assetId=" + this.assetId + ", secondaryCta=" + this.secondaryCta + ")";
    }
}
