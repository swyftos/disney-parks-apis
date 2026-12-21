package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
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
