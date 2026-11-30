package com.go.disney.disneycruise.onboard.pin.ui;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.data.model.PinFlowType;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes5.dex */
public class PinResetActivity extends DclOnBoardActivity implements PinResetLandingFragment.OnInteractionListener, PinCreationFragment.OnPinCreatedListener {
    private static final String IS_CONFIRMATION = "IsConfirmation";

    @Inject
    public PinAnalytics pinAnalytics;

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.disney.wdpro.commons.navigation.NavigationExecutor
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((DclOnBoardPinComponentProvider) getApplication()).getDclOnboardPinComponent().inject(this);
        if (getIntent().getExtras() != null && getIntent().getExtras().containsKey(IS_CONFIRMATION)) {
            addFragment(PinCreationFragment.newInstance(PinFlowType.RESET_FLOW));
        } else {
            addFragment(new PinResetLandingFragment());
        }
    }

    @Override // com.go.disney.disneycruise.app.DclActivity
    public void onDismissButtonPressed() {
        if (!(getCurrentFragment() instanceof PinResetConfirmationFragment)) {
            this.pinAnalytics.trackDismissAction(PinFlowType.RESET_FLOW);
        }
        super.onDismissButtonPressed();
    }

    @Override // com.go.disney.disneycruise.onboard.pin.ui.PinResetLandingFragment.OnInteractionListener
    public void onResetButtonClicked() {
        Intent intent = new Intent(this, (Class<?>) PinResetActivity.class);
        intent.putExtra(IS_CONFIRMATION, true);
        startSecondLevelActivity(intent);
    }

    @Override // com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment.OnPinCreatedListener
    public void onPinCreated() {
        replaceFragment(new PinResetConfirmationFragment(), false);
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.p001activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Fragment currentFragment = getCurrentFragment();
        if (currentFragment instanceof PinResetConfirmationFragment) {
            finish();
            return;
        }
        if (currentFragment instanceof PinCreationFragment) {
            this.pinAnalytics.trackBackButtonAction();
        }
        super.onBackPressed();
    }

    private Fragment getCurrentFragment() {
        return getSupportFragmentManager().findFragmentById(R$id.fragment_container);
    }
}
