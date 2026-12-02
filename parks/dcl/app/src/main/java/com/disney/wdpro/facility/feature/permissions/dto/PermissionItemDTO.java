package com.disney.wdpro.facility.feature.permissions.dto;

import com.disney.wdpro.facility.feature.permissions.model.IconTextModel;
import com.disney.wdpro.facility.feature.permissions.model.TextModel;
import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
