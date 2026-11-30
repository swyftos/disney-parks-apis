package com.disney.wdpro.park.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.disney.wdpro.aligator.Navigator;
import com.disney.wdpro.commons.BaseFragment;
import com.disney.wdpro.commons.utils.SharedPreferenceUtility;
import com.disney.wdpro.park.ParkApplication;
import com.disney.wdpro.park.ParkLibComponentProvider;
import com.disney.wdpro.park.R;
import com.disney.wdpro.park.activities.AboutActivity;
import com.disney.wdpro.park.dashboard.models.LicenseItem;
import com.disney.wdpro.park.helpers.LegalNavigation;
import com.disney.wdpro.park.model.LegalEntry;
import com.disney.wdpro.support.accessibility.ContentDescriptionBuilder;
import com.disney.wdpro.support.views.DebouncedOnClickListener;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.sensorsdata.analytics.android.autotrack.aop.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@NBSInstrumented
public class AboutFragment extends BaseFragment {
    private static final String SECRET_SETTINGS_KEY = "secret_key";
    private static final int UNLOCK_SECRET_COUNT = 10;
    private AboutCallback aboutCallback;

    @Inject
    @Named("AboutLegalEntries")
    List<LegalEntry> aboutLegalEntries;
    private View aboutLogo;
    private boolean isSecretSettingsUnlocked;

    @Inject
    LicenseItem licenseItem;

    @Inject
    protected LegalNavigation licenseNavigation;
    private short secretSettingsCount;

    /* JADX INFO: renamed from: com.disney.wdpro.park.fragments.AboutFragment$8, reason: invalid class name */
    static /* synthetic */ class AnonymousClass8 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$park$fragments$AboutFragment$LICENSE;

        static {
            int[] iArr = new int[LICENSE.values().length];
            $SwitchMap$com$disney$wdpro$park$fragments$AboutFragment$LICENSE = iArr;
            try {
                iArr[LICENSE.RECORD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$park$fragments$AboutFragment$LICENSE[LICENSE.INTERNET_RECORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$disney$wdpro$park$fragments$AboutFragment$LICENSE[LICENSE.E_COMMERCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface AboutCallback {
        void navigateToPrivacyAndLegalSubscreen(LegalEntry legalEntry);

        void onNavigateToEmailUsFeedBack();

        void onSecretSettingsClicked();
    }

    public enum LICENSE {
        RECORD,
        INTERNET_RECORD,
        E_COMMERCE
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void goToLink(LICENSE license) {
        Navigator navigator;
        LegalEntry icpRecordEntry;
        AboutActivity aboutActivity = (AboutActivity) getActivity();
        if (aboutActivity == null || (navigator = aboutActivity.getNavigator()) == null) {
            return;
        }
        int i = AnonymousClass8.$SwitchMap$com$disney$wdpro$park$fragments$AboutFragment$LICENSE[license.ordinal()];
        if (i == 1) {
            icpRecordEntry = this.licenseItem.getIcpRecordEntry();
        } else if (i != 2) {
            icpRecordEntry = i != 3 ? null : this.licenseItem.getECommerceLicenseEntry();
        } else {
            icpRecordEntry = this.licenseItem.getPublicInternetRecordEntry();
        }
        if (icpRecordEntry != null) {
            this.licenseNavigation.goToLegalDetail(navigator, icpRecordEntry);
        }
    }

    @Override // com.disney.wdpro.commons.BaseFragment
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public /* bridge */ /* synthetic */ CreationExtras getDefaultViewModelCreationExtras() {
        return super.getDefaultViewModelCreationExtras();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.aboutCallback = (AboutCallback) activity;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.isSecretSettingsUnlocked = SharedPreferenceUtility.getBoolean(getActivity(), SECRET_SETTINGS_KEY, false);
        ((ParkLibComponentProvider) getActivity().getApplication()).getParkLibComponent().inject(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, viewGroup);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_about, viewGroup, false);
        ((TextView) viewInflate.findViewById(com.disney.wdpro.support.R.id.txt_screen_name)).setText(R.string.about_about_header);
        ((Button) viewInflate.findViewById(R.id.btn_email_us)).setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.AboutFragment.1
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                AboutFragment.this.aboutCallback.onNavigateToEmailUsFeedBack();
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        ((TextView) viewInflate.findViewById(R.id.about_hotline)).setMovementMethod(LinkMovementMethod.getInstance());
        View viewFindViewById = viewInflate.findViewById(R.id.about_logo);
        this.aboutLogo = viewFindViewById;
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.AboutFragment.2
            @Override // android.view.View.OnClickListener
            @SensorsDataInstrumented
            public void onClick(View view) {
                NBSActionInstrumentation.onClickEventEnter(view);
                AboutFragment aboutFragment = AboutFragment.this;
                aboutFragment.secretSettingsCount = (short) (aboutFragment.secretSettingsCount + 1);
                if (AboutFragment.this.secretSettingsCount == 10) {
                    AboutFragment.this.isSecretSettingsUnlocked = true;
                    SharedPreferenceUtility.putBoolean(AboutFragment.this.getActivity(), AboutFragment.SECRET_SETTINGS_KEY, true);
                }
                if (AboutFragment.this.isSecretSettingsUnlocked) {
                    AboutFragment.this.aboutLogo.setClickable(false);
                    AboutFragment.this.aboutCallback.onSecretSettingsClicked();
                }
                SensorsDataAutoTrackHelper.trackViewOnClick(view);
                NBSActionInstrumentation.onClickEventExit();
            }
        });
        TextView textView = (TextView) viewInflate.findViewById(R.id.txt_version_build_info);
        ParkApplication parkApplication = (ParkApplication) getActivity().getApplication();
        textView.setText(getString(R.string.about_version_name) + parkApplication.getVersionName() + "\n" + getString(R.string.about_build_name) + parkApplication.getBuildNumber() + " " + getString(R.string.about_build_number) + parkApplication.getVersionCode());
        viewInflate.findViewById(R.id.disneyland_version_layout).setContentDescription(new ContentDescriptionBuilder(getContext()).append(R.string.about_app_name_trademark).appendWithSeparator(R.string.about_version_name).append(textView.getText().toString()).appendWithSeparator(R.string.about_copyright).toString());
        ViewGroup viewGroup2 = (LinearLayout) viewInflate.findViewById(R.id.about_legal_elements);
        for (final LegalEntry legalEntry : this.aboutLegalEntries) {
            TextView textView2 = (TextView) layoutInflater.inflate(R.layout.about_legal_element, viewGroup2, false);
            textView2.setText(legalEntry.getTitleResourceId());
            viewGroup2.addView(textView2);
            textView2.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.park.fragments.AboutFragment.3
                @Override // android.view.View.OnClickListener
                @SensorsDataInstrumented
                public void onClick(View view) {
                    NBSActionInstrumentation.onClickEventEnter(view);
                    AboutFragment.this.aboutCallback.navigateToPrivacyAndLegalSubscreen(legalEntry);
                    SensorsDataAutoTrackHelper.trackViewOnClick(view);
                    NBSActionInstrumentation.onClickEventExit();
                }
            });
            textView2.setContentDescription(new ContentDescriptionBuilder(getContext()).append(legalEntry.getTitleResourceId()).appendWithSeparator(R.string.link_accessibility).toString());
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(com.disney.wdpro.support.R.id.back_imageview);
        imageView.setVisibility(0);
        long j = 1500;
        imageView.setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.park.fragments.AboutFragment.4
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                AboutFragment.this.getActivity().finish();
            }
        });
        ((TextView) viewInflate.findViewById(com.disney.wdpro.support.R.id.licenseRecordTextView)).setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.park.fragments.AboutFragment.5
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                AboutFragment.this.goToLink(LICENSE.RECORD);
            }
        });
        ((TextView) viewInflate.findViewById(com.disney.wdpro.support.R.id.public_internet_record_text_view)).setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.park.fragments.AboutFragment.6
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                AboutFragment.this.goToLink(LICENSE.INTERNET_RECORD);
            }
        });
        ((TextView) viewInflate.findViewById(com.disney.wdpro.support.R.id.e_commerce_license_text_view)).setOnClickListener(new DebouncedOnClickListener(j) { // from class: com.disney.wdpro.park.fragments.AboutFragment.7
            @Override // com.disney.wdpro.support.views.DebouncedOnClickListener
            public void onDebouncedClick(View view) {
                AboutFragment.this.goToLink(LICENSE.E_COMMERCE);
            }
        });
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // com.disney.wdpro.commons.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        this.aboutLogo.setClickable(true);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
