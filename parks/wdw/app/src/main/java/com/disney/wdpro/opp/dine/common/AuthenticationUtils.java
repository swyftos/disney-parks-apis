package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;

/* JADX INFO: loaded from: classes16.dex */
public class AuthenticationUtils {
    public static String obtainSwidHash(AuthenticationManager authenticationManager) {
        String strA = a.a(authenticationManager);
        return strA == null ? OppStringUtils.EMPTY_STRING : String.valueOf(strA.hashCode());
    }
}
