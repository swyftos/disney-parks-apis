package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.adapter;

import android.content.Context;
import com.disney.wdpro.R;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.articles.ui.adapter.ArticleSectionDelegate;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.OnCruiseItineraryInteractionListener;
import com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui.vo.DestinationInfo;
import com.go.disney.disneycruise.onboard.content.widget.adapter.ImageHeaderViewDelegate;
import com.go.disney.disneycruise.onboard.content.widget.vo.ImageHeaderItem;
import com.go.disney.disneycruise.onboard.data.content.model.Port;
import com.go.disney.disneycruise.onboard.data.content.model.VoyageCalendarDay;
import com.go.disney.disneycruise.onboard.util.ShipImageUtils;
import com.go.disney.disneycruise.util.ResourceUtils;
import com.go.disney.disneycruise.util.StringUtils;
import com.go.disney.disneycruise.vo.TextSection;
import com.go.disney.disneycruise.widget.OnHyperlinkClickListener;
import com.go.disney.disneycruise.widget.adapter.DividerDelegate;
import com.go.disney.disneycruise.widget.adapter.MultiViewTypeAdapter;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DestinationInfoAdapter extends MultiViewTypeAdapter {
    private DestinationInfoCtaDelegate destinationInfoCtaDelegate = new DestinationInfoCtaDelegate();

    public DestinationInfoAdapter(ShipImageUtils shipImageUtils, OnHyperlinkClickListener listener, Context context) {
        putDelegate(0, new ImageHeaderViewDelegate(shipImageUtils));
        putDelegate(1, new DestinationInfoPortTimesDelegate());
        putDelegate(2, this.destinationInfoCtaDelegate);
        putDelegate(3, new DestinationInfoForecastDelegate());
        putDelegate(4, new ArticleSectionDelegate(ResourceUtils.getColorFromThemeAttribute(context, R.attr.backgroundColor), listener));
        putDelegate(5, new DividerDelegate());
    }

    public void setCruiseItinerary(DestinationInfo destinationInfo) {
        List<ArticleItem> articles = destinationInfo.getArticles();
        VoyageCalendarDay voyageDay = destinationInfo.getVoyageDay();
        Port port = destinationInfo.getPort();
        ImageHeaderItem imageHeaderItem = new ImageHeaderItem();
        imageHeaderItem.setImageUrl(port.getHeroImageUrl());
        imageHeaderItem.setTitle(port.getName());
        imageHeaderItem.setIconVisible(true);
        clearItemList();
        addItem(0, imageHeaderItem);
        if (!voyageDay.isSeaDay()) {
            addItem(5, DividerDelegate.Type.FULL);
            addItem(1, voyageDay);
        }
        addItem(2, destinationInfo);
        addItem(3, voyageDay.getWeather());
        if (CollectionsUtils.isNullOrEmpty(articles)) {
            return;
        }
        for (ArticleItem articleItem : articles) {
            addItem(4, new TextSection(articleItem.getTitle(), TextSection.Type.TITLE));
            addItems(4, StringUtils.splitIntoTextSections(articleItem.getContents()));
        }
    }

    public void setOnCruiseItineraryInteractionListener(OnCruiseItineraryInteractionListener listener) {
        this.destinationInfoCtaDelegate.setOnInteractionListener(listener);
    }

    private static final class ViewType {
        static final int ARTICLE_SECTION = 4;
        static final int DIVIDER = 5;
        static final int INFO_CTA = 2;
        static final int INFO_FORECAST = 3;
        static final int INFO_HEADER = 0;
        static final int PORT_TIMES = 1;

        private ViewType() {
        }
    }
}
