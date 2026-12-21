package com.go.disney.disneycruise.db.converters;

import android.text.TextUtils;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.google.common.base.Strings;
import com.google.common.primitives.Longs;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class DBConverters {
    private DBConverters() {
    }

    public static String stringListToString(List<String> list) {
        if (list == null) {
            return null;
        }
        return TextUtils.join(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR, list);
    }

    public static List<String> stringToStringList(String str) {
        if (Strings.isNullOrEmpty(str)) {
            return Collections.EMPTY_LIST;
        }
        return Arrays.asList(str.split(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR_REGEX));
    }

    public static String longArrayToString(long[] jArr) {
        if (jArr == null || jArr.length == 0) {
            return null;
        }
        return TextUtils.join(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR, Longs.asList(jArr));
    }

    public static long[] stringToLongArray(String str) {
        if (Strings.isNullOrEmpty(str)) {
            return new long[0];
        }
        String[] strArrSplit = str.split(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR_REGEX);
        long[] jArr = new long[strArrSplit.length];
        for (int i = 0; i < strArrSplit.length; i++) {
            jArr[i] = Long.valueOf(strArrSplit[i]).longValue();
        }
        return jArr;
    }
}
