package com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui;

import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.analytics.GoingAshoreInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel.GoingAshoreInfoViewModel;
import com.go.disney.disneycruise.onboard.content.feature.goingashoreinfo.ui.viewmodel.GoingAshoreInfoViewModelFactory;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class GoingAshoreFragment extends ArticleTopicsFragment {
    private static final String ARGS_VOYAGE_DAY = "voyageDay";

    @Inject
    GoingAshoreInfoAnalytics analytics;

    @Inject
    GoingAshoreInfoViewModelFactory viewModelFactory;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static ArticleTopicsFragment newInstance(String voyageDay) {
        Bundle bundle = new Bundle();
        bundle.putString("voyageDay", voyageDay);
        GoingAshoreFragment goingAshoreFragment = new GoingAshoreFragment();
        goingAshoreFragment.setArguments(bundle);
        return goingAshoreFragment;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        ((DclOnBoardContentComponentProvider) getActivity().getApplication()).getDclOnBoardContentComponent().newDclOnBoardGoingAshoreInfoComponent().inject(this);
        super.onCreate(savedInstanceState);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected ArticleViewModel getViewModel() {
        GoingAshoreInfoViewModel goingAshoreInfoViewModel = (GoingAshoreInfoViewModel) ViewModelProviders.of(this, this.viewModelFactory).get(GoingAshoreInfoViewModel.class);
        goingAshoreInfoViewModel.setVoyageDayId(getArguments().getString("voyageDay"));
        return goingAshoreInfoViewModel;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected String getHeaderText() {
        return getString(R.string.goingAshoreInfo_label);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void trackState() {
        this.analytics.trackGoingAshoreState();
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void trackArticleSelectedAction(ArticleItem article) {
        this.analytics.trackGoingAshoreSelectArticleAction(article.getTitle());
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    public void onArticleSelected(ArticleItem article) {
        this.foundationListener.stepToTheRight(GoingAshoreArticleDetailsFragment.newInstance(article));
    }
}
