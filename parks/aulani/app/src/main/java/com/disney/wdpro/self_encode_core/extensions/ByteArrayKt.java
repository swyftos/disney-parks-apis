package com.disney.wdpro.self_encode_core.extensions;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import com.disney.wdpro.self_encode_core.utils.CRC32Calculation;
import com.disney.wdpro.self_encode_core.utils.EncodingUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ByteArray.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0003"}, d2 = {"determineAndAppendPadding", "", "determineCRC32", "self-encode-core_release"}, k = 2, mv = {1, 8, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
public final class ByteArrayKt {
    public static final byte[] determineCRC32(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new CRC32Calculation().calculateCRC32(bArr, 0, bArr.length);
    }

    public static final byte[] determineAndAppendPadding(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        int length = bArr.length;
        float f = length / 16.0f;
        if (f <= 0.0f) {
            return bArr;
        }
        int iCeil = (int) ((((double) ((float) Math.ceil(f))) * ((double) 16)) - ((double) length));
        byte[] bArr2 = new byte[iCeil];
        for (int i = 0; i < iCeil; i++) {
            bArr2[i] = 0;
        }
        return EncodingUtils.INSTANCE.concatBytes(bArr, bArr2);
    }
}
