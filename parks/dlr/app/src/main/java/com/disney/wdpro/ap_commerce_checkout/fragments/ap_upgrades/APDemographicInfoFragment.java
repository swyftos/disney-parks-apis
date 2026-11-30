package com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades;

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
import com.disney.wdpro.analytics.k;
import com.disney.wdpro.ap_commerce_checkout.ApPassHolderDemographicDataManager;
import com.disney.wdpro.ap_commerce_checkout.R;
import com.disney.wdpro.ap_commerce_checkout.views.APRegistrationAddressFormView;
import com.disney.wdpro.base_sales_ui_lib.fragments.SalesBaseFragment;
import com.disney.wdpro.base_sales_ui_lib.interfaces.BaseSalesActions;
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
import com.disney.wdpro.support.input.validation.f;
import com.disney.wdpro.support.international_phone_numbers.InternationalPhoneNumbersView;
import com.disney.wdpro.support.util.u;
import com.disney.wdpro.ticket_sales_base_lib.business.WebStoreId;
import com.disney.wdpro.ticket_sales_base_lib.business.checkout.UserDataContainer;
import com.disney.wdpro.ticket_sales_base_lib.business.product.AffiliationType;
import com.disney.wdpro.ticket_sales_base_lib.business.product.DemographicData;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public class APDemographicInfoFragment extends SalesBaseFragment {
    private static final int ADDRESS_MAX_LENGTH = 30;
    private static final float CERO_POINT_FOUR = 0.4f;
    private static final String EMPTY_STRING = "";
    private static final int FIRST_LAST_NAME_MAX_LENGTH = 35;
    private static final boolean IS_TRANSACTIONAL = true;
    private static final String KEY_ADDRESS_NOT_PRE_POPULATED = "key.default.address.notprepopulated";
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
    private APRegistrationAddressFormView addressFormView;
    private Button btnAddGuest;
    private CheckBox checkboxUseMasterUserData;
    private DemographicDataFragmentConfigurator configurator;
    private FloatLabelTextField countyTextField;
    private String defaultBirthDate;
    private FormCopySectionChangeListener formCopySectionChangeListener;
    private FormTextWatcher formTextWatcher;
    private String guestAssignedEntitlementId;
    private InternationalPhoneNumbersView internationalPhoneNumbersView;
    private boolean isAddressNotPrePopulated;
    private String[] nameTitles;
    private DatePickerTextField pickerBirthday;
    private DemographicDataResultHandler resultHandler;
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
    private DatePickerDialog.OnDateSetListener onDateSetListener = new DatePickerDialog.OnDateSetListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.1
        @Override // android.app.DatePickerDialog.OnDateSetListener
        public void onDateSet(DatePicker datePicker, int i, int i2, int i3) {
            APDemographicInfoFragment.this.userEditedThePage = true;
            APDemographicInfoFragment.this.setUiState();
        }
    };
    private final CompoundButton.OnCheckedChangeListener useMasterDataCheckboxListener = new CompoundButton.OnCheckedChangeListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.2
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                APDemographicInfoFragment.this.setCopySectionTextWatchers(false);
                DemographicData masterData = APDemographicInfoFragment.this.configurator.getMasterData();
                APDemographicInfoFragment.this.fillAddress(masterData.getAddress());
                APDemographicInfoFragment.this.setStateOrProvince(masterData.getAddress());
                APDemographicInfoFragment.this.addressFormView.setBillingPhone(masterData.getPhone() != null ? masterData.getPhone().getNumber() : APDemographicInfoFragment.EMPTY_STRING);
                APDemographicInfoFragment.this.textEmail.setText(y.e(masterData.getEmail()));
                APDemographicInfoFragment.this.setCopySectionTextWatchers(true);
            }
            APDemographicInfoFragment.this.setAddressFormAccessibility(z);
            APDemographicInfoFragment.this.userEditedThePage = true;
            APDemographicInfoFragment.this.setUiState();
        }
    };

    /* JADX INFO: renamed from: com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment$3, reason: invalid class name */
    static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$disney$wdpro$ap_commerce_checkout$ApPassHolderDemographicDataManager$NameFields;

        static {
            int[] iArr = new int[ApPassHolderDemographicDataManager.NameFields.values().length];
            $SwitchMap$com$disney$wdpro$ap_commerce_checkout$ApPassHolderDemographicDataManager$NameFields = iArr;
            try {
                iArr[ApPassHolderDemographicDataManager.NameFields.FIRST_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$disney$wdpro$ap_commerce_checkout$ApPassHolderDemographicDataManager$NameFields[ApPassHolderDemographicDataManager.NameFields.LAST_NAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class APDemographicInfoArgumentBuilder {
        private String assignedEntitlementId;
        private String defaultBirthday;
        private boolean isAddressNotPrePopulated;
        private String[] titles;
        private UserDataContainer userDataContainer;

        public static APDemographicInfoArgumentBuilder createInstance() {
            return new APDemographicInfoArgumentBuilder();
        }

        public Bundle build() {
            Bundle bundle = new Bundle();
            bundle.putString(APDemographicInfoFragment.KEY_ASSIGNED_ENTITLEMENT_ID, this.assignedEntitlementId);
            bundle.putStringArray(APDemographicInfoFragment.KEY_NAME_TITLES, this.titles);
            bundle.putString(APDemographicInfoFragment.KEY_DEFAULT_BIRTHDATE, this.defaultBirthday);
            bundle.putSerializable(APDemographicInfoFragment.USER_DATA_CONTAINER, this.userDataContainer);
            bundle.putBoolean(APDemographicInfoFragment.KEY_ADDRESS_NOT_PRE_POPULATED, this.isAddressNotPrePopulated);
            return bundle;
        }

        public APDemographicInfoArgumentBuilder withAddressNotPrePopulated(boolean z) {
            this.isAddressNotPrePopulated = z;
            return this;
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

    public interface DemographicDataFragmentActions extends BaseSalesActions {
        DemographicDataFragmentConfigurator getFragmentConfigurator();

        DemographicDataResultHandler getResultHandler();
    }

    public interface DemographicDataFragmentConfigurator {
        p<AffiliationType> getAffiliationType(String str);

        DemographicData getMasterData();

        DemographicData getPrePopulateDemographicData(String str);

        p<String> getRegionRestrictedStateCode(String str);

        p<String> getSubTitle(String str);

        WebStoreId getWebStoreId();

        boolean isFirstNameEditable(String str);

        boolean isLastNameEditable(String str);

        boolean isPhoneEmailApplicable(Calendar calendar, String str);

        boolean isSyncMaster(String str);

        boolean isTitleEditable(String str);

        void setUserDataContainer(UserDataContainer userDataContainer);

        boolean showSyncMasterCheckbox(String str);

        boolean validateAge(Calendar calendar, String str);
    }

    public interface DemographicDataResultHandler {
        void onDataCaptured(DemographicData demographicData, String str);
    }

    private final class FormCopySectionChangeListener extends FormTextWatcher implements AddressFormView.AddressFormChangeListener {
        @Override // com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment.FormTextWatcher, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            APDemographicInfoFragment.this.checkboxUseMasterUserData.setChecked(false);
            super.afterTextChanged(editable);
        }

        public void onAddressChanged(boolean z) {
            APDemographicInfoFragment.this.checkboxUseMasterUserData.setChecked(false);
            super.afterTextChanged(null);
        }

        private FormCopySectionChangeListener() {
            super();
        }
    }

    private class FormTextWatcher implements TextWatcher {
        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            APDemographicInfoFragment.this.userEditedThePage = true;
            APDemographicInfoFragment.this.setUiState();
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

    public APDemographicInfoFragment() {
        this.formCopySectionChangeListener = new FormCopySectionChangeListener();
        this.formTextWatcher = new FormTextWatcher();
    }

    public static /* synthetic */ void X(View view, boolean z) {
    }

    private void addTextChangedListener(EditText editText) {
        if (editText.getVisibility() == 0) {
            editText.addTextChangedListener(this.formCopySectionChangeListener);
        } else {
            editText.removeTextChangedListener(this.formCopySectionChangeListener);
        }
    }

    private String appendAsterisk(String str) {
        return str.replace("*", EMPTY_STRING) + "*";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fillAddress(Address address) {
        if (address != null) {
            this.addressFormView.populateWithExistingAddress(address, null);
        }
    }

    private void fillNameField(PersonName personName, ApPassHolderDemographicDataManager.NameFields nameFields) {
        int i = AnonymousClass3.$SwitchMap$com$disney$wdpro$ap_commerce_checkout$ApPassHolderDemographicDataManager$NameFields[nameFields.ordinal()];
        String str = EMPTY_STRING;
        if (i == 1) {
            FloatLabelTextField floatLabelTextField = this.textFirstName;
            if (personName.getFirstName().d()) {
                str = (String) personName.getFirstName().c();
            }
            floatLabelTextField.setText(str);
            return;
        }
        if (i != 2) {
            return;
        }
        FloatLabelTextField floatLabelTextField2 = this.textLastName;
        if (personName.getLastName().d()) {
            str = (String) personName.getLastName().c();
        }
        floatLabelTextField2.setText(str);
    }

    private boolean hasText(AbstractFloatLabelTextField abstractFloatLabelTextField) {
        return !y.b(abstractFloatLabelTextField.getEditText().getText().toString());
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
        } else {
            this.textAddressLine3.setVisibility(8);
        }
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

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.fragment.app.Fragment, com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.APDemographicInfoFragment] */
    public static APDemographicInfoFragment newInstance(String str, String[] strArr, String str2, UserDataContainer userDataContainer) {
        ?? aPDemographicInfoFragment = new APDemographicInfoFragment();
        aPDemographicInfoFragment.setArguments(APDemographicInfoArgumentBuilder.createInstance().withAssignedEntitlementId(str).withDefaultBirthdate(str2).withNameTitles(strArr).withUserDataContainer(userDataContainer).build());
        return aPDemographicInfoFragment;
    }

    private void prefillDemographicData() {
        DemographicDataFragmentConfigurator demographicDataFragmentConfigurator = this.configurator;
        if (demographicDataFragmentConfigurator == null) {
            return;
        }
        this.userEditedThePage = true;
        if (demographicDataFragmentConfigurator.getSubTitle(this.guestAssignedEntitlementId).d()) {
            this.subTitle.setVisibility(0);
        }
        DemographicData prePopulateDemographicData = this.configurator.getPrePopulateDemographicData(this.guestAssignedEntitlementId);
        if (prePopulateDemographicData != null) {
            fillNameField(prePopulateDemographicData.getName(), ApPassHolderDemographicDataManager.NameFields.TITLE);
            fillNameField(prePopulateDemographicData.getName(), ApPassHolderDemographicDataManager.NameFields.FIRST_NAME);
            fillNameField(prePopulateDemographicData.getName(), ApPassHolderDemographicDataManager.NameFields.LAST_NAME);
            if (prePopulateDemographicData.getBirthDate() != null) {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(prePopulateDemographicData.getBirthDate().getTime());
                this.pickerBirthday.w(calendar);
            } else {
                setDefaultPickerDate();
            }
            fillAddress(prePopulateDemographicData.getAddress());
            boolean z = this.isAddressNotPrePopulated;
            String number = EMPTY_STRING;
            if (z) {
                this.textAddressLine1.setText(EMPTY_STRING);
                this.textAddressLine2.setText(EMPTY_STRING);
                this.textCity.setText(EMPTY_STRING);
                this.textState.setText(EMPTY_STRING);
                this.textZip.setText(EMPTY_STRING);
            }
            Phone phone = prePopulateDemographicData.getPhone();
            APRegistrationAddressFormView aPRegistrationAddressFormView = this.addressFormView;
            if (phone != null) {
                number = phone.getNumber();
            }
            aPRegistrationAddressFormView.setBillingPhone(number);
            this.textEmail.setText(y.e(prePopulateDemographicData.getEmail()));
        }
        setStateOrProvince(null);
        this.textFirstName.setEnabled(this.configurator.isFirstNameEditable(this.guestAssignedEntitlementId));
        this.textLastName.setEnabled(this.configurator.isLastNameEditable(this.guestAssignedEntitlementId));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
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
    public void setAddressFormAccessibility(boolean z) {
        if (com.disney.wdpro.support.util.b.r(getContext()).w()) {
            this.textCountry.setEnabled(!z);
            this.textAddressLine1.setEnabled(!z);
            this.textAddressLine2.setEnabled(!z);
            this.textAddressLine3.setEnabled(!z);
            this.textCity.setEnabled(!z);
            this.textState.setEnabled(!z);
            this.textZip.setEnabled(!z);
            this.addressFormView.setAlpha(z ? CERO_POINT_FOUR : 1.0f);
            this.addressFormView.updateViewsForAccessibility(z);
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

    /* JADX WARN: Multi-variable type inference failed */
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
        p<String> regionRestrictedStateCode = this.configurator.getRegionRestrictedStateCode(this.guestAssignedEntitlementId);
        if (regionRestrictedStateCode.d()) {
            addressBuilder.setStateOrProvince((String) regionRestrictedStateCode.c());
            if (this.configurator.getAffiliationType(this.guestAssignedEntitlementId).d()) {
                AffiliationType affiliationType = (AffiliationType) this.configurator.getAffiliationType(this.guestAssignedEntitlementId).c();
                if (AffiliationType.FL_RESIDENT.getId().equals(affiliationType.getId()) || AffiliationType.SOCAL_RESIDENT.getId().equals(affiliationType.getId()) || AffiliationType.CAL_RESIDENT.getId().equals(affiliationType.getId())) {
                    addressBuilder.setCountry(US);
                }
            }
            fillAddress(addressBuilder.build());
            this.textState.setEnabled(false);
            this.textCountry.setEnabled(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setUiState() {
        if (!validateTextSize(FIRST_LAST_NAME_MAX_LENGTH, this.textFirstName, this.textLastName) && this.textFirstName.hasFocus()) {
            this.textFirstName.showNotValid(true);
        }
        if (!validateTextSize(FIRST_LAST_NAME_MAX_LENGTH, this.textFirstName, this.textLastName) && this.textLastName.hasFocus()) {
            this.textLastName.showNotValid(true);
        }
        this.btnAddGuest.setEnabled(isFormCompleted());
        if (isFormCompleted()) {
            Button button = this.btnAddGuest;
            button.setContentDescription(button.getText());
        }
    }

    private void setValidationMessages() {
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

    public String getAnalyticsPageName() {
        return k.IGNORE;
    }

    public Calendar getCalenderFromDatePicker() {
        if (!hasText(this.pickerBirthday)) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.set(this.pickerBirthday.getDatePickerDialog().getDatePicker().getYear(), this.pickerBirthday.getDatePickerDialog().getDatePicker().getMonth(), this.pickerBirthday.getDatePickerDialog().getDatePicker().getDayOfMonth());
        return calendar;
    }

    protected String getGuestAssignedEntitlementId() {
        return this.guestAssignedEntitlementId;
    }

    protected DemographicDataResultHandler getResultHandler() {
        return this.resultHandler;
    }

    protected CharSequence getTitle() {
        return null;
    }

    protected DemographicData getValidatedDemographicData() {
        return this.validatedDemographicData;
    }

    public boolean isFormCompleted() {
        return this.userEditedThePage && hasText(this.textFirstName) && hasText(this.textLastName) && validateTextSize(FIRST_LAST_NAME_MAX_LENGTH, this.textFirstName, this.textLastName) && this.pickerBirthday.isValid() && validateAddress() && validatePhoneAndEmail();
    }

    protected void navigateStepBack() {
        u.c(this.btnAddGuest);
        this.actionListener.navigateOneStepBack();
    }

    protected void onAddGuestClick() {
        this.resultHandler.onDataCaptured(this.validatedDemographicData, this.guestAssignedEntitlementId);
        navigateStepBack();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onAttach(Activity activity) {
        UserDataContainer serializable;
        super.onAttach(activity);
        try {
            DemographicDataFragmentActions demographicDataFragmentActions = (DemographicDataFragmentActions) activity;
            this.actionListener = demographicDataFragmentActions;
            DemographicDataResultHandler resultHandler = demographicDataFragmentActions.getResultHandler();
            this.resultHandler = resultHandler;
            s.t(resultHandler, "DemographicInfoFragment instantiated without a result handler.");
            this.configurator = this.actionListener.getFragmentConfigurator();
            if (getArguments() == null || (serializable = getArguments().getSerializable(USER_DATA_CONTAINER)) == null) {
                return;
            }
            this.configurator.setUserDataContainer(serializable);
        } catch (ClassCastException unused) {
            throw new ClassCastException(activity.getClass().getName() + " must implement " + DemographicDataFragmentActions.class.getSimpleName());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.guestAssignedEntitlementId = arguments.getString(KEY_ASSIGNED_ENTITLEMENT_ID);
            this.nameTitles = arguments.getStringArray(KEY_NAME_TITLES);
            this.defaultBirthDate = arguments.getString(KEY_DEFAULT_BIRTHDATE);
            this.isAddressNotPrePopulated = arguments.getBoolean(KEY_ADDRESS_NOT_PRE_POPULATED);
        }
        if (this.guestAssignedEntitlementId == null) {
            this.guestAssignedEntitlementId = Integer.toString(-1);
        }
        String[] strArr = this.nameTitles;
        s.z((strArr == null || strArr.length == 0) ? false : true, "You must supply the name titles to use this fragment.");
        DemographicDataFragmentConfigurator demographicDataFragmentConfigurator = this.configurator;
        if (demographicDataFragmentConfigurator != null) {
            ((SalesBaseFragment) this).ticketSalesAnalyticsHelper.initHelper(demographicDataFragmentConfigurator.getWebStoreId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13, types: [android.view.View, com.disney.wdpro.ap_commerce_checkout.views.APRegistrationAddressFormView] */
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
        View viewInflate = layoutInflater.inflate(R.layout.ap_commerce_demographic_info_fragment, viewGroup, false);
        this.subTitle = (TextView) viewInflate.findViewById(R.id.txt_subTitle);
        this.textFirstName = viewInflate.findViewById(R.id.first_name_text_field);
        this.textLastName = viewInflate.findViewById(R.id.last_name_text_field);
        com.disney.wdpro.support.input.filter.d dVar = new com.disney.wdpro.support.input.filter.d();
        this.textFirstName.addFilter(dVar);
        this.textLastName.addFilter(dVar);
        ?? r10 = (APRegistrationAddressFormView) viewInflate.findViewById(R.id.address_form_view);
        this.addressFormView = r10;
        this.textAddressLine1 = r10.findViewById(R.id.txt_address_line_first);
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
        this.internationalPhoneNumbersView = this.addressFormView.findViewById(R.id.international_form_view);
        InputFilter[] inputFilterArr = {new InputFilter.LengthFilter(6)};
        InputFilter[] inputFilterArr2 = {new InputFilter.LengthFilter(MAX_FILTER_CITY)};
        InputFilter[] inputFilterArr3 = {new InputFilter.LengthFilter(30)};
        this.textZip.getEditText().setFilters(inputFilterArr);
        this.textCity.getEditText().setFilters(inputFilterArr2);
        this.textAddressLine1.getEditText().setFilters(inputFilterArr3);
        this.textAddressLine2.getEditText().setFilters(inputFilterArr3);
        this.textAddressLine3.getEditText().setFilters(inputFilterArr3);
        setValidationMessages();
        f fVar = new f();
        this.textCity.addValidator(fVar);
        this.textState.addValidator(fVar);
        this.textTerritory.addValidator(fVar);
        this.countyTextField.addValidator(fVar);
        this.textCountry.addOnEntryChangeListener(new PickerTextField.a() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.a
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
        this.pickerBirthday.getEditText().setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.b
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                APDemographicInfoFragment.X(view, z);
            }
        });
        this.pickerBirthday.getDatePickerDialog().setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.c
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                this.a.lambda$onCreateView$2(dialogInterface);
            }
        });
        this.checkboxUseMasterUserData = (CheckBox) viewInflate.findViewById(R.id.ap_commerce_contact_and_residence_info_check_box);
        DemographicDataFragmentConfigurator demographicDataFragmentConfigurator = this.configurator;
        if (demographicDataFragmentConfigurator != null && demographicDataFragmentConfigurator.getMasterData() != null && this.configurator.showSyncMasterCheckbox(this.guestAssignedEntitlementId)) {
            this.checkboxUseMasterUserData.setVisibility(0);
            PersonName name = this.configurator.getMasterData().getName();
            s.z(name != null && name.getFirstName().d(), "You must provide master user name and atleasr first name of the master user to user the sync with master checkbox functionality.");
            this.checkboxUseMasterUserData.setChecked(this.configurator.isSyncMaster(this.guestAssignedEntitlementId));
            this.checkboxUseMasterUserData.setOnCheckedChangeListener(this.useMasterDataCheckboxListener);
        }
        FloatLabelTextField floatLabelTextFieldFindViewById = viewInflate.findViewById(R.id.fltf_mobile_phone_number);
        this.textPhone = floatLabelTextFieldFindViewById;
        floatLabelTextFieldFindViewById.setEmptyAllowed(false);
        FloatLabelTextField floatLabelTextFieldFindViewById2 = viewInflate.findViewById(R.id.email_text_field);
        this.textEmail = floatLabelTextFieldFindViewById2;
        floatLabelTextFieldFindViewById2.addValidator(new com.disney.wdpro.support.input.validation.d(getString(R.string.regex_china_email)));
        prefillDemographicData();
        this.pickerBirthday.addValidator(new com.disney.wdpro.support.input.validation.e() { // from class: com.disney.wdpro.ap_commerce_checkout.fragments.ap_upgrades.d
            public final boolean validate(String str) {
                return this.a.lambda$onCreateView$3(str);
            }
        });
        this.btnAddGuest = (Button) viewInflate.findViewById(R.id.btn_add_guest);
        this.textFirstName.getEditText().addTextChangedListener(this.formTextWatcher);
        this.textLastName.getEditText().addTextChangedListener(this.formTextWatcher);
        this.pickerBirthday.getEditText().addTextChangedListener(this.formTextWatcher);
        setCopySectionTextWatchers(true);
        setUiState();
        return viewInflate;
    }

    public boolean shouldEnablePhoneEmail() {
        DemographicDataFragmentConfigurator demographicDataFragmentConfigurator = this.configurator;
        if (demographicDataFragmentConfigurator == null) {
            return true;
        }
        return demographicDataFragmentConfigurator.isPhoneEmailApplicable(getCalenderFromDatePicker(), this.guestAssignedEntitlementId);
    }

    public boolean validateTextSize(int i, FloatLabelTextField... floatLabelTextFieldArr) {
        int length = 0;
        for (FloatLabelTextField floatLabelTextField : Arrays.asList(floatLabelTextFieldArr)) {
            if (floatLabelTextField.getText() != null) {
                length += floatLabelTextField.getText().length();
            }
        }
        return length <= i;
    }
}
