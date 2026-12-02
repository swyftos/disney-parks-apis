package com.disney.wdpro.facility.feature.permissions.dto;

import com.disney.wdpro.facility.feature.permissions.model.ActionModel;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
public class AndroidDTO {
    private List<ActionModel> actions;
    private List<StepsDTO> steps;

    public List<StepsDTO> getSteps() {
        return this.steps;
    }

    public List<ActionModel> getActions() {
        return this.actions;
    }
}
