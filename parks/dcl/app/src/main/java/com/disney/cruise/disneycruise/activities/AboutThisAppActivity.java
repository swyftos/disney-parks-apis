package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.disney.cruise.disneycruise.fragments.AboutThisAppBaseFragment;
import com.disney.cruise.disneycruise.fragments.AboutThisAppFragment;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.about.PrivacyHelpListener;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.fragment.PrivacyHelpFragment;

/* JADX INFO: loaded from: classes3.dex */
public class AboutThisAppActivity extends DclActivity implements OnMinorDeactivatedListener, PrivacyHelpListener {
    private AboutThisAppFragment aboutThisAppFragment;

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        this.aboutThisAppFragment = AboutThisAppBaseFragment.newInstance(extras != null ? extras.getBoolean("should_show_footer", false) : false);
        updateTitle(getString(R$string.aboutThisApp_header_text));
        addFragment(this.aboutThisAppFragment);
    }

    @Override // com.disney.cruise.disneycruise.activities.OnMinorDeactivatedListener
    public void onMinorDeactivated() {
        this.aboutThisAppFragment.onMinorDeactivated();
    }

    private void updateNavigationButton(boolean visibility) {
        getHeaderView().getUpNavigationButton().setVisibility(visibility ? 0 : 8);
    }

    @Override // com.go.disney.disneycruise.app.about.PrivacyHelpListener
    public void onHelpClicked() {
        replaceFragment(PrivacyHelpFragment.newInstance(PrivacyHelpFragment.HELP_PAGE, false), true);
        updateNavigationButton(false);
        updateTitle(getString(R.string.help_about));
        getHeaderView().focusTitleInAccessibilityMode();
    }

    @Override // com.go.disney.disneycruise.app.about.PrivacyHelpListener
    public void onPrivacyClicked() {
        replaceFragment(PrivacyHelpFragment.newInstance(PrivacyHelpFragment.PRIVACY_PAGE, false), true);
        updateNavigationButton(false);
        updateTitle(getString(R$string.dcl_privacy_legal));
        getHeaderView().focusTitleInAccessibilityMode();
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.p001activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (getSupportFragmentManager().findFragmentById(R$id.fragment_container) instanceof AboutThisAppFragment) {
            updateNavigationButton(true);
            updateTitle(getString(R$string.aboutThisApp_header_text));
        }
    }
}
