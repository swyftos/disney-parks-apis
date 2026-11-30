package com.disney.wdpro.eservices_ui.commons.address.util;

import android.telephony.PhoneNumberUtils;
import com.disney.wdpro.eservices_ui.olci.utils.OlciAnalyticsUtils;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\tJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/address/util/InternationalPhoneValidator;", "Lcom/disney/wdpro/support/input/validation/a;", "", "minPhoneLength", "maxPhoneLength", "", "message", "<init>", "(IILjava/lang/String;)V", "(ILjava/lang/String;)V", OlciAnalyticsUtils.NOTIFICATIONS_KEY_PHONE_VALUE, "", "validate", "(Ljava/lang/String;)Z", "I", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class InternationalPhoneValidator extends com.disney.wdpro.support.input.validation.a {
    private final int maxPhoneLength;
    private final int minPhoneLength;

    public InternationalPhoneValidator(int i, int i2, @Nullable String str) {
        super(str);
        this.minPhoneLength = i;
        this.maxPhoneLength = i2;
    }

    public boolean validate(@Nullable String phone) {
        if (phone == null || phone.length() == 0) {
            return false;
        }
        String strStripSeparators = PhoneNumberUtils.stripSeparators(StringsKt.trim(phone).toString());
        return PhoneNumberUtils.isGlobalPhoneNumber(strStripSeparators) && strStripSeparators.length() >= this.minPhoneLength && strStripSeparators.length() <= this.maxPhoneLength;
    }

    public InternationalPhoneValidator(int i, @Nullable String str) {
        this(i, 15, str);
    }
}
