package com.disney.wdpro.facility.dto;

import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SignInDTO {
    private String analyticsListValue;
    private List<DscribeDeeplinkDTOV2> ctas;
    private DscribeMediaDTO media;
    private String minAppVersion;
    private String moduleId;
    private String templateId;
    private DscribeTitleDTO title;

    @Nullable
    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    @Nullable
    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    @Nullable
    public String getTemplateId() {
        return this.templateId;
    }

    @Nullable
    public String getModuleId() {
        return this.moduleId;
    }

    @Nullable
    public DscribeMediaDTO getMedia() {
        return this.media;
    }

    @Nullable
    public List<DscribeDeeplinkDTOV2> getCtas() {
        return this.ctas;
    }

    @Nullable
    public DscribeTitleDTO getTitle() {
        return this.title;
    }
}
