package com.disney.wdpro.eservices_ui.commons.address.util;

import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import com.disney.wdpro.support.input.validation.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/util/CountryPhoneValidator;", "Lcom/disney/wdpro/eservices_ui/commons/address/util/InternationalPhoneValidator;", "", "minimumPhoneNumber", "", "errorMessage", "accessibilityErrorMsg", "regex", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", OlciAnalyticsUtils.NOTIFICATIONS_KEY_PHONE_VALUE, "", "validate", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/support/input/validation/d;", "regExpValidator", "Lcom/disney/wdpro/support/input/validation/d;", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CountryPhoneValidator extends InternationalPhoneValidator {

    @NotNull
    private final d regExpValidator;

    public CountryPhoneValidator(int i, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        super(i, str);
        this.regExpValidator = new d(str3);
        ((com.disney.wdpro.support.input.validation.a) this).accessibilityErrorMessage = str2;
    }

    @Override // com.disney.wdpro.eservices_ui.commons.address.util.InternationalPhoneValidator
    public boolean validate(@Nullable String phone) {
        if (!super.validate(phone)) {
            return false;
        }
        d dVar = this.regExpValidator;
        Intrinsics.checkNotNull(phone);
        return dVar.validate(PhoneNumberUtils.stripSeparators(StringsKt.trim(phone).toString()));
    }
}
