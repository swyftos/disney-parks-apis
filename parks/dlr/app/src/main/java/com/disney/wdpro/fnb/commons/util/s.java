package com.disney.wdpro.fnb.commons.util;

import kotlin.Metadata;
import org.apache.tika.utils.StringUtils;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u0019\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {StringUtils.EMPTY, "multiple", "a", "(II)I", "android-fnb-commons_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class s {
    public static final int a(int i, int i2) {
        if (i2 > 0) {
            if (i <= i2) {
                return i2;
            }
            int i3 = i % i2;
            int i4 = i3 + ((((i3 ^ i2) & ((-i3) | i3)) >> 31) & i2);
            if (i4 != 0) {
                return (i + i2) - i4;
            }
        }
        return i;
    }
}
