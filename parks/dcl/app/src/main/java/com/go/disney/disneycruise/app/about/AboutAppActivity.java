package com.go.disney.disneycruise.app.about;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.navigation.DclBaseActivity;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes5.dex */
public class AboutAppActivity extends DclActivity implements PrivacyHelpListener {

    @Inject
    @Named("HelpFragment")
    Fragment helpFragment;

    @Inject
    @Named("PrivacyFragment")
    Fragment privacyFragment;

    @Override // com.go.disney.disneycruise.app.DclActivity
    protected boolean shouldOverrideTheme() {
        return false;
    }

    /* JADX WARN: Type inference failed for: r3v8, types: [com.disney.wdpro.aligator.IntentNavigationEntry] */
    public static IntentNavigationEntry getNavigationEntry(Context context) {
        Intent intent = new Intent(context, (Class<?>) AboutAppActivity.class);
        intent.putExtra("appstate", "FLUTTER_STATE");
        intent.putExtra("should_show_footer", false);
        intent.putExtra(DclBaseActivity.EXTRA_LEVEL_2_FLAG, true);
        return new IntentNavigationEntry.Builder(intent).clearTop().withAnimations(new NavigationEntry.CustomAnimations(R$anim.pull_up_from_bottom, R$anim.do_nothing)).build2();
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.fragment.app.FragmentActivity, androidx.p001activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((DclCommonsComponentProvider) getApplication()).getDclCommonsComponent().inject(this);
        String stringExtra = getIntent().getStringExtra("appstate");
        boolean booleanExtra = getIntent().getBooleanExtra("should_show_footer", true);
        setupHeader(getString(R$string.aboutThisApp_header_text));
        addFragment(AboutAppFragment.newInstance(stringExtra, booleanExtra));
    }

    private void updateNavigationButton(boolean z) {
        getHeaderView().getUpNavigationButton().setVisibility(z ? 0 : 8);
    }

    @Override // androidx.p001activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // com.go.disney.disneycruise.app.about.PrivacyHelpListener
    public void onHelpClicked() {
        replaceFragment(this.helpFragment, true);
        updateNavigationButton(false);
        updateTitle(getString(R$string.about_this_app_help_about));
        getHeaderView().focusTitleInAccessibilityMode();
    }

    @Override // com.go.disney.disneycruise.app.about.PrivacyHelpListener
    public void onPrivacyClicked() {
        replaceFragment(this.privacyFragment, true);
        updateNavigationButton(false);
        updateTitle(getString(R$string.dcl_privacy_legal));
        getHeaderView().focusTitleInAccessibilityMode();
    }

    @Override // com.go.disney.disneycruise.app.DclActivity, com.go.disney.disneycruise.app.navigation.DclBaseActivity, androidx.p001activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (getSupportFragmentManager().findFragmentById(R$id.fragment_container) instanceof AboutAppFragment) {
            updateNavigationButton(true);
            updateTitle(getString(R$string.aboutThisApp_header_text));
        }
    }
}
