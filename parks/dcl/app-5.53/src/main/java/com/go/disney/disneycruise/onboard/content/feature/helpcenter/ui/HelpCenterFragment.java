package com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui;

import android.content.ComponentCallbacks2;
import android.content.Intent;
import android.os.Bundle;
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
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.analytics.HelpCenterAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.viewmodel.HelpCenterViewModel;
import com.go.disney.disneycruise.onboard.content.feature.helpcenter.ui.viewmodel.HelpCenterViewModelFactory;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.DialogUtils;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HelpCenterFragment.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 &2\u00020\u0001:\u0001&B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0014J\b\u0010\u001e\u001a\u00020\u001fH\u0014J\b\u0010 \u001a\u00020\u0019H\u0014J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0014J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#H\u0014J\b\u0010%\u001a\u00020\u0019H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/feature/helpcenter/ui/HelpCenterFragment;", "Lcom/go/disney/disneycruise/articles/ui/ArticleTopicsFragment;", "<init>", "()V", "viewModelFactory", "Lcom/go/disney/disneycruise/onboard/content/feature/helpcenter/ui/viewmodel/HelpCenterViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/onboard/content/feature/helpcenter/ui/viewmodel/HelpCenterViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/onboard/content/feature/helpcenter/ui/viewmodel/HelpCenterViewModelFactory;)V", "analytics", "Lcom/go/disney/disneycruise/onboard/content/feature/helpcenter/analytics/HelpCenterAnalytics;", "getAnalytics", "()Lcom/go/disney/disneycruise/onboard/content/feature/helpcenter/analytics/HelpCenterAnalytics;", "setAnalytics", "(Lcom/go/disney/disneycruise/onboard/content/feature/helpcenter/analytics/HelpCenterAnalytics;)V", "remoteConfig", "Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "getRemoteConfig", "()Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;", "setRemoteConfig", "(Lcom/go/disney/disneycruise/onboard/remote/RemoteConfig;)V", "aboutThisAppIntent", "Landroid/content/Intent;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "getViewModel", "Lcom/go/disney/disneycruise/articles/ui/viewmodel/ArticleViewModel;", "getHeaderText", "", "trackState", "trackArticleSelectedAction", "articleItem", "Lcom/go/disney/disneycruise/articles/ui/vo/ArticleItem;", "onArticleSelected", "navigateToMagicBandPage", "Companion", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HelpCenterFragment extends ArticleTopicsFragment {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private Intent aboutThisAppIntent;

    @Inject
    public HelpCenterAnalytics analytics;

    @Inject
    public RemoteConfig remoteConfig;

    @Inject
    public HelpCenterViewModelFactory viewModelFactory;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final HelpCenterViewModelFactory getViewModelFactory() {
        HelpCenterViewModelFactory helpCenterViewModelFactory = this.viewModelFactory;
        if (helpCenterViewModelFactory != null) {
            return helpCenterViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(HelpCenterViewModelFactory helpCenterViewModelFactory) {
        Intrinsics.checkNotNullParameter(helpCenterViewModelFactory, "<set-?>");
        this.viewModelFactory = helpCenterViewModelFactory;
    }

    public final HelpCenterAnalytics getAnalytics() {
        HelpCenterAnalytics helpCenterAnalytics = this.analytics;
        if (helpCenterAnalytics != null) {
            return helpCenterAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void setAnalytics(HelpCenterAnalytics helpCenterAnalytics) {
        Intrinsics.checkNotNullParameter(helpCenterAnalytics, "<set-?>");
        this.analytics = helpCenterAnalytics;
    }

    public final RemoteConfig getRemoteConfig() {
        RemoteConfig remoteConfig = this.remoteConfig;
        if (remoteConfig != null) {
            return remoteConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("remoteConfig");
        return null;
    }

    public final void setRemoteConfig(RemoteConfig remoteConfig) {
        Intrinsics.checkNotNullParameter(remoteConfig, "<set-?>");
        this.remoteConfig = remoteConfig;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment, com.go.disney.disneycruise.app.DclFragment
    public void onCreate(Bundle savedInstanceState) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        ComponentCallbacks2 application = activity.getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider");
        ((DclOnBoardContentComponentProvider) application).getDclOnBoardContentComponent().newDclOnBoardHelpCenterComponent().inject(this);
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        ComponentCallbacks2 application2 = activity2.getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider");
        this.aboutThisAppIntent = ((DclOnBoardContentComponentProvider) application2).getDclOnBoardContentComponent().provideAboutThisAppIntent();
        super.onCreate(savedInstanceState);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected ArticleViewModel getViewModel() {
        return (ArticleViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(HelpCenterViewModel.class);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected String getHeaderText() {
        String string = getString(R.string.helpCenter_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void trackState() {
        getAnalytics().trackHelpCenterState();
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void trackArticleSelectedAction(ArticleItem articleItem) {
        Intrinsics.checkNotNullParameter(articleItem, "articleItem");
        getAnalytics().trackHelpCenterSelectArticleAction(articleItem.getTitle());
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void onArticleSelected(ArticleItem articleItem) {
        Intrinsics.checkNotNullParameter(articleItem, "articleItem");
        if (articleItem.isAboutThisApp()) {
            Intent intent = this.aboutThisAppIntent;
            if (intent == null) {
                Intrinsics.throwUninitializedPropertyAccessException("aboutThisAppIntent");
                intent = null;
            }
            startSecondLevelActivity(intent);
            return;
        }
        if (articleItem.isMagicBand()) {
            navigateToMagicBandPage();
            return;
        }
        DclFoundationActivityType dclFoundationActivityType = this.foundationListener;
        ArticleDetailsFragment articleDetailsFragmentNewInstance = HelpCenterArticleDetailsFragment.newInstance(articleItem);
        Intrinsics.checkNotNullExpressionValue(articleDetailsFragmentNewInstance, "newInstance(...)");
        dclFoundationActivityType.stepToTheRight(articleDetailsFragmentNewInstance);
    }

    private final void navigateToMagicBandPage() {
        DialogUtils.INSTANCE.showBrowserAlertDialog(requireContext(), getRemoteConfig().getMagicBandFaqUrl());
    }

    /* JADX INFO: compiled from: HelpCenterFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/feature/helpcenter/ui/HelpCenterFragment$Companion;", "", "<init>", "()V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            FragmentNavigationEntry fragmentNavigationEntryBuild = new FragmentNavigationEntry.Builder(new HelpCenterFragment()).withContainerId(R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left, com.disney.wdpro.R.anim.slide_in_from_left, com.disney.wdpro.R.anim.slide_out_to_right)).build();
            Intrinsics.checkNotNullExpressionValue(fragmentNavigationEntryBuild, "build(...)");
            return fragmentNavigationEntryBuild;
        }
    }
}
