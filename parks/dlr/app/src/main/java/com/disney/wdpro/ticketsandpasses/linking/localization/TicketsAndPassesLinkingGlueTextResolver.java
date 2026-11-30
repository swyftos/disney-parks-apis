package com.disney.wdpro.ticketsandpasses.linking.localization;

import com.disney.wdpro.commons.repository.b;
import com.disney.wdpro.commons.utils.l;

/* JADX INFO: loaded from: dlr-dex\classes27.dex */
public final class TicketsAndPassesLinkingGlueTextResolver {
    private TicketsAndPassesLinkingGlueTextResolver() {
    }

    private static boolean isGlueTextKeyFormat(String str) {
        int iIndexOf = str.indexOf(46);
        return iIndexOf > 0 && iIndexOf < str.length() - 1 && str.indexOf(46, iIndexOf + 1) < 0;
    }

    public static String resolveForResourceString(String str) {
        String strH;
        if (str == null || str.isEmpty()) {
            return str == null ? "" : str;
        }
        return (!isGlueTextKeyFormat(str) || (strH = l.h(str, b.Companion.c())) == null || strH.isEmpty()) ? str : strH;
    }
}
