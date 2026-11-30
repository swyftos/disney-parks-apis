package com.disney.wdpro.support.util;

import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/disney/wdpro/support/util/FastClick;", "", "<init>", "()V", "lastClickTime", "", "isFastClick", "", "delayTime", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FastClick {
    public static final FastClick INSTANCE = new FastClick();
    private static long lastClickTime;

    private FastClick() {
    }

    public final boolean isFastClick(int delayTime) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = jCurrentTimeMillis - lastClickTime;
        if (0 <= j && j <= delayTime) {
            return true;
        }
        lastClickTime = jCurrentTimeMillis;
        return false;
    }
}
