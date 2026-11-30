package com.disney.wdpro.eservices_ui.olci.viewmodels;

import androidx.lifecycle.r1;
import com.disney.wdpro.eservices_ui.commons.dto.Constants;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressDetailView;
import com.disney.wdpro.eservices_ui.olci.data.dto.content.AddressErrors;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressCountryListRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRegexValidationRepository;
import com.disney.wdpro.eservices_ui.olci.domain.repository.AddressRepository;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.AddressUIState;
import com.disney.wdpro.eservices_ui.olci.ui.screens.model.FormType;
import com.disney.wdpro.service.model.Address;
import com.disney.wdpro.support.input.validation.d;
import fb.m;
import java.util.List;
import java.util.Locale;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import zm0.d0;
import zm0.k;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001NB!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001e\u0010\u0019J\u000f\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0015\u0010%\u001a\u00020\"2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\u00020\"2\u0006\u0010'\u001a\u00020\n¢\u0006\u0004\b(\u0010&J\u0015\u0010*\u001a\u00020\"2\u0006\u0010)\u001a\u00020\n¢\u0006\u0004\b*\u0010&J\u0015\u0010,\u001a\u00020\"2\u0006\u0010+\u001a\u00020\n¢\u0006\u0004\b,\u0010&J\u0015\u0010.\u001a\u00020\"2\u0006\u0010-\u001a\u00020\n¢\u0006\u0004\b.\u0010&J\u0015\u0010/\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\n¢\u0006\u0004\b/\u0010&J\u001b\u00102\u001a\u00020\"2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\"00¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020\n¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\n¢\u0006\u0004\b6\u00105J\r\u00107\u001a\u00020\n¢\u0006\u0004\b7\u00105J\r\u00108\u001a\u00020\n¢\u0006\u0004\b8\u00105J\u0015\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\n¢\u0006\u0004\b:\u0010\u0015J\r\u0010;\u001a\u00020\n¢\u0006\u0004\b;\u00105J\r\u0010<\u001a\u00020\"¢\u0006\u0004\b<\u0010$J\u0015\u0010>\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\n¢\u0006\u0004\b>\u0010\u0019J\u0015\u0010?\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\n¢\u0006\u0004\b?\u0010\u0019J\u0015\u0010@\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\n¢\u0006\u0004\b@\u0010\u0019J\u001d\u0010A\u001a\u00020\u00172\u0006\u0010=\u001a\u00020\n2\u0006\u00109\u001a\u00020\n¢\u0006\u0004\bA\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010ER\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u001f0F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u001d\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001f0I8\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M¨\u0006O"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/viewmodels/AddressViewModel;", "Landroidx/lifecycle/r1;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRepository;", "addressRepository", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressCountryListRepository;", "addressCountryListRepository", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRegexValidationRepository;", "addressRegexValidationRepository", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRepository;Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressCountryListRepository;Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRegexValidationRepository;)V", "", "code", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FormType;", "getFormType", "(Ljava/lang/String;)Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FormType;", "formType", "", "getStateOrProvinceList", "(Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/FormType;)Ljava/util/List;", "input", "filterUKPostalCode", "(Ljava/lang/String;)Ljava/lang/String;", "zipCodeRegex", "", "validateDataComplete", "(Ljava/lang/String;)Z", "validateAddress2", "()Z", "validateStateOrProvince", "cityInput", "validateCityTerritory", "Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/AddressUIState;", "getCurrentState", "()Lcom/disney/wdpro/eservices_ui/olci/ui/screens/model/AddressUIState;", "", "updateScreenData", "()V", "onCountryChange", "(Ljava/lang/String;)V", "addressLine1text", "onAddressLine1Validation", "addressLine2", "onAddressLine2Change", "zipCode", "zipCodeInputValidation", "cityText", "onCityInputChange", "onProvinceStateTerritoryChange", "Lkotlin/Function0;", "onSaveSuccess", "onSaveAddress", "(Lkotlin/jvm/functions/Function0;)V", "getCountryCodeErrorText", "()Ljava/lang/String;", "getAddressLine1ErrorText", "getAddressLine2ErrorText", "getStateOrProvinceError", "regexPattern", "getZipCodeError", "getCityError", "showAddress2", "text", "isValidAddress", "isValidAddress2", "isValidCity", "isValidZipCode", "(Ljava/lang/String;Ljava/lang/String;)Z", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRepository;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressCountryListRepository;", "Lcom/disney/wdpro/eservices_ui/olci/domain/repository/AddressRegexValidationRepository;", "Lzm0/d0;", "_uiState", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "uiState", "Lkotlinx/coroutines/flow/StateFlow;", "getUiState", "()Lkotlinx/coroutines/flow/StateFlow;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAddressViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AddressViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/AddressViewModel\n+ 2 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowKt\n*L\n1#1,337:1\n230#2,5:338\n230#2,5:343\n230#2,5:348\n230#2,5:353\n230#2,5:358\n230#2,5:363\n230#2,5:368\n230#2,5:373\n230#2,5:378\n230#2,5:383\n230#2,5:388\n*S KotlinDebug\n*F\n+ 1 AddressViewModel.kt\ncom/disney/wdpro/eservices_ui/olci/viewmodels/AddressViewModel\n*L\n38#1:338,5\n58#1:343,5\n98#1:348,5\n106#1:353,5\n114#1:358,5\n122#1:363,5\n130#1:368,5\n185#1:373,5\n187#1:378,5\n204#1:383,5\n288#1:388,5\n*E\n"})
public final class AddressViewModel extends r1 {
    public static final int MAX_ZIP_CODE_LENGTH = 10;
    public static final int MIN_ZIP_CODE_LENGTH = 5;

    @NotNull
    private final d0<AddressUIState> _uiState;

    @NotNull
    private final AddressCountryListRepository addressCountryListRepository;

    @NotNull
    private final AddressRegexValidationRepository addressRegexValidationRepository;

    @NotNull
    private final AddressRepository addressRepository;

    @NotNull
    private final StateFlow<AddressUIState> uiState;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FormType.values().length];
            try {
                iArr[FormType.US.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FormType.CA.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FormType.ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FormType.GB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Inject
    public AddressViewModel(@NotNull AddressRepository addressRepository, @NotNull AddressCountryListRepository addressCountryListRepository, @NotNull AddressRegexValidationRepository addressRegexValidationRepository) {
        Intrinsics.checkNotNullParameter(addressRepository, "addressRepository");
        Intrinsics.checkNotNullParameter(addressCountryListRepository, "addressCountryListRepository");
        Intrinsics.checkNotNullParameter(addressRegexValidationRepository, "addressRegexValidationRepository");
        this.addressRepository = addressRepository;
        this.addressCountryListRepository = addressCountryListRepository;
        this.addressRegexValidationRepository = addressRegexValidationRepository;
        d0<AddressUIState> d0VarA = s0.a(new AddressUIState(null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194303, null));
        this._uiState = d0VarA;
        this.uiState = k.c(d0VarA);
        updateScreenData();
    }

    private final String filterUKPostalCode(String input) {
        if (input.length() <= 3) {
            String upperCase = input.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return upperCase;
        }
        int length = input.length() - 3;
        String strSubstring = input.substring(0, length);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        Locale locale = Locale.ROOT;
        String upperCase2 = strSubstring.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        String strSubstring2 = input.substring(length);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String upperCase3 = strSubstring2.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
        return upperCase2 + " " + upperCase3;
    }

    private final AddressUIState getCurrentState() {
        return (AddressUIState) this._uiState.getValue();
    }

    private final FormType getFormType(String code) {
        if (code == null || code.length() == 0) {
            return FormType.NONE;
        }
        if (StringsKt.equals(code, Constants.ISO_CODE_US, true)) {
            return FormType.US;
        }
        if (StringsKt.equals(code, Constants.ISO_CODE_CA, true)) {
            return FormType.CA;
        }
        return StringsKt.equals(code, Constants.ISO_CODE_GB, true) ? FormType.GB : FormType.ALL;
    }

    private final List<String> getStateOrProvinceList(FormType formType) {
        int i = WhenMappings.$EnumSwitchMapping$0[formType.ordinal()];
        if (i != 1) {
            return i != 2 ? CollectionsKt.emptyList() : this.addressCountryListRepository.fetchProvinceList();
        }
        return this.addressCountryListRepository.fetchStatesList();
    }

    private final boolean validateAddress2() {
        AddressUIState currentState = getCurrentState();
        if (!currentState.getShowAddressLine2() || currentState.getAddress2().length() == 0) {
            return true;
        }
        return isValidAddress2(currentState.getAddress2());
    }

    private final boolean validateCityTerritory(String cityInput) {
        return isValidCity(cityInput) && new d(this.addressRegexValidationRepository.getCityTownRegex()).validate(cityInput);
    }

    private final boolean validateDataComplete(String zipCodeRegex) {
        AddressUIState currentState = getCurrentState();
        return currentState.getCountryCode().length() > 0 && isValidAddress(currentState.getAddress1()) && validateAddress2() && isValidZipCode(currentState.getZipCode(), zipCodeRegex) && validateCityTerritory(currentState.getCityTerritory()) && validateStateOrProvince();
    }

    private final boolean validateStateOrProvince() {
        AddressUIState currentState = getCurrentState();
        return currentState.getFormType() == FormType.GB || currentState.getFormType() == FormType.ALL || currentState.getStateOrProvince().length() > 0;
    }

    @NotNull
    public final String getAddressLine1ErrorText() {
        AddressErrors errors;
        if (isValidAddress(getCurrentState().getAddress1())) {
            return "";
        }
        AddressDetailView staticCopies = this.addressRepository.getStaticCopies();
        String addressLine1Required = (staticCopies == null || (errors = staticCopies.getErrors()) == null) ? null : errors.getAddressLine1Required();
        return addressLine1Required == null ? "" : addressLine1Required;
    }

    @NotNull
    public final String getAddressLine2ErrorText() {
        AddressErrors errors;
        if (isValidAddress2(getCurrentState().getAddress2())) {
            return "";
        }
        AddressDetailView staticCopies = this.addressRepository.getStaticCopies();
        String addressLine1Required = (staticCopies == null || (errors = staticCopies.getErrors()) == null) ? null : errors.getAddressLine1Required();
        return addressLine1Required == null ? "" : addressLine1Required;
    }

    @NotNull
    public final String getCityError() {
        String cityInvalid;
        AddressUIState currentState = getCurrentState();
        AddressDetailView staticCopies = this.addressRepository.getStaticCopies();
        AddressErrors errors = staticCopies != null ? staticCopies.getErrors() : null;
        if (validateCityTerritory(currentState.getCityTerritory())) {
            return "";
        }
        if (currentState.getFormType() == FormType.GB) {
            cityInvalid = errors != null ? errors.getTownOrCityInvalid() : null;
            return cityInvalid == null ? "" : cityInvalid;
        }
        cityInvalid = errors != null ? errors.getCityInvalid() : null;
        return cityInvalid == null ? "" : cityInvalid;
    }

    @NotNull
    public final String getCountryCodeErrorText() {
        AddressErrors errors;
        if (getCurrentState().getCountryCode().length() != 0) {
            return "";
        }
        AddressDetailView staticCopies = this.addressRepository.getStaticCopies();
        String selectCountry = (staticCopies == null || (errors = staticCopies.getErrors()) == null) ? null : errors.getSelectCountry();
        return selectCountry == null ? "" : selectCountry;
    }

    @NotNull
    public final String getStateOrProvinceError() {
        String selectState;
        AddressUIState currentState = getCurrentState();
        if (!StringsKt.isBlank(currentState.getStateOrProvince())) {
            return "";
        }
        AddressDetailView staticCopies = this.addressRepository.getStaticCopies();
        AddressErrors errors = staticCopies != null ? staticCopies.getErrors() : null;
        int i = WhenMappings.$EnumSwitchMapping$0[currentState.getFormType().ordinal()];
        if (i == 1) {
            selectState = errors != null ? errors.getSelectState() : null;
            return selectState == null ? "" : selectState;
        }
        if (i == 2) {
            selectState = errors != null ? errors.getSelectProvince() : null;
            return selectState == null ? "" : selectState;
        }
        if (i != 3) {
            return "";
        }
        selectState = errors != null ? errors.getSelectState() : null;
        return selectState == null ? "" : selectState;
    }

    @NotNull
    public final StateFlow<AddressUIState> getUiState() {
        return this.uiState;
    }

    @NotNull
    public final String getZipCodeError(@NotNull String regexPattern) {
        String zipCodeInvalid;
        Intrinsics.checkNotNullParameter(regexPattern, "regexPattern");
        AddressUIState currentState = getCurrentState();
        AddressDetailView staticCopies = this.addressRepository.getStaticCopies();
        AddressErrors errors = staticCopies != null ? staticCopies.getErrors() : null;
        if (StringsKt.trim(currentState.getZipCode()).toString().length() == 0) {
            int i = WhenMappings.$EnumSwitchMapping$0[currentState.getFormType().ordinal()];
            if (i == 1) {
                zipCodeInvalid = errors != null ? errors.getZipCodeRequired() : null;
                return zipCodeInvalid == null ? "" : zipCodeInvalid;
            }
            if (i == 2 || i == 3) {
                zipCodeInvalid = errors != null ? errors.getPostalCodeInvalid() : null;
                return zipCodeInvalid == null ? "" : zipCodeInvalid;
            }
            if (i != 4) {
                return "";
            }
            zipCodeInvalid = errors != null ? errors.getPostcodeInvalid() : null;
            return zipCodeInvalid == null ? "" : zipCodeInvalid;
        }
        if (isValidZipCode(currentState.getZipCode(), regexPattern)) {
            return "";
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[currentState.getFormType().ordinal()];
        if (i2 == 1) {
            zipCodeInvalid = errors != null ? errors.getZipCodeInvalid() : null;
            return zipCodeInvalid == null ? "" : zipCodeInvalid;
        }
        if (i2 == 2 || i2 == 3) {
            zipCodeInvalid = errors != null ? errors.getPostalCodeInvalid() : null;
            return zipCodeInvalid == null ? "" : zipCodeInvalid;
        }
        if (i2 != 4) {
            return "";
        }
        zipCodeInvalid = errors != null ? errors.getPostcodeInvalid() : null;
        return zipCodeInvalid == null ? "" : zipCodeInvalid;
    }

    public final boolean isValidAddress(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return false;
        }
        return new d(this.addressRegexValidationRepository.getAddressRegex()).validate(text);
    }

    public final boolean isValidAddress2(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (StringsKt.isBlank(text)) {
            return true;
        }
        return new d(this.addressRegexValidationRepository.getAddressRegex()).validate(text);
    }

    public final boolean isValidCity(@NotNull String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        if (text.length() == 0) {
            return false;
        }
        return new Regex("^[a-zA-Z\\s\\-']+$").matches(text);
    }

    public final boolean isValidZipCode(@NotNull String text, @NotNull String regexPattern) {
        String strFilterUKPostalCode;
        int length;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(regexPattern, "regexPattern");
        AddressUIState currentState = getCurrentState();
        String string = StringsKt.trim(text).toString();
        int i = WhenMappings.$EnumSwitchMapping$0[currentState.getFormType().ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            return i == 4 && 5 <= (length = (strFilterUKPostalCode = filterUKPostalCode(string)).length()) && length < 11 && new d(regexPattern).validate(strFilterUKPostalCode);
        }
        int length2 = string.length();
        return 5 <= length2 && length2 < 11 && new d(regexPattern).validate(string);
    }

    public final void onAddressLine1Validation(@NotNull String addressLine1text) {
        Object value;
        Intrinsics.checkNotNullParameter(addressLine1text, "addressLine1text");
        d0<AddressUIState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, AddressUIState.copy$default((AddressUIState) value, null, null, null, null, false, false, false, false, false, null, null, null, null, null, addressLine1text, null, null, null, null, null, null, null, 4177919, null)));
    }

    public final void onAddressLine2Change(@NotNull String addressLine2) {
        Object value;
        Intrinsics.checkNotNullParameter(addressLine2, "addressLine2");
        d0<AddressUIState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, AddressUIState.copy$default((AddressUIState) value, null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, addressLine2, null, null, null, null, null, null, 4161535, null)));
    }

    public final void onCityInputChange(@NotNull String cityText) {
        Object value;
        Intrinsics.checkNotNullParameter(cityText, "cityText");
        d0<AddressUIState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, AddressUIState.copy$default((AddressUIState) value, null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, null, cityText, null, null, null, null, null, 4128767, null)));
    }

    public final void onCountryChange(@NotNull String code) {
        AddressViewModel addressViewModel = this;
        String str = code;
        Intrinsics.checkNotNullParameter(str, "code");
        FormType formType = getFormType(code);
        d0<AddressUIState> d0Var = addressViewModel._uiState;
        while (true) {
            Object value = d0Var.getValue();
            if (d0Var.b(value, AddressUIState.copy$default((AddressUIState) value, null, null, addressViewModel.getStateOrProvinceList(formType), null, false, false, false, false, false, formType, "", null, str, "", "", "", "", "", "", "", "", "", 2411, null))) {
                return;
            }
            addressViewModel = this;
            str = code;
        }
    }

    public final void onProvinceStateTerritoryChange(@NotNull String input) {
        Object value;
        Intrinsics.checkNotNullParameter(input, "input");
        d0<AddressUIState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, AddressUIState.copy$default((AddressUIState) value, null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, input, null, null, 3670015, null)));
    }

    public final void onSaveAddress(@NotNull Function0<Unit> onSaveSuccess) {
        Object value;
        Object value2;
        String addressLine1ErrorText;
        String addressLine2ErrorText;
        String zipCodeError;
        Object value3;
        Intrinsics.checkNotNullParameter(onSaveSuccess, "onSaveSuccess");
        if (getCurrentState().isClickEnabled()) {
            AddressUIState currentState = getCurrentState();
            String zipCodeRegex = this.addressRegexValidationRepository.getZipCodeRegex(currentState.getFormType());
            d0<AddressUIState> d0Var = this._uiState;
            do {
                value = d0Var.getValue();
            } while (!d0Var.b(value, AddressUIState.copy$default((AddressUIState) value, null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194047, null)));
            if (validateDataComplete(zipCodeRegex)) {
                d0<AddressUIState> d0Var2 = this._uiState;
                do {
                    value3 = d0Var2.getValue();
                } while (!d0Var2.b(value3, AddressUIState.copy$default((AddressUIState) value3, null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194175, null)));
                this.addressRepository.saveData(new Address.AddressBuilder().setCountry(currentState.getCountryCode()).setLine1(currentState.getAddress1()).setLine2(currentState.getAddress2()).setPostalCode(currentState.getZipCode()).setCity(currentState.getCityTerritory()).setStateOrProvince(currentState.getStateOrProvince()).build());
                onSaveSuccess.invoke();
                return;
            }
            d0<AddressUIState> d0Var3 = this._uiState;
            do {
                value2 = d0Var3.getValue();
                addressLine1ErrorText = getAddressLine1ErrorText();
                addressLine2ErrorText = getAddressLine2ErrorText();
                zipCodeError = getZipCodeError(zipCodeRegex);
            } while (!d0Var3.b(value2, AddressUIState.copy$default((AddressUIState) value2, null, null, null, null, false, false, false, true, true, null, addressLine1ErrorText, addressLine2ErrorText, null, getCountryCodeErrorText(), null, null, null, getCityError(), null, null, getStateOrProvinceError(), zipCodeError, 905855, null)));
        }
    }

    public final void showAddress2() {
        Object value;
        d0<AddressUIState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, AddressUIState.copy$default((AddressUIState) value, null, null, null, null, true, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, 4194287, null)));
    }

    public final void updateScreenData() {
        Object value;
        AddressUIState addressUIState;
        AddressDetailView staticCopies;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String stateOrProvince;
        Address savedData = this.addressRepository.getSavedData();
        String country = savedData != null ? savedData.getCountry() : null;
        if (country == null) {
            country = "";
        }
        FormType formType = getFormType(country);
        Address savedData2 = this.addressRepository.getSavedData();
        d0<AddressUIState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
            addressUIState = (AddressUIState) value;
            staticCopies = this.addressRepository.getStaticCopies();
            String country2 = savedData2 != null ? savedData2.getCountry() : null;
            str = country2 == null ? "" : country2;
            String line1 = savedData2 != null ? savedData2.getLine1() : null;
            str2 = line1 == null ? "" : line1;
            String line2 = savedData2 != null ? savedData2.getLine2() : null;
            str3 = line2 == null ? "" : line2;
            String postalCode = savedData2 != null ? savedData2.getPostalCode() : null;
            str4 = postalCode == null ? "" : postalCode;
            String city = savedData2 != null ? savedData2.getCity() : null;
            str5 = city == null ? "" : city;
            stateOrProvince = savedData2 != null ? savedData2.getStateOrProvince() : null;
        } while (!d0Var.b(value, AddressUIState.copy$default(addressUIState, staticCopies, this.addressCountryListRepository.fetchCountryList(), getStateOrProvinceList(formType), savedData2, m.b(savedData2 != null ? savedData2.getLine2() : null), false, false, false, false, formType, null, null, str, null, str2, str3, str5, null, str4, stateOrProvince == null ? "" : stateOrProvince, null, null, 3288544, null)));
    }

    public final void zipCodeInputValidation(@NotNull String zipCode) {
        Object value;
        Intrinsics.checkNotNullParameter(zipCode, "zipCode");
        d0<AddressUIState> d0Var = this._uiState;
        do {
            value = d0Var.getValue();
        } while (!d0Var.b(value, AddressUIState.copy$default((AddressUIState) value, null, null, null, null, false, false, false, false, false, null, null, null, null, null, null, null, null, null, zipCode, null, null, null, 3932159, null)));
    }
}
