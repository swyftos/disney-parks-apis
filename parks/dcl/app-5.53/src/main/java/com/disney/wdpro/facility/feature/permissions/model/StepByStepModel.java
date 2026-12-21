package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class StepByStepModel {
    private ActionModel action;
    private IconTextModel description;
    private String image;
    private String permissionType;
    private DynamicAnalytics stateAnalytics;
    private List<StepModel> steps;
    private TextModel title;

    public StepByStepModel(String str, String str2, TextModel textModel, IconTextModel iconTextModel, List<StepModel> list, ActionModel actionModel, DynamicAnalytics dynamicAnalytics) {
        this.permissionType = str;
        this.image = str2;
        this.title = textModel;
        this.description = iconTextModel;
        this.steps = list;
        this.action = actionModel;
        this.stateAnalytics = dynamicAnalytics;
    }

    public String getImage() {
        return this.image;
    }

    public TextModel getTitle() {
        return this.title;
    }

    public IconTextModel getDescription() {
        return this.description;
    }

    public List<StepModel> getSteps() {
        return this.steps;
    }

    public ActionModel getAction() {
        return this.action;
    }

    public DynamicAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }
}
