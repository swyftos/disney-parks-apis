package com.disney.wdpro.commercecheckout.ui.couchbase;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b/\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u00064"}, d2 = {"Lcom/disney/wdpro/commercecheckout/ui/couchbase/PassesConstant;", "", "<init>", "()V", "ADD_GUEST_ACCESSIBILITY", "", "ADD_GUEST_BUTTON_ACCESSIBILITY", "ADD_GUEST_HEADER", "CHECK_BOX_ACCESSIBILITY", "CHILD_SUBTITLE_ACCESSIBILITY", "DEFAULT_STATE", "DROPDOWN_ACCESSIBILITY", "EDIT_GUEST_ACCESSIBILITY", "EDIT_GUEST_HEADER", "ERROR_ADDRESS_EMPTY", "ERROR_ADDRESS_NOT_EMPTY", "ERROR_CITY", "ERROR_COUNTRY", "ERROR_DATE_OF_BIRTH", "ERROR_EMAIL", "ERROR_FIRST_NAME", "ERROR_LAST_NAME", "ERROR_LENGTH_NAME_NOT_EMPTY", "ERROR_MISMATCH_AGE", "ERROR_NAME_NOT_EMPTY", "ERROR_PHONE_NUMBER", "ERROR_STATE", "ERROR_STATE_NOT_EMPTY", "ERROR_TITLE", "ERROR_ZIP_CODE", "HEADER", "PLACEHOLDER_CHECKBOX", "PLACEHOLDER_ADDRESS_1", "PLACEHOLDER_ADDRESS_2", "PLACEHOLDER_ASTERISK", "PLACEHOLDER_CITY", "PLACEHOLDER_COUNTRY", "PLACEHOLDER_DATE_OF_BIRTH", "PLACEHOLDER_EMAIL", "PLACEHOLDER_FIRST_NAME", "PLACEHOLDER_LAST_NAME", "PLACEHOLDER_PHONE_NUMBER", "PLACEHOLDER_PROVINCE", "PLACEHOLDER_STATE", "PLACEHOLDER_STATE_OTHERS", "PLACEHOLDER_TITLE", "PLACEHOLDER_ZIP_CODE", "CONTINUE_BUTTON", "HEADER_RESIDENCY", "PLACEHOLDER_PRIMARY_GUEST_CHECKBOX", "ERROR_COUNTRY_CODE", "PLACEHOLDER_COUNTRY_CODE", "commerce-checkout-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class PassesConstant {

    @NotNull
    public static final String ADD_GUEST_ACCESSIBILITY = "addGuestAccessibility";

    @NotNull
    public static final String ADD_GUEST_BUTTON_ACCESSIBILITY = "addGuestButtonAccessibility";

    @NotNull
    public static final String ADD_GUEST_HEADER = "addGuestHeader";

    @NotNull
    public static final String CHECK_BOX_ACCESSIBILITY = "checkBoxAccessibility";

    @NotNull
    public static final String CHILD_SUBTITLE_ACCESSIBILITY = "childSubtitleAccessibility";

    @NotNull
    public static final String CONTINUE_BUTTON = "continueButton";

    @NotNull
    public static final String DEFAULT_STATE = "defaultState";

    @NotNull
    public static final String DROPDOWN_ACCESSIBILITY = "dropdownAccessibility";

    @NotNull
    public static final String EDIT_GUEST_ACCESSIBILITY = "editGuestAccessibility";

    @NotNull
    public static final String EDIT_GUEST_HEADER = "editGuestHeader";

    @NotNull
    public static final String ERROR_ADDRESS_EMPTY = "errorAddressEmpty";

    @NotNull
    public static final String ERROR_ADDRESS_NOT_EMPTY = "errorAddressNotEmpty";

    @NotNull
    public static final String ERROR_CITY = "errorCity";

    @NotNull
    public static final String ERROR_COUNTRY = "errorCountry";

    @NotNull
    public static final String ERROR_COUNTRY_CODE = "errorCountryCode";

    @NotNull
    public static final String ERROR_DATE_OF_BIRTH = "errorDateOfBirth";

    @NotNull
    public static final String ERROR_EMAIL = "errorEmail";

    @NotNull
    public static final String ERROR_FIRST_NAME = "errorFirstName";

    @NotNull
    public static final String ERROR_LAST_NAME = "errorLastName";

    @NotNull
    public static final String ERROR_LENGTH_NAME_NOT_EMPTY = "errorLengthNameNotEmpty";

    @NotNull
    public static final String ERROR_MISMATCH_AGE = "errorMismatchAge";

    @NotNull
    public static final String ERROR_NAME_NOT_EMPTY = "errorNameNotEmpty";

    @NotNull
    public static final String ERROR_PHONE_NUMBER = "errorPhoneNumber";

    @NotNull
    public static final String ERROR_STATE = "errorState";

    @NotNull
    public static final String ERROR_STATE_NOT_EMPTY = "errorStateNotEmpty";

    @NotNull
    public static final String ERROR_TITLE = "errorTitle";

    @NotNull
    public static final String ERROR_ZIP_CODE = "errorZipCode";

    @NotNull
    public static final String HEADER = "header";

    @NotNull
    public static final String HEADER_RESIDENCY = "headerResidency";

    @NotNull
    public static final PassesConstant INSTANCE = new PassesConstant();

    @NotNull
    public static final String PLACEHOLDER_ADDRESS_1 = "placeholderAddress1";

    @NotNull
    public static final String PLACEHOLDER_ADDRESS_2 = "placeholderAddress2";

    @NotNull
    public static final String PLACEHOLDER_ASTERISK = "placeholderAsterisk";

    @NotNull
    public static final String PLACEHOLDER_CHECKBOX = "placeholder.checkbox";

    @NotNull
    public static final String PLACEHOLDER_CITY = "placeholderCity";

    @NotNull
    public static final String PLACEHOLDER_COUNTRY = "placeholderCountry";

    @NotNull
    public static final String PLACEHOLDER_COUNTRY_CODE = "placeHolderCountryCode";

    @NotNull
    public static final String PLACEHOLDER_DATE_OF_BIRTH = "placeholderDateOfBirth";

    @NotNull
    public static final String PLACEHOLDER_EMAIL = "placeholderEmail";

    @NotNull
    public static final String PLACEHOLDER_FIRST_NAME = "placeholderFirstName";

    @NotNull
    public static final String PLACEHOLDER_LAST_NAME = "placeholderLastName";

    @NotNull
    public static final String PLACEHOLDER_PHONE_NUMBER = "placeholderPhoneNumber";

    @NotNull
    public static final String PLACEHOLDER_PRIMARY_GUEST_CHECKBOX = "placeholderPrimaryGuestCheckbox";

    @NotNull
    public static final String PLACEHOLDER_PROVINCE = "placeholderProvince";

    @NotNull
    public static final String PLACEHOLDER_STATE = "placeholderState";

    @NotNull
    public static final String PLACEHOLDER_STATE_OTHERS = "placeholderStateOthers";

    @NotNull
    public static final String PLACEHOLDER_TITLE = "placeholderTitle";

    @NotNull
    public static final String PLACEHOLDER_ZIP_CODE = "placeholderZipCode";

    private PassesConstant() {
    }
}
