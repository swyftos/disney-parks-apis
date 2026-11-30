package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d {
    public static void d(byte[] bArr, byte[] bArr2) {
        if (Arrays.equals(bArr, bArr2)) {
            return;
        }
        StringBuilder sb = new StringBuilder("Invalid MAC, expected: ");
        sb.append(HexUtils.toHex(bArr2));
        sb.append(", calculated: ");
        sb.append(HexUtils.toHex(bArr));
        throw new SeosException(sb.toString());
    }
}
