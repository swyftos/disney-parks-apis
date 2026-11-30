package com.go.disney.disneycruise.onboard.app;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.R;
import com.go.disney.disneycruise.onboard.app.state.VoyageStateManager;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.listeners.DclApplicationGlobalActionListener;
import com.go.disney.disneycruise.onboard.settings.MinorPermissionsSettings;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModel;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModelFactory;
import com.go.disney.disneycruise.util.BannerHelper;
import com.go.disney.disneycruise.util.ShipConnectivityLiveData;
import com.go.disney.disneycruise.util.SingleEventObserver;
import com.go.disney.disneycruise.widget.ErrorBanner;
import java.util.Map;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class DclOnBoardActivity extends DclActivity {

    @Inject
    BannerHelper bannerHelper;

    @Inject
    ShipConnectivityLiveData connectivityLiveData;

    @Inject
    DclApplicationGlobalActionListener dclApplicationGlobalActionListener;
    private boolean forAuthenticatedUserOnly;
    private GlobalEagleViewModel globalEagleViewModel;

    @Inject
    GlobalEagleViewModelFactory globalEagleViewModelFactory;

    @Inject
    GuestData guestData;
    private MinorPermissionsSettings minorPermissionsSettings;

    @Inject
    VoyageStateManager stateManager;

    @Inject
    VoyageShipData voyageShipData;

    @Override // com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) getApplication()).getDclOnBoardCommonsComponent();
        dclOnBoardCommonsComponent.inject(this);
        this.minorPermissionsSettings = dclOnBoardCommonsComponent.provideMinorPermissionsSettings();
        this.globalEagleViewModel = (GlobalEagleViewModel) ViewModelProviders.of(this, this.globalEagleViewModelFactory).get(GlobalEagleViewModel.class);
        this.connectivityLiveData.observe(this, new Observer<Boolean>() { // from class: com.go.disney.disneycruise.onboard.app.DclOnBoardActivity.1
            @Override // androidx.lifecycle.Observer
            public void onChanged(Boolean connected) {
                if (connected.booleanValue()) {
                    DclOnBoardActivity.this.hideNetworkErrorBanner();
                } else {
                    DclOnBoardActivity.this.showNetworkErrorBanner();
                }
            }
        });
        this.guestData.isDeactivatedLiveData().observe(this, new Observer<Boolean>() { // from class: com.go.disney.disneycruise.onboard.app.DclOnBoardActivity.2
            @Override // androidx.lifecycle.Observer
            public void onChanged(Boolean value) {
                if (value == null || !value.booleanValue()) {
                    return;
                }
                DclOnBoardActivity.this.showDeactivateMinorDialog();
            }
        });
        this.voyageShipData.getDebarkationDateChangedLiveData().observe(this, new SingleEventObserver<Boolean>() { // from class: com.go.disney.disneycruise.onboard.app.DclOnBoardActivity.3
            @Override // com.go.disney.disneycruise.util.SingleEventObserver
            public void onUnhandledEvent(Boolean content) {
                if (content == null || !content.booleanValue()) {
                    return;
                }
                DclOnBoardActivity.this.globalEagleViewModel.executeRegistrationProcess(true);
            }
        });
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        this.stateManager.calculateNextState();
        this.globalEagleViewModel.executeRegistrationProcess();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        checkGuestAuthenticationStatus();
    }

    @Override // com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void showNetworkErrorBanner() {
        this.bannerHelper.showNetworkErrorBanner(this, R$string.banner_ship_network_error_message, R$string.banner_ship_network_error_title, (ErrorBanner.OnInteractionListener) null, (Map<String, ? extends Object>) null, (Exception) null, (Fragment) null, (Map<String, String>) null);
    }

    protected void setForAuthenticatedUserOnly(boolean forAuthenticatedUserOnly) {
        this.forAuthenticatedUserOnly = forAuthenticatedUserOnly;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDeactivateMinorDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(this.minorPermissionsSettings.isMinorPermissionFeatureEnabled() ? R.string.account_not_enabled : R.string.minor_deactivation_alert_title);
        builder.setMessage(this.minorPermissionsSettings.isMinorPermissionFeatureEnabled() ? R.string.account_not_enabled_alert_message : R.string.minor_deactivation_alert_message);
        builder.setPositiveButton(R$string.dialog_ok_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.onboard.app.DclOnBoardActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showDeactivateMinorDialog$0(dialogInterface, i);
            }
        });
        builder.setCancelable(false);
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showDeactivateMinorDialog$0(DialogInterface dialogInterface, int i) {
        this.dclApplicationGlobalActionListener.clearAppData();
        checkGuestAuthenticationStatus();
    }

    private void checkGuestAuthenticationStatus() {
        if (!this.forAuthenticatedUserOnly || this.guestData.isAuthenticated()) {
            return;
        }
        finish();
    }
}
