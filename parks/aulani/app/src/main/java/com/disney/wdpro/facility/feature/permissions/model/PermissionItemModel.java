package com.disney.wdpro.facility.feature.permissions.model;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class PermissionItemModel {
    private ActionModel action;
    private TextModel description;
    private String permissionType;
    private boolean required;

    @Nullable
    private StepByStepSingleModel stepByStep;
    private IconTextModel title;

    public PermissionItemModel(boolean z, String str, IconTextModel iconTextModel, TextModel textModel, @Nullable StepByStepSingleModel stepByStepSingleModel, ActionModel actionModel) {
        this.required = z;
        this.permissionType = str;
        this.title = iconTextModel;
        this.description = textModel;
        this.stepByStep = stepByStepSingleModel;
        this.action = actionModel;
    }

    public String getId() {
        return this.permissionType;
    }

    public boolean getRequired() {
        return this.required;
    }

    public String getPermissionType() {
        return this.permissionType;
    }

    public IconTextModel getTitle() {
        return this.title;
    }

    public TextModel getDescription() {
        return this.description;
    }

    @Nullable
    public StepByStepSingleModel getStepByStep() {
        return this.stepByStep;
    }

    public ActionModel getAction() {
        return this.action;
    }
}
