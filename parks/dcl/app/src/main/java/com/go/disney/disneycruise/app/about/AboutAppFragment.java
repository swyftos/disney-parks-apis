package com.go.disney.disneycruise.app.about;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.go.disney.disneycruise.R$id;
import com.go.disney.disneycruise.R$layout;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.analytics.AdobeAnalyticsHelper;
import com.go.disney.disneycruise.app.DclFragment;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.util.SequenceDetector;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes5.dex */
public class AboutAppFragment extends DclFragment implements View.OnClickListener {

    @Inject
    AdobeAnalyticsHelper adobeAnalyticsHelper;

    @Inject
    ParkAppConfiguration appConfiguration;

    @Inject
    @Named("AppSettingsIntent")
    Intent appSettingsIntent;

    @Inject
    @Named("AppTroubleshootingQrIntent")
    Intent appTroubleshootingQrIntent;

    @Inject
    FcmTokenData fcmTokenData;
    private String mAppState;
    private PrivacyHelpListener privacyHelpListener;

    @Inject
    SequenceDetector sequenceDetector;
    private boolean shouldShowFooter;

    @Override // com.go.disney.disneycruise.app.DclFragment
    public void onNetworkConnectivityLost() {
    }

    public static AboutAppFragment newInstance(String str, boolean z) {
        AboutAppFragment aboutAppFragment = new AboutAppFragment();
        Bundle bundle = new Bundle();
        bundle.putString("appstate", str);
        bundle.putBoolean("should_show_footer", z);
        aboutAppFragment.setArguments(bundle);
        return aboutAppFragment;
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((DclCommonsComponentProvider) getActivity().getApplication()).getDclCommonsComponent().inject(this);
        if (this.privacyHelpListener == null) {
            this.privacyHelpListener = (PrivacyHelpListener) requireActivity();
        }
        if (getArguments() != null) {
            this.mAppState = getArguments().getString("appstate");
            this.shouldShowFooter = getArguments().getBoolean("should_show_footer");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R$layout.fragment_about_app, viewGroup, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        ((ImageView) view.findViewById(R$id.appLogoImageView)).setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.app.about.AboutAppFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$0(view2);
            }
        });
        TextView textView = (TextView) view.findViewById(R$id.app_name_commons);
        TextView textView2 = (TextView) view.findViewById(R$id.copyright_commons);
        TextView textView3 = (TextView) view.findViewById(R$id.appVersionTextView);
        textView3.setText(getString(R$string.aboutThisApp_app_version, this.appConfiguration.getAppVersionName()));
        textView3.setOnClickListener(this);
        textView.setOnClickListener(this);
        textView2.setOnClickListener(this);
        ((TextView) view.findViewById(R$id.pntIndicatorTextView)).setText(this.fcmTokenData.getToken().equals("") ? "_N" : "_Y");
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R$id.layout_about_footer);
        constraintLayout.setVisibility(this.shouldShowFooter ? 0 : 8);
        TextView textView4 = (TextView) constraintLayout.findViewById(R$id.text_help);
        TextView textView5 = (TextView) constraintLayout.findViewById(R$id.text_privacy_legal);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.app.about.AboutAppFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$1(view2);
            }
        });
        textView5.setOnClickListener(new View.OnClickListener() { // from class: com.go.disney.disneycruise.app.about.AboutAppFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$2(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        if (this.appSettingsIntent.resolveActivity(requireActivity().getPackageManager()) != null) {
            startSecondLevelActivity(this.appSettingsIntent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(View view) {
        this.privacyHelpListener.onHelpClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(View view) {
        this.privacyHelpListener.onPrivacyClicked();
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.adobeAnalyticsHelper.newAnalytics().addContextData("appstate", this.mAppState).trackState("content/helpcenter/aboutapp");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R$id.app_name_commons) {
            this.sequenceDetector.step1();
        } else if (id == R$id.appVersionTextView) {
            this.sequenceDetector.step2();
        } else {
            this.sequenceDetector.step3();
        }
        if (this.sequenceDetector.isValid()) {
            startActivity(this.appTroubleshootingQrIntent);
        }
    }
}
