package com.go.disney.disneycruise.onboard.content.data.mapper;

import com.go.disney.disneycruise.onboard.content.data.analytics.ContentMetricsAnalyticsHelper;
import com.go.disney.disneycruise.onboard.content.data.local.FutureCruiseContentDao;
import com.go.disney.disneycruise.onboard.content.data.model.FutureCruiseCta;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentScope;
import com.go.disney.disneycruise.onboard.data.futurecruisecontent.model.Template;
import com.go.disney.disneycruise.widget.adapter.delegate.model.VacationPlanningDashboardBookingStateItem;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.gson.JsonArray;
import javax.inject.Inject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@DclOnBoardContentScope
public class DashboardMapper extends BaseMapper {
    private final ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper;

    @Inject
    public DashboardMapper(ContentMetricsAnalyticsHelper contentMetricsAnalyticsHelper) {
        super(contentMetricsAnalyticsHelper);
        this.contentMetricsAnalyticsHelper = contentMetricsAnalyticsHelper;
    }

    public Template stringToDashboard(String json) {
        if (json == null) {
            return null;
        }
        Template template = new Template();
        template.setName(FutureCruiseContentDao.COLUMN_DASHBOARD);
        template.setCode("00000038");
        template.setTitle(FutureCruiseContentDao.COLUMN_DASHBOARD);
        JsonArray jsonArray = new JsonArray();
        jsonArray.add(json);
        template.setSections(jsonArray);
        return template;
    }

    public VacationPlanningDashboardBookingStateItem arrayToDashboard(JSONArray jsonArray) {
        if (jsonArray == null || jsonArray.length() <= 0) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(jsonArray.getString(0));
            FutureCruiseCta cta = BaseMapper.getCta(jSONObject);
            return new VacationPlanningDashboardBookingStateItem(jSONObject.getString("title"), jSONObject.getString(ProductAction.ACTION_DETAIL), jSONObject.getString("subtitle"), jSONObject.getString("icon"), cta != null ? cta.getLabel() : "");
        } catch (JSONException e) {
            this.contentMetricsAnalyticsHelper.recordHandledException(e);
            return null;
        }
    }
}
