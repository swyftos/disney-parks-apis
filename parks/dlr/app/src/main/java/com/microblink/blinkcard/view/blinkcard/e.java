package com.microblink.blinkcard.view.blinkcard;

import android.text.Editable;
import java.util.Calendar;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class e implements a {
    public a.InterfaceC0076a a;
    public boolean b = false;

    public static gg0.b b(String str) {
        if (str.length() != 5) {
            return gg0.b.INVALID_EXPIRY_DATE;
        }
        try {
            String[] strArrSplit = str.split("/");
            String str2 = strArrSplit[0];
            int i = Integer.parseInt(str2);
            String str3 = "20" + strArrSplit[1];
            int i2 = Integer.parseInt(str3);
            int i3 = Calendar.getInstance().get(1);
            int i4 = Calendar.getInstance().get(2) + 1;
            if (i >= 1 && i <= 12 && str2.length() == 2 && str3.length() == 4) {
                if (i3 <= i2 && (i3 != i2 || i4 <= i)) {
                    return gg0.b.VALID;
                }
                return gg0.b.CARD_EXPIRED;
            }
            return gg0.b.INVALID_EXPIRY_DATE;
        } catch (Exception unused) {
            return gg0.b.INVALID_EXPIRY_DATE;
        }
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final String a(String str) {
        return str;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int numericValue;
        int length = editable.length();
        if (length > 0 && length != 3) {
            int i = length - 1;
            if (Character.getNumericValue(editable.charAt(i)) < 0) {
                editable.delete(i, length);
                return;
            }
        }
        if (length == 1 && (numericValue = Character.getNumericValue(editable.charAt(0))) >= 2 && numericValue <= 9) {
            editable.replace(0, 1, "0" + editable.charAt(0));
        }
        if (length == 2) {
            int numericValue2 = Character.getNumericValue(editable.charAt(0));
            int numericValue3 = Character.getNumericValue(editable.charAt(1));
            if (this.b) {
                editable.delete(1, 2);
            } else if (numericValue2 == 1 && (numericValue3 < 0 || numericValue3 > 2)) {
                editable.delete(1, 2);
            } else if (numericValue2 == 0 && numericValue3 == 0) {
                editable.delete(1, 2);
            } else {
                editable.append("/");
            }
        }
        this.a.a(length == 5 ? b(editable.toString()) : gg0.b.VALID);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        this.b = i3 == 0;
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final void d(a.InterfaceC0076a interfaceC0076a) {
        this.a = interfaceC0076a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // com.microblink.blinkcard.view.blinkcard.a
    public final gg0.b validate(String str) {
        return b(str);
    }
}
