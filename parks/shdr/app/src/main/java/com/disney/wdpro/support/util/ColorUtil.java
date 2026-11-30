package com.disney.wdpro.support.util;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/disney/wdpro/support/util/ColorUtil;", "", "<init>", "()V", "isValidColorFormat", "", "color", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ColorUtil {
    public static final ColorUtil INSTANCE = new ColorUtil();

    private ColorUtil() {
    }

    public final boolean isValidColorFormat(String color) {
        if (color == null || color.length() == 0 || !CollectionsKt.listOf((Object[]) new Integer[]{7, 9}).contains(Integer.valueOf(color.length())) || !StringsKt.startsWith$default(color, "#", false, 2, (Object) null)) {
            return false;
        }
        String strDrop = StringsKt.drop(color, 1);
        for (int i = 0; i < strDrop.length(); i++) {
            if (!StringsKt.contains$default((CharSequence) "0123456789abcdefABCDEF", strDrop.charAt(i), false, 2, (Object) null)) {
                return false;
            }
        }
        return true;
    }
}
