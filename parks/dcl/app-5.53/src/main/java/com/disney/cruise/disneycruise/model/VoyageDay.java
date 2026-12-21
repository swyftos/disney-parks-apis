package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.utils.AccessibilityUtils;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VoyageDay extends VoyageCalendarDay implements Serializable, RecyclerViewType {
    private transient List<Plan> plans = new ArrayList();
    private transient String portName;
    private Port portObject;
    private transient int viewType;

    public Port getPortObject() {
        return this.portObject;
    }

    public void setPortObject(Port portObject) {
        this.portObject = portObject;
    }

    public String getDateContentDescription() {
        return AccessibilityUtils.getVoyageDayDescription(getDateStr());
    }

    public void addPlan(Plan plan) {
        this.plans.add(plan);
    }

    public List<Plan> getPlans() {
        return this.plans;
    }

    public void setViewType(int viewType) {
        this.viewType = viewType;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return this.viewType;
    }

    public String getItineraryType() {
        if (isEmbarkationDay()) {
            return "Embarkation";
        }
        if (isDebarkationDay()) {
            return "Debarkation";
        }
        if (isPortDay() && getPortObject() != null && getPortObject().isMapAvailable()) {
            return getPortObject().getShortName();
        }
        if (isPortDay()) {
            return "Port Day";
        }
        return "Sea Day";
    }

    public void setPortName(String portName) {
        this.portName = portName;
    }

    public String getPortName() {
        return this.portName;
    }
}
