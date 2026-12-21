package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class HalfModel extends PermissionModel {
    private TextModel close;

    public HalfModel(String str, String str2, TextModel textModel, String str3, TextModel textModel2, IconTextModel iconTextModel, StepByStepHalfModel stepByStepHalfModel, ActionModel actionModel, DynamicAnalytics dynamicAnalytics) {
        super(str, str2, str3, textModel2, iconTextModel, stepByStepHalfModel, actionModel, dynamicAnalytics);
        this.close = textModel;
    }

    public TextModel getClose() {
        return this.close;
    }
}
