package com.go.disney.disneycruise.onboard.content.feature.shiptips.ui;

import android.os.Bundle;
import com.disney.wdpro.R$attr;
import com.go.disney.disneycruise.articles.ui.ArticleDetailsFragment;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.shiptips.analytics.ShipTipsAnalytics;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class ShipTipDetailsFragment extends ArticleDetailsFragment {

    @Inject
    ShipTipsAnalytics analytics;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static ArticleDetailsFragment newInstance(ArticleItem article) {
        Bundle bundleNewArguments = ArticleDetailsFragment.newArguments(article, R$attr.primary_color);
        ShipTipDetailsFragment shipTipDetailsFragment = new ShipTipDetailsFragment();
        shipTipDetailsFragment.setArguments(bundleNewArguments);
        return shipTipDetailsFragment;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleDetailsFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardContentComponentProvider) getActivity().getApplication()).getDclOnBoardContentComponent().newDclOnBoardShipTipsComponent().inject(this);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleDetailsFragment
    protected void trackState(ArticleItem articleItem) {
        this.analytics.trackShipTipsArticleState(articleItem.getTitle());
    }
}
