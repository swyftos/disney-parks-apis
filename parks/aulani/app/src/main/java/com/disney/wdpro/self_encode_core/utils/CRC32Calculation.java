package com.disney.wdpro.self_encode_core.utils;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.assaabloy.seos.access.apdu.ApduCommand;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: EncryptionUtils.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0007J\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/self_encode_core/utils/CRC32Calculation;", "", "()V", "crc", "", "polynomial", "CRC32Value", "i", "calculateCRC32", "", "buffer", "offset", "length", "intToBytes", "reset", "", "setPolynomial", "self-encode-core_release"}, k = 1, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class CRC32Calculation {
    private int polynomial = -306674912;
    private int crc = -1;

    public final byte[] calculateCRC32(byte[] bArr, int i) {
        Intrinsics.checkNotNullParameter(bArr, "buffer");
        return calculateCRC32$default(this, bArr, 0, i, 2, null);
    }

    public final byte[] intToBytes(int i) {
        byte[] bArrArray = ByteBuffer.allocate(4).putInt(i).array();
        Intrinsics.checkNotNullExpressionValue(bArrArray, "allocate(Int.SIZE_BYTES).putInt(i).array()");
        return bArrArray;
    }

    private final int CRC32Value(int i) {
        for (int i2 = 8; i2 > 0; i2--) {
            int i3 = i & 1;
            i >>>= 1;
            if (i3 == 1) {
                i ^= this.polynomial;
            }
        }
        return i;
    }

    public static /* synthetic */ byte[] calculateCRC32$default(CRC32Calculation cRC32Calculation, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        return cRC32Calculation.calculateCRC32(bArr, i, i2);
    }

    public final byte[] calculateCRC32(byte[] buffer, int offset, int length) {
        Intrinsics.checkNotNullParameter(buffer, "buffer");
        int i = length + offset;
        while (offset < i) {
            int i2 = this.crc;
            this.crc = CRC32Value((i2 ^ buffer[offset]) & ApduCommand.APDU_DATA_MAX_LENGTH) ^ ((i2 >>> 8) & 16777215);
            offset++;
        }
        return ArraysKt.reversedArray(intToBytes(this.crc));
    }

    public final void reset() {
        this.crc = 0;
    }

    public final void setPolynomial(int polynomial) {
        this.polynomial = polynomial;
    }
}
