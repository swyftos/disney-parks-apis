package com.go.disney.disneycruise.onboard.pin.ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.onboard.app.DclOnBoardActivity;
import com.go.disney.disneycruise.onboard.pin.data.analytics.PinAnalytics;
import com.go.disney.disneycruise.onboard.pin.data.model.PinFlowType;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider;
import javax.inject.Inject;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PinResetActivity extends DclOnBoardActivity implements PinResetLandingFragment.OnInteractionListener, PinCreationFragment.OnPinCreatedListener {
    private static final String IS_CONFIRMATION = "IsConfirmation";

    @Inject
    public PinAnalytics pinAnalytics;

    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.app.DclOnBoardActivity, com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        applyWhiteStatusBar();
        applyTopSystemBarInset();
        ((DclOnBoardPinComponentProvider) getApplication()).getDclOnboardPinComponent().inject(this);
        if (getIntent().getExtras() != null && getIntent().getExtras().containsKey(IS_CONFIRMATION)) {
            addFragment(PinCreationFragment.newInstance(PinFlowType.RESET_FLOW));
        } else {
            addFragment(new PinResetLandingFragment());
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.go.disney.disneycruise.app.DclActivity
    public void onDismissButtonPressed() throws NoWhenBranchMatchedException {
        if (!(getCurrentFragment() instanceof PinResetConfirmationFragment)) {
            this.pinAnalytics.trackDismissAction(PinFlowType.RESET_FLOW);
        }
        super.onDismissButtonPressed();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.go.disney.disneycruise.onboard.pin.ui.PinResetLandingFragment.OnInteractionListener
    public void onResetButtonClicked() {
        Intent intent = new Intent((Context) this, (Class<?>) PinResetActivity.class);
        intent.putExtra(IS_CONFIRMATION, true);
        startSecondLevelActivity(intent);
    }

    @Override // com.go.disney.disneycruise.onboard.pin.ui.PinCreationFragment.OnPinCreatedListener
    public void onPinCreated() {
        replaceFragment(new PinResetConfirmationFragment(), false);
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity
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
