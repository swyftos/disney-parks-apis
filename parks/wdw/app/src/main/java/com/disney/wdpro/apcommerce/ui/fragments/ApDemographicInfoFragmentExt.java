package com.disney.wdpro.apcommerce.ui.fragments;

import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment;
import com.disney.wdpro.ap_commerce_checkout.views.APRegistrationAddressFormView;
import com.disney.wdpro.apcommerce.APCommerceConfiguration;
import com.disney.wdpro.apcommerce.R;
import com.disney.wdpro.apcommerce.di.APCommerceUIComponentProvider;
import com.disney.wdpro.apcommerce.ui.helpers.ApDemographicInfoStringResources;
import com.disney.wdpro.apcommerce.ui.listeners.APCommerceDataManagerProvider;
import com.disney.wdpro.apcommerce.ui.managers.PassesResourceManager;
import com.disney.wdpro.apcommerce.ui.managers.accessors.AddGuestDataAccessor;
import com.disney.wdpro.apcommerce.util.APCommerceConstants;
import com.disney.wdpro.base_sales_ui_lib.views.ProgressLoaderBlocking;
import com.disney.wdpro.profile_ui.ui.input.CanadaProvincePickerTextField;
import com.disney.wdpro.profile_ui.ui.input.CountryPickerTextField;
import com.disney.wdpro.profile_ui.ui.input.StatePickerTextField;
import com.disney.wdpro.profile_ui.ui.views.AddressFormView;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.support.dialog.Banner;
import com.disney.wdpro.support.input.DatePickerTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData;
import com.disney.wdpro.ticketsandpasses.service.DisneyThemePark;
import com.squareup.otto.Subscribe;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes33.dex */
public class ApDemographicInfoFragmentExt extends APDemographicInfoFragment {
    private static final int FIRST_LAST_NAME_MAX_LENGTH = 35;
    private AddGuestDataAccessor addGuestDataAccessor;
    private APRegistrationAddressFormView addressFormView;

    @Inject
    protected APCommerceConfiguration apCommerceConfiguration;
    private CheckBox checkboxUseMasterUserData;
    private Object configurator;
    private FormTextWatcher formTextWatcher = new FormTextWatcher();
    private Method getMasterDataMethod;

    @Inject
    protected PassesResourceManager passesResourceManager;
    private ProgressLoaderBlocking progressLoaderBlocking;
    private ApDemographicInfoStringResources stringResources;
    private FloatLabelTextField textEmail;
    private FloatLabelTextField textFirstName;
    private FloatLabelTextField textLastName;
    private FloatLabelTextField textPhone;
    private Field validatedDemographicDataField;

    private class FormTextWatcher implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                ApDemographicInfoFragmentExt.this.setUIState();
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        private FormTextWatcher() {
        }
    }

    private void applyDynamicStrings(final View view) {
        ApDemographicInfoStringResources apDemographicInfoStringResources;
        DemographicData demographicData;
        if (this.stringResources == null || this.passesResourceManager == null || getContext() == null) {
            return;
        }
        ApDemographicInfoStringResources apDemographicInfoStringResources2 = this.stringResources;
        String placeholderAsteriskString = apDemographicInfoStringResources2.getPlaceholderAsteriskString();
        FloatLabelTextField floatLabelTextField = this.textFirstName;
        if (floatLabelTextField != null) {
            floatLabelTextField.setErrorMessage(apDemographicInfoStringResources2.getErrorFirstNameString());
            this.textFirstName.setLabel(apDemographicInfoStringResources2.getPlaceholderFirstNameString() + placeholderAsteriskString);
        }
        FloatLabelTextField floatLabelTextField2 = this.textLastName;
        if (floatLabelTextField2 != null) {
            floatLabelTextField2.setErrorMessage(apDemographicInfoStringResources2.getErrorLastNameString());
            this.textLastName.setLabel(apDemographicInfoStringResources2.getPlaceholderLastNameString() + placeholderAsteriskString);
        }
        AddressFormView addressFormView = (APRegistrationAddressFormView) view.findViewById(R.id.address_form_view);
        if (addressFormView != null) {
            FloatLabelTextField floatLabelTextFieldFindViewById = addressFormView.findViewById(R.id.txt_address_line_first);
            if (floatLabelTextFieldFindViewById != null) {
                floatLabelTextFieldFindViewById.setErrorMessage(apDemographicInfoStringResources2.getErrorAddressLine1String());
                floatLabelTextFieldFindViewById.setLabel(apDemographicInfoStringResources2.getPlaceholderAddress1String() + placeholderAsteriskString);
                floatLabelTextFieldFindViewById.getEditText().setHint(apDemographicInfoStringResources2.getPlaceholderAddress1String() + placeholderAsteriskString);
            }
            FloatLabelTextField floatLabelTextFieldFindViewById2 = addressFormView.findViewById(R.id.txt_address_line_second);
            if (floatLabelTextFieldFindViewById2 != null) {
                floatLabelTextFieldFindViewById2.setErrorMessage(apDemographicInfoStringResources2.getErrorAddressLine1String());
                floatLabelTextFieldFindViewById2.setLabel(apDemographicInfoStringResources2.getPlaceholderAddress2String());
                floatLabelTextFieldFindViewById2.getEditText().setHint(apDemographicInfoStringResources2.getPlaceholderAddress2String());
            }
            FloatLabelTextField floatLabelTextFieldFindViewById3 = addressFormView.findViewById(R.id.txt_address_line_third);
            if (floatLabelTextFieldFindViewById3 != null) {
                floatLabelTextFieldFindViewById3.setErrorMessage(apDemographicInfoStringResources2.getErrorAddressLine1String());
            }
            FloatLabelTextField floatLabelTextFieldFindViewById4 = addressFormView.findViewById(R.id.txt_city);
            if (floatLabelTextFieldFindViewById4 != null) {
                floatLabelTextFieldFindViewById4.setErrorMessage(apDemographicInfoStringResources2.getErrorCityString());
                floatLabelTextFieldFindViewById4.setLabel(apDemographicInfoStringResources2.getPlaceholderCityString() + placeholderAsteriskString);
                floatLabelTextFieldFindViewById4.getEditText().setHint(apDemographicInfoStringResources2.getPlaceholderCityString() + placeholderAsteriskString);
            }
            StatePickerTextField statePickerTextFieldFindViewById = addressFormView.findViewById(R.id.txt_state);
            if (statePickerTextFieldFindViewById != null) {
                statePickerTextFieldFindViewById.setErrorMessage(apDemographicInfoStringResources2.getErrorStateNotEmptyString());
                statePickerTextFieldFindViewById.setLabel(apDemographicInfoStringResources2.getPlaceholderStateString() + placeholderAsteriskString);
                statePickerTextFieldFindViewById.getEditText().setHint(apDemographicInfoStringResources2.getPlaceholderStateString() + placeholderAsteriskString);
            }
            CanadaProvincePickerTextField canadaProvincePickerTextFieldFindViewById = addressFormView.findViewById(R.id.txt_canada_province);
            if (canadaProvincePickerTextFieldFindViewById != null) {
                canadaProvincePickerTextFieldFindViewById.setErrorMessage(apDemographicInfoStringResources2.getErrorStateNotEmptyString());
            }
            FloatLabelTextField floatLabelTextFieldFindViewById5 = addressFormView.findViewById(R.id.txt_zip);
            if (floatLabelTextFieldFindViewById5 != null) {
                floatLabelTextFieldFindViewById5.setErrorMessage(apDemographicInfoStringResources2.getErrorZipCodeString());
                floatLabelTextFieldFindViewById5.setLabel(apDemographicInfoStringResources2.getPlaceholderZipCodeString() + placeholderAsteriskString);
                floatLabelTextFieldFindViewById5.getEditText().setHint(apDemographicInfoStringResources2.getPlaceholderZipCodeString() + placeholderAsteriskString);
            }
            CountryPickerTextField countryPickerTextFieldFindViewById = addressFormView.findViewById(R.id.txt_country);
            if (countryPickerTextFieldFindViewById != null) {
                try {
                    countryPickerTextFieldFindViewById.setErrorMessage(apDemographicInfoStringResources2.getErrorCountryString());
                    countryPickerTextFieldFindViewById.setLabel(apDemographicInfoStringResources2.getPlaceholderCountryString() + placeholderAsteriskString);
                    countryPickerTextFieldFindViewById.getEditText().setHint(apDemographicInfoStringResources2.getPlaceholderCountryString() + placeholderAsteriskString);
                } catch (Exception unused) {
                }
            }
            InternationalPhoneNumberPicker internationalPhoneNumberPickerFindViewById = addressFormView.findViewById(R.id.picker_mobile_phone_number);
            if (countryPickerTextFieldFindViewById != null) {
                try {
                    internationalPhoneNumberPickerFindViewById.setErrorMessage(apDemographicInfoStringResources2.getErrorCountryCodeString());
                    internationalPhoneNumberPickerFindViewById.setLabel(apDemographicInfoStringResources2.getPlaceholderCountryCodeString() + placeholderAsteriskString);
                } catch (Exception unused2) {
                }
            }
        }
        FloatLabelTextField floatLabelTextFieldFindViewById6 = view.findViewById(R.id.fltf_mobile_phone_number);
        if (floatLabelTextFieldFindViewById6 != null) {
            floatLabelTextFieldFindViewById6.setErrorMessage(apDemographicInfoStringResources2.getErrorPhoneNumberString());
            floatLabelTextFieldFindViewById6.setLabel(apDemographicInfoStringResources2.getPlaceholderPhoneNumberString() + placeholderAsteriskString);
            floatLabelTextFieldFindViewById6.getEditText().setHint(apDemographicInfoStringResources2.getPlaceholderPhoneNumberString() + placeholderAsteriskString);
        }
        FloatLabelTextField floatLabelTextFieldFindViewById7 = view.findViewById(R.id.email_text_field);
        if (floatLabelTextFieldFindViewById7 != null) {
            floatLabelTextFieldFindViewById7.setErrorMessage(apDemographicInfoStringResources2.getErrorEmailString());
            floatLabelTextFieldFindViewById7.setLabel(apDemographicInfoStringResources2.getPlaceholderEmailString() + placeholderAsteriskString);
        }
        final Button button = (Button) view.findViewById(R.id.btn_add_guest);
        if (button != null) {
            button.post(new Runnable() { // from class: com.disney.wdpro.apcommerce.ui.fragments.c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$applyDynamicStrings$0(button);
                }
            });
            button.setOnClickListener(new View.OnClickListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.a.lambda$applyDynamicStrings$1(view, view2);
                }
            });
            button.setText(this.stringResources.getContinueButtonString());
        }
        ((TextView) view.findViewById(R.id.ap_commerce_contact_and_residence_info_title)).setText(apDemographicInfoStringResources2.getHeaderResidencyString());
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.ap_commerce_contact_and_residence_info_check_box);
        if (checkBox != null && checkBox.getVisibility() == 0) {
            try {
                Object obj = this.configurator;
                if (obj != null && (demographicData = (DemographicData) this.getMasterDataMethod.invoke(obj, null)) != null && demographicData.getName() != null) {
                    PersonName name = demographicData.getName();
                    if (name.getFirstName().d()) {
                        String str = (String) name.getFirstName().c();
                        String str2 = "";
                        String str3 = name.getLastName().d() ? (String) name.getLastName().c() : "";
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        if (!str3.isEmpty()) {
                            str2 = APCommerceConstants.BLANK_SPACE + str3;
                        }
                        sb.append(str2);
                        String string = sb.toString();
                        checkBox.setContentDescription(apDemographicInfoStringResources2.getCheckBoxAccessibilityString().replace("[guest]", string));
                        checkBox.setText(apDemographicInfoStringResources2.getPlaceholderPrimaryGuestCheckboxString().replace("[guest]", string));
                    }
                }
            } catch (Exception unused3) {
            }
        }
        final DatePickerTextField datePickerTextFieldFindViewById = view.findViewById(R.id.birthday_picker);
        if (datePickerTextFieldFindViewById == null || (apDemographicInfoStringResources = this.stringResources) == null) {
            return;
        }
        final String dateOfBirthErrorString = apDemographicInfoStringResources.getDateOfBirthErrorString();
        datePickerTextFieldFindViewById.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.apcommerce.ui.fragments.e
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view2, boolean z) {
                ApDemographicInfoFragmentExt.z0(datePickerTextFieldFindViewById, dateOfBirthErrorString, view2, z);
            }
        });
        datePickerTextFieldFindViewById.setLabel(apDemographicInfoStringResources2.getPlaceholderDateOfBirthString() + placeholderAsteriskString);
    }

    private void handleAddGuestClick(View view) {
        CheckBox checkBox;
        AddressFormView addressFormView;
        boolean z = false;
        if (view != null && this.stringResources != null && getContext() != null && (addressFormView = (APRegistrationAddressFormView) view.findViewById(R.id.address_form_view)) != null) {
            FloatLabelTextField floatLabelTextFieldFindViewById = addressFormView.findViewById(R.id.txt_address_line_first);
            FloatLabelTextField floatLabelTextFieldFindViewById2 = addressFormView.findViewById(R.id.txt_address_line_second);
            FloatLabelTextField floatLabelTextFieldFindViewById3 = addressFormView.findViewById(R.id.txt_address_line_third);
            if (floatLabelTextFieldFindViewById != null && floatLabelTextFieldFindViewById2 != null && floatLabelTextFieldFindViewById3 != null) {
                if ((floatLabelTextFieldFindViewById.getText() != null ? floatLabelTextFieldFindViewById.getText().length() : 0) + (floatLabelTextFieldFindViewById2.getText() != null ? floatLabelTextFieldFindViewById2.getText().length() : 0) + ((!floatLabelTextFieldFindViewById3.isShown() || floatLabelTextFieldFindViewById3.getText() == null) ? 0 : floatLabelTextFieldFindViewById3.getText().length()) > 30) {
                    Banner.from(this.stringResources.getErrorAddressNotEmptyString(), getActivity()).y();
                    return;
                }
            }
        }
        try {
            DemographicData.DemographicDataBuilder demographicDataBuilder = DemographicData.DemographicDataBuilder.getInstance();
            DemographicData.DemographicDataBuilder demographicDataBuilderWithPhone = demographicDataBuilder.withName(new PersonName("Mr.", this.textFirstName.getText(), (String) null, this.textLastName.getText(), (String) null)).withBirthdate(getCalenderFromDatePicker()).withAddress(this.addressFormView.getCurrentAddressInput("BILLING")).withEmail(shouldEnablePhoneEmail() ? this.textEmail.getText() : "").withPhone(new Phone("", shouldEnablePhoneEmail() ? this.textPhone.getText() : "", "NIGHT", Boolean.TRUE));
            if (this.configurator != null && (checkBox = this.checkboxUseMasterUserData) != null && checkBox.isChecked()) {
                z = true;
            }
            demographicDataBuilderWithPhone.withShouldUseMasterData(z);
            this.validatedDemographicDataField.set(this, demographicDataBuilder.build());
            onAddGuestClick();
        } catch (Exception unused) {
            super.onAddGuestClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$applyDynamicStrings$1(View view, View view2) {
        handleAddGuestClick(view);
    }

    public static ApDemographicInfoFragmentExt newInstance(String str, String[] strArr, String str2, UserDataContainer userDataContainer) {
        ApDemographicInfoFragmentExt apDemographicInfoFragmentExt = new ApDemographicInfoFragmentExt();
        apDemographicInfoFragmentExt.setArguments(APDemographicInfoFragment.APDemographicInfoArgumentBuilder.createInstance().withAssignedEntitlementId(str).withDefaultBirthdate(str2).withNameTitles(strArr).withUserDataContainer(userDataContainer).withAddressNotPrePopulated(true).build());
        return apDemographicInfoFragmentExt;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUIState() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        String errorExceededLimitString = this.stringResources.getErrorExceededLimitString();
        if (!validateTextSize(FIRST_LAST_NAME_MAX_LENGTH, this.textFirstName, this.textLastName) && this.textFirstName.hasFocus()) {
            this.textFirstName.setErrorMessage(errorExceededLimitString);
            this.textFirstName.showNotValid(true);
        }
        if (validateTextSize(FIRST_LAST_NAME_MAX_LENGTH, this.textFirstName, this.textLastName) || !this.textLastName.hasFocus()) {
            return;
        }
        this.textLastName.setErrorMessage(errorExceededLimitString);
        this.textLastName.showNotValid(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateButtonContentDescription, reason: merged with bridge method [inline-methods] */
    public void lambda$applyDynamicStrings$0(Button button) {
        ApDemographicInfoStringResources apDemographicInfoStringResources;
        if (getContext() == null || (apDemographicInfoStringResources = this.stringResources) == null || button == null) {
            return;
        }
        if (button.isEnabled()) {
            button.setContentDescription(apDemographicInfoStringResources.getAddGuestAccessibilityString());
        } else {
            button.setContentDescription(apDemographicInfoStringResources.getAddGuestButtonAccessibilityString());
        }
    }

    public static /* synthetic */ void z0(DatePickerTextField datePickerTextField, String str, View view, boolean z) {
        if (z || datePickerTextField.isValid()) {
            return;
        }
        datePickerTextField.showOneTimeError(str);
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment
    protected CharSequence getTitle() {
        if (this.stringResources == null) {
            return super.getTitle();
        }
        boolean zIsFormCompleted = isFormCompleted();
        ApDemographicInfoStringResources apDemographicInfoStringResources = this.stringResources;
        return zIsFormCompleted ? apDemographicInfoStringResources.getEditGuestHeaderString() : apDemographicInfoStringResources.getAddGuestHeaderString();
    }

    @Subscribe
    public void onAddFriendToFriendsAndFamily(AddGuestDataAccessor.AddToFriendsAndFamilyResponseEvent addToFriendsAndFamilyResponseEvent) {
        this.progressLoaderBlocking.setVisibility(8);
        if (!addToFriendsAndFamilyResponseEvent.isSuccess()) {
            Banner.from("Guest could not be added at this time", getActivity()).y();
            return;
        }
        DemographicData.DemographicDataBuilder instanceFrom = DemographicData.DemographicDataBuilder.getInstanceFrom(getValidatedDemographicData());
        instanceFrom.withGuid(addToFriendsAndFamilyResponseEvent.getPayload().getGuid());
        getResultHandler().onDataCaptured(instanceFrom.build(), getGuestAssignedEntitlementId());
        navigateStepBack();
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment
    protected void onAddGuestClick() {
        if (this.apCommerceConfiguration.getThemePark() != DisneyThemePark.WDW) {
            super.onAddGuestClick();
            return;
        }
        this.progressLoaderBlocking.setVisibility(0);
        this.addGuestDataAccessor.addFriendToFriendsAndFamily(getValidatedDemographicData());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment
    public void onAttach(Activity activity) {
        ((APCommerceUIComponentProvider) activity.getApplication()).getAPCommerceComponent().inject(this);
        super.onAttach(activity);
        try {
            this.addGuestDataAccessor = (AddGuestDataAccessor) ((APCommerceDataManagerProvider) activity).provideAPCommerceDataManager();
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.toString() + " must implement APCommerceDataManagerListener");
        }
    }

    @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        PassesResourceManager passesResourceManager;
        View viewOnCreateView = super.onCreateView(layoutInflater, viewGroup, bundle);
        View viewInflate = layoutInflater.inflate(R.layout.fragment_ap_demographic_info_fragment_ext, viewGroup, false);
        ((FrameLayout) viewInflate.findViewById(R.id.base_view_container)).addView(viewOnCreateView);
        this.progressLoaderBlocking = viewInflate.findViewById(R.id.progress_loader_blocking);
        if (this.stringResources == null && (passesResourceManager = this.passesResourceManager) != null) {
            this.stringResources = new ApDemographicInfoStringResources(passesResourceManager);
        }
        this.textFirstName = viewOnCreateView.findViewById(R.id.first_name_text_field);
        this.textLastName = viewOnCreateView.findViewById(R.id.last_name_text_field);
        this.textPhone = viewOnCreateView.findViewById(R.id.fltf_mobile_phone_number);
        this.textEmail = viewOnCreateView.findViewById(R.id.email_text_field);
        this.addressFormView = (APRegistrationAddressFormView) viewOnCreateView.findViewById(R.id.address_form_view);
        this.checkboxUseMasterUserData = (CheckBox) viewOnCreateView.findViewById(R.id.ap_commerce_contact_and_residence_info_check_box);
        this.textFirstName.getEditText().addTextChangedListener(this.formTextWatcher);
        this.textLastName.getEditText().addTextChangedListener(this.formTextWatcher);
        try {
            Field declaredField = APDemographicInfoFragment.class.getDeclaredField("configurator");
            declaredField.setAccessible(true);
            this.configurator = declaredField.get(this);
            Field declaredField2 = APDemographicInfoFragment.class.getDeclaredField("validatedDemographicData");
            this.validatedDemographicDataField = declaredField2;
            declaredField2.setAccessible(true);
            Method declaredMethod = APDemographicInfoFragment.DemographicDataFragmentConfigurator.class.getDeclaredMethod("getMasterData", null);
            this.getMasterDataMethod = declaredMethod;
            declaredMethod.setAccessible(true);
            applyDynamicStrings(viewOnCreateView);
            try {
                setUIState();
                return viewInflate;
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                throw new RuntimeException(e);
            }
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
