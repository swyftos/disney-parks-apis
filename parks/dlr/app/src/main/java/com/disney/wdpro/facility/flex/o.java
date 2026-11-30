package com.disney.wdpro.facility.flex;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes26.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a#\u0010\u0002\u001a\u0004\u0018\u00010\u0000*\u0004\u0018\u00010\u00002\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"", "defaultIcon", "b", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "disney-support-lib_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class o {
    @JvmOverloads
    @Nullable
    public static final String a(@Nullable String str) {
        return c(str, null, 1, null);
    }

    @JvmOverloads
    @Nullable
    public static final String b(@Nullable String str, @Nullable String str2) {
        Integer intOrNull;
        if (str == null || str.length() == 0) {
            str = str2;
        }
        if (str == null || (intOrNull = StringsKt.toIntOrNull(str, 16)) == null) {
            return null;
        }
        return String.valueOf((char) intOrNull.intValue());
    }

    public static /* synthetic */ String c(String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = null;
        }
        return b(str, str2);
    }
}
