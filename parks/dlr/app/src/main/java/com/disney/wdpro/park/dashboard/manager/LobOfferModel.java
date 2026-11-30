package com.disney.wdpro.park.dashboard.manager;

import com.disney.wdpro.support.dashboard.CTA;
import com.disney.wdpro.support.dashboard.ImageDefinition;
import com.disney.wdpro.support.dashboard.Text;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.disney.wdpro.park.dashboard.manager.b, reason: from toString */
/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b \u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b%\u0010$R\u0017\u0010\t\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\f\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\f\u0010'\u001a\u0004\b*\u0010)R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010+\u001a\u0004\b,\u0010\u0015R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010+\u001a\u0004\b-\u0010\u0015R%\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010.\u001a\u0004\b/\u00100¨\u00061"}, d2 = {"Lcom/disney/wdpro/park/dashboard/manager/b;", "", "Lcom/disney/wdpro/support/dashboard/Text;", "moduleName", "title", "subtitle", "Lcom/disney/wdpro/support/dashboard/CTA;", "primaryCta", "secondaryCta", "moduleCta", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "image", "backgroundImage", "", com.disney.wdpro.park.analytics.a.TEMPLATE, "analyticsListValue", "", "impressionTrackingAnalytics", "<init>", "(Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/Text;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/CTA;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Lcom/disney/wdpro/support/dashboard/ImageDefinition;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/support/dashboard/Text;", "f", "()Lcom/disney/wdpro/support/dashboard/Text;", "k", "i", "Lcom/disney/wdpro/support/dashboard/CTA;", "g", "()Lcom/disney/wdpro/support/dashboard/CTA;", "h", "e", "Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "c", "()Lcom/disney/wdpro/support/dashboard/ImageDefinition;", "b", "Ljava/lang/String;", "j", "a", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LobOfferModel {
    public static final int $stable = 8;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final ImageDefinition backgroundImage;

    @NotNull
    private final ImageDefinition image;

    @Nullable
    private final Map<String, String> impressionTrackingAnalytics;

    @NotNull
    private final CTA moduleCta;

    @NotNull
    private final Text moduleName;

    @NotNull
    private final CTA primaryCta;

    @NotNull
    private final CTA secondaryCta;

    @Nullable
    private final Text subtitle;

    @NotNull
    private final String templateType;

    @NotNull
    private final Text title;

    public LobOfferModel(@NotNull Text text, @NotNull Text text2, @Nullable Text text3, @NotNull CTA cta, @NotNull CTA cta2, @NotNull CTA cta3, @NotNull ImageDefinition imageDefinition, @Nullable ImageDefinition imageDefinition2, @NotNull String str, @Nullable String str2, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(text, "moduleName");
        Intrinsics.checkNotNullParameter(text2, "title");
        Intrinsics.checkNotNullParameter(cta, "primaryCta");
        Intrinsics.checkNotNullParameter(cta2, "secondaryCta");
        Intrinsics.checkNotNullParameter(cta3, "moduleCta");
        Intrinsics.checkNotNullParameter(imageDefinition, "image");
        Intrinsics.checkNotNullParameter(str, com.disney.wdpro.park.analytics.a.TEMPLATE);
        this.moduleName = text;
        this.title = text2;
        this.subtitle = text3;
        this.primaryCta = cta;
        this.secondaryCta = cta2;
        this.moduleCta = cta3;
        this.image = imageDefinition;
        this.backgroundImage = imageDefinition2;
        this.templateType = str;
        this.analyticsListValue = str2;
        this.impressionTrackingAnalytics = map;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final ImageDefinition getBackgroundImage() {
        return this.backgroundImage;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final ImageDefinition getImage() {
        return this.image;
    }

    @Nullable
    public final Map<String, String> d() {
        return this.impressionTrackingAnalytics;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final CTA getModuleCta() {
        return this.moduleCta;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LobOfferModel)) {
            return false;
        }
        LobOfferModel lobOfferModel = (LobOfferModel) other;
        return Intrinsics.areEqual(this.moduleName, lobOfferModel.moduleName) && Intrinsics.areEqual(this.title, lobOfferModel.title) && Intrinsics.areEqual(this.subtitle, lobOfferModel.subtitle) && Intrinsics.areEqual(this.primaryCta, lobOfferModel.primaryCta) && Intrinsics.areEqual(this.secondaryCta, lobOfferModel.secondaryCta) && Intrinsics.areEqual(this.moduleCta, lobOfferModel.moduleCta) && Intrinsics.areEqual(this.image, lobOfferModel.image) && Intrinsics.areEqual(this.backgroundImage, lobOfferModel.backgroundImage) && Intrinsics.areEqual(this.templateType, lobOfferModel.templateType) && Intrinsics.areEqual(this.analyticsListValue, lobOfferModel.analyticsListValue) && Intrinsics.areEqual(this.impressionTrackingAnalytics, lobOfferModel.impressionTrackingAnalytics);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final Text getModuleName() {
        return this.moduleName;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final CTA getPrimaryCta() {
        return this.primaryCta;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final CTA getSecondaryCta() {
        return this.secondaryCta;
    }

    public int hashCode() {
        int iHashCode = ((this.moduleName.hashCode() * 31) + this.title.hashCode()) * 31;
        Text text = this.subtitle;
        int iHashCode2 = (((((((((iHashCode + (text == null ? 0 : text.hashCode())) * 31) + this.primaryCta.hashCode()) * 31) + this.secondaryCta.hashCode()) * 31) + this.moduleCta.hashCode()) * 31) + this.image.hashCode()) * 31;
        ImageDefinition imageDefinition = this.backgroundImage;
        int iHashCode3 = (((iHashCode2 + (imageDefinition == null ? 0 : imageDefinition.hashCode())) * 31) + this.templateType.hashCode()) * 31;
        String str = this.analyticsListValue;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.impressionTrackingAnalytics;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    @Nullable
    /* JADX INFO: renamed from: i, reason: from getter */
    public final Text getSubtitle() {
        return this.subtitle;
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getTemplateType() {
        return this.templateType;
    }

    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public final Text getTitle() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return "LobOfferModel(moduleName=" + this.moduleName + ", title=" + this.title + ", subtitle=" + this.subtitle + ", primaryCta=" + this.primaryCta + ", secondaryCta=" + this.secondaryCta + ", moduleCta=" + this.moduleCta + ", image=" + this.image + ", backgroundImage=" + this.backgroundImage + ", templateType=" + this.templateType + ", analyticsListValue=" + this.analyticsListValue + ", impressionTrackingAnalytics=" + this.impressionTrackingAnalytics + ")";
    }
}
