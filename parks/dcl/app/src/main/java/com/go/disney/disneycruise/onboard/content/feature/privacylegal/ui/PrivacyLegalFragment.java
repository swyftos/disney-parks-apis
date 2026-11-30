package com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui;

import android.content.ComponentCallbacks2;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment;
import com.go.disney.disneycruise.articles.ui.viewmodel.ArticleViewModel;
import com.go.disney.disneycruise.articles.ui.vo.ArticleItem;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.content.R;
import com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.analytics.PrivacyLegalAnalytics;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel.PrivacyLegalViewModel;
import com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel.PrivacyLegalViewModelFactory;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.OneTrustListener;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PrivacyLegalFragment.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0016H\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0014J\b\u0010\u001f\u001a\u00020 H\u0014J\b\u0010!\u001a\u00020\u0016H\u0014J\u0010\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$H\u0014J\u0010\u0010%\u001a\u00020\u00162\u0006\u0010#\u001a\u00020$H\u0014J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020 H\u0002J\u0012\u0010(\u001a\u00020\u00162\b\u0010)\u001a\u0004\u0018\u00010 H\u0016R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082.¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/feature/privacylegal/ui/PrivacyLegalFragment;", "Lcom/go/disney/disneycruise/articles/ui/ArticleTopicsFragment;", "Lcom/go/disney/disneycruise/util/OneTrustListener;", "<init>", "()V", "viewModelFactory", "Lcom/go/disney/disneycruise/onboard/content/feature/privacylegal/ui/viewmodel/PrivacyLegalViewModelFactory;", "getViewModelFactory", "()Lcom/go/disney/disneycruise/onboard/content/feature/privacylegal/ui/viewmodel/PrivacyLegalViewModelFactory;", "setViewModelFactory", "(Lcom/go/disney/disneycruise/onboard/content/feature/privacylegal/ui/viewmodel/PrivacyLegalViewModelFactory;)V", "analytics", "Lcom/go/disney/disneycruise/onboard/content/feature/privacylegal/analytics/PrivacyLegalAnalytics;", "getAnalytics", "()Lcom/go/disney/disneycruise/onboard/content/feature/privacylegal/analytics/PrivacyLegalAnalytics;", "setAnalytics", "(Lcom/go/disney/disneycruise/onboard/content/feature/privacylegal/analytics/PrivacyLegalAnalytics;)V", "oneTrustHelper", "Lcom/go/disney/disneycruise/util/OneTrustHelper;", "parkAppConfiguration", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "Landroid/view/View;", "initOneTrust", "getViewModel", "Lcom/go/disney/disneycruise/articles/ui/viewmodel/ArticleViewModel;", "getHeaderText", "", "trackState", "trackArticleSelectedAction", "articleItem", "Lcom/go/disney/disneycruise/articles/ui/vo/ArticleItem;", "onArticleSelected", "showOpenBrowserConfirmationDialog", "articleUrl", "onMessage", "text", "Companion", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PrivacyLegalFragment extends ArticleTopicsFragment implements OneTrustListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public PrivacyLegalAnalytics analytics;
    private OneTrustHelper oneTrustHelper;
    private ParkAppConfiguration parkAppConfiguration;

    @Inject
    public PrivacyLegalViewModelFactory viewModelFactory;

    @JvmStatic
    public static final NavigationEntry<?> getNavigationEntry() {
        return INSTANCE.getNavigationEntry();
    }

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public final PrivacyLegalViewModelFactory getViewModelFactory() {
        PrivacyLegalViewModelFactory privacyLegalViewModelFactory = this.viewModelFactory;
        if (privacyLegalViewModelFactory != null) {
            return privacyLegalViewModelFactory;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModelFactory");
        return null;
    }

    public final void setViewModelFactory(PrivacyLegalViewModelFactory privacyLegalViewModelFactory) {
        Intrinsics.checkNotNullParameter(privacyLegalViewModelFactory, "<set-?>");
        this.viewModelFactory = privacyLegalViewModelFactory;
    }

    public final PrivacyLegalAnalytics getAnalytics() {
        PrivacyLegalAnalytics privacyLegalAnalytics = this.analytics;
        if (privacyLegalAnalytics != null) {
            return privacyLegalAnalytics;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    public final void setAnalytics(PrivacyLegalAnalytics privacyLegalAnalytics) {
        Intrinsics.checkNotNullParameter(privacyLegalAnalytics, "<set-?>");
        this.analytics = privacyLegalAnalytics;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.content.di.DclOnBoardContentComponentProvider");
        ((DclOnBoardContentComponentProvider) application).getDclOnBoardContentComponent().newDclOnBoardPrivacyLegalComponent().inject(this);
        ComponentCallbacks2 application2 = requireActivity().getApplication();
        Intrinsics.checkNotNull(application2, "null cannot be cast to non-null type com.go.disney.disneycruise.di.DclCommonsComponentProvider");
        this.parkAppConfiguration = ((DclCommonsComponentProvider) application2).getDclCommonsComponent().provideApplicationConfiguration();
        super.onCreate(savedInstanceState);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ArticleViewModel viewModel = getViewModel();
        Intrinsics.checkNotNull(viewModel, "null cannot be cast to non-null type com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.viewmodel.PrivacyLegalViewModel");
        ((PrivacyLegalViewModel) viewModel).isDoNotSellMyPersonalInformation().observe(getViewLifecycleOwner(), new PrivacyLegalFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.PrivacyLegalFragment$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PrivacyLegalFragment.onViewCreated$lambda$0(this.f$0, (Boolean) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onViewCreated$lambda$0(PrivacyLegalFragment privacyLegalFragment, Boolean bool) {
        if (bool.booleanValue()) {
            privacyLegalFragment.initOneTrust();
            privacyLegalFragment.showContentLoadingDialog(R$string.loading_ellipsis);
        }
        return Unit.INSTANCE;
    }

    private final void initOneTrust() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        OTPublishersHeadlessSDK oTPublishersHeadlessSDK = new OTPublishersHeadlessSDK(requireActivity().getApplicationContext());
        ParkAppConfiguration parkAppConfiguration = this.parkAppConfiguration;
        if (parkAppConfiguration == null) {
            Intrinsics.throwUninitializedPropertyAccessException("parkAppConfiguration");
            parkAppConfiguration = null;
        }
        OneTrustHelper oneTrustHelper = new OneTrustHelper(fragmentActivityRequireActivity, this, oTPublishersHeadlessSDK, parkAppConfiguration);
        this.oneTrustHelper = oneTrustHelper;
        oneTrustHelper.init();
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected ArticleViewModel getViewModel() {
        return (ArticleViewModel) ViewModelProviders.of(this, getViewModelFactory()).get(PrivacyLegalViewModel.class);
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected String getHeaderText() {
        String string = getString(R.string.privacyLegal_label);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void trackState() {
        getAnalytics().trackPrivacyAndLegalState();
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void trackArticleSelectedAction(ArticleItem articleItem) {
        Intrinsics.checkNotNullParameter(articleItem, "articleItem");
        getAnalytics().trackPrivacyAndLegalArticleAction(articleItem.getTitle());
    }

    @Override // com.go.disney.disneycruise.articles.ui.ArticleTopicsFragment
    protected void onArticleSelected(ArticleItem articleItem) {
        Intrinsics.checkNotNullParameter(articleItem, "articleItem");
        if (articleItem.isOneTrust()) {
            OneTrustHelper oneTrustHelper = this.oneTrustHelper;
            if (oneTrustHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("oneTrustHelper");
                oneTrustHelper = null;
            }
            oneTrustHelper.showBanner();
        } else {
            String contents = articleItem.getContents();
            Intrinsics.checkNotNullExpressionValue(contents, "getContents(...)");
            showOpenBrowserConfirmationDialog(contents);
        }
        trackArticleSelectedAction(articleItem);
    }

    private final void showOpenBrowserConfirmationDialog(final String articleUrl) {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setTitle(R$string.misc_openInBrowser);
        builder.setNegativeButton(R$string.dialog_cancel_button, (DialogInterface.OnClickListener) null);
        builder.setPositiveButton(R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.content.feature.privacylegal.ui.PrivacyLegalFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PrivacyLegalFragment.showOpenBrowserConfirmationDialog$lambda$1(articleUrl, this, dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showOpenBrowserConfirmationDialog$lambda$1(String str, PrivacyLegalFragment privacyLegalFragment, DialogInterface dialogInterface, int i) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.putExtra(DclBaseActivity.EXTRA_NO_ANIMATION_FLAG, true);
        privacyLegalFragment.startActivity(intent);
    }

    /* JADX INFO: compiled from: PrivacyLegalFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lcom/go/disney/disneycruise/onboard/content/feature/privacylegal/ui/PrivacyLegalFragment$Companion;", "", "<init>", "()V", "getNavigationEntry", "Lcom/disney/wdpro/aligator/NavigationEntry;", "dcl-onboard-content_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final NavigationEntry<?> getNavigationEntry() {
            NavigationEntry<Fragment> navigationEntryBuild2 = new FragmentNavigationEntry.Builder(new PrivacyLegalFragment()).withContainerId(R$id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
            Intrinsics.checkNotNullExpressionValue(navigationEntryBuild2, "build(...)");
            return navigationEntryBuild2;
        }
    }

    @Override // com.go.disney.disneycruise.util.OneTrustListener
    public void onMessage(String text) {
        hideContentLoadingDialog();
        FragmentActivity activity = getActivity();
        if (Intrinsics.areEqual(text, activity != null ? activity.getString(R$string.sdk_not_initialized) : null)) {
            showGeneralServiceErrorBanner();
        }
    }
}
