package com.disney.wdpro.zootopia_ui_lib.utils;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/utils/FastClickCheckUtils;", "", "<init>", "()V", "MIN_CLICK_DELAY_TIME", "", "lastClickTime", "", "isFastClick", "", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FastClickCheckUtils {
    public static final FastClickCheckUtils INSTANCE = new FastClickCheckUtils();
    private static final int MIN_CLICK_DELAY_TIME = 1000;
    private static long lastClickTime;

    private FastClickCheckUtils() {
    }

    public static final boolean isFastClick() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = jCurrentTimeMillis - lastClickTime <= 1000;
        lastClickTime = jCurrentTimeMillis;
        return z;
    }
}
