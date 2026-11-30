package com.disney.wdpro.commercecheckout.ui.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.r;
import com.disney.wdpro.aligator.NavigationEntry;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.analytics.managers.ConfirmationAnalyticsManager;
import com.disney.wdpro.commercecheckout.ui.CheckoutNavigationHandler;
import com.disney.wdpro.commercecheckout.ui.FinishFlowExtraDataHandler;
import com.disney.wdpro.commercecheckout.ui.activities.CheckoutActivity;
import com.disney.wdpro.commercecheckout.ui.config.CheckoutConfig;
import com.disney.wdpro.commercecheckout.ui.config.ExitCtaAction;
import com.disney.wdpro.commercecheckout.ui.config.FastPassCtaAction;
import com.disney.wdpro.commercecheckout.ui.fragments.providers.ChatInformationProvider;
import com.disney.wdpro.commercecheckout.ui.handlers.CustomBackPressHandler;
import com.disney.wdpro.commercecheckout.ui.model.saleschat.Error;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.BaseConfirmationPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.presenters.ConfirmationPresenter;
import com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationView;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.support.dialog.ErrorBannerFragment;
import java.util.Iterator;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class ConfirmationFragment extends CommerceFragment implements CustomBackPressHandler, ConfirmationView, ChatInformationProvider {
    private static final String HEADER = "HEADER";
    private static final String RESIDENT_VALIDATION_ENTRY_VALUE = "RESIDENT_VALIDATION_ENTRY_VALUE";
    private static final String TAG = "ConfirmationFragment";
    private AnalyticsConfiguration analyticsConfiguration;
    private CheckoutConfig checkoutConfig;
    private ConfirmationNavigationListener confirmationNavigationListener;

    @Inject
    ConfirmationPresenter confirmationPresenter;
    private ErrorBannerFragment errorBannerFragment;
    private ExitCtaAction exitCtaAction;
    private FastPassCtaAction fastPassCtaAction;
    private String header;
    private CheckoutNavigationHandler navigationHandler;
    private String residentValidationEntry;
    private Error salesChatErrorInformation;

    @Inject
    com.disney.wdpro.commons.settings.f secretConfig;

    @Inject
    x time;

    public interface ConfirmationNavigationListener {
        void navigateToConfirmationExit(NavigationEntry navigationEntry);

        void setResultOk();
    }

    private FinishFlowExtraDataHandler getMaxPassNavigationHandler(r rVar) {
        if (rVar instanceof FinishFlowExtraDataHandler) {
            return getActivity();
        }
        throw new ClassCastException("The activity must implement " + FinishFlowExtraDataHandler.class.getSimpleName());
    }

    private CheckoutNavigationHandler getNavigationHandler(r rVar) {
        if (rVar instanceof CheckoutNavigationHandler) {
            return getActivity();
        }
        throw new ClassCastException("The activity must implement " + CheckoutNavigationHandler.class.getSimpleName());
    }

    private boolean isErrorBannerDisplayed() {
        ErrorBannerFragment errorBannerFragment = this.errorBannerFragment;
        return errorBannerFragment != null && errorBannerFragment.isVisible();
    }

    public static ConfirmationFragment newInstance(String str, CheckoutConfig checkoutConfig, ExitCtaAction exitCtaAction, FastPassCtaAction fastPassCtaAction, String str2) {
        ConfirmationFragment confirmationFragment = new ConfirmationFragment();
        Bundle bundle = new Bundle();
        bundle.putString(HEADER, str);
        bundle.putSerializable(CheckoutActivity.CHECKOUT_CONFIG, checkoutConfig);
        bundle.putParcelable(CheckoutActivity.EXIT_CTA_ACTION, exitCtaAction);
        bundle.putParcelable(CheckoutActivity.FASTPASS_CTA_ACTION, fastPassCtaAction);
        bundle.putString(RESIDENT_VALIDATION_ENTRY_VALUE, str2);
        confirmationFragment.setArguments(bundle);
        return confirmationFragment;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.handlers.CustomBackPressHandler
    public boolean customBackHandling() {
        if (!this.checkoutConfig.getConfirmationConfiguration().hasResetEntryPoint()) {
            return true;
        }
        this.navigationHandler.finishCheckoutFlowSuccess(CheckoutActivity.FINISHED_FROM_RESET_FLOW);
        return true;
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsLinkCategory() {
        return this.analyticsConfiguration.getLinkCategory();
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsPageDetailName() {
        return com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData.PAGE_DETAIL_CONFIRMATION;
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.providers.ChatInformationProvider
    @NotNull
    public String getChatInformation() {
        return this.confirmationPresenter.getConfirmationInformation();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationView
    public Error getSalesChatErrorInformation() {
        return this.salesChatErrorInformation;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment
    public String getScreenTitle() {
        return this.header;
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        try {
            this.navigationHandler = getActivity();
            this.confirmationPresenter.init(this.checkoutConfig, new ConfirmationAnalyticsManager(this.analyticsHelper, this.analyticsConfiguration, getAnalyticsPageName(), this.checkoutConfig.getCheckoutBody(), this.crashHelper, this.time, this.secretConfig), getNavigationHandler(getActivity()), this.exitCtaAction, this.fastPassCtaAction, this.residentValidationEntry, getMaxPassNavigationHandler(getActivity()), this.analyticsConfiguration);
            ConfirmationNavigationListener activity = getActivity();
            this.confirmationNavigationListener = activity;
            activity.setResultOk();
            if (getView() != null) {
                ViewGroup viewGroup = (ViewGroup) getView().findViewById(R.id.confirmation_view);
                Iterator<BaseConfirmationPresenter> it = this.confirmationPresenter.getPresenters().iterator();
                while (it.hasNext()) {
                    it.next().getView().inflate(viewGroup);
                }
            }
            setScreenTitle();
        } catch (ClassCastException unused) {
            throw new ClassCastException("The Activity must implement " + CheckoutNavigationHandler.class.getSimpleName());
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.containsKey(CheckoutActivity.CHECKOUT_CONFIG)) {
            return;
        }
        this.header = arguments.getString(HEADER);
        CheckoutConfig checkoutConfig = (CheckoutConfig) arguments.getSerializable(CheckoutActivity.CHECKOUT_CONFIG);
        this.checkoutConfig = checkoutConfig;
        this.analyticsConfiguration = checkoutConfig.getAnalyticsConfiguration();
        this.exitCtaAction = (ExitCtaAction) arguments.getParcelable(CheckoutActivity.EXIT_CTA_ACTION);
        this.fastPassCtaAction = (FastPassCtaAction) arguments.getParcelable(CheckoutActivity.FASTPASS_CTA_ACTION);
        this.residentValidationEntry = arguments.getString(RESIDENT_VALIDATION_ENTRY_VALUE);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_confirmation, viewGroup, false);
    }

    @Override // com.disney.wdpro.commons.f
    public void onPause() {
        super.onPause();
        this.confirmationPresenter.detachView();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment, com.disney.wdpro.commons.f
    public void onResume() {
        this.confirmationPresenter.attachView((ConfirmationView) this);
        super.onResume();
    }

    @Override // com.disney.wdpro.commercecheckout.ui.mvp.views.ConfirmationView
    public void showPostCheckoutErrorBanner(String str) {
        if (isErrorBannerDisplayed()) {
            return;
        }
        String accessibilityErrorPrefix = AccessibilityUtils.getAccessibilityErrorPrefix(this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), str, getContext());
        String str2 = TAG;
        ErrorBannerFragment errorBannerFragmentF = com.disney.wdpro.support.dialog.c.i(accessibilityErrorPrefix, str2, getActivity()).g().f();
        this.errorBannerFragment = errorBannerFragmentF;
        errorBannerFragmentF.show(getChildFragmentManager(), str2);
        this.salesChatErrorInformation = new Error(accessibilityErrorPrefix);
    }
}
