package com.disney.wdpro.facility.feature.permissions.dto;

import com.disney.wdpro.facility.feature.permissions.model.IconTextModel;
import com.disney.wdpro.facility.feature.permissions.model.TextModel;
import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PermissionItemDTO {
    private DynamicAnalytics analytics;
    private String androidStepByStep;
    private TextModel description;
    private String osEnabled;
    private String permissionType;
    private boolean required;
    private IconTextModel title;

    public boolean getRequired() {
        return this.required;
    }

    public String getPermissionType() {
        return this.permissionType;
    }

    public String getOsEnabled() {
        return this.osEnabled;
    }

    public IconTextModel getTitle() {
        return this.title;
    }

    public TextModel getDescription() {
        return this.description;
    }

    public String getStepByStep() {
        return this.androidStepByStep;
    }

    public DynamicAnalytics getActionAnalytics() {
        return this.analytics;
    }
}
