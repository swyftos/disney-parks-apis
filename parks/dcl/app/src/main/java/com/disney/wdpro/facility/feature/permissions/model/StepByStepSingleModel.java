package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class StepByStepSingleModel extends StepByStepModel {
    private GradientModel gradient;

    public StepByStepSingleModel(GradientModel gradientModel, String str, String str2, TextModel textModel, IconTextModel iconTextModel, List<StepModel> list, ActionModel actionModel, DynamicAnalytics dynamicAnalytics) {
        super(str, str2, textModel, iconTextModel, list, actionModel, dynamicAnalytics);
        this.gradient = gradientModel;
    }

    public GradientModel getGradient() {
        return this.gradient;
    }
}
