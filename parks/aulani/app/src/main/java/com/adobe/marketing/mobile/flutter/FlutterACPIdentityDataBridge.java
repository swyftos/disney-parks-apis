package com.adobe.marketing.mobile.flutter;

import com.adobe.marketing.mobile.VisitorID;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FlutterACPIdentityDataBridge {
    private static final String ACP_VISITOR_AUTH_STATE = "authenticationState";
    private static final String ACP_VISITOR_AUTH_STATE_AUTHENTICATED = "ACP_VISITOR_AUTH_STATE_AUTHENTICATED";
    private static final String ACP_VISITOR_AUTH_STATE_LOGGED_OUT = "ACP_VISITOR_AUTH_STATE_LOGGED_OUT";
    private static final String ACP_VISITOR_AUTH_STATE_UNKNOWN = "ACP_VISITOR_AUTH_STATE_UNKNOWN";
    private static final String ACP_VISITOR_IDENTIFIER = "identifier";
    private static final String ACP_VISITOR_ID_ORIGIN = "idOrigin";
    private static final String ACP_VISITOR_ID_TYPE = "idType";

    public static VisitorID.AuthenticationState authenticationStateFromString(String str) {
        if (str == null) {
            return VisitorID.AuthenticationState.UNKNOWN;
        }
        if (str.equals(ACP_VISITOR_AUTH_STATE_AUTHENTICATED)) {
            return VisitorID.AuthenticationState.AUTHENTICATED;
        }
        if (str.equals(ACP_VISITOR_AUTH_STATE_LOGGED_OUT)) {
            return VisitorID.AuthenticationState.LOGGED_OUT;
        }
        return VisitorID.AuthenticationState.UNKNOWN;
    }

    private static String stringFromAuthState(VisitorID.AuthenticationState authenticationState) {
        if (authenticationState == null) {
            return ACP_VISITOR_AUTH_STATE_UNKNOWN;
        }
        if (authenticationState == VisitorID.AuthenticationState.AUTHENTICATED) {
            return ACP_VISITOR_AUTH_STATE_AUTHENTICATED;
        }
        if (authenticationState != VisitorID.AuthenticationState.LOGGED_OUT) {
            return ACP_VISITOR_AUTH_STATE_UNKNOWN;
        }
        return ACP_VISITOR_AUTH_STATE_LOGGED_OUT;
    }

    public static Map mapFromVisitorIdentifier(VisitorID visitorID) {
        if (visitorID == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(ACP_VISITOR_ID_ORIGIN, visitorID.getIdOrigin());
        map.put("idType", visitorID.getIdType());
        map.put(ACP_VISITOR_IDENTIFIER, visitorID.getId());
        map.put(ACP_VISITOR_AUTH_STATE, stringFromAuthState(visitorID.getAuthenticationState()));
        return map;
    }
}
