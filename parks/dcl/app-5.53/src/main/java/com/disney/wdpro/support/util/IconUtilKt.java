package com.disney.wdpro.support.util;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: IconUtil.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¨\u0006\u0003"}, d2 = {"toIcon", "", "defaultIcon", "disney-support-lib_release"}, k = 2, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IconUtilKt {
    public static /* synthetic */ String toIcon$default(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = null;
        }
        return toIcon(str, str2);
    }

    @JvmOverloads
    public static final String toIcon(String str, String str2) {
        Integer intOrNull;
        if (str == null || str.length() == 0) {
            str = str2;
        }
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str, 16)) == null) {
            return null;
        }
        return Character.valueOf((char) intOrNull.intValue()).toString();
    }
}
