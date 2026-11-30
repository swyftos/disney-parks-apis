package com.disney.hkdlprofile.login.viewmodels;

import android.app.Application;
import androidx.lifecycle.m0;
import androidx.lifecycle.r0;
import com.disney.hkdlcore.di.managers.StandardRegexKey;
import com.disney.hkdlprofile.common.HKDLProfileBaseViewModel;
import com.disney.hkdlprofile.utils.HKDLPhoneValidator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0013\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0012\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0018\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u0012\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0014\u001a\u0004\b\u001c\u0010\u0012\"\u0004\b\u001d\u0010\u0017R\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R&\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R)\u0010)\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060%0(8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\b0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020\b0(8\u0006¢\u0006\f\n\u0004\b-\u0010*\u001a\u0004\b-\u0010+¨\u0006."}, d2 = {"Lcom/disney/hkdlprofile/login/viewmodels/LoginViewModel;", "Lcom/disney/hkdlprofile/common/HKDLProfileBaseViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "", "input", "", "isValidEmail", "(Ljava/lang/String;)Z", "isValidPhone", "isValidPassword", "()Z", "", "validateInput", "()V", "getUsername", "()Ljava/lang/String;", "areaCode", "Ljava/lang/String;", "getAreaCode", "setAreaCode", "(Ljava/lang/String;)V", "userInput", "getUserInput", "setUserInput", "password", "getPassword", "setPassword", "Lcom/disney/hkdlprofile/utils/HKDLPhoneValidator;", "phoneValidator$delegate", "Lkotlin/Lazy;", "getPhoneValidator", "()Lcom/disney/hkdlprofile/utils/HKDLPhoneValidator;", "phoneValidator", "Landroidx/lifecycle/r0;", "Lkotlin/Pair;", "_isValidUserInput", "Landroidx/lifecycle/r0;", "Landroidx/lifecycle/m0;", "isValidUserInput", "Landroidx/lifecycle/m0;", "()Landroidx/lifecycle/m0;", "_isValid", "isValid", "hkdlprofile_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LoginViewModel extends HKDLProfileBaseViewModel {
    private final r0<Boolean> _isValid;
    private final r0<Pair<Boolean, String>> _isValidUserInput;
    private String areaCode;
    private final m0<Boolean> isValid;
    private final m0<Pair<Boolean, String>> isValidUserInput;
    private String password;

    /* JADX INFO: renamed from: phoneValidator$delegate, reason: from kotlin metadata */
    private final Lazy phoneValidator;
    private String userInput;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoginViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.areaCode = "";
        this.userInput = "";
        this.password = "";
        this.phoneValidator = LazyKt.lazy(new Function0() { // from class: com.disney.hkdlprofile.login.viewmodels.b
            public final Object invoke() {
                return LoginViewModel.phoneValidator_delegate$lambda$0();
            }
        });
        r0<Pair<Boolean, String>> r0Var = new r0<>();
        this._isValidUserInput = r0Var;
        this.isValidUserInput = r0Var;
        r0<Boolean> r0Var2 = new r0<>();
        this._isValid = r0Var2;
        this.isValid = r0Var2;
    }

    private final HKDLPhoneValidator getPhoneValidator() {
        return (HKDLPhoneValidator) this.phoneValidator.getValue();
    }

    private final boolean isValidEmail(String input) {
        return new Regex(getCoreManager().getCommonResource().getStandardRegex(StandardRegexKey.Email.INSTANCE)).matches(input);
    }

    private final boolean isValidPassword() {
        return this.password.length() > 0;
    }

    private final boolean isValidPhone(String input) {
        getPhoneValidator().setAreaCode(this.areaCode);
        return getPhoneValidator().validate(input);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HKDLPhoneValidator phoneValidator_delegate$lambda$0() {
        return new HKDLPhoneValidator();
    }

    public final String getAreaCode() {
        return this.areaCode;
    }

    public final String getPassword() {
        return this.password;
    }

    public final String getUserInput() {
        return this.userInput;
    }

    public final String getUsername() {
        if (StringsKt.contains$default(this.userInput, "@", false, 2, (Object) null)) {
            return this.userInput;
        }
        return this.areaCode + this.userInput;
    }

    public final m0<Boolean> isValid() {
        return this.isValid;
    }

    public final m0<Pair<Boolean, String>> isValidUserInput() {
        return this.isValidUserInput;
    }

    public final void setAreaCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.areaCode = str;
    }

    public final void setPassword(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.password = str;
    }

    public final void setUserInput(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.userInput = str;
    }

    public final void validateInput() {
        boolean zIsValidPhone;
        boolean z = false;
        String strLocalizedString = "";
        if (StringsKt.contains$default(this.userInput, "@", false, 2, (Object) null)) {
            zIsValidPhone = isValidEmail(this.userInput);
            if (!zIsValidPhone) {
                strLocalizedString = localizedString("sign_in_as_guest_form_invalid_email_format");
            }
        } else {
            zIsValidPhone = isValidPhone(this.areaCode + this.userInput);
            if (!zIsValidPhone) {
                strLocalizedString = localizedString("sign_in_as_guest_form_invalid_mobile_phone_format");
            }
        }
        this._isValidUserInput.postValue(new Pair(Boolean.valueOf(zIsValidPhone), strLocalizedString));
        if (zIsValidPhone && isValidPassword()) {
            z = true;
        }
        this._isValid.postValue(Boolean.valueOf(z));
    }
}
