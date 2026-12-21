package com.disney.messaging.mobile.android.lib.util;

import com.disney.messaging.mobile.android.lib.model.errors.UmIllegalArgumentException;
import com.disney.messaging.mobile.android.lib.model.guest.Guest;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ValidationUtil {
    public static void validateExternalId(String str) {
        if (str == null) {
            throw new UmIllegalArgumentException("Guest external Id must not be null");
        }
        if (str.trim().isEmpty()) {
            throw new UmIllegalArgumentException("Guest external Id must not be empty");
        }
    }

    public static void validateGuest(Guest guest) {
        if (guest == null) {
            throw new UmIllegalArgumentException("Guest must not be null");
        }
        validateExternalId(guest.getExternalId());
    }
}
