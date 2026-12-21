package com.adobe.marketing.mobile;

import com.adobe.marketing.mobile.internal.CoreConstants;
import com.adobe.marketing.mobile.services.Log;
import com.adobe.marketing.mobile.util.StringUtils;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes2.dex */
public class VisitorID {
    private static final int RANDOM_HASH_BASE = 17;
    private static final int RANDOM_HASH_PADDING = 31;
    private final AuthenticationState authenticationState;
    private final String id;
    private final String idOrigin;
    private final String idType;

    public AuthenticationState getAuthenticationState() {
        return this.authenticationState;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdOrigin() {
        return this.idOrigin;
    }

    public final String getIdType() {
        return this.idType;
    }

    public enum AuthenticationState {
        UNKNOWN(0),
        AUTHENTICATED(1),
        LOGGED_OUT(2);

        private final int value;

        AuthenticationState(int i) {
            this.value = i;
        }

        public int getValue() {
            return this.value;
        }

        public static AuthenticationState fromInteger(int i) {
            for (AuthenticationState authenticationState : values()) {
                if (authenticationState.getValue() == i) {
                    return authenticationState;
                }
            }
            return UNKNOWN;
        }
    }

    public VisitorID(String str, String str2, String str3, AuthenticationState authenticationState) {
        if (StringUtils.isNullOrEmpty(str2)) {
            throw new IllegalStateException("idType parameter cannot be null or empty");
        }
        if (StringUtils.isNullOrEmpty(str3)) {
            Log.debug(CoreConstants.LOG_TAG, "VisitorID", "The custom VisitorID should not have null/empty id, this VisitorID will be ignored", new Object[0]);
        }
        this.idOrigin = str;
        this.idType = str2;
        this.id = str3;
        this.authenticationState = authenticationState;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VisitorID)) {
            return false;
        }
        VisitorID visitorID = (VisitorID) obj;
        if (!this.idType.equals(visitorID.idType)) {
            return false;
        }
        String str = this.id;
        if (str == null) {
            return visitorID.id == null;
        }
        String str2 = visitorID.id;
        return str2 != null && str.compareTo(str2) == 0;
    }

    public int hashCode() {
        return ((527 + this.id.hashCode()) * RANDOM_HASH_PADDING) + this.idType.hashCode();
    }
}
