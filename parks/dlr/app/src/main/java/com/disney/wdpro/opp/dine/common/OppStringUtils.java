package com.disney.wdpro.opp.dine.common;

import com.google.common.base.y;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class OppStringUtils {
    public static final String EMPTY_SPACES_REGEX = "\\s+";
    public static final String EMPTY_STRING = "";

    private OppStringUtils() {
    }

    public static List<String> parseString(String str, String str2) {
        if (y.b(str)) {
            return new ArrayList();
        }
        if (y.b(str2)) {
            return Arrays.asList(str);
        }
        StringTokenizer stringTokenizer = new StringTokenizer(str, str2);
        ArrayList arrayList = new ArrayList(stringTokenizer.countTokens());
        while (stringTokenizer.hasMoreTokens()) {
            String strNextToken = stringTokenizer.nextToken();
            if (!y.b(strNextToken)) {
                arrayList.add(strNextToken);
            }
        }
        return arrayList;
    }
}
