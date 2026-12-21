package com.go.disney.disneycruise.onboard.content.data.model;

import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDao;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class FutureCruiseContent {

    @SerializedName(FutureCruiseContentDao.COLUMN_BOOK_PLACEHOLDER)
    private Template bookPlaceholder;

    @SerializedName(FutureCruiseContentDao.COLUMN_DASHBOARD)
    private JsonObject dashboard;
    private Template dashboardTemplate;

    @SerializedName(FutureCruiseContentDao.COLUMN_HOW_DOES_IT_WORK)
    private Template howDoesItWorkDetails;

    @SerializedName(FutureCruiseContentDao.COLUMN_LANDING)
    private Template landing;

    public Template getLanding() {
        return this.landing;
    }

    public Template getHowDoesItWorkDetails() {
        return this.howDoesItWorkDetails;
    }

    public Template getBookPlaceholder() {
        return this.bookPlaceholder;
    }

    public JsonObject getDashboard() {
        return this.dashboard;
    }

    public void setDashboard(JsonObject dashboard) {
        this.dashboard = dashboard;
    }

    public Template getDashboardTemplate() {
        return this.dashboardTemplate;
    }

    public void setDashboardTemplate(Template dashboardTemplate) {
        this.dashboardTemplate = dashboardTemplate;
    }
}
