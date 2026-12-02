package com.disney.wdpro.facility.feature.permissions.model;

import com.disney.wdpro.facility.model.DynamicAnalytics;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class MultiModel extends FlowModel {
    private ActionModel action;
    private IconTextModel description;
    private GradientModel gradient;
    private String image;
    private List<PermissionItemModel> permissions;
    private DynamicAnalytics stateAnalytics;
    private TextModel title;

    public MultiModel(String str, String str2, GradientModel gradientModel, TextModel textModel, IconTextModel iconTextModel, List<PermissionItemModel> list, ActionModel actionModel, DynamicAnalytics dynamicAnalytics) {
        super(str);
        this.image = str2;
        this.gradient = gradientModel;
        this.title = textModel;
        this.description = iconTextModel;
        this.permissions = list;
        this.action = actionModel;
        this.stateAnalytics = dynamicAnalytics;
    }

    public String getImage() {
        return this.image;
    }

    public GradientModel getGradient() {
        return this.gradient;
    }

    public TextModel getTitle() {
        return this.title;
    }

    public IconTextModel getDescription() {
        return this.description;
    }

    public List<PermissionItemModel> getPermissions() {
        return this.permissions;
    }

    public ActionModel getAction() {
        return this.action;
    }

    public DynamicAnalytics getStateAnalytics() {
        return this.stateAnalytics;
    }
}
