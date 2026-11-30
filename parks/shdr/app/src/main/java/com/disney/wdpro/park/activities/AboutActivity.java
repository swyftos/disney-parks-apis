package com.disney.wdpro.park.activities;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.Toast;
import com.disney.wdpro.aligator.IntentNavigationEntry;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.fragments.AboutFragment;
import com.disney.wdpro.park.helpers.LegalNavigation;
import com.disney.wdpro.park.model.LegalEntry;
import com.disney.wdpro.profile_ui.ui.anim.SlidingUpAnimation;
import com.disney.wdpro.support.AppConfiguration;
import com.disney.wdpro.support.activities.SecondLevelActivity;
import com.fort.andjni.JniLib0;
import com.google.common.base.Joiner;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class AboutActivity extends SecondLevelActivity implements AboutFragment.AboutCallback {

    @Inject
    protected AppConfiguration appConfig;

    @Inject
    protected LegalNavigation legalNavigation;

    public static Intent createIntent(Context context) {
        return new Intent(context, (Class<?>) AboutActivity.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String deviceInfo() {
        return Joiner.on("\n").skipNulls().join(getString(R.string.about_email_app_name) + " " + getString(this.appConfig.getAppName()), getString(R.string.about_email_app_version) + " " + this.appConfig.getAppVersionName(), getString(R.string.about_email_os_version) + " " + Build.VERSION.RELEASE, getString(R.string.about_email_device_name) + " " + Build.MODEL);
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    public Navigator getNavigator() {
        return this.navigator;
    }

    @Override // com.disney.wdpro.park.fragments.AboutFragment.AboutCallback
    public void navigateToPrivacyAndLegalSubscreen(LegalEntry legalEntry) {
        this.legalNavigation.goToLegalDetail(this.navigator, legalEntry);
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        JniLib0.cV(AboutActivity.class, this, bundle, 39);
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, androidx.appcompat.app.AppCompatActivity
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i);
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.park.fragments.AboutFragment.AboutCallback
    public void onNavigateToEmailUsFeedBack() {
        Intent intent = new Intent("android.intent.action.SENDTO", Uri.fromParts("mailto", this.appConfig.getAppSupportEmailAddress(), null));
        intent.putExtra("android.intent.extra.SUBJECT", getString(R.string.about_email_feedback));
        intent.putExtra("android.intent.extra.TEXT", deviceInfo());
        if (getPackageManager().queryIntentActivities(intent, 65536).size() > 0) {
            ((IntentNavigationEntry.Builder) this.navigator.to(intent).withAnimations(new SlidingUpAnimation())).navigate();
        } else {
            Toast.makeText((Context) this, (CharSequence) getString(R.string.no_email_app_installed_tips), 0).show();
        }
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, com.disney.wdpro.commons.BaseActivity, androidx.fragment.app.FragmentActivity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.park.fragments.AboutFragment.AboutCallback
    public void onSecretSettingsClicked() {
        this.navigator.to(new Intent((Context) this, (Class<?>) SettingsActivity.class)).navigate();
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.disney.wdpro.support.activities.SecondLevelActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
