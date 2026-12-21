package com.go.disney.disneycruise.athome.fragment;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.R$string;
import com.go.disney.disneycruise.app.DclActivity;
import com.go.disney.disneycruise.app.about.AboutAppActivity;
import com.go.disney.disneycruise.athome.AtHomeComponentProvider;
import com.go.disney.disneycruise.athome.R;
import com.go.disney.disneycruise.athome.activity.AtHomeFoundationBaseActivity;
import com.go.disney.disneycruise.athome.activity.AtHomeStackBaseActivity;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.Utils;
import com.go.disney.disneycruise.athome.views.CloseHeaderView;
import com.go.disney.disneycruise.di.DclCommonsComponent;
import com.go.disney.disneycruise.di.DclCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.util.OneTrustHelper;
import com.go.disney.disneycruise.util.OneTrustListener;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class PrivacyHelpFragment extends AtHomeBaseFragment implements View.OnClickListener, OneTrustListener {
    public static final String HELP_PAGE = "help_about";
    public static final String PAGE = "page_name";
    public static final String PRIVACY_PAGE = "privacy_legal";
    public static final String SHOULD_SHOW_ABOUT_APP = "shouldShowAboutApp";
    public static final String TITLE = "page_title";
    private OneTrustHelper oneTrustHelper;
    private RemoteConfig remoteConfig;
    private boolean shouldShowAboutApp;

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public /* bridge */ /* synthetic */ void navigate(String str) {
        super.navigate(str);
    }

    public static PrivacyHelpFragment newInstance(String page, boolean shouldShowAboutApp) {
        Bundle bundle = new Bundle();
        bundle.putString(PAGE, page);
        bundle.putBoolean(SHOULD_SHOW_ABOUT_APP, shouldShowAboutApp);
        PrivacyHelpFragment privacyHelpFragment = new PrivacyHelpFragment();
        privacyHelpFragment.setArguments(bundle);
        return privacyHelpFragment;
    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_privacy_help, container, false);
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment, com.go.disney.disneycruise.app.DclFragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        CloseHeaderView closeHeaderView = (CloseHeaderView) view.findViewById(R.id.toolbar);
        closeHeaderView.findViewById(R.id.header_left_icon).setVisibility(8);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.view_items);
        closeHeaderView.focusTitleInAccessibilityMode();
        DclCommonsComponent dclCommonsComponent = ((DclCommonsComponentProvider) requireActivity().getApplication()).getDclCommonsComponent();
        dclCommonsComponent.provideApplicationConfiguration();
        this.remoteConfig = ((AtHomeComponentProvider) requireActivity().getApplication()).getAtHomeComponent().provideRemoteConfig();
        if (isDoNotSellOptionEnabled()) {
            OneTrustHelper oneTrustHelperProvideOneTrustHelper = dclCommonsComponent.provideOneTrustHelper();
            this.oneTrustHelper = oneTrustHelperProvideOneTrustHelper;
            oneTrustHelperProvideOneTrustHelper.registerEventListener(requireActivity());
        }
        if (getArguments() != null) {
            boolean z = getArguments().getBoolean(SHOULD_SHOW_ABOUT_APP);
            this.shouldShowAboutApp = z;
            if (!z) {
                closeHeaderView.setVisibility(8);
            }
            if (PRIVACY_PAGE.equalsIgnoreCase(getArguments().getString(PAGE))) {
                closeHeaderView.setHeaderTitle(getString(R$string.dcl_privacy_legal));
                populateViews(linearLayout, getPrivacyLegalItems());
            } else if (HELP_PAGE.equalsIgnoreCase(getArguments().getString(PAGE))) {
                closeHeaderView.setHeaderTitle(getString(R.string.help_about));
                populateViews(linearLayout, getHelpAboutItems());
            }
        }
    }

    private void populateViews(LinearLayout view, Map<Integer, String> items) {
        view.removeAllViews();
        for (Map.Entry<Integer, String> entry : items.entrySet()) {
            view.addView(getRecordView(entry.getKey(), entry.getValue()));
        }
    }

    private LinkedHashMap<Integer, String> getPrivacyLegalItems() {
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put(Integer.valueOf(R.id.terms_n_conditions), getString(R.string.terms_of_use));
        linkedHashMap.put(Integer.valueOf(R.id.privacy_policy), getString(R.string.privacy_policy));
        linkedHashMap.put(Integer.valueOf(R.id.my_info), getString(R.string.my_info));
        linkedHashMap.put(Integer.valueOf(R.id.us_states_privacy), getString(R.string.us_state_privacy));
        linkedHashMap.put(Integer.valueOf(R.id.children_privacy), getString(R.string.children_privacy));
        return linkedHashMap;
    }

    private boolean isDoNotSellOptionEnabled() {
        if (this.athomeConfigPreference.isSellOrShareMyPersonalInformationEnabled()) {
            return true;
        }
        RemoteConfig remoteConfig = this.remoteConfig;
        return remoteConfig != null && remoteConfig.isDoNotSellMyInfoEnabled();
    }

    private boolean isPrivacyChoicesToggleOn() {
        if (this.athomeConfigPreference.isSellOrShareMyPersonalInformationEnabled()) {
            return true;
        }
        RemoteConfig remoteConfig = this.remoteConfig;
        return remoteConfig != null && remoteConfig.isDoNotSellMyPersonalInformation();
    }

    private LinkedHashMap<Integer, String> getHelpAboutItems() {
        LinkedHashMap<Integer, String> linkedHashMap = new LinkedHashMap<>();
        if (this.shouldShowAboutApp) {
            linkedHashMap.put(Integer.valueOf(R.id.about_app), getString(R.string.about_app));
        }
        linkedHashMap.put(Integer.valueOf(R.id.guest_services), getString(R.string.guest_services));
        linkedHashMap.put(Integer.valueOf(R.id.navigator_app), getString(R.string.navigator_app));
        if (this.athomeConfigPreference.isMagicBandFeatureEnabled()) {
            linkedHashMap.put(Integer.valueOf(R.id.magic_bands), getString(R.string.magic_bands));
        }
        return linkedHashMap;
    }

    private View getRecordView(Integer id, String text) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.link_textview, (ViewGroup) null, false);
        TextView textView = (TextView) viewInflate.findViewById(R.id.text);
        textView.setId(id.intValue());
        textView.setText(text);
        textView.setContentDescription(String.format("%s %s", text, getString(R.string.button)));
        textView.setOnClickListener(this);
        return viewInflate;
    }

    @Override // com.go.disney.disneycruise.util.OneTrustListener
    public void onMessage(String text) {
        hideContentLoadingDialog();
        if (text == null || !text.equals(getString(R$string.sdk_not_initialized))) {
            return;
        }
        showGeneralServiceErrorBanner();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws NoWhenBranchMatchedException {
        if (view.getId() == R.id.about_app && (getActivity() instanceof AtHomeFoundationBaseActivity)) {
            Intent intent = new Intent((Context) getActivity(), (Class<?>) AboutAppActivity.class);
            intent.putExtra("appstate", AnalyticsConstants.APP_STATE_AT_HOME);
            intent.putExtra("should_show_footer", false);
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.HELP_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.ABOUT_ACTION);
            getActivity().startSecondLevelActivityForResult(intent, -1);
            return;
        }
        if (view.getId() == R.id.about_app && (getActivity() instanceof AtHomeStackBaseActivity)) {
            Intent intent2 = new Intent((Context) getActivity(), (Class<?>) AboutAppActivity.class);
            intent2.putExtra("appstate", AnalyticsConstants.APP_STATE_AT_HOME);
            intent2.putExtra("should_show_footer", false);
            getActivity().startSecondLevelActivityForResult(intent2, 1);
            return;
        }
        if (view.getId() == R.id.about_app && (getActivity() instanceof DclActivity)) {
            Intent intent3 = new Intent((Context) getActivity(), (Class<?>) AboutAppActivity.class);
            intent3.putExtra("should_show_footer", false);
            getActivity().startSecondLevelActivityForResult(intent3, 1);
            return;
        }
        if (view.getId() == R.id.my_info && isDoNotSellOptionEnabled()) {
            if (isPrivacyChoicesToggleOn()) {
                if (this.oneTrustHelper == null) {
                    OneTrustHelper oneTrustHelperProvideOneTrustHelper = ((DclCommonsComponentProvider) requireActivity().getApplication()).getDclCommonsComponent().provideOneTrustHelper();
                    this.oneTrustHelper = oneTrustHelperProvideOneTrustHelper;
                    oneTrustHelperProvideOneTrustHelper.registerEventListener(requireActivity());
                }
                this.oneTrustHelper.showBanner(requireActivity(), this);
                return;
            }
            String url = getUrl(view.getId());
            if (url != null) {
                Utils.openInBrowserDialog(url, requireContext());
                return;
            }
            return;
        }
        if (view.getId() == R.id.magic_bands) {
            String url2 = getUrl(view.getId());
            if (url2 != null) {
                showMagicBandsExternalURLDialog(url2);
                return;
            }
            return;
        }
        String url3 = getUrl(view.getId());
        if (url3 != null) {
            Utils.openInBrowserDialog(url3, requireContext());
        }
    }

    private void showMagicBandsExternalURLDialog(final String url) {
        new AlertDialog.Builder(requireContext()).setMessage(getString(R.string.open_in_browser)).setPositiveButton(com.disney.wdpro.R.string.dialog_button_ok, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.PrivacyHelpFragment$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showMagicBandsExternalURLDialog$0(url, dialogInterface, i);
            }
        }).setNegativeButton(R$string.dialog_cancel_button, new DialogInterface.OnClickListener() { // from class: com.go.disney.disneycruise.athome.fragment.PrivacyHelpFragment$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.lambda$showMagicBandsExternalURLDialog$1(dialogInterface, i);
            }
        }).setCancelable(false).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMagicBandsExternalURLDialog$0(String str, DialogInterface dialogInterface, int i) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.HELP_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.MAGICBANDS_FAQ_YES_ACTION);
        openMagicBandsFAQInBrowser(str, requireContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showMagicBandsExternalURLDialog$1(DialogInterface dialogInterface, int i) {
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.HELP_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.MAGICBANDS_FAQ_CANCEL_ACTION);
        dialogInterface.dismiss();
    }

    private void openMagicBandsFAQInBrowser(String url, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            context.startActivity(intent);
        }
    }

    private String getUrl(int id) {
        if (id == R.id.privacy_policy) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PRIVACY_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PRIVACY_POLICY_ACTION);
            return this.athomeConfigPreference.getFeaturePrivacyPolicyUrl();
        }
        if (id == R.id.terms_n_conditions) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PRIVACY_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PRIVACY_TERMS_OF_USE_ACTION);
            return this.athomeConfigPreference.getFeatureTermsOfUseUrl();
        }
        if (id == R.id.my_info) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PRIVACY_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PRIVACY_MY_INFO);
            return this.athomeConfigPreference.getFeatureDoNotSellMyPersonalInformationUrl();
        }
        if (id == R.id.us_states_privacy) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PRIVACY_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PRIVACY_CALIFORNIA);
            return this.athomeConfigPreference.getFeatureYourUSPrivacyRightsUrl();
        }
        if (id == R.id.children_privacy) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.PRIVACY_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.PRIVACY_CHILDREN);
            return this.athomeConfigPreference.getFeatureChildrenOnlinePrivacyPolicyUrl();
        }
        if (id == R.id.guest_services) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.HELP_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.GUEST_SERVICE_ACTION);
            return getString(R.string.url_guest_service);
        }
        if (id == R.id.navigator_app) {
            this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.HELP_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.FAQ_ACTION);
            return getString(R.string.url_navigator_app);
        }
        if (id != R.id.magic_bands) {
            return null;
        }
        this.atHomeAnalytics.createSingleReservationAnalytics().addContextData(AnalyticsConstants.HELP_LINK_CATEGORY_CONTEXT).trackAction(AnalyticsConstants.MAGICBANDS_FAQ_ACTION);
        return this.athomeConfigPreference.getMagicBandFaqUrl();
    }

    @Override // com.go.disney.disneycruise.athome.fragment.AtHomeBaseFragment
    public void trackState() {
        if (PRIVACY_PAGE.equalsIgnoreCase(getArguments().getString(PAGE))) {
            this.atHomeAnalytics.createSingleReservationAnalytics().trackState(AnalyticsConstants.PRIVACY_AND_LEGAL_STATE);
        } else if (HELP_PAGE.equalsIgnoreCase(getArguments().getString(PAGE))) {
            this.atHomeAnalytics.createSingleReservationAnalytics().trackState(AnalyticsConstants.HELP_AND_ABOUT_STATE);
        }
    }

    public static NavigationEntry getNavigationEntry(String page) {
        return new FragmentNavigationEntry.Builder(newInstance(page, true)).withContainerId(R.id.fragment_container).withAnimations(new NavigationEntry.CustomAnimations(com.disney.wdpro.R.anim.slide_in_from_right, com.disney.wdpro.R.anim.slide_out_to_left, com.disney.wdpro.R.anim.slide_in_from_left, com.disney.wdpro.R.anim.slide_out_to_right)).build();
    }
}
