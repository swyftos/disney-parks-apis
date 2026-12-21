package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class SingleModel extends PermissionModel {
    private ActionModel action2;
    private GradientModel gradient;

    public SingleModel(String str, String str2, GradientModel gradientModel, String str3, TextModel textModel, IconTextModel iconTextModel, StepByStepSingleModel stepByStepSingleModel, ActionModel actionModel, ActionModel actionModel2, DynamicAnalytics dynamicAnalytics) {
        super(str, str2, str3, textModel, iconTextModel, stepByStepSingleModel, actionModel, dynamicAnalytics);
        this.gradient = gradientModel;
        this.action2 = actionModel2;
    }

    public GradientModel getGradient() {
        return this.gradient;
    }

    public ActionModel getAction2() {
        return this.action2;
    }
}
