package com.go.disney.disneycruise.onboard.content.data.model;

import com.go.disney.disneycruise.data.content.model.Ship;
import com.go.disney.disneycruise.data.content.model.Voyage;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.go.disney.disneycruise.onboard.data.content.model.Article;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import com.google.common.collect.Lists;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ContentTmp {

    @SerializedName(OnBoardMetricsAnalyticsConstants.ARTICLES)
    private Map<String, Article> articles;

    @SerializedName(OnBoardMetricsAnalyticsConstants.HELP_CENTER)
    private List<String> helpCenterTopicList;

    @SerializedName(OnBoardMetricsAnalyticsConstants.PORTS)
    private Map<String, Port> ports;

    @SerializedName(OnBoardMetricsAnalyticsConstants.SHIP)
    private Ship ship;

    @SerializedName(OnBoardMetricsAnalyticsConstants.SHIP_TIPS)
    private List<String> shipTipsTopicList;

    @SerializedName(OnBoardMetricsAnalyticsConstants.VOYAGE)
    private Voyage voyage;

    @SerializedName(OnBoardMetricsAnalyticsConstants.CALENDAR)
    private Map<String, VoyageCalendarDay> voyageDays;

    public Ship getShip() {
        return this.ship;
    }

    public Voyage getVoyage() {
        return this.voyage;
    }

    public List<VoyageCalendarDay> getVoyageDays() {
        Map<String, VoyageCalendarDay> map = this.voyageDays;
        if (map == null) {
            return null;
        }
        return Lists.newArrayList(map.values());
    }

    public List<Port> getPorts() {
        Map<String, Port> map = this.ports;
        if (map == null) {
            return null;
        }
        return Lists.newArrayList(map.values());
    }

    public List<Article> getArticles() {
        Map<String, Article> map = this.articles;
        if (map == null) {
            return null;
        }
        return Lists.newArrayList(map.values());
    }

    public List<String> getHelpCenterTopicList() {
        return this.helpCenterTopicList;
    }

    public List<String> getShipTipsTopicList() {
        return this.shipTipsTopicList;
    }
}
