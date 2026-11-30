package com.disney.cruise.disneycruise.fragments;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.disney.cruise.disneycruise.R$id;
import com.disney.cruise.disneycruise.R$layout;
import com.disney.cruise.disneycruise.R$string;
import com.disney.cruise.disneycruise.activities.EditNicknameActivity;
import com.disney.cruise.disneycruise.activities.PermissionPinsActivity;
import com.disney.cruise.disneycruise.analytics.MyAccountAnalytics;
import com.disney.cruise.disneycruise.analytics.MyAccountMetricsAnalytics;
import com.disney.cruise.disneycruise.di.MyAccountComponentProvider;
import com.disney.cruise.disneycruise.viewmodels.MyAccountViewModel;
import com.disney.wdpro.R$anim;
import com.disney.wdpro.aligator.FragmentNavigationEntry;
import com.disney.wdpro.aligator.NavigationEntry;
import com.go.disney.disneycruise.athome.utils.ContentLoadingDialogBuilder;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponent;
import com.go.disney.disneycruise.chat.feature.guestmessaging.di.DclOnBoardGuestMessagingComponentProvider;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.PreferenceCenterActivity;
import com.go.disney.disneycruise.chat.feature.guestmessaging.ui.viewmodel.PreferenceCenterViewModel;
import com.go.disney.disneycruise.navigation.DclRouter;
import com.go.disney.disneycruise.onboard.app.BaseFragment;
import com.go.disney.disneycruise.onboard.childpermission.ui.ChildPermissionsActivity;
import com.go.disney.disneycruise.onboard.childpermission.ui.model.ChildPermissionProcessViewState;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponent;
import com.go.disney.disneycruise.onboard.di.DclOnBoardCommonsComponentProvider;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponent;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.di.DclPaymentMethodComponentProvider;
import com.go.disney.disneycruise.onboard.feature.paymentmethod.settings.PaymentMethodSettings;
import com.go.disney.disneycruise.onboard.folio.data.FolioDigitalReceiptsFeatureSettings;
import com.go.disney.disneycruise.onboard.folio.di.DclOnBoardFolioComponentProvider;
import com.go.disney.disneycruise.onboard.legacyfolio.ui.FolioActivity;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponent;
import com.go.disney.disneycruise.onboard.pin.di.DclOnBoardPinComponentProvider;
import com.go.disney.disneycruise.onboard.pin.ui.PinResetActivity;
import com.go.disney.disneycruise.onboard.pin.ui.viewmodel.PinViewModel;
import com.go.disney.disneycruise.onboard.remote.RemoteConfig;
import com.go.disney.disneycruise.onboard.util.AccessibilityUtil;
import com.go.disney.disneycruise.widget.ContentLoadingDialog;
import java.util.List;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class MyAccountFragment extends BaseFragment {
    private static final String TAG = "MyAccountFragment";
    private DclRouter dclRouter;
    private View folioCta;
    private FolioDigitalReceiptsFeatureSettings folioDigitalReceiptsFeatureSettings;
    private GuestData guestData;
    private ContentLoadingDialog loadingDialog;
    private MyAccountAnalytics myAccountAnalytics;
    private MyAccountMetricsAnalytics myAccountMetricsAnalytics;
    private MyAccountViewModel myAccountViewModel;

    @Inject
    ViewModelProvider.Factory myAccountViewModelFactory;
    private TextView nicknameTextView;
    private View paymentMethodCta;
    private View paymentMethodDivider;
    private PaymentMethodSettings paymentMethodSettings;
    private View permissionPinsCta;
    private View permissionPinsDivider;
    private View preferenceCenterCta;
    private View preferenceCenterDivider;
    private PreferenceCenterViewModel preferenceCenterViewModel;
    private View purchasePinCta;
    private View purchasePinDivider;
    private RemoteConfig remoteConfig;

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment
    protected void trackState() {
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ((MyAccountComponentProvider) getActivity().getApplication()).provideMyAccountComponent().inject(this);
        DclOnBoardCommonsComponent dclOnBoardCommonsComponent = ((DclOnBoardCommonsComponentProvider) getActivity().getApplication()).getDclOnBoardCommonsComponent();
        DclOnBoardGuestMessagingComponent dclOnBoardGuestMessagingComponent = ((DclOnBoardGuestMessagingComponentProvider) getActivity().getApplication()).getDclOnBoardGuestMessagingComponent();
        DclOnBoardPinComponent dclOnboardPinComponent = ((DclOnBoardPinComponentProvider) getActivity().getApplication()).getDclOnboardPinComponent();
        DclPaymentMethodComponent dclPaymentMethodComponentProvideDclPaymentMethodComponent = ((DclPaymentMethodComponentProvider) getActivity().getApplication()).provideDclPaymentMethodComponent();
        PinViewModel pinViewModel = (PinViewModel) ViewModelProviders.of(this, dclOnboardPinComponent.providePinViewModelFactory()).get(PinViewModel.class);
        this.myAccountAnalytics = new MyAccountAnalytics(dclOnBoardCommonsComponent.provideDclOnBoardAnalyticsHelper());
        this.myAccountMetricsAnalytics = new MyAccountMetricsAnalytics(dclOnBoardCommonsComponent.provideOnBoardMetricsAnalyticsHelper());
        this.preferenceCenterViewModel = (PreferenceCenterViewModel) ViewModelProviders.of(this, dclOnBoardGuestMessagingComponent.providePreferenceCenterViewModelFactory()).get(PreferenceCenterViewModel.class);
        this.guestData = dclOnBoardCommonsComponent.provideGuestData();
        this.remoteConfig = dclOnBoardCommonsComponent.provideRemoteConfig();
        this.folioDigitalReceiptsFeatureSettings = ((DclOnBoardFolioComponentProvider) getActivity().getApplication()).getDclOnBoardFolioComponent().provideFolioDigitalReceiptsFeatureSettings();
        this.paymentMethodSettings = dclPaymentMethodComponentProvideDclPaymentMethodComponent.providePaymentMethodSettings();
        this.preferenceCenterViewModel.getPreferenceCenterCTAVisibilityLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.setPreferenceCenterCtaVisibility((Boolean) obj);
            }
        });
        pinViewModel.getPinCtaVisibilityLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.setPurchasePinVisibility((Boolean) obj);
            }
        });
        this.dclRouter = dclOnBoardCommonsComponent.provideOnBoardDclRouter();
        MyAccountViewModel myAccountViewModel = (MyAccountViewModel) ViewModelProviders.of(this, this.myAccountViewModelFactory).get(MyAccountViewModel.class);
        this.myAccountViewModel = myAccountViewModel;
        myAccountViewModel.getChatContactListLiveData().observe(this, new Observer() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.lambda$onCreate$0((List) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(List list) {
        this.myAccountViewModel.setContactList(list);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        return inflater.inflate(R$layout.fragment_my_account, container, false);
    }

    @Override // com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        this.loadingDialog = new ContentLoadingDialogBuilder(getContext()).setMessage(R$string.loading).setCancelable(false).setPosition(ContentLoadingDialog.Position.CENTER).create();
        this.permissionPinsCta = view.findViewById(R$id.permission_pins_container);
        this.permissionPinsDivider = view.findViewById(R$id.permission_pins_snowball_bar);
        this.myAccountViewModel.checkMinorFeatureEnabled();
        bindEditNicknameCta(view.findViewById(R$id.edit_nickname_container));
        bindPermissionPinsCta(this.permissionPinsCta, this.permissionPinsDivider);
        bindPurchasePinCta(view.findViewById(R$id.purchase_pin_container), view.findViewById(R$id.purchase_pin_snowball_bar));
        bindPreferenceCenterCta(view.findViewById(R$id.preference_center_container), view.findViewById(R$id.preference_center_snowball_bar));
        bindFolioCta(view.findViewById(R$id.my_account_folio_button));
        bindPaymentMethodCta(view.findViewById(R$id.payment_method_container), view.findViewById(R$id.preference_center_snowball_bar));
        AccessibilityUtil.requestAccessibilityWindowsFocus(getActivity());
        this.myAccountViewModel.getChildPermissionProcessViewState().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.processMyAccountState((ChildPermissionProcessViewState) obj);
            }
        });
    }

    @Override // com.go.disney.disneycruise.onboard.app.BaseFragment, com.go.disney.disneycruise.app.DclFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.folioDigitalReceiptsFeatureSettings.isFolioDigitalReceiptsFeatureEnabled() && this.remoteConfig.isFolioToggleEnabled()) {
            checkFolioPermission();
        }
        handlePaymentMethodCtaVisibility();
        MyAccountViewModel myAccountViewModel = this.myAccountViewModel;
        if (myAccountViewModel != null) {
            myAccountViewModel.checkDeactivateGuest();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processMyAccountState(ChildPermissionProcessViewState myAccountProcessViewState) {
        if (myAccountProcessViewState instanceof ChildPermissionProcessViewState.Success) {
            hideLoaderInstantly();
            Intent intent = new Intent(getActivity(), (Class<?>) ChildPermissionsActivity.class);
            intent.putExtra(ChildPermissionsActivity.ACCEPTED_STATE, this.myAccountViewModel.checkAcceptanceState());
            startSecondLevelActivity(intent);
            return;
        }
        if (myAccountProcessViewState instanceof ChildPermissionProcessViewState.GeneralError) {
            hideLoader();
            showGeneralServiceErrorBannerModal();
            return;
        }
        if (myAccountProcessViewState instanceof ChildPermissionProcessViewState.RefreshData) {
            hideLoader();
            shouldShowPermissionPinsCta(this.permissionPinsCta, this.permissionPinsDivider, this.guestData.getCanSetMinorPermission());
            return;
        }
        if (myAccountProcessViewState instanceof ChildPermissionProcessViewState.KeyAvailable) {
            shouldShowPermissionPinsCta(this.permissionPinsCta, this.permissionPinsDivider, this.guestData.getCanSetMinorPermission());
            return;
        }
        if (myAccountProcessViewState instanceof ChildPermissionProcessViewState.KeyNotAvailable) {
            showLoader();
            this.myAccountViewModel.checkChargingPrivileges();
        } else if (myAccountProcessViewState instanceof ChildPermissionProcessViewState.MinorPermissionFeatureNotEnable) {
            this.myAccountViewModel.hasMinorsLiveData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda9
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    this.f$0.lambda$processMyAccountState$1((Boolean) obj);
                }
            });
        } else if (myAccountProcessViewState instanceof ChildPermissionProcessViewState.Loading) {
            showLoader();
        } else if (myAccountProcessViewState instanceof ChildPermissionProcessViewState.PinFeatureFLow) {
            openPermissionPinsActivity();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processMyAccountState$1(Boolean bool) {
        shouldShowPermissionPinsCta(this.permissionPinsCta, this.permissionPinsDivider, bool != null && bool.booleanValue() && this.guestData.isPrimary());
    }

    private void showLoader() {
        this.loadingDialog.show();
    }

    private void hideLoader() {
        this.loadingDialog.dismiss();
    }

    private void hideLoaderInstantly() {
        this.loadingDialog.instantDismiss();
    }

    private void bindEditNicknameCta(View editNicknameContainer) {
        editNicknameContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$bindEditNicknameCta$2(view);
            }
        });
        String nickname = this.guestData.getNickname();
        TextView textView = (TextView) editNicknameContainer.findViewById(R$id.account_nickname_textView);
        this.nicknameTextView = textView;
        textView.setText(nickname);
        setNicknameContentDescription(nickname);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindEditNicknameCta$2(View view) {
        this.myAccountAnalytics.trackProfileEditNameAction();
        this.myAccountMetricsAnalytics.trackProfileEditNameAction(TAG);
        startSecondLevelActivityForResult(new Intent(getActivity(), (Class<?>) EditNicknameActivity.class), 0);
    }

    private void bindPermissionPinsCta(View permissionPinsCta, View permissionPinsDivider) {
        if (!this.guestData.isPrimary()) {
            shouldShowPermissionPinsCta(permissionPinsCta, permissionPinsDivider, false);
        }
        permissionPinsCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$bindPermissionPinsCta$3(view);
            }
        });
        permissionPinsCta.setContentDescription(getString(R$string.my_account_accessibility_purchase_pin, getString(R$string.my_account_permission_pins_accessibility)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindPermissionPinsCta$3(View view) {
        this.myAccountAnalytics.trackProfileEditPermissionPinsAction();
        this.myAccountMetricsAnalytics.trackProfileEditPermissionPinsAction(TAG);
        this.myAccountViewModel.checkFeatureFlow(this.myAccountAnalytics);
    }

    private void shouldShowPermissionPinsCta(View permissionPinsCta, View permissionPinsDivider, boolean show) {
        if (show) {
            permissionPinsCta.setVisibility(0);
            permissionPinsDivider.setVisibility(0);
        } else {
            permissionPinsCta.setVisibility(8);
            permissionPinsDivider.setVisibility(8);
        }
    }

    private void bindPurchasePinCta(View purchasePinContainer, View snowballBar) {
        this.purchasePinCta = purchasePinContainer;
        this.purchasePinDivider = snowballBar;
        purchasePinContainer.setContentDescription(getString(R$string.my_account_accessibility_purchase_pin, getString(R$string.my_account_purchase_pin)));
        this.purchasePinCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$bindPurchasePinCta$4(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindPurchasePinCta$4(View view) {
        startSecondLevelActivity(new Intent(getActivity(), (Class<?>) PinResetActivity.class));
    }

    private void bindPreferenceCenterCta(View preferenceCenterContainer, View snowballBar) {
        this.preferenceCenterCta = preferenceCenterContainer;
        this.preferenceCenterDivider = snowballBar;
        preferenceCenterContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$bindPreferenceCenterCta$5(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindPreferenceCenterCta$5(View view) {
        this.myAccountAnalytics.trackPreferenceCenterTapAction();
        this.myAccountMetricsAnalytics.trackPreferenceCenterTapAction(TAG);
        startSecondLevelActivity(new Intent(getActivity(), (Class<?>) PreferenceCenterActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPreferenceCenterCtaVisibility(Boolean visibility) {
        int i = 8;
        this.preferenceCenterCta.setVisibility((visibility == null || !visibility.booleanValue()) ? 8 : 0);
        View view = this.preferenceCenterDivider;
        if (visibility != null && visibility.booleanValue()) {
            i = 0;
        }
        view.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPurchasePinVisibility(Boolean visibility) {
        int i = 8;
        this.purchasePinCta.setVisibility((visibility == null || !visibility.booleanValue()) ? 8 : 0);
        View view = this.purchasePinDivider;
        if (visibility != null && visibility.booleanValue()) {
            i = 0;
        }
        view.setVisibility(i);
    }

    private void bindFolioCta(View myAccountFolioButton) {
        this.folioCta = myAccountFolioButton;
        myAccountFolioButton.setVisibility(8);
        this.folioCta.setContentDescription(getString(R$string.my_account_my_folio));
        this.folioCta.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$bindFolioCta$6(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindFolioCta$6(View view) {
        this.myAccountAnalytics.trackProfileTapMyFolioAction();
        this.myAccountMetricsAnalytics.trackProfileTapMyFolioAction(TAG);
        startSecondLevelActivity(new Intent(getActivity(), (Class<?>) FolioActivity.class));
    }

    private void bindPaymentMethodCta(View paymentMethodContainer, View snowballBar) {
        this.paymentMethodCta = paymentMethodContainer;
        this.paymentMethodDivider = snowballBar;
        paymentMethodContainer.setOnClickListener(new View.OnClickListener() { // from class: com.disney.cruise.disneycruise.fragments.MyAccountFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.lambda$bindPaymentMethodCta$7(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$bindPaymentMethodCta$7(View view) {
        this.myAccountAnalytics.trackPaymentMethodTapAction();
        navigate(null, this.dclRouter.getNavigationEntry(Uri.parse("dcl://more/my_account/payment-method")));
    }

    private void handlePaymentMethodCtaVisibility() {
        if (this.paymentMethodSettings.isPaymentMethodEnabled() && this.guestData.isAuthenticated() && this.guestData.isAdult()) {
            this.paymentMethodCta.setVisibility(0);
            this.paymentMethodDivider.setVisibility(0);
        } else {
            this.paymentMethodCta.setVisibility(8);
            this.paymentMethodDivider.setVisibility(8);
        }
    }

    private void checkFolioPermission() {
        boolean zHasChargingPrivileges = this.guestData.hasChargingPrivileges();
        this.folioCta.setVisibility(zHasChargingPrivileges ? 0 : 8);
        trackState(zHasChargingPrivileges);
    }

    private void openPermissionPinsActivity() {
        startSecondLevelActivity(new Intent(getActivity(), (Class<?>) PermissionPinsActivity.class));
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && requestCode == 0) {
            String nickname = this.guestData.getNickname();
            this.nicknameTextView.setText(nickname);
            setNicknameContentDescription(nickname);
        }
    }

    private void setNicknameContentDescription(String nickname) {
        this.nicknameTextView.setContentDescription(String.format(getString(R$string.my_account_name_or_nickname_accessibility), nickname) + getString(com.disney.wdpro.R$string.accessibility_button_suffix));
    }

    private void trackState(boolean folioAvailable) {
        this.myAccountAnalytics.trackProfileState(folioAvailable);
        this.myAccountMetricsAnalytics.trackProfileState(TAG, folioAvailable);
    }

    public static NavigationEntry getNavigationEntry() {
        return new FragmentNavigationEntry.Builder(new MyAccountFragment()).withContainerId(com.go.disney.disneycruise.R$id.fragment_container).withLoginCheck().withAnimations(new NavigationEntry.CustomAnimations(R$anim.slide_in_from_right, R$anim.slide_out_to_left, R$anim.slide_in_from_left, R$anim.slide_out_to_right)).build2();
    }
}
