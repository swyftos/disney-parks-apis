package com.go.disney.disneycruise.onboard.content.feature.destinationinfo.ui;

import com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;

/* JADX INFO: loaded from: classes5.dex */
public interface OnCruiseItineraryInteractionListener extends ArticleTopicDelegate.OnArticleTopicSelectedListener {
    @Override // com.go.disney.disneycruise.articles.ui.adapter.ArticleTopicDelegate.OnArticleTopicSelectedListener
    /* synthetic */ void onArticleSelected(ArticleItem articleItem);

    void onDisneyPortMapCtaClicked(String portId, String portName);

    void onGoingAshoreCtaClicked(String voyageDay);

    void onPortShoppingCtaClicked(String portId, String portName);
}
