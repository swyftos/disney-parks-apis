package com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.app.navigation.DclFoundationActivityType;
import com.go.disney.disneycruise.articles.ui.ArticleDetailsFragment;
import com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.analytics.DebarkationInfoAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.viewmodel.DebarkationInfoViewModel;
import com.go.disney.disneycruise.onboard.content.feature.debarkationinfo.ui.viewmodel.DebarkationInfoViewModelFactory;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DebarkationInfoFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 #2\u00020\u0001:\u0001#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0014J&\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u0011H\u0014J\u0010\u0010\u001f\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!H\u0014J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010 \u001a\u00020!H\u0014R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006$"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/feature/debarkationinfo/ui/DebarkationInfoFragment;", "Lcom/go/disney/disneycruise/articles/ui/ArticleTopicsFragment;", "<init>", "()V", "viewModelFactory", "Lcom/go/disney/disneycruise/onboard/content/feature/debarkationinfo/ui/viewmodel/DebarkationInfoViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/onboard/content/feature/debarkationinfo/ui/viewmodel/DebarkationInfoViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/onboard/content/feature/debarkationinfo/ui/viewmodel/DebarkationInfoViewModelFactory;)V", "analytics", "Lcom/go/disney/disneycruise/onboard/content/feature/debarkationinfo/analytics/DebarkationInfoAnalytics;", "getAnalytics", "()Lcom/go/disney/disneycruise/onboard/content/feature/debarkationinfo/analytics/DebarkationInfoAnalytics;", "setAnalytics", "(Lcom/go/disney/disneycruise/onboard/content/feature/debarkationinfo/analytics/DebarkationInfoAnalytics;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getViewModel", "Lcom/go/disney/disneycruise/articles/ui/viewmodel/ArticleViewModel;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "getHeaderText", "", "trackState", "trackArticleSelectedAction", "articleItem", "Lcom/go/disney/disneycruise/articles/ui/vo/ArticleItem;", "onArticleSelected", "Companion", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class DebarkationInfoFragment extends ArticleTopicsFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public DebarkationInfoAnalytics analytics;

    @Inject
    public DebarkationInfoViewModelFactory viewModelFactory;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final DebarkationInfoViewModelFactory getViewModelFactory() {
        DebarkationInfoViewModelFactory debarkationInfoViewModelFactory = this.viewModelFactory;
        if (debarkationInfoViewModelFactory != null) {
            return debarkationInfoViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(DebarkationInfoViewModelFactory debarkationInfoViewModelFactory) {
        Intrinsics.checkNotNullParameter(debarkationInfoViewModelFactory, "<set-?>");
        this.viewModelFactory = debarkationInfoViewModelFactory;
    }

    public final DebarkationInfoAnalytics getAnalytics() {
        DebarkationInfoAnalytics debarkationInfoAnalytics = this.analytics;
        if (debarkationInfoAnalytics != null) {
            return debarkationInfoAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void setAnalytics(DebarkationInfoAnalytics debarkationInfoAnalytics) {
        Intrinsics.checkNotNullParameter(debarkationInfoAnalytics, "<set-?>");
        this.analytics = debarkationInfoAnalytics;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        ComponentCallbacks2 application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider");
        ((DclOnBoardContentComponentProvider) application).getDclOnBoardContentComponent().newDclOnBoardDebarkationInfoComponent().inject(this);
        super.onCreate(savedInstanceState);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected ArticleViewModel getViewModel() {
        return (ArticleViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(DebarkationInfoViewModel.class);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.fragment_debarkation_info, container, false);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected String getHeaderText() {
        String string = getString(R.string.debarkationInfo_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void trackState() {
        getAnalytics().trackDebarkationTopicsState();
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void trackArticleSelectedAction(ArticleItem articleItem) {
        Intrinsics.checkNotNullParameter(articleItem, "articleItem");
        getAnalytics().trackDebarkationTopicsSelectArticleAction(articleItem.getTitle());
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void onArticleSelected(ArticleItem articleItem) {
        Intrinsics.checkNotNullParameter(articleItem, "articleItem");
        DclFoundationActivityType dclFoundationActivityType = this.foundationListener;
        ArticleDetailsFragment articleDetailsFragmentNewInstance = DebarkationInfoArticleDetailsFragment.newInstance(articleItem);
        Intrinsics.checkNotNullExpressionValue(articleDetailsFragmentNewInstance, "newInstance(...)");
        dclFoundationActivityType.stepToTheRight(articleDetailsFragmentNewInstance);
    }

    /* JADX INFO: compiled from: DebarkationInfoFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/feature/debarkationinfo/ui/DebarkationInfoFragment$Companion;", "", "<init>", "()V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(new DebarkationInfoFragment()).withContainerId(R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left, com.disney.wdpro.R.anim.slide_in_from_left, com.disney.wdpro.R.anim.slide_out_to_right)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
