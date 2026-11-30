package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class SingleModel extends PermissionModel {
    private GradientModel gradient;

    public SingleModel(String str, String str2, GradientModel gradientModel, String str3, TextModel textModel, IconTextModel iconTextModel, @Nullable StepByStepSingleModel stepByStepSingleModel, ActionModel actionModel, DynamicAnalytics dynamicAnalytics) {
        super(str, str2, str3, textModel, iconTextModel, stepByStepSingleModel, actionModel, dynamicAnalytics);
        this.gradient = gradientModel;
    }

    public GradientModel getGradient() {
        return this.gradient;
    }
}
