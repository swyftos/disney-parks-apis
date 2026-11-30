package com.disney.wdpro.park.dashboard.module.dashsecure;

import com.disney.wdpro.facility.dto.MediaDTO;
import com.disney.wdpro.facility.feature.dashsecure.CtaDTO;
import com.disney.wdpro.facility.feature.dashsecure.TextDTO;
import com.disney.wdpro.facility.flex.deserializer.ColorDeserialize;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0013\u0010\u0003\u001a\u0004\b\u0014\u0010\u0007R\u001e\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0016\u0010\u0003\u001a\u0004\b\u0017\u0010\u0007R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\"\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0013\u0010$\u001a\u0004\u0018\u00010\u001f¢\u0006\b\n\u0000\u001a\u0004\b%\u0010!R\u0013\u0010&\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001bR\u0013\u0010(\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0013\u0010,\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b-\u0010+R\u0013\u0010.\u001a\u0004\u0018\u00010)¢\u0006\b\n\u0000\u001a\u0004\b/\u0010+R\u001a\u00100\u001a\u0004\u0018\u0001018\u0006X\u0087\u0004¢\u0006\n\n\u0002\u00104\u001a\u0004\b2\u00103¨\u00065"}, d2 = {"Lcom/disney/wdpro/park/dashboard/module/dashsecure/DashSecureCardModuleDto;", "Ljava/io/Serializable;", "<init>", "()V", "orderingId", "", "getOrderingId", "()Ljava/lang/String;", "minAppVersion", "getMinAppVersion", "maxAppVersion", "getMaxAppVersion", "templateId", "getTemplateId", "accessibility", "getAccessibility", "analyticsListValue", "getAnalyticsListValue", "backgroundColor", "getBackgroundColor$annotations", "getBackgroundColor", "gradientColor", "getGradientColor$annotations", "getGradientColor", "imageTitleUrl", "Lcom/disney/wdpro/facility/dto/MediaDTO;", "getImageTitleUrl", "()Lcom/disney/wdpro/facility/dto/MediaDTO;", "backgroundImage", "getBackgroundImage", "title", "Lcom/disney/wdpro/facility/feature/dashsecure/TextDTO;", "getTitle", "()Lcom/disney/wdpro/facility/feature/dashsecure/TextDTO;", "description", "getDescription", "subtitle", "getSubtitle", "image", "getImage", "primaryCta", "Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;", "getPrimaryCta", "()Lcom/disney/wdpro/facility/feature/dashsecure/CtaDTO;", "secondaryCta", "getSecondaryCta", "moduleCta", "getModuleCta", "darkMode", "", "getDarkMode", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class DashSecureCardModuleDto implements Serializable {
    public static final int $stable = 8;

    @Nullable
    private final String accessibility;

    @Nullable
    private final String analyticsListValue;

    @Nullable
    private final String backgroundColor;

    @Nullable
    private final MediaDTO backgroundImage;

    @JsonProperty("darkMode")
    @Nullable
    private final Boolean darkMode;

    @Nullable
    private final TextDTO description;

    @Nullable
    private final String gradientColor;

    @Nullable
    private final MediaDTO image;

    @Nullable
    private final MediaDTO imageTitleUrl;

    @Nullable
    private final String maxAppVersion;

    @Nullable
    private final String minAppVersion;

    @Nullable
    private final CtaDTO moduleCta;

    @Nullable
    private final String orderingId;

    @Nullable
    private final CtaDTO primaryCta;

    @Nullable
    private final CtaDTO secondaryCta;

    @Nullable
    private final TextDTO subtitle;

    @Nullable
    private final String templateId;

    @Nullable
    private final TextDTO title;

    @ColorDeserialize
    public static /* synthetic */ void getBackgroundColor$annotations() {
    }

    @ColorDeserialize
    public static /* synthetic */ void getGradientColor$annotations() {
    }

    @Nullable
    public final String getAccessibility() {
        return this.accessibility;
    }

    @Nullable
    public final String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    @Nullable
    public final MediaDTO getBackgroundImage() {
        return this.backgroundImage;
    }

    @Nullable
    public final Boolean getDarkMode() {
        return this.darkMode;
    }

    @Nullable
    public final TextDTO getDescription() {
        return this.description;
    }

    @Nullable
    public final String getGradientColor() {
        return this.gradientColor;
    }

    @Nullable
    public final MediaDTO getImage() {
        return this.image;
    }

    @Nullable
    public final MediaDTO getImageTitleUrl() {
        return this.imageTitleUrl;
    }

    @Nullable
    public final String getMaxAppVersion() {
        return this.maxAppVersion;
    }

    @Nullable
    public final String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public final CtaDTO getModuleCta() {
        return this.moduleCta;
    }

    @Nullable
    public final String getOrderingId() {
        return this.orderingId;
    }

    @Nullable
    public final CtaDTO getPrimaryCta() {
        return this.primaryCta;
    }

    @Nullable
    public final CtaDTO getSecondaryCta() {
        return this.secondaryCta;
    }

    @Nullable
    public final TextDTO getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    public final TextDTO getTitle() {
        return this.title;
    }
}
