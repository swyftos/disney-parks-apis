package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class OnBoardingModuleDTO {
    private String analyticsListValue;
    private ContextDTO context;
    private String id;
    private String minAppVersion;
    private List<ModuleContentDTO> module_content;
    private String templateId;

    public String getAnalyticsListValue() {
        return this.analyticsListValue;
    }

    public ContextDTO getContext() {
        return this.context;
    }

    public String getId() {
        return this.id;
    }

    public String getMinAppVersion() {
        return this.minAppVersion;
    }

    public List<ModuleContentDTO> getModule_content() {
        return this.module_content;
    }

    public String getTemplateId() {
        return this.templateId;
    }
}
