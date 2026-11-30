package com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui;

import android.os.Bundle;
import com.disney.wdpro.R$attr;
import com.go.disney.disneycruise.articles.ui.ArticleDetailsFragment;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.analytics.HelpCenterAnalytics;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class HelpCenterArticleDetailsFragment extends ArticleDetailsFragment {

    @Inject
    HelpCenterAnalytics analytics;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static ArticleDetailsFragment newInstance(ArticleItem article) {
        Bundle bundleNewArguments = ArticleDetailsFragment.newArguments(article, R$attr.primary_color);
        HelpCenterArticleDetailsFragment helpCenterArticleDetailsFragment = new HelpCenterArticleDetailsFragment();
        helpCenterArticleDetailsFragment.setArguments(bundleNewArguments);
        return helpCenterArticleDetailsFragment;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleDetailsFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((DclOnBoardContentComponentProvider) getActivity().getApplication()).getDclOnBoardContentComponent().newDclOnBoardHelpCenterComponent().inject(this);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleDetailsFragment
    protected void trackState(ArticleItem articleItem) {
        this.analytics.trackHelpCenterArticleState(articleItem.getTitle());
    }
}
