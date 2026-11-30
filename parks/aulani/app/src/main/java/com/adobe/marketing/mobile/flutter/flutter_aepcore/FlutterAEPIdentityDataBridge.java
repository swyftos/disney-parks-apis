package com.adobe.marketing.mobile.flutter.flutter_aepcore;

import com.adobe.marketing.mobile.VisitorID;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class FlutterAEPIdentityDataBridge {
    private static final String AEP_VISITOR_AUTH_STATE = "authenticationState";
    private static final String AEP_VISITOR_AUTH_STATE_AUTHENTICATED = "AEP_VISITOR_AUTH_STATE_AUTHENTICATED";
    private static final String AEP_VISITOR_AUTH_STATE_LOGGED_OUT = "AEP_VISITOR_AUTH_STATE_LOGGED_OUT";
    private static final String AEP_VISITOR_AUTH_STATE_UNKNOWN = "AEP_VISITOR_AUTH_STATE_UNKNOWN";
    private static final String AEP_VISITOR_IDENTIFIER = "identifier";
    private static final String AEP_VISITOR_ID_ORIGIN = "idOrigin";
    private static final String AEP_VISITOR_ID_TYPE = "idType";

    public static VisitorID.AuthenticationState authenticationStateFromString(String str) {
        if (str == null) {
            return VisitorID.AuthenticationState.UNKNOWN;
        }
        if (str.equals(AEP_VISITOR_AUTH_STATE_AUTHENTICATED)) {
            return VisitorID.AuthenticationState.AUTHENTICATED;
        }
        if (str.equals(AEP_VISITOR_AUTH_STATE_LOGGED_OUT)) {
            return VisitorID.AuthenticationState.LOGGED_OUT;
        }
        return VisitorID.AuthenticationState.UNKNOWN;
    }

    private static String stringFromAuthState(VisitorID.AuthenticationState authenticationState) {
        if (authenticationState == null) {
            return AEP_VISITOR_AUTH_STATE_UNKNOWN;
        }
        if (authenticationState == VisitorID.AuthenticationState.AUTHENTICATED) {
            return AEP_VISITOR_AUTH_STATE_AUTHENTICATED;
        }
        if (authenticationState != VisitorID.AuthenticationState.LOGGED_OUT) {
            return AEP_VISITOR_AUTH_STATE_UNKNOWN;
        }
        return AEP_VISITOR_AUTH_STATE_LOGGED_OUT;
    }

    public static Map mapFromVisitorIdentifier(VisitorID visitorID) {
        if (visitorID == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put(AEP_VISITOR_ID_ORIGIN, visitorID.getIdOrigin());
        map.put("idType", visitorID.getIdType());
        map.put(AEP_VISITOR_IDENTIFIER, visitorID.getId());
        map.put(AEP_VISITOR_AUTH_STATE, stringFromAuthState(visitorID.getAuthenticationState()));
        return map;
    }
}
