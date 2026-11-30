package com.disney.wdpro.profile_ui.wallet;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.d;
import androidx.fragment.app.r;
import com.disney.wdpro.profile_ui.AnalyticsConstants;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseSecondLevelFragment;
import com.disney.wdpro.profile_ui.utils.ProfileGlueTextUtilsKt;
import com.disney.wdpro.profile_ui.wallet.web.WalletUIError;
import com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager;
import com.disney.wdpro.support.bottombar.b0;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.disney.wdpro.support.dialog.c;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes22.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0006*\u00011\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u000f\u0010\b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\u0005J\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0013\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00062\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0005J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u001eH\u0016¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010 R\"\u0010$\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u0010+\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00102\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00105\u001a\u00020\u001b8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u001d¨\u00066"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseSecondLevelFragment;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "Lcom/disney/wdpro/support/bottombar/b0;", "<init>", "()V", "", "performReauth", "initWebView", "", "Landroid/view/View;", "getInsetTargetViews", "()Ljava/util/List;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "", "getAnalyticsPageName", "()Ljava/lang/String;", "", "onSuccess", "()Z", "onError", "onCancel", "Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;", "walletUIManager", "Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;", "getWalletUIManager$profile_ui_release", "()Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;", "setWalletUIManager$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "com/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment$errorBannerListener$1", "errorBannerListener", "Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment$errorBannerListener$1;", "getHeaderTitle", "headerTitle", "profile-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ProfileWalletIdFragment extends ProfileBaseSecondLevelFragment implements LightBoxCallbacks, b0 {

    @NotNull
    private final ProfileWalletIdFragment$errorBannerListener$1 errorBannerListener = new ErrorBannerFragment.d() { // from class: com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment$errorBannerListener$1
        public void onErrorBannerDismiss(String tag) {
            r activity = this.this$0.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }

        public void onErrorBannerRetry(String tag) {
            this.this$0.getWalletUIManager$profile_ui_release().loadWebView(this.this$0);
        }
    };

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public WalletUIWebManager walletUIManager;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WalletUIError.values().length];
            try {
                iArr[WalletUIError.NETWORK_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WalletUIError.AUTH_ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WalletUIError.WEBVIEW_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WalletUIError.UNKNOWN_ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WalletUIError.CANCEL_SIGNIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[WalletUIError.HIGHTRUST_EXPIRED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final void initWebView() {
        r activity = getActivity();
        if (activity != null) {
            getWalletUIManager$profile_ui_release().initWebBridge((d) activity);
            getWalletUIManager$profile_ui_release().loadWebView(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$0(ProfileWalletIdFragment profileWalletIdFragment, HybridFragment hybridFragment) {
        profileWalletIdFragment.getChildFragmentManager().r().v(R.id.web_view_container, hybridFragment).k();
        profileWalletIdFragment.getWalletUIManager$profile_ui_release().validateWebView();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit onCreate$lambda$1(ProfileWalletIdFragment profileWalletIdFragment, WalletUIError walletUIError) throws NoWhenBranchMatchedException {
        switch (walletUIError == null ? -1 : WhenMappings.$EnumSwitchMapping$0[walletUIError.ordinal()]) {
            case 1:
                c.j(profileWalletIdFragment.requireActivity()).w(c.a.ERROR).c(profileWalletIdFragment.errorBannerListener).y();
                break;
            case 2:
                profileWalletIdFragment.performReauth();
                break;
            case 3:
            case 4:
                c.g(profileWalletIdFragment.getString(R.string.loading_screen_default_error_message), profileWalletIdFragment.requireActivity()).w(c.a.ERROR).c(profileWalletIdFragment.errorBannerListener).y();
                break;
            case 5:
                r activity = profileWalletIdFragment.getActivity();
                if (activity != null) {
                    activity.finish();
                }
                break;
            case 6:
                profileWalletIdFragment.performReauth();
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return Unit.INSTANCE;
    }

    private final void performReauth() {
        com.disney.wdpro.commons.d activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.BaseActivity");
        activity.navigate("", LightBoxNavigationEntry.INSTANCE.getBuilderForReauth(this).withCallbacks(this).build());
    }

    @NotNull
    public String getAnalyticsPageName() {
        return AnalyticsConstants.PAYMENT_METHOD_INFORMATION;
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    @NotNull
    protected String getHeaderTitle() {
        return ProfileGlueTextUtilsKt.resolveGlueTextFromRes(getContext(), R.array.payments_screen_title, new String[0]);
    }

    @NotNull
    public /* bridge */ /* synthetic */ List getInsetMarginViews() {
        return super.getInsetMarginViews();
    }

    @NotNull
    public List<View> getInsetTargetViews() {
        View view = getView();
        return CollectionsKt.listOfNotNull(view != null ? view.findViewById(R.id.web_view_container) : null);
    }

    @NotNull
    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @NotNull
    public final WalletUIWebManager getWalletUIManager$profile_ui_release() {
        WalletUIWebManager walletUIWebManager = this.walletUIManager;
        if (walletUIWebManager != null) {
            return walletUIWebManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("walletUIManager");
        return null;
    }

    @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
    public boolean onCancel() {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        return super.onCancel();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseSecondLevelFragment, com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ((ProfileUIComponentProvider) application).getProfileUiComponent().inject(this);
        if (!getProfileConfiguration().getIsScreenRecordingEnabled()) {
            requireActivity().getWindow().setFlags(8192, 8192);
        }
        re.a.b(requireActivity().getApplication(), getProfileConfiguration().getWalletIdConfig().getStartUrl());
        getWalletUIManager$profile_ui_release().getFragment().observe(this, new ProfileWalletIdFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.profile_ui.wallet.a
            public final Object invoke(Object obj) {
                return ProfileWalletIdFragment.onCreate$lambda$0(this.a, (HybridFragment) obj);
            }
        }));
        getWalletUIManager$profile_ui_release().getError().observe(this, new ProfileWalletIdFragment$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.disney.wdpro.profile_ui.wallet.b
            public final Object invoke(Object obj) {
                return ProfileWalletIdFragment.onCreate$lambda$1(this.a, (WalletUIError) obj);
            }
        }));
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super/*androidx.fragment.app.Fragment*/.onCreateView(inflater, container, savedInstanceState);
        return inflater.inflate(R.layout.fragment_wallet_id, container, false);
    }

    public void onDestroy() {
        getWalletUIManager$profile_ui_release().cleanCookies();
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
    public boolean onError() {
        r activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        return super.onError();
    }

    @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
    public boolean onSuccess() {
        initWebView();
        return super.onSuccess();
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initWebView();
    }

    public final void setProfileConfiguration(@NotNull ProfileConfiguration profileConfiguration) {
        Intrinsics.checkNotNullParameter(profileConfiguration, "<set-?>");
        this.profileConfiguration = profileConfiguration;
    }

    public final void setWalletUIManager$profile_ui_release(@NotNull WalletUIWebManager walletUIWebManager) {
        Intrinsics.checkNotNullParameter(walletUIWebManager, "<set-?>");
        this.walletUIManager = walletUIWebManager;
    }
}
