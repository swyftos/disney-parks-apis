package com.go.disney.disneycruise.onboard.app;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.util.BannerHelper;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseFragment extends DclFragment {
    private VoyageStateManager voyageStateManager;
    protected Boolean wasPaused = Boolean.FALSE;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    protected abstract void trackState();

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.voyageStateManager = ((DclOnBoardCommonsComponentProvider) requireActivity().getApplication()).getDclOnBoardCommonsComponent().provideVoyageStateManager();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        trackState();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.wasPaused = Boolean.TRUE;
    }

    protected void resetWasPaused() {
        this.wasPaused = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.go.disney.disneycruise.app.DclFragment
    public void showServiceErrorBanner(int messageResId) {
        if (isAdded()) {
            BannerHelper bannerHelper = this.bannerHelper;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            CharSequence text = getText(messageResId);
            Boolean bool = Boolean.FALSE;
            bannerHelper.showServiceErrorBanner(fragmentActivityRequireActivity, text, "", bool, bool, this, Boolean.TRUE, null, null, this);
        }
    }

    protected void showServiceErrorBannerModal(int messageResId) {
        showServiceErrorBannerModal(messageResId, -1);
    }

    protected void showServiceErrorBannerModal(int messageResId, int contentDescriptionId) {
        if (isAdded()) {
            this.bannerHelper.showServiceErrorBannerModal(requireActivity(), getText(messageResId), null, contentDescriptionId != -1 ? getString(contentDescriptionId) : null, this, Boolean.TRUE, null, null, null, null);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void showServiceErrorBanner(CharSequence message, CharSequence title) {
        if (isAdded()) {
            BannerHelper bannerHelper = this.bannerHelper;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Boolean bool = Boolean.FALSE;
            bannerHelper.showServiceErrorBanner(fragmentActivityRequireActivity, message, title, bool, bool, this, Boolean.TRUE, null, null, this);
        }
    }

    protected void showGeneralServiceErrorBannerModal() {
        this.bannerHelper.showGeneralServiceErrorBannerModal(requireActivity(), this);
    }

    protected void showGeneralServiceErrorBannerModal(Exception exception) {
        this.bannerHelper.showGeneralServiceErrorBannerModal(requireActivity(), this, null, exception, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.go.disney.disneycruise.app.DclFragment
    public void showGeneralServiceErrorBanner(boolean withRetry) {
        if (isAdded()) {
            this.bannerHelper.showGeneralServiceErrorBanner(requireActivity(), Boolean.valueOf(withRetry), this, null, null, this, true);
        }
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void showNetworkErrorBannerIfNecessary() {
        if (isConnectedToShipNetwork() || !this.voyageStateManager.isStateInVoyage() || isNetworkErrorBannerShowing()) {
            return;
        }
        this.bannerHelper.showNetworkErrorBanner(requireActivity(), null, null, null, this, null);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void hideServiceErrorBanner() {
        this.bannerHelper.hideServiceErrorBanner();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment
    protected void hideNetworkErrorBanner() {
        this.bannerHelper.hideNetworkErrorBanner();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.go.disney.disneycruise.app.DclFragment
    public void hideCurrentErrorBanner() {
        this.bannerHelper.hideCurrentErrorBanner();
    }
}
