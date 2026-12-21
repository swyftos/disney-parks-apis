package com.disney.cruise.disneycruise.db.entities;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class RefreshData implements Serializable {
    private int id = 1;
    private Boolean refreshDashboard;
    private Boolean refreshLanding;

    public Boolean getRefreshLanding() {
        return this.refreshLanding;
    }

    public void setRefreshLanding(Boolean refreshLanding) {
        this.refreshLanding = refreshLanding;
    }

    public Boolean getRefreshDashboard() {
        return this.refreshDashboard;
    }

    public void setRefreshDashboard(Boolean refreshDashboard) {
        this.refreshDashboard = refreshDashboard;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }
}
