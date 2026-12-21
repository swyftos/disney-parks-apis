package com.disney.wdpro.facility.feature.permissions.model;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class PermissionItemModel {
    private ActionModel action;
    private TextModel description;
    private String permissionType;
    private boolean required;
    private StepByStepSingleModel stepByStep;
    private IconTextModel title;

    public PermissionItemModel(boolean z, String str, IconTextModel iconTextModel, TextModel textModel, StepByStepSingleModel stepByStepSingleModel, ActionModel actionModel) {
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

    public IconTextModel getTitle() {
        return this.title;
    }

    public TextModel getDescription() {
        return this.description;
    }

    public StepByStepSingleModel getStepByStep() {
        return this.stepByStep;
    }

    public ActionModel getAction() {
        return this.action;
    }
}
