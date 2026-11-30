package com.disney.wdpro.base_sales_ui_lib.utils;

import com.disney.wdpro.service.model.Phone;
import com.google.common.base.p;
import com.google.common.base.s;
import com.google.common.base.y;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes30.dex */
public final class PhoneUtils {
    private static final String EMPTY_STRING = "";
    private static final String EXCEPTION_MSG = "Invalid phone number passed to PhoneUtils";

    public enum PhoneType {
        MOBILE,
        HOME,
        ANY
    }

    private PhoneUtils() {
        throw new UnsupportedOperationException("Not instantiable class.");
    }

    public static p<Phone> getFirstPhoneEntry(List<Phone> list, PhoneType phoneType) {
        s.t(list, "phones == null");
        s.t(phoneType, "phoneTypeToGet == null");
        for (Phone phone : list) {
            if (phone != null && !y.b(phone.getType()) && !y.b(phone.getNumber()) && (phone.getType().equalsIgnoreCase(phoneType.name()) || phoneType == PhoneType.ANY)) {
                return p.e(phone);
            }
        }
        return p.a();
    }

    public static Phone newEmptyPhone() {
        return new Phone("", "", "", Boolean.FALSE);
    }
}
