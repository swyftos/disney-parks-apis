package com.disney.wdpro.profile_ui.wallet;

import android.content.ComponentCallbacks2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.akamai.botman.CYFMonitor;
import com.disney.wdpro.commons.BaseActivity;
import com.disney.wdpro.dlog.DLog;
import com.disney.wdpro.profile_ui.ProfileConfiguration;
import com.disney.wdpro.profile_ui.R$id;
import com.disney.wdpro.profile_ui.R$layout;
import com.disney.wdpro.profile_ui.R$string;
import com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider;
import com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks;
import com.disney.wdpro.profile_ui.lightbox.LightBoxNavigationEntry;
import com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseSecondLevelFragment;
import com.disney.wdpro.profile_ui.wallet.web.WalletUIError;
import com.disney.wdpro.profile_ui.wallet.web.WalletUIWebManager;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import com.wdpr.ee.ra.rahybrid.ui.hybrid.HybridFragment;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileWalletIdFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004*\u0001-\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J-\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001cR\"\u0010 \u001a\u00020\u001f8\u0000@\u0000X\u0081.¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010'\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u00103\u001a\u0002008TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, d2 = {"Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment;", "Lcom/disney/wdpro/profile_ui/ui/fragments/ProfileBaseSecondLevelFragment;", "Lcom/disney/wdpro/profile_ui/lightbox/LightBoxCallbacks;", "<init>", "()V", "", "performReauth", "initWebView", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onCreate", "(Landroid/os/Bundle;)V", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroy", "", "getAnalyticsPageName", "()Ljava/lang/String;", "", "onSuccess", "()Z", "onError", "onCancel", "Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;", "walletUIManager", "Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;", "getWalletUIManager$profile_ui_release", "()Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;", "setWalletUIManager$profile_ui_release", "(Lcom/disney/wdpro/profile_ui/wallet/web/WalletUIWebManager;)V", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "profileConfiguration", "Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "getProfileConfiguration", "()Lcom/disney/wdpro/profile_ui/ProfileConfiguration;", "setProfileConfiguration", "(Lcom/disney/wdpro/profile_ui/ProfileConfiguration;)V", "com/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment$errorBannerListener$1", "errorBannerListener", "Lcom/disney/wdpro/profile_ui/wallet/ProfileWalletIdFragment$errorBannerListener$1;", "", "getHeaderTitle", "()I", "headerTitle", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ProfileWalletIdFragment extends ProfileBaseSecondLevelFragment implements LightBoxCallbacks {
    private final ProfileWalletIdFragment$errorBannerListener$1 errorBannerListener = new ErrorBannerFragment.ErrorBannerListener() { // from class: com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment$errorBannerListener$1
        @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
        public void onErrorBannerRetry(String tag) {
            DLog.d("Retry clicked", new Object[0]);
            this.this$0.getWalletUIManager$profile_ui_release().loadWebView(this.this$0);
        }

        @Override // com.disney.wdpro.support.dialog.ErrorBannerFragment.ErrorBannerListener
        public void onErrorBannerDismiss(String tag) {
            FragmentActivity activity = this.this$0.getActivity();
            if (activity != null) {
                activity.finish();
            }
        }
    };

    @Inject
    public ProfileConfiguration profileConfiguration;

    @Inject
    public WalletUIWebManager walletUIManager;

    public final WalletUIWebManager getWalletUIManager$profile_ui_release() {
        WalletUIWebManager walletUIWebManager = this.walletUIManager;
        if (walletUIWebManager != null) {
            return walletUIWebManager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("walletUIManager");
        return null;
    }

    public final ProfileConfiguration getProfileConfiguration() {
        ProfileConfiguration profileConfiguration = this.profileConfiguration;
        if (profileConfiguration != null) {
            return profileConfiguration;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileConfiguration");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.onCreateView(inflater, container, savedInstanceState);
        return inflater.inflate(R$layout.fragment_wallet_id, container, false);
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseSecondLevelFragment, com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ComponentCallbacks2 application = requireActivity().getApplication();
        Intrinsics.checkNotNull(application, "null cannot be cast to non-null type com.disney.wdpro.profile_ui.di.ProfileUIComponentProvider");
        ((ProfileUIComponentProvider) application).getProfileUiComponent().inject(this);
        if (!getProfileConfiguration().getIsScreenRecordingEnabled()) {
            requireActivity().getWindow().setFlags(8192, 8192);
        }
        CYFMonitor.initializeSDK(requireActivity().getApplication(), getProfileConfiguration().getWalletIdConfig().getStartUrl());
        getWalletUIManager$profile_ui_release().getFragment().observe(this, new ProfileWalletIdFragment$sam$androidx_lifecycle_Observer$0(new Function1<HybridFragment, Unit>() { // from class: com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment.onCreate.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(HybridFragment hybridFragment) {
                invoke2(hybridFragment);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(HybridFragment hybridFragment) {
                ProfileWalletIdFragment.this.getChildFragmentManager().beginTransaction().replace(R$id.web_view_container, hybridFragment).commit();
                DLog.d("WalletID: web view fragment attached", new Object[0]);
                ProfileWalletIdFragment.this.getWalletUIManager$profile_ui_release().validateWebView();
            }
        }));
        getWalletUIManager$profile_ui_release().getError().observe(this, new ProfileWalletIdFragment$sam$androidx_lifecycle_Observer$0(new Function1<WalletUIError, Unit>() { // from class: com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment.onCreate.2

            /* JADX INFO: renamed from: com.disney.wdpro.profile_ui.wallet.ProfileWalletIdFragment$onCreate$2$WhenMappings */
            /* JADX INFO: compiled from: ProfileWalletIdFragment.kt */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
            public /* synthetic */ class WhenMappings {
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

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(WalletUIError walletUIError) {
                invoke2(walletUIError);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(WalletUIError walletUIError) {
                switch (walletUIError == null ? -1 : WhenMappings.$EnumSwitchMapping$0[walletUIError.ordinal()]) {
                    case 1:
                        Banner.fromNetworkError(ProfileWalletIdFragment.this.requireActivity()).setBannerType(Banner.BannerType.ERROR).addListener(ProfileWalletIdFragment.this.errorBannerListener).show();
                        break;
                    case 2:
                        ProfileWalletIdFragment.this.performReauth();
                        break;
                    case 3:
                    case 4:
                        Banner.from(ProfileWalletIdFragment.this.getString(R$string.loading_screen_default_error_message), ProfileWalletIdFragment.this.requireActivity()).setBannerType(Banner.BannerType.ERROR).addListener(ProfileWalletIdFragment.this.errorBannerListener).show();
                        break;
                    case 5:
                        FragmentActivity activity = ProfileWalletIdFragment.this.getActivity();
                        if (activity != null) {
                            activity.finish();
                        }
                        break;
                    case 6:
                        ProfileWalletIdFragment.this.performReauth();
                        break;
                }
            }
        }));
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        initWebView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        getWalletUIManager$profile_ui_release().cleanCookies();
        super.onDestroy();
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "tools/account/profile/paymentmethod";
    }

    @Override // com.disney.wdpro.profile_ui.ui.fragments.ProfileBaseFragment
    protected int getHeaderTitle() {
        return R$string.payments_screen_title;
    }

    @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
    public boolean onSuccess() {
        initWebView();
        return super.onSuccess();
    }

    @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
    public boolean onError() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        return super.onError();
    }

    @Override // com.disney.wdpro.profile_ui.lightbox.LightBoxCallbacks
    public boolean onCancel() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
        return super.onCancel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void performReauth() {
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.disney.wdpro.commons.BaseActivity");
        ((BaseActivity) activity).navigate("", LightBoxNavigationEntry.INSTANCE.getBuilderForReauth(this).withCallbacks(this).build2());
    }

    private final void initWebView() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            getWalletUIManager$profile_ui_release().initWebBridge((AppCompatActivity) activity);
            getWalletUIManager$profile_ui_release().loadWebView(this);
        }
    }
}
