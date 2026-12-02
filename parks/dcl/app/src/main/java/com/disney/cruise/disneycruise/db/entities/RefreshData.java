package com.disney.cruise.disneycruise.db.entities;

import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
