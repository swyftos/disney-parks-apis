package com.disney.cruise.disneycruise.activities;

import android.os.Bundle;
import com.disney.cruise.disneycruise.fragments.AboutThisAppBaseFragment;
import com.disney.cruise.disneycruise.fragments.AboutThisAppFragment;
import com.go.disney.disneycruise.R;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.about.PrivacyHelpListener;
import com.go.disney.disneycruise.athome.fragment.PrivacyHelpFragment;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AboutThisAppActivity extends DclActivity implements OnMinorDeactivatedListener, PrivacyHelpListener {
    private AboutThisAppFragment aboutThisAppFragment;

    /* JADX WARN: Multi-variable type inference failed */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        applyAboutThisAppSystemBars();
        Bundle extras = getIntent().getExtras();
        this.aboutThisAppFragment = AboutThisAppBaseFragment.newInstance(extras != null ? extras.getBoolean("should_show_footer", false) : false);
        updateTitle(getString(R.string.aboutThisApp_header_text));
        addFragment(this.aboutThisAppFragment);
    }

    protected void onResume() {
        super/*com.go.disney.disneycruise.app.navigation.DclBaseActivity*/.onResume();
        applyAboutThisAppSystemBars();
    }

    private void applyAboutThisAppSystemBars() {
        applyStackSystemBars(R.color.polaris_primary_dark_grey);
        setDarkStatusBarMode();
    }

    @Override // com.disney.cruise.disneycruise.activities.OnMinorDeactivatedListener
    public void onMinorDeactivated() {
        this.aboutThisAppFragment.onMinorDeactivated();
    }

    private void updateNavigationButton(boolean visibility) {
        getHeaderView().getUpNavigationButton().setVisibility(visibility ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onHelpClicked() {
        replaceFragment(PrivacyHelpFragment.newInstance("help_about", false), true);
        updateNavigationButton(false);
        updateTitle(getString(com.go.disney.disneycruise.athome.R.string.help_about));
        getHeaderView().focusTitleInAccessibilityMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onPrivacyClicked() {
        replaceFragment(PrivacyHelpFragment.newInstance("privacy_legal", false), true);
        updateNavigationButton(false);
        updateTitle(getString(R.string.dcl_privacy_legal));
        getHeaderView().focusTitleInAccessibilityMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBackPressed() {
        super.onBackPressed();
        if (getSupportFragmentManager().findFragmentById(R.id.fragment_container) instanceof AboutThisAppFragment) {
            updateNavigationButton(true);
            updateTitle(getString(R.string.aboutThisApp_header_text));
        }
    }
}
