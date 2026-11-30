package com.disney.wdpro.opp.dine.common;

import com.disney.wdpro.fnb.commons.util.a;
import com.disney.wdpro.httpclient.authentication.f;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class AuthenticationUtils {
    public static String obtainSwidHash(f fVar) {
        String strA = a.a(fVar);
        return strA == null ? OppStringUtils.EMPTY_STRING : String.valueOf(strA.hashCode());
    }
}
