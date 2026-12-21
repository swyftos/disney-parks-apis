package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.vo;

import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DestinationInfo {
    private List<ArticleItem> articles;
    private Port port;
    private List<ArticleItem> selectedPortTips;
    private VoyageCalendarDay voyageDay;

    public VoyageCalendarDay getVoyageDay() {
        return this.voyageDay;
    }

    public void setVoyageDay(VoyageCalendarDay voyageDay) {
        this.voyageDay = voyageDay;
    }

    public Port getPort() {
        return this.port;
    }

    public void setPort(Port port) {
        this.port = port;
    }

    public List<ArticleItem> getArticles() {
        return this.articles;
    }

    public void setArticles(List<ArticleItem> articles) {
        this.articles = articles;
    }

    public List<ArticleItem> getSelectedPortTips() {
        return this.selectedPortTips;
    }

    public void setSelectedPortTips(List<ArticleItem> selectedPortTips) {
        this.selectedPortTips = selectedPortTips;
    }
}
