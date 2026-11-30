package com.assaabloy.seos.access.internal.b;

import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.ByteUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class g {
    private static final byte[] a = HexUtils.toBytes("000000000000000000 02 00");

    public static class e {
        public final byte[] b;
        public final byte[] c;

        e(byte[] bArr, byte[] bArr2) {
            this.c = ArrayUtils.copy(bArr);
            this.b = ArrayUtils.copy(bArr2);
        }
    }

    public static e a(SymmetricKeyPair symmetricKeyPair, short s) throws IOException {
        FluentOutputStream fluentOutputStream = new FluentOutputStream();
        byte b = 1;
        while (fluentOutputStream.size() < 22) {
            fluentOutputStream.write(symmetricKeyPair.macKey().cmac(new FluentOutputStream().write(ByteUtils.shortToByteArray(s)).write(a).write(ByteUtils.shortToByteArray((short) 176)).write(b).toByteArray()));
            b = (byte) (b + 1);
        }
        byte[] byteArray = fluentOutputStream.toByteArray();
        return new e(new FluentOutputStream().write(ByteUtils.shortToByteArray(s)).write(Arrays.copyOfRange(byteArray, 0, 6)).toByteArray(), Arrays.copyOfRange(byteArray, 6, 22));
    }
}
