package com.disney.cruise.disneycruise.fragments;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.disney.cruise.disneycruise.DclApplication;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.activities.TroubleshootingQrActivity;
import com.disney.cruise.disneycruise.analytics.HelpPrivacyAnalytics;
import com.disney.cruise.disneycruise.analytics.HelpPrivacyMetricsAnalytics;
import com.disney.cruise.disneycruise.cache.VoyageData;
import com.disney.cruise.disneycruise.di.DclAppComponentProvider;
import com.disney.cruise.disneycruise.manager.RefreshManager;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.about.PrivacyHelpListener;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.dcl_vga.util.Utils;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.fcm.FcmTokenData;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.data.globaleagle.model.GlobalEagleRegistrationState;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.ui.globaleagle.GlobalEagleViewModel;
import com.go.disney.disneycruise.util.DateUtils;
import com.go.disney.disneycruise.util.SequenceDetector;

/* JADX INFO: loaded from: classes3.dex */
public abstract class AboutThisAppBaseFragment extends BaseFragment implements View.OnClickListener {
    private static final String TAG = AboutThisAppFragment.class.getSimpleName();
    private Intent appTroubleshootingQrIntent;
    private FcmTokenData fcmTokenData;
    private boolean fromWelcome;
    private GlobalEagleViewModel globalEagleViewModel;
    private HelpPrivacyAnalytics helpPrivacyAnalytics;
    private HelpPrivacyMetricsAnalytics helpPrivacyMetricsAnalytics;
    private PrivacyHelpListener privacyHelpListener;
    private View resetAppButton;
    private SequenceDetector sequenceDetector;
    private boolean shouldShowFooter;

    public static AboutThisAppFragment newInstance(boolean shouldShowFooter) {
        AboutThisAppFragment aboutThisAppFragment = new AboutThisAppFragment();
        Bundle bundle = new Bundle();
        bundle.putBoolean("should_show_footer", shouldShowFooter);
        aboutThisAppFragment.setArguments(bundle);
        return aboutThisAppFragment;
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) getActivity().getApplication()).getDclOnBoardCommonsComponent();
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) getActivity().getApplication()).getDclCommonsComponent();
        this.sequenceDetector = dclCommonsComponent.provideSequenceDetector();
        if (this.privacyHelpListener == null) {
            this.privacyHelpListener = (PrivacyHelpListener) requireActivity();
        }
        if (getArguments() != null) {
            this.shouldShowFooter = getArguments().getBoolean("should_show_footer");
        }
        Intent intent = new Intent(getActivity(), (Class<?>) TroubleshootingQrActivity.class);
        this.appTroubleshootingQrIntent = intent;
        intent.putExtra("troubleshootingQrFragmentIsInVoyage", true);
        this.fcmTokenData = dclCommonsComponent.provideFcmTokenData();
        this.helpPrivacyAnalytics = new HelpPrivacyAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.helpPrivacyMetricsAnalytics = new HelpPrivacyMetricsAnalytics(dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        this.globalEagleViewModel = (GlobalEagleViewModel) ViewModelProviders.of(this, dclOnBoardCommonsComponent.provideGlobalEagleViewModelFactory()).get(GlobalEagleViewModel.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_about_this_app, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        Bundle extras = getActivity().getIntent().getExtras();
        if (extras != null) {
            this.fromWelcome = extras.getBoolean("fromWelcome", false);
        }
        TextView textView = (TextView) view.findViewById(R$id.app_name);
        TextView textView2 = (TextView) view.findViewById(R$id.avenirTextView);
        TextView textView3 = (TextView) view.findViewById(R$id.version_voyage);
        TextView textView4 = (TextView) view.findViewById(R$id.last_update);
        final TextView textView5 = (TextView) view.findViewById(R$id.content);
        TextView textView6 = (TextView) view.findViewById(R$id.ccai_identifier);
        if (getContext() != null) {
            Utils utils = Utils.INSTANCE;
            textView6.setText(com.disney.cruise.disneycruise.utils.Utils.sha256(utils.getPartialCompanyKey(getContext()) + "/" + utils.getPartialCompanyUrl(getContext())));
        }
        this.resetAppButton = view.findViewById(R$id.reset_app_button);
        textView.setOnClickListener(this);
        textView3.setOnClickListener(this);
        textView2.setOnClickListener(this);
        if (this.fromWelcome) {
            textView3.setText(getString(R$string.aboutThisApp_app_version, "5.51.0"));
            textView4.setVisibility(8);
            textView5.setVisibility(8);
            this.resetAppButton.setVisibility(8);
        } else {
            textView3.setText(getString(com.disney.cruise.disneycruise.R$string.about_this_app_version_voyage, "5.51.0", VoyageData.getInstance().getVoyageNumber()));
            textView4.setText(getString(com.disney.cruise.disneycruise.R$string.about_this_app_last_update, DateUtils.getEasternTimeDateFormat("MMMM dd 'at' hh:mm a 'ET'").format(Long.valueOf(RefreshManager.getInstance().getLatestContentTime()))));
            textView5.setText(getString(com.disney.cruise.disneycruise.R$string.about_this_app_content_label, RefreshManager.getInstance().getLastUpdatedETag(), 0, TextUtils.isEmpty(this.fcmTokenData.getToken()) ? CoreConstants.Wrapper.Type.NONE : "Y"));
            if (GuestData.getInstance().isLoggedIn()) {
                this.resetAppButton.setVisibility(0);
                this.resetAppButton.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.AboutThisAppBaseFragment$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        this.f$0.lambda$onViewCreated$0(view2);
                    }
                });
            } else {
                this.resetAppButton.setVisibility(8);
            }
            this.globalEagleViewModel.getRegistrationStateLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.AboutThisAppBaseFragment$$ExternalSyntheticLambda1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.lambda$onViewCreated$1(textView5, (GlobalEagleRegistrationState) obj);
                }
            });
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(com.go.disney.disneycruise.R$id.layout_about_footer);
        constraintLayout.setVisibility(this.shouldShowFooter ? 0 : 8);
        TextView textView7 = (TextView) constraintLayout.findViewById(com.go.disney.disneycruise.R$id.text_help);
        TextView textView8 = (TextView) constraintLayout.findViewById(com.go.disney.disneycruise.R$id.text_privacy_legal);
        textView7.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.AboutThisAppBaseFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$2(view2);
            }
        });
        textView8.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.AboutThisAppBaseFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.lambda$onViewCreated$3(view2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0(View view) {
        showClearAppDataDialog();
        this.helpPrivacyAnalytics.trackResetApp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$1(TextView textView, GlobalEagleRegistrationState globalEagleRegistrationState) {
        if (globalEagleRegistrationState != null) {
            textView.setText(getString(com.disney.cruise.disneycruise.R$string.about_this_app_content_label, RefreshManager.getInstance().getLastUpdatedETag(), Integer.valueOf(globalEagleRegistrationState.ordinal()), TextUtils.isEmpty(this.fcmTokenData.getToken()) ? CoreConstants.Wrapper.Type.NONE : "Y"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$2(View view) {
        this.privacyHelpListener.onHelpClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$3(View view) {
        this.privacyHelpListener.onPrivacyClicked();
    }

    private void showClearAppDataDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(getContext());
        builder.setTitle(getString(com.disney.cruise.disneycruise.R$string.wipe_data_title));
        builder.setMessage(getString(com.disney.cruise.disneycruise.R$string.wipe_data_message));
        builder.setPositiveButton(com.disney.cruise.disneycruise.R$string.wipe_data_confirmation_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.AboutThisAppBaseFragment$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showClearAppDataDialog$4(dialogInterface, i);
            }
        });
        builder.setNegativeButton(R$string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.AboutThisAppBaseFragment$$ExternalSyntheticLambda5
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showClearAppDataDialog$5(dialogInterface, i);
            }
        });
        builder.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showClearAppDataDialog$4(DialogInterface dialogInterface, int i) {
        this.helpPrivacyAnalytics.trackResetAppResetApp();
        try {
            ((DclAppComponentProvider) requireActivity().getApplication()).getDclAppComponent().provideMagicBLEEventLogger().logBroadcastStoppedAfterReset();
        } catch (Exception unused) {
        }
        DclApplication.getInstance().logOutGuest();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showClearAppDataDialog$5(DialogInterface dialogInterface, int i) {
        this.helpPrivacyAnalytics.trackResetAppCancel();
    }

    public void onMinorDeactivated() {
        this.resetAppButton.setVisibility(8);
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
        this.helpPrivacyAnalytics.trackAboutThisAppState();
        this.helpPrivacyMetricsAnalytics.trackAboutThisAppState(TAG);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() == R$id.app_name) {
            this.sequenceDetector.step1();
        } else if (v.getId() == R$id.version_voyage) {
            this.sequenceDetector.step2();
        } else {
            this.sequenceDetector.step3();
        }
        if (this.sequenceDetector.isValid()) {
            startSecondLevelActivity(this.appTroubleshootingQrIntent);
        }
    }
}
