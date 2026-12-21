package org.jivesoftware.smack.sasl;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes7.dex */
public enum SASLError {
    aborted,
    account_disabled,
    credentials_expired,
    encryption_required,
    incorrect_encoding,
    invalid_authzid,
    invalid_mechanism,
    malformed_request,
    mechanism_too_weak,
    not_authorized,
    temporary_auth_failure;

    private static final Logger LOGGER = Logger.getLogger(SASLError.class.getName());

    @Override // java.lang.Enum
    public String toString() {
        return name().replace('_', '-');
    }

    public static SASLError fromString(String str) {
        String strReplace = str.replace('-', '_');
        try {
            return valueOf(strReplace);
        } catch (Exception e) {
            LOGGER.log(Level.WARNING, "Could not transform string '" + strReplace + "' to SASLError", (Throwable) e);
            return null;
        }
    }
}
