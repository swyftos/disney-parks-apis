package com.disney.wdpro.commercecheckout.ui.fragments;

import android.app.Activity;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.TextView;
import com.disney.wdpro.bookingservices.checkout.UserDataContainer;
import com.disney.wdpro.bookingservices.product.AffiliationType;
import com.disney.wdpro.bookingservices.product.DemographicData;
import com.disney.wdpro.commercecheckout.CheckoutCouchbaseConstants;
import com.disney.wdpro.commercecheckout.R;
import com.disney.wdpro.commercecheckout.ui.couchbase.PassesConstant;
import com.disney.wdpro.commercecheckout.ui.handlers.AnnualPassDemographicsHandler;
import com.disney.wdpro.commercecheckout.ui.managers.CBCommercePassesManager;
import com.disney.wdpro.commercecheckout.util.AccessibilityUtils;
import com.disney.wdpro.dine.view.HyperionAbstractFloatLabelTextField;
import com.disney.wdpro.profile_ui.ui.input.CanadaProvincePickerTextField;
import com.disney.wdpro.profile_ui.ui.input.CountryPickerTextField;
import com.disney.wdpro.profile_ui.ui.input.StatePickerTextField;
import com.disney.wdpro.profile_ui.ui.views.AddressFormView;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.service.model.PersonName;
import com.disney.wdpro.service.model.Phone;
import com.disney.wdpro.support.input.AbstractFloatLabelTextField;
import com.disney.wdpro.support.input.DatePickerTextField;
import com.disney.wdpro.support.input.FloatLabelTextField;
import com.disney.wdpro.support.input.PickerTextField;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumberPicker;
import com.disney.wdpro.support.util.u;
import com.google.common.base.s;
import com.google.common.base.y;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import javax.inject.Inject;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class CommerceAPDemographicInfoFragment extends CommerceFragment {
    private static final int ADDRESS_MAX_LENGTH = 30;
    private static final float CERO_POINT_FOUR = 0.4f;
    private static final int FIRST_LAST_NAME_MAX_LENGTH = 35;
    public static final int INVALID_VALUE = -1;
    private static final boolean IS_TRANSACTIONAL = true;
    private static final String KEY_ASSIGNED_ENTITLEMENT_ID = "key.assigned.entitlement.id";
    private static final String KEY_DEFAULT_BIRTHDATE = "key.default.birthdate";
    private static final String KEY_NAME_TITLES = "key.name.titles";
    private static final int MAX_FILTER_ADDRESS = 30;
    private static final int MAX_FILTER_CITY = 28;
    private static final int MAX_FILTER_ZIP = 6;
    private static final boolean RETRY_ALLOWED = true;
    private static final String UNITED_STATES = "United States";
    private static final String US = "US";
    private static final String USER_DATA_CONTAINER = "key.default.birthdate.userdatacontainer";
    private DemographicDataFragmentActions actionListener;
    private RegistrationAddressFormView addressFormView;

    @Inject
    AnnualPassDemographicsHandler annualPassDemographicsHandler;
    private Button btnAddGuest;

    @Inject
    CBCommercePassesManager cbCommercePassesManager;
    private CheckBox checkboxUseMasterUserData;

    @Inject
    DemographicDataFragmentConfigurator configurator;
    private TextView contactResidencyTitle;
    private FloatLabelTextField countyTextField;
    private String defaultBirthDate;
    private FormCopySectionChangeListener formCopySectionChangeListener;
    private FormTextWatcher formTextWatcher;
    private String guestAssignedEntitlementId;
    private InternationalPhoneNumberPicker internationalPhoneNumberPicker;
    private String[] nameTitles;
    private InternationalPhoneNumberPicker phoneNumberPicker;
    private DatePickerTextField pickerBirthday;
    private TextView subTitle;
    private FloatLabelTextField textAddressLine1;
    private FloatLabelTextField textAddressLine2;
    private FloatLabelTextField textAddressLine3;
    private CanadaProvincePickerTextField textCanadaProvince;
    private FloatLabelTextField textCity;
    private CountryPickerTextField textCountry;
    private FloatLabelTextField textEmail;
    private FloatLabelTextField textFirstName;
    private FloatLabelTextField textLastName;
    private FloatLabelTextField textPhone;
    private StatePickerTextField textState;
    private FloatLabelTextField textTerritory;
    private FloatLabelTextField textZip;
    private boolean userEditedThePage;
    private DemographicData validatedDemographicData;
    private DatePickerDialog.OnDateSetListener onDateSetListener = new DatePickerDialog.OnDateSetListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.1
        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
            CommerceAPDemographicInfoFragment.this.userEditedThePage = true;
            CommerceAPDemographicInfoFragment.this.pickerBirthday.validate();
            CommerceAPDemographicInfoFragment.this.setUiState();
        }
    };
    private View.OnClickListener saveUserInput = new View.OnClickListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.2
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CommerceAPDemographicInfoFragment commerceAPDemographicInfoFragment = CommerceAPDemographicInfoFragment.this;
            if (!commerceAPDemographicInfoFragment.validateTextSize(30, commerceAPDemographicInfoFragment.textAddressLine1, CommerceAPDemographicInfoFragment.this.textAddressLine2, CommerceAPDemographicInfoFragment.this.textAddressLine3)) {
                com.disney.wdpro.support.dialog.c.g(AccessibilityUtils.getAccessibilityErrorPrefix(CommerceAPDemographicInfoFragment.this.checkoutResourceManager.getCheckoutDefault(CheckoutCouchbaseConstants.ERROR_LABEL), CommerceAPDemographicInfoFragment.this.getPassesAddGuestString(PassesConstant.ERROR_ADDRESS_NOT_EMPTY), CommerceAPDemographicInfoFragment.this.getContext()), CommerceAPDemographicInfoFragment.this.getActivity()).y();
                return;
            }
            DemographicData.DemographicDataBuilder demographicDataBuilder = DemographicData.DemographicDataBuilder.getInstance();
            DemographicData.DemographicDataBuilder demographicDataBuilderWithPhone = demographicDataBuilder.withName(new PersonName("Mr.", CommerceAPDemographicInfoFragment.this.textFirstName.getText(), (String) null, CommerceAPDemographicInfoFragment.this.textLastName.getText(), (String) null)).withBirthdate(CommerceAPDemographicInfoFragment.this.getCalenderFromDatePicker()).withAddress(CommerceAPDemographicInfoFragment.this.addressFormView.getCurrentAddressInput("BILLING")).withEmail(CommerceAPDemographicInfoFragment.this.shouldEnablePhoneEmail() ? CommerceAPDemographicInfoFragment.this.textEmail.getText() : "").withPhone(new Phone("", CommerceAPDemographicInfoFragment.this.shouldEnablePhoneEmail() ? CommerceAPDemographicInfoFragment.this.textPhone.getText() : "", "NIGHT", Boolean.TRUE));
            CommerceAPDemographicInfoFragment commerceAPDemographicInfoFragment2 = CommerceAPDemographicInfoFragment.this;
            demographicDataBuilderWithPhone.withShouldUserMasterData(commerceAPDemographicInfoFragment2.configurator != null && commerceAPDemographicInfoFragment2.checkboxUseMasterUserData.isChecked());
            CommerceAPDemographicInfoFragment.this.validatedDemographicData = demographicDataBuilder.build();
            CommerceAPDemographicInfoFragment.this.onAddGuestClick();
        }
    };
    private final CompoundButton.OnCheckedChangeListener useMasterDataCheckboxListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.3
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                CommerceAPDemographicInfoFragment.this.setCopySectionTextWatchers(false);
                DemographicData masterData = CommerceAPDemographicInfoFragment.this.annualPassDemographicsHandler.getMasterData();
                CommerceAPDemographicInfoFragment.this.fillAddress(masterData.getAddress());
                CommerceAPDemographicInfoFragment.this.setStateOrProvince(masterData.getAddress());
                CommerceAPDemographicInfoFragment.this.addressFormView.setBillingPhone(masterData.getPhone() != null ? masterData.getPhone().getNumber() : "");
                CommerceAPDemographicInfoFragment.this.textEmail.setText(y.e(masterData.getEmail()));
                CommerceAPDemographicInfoFragment.this.setCopySectionTextWatchers(true);
            }
            CommerceAPDemographicInfoFragment.this.setAddressFormAccessibility(z);
            CommerceAPDemographicInfoFragment.this.userEditedThePage = true;
            CommerceAPDemographicInfoFragment.this.setUiState();
        }
    };

    /* JADX INFO: renamed from: com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$commercecheckout$ui$fragments$CommerceAPDemographicInfoFragment$NameFields;

        static {
            int[] iArr = new int[NameFields.values().length];
            $SwitchMap$com$disney$wdpro$commercecheckout$ui$fragments$CommerceAPDemographicInfoFragment$NameFields = iArr;
            try {
                iArr[NameFields.FIRST_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$commercecheckout$ui$fragments$CommerceAPDemographicInfoFragment$NameFields[NameFields.LAST_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class APDemographicInfoArgumentBuilder {
        private String assignedEntitlementId;
        private String defaultBirthday;
        private String[] titles;
        private UserDataContainer userDataContainer;

        public static APDemographicInfoArgumentBuilder createInstance() {
            return new APDemographicInfoArgumentBuilder();
        }

        public Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putString(CommerceAPDemographicInfoFragment.KEY_ASSIGNED_ENTITLEMENT_ID, this.assignedEntitlementId);
            bundle.putStringArray(CommerceAPDemographicInfoFragment.KEY_NAME_TITLES, this.titles);
            bundle.putString(CommerceAPDemographicInfoFragment.KEY_DEFAULT_BIRTHDATE, this.defaultBirthday);
            bundle.putSerializable(CommerceAPDemographicInfoFragment.USER_DATA_CONTAINER, this.userDataContainer);
            return bundle;
        }

        public APDemographicInfoArgumentBuilder withAssignedEntitlementId(String str) {
            this.assignedEntitlementId = str;
            return this;
        }

        public APDemographicInfoArgumentBuilder withDefaultBirthdate(String str) {
            this.defaultBirthday = str;
            return this;
        }

        public APDemographicInfoArgumentBuilder withNameTitles(String[] strArr) {
            this.titles = strArr;
            return this;
        }

        public APDemographicInfoArgumentBuilder withUserDataContainer(UserDataContainer userDataContainer) {
            this.userDataContainer = userDataContainer;
            return this;
        }
    }

    public interface DemographicDataFragmentActions {
        void navigateOneStepBack();
    }

    public interface DemographicDataFragmentConfigurator {
        boolean canUseMasterData();

        com.google.common.base.p<AffiliationType> getAffiliationType(String str);

        DemographicData getPrePopulateDemographicData(String str);

        com.google.common.base.p<String> getRegionRestrictedStateCode(String str);

        com.google.common.base.p<String> getSubTitle(String str);

        boolean isFirstNameEditable(String str);

        boolean isLastNameEditable(String str);

        boolean isPhoneEmailApplicable(Calendar calendar, String str);

        boolean isTitleEditable(String str);

        void setUserDataContainer(UserDataContainer userDataContainer);

        boolean validateAge(Calendar calendar, String str);
    }

    public interface DemographicDataResultHandler {
        void onDataCaptured(DemographicData demographicData, String str);
    }

    private final class FormCopySectionChangeListener extends FormTextWatcher implements AddressFormView.AddressFormChangeListener {
        @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceAPDemographicInfoFragment.FormTextWatcher, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CommerceAPDemographicInfoFragment.this.checkboxUseMasterUserData.setChecked(false);
            super.afterTextChanged(editable);
        }

        public void onAddressChanged(boolean z) {
            CommerceAPDemographicInfoFragment.this.checkboxUseMasterUserData.setChecked(false);
            super.afterTextChanged(null);
        }

        private FormCopySectionChangeListener() {
            super();
        }
    }

    private class FormTextWatcher implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            CommerceAPDemographicInfoFragment.this.userEditedThePage = true;
            CommerceAPDemographicInfoFragment.this.setUiState();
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

    public enum NameFields {
        TITLE,
        FIRST_NAME,
        LAST_NAME
    }

    public CommerceAPDemographicInfoFragment() {
        this.formCopySectionChangeListener = new FormCopySectionChangeListener();
        this.formTextWatcher = new FormTextWatcher();
    }

    private void addTextChangedListener(EditText editText) {
        if (editText.getVisibility() == 0) {
            editText.addTextChangedListener(this.formCopySectionChangeListener);
        } else {
            editText.removeTextChangedListener(this.formCopySectionChangeListener);
        }
    }

    private String appendAsterisk(String str) {
        return str.replace(HyperionAbstractFloatLabelTextField.ASTERISK, "") + HyperionAbstractFloatLabelTextField.ASTERISK;
    }

    private void applyPassesLabelsAndHints() {
        InternationalPhoneNumberPicker internationalPhoneNumberPicker;
        TextView textView;
        DatePickerTextField datePickerTextField;
        FloatLabelTextField floatLabelTextField;
        CountryPickerTextField countryPickerTextField;
        StatePickerTextField statePickerTextField;
        FloatLabelTextField floatLabelTextField2;
        FloatLabelTextField floatLabelTextField3;
        FloatLabelTextField floatLabelTextField4;
        FloatLabelTextField floatLabelTextField5;
        FloatLabelTextField floatLabelTextField6;
        String passesAddGuestString = getPassesAddGuestString(PassesConstant.PLACEHOLDER_ASTERISK);
        String passesAddGuestString2 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_FIRST_NAME);
        if (!y.b(passesAddGuestString2) && (floatLabelTextField6 = this.textFirstName) != null) {
            floatLabelTextField6.setLabel(passesAddGuestString2 + passesAddGuestString);
        }
        String passesAddGuestString3 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_LAST_NAME);
        if (!y.b(passesAddGuestString3) && (floatLabelTextField5 = this.textLastName) != null) {
            floatLabelTextField5.setLabel(passesAddGuestString3 + passesAddGuestString);
        }
        String passesAddGuestString4 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_ADDRESS_1);
        if (!y.b(passesAddGuestString4) && (floatLabelTextField4 = this.textAddressLine1) != null) {
            floatLabelTextField4.setLabel(passesAddGuestString4 + passesAddGuestString);
            this.textAddressLine1.getEditText().setHint(passesAddGuestString4 + passesAddGuestString);
        }
        String passesAddGuestString5 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_ADDRESS_2);
        if (!y.b(passesAddGuestString5) && (floatLabelTextField3 = this.textAddressLine2) != null) {
            floatLabelTextField3.setLabel(passesAddGuestString5);
            this.textAddressLine2.getEditText().setHint(passesAddGuestString5);
        }
        String passesAddGuestString6 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_CITY);
        if (!y.b(passesAddGuestString6) && (floatLabelTextField2 = this.textCity) != null) {
            floatLabelTextField2.setLabel(passesAddGuestString6 + passesAddGuestString);
            this.textCity.getEditText().setHint(passesAddGuestString6 + passesAddGuestString);
        }
        String passesAddGuestString7 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_STATE);
        if (!y.b(passesAddGuestString7) && (statePickerTextField = this.textState) != null) {
            statePickerTextField.setLabel(passesAddGuestString7 + passesAddGuestString);
            this.textState.getEditText().setHint(passesAddGuestString7 + passesAddGuestString);
        }
        String passesAddGuestString8 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_COUNTRY);
        if (!y.b(passesAddGuestString8) && (countryPickerTextField = this.textCountry) != null) {
            countryPickerTextField.setLabel(passesAddGuestString8 + passesAddGuestString);
            this.textCountry.getEditText().setHint(passesAddGuestString8 + passesAddGuestString);
        }
        String passesAddGuestString9 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_ZIP_CODE);
        if (!y.b(passesAddGuestString9) && (floatLabelTextField = this.textZip) != null) {
            floatLabelTextField.setLabel(passesAddGuestString9 + passesAddGuestString);
            this.textZip.getEditText().setHint(passesAddGuestString9 + passesAddGuestString);
        }
        String passesAddGuestString10 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_DATE_OF_BIRTH);
        if (!y.b(passesAddGuestString10) && (datePickerTextField = this.pickerBirthday) != null) {
            datePickerTextField.setLabel(passesAddGuestString10 + passesAddGuestString);
            this.pickerBirthday.getEditText().setHint(passesAddGuestString10 + passesAddGuestString);
        }
        String passesAddGuestString11 = getPassesAddGuestString(PassesConstant.HEADER_RESIDENCY);
        if (!y.b(passesAddGuestString11) && (textView = this.contactResidencyTitle) != null) {
            textView.setText(passesAddGuestString11);
        }
        String passesAddGuestString12 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_COUNTRY_CODE);
        if (y.b(passesAddGuestString12) || (internationalPhoneNumberPicker = this.internationalPhoneNumberPicker) == null) {
            return;
        }
        internationalPhoneNumberPicker.setLabel(passesAddGuestString12);
    }

    private void applyPassesPhoneEmailLabelsAndHints() {
        if (this.textPhone != null) {
            String passesAddGuestString = getPassesAddGuestString(PassesConstant.PLACEHOLDER_PHONE_NUMBER);
            String passesAddGuestString2 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_ASTERISK);
            if (!y.b(passesAddGuestString)) {
                this.textPhone.setLabel(passesAddGuestString + passesAddGuestString2);
                this.textPhone.getEditText().setHint(passesAddGuestString + passesAddGuestString2);
            }
            String passesAddGuestString3 = getPassesAddGuestString(PassesConstant.ERROR_PHONE_NUMBER);
            if (!y.b(passesAddGuestString3)) {
                this.textPhone.setErrorMessage(passesAddGuestString3);
            }
        }
        if (this.textEmail != null) {
            String passesAddGuestString4 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_EMAIL);
            String passesAddGuestString5 = getPassesAddGuestString(PassesConstant.PLACEHOLDER_ASTERISK);
            if (y.b(passesAddGuestString4)) {
                return;
            }
            this.textEmail.setLabel(passesAddGuestString4 + passesAddGuestString5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fillAddress(Address address) {
        if (address != null) {
            this.addressFormView.populateWithExistingAddress(address, null);
        }
    }

    private void fillNameField(PersonName personName, NameFields nameFields) {
        int i = AnonymousClass4.$SwitchMap$com$disney$wdpro$commercecheckout$ui$fragments$CommerceAPDemographicInfoFragment$NameFields[nameFields.ordinal()];
        if (i == 1) {
            this.textFirstName.setText(personName.getFirstName().d() ? (String) personName.getFirstName().c() : "");
        } else {
            if (i != 2) {
                return;
            }
            this.textLastName.setText(personName.getLastName().d() ? (String) personName.getLastName().c() : "");
        }
    }

    private String getButtonText() {
        return getPassesAddGuestString(PassesConstant.CONTINUE_BUTTON);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Calendar getCalenderFromDatePicker() {
        if (!hasText(this.pickerBirthday)) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.pickerBirthday.getDatePickerDialog().getDatePicker().getYear(), this.pickerBirthday.getDatePickerDialog().getDatePicker().getMonth(), this.pickerBirthday.getDatePickerDialog().getDatePicker().getDayOfMonth());
        return calendar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getPassesAddGuestString(String str) {
        return this.cbCommercePassesManager.getAddGuestString(str);
    }

    private boolean hasText(AbstractFloatLabelTextField abstractFloatLabelTextField) {
        return !y.b(abstractFloatLabelTextField.getEditText().getText().toString());
    }

    private boolean isEditingExistingGuest() {
        return (this.guestAssignedEntitlementId == null || Integer.toString(-1).equals(this.guestAssignedEntitlementId)) ? false : true;
    }

    private boolean isFormCompleted() {
        boolean zValidateAddress = validateAddress();
        if (this.userEditedThePage && hasText(this.textFirstName) && hasText(this.textLastName) && validateTextSize(FIRST_LAST_NAME_MAX_LENGTH, this.textFirstName, this.textLastName)) {
            return (hasText(this.textPhone) || !shouldEnablePhoneEmail()) && this.pickerBirthday.isValid() && zValidateAddress && validatePhoneAndEmail();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(Object obj) {
        this.textTerritory.setEmptyAllowed(false);
        this.countyTextField.setEmptyAllowed(false);
        this.textCanadaProvince.setEmptyAllowed(false);
        this.textState.setEmptyAllowed(false);
        addTextChangedListener(this.textTerritory.getEditText());
        addTextChangedListener(this.countyTextField.getEditText());
        addTextChangedListener(this.textCanadaProvince.getEditText());
        addTextChangedListener(this.textState.getEditText());
        if (this.textCountry.getText().toString().equals(UNITED_STATES)) {
            this.textZip.getEditText().setInputType(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view, boolean z) {
        if (z || this.pickerBirthday.isValid()) {
            return;
        }
        this.pickerBirthday.showOneTimeError(getPassesAddGuestString(PassesConstant.ERROR_DATE_OF_BIRTH));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$2(DialogInterface dialogInterface) {
        this.pickerBirthday.clearFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreateView$3(String str) {
        Calendar calenderFromDatePicker;
        if (str.isEmpty() || (calenderFromDatePicker = getCalenderFromDatePicker()) == null) {
            return false;
        }
        DemographicDataFragmentConfigurator demographicDataFragmentConfigurator = this.configurator;
        if (demographicDataFragmentConfigurator == null) {
            return true;
        }
        return demographicDataFragmentConfigurator.validateAge(calenderFromDatePicker, this.guestAssignedEntitlementId);
    }

    public static CommerceAPDemographicInfoFragment newInstance(String str, String[] strArr, String str2, UserDataContainer userDataContainer) {
        CommerceAPDemographicInfoFragment commerceAPDemographicInfoFragment = new CommerceAPDemographicInfoFragment();
        commerceAPDemographicInfoFragment.setArguments(APDemographicInfoArgumentBuilder.createInstance().withAssignedEntitlementId(str).withDefaultBirthdate(str2).withNameTitles(strArr).withUserDataContainer(userDataContainer).build());
        return commerceAPDemographicInfoFragment;
    }

    private void prefillDemographicData() {
        DemographicDataFragmentConfigurator demographicDataFragmentConfigurator = this.configurator;
        if (demographicDataFragmentConfigurator == null) {
            return;
        }
        this.userEditedThePage = true;
        if (demographicDataFragmentConfigurator.getSubTitle(this.guestAssignedEntitlementId).d()) {
            this.subTitle.setVisibility(0);
            this.subTitle.setText((CharSequence) this.configurator.getSubTitle(this.guestAssignedEntitlementId).c());
        }
        DemographicData prePopulateDemographicData = this.configurator.getPrePopulateDemographicData(this.guestAssignedEntitlementId);
        if (prePopulateDemographicData != null) {
            fillNameField(prePopulateDemographicData.getName(), NameFields.TITLE);
            fillNameField(prePopulateDemographicData.getName(), NameFields.FIRST_NAME);
            fillNameField(prePopulateDemographicData.getName(), NameFields.LAST_NAME);
            if (prePopulateDemographicData.getBirthDate() != null) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(prePopulateDemographicData.getBirthDate().getTime());
                this.pickerBirthday.w(calendar);
            } else {
                setDefaultPickerDate();
            }
            fillAddress(prePopulateDemographicData.getAddress());
            setStateOrProvince(prePopulateDemographicData.getAddress());
            Phone phone = prePopulateDemographicData.getPhone();
            this.addressFormView.setBillingPhone(phone != null ? phone.getNumber() : "");
            this.textEmail.setText(y.e(prePopulateDemographicData.getEmail()));
        }
        this.textFirstName.setEnabled(this.configurator.isFirstNameEditable(this.guestAssignedEntitlementId));
        this.textLastName.setEnabled(this.configurator.isLastNameEditable(this.guestAssignedEntitlementId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAddressFormAccessibility(boolean z) {
        if (com.disney.wdpro.support.util.b.r(getContext()).w()) {
            this.textCountry.setEnabled(!z);
            this.textAddressLine1.setEnabled(!z);
            this.textAddressLine2.setEnabled(!z);
            this.textAddressLine3.setEnabled(!z);
            this.textCity.setEnabled(!z);
            this.textState.setEnabled(!z);
            this.textZip.setEnabled(!z);
            if (z) {
                this.addressFormView.setAlpha(CERO_POINT_FOUR);
                this.addressFormView.setImportantForAccessibility(4);
            } else {
                this.addressFormView.setAlpha(1.0f);
                this.addressFormView.setImportantForAccessibility(1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCopySectionTextWatchers(boolean z) {
        if (z) {
            this.addressFormView.setAddressChangeListener(this.formCopySectionChangeListener);
            this.textEmail.getEditText().addTextChangedListener(this.formCopySectionChangeListener);
        } else {
            this.addressFormView.setAddressChangeListener((AddressFormView.AddressFormChangeListener) null);
            this.textEmail.getEditText().removeTextChangedListener(this.formCopySectionChangeListener);
        }
    }

    private void setDefaultPickerDate() {
        if (this.defaultBirthDate == null) {
            return;
        }
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new SimpleDateFormat(getString(R.string.register_calendar_default_date_format), Locale.ENGLISH).parse(this.defaultBirthDate));
            this.pickerBirthday.setDefaultDate(calendar);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setStateOrProvince(Address address) {
        if (this.configurator == null) {
            return;
        }
        Address.AddressBuilder addressBuilder = address != null ? new Address.AddressBuilder(address) : new Address.AddressBuilder();
        com.google.common.base.p<String> regionRestrictedStateCode = this.configurator.getRegionRestrictedStateCode(this.guestAssignedEntitlementId);
        if (regionRestrictedStateCode.d()) {
            addressBuilder.setStateOrProvince((String) regionRestrictedStateCode.c());
            if (this.configurator.getAffiliationType(this.guestAssignedEntitlementId).d()) {
                AffiliationType affiliationType = (AffiliationType) this.configurator.getAffiliationType(this.guestAssignedEntitlementId).c();
                if (AffiliationType.FL_RESIDENT.getId().equals(affiliationType.getId()) || AffiliationType.SOCAL_RESIDENT.getId().equals(affiliationType.getId()) || AffiliationType.CAL_RESIDENT.getId().equals(affiliationType.getId())) {
                    addressBuilder.setCountry("US");
                }
            }
            fillAddress(addressBuilder.build());
            this.textState.setEnabled(false);
            this.textCountry.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiState() {
        CharSequence text;
        this.textFirstName.setErrorMessage(getPassesAddGuestString(PassesConstant.ERROR_FIRST_NAME));
        this.textLastName.setErrorMessage(getPassesAddGuestString(PassesConstant.ERROR_LAST_NAME));
        if (!validateTextSize(FIRST_LAST_NAME_MAX_LENGTH, this.textFirstName, this.textLastName) && this.textFirstName.hasFocus()) {
            this.textFirstName.setErrorMessage(getPassesAddGuestString(PassesConstant.ERROR_LENGTH_NAME_NOT_EMPTY));
            this.textFirstName.showNotValid(true);
        }
        if (!validateTextSize(FIRST_LAST_NAME_MAX_LENGTH, this.textFirstName, this.textLastName) && this.textLastName.hasFocus()) {
            this.textLastName.setErrorMessage(getPassesAddGuestString(PassesConstant.ERROR_LENGTH_NAME_NOT_EMPTY));
            this.textLastName.showNotValid(true);
        }
        this.btnAddGuest.setEnabled(isFormCompleted());
        if (!isFormCompleted()) {
            this.btnAddGuest.setContentDescription(getPassesAddGuestString(PassesConstant.ADD_GUEST_BUTTON_ACCESSIBILITY));
            return;
        }
        String passesAddGuestString = getPassesAddGuestString(PassesConstant.ADD_GUEST_ACCESSIBILITY);
        Button button = this.btnAddGuest;
        if (y.b(passesAddGuestString)) {
            text = passesAddGuestString;
            text = this.btnAddGuest.getText();
        }
        text = passesAddGuestString;
        button.setContentDescription(text);
    }

    private void setValidationMessages() {
        String passesAddGuestString = getPassesAddGuestString(PassesConstant.ERROR_ADDRESS_EMPTY);
        this.textAddressLine1.setErrorMessage(passesAddGuestString);
        this.textAddressLine2.setErrorMessage(passesAddGuestString);
        this.textAddressLine3.setErrorMessage(passesAddGuestString);
        this.textCity.setErrorMessage(getPassesAddGuestString(PassesConstant.ERROR_CITY));
        String passesAddGuestString2 = getPassesAddGuestString(PassesConstant.ERROR_STATE_NOT_EMPTY);
        this.textState.setErrorMessage(passesAddGuestString2);
        this.textCanadaProvince.setErrorMessage(passesAddGuestString2);
        this.textZip.setErrorMessage(getPassesAddGuestString(PassesConstant.ERROR_ZIP_CODE));
        String passesAddGuestString3 = getPassesAddGuestString(PassesConstant.ERROR_COUNTRY);
        if (y.b(passesAddGuestString3)) {
            return;
        }
        this.textCountry.setErrorMessage(passesAddGuestString3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldEnablePhoneEmail() {
        DemographicDataFragmentConfigurator demographicDataFragmentConfigurator = this.configurator;
        if (demographicDataFragmentConfigurator == null) {
            return true;
        }
        return demographicDataFragmentConfigurator.isPhoneEmailApplicable(getCalenderFromDatePicker(), this.guestAssignedEntitlementId);
    }

    private boolean validateAddress() {
        return this.textAddressLine1.validate() && this.textAddressLine2.validate() && this.textAddressLine3.validate() && this.textCity.validate() && this.textZip.validate() && validateStateTerritoryProvinceCounty();
    }

    private boolean validatePhoneAndEmail() {
        if (shouldEnablePhoneEmail()) {
            return this.textEmail.isValid() && this.textPhone.isValid();
        }
        return true;
    }

    private boolean validateStateTerritoryProvinceCounty() {
        if (this.textTerritory.getVisibility() == 0) {
            return this.textTerritory.isValid();
        }
        if (this.countyTextField.getVisibility() == 0) {
            return this.countyTextField.isValid();
        }
        return this.textCanadaProvince.getVisibility() == 0 ? this.textCanadaProvince.isValid() : this.textState.isValid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean validateTextSize(int i, FloatLabelTextField... floatLabelTextFieldArr) {
        int length = 0;
        for (FloatLabelTextField floatLabelTextField : Arrays.asList(floatLabelTextFieldArr)) {
            if (floatLabelTextField.getText() != null) {
                length += floatLabelTextField.getText().length();
            }
        }
        return length <= i;
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsLinkCategory() {
        return null;
    }

    @Override // com.disney.wdpro.commercecheckout.analytics.CommerceAnalytics
    public String getAnalyticsPageDetailName() {
        return isEditingExistingGuest() ? com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData.PAGE_DETAIL_AP_DEMOGRAPHIC_EDIT_GUEST : com.disney.wdpro.commercecheckout.analytics.AnalyticsContextData.PAGE_DETAIL_AP_DEMOGRAPHIC_ADD_GUEST;
    }

    @Override // com.disney.wdpro.commons.f
    public String getAnalyticsPageName() {
        return "ignore";
    }

    protected String getGuestAssignedEntitlementId() {
        return this.guestAssignedEntitlementId;
    }

    @Override // com.disney.wdpro.commercecheckout.ui.fragments.CommerceFragment
    public String getScreenTitle() {
        return isEditingExistingGuest() ? getPassesAddGuestString(PassesConstant.EDIT_GUEST_HEADER) : getPassesAddGuestString(PassesConstant.ADD_GUEST_HEADER);
    }

    protected DemographicData getValidatedDemographicData() {
        return this.validatedDemographicData;
    }

    protected void navigateStepBack() {
        u.c(this.btnAddGuest);
        this.actionListener.navigateOneStepBack();
    }

    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        setScreenTitle();
        if (this.checkboxUseMasterUserData.getVisibility() == 0 && this.annualPassDemographicsHandler.isUsingMasterData()) {
            this.checkboxUseMasterUserData.setChecked(true);
        }
    }

    protected void onAddGuestClick() {
        this.annualPassDemographicsHandler.onDataCaptured(this.validatedDemographicData, this.guestAssignedEntitlementId);
        navigateStepBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            this.actionListener = (DemographicDataFragmentActions) activity;
            if (getArguments() != null) {
                this.configurator.setUserDataContainer(getArguments().getSerializable(USER_DATA_CONTAINER));
            }
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.getClass().getName() + " must implement " + DemographicDataFragmentActions.class.getSimpleName());
        }
    }

    @Override // com.disney.wdpro.commons.f
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.guestAssignedEntitlementId = arguments.getString(KEY_ASSIGNED_ENTITLEMENT_ID);
            this.nameTitles = arguments.getStringArray(KEY_NAME_TITLES);
            this.defaultBirthDate = arguments.getString(KEY_DEFAULT_BIRTHDATE);
        }
        if (this.guestAssignedEntitlementId == null) {
            this.guestAssignedEntitlementId = Integer.toString(-1);
        }
        String[] strArr = this.nameTitles;
        s.z((strArr == null || strArr.length == 0) ? false : true, "You must supply the name titles to use this fragment.");
    }

    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View, com.disney.wdpro.commercecheckout.ui.fragments.RegistrationAddressFormView] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        boolean z = false;
        View viewInflate = layoutInflater.inflate(R.layout.commerce_demographic_info_fragment, viewGroup, false);
        this.subTitle = (TextView) viewInflate.findViewById(R.id.txt_subTitle);
        this.textFirstName = viewInflate.findViewById(R.id.first_name_text_field);
        this.textLastName = viewInflate.findViewById(R.id.last_name_text_field);
        com.disney.wdpro.support.input.filter.d dVar = new com.disney.wdpro.support.input.filter.d();
        this.textFirstName.addFilter(dVar);
        this.textLastName.addFilter(dVar);
        ?? r6 = (RegistrationAddressFormView) viewInflate.findViewById(R.id.address_form_view);
        this.addressFormView = r6;
        this.textAddressLine1 = r6.findViewById(R.id.txt_address_line_first);
        this.textAddressLine2 = this.addressFormView.findViewById(R.id.txt_address_line_second);
        this.textAddressLine3 = this.addressFormView.findViewById(R.id.txt_address_line_third);
        this.textCity = this.addressFormView.findViewById(R.id.txt_city);
        StatePickerTextField statePickerTextFieldFindViewById = this.addressFormView.findViewById(R.id.txt_state);
        this.textState = statePickerTextFieldFindViewById;
        statePickerTextFieldFindViewById.setClearButtonEnable(false);
        this.textCountry = this.addressFormView.findViewById(R.id.txt_country);
        this.textZip = this.addressFormView.findViewById(R.id.txt_zip);
        CanadaProvincePickerTextField canadaProvincePickerTextFieldFindViewById = this.addressFormView.findViewById(R.id.txt_canada_province);
        this.textCanadaProvince = canadaProvincePickerTextFieldFindViewById;
        canadaProvincePickerTextFieldFindViewById.setClearButtonEnable(false);
        this.textTerritory = this.addressFormView.findViewById(R.id.txt_territory);
        this.countyTextField = this.addressFormView.findViewById(R.id.txt_county);
        this.internationalPhoneNumberPicker = this.addressFormView.findViewById(R.id.picker_mobile_phone_number);
        InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(6)};
        InputFilter[] inputFilterArr2 = {new InputFilter.LengthFilter(MAX_FILTER_CITY)};
        InputFilter[] inputFilterArr3 = {new InputFilter.LengthFilter(30)};
        this.textZip.getEditText().setFilters(inputFilterArr);
        this.textCity.getEditText().setFilters(inputFilterArr2);
        this.textAddressLine1.getEditText().setFilters(inputFilterArr3);
        this.textAddressLine2.getEditText().setFilters(inputFilterArr3);
        this.textAddressLine3.getEditText().setFilters(inputFilterArr3);
        setValidationMessages();
        com.disney.wdpro.support.input.validation.f fVar = new com.disney.wdpro.support.input.validation.f();
        this.textCity.addValidator(fVar);
        this.textState.addValidator(fVar);
        this.textTerritory.addValidator(fVar);
        this.countyTextField.addValidator(fVar);
        this.textCountry.addOnEntryChangeListener(new PickerTextField.a() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.a
            public final void onSelectionChanged(Object obj) {
                this.a.lambda$onCreateView$0(obj);
            }
        });
        FloatLabelTextField floatLabelTextField = this.textTerritory;
        floatLabelTextField.setLabel(appendAsterisk(floatLabelTextField.getLabel()));
        FloatLabelTextField floatLabelTextField2 = this.countyTextField;
        floatLabelTextField2.setLabel(appendAsterisk(floatLabelTextField2.getLabel()));
        CanadaProvincePickerTextField canadaProvincePickerTextField = this.textCanadaProvince;
        canadaProvincePickerTextField.setLabel(appendAsterisk(canadaProvincePickerTextField.getLabel()));
        StatePickerTextField statePickerTextField = this.textState;
        statePickerTextField.setLabel(appendAsterisk(statePickerTextField.getLabel()));
        DatePickerTextField datePickerTextFieldFindViewById = viewInflate.findViewById(R.id.birthday_picker);
        this.pickerBirthday = datePickerTextFieldFindViewById;
        datePickerTextFieldFindViewById.setMaxDate(Calendar.getInstance());
        this.pickerBirthday.l(this.onDateSetListener);
        this.pickerBirthday.setClearButtonEnable(false);
        this.pickerBirthday.setIsNotValidShownOnFocus(true);
        this.pickerBirthday.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z2) {
                this.a.lambda$onCreateView$1(view, z2);
            }
        });
        this.pickerBirthday.getDatePickerDialog().setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.c
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.a.lambda$onCreateView$2(dialogInterface);
            }
        });
        this.contactResidencyTitle = (TextView) viewInflate.findViewById(R.id.ap_commerce_contact_and_residence_info_title);
        applyPassesLabelsAndHints();
        this.checkboxUseMasterUserData = (CheckBox) viewInflate.findViewById(R.id.ap_commerce_contact_and_residence_info_check_box);
        if (this.annualPassDemographicsHandler.getMasterData() != null && this.configurator.canUseMasterData()) {
            this.checkboxUseMasterUserData.setVisibility(0);
            PersonName name = this.annualPassDemographicsHandler.getMasterData().getName();
            if (name != null && name.getFirstName().d()) {
                z = true;
            }
            s.z(z, "You must provide master user name and at least first name of the master user to user the sync with master checkbox functionality.");
            String str = (String) name.getFirstName().c();
            String str2 = "";
            String str3 = name.getLastName().d() ? (String) name.getLastName().c() : "";
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            if (!y.b(str3)) {
                str2 = " " + str3;
            }
            sb.append(str2);
            String string = sb.toString();
            this.checkboxUseMasterUserData.setText(getPassesAddGuestString(PassesConstant.PLACEHOLDER_PRIMARY_GUEST_CHECKBOX).replace("[guest]", string));
            String passesAddGuestString = getPassesAddGuestString(PassesConstant.CHECK_BOX_ACCESSIBILITY);
            if (!y.b(passesAddGuestString)) {
                this.checkboxUseMasterUserData.setContentDescription(passesAddGuestString.replace("[guest]", string));
            }
            this.checkboxUseMasterUserData.setOnCheckedChangeListener(this.useMasterDataCheckboxListener);
        }
        this.textPhone = viewInflate.findViewById(R.id.fltf_mobile_phone_number);
        this.phoneNumberPicker = viewInflate.findViewById(R.id.picker_mobile_phone_number);
        applyPassesPhoneEmailLabelsAndHints();
        FloatLabelTextField floatLabelTextFieldFindViewById = viewInflate.findViewById(R.id.email_text_field);
        this.textEmail = floatLabelTextFieldFindViewById;
        floatLabelTextFieldFindViewById.addValidator(new com.disney.wdpro.support.input.validation.d(getString(R.string.regex_china_email)));
        this.textEmail.setErrorMessage(getPassesAddGuestString(PassesConstant.ERROR_EMAIL));
        applyPassesPhoneEmailLabelsAndHints();
        prefillDemographicData();
        this.pickerBirthday.addValidator(new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.commercecheckout.ui.fragments.d
            public final boolean validate(String str4) {
                return this.a.lambda$onCreateView$3(str4);
            }
        });
        Button button = (Button) viewInflate.findViewById(R.id.btn_add_guest);
        this.btnAddGuest = button;
        button.setText(getButtonText());
        this.btnAddGuest.setOnClickListener(this.saveUserInput);
        this.textFirstName.getEditText().addTextChangedListener(this.formTextWatcher);
        this.textLastName.getEditText().addTextChangedListener(this.formTextWatcher);
        this.pickerBirthday.getEditText().addTextChangedListener(this.formTextWatcher);
        this.textPhone.getEditText().addTextChangedListener(this.formTextWatcher);
        setCopySectionTextWatchers(true);
        setUiState();
        return viewInflate;
    }
}
