package com.disney.wdpro.zootopia_ui_lib.hybrid;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0005H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/hybrid/ZootopiaHybridHelper;", "", "<init>", "()V", "FLAG_ZTV", "", "FLAG_MALL", "FLAG_TASK", "FLAG_ZPROFILE", "isZtvOrMallUrl", "", "decodedURL", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaHybridHelper {
    private static final String FLAG_MALL = "/uic/mall";
    private static final String FLAG_TASK = "/z-assembler-ui";
    private static final String FLAG_ZPROFILE = "/z-profile/";
    private static final String FLAG_ZTV = "/uic/zootopia";
    public static final ZootopiaHybridHelper INSTANCE = new ZootopiaHybridHelper();

    private ZootopiaHybridHelper() {
    }

    public static final boolean isZtvOrMallUrl(String decodedURL) {
        Intrinsics.checkNotNullParameter(decodedURL, "decodedURL");
        return StringsKt.contains((CharSequence) decodedURL, (CharSequence) FLAG_ZTV, true) || StringsKt.contains((CharSequence) decodedURL, (CharSequence) FLAG_MALL, true) || StringsKt.contains((CharSequence) decodedURL, (CharSequence) FLAG_TASK, true) || StringsKt.contains((CharSequence) decodedURL, (CharSequence) FLAG_ZPROFILE, true);
    }
}
