package com.microblink.blinkcard.secured;

import kotlin.io.encoding.Base64;
import org.bouncycastle.bcpg.sig.RevocationKeyTags;
import org.bouncycastle.bcpg.sig.RevocationReasonTags;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.math.ec.Tnaf;

/* JADX INFO: compiled from: line */
/* JADX INFO: loaded from: classes6.dex */
public abstract class IIIlIIllII {
    public static final byte[] llIIlIlIIl = {-75, -11, 17, -104, 102, -99, -52, -52, -36, -45, -96, 110, 102, 125, -78, 35, 39, -34, -18, 57, 65, 29, 49, 75, 66, 62, 34, -69, -74, 109, -60, 97};
    public static final byte[] IlIllIlIIl = {0, -117, -106, -91, 116, -30, -29, 67, -67, 92, -81, 103, -73, -100, RevocationKeyTags.CLASS_SENSITIVE, 84, 15, 20, -32, 113, 57, 51, -55, 18, -28, 121, 37, Tnaf.POW_2_WIDTH, -38, 11, -108, Base64.padSymbol};
    public static final byte[] IllIIIllII = {-5, 19, -46, -120, -61, 24, 79, -113, 79, 13, -80, -23, 92, 28, -92, -127, -4, -127, -87, 8, 38, -123, -48, -20, 99, 35, 39, 33, 11, 10, 85, -121};
    public static final byte[] llIIIlllll = {89, -13, 11, 30, 86, -82, 117, 120, -8, -59, -18, 107, 42, -49, -92, 36, -21, -22, -95, -118, -78, -100, -76, -110, 93, 33, 7, -46, 26, -26, -108, -86};
    public static final byte[] IllIIIIllI = {-66, -108, -115, 82, 122, 106, -101, -100, -74, 82, 31, -97, -121, 24, 101, -99, -19, -37, 97, -125, -65, -55, 114, 57, -56, 110, 120, -62, 77, 20, 70, -126};
    public static final byte[] lIlIIIIlIl = {-89, -80, 9, RevocationReasonTags.USER_NO_LONGER_VALID, 77, 46, 52, -19, -20, -16, 111, 111, 126, -58, 78, 89, 65, -33, -16, 81, -122, 6, RevocationKeyTags.CLASS_SENSITIVE, -41, 99, PSSSigner.TRAILER_IMPLICIT, -2, 47, 74, -125, -23, 62};
    public static final byte[] llIIlIIlll = {-39, 113, -10, 8, 83, -109, 98, -77, 117, 71, 67, 100, -8, -109, -103, -75, 60, 31, 79, Base64.padSymbol, 99, -23, -27, 75, 121, 35, 8, 22, 93, -63, 15, -38};
    public static final byte[] IIlIIIllIl = {96, 45, -85, -78, Tnaf.POW_2_WIDTH, -70, -40, 112, -72, -20, -87, 49, 96, 69, -104, 23, 15, -25, -46, 94, -22, 124, -90, -90, 9, 67, 68, 106, 108, -55, -106, 25};
    public static final byte[] lIIIIIllll = {-106, -14, 17, 60, -9, -47, 51, 7, 37, 111, -89, 120, -86, 71, Tnaf.POW_2_WIDTH, -24, 8, -19, 110, -22, 37, -81, -79, -18, -80, 66, 82, -60, -121, 123, -52, -118};
    public static final byte[] lllIIIlIlI = {-20, 103, -12, -113, -14, -92, -78, -28, -53, -48, 104, -13, 10, 93, -67, 6, 110, 70, 79, -51, -9, -32, 94, 46, -18, -115, 123, 9, -40, 81, 42, -86};
    public static final byte[] IlIllIlllI = {-113, 33, -4, -48, -120, 106, -52, 5, 14, -126, -94, 0, -39, 96, -57, 86, 17, -46, -56, 71, -78, 38, -95, 12, -70, 82, -5, 110, -109, -25, -67, 50};

    public static boolean llIIlIlIIl(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }
}
