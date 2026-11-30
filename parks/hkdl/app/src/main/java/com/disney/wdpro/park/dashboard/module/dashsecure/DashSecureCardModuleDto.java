package com.disney.wdpro.park.dashboard.module.dashsecure;

import com.disney.wdpro.facility.dto.MediaDTO;
import com.disney.wdpro.facility.feature.dashsecure.CtaDTO;
import com.disney.wdpro.facility.feature.dashsecure.TextDTO;
import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0007R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\"\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010$\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010&\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010,\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0013\u0010.\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u001a\u00100\u001a\u0004\u0018\u0001018\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;", "Ljava/io/Serializable;", "<init>", "()V", "orderingId", "", "getOrderingId", "()Ljava/lang/String;", "minAppVersion", "getMinAppVersion", "maxAppVersion", "getMaxAppVersion", "templateId", "getTemplateId", "accessibility", "getAccessibility", "analyticsListValue", "getAnalyticsListValue", "backgroundColor", "getBackgroundColor$annotations", "getBackgroundColor", "gradientColor", "getGradientColor$annotations", "getGradientColor", "imageTitleUrl", "Lcom/disney/wdpro/facility/dto/MediaDTO;", "getImageTitleUrl", "()Lcom/disney/wdpro/facility/dto/MediaDTO;", "backgroundImage", "getBackgroundImage", "title", "Lcom/disney/wdpro/facility/feature/dashsecure/TextDTO;", "getTitle", "()Lcom/disney/wdpro/facility/feature/dashsecure/TextDTO;", "description", "getDescription", "subtitle", "getSubtitle", "image", "getImage", "primaryCta", "Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;", "getPrimaryCta", "()Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;", "secondaryCta", "getSecondaryCta", "moduleCta", "getModuleCta", "darkMode", "", "getDarkMode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "park-lib_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final class DashSecureCardModuleDto implements Serializable {
    public static final int $stable = 8;
    private final String accessibility;
    private final String analyticsListValue;
    private final String backgroundColor;
    private final MediaDTO backgroundImage;

    @JsonProperty("darkMode")
    private final Boolean darkMode;
    private final TextDTO description;
    private final String gradientColor;
    private final MediaDTO image;
    private final MediaDTO imageTitleUrl;
    private final String maxAppVersion;
    private final String minAppVersion;
    private final CtaDTO moduleCta;
    private final String orderingId;
    private final CtaDTO primaryCta;
    private final CtaDTO secondaryCta;
    private final TextDTO subtitle;
    private final String templateId;
    private final TextDTO title;

    @ColorDeserialize
    public static /* synthetic */ void getBackgroundColor$annotations() {
    }

    @ColorDeserialize
    public static /* synthetic */ void getGradientColor$annotations() {
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final MediaDTO getBackgroundImage() {
        return this.backgroundImage;
    }

    public final Boolean getDarkMode() {
        return this.darkMode;
    }

    public final TextDTO getDescription() {
        return this.description;
    }

    public final String getGradientColor() {
        return this.gradientColor;
    }

    public final MediaDTO getImage() {
        return this.image;
    }

    public final MediaDTO getImageTitleUrl() {
        return this.imageTitleUrl;
    }

    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    public final CtaDTO getModuleCta() {
        return this.moduleCta;
    }

    public final String getOrderingId() {
        return this.orderingId;
    }

    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    public final CtaDTO getSecondaryCta() {
        return this.secondaryCta;
    }

    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final TextDTO getTitle() {
        return this.title;
    }
}
