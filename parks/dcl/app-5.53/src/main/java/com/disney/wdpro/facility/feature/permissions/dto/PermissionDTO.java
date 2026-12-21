package com.disney.wdpro.facility.feature.permissions.dto;

import com.disney.wdpro.facility.dto.MediaDTO;
import com.disney.wdpro.facility.feature.permissions.model.IconTextModel;
import com.disney.wdpro.facility.feature.permissions.model.TextModel;
import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PermissionDTO {
    private String action;
    private String action2;
    private String androidStepByStep;
    private IconTextModel description;
    private TextModel dismiss;
    private GradientDTO gradient;
    private String id;
    private MediaDTO media;
    private String permissionType;
    private DynamicAnalytics stateAnalytics;
    private TextModel title;

    public PermissionDTO() {
    }

    public PermissionDTO(String str, String str2, TextModel textModel, MediaDTO mediaDTO, GradientDTO gradientDTO, TextModel textModel2, IconTextModel iconTextModel, String str3, String str4, String str5, DynamicAnalytics dynamicAnalytics) {
        this.id = str;
        this.permissionType = str2;
        this.dismiss = textModel;
        this.media = mediaDTO;
        this.gradient = gradientDTO;
        this.title = textModel2;
        this.description = iconTextModel;
        this.androidStepByStep = str3;
        this.action = str4;
        this.stateAnalytics = dynamicAnalytics;
    }

    public String getId() {
        return this.id;
    }

    public String getPermissionType() {
        return this.permissionType;
    }

    public TextModel getDismiss() {
        return this.dismiss;
    }

    public MediaDTO getMedia() {
        return this.media;
    }

    public GradientDTO getGradient() {
        return this.gradient;
    }

    public TextModel getTitle() {
        return this.title;
    }

    public IconTextModel getDescription() {
        return this.description;
    }

    public String getStepByStep() {
        return this.androidStepByStep;
    }

    public String getAction() {
        return this.action;
    }

    public String getAction2() {
        return this.action2;
    }

    public DynamicAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public PermissionDTO override(OverridesDTO overridesDTO) {
        IconTextModel description = overridesDTO.getDescription();
        return new PermissionDTO(this.id, this.permissionType, this.dismiss, overridesDTO.getMedia(), this.gradient, overridesDTO.getTitle(), new IconTextModel(description.getText(), description.getAccessibility(), description.getDescriptionRichText(), this.description.getIcon(), this.description.getUrl(), this.description.getAnalytics().override(description.getAnalytics())), this.androidStepByStep, this.action, this.action2, this.stateAnalytics.override(overridesDTO.getStateAnalytics()));
    }
}
