package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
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

    public ActionModel getAction() {
        return this.action;
    }

    public IconTextModel getDescription() {
        return this.description;
    }

    public String getImage() {
        return this.image;
    }

    public String getPermissionType() {
        return this.permissionType;
    }

    public DynamicAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }

    public List<StepModel> getSteps() {
        return this.steps;
    }

    public TextModel getTitle() {
        return this.title;
    }
}
