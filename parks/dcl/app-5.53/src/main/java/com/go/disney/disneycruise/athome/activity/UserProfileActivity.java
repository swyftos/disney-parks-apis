package com.go.disney.disneycruise.athome.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import com.adobe.marketing.mobile.edge.identity.AuthenticatedState;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.profile_ui.manager.ProfileManager;
import com.go.disney.disneycruise.app.about.PrivacyHelpListener;
import com.go.disney.disneycruise.athome.AtHomeComponent;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.fragment.PrivacyHelpFragment;
import com.go.disney.disneycruise.athome.fragment.UserProfileFragment;
import com.go.disney.disneycruise.athome.manager.AccountSettingListener;
import com.go.disney.disneycruise.athome.utils.Constants;
import com.go.disney.disneycruise.athome.utils.ContentLoadingDialogBuilder;
import com.go.disney.disneycruise.identity.AdobeIdentityHelper;
import com.go.disney.disneycruise.identity.AuthType;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import com.squareup.otto.Subscribe;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class UserProfileActivity extends AtHomeStackBaseActivity implements UserProfileFragment.SignOutListener, AccountSettingListener, PrivacyHelpListener {

    @Inject
    AdobeIdentityHelper adobeIdentityHelper;
    private boolean closing;
    private ContentLoadingDialog dialog;
    private boolean exitAnimationDone;
    private Intent landingPageIntent;
    protected ProfileManager profileManager;
    private UserProfileSlideHost slideHost;

    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) UserProfileActivity.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applySnowballBlueSystemBars();
        setContentView(R.layout.activity_user_profile);
        this.slideHost = new UserProfileSlideHost(findViewById(R.id.profile_slide_host), savedInstanceState == null);
        final View viewFindViewById = findViewById(R.id.container);
        viewFindViewById.setClickable(getSupportFragmentManager().getBackStackEntryCount() > 0);
        getSupportFragmentManager().addOnBackStackChangedListener(new FragmentManager.OnBackStackChangedListener() { // from class: com.go.disney.disneycruise.athome.activity.UserProfileActivity$$ExternalSyntheticLambda1
            public final void onBackStackChanged() {
                this.f$0.lambda$onCreate$0(viewFindViewById);
            }
        });
        AtHomeComponent atHomeComponent = ((AtHomeComponentProvider) getApplication()).getAtHomeComponent();
        this.landingPageIntent = atHomeComponent.getLandingPageIntent();
        this.profileManager = atHomeComponent.getProfileComponent().getProfileManager();
        this.adobeIdentityHelper = atHomeComponent.provideAdobeIdentityHelper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        view.setClickable(getSupportFragmentManager().getBackStackEntryCount() > 0);
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    public void finish() {
        if (this.slideHost != null && !this.exitAnimationDone && getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            if (this.closing) {
                return;
            }
            this.closing = true;
            this.slideHost.slideOut(new Runnable() { // from class: com.go.disney.disneycruise.athome.activity.UserProfileActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$finish$1();
                }
            });
            return;
        }
        super.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$finish$1() {
        this.exitAnimationDone = true;
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.app.DclActivity
    protected void applyCloseTransition() {
        int i = com.disney.wdpro.R.anim.do_nothing;
        overrideActivityTransition(1, i, i);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.UserProfileFragment.SignOutListener
    public void onSignOutListener() {
        showContentLoadingDialog();
        doLogOut();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.athome.manager.AccountSettingListener
    public void navigateToMyAccount() {
        this.authenticationViewModel.navigateToAccountSettings(this);
    }

    private void doLogOut() {
        cancelLoginCheckTask();
        Constants.lastVisibleValue = 2.0f;
        this.adobeIdentityHelper.sendIdentityMapEvent(AuthenticatedState.LOGGED_OUT, "", AuthType.SWID);
        this.profileManager.logoutUser();
    }

    @Subscribe
    public void logOutUser(ProfileManager.LogoutDataEvent logoutDataEvent) {
        if (logoutDataEvent.isSuccess()) {
            hideContentLoadingDialog();
            navigateToLandingPage();
        }
    }

    private void navigateToLandingPage() {
        IntentNavigationEntry.Builder builder = this.navigator.to(this.landingPageIntent);
        int i = com.disney.wdpro.R.anim.do_nothing;
        builder.withAnimations(new NavigationEntry.CustomAnimations(i, i)).addFlags(268468224).navigate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void showContentLoadingDialog() {
        if (this.dialog == null) {
            this.dialog = new ContentLoadingDialogBuilder(this).setSpinnerColor(R.color.lux_lite_blue).setCancelable(false).create();
        }
        if (this.dialog.isShowing()) {
            return;
        }
        this.dialog.show();
    }

    private void hideContentLoadingDialog() {
        ContentLoadingDialog contentLoadingDialog = this.dialog;
        if (contentLoadingDialog == null || !contentLoadingDialog.isShowing()) {
            return;
        }
        this.dialog.instantDismiss();
    }

    @Override // com.go.disney.disneycruise.app.about.PrivacyHelpListener
    public void onHelpClicked() {
        replaceFragment(PrivacyHelpFragment.newInstance(PrivacyHelpFragment.HELP_PAGE, true), R.id.container, true);
    }

    @Override // com.go.disney.disneycruise.app.about.PrivacyHelpListener
    public void onPrivacyClicked() {
        replaceFragment(PrivacyHelpFragment.newInstance(PrivacyHelpFragment.PRIVACY_PAGE, true), R.id.container, true);
    }
}
