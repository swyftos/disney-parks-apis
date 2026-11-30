package p000;

import com.assaabloy.mobilekeys.common.tools.HexUtils;
import com.assaabloy.seos.access.apdu.ApduResult;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.access.util.SeosConstants;
import java.io.ByteArrayOutputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήςήςςςή, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0100 {

    /* JADX INFO: renamed from: ч0447чч0447чч, reason: contains not printable characters */
    private static final int f43904470447 = 111;

    /* JADX INFO: renamed from: чч0447ч0447чч, reason: contains not printable characters */
    private static final int f44004470447 = 132;

    /* JADX INFO: renamed from: чччч0447чч, reason: contains not printable characters */
    private static final byte[] f4410447 = HexUtils.toBytes(C0441.m1559040F040F040F("wedcba`cb]\\[Z_XXVUTT", (char) (C0421.m1523046D046D046D046D() ^ (-2116079800)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839))));

    private C0100() {
    }

    /* JADX INFO: renamed from: Ъ042AЪ042AЪ042AЪ, reason: contains not printable characters */
    public static boolean m683042A042A042A(byte[] bArr) {
        return Arrays.equals(SeosConstants.getSeosAppletAid(), bArr) || m685042A042A(bArr);
    }

    /* JADX INFO: renamed from: ЪЪ042A042AЪ042AЪ, reason: contains not printable characters */
    public static ApduResult m684042A042A042A(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(f43904470447);
        byteArrayOutputStream.write(bArr.length + 2);
        byteArrayOutputStream.write(f44004470447);
        byteArrayOutputStream.write(bArr.length);
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        byteArrayOutputStream.write(StatusWord.NO_ERROR.toBytes(), 0, 2);
        return new ApduResult(byteArrayOutputStream.toByteArray());
    }

    /* JADX INFO: renamed from: ЪЪЪ042AЪ042AЪ, reason: contains not printable characters */
    public static boolean m685042A042A(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = f4410447;
        return length > bArr2.length && Arrays.equals(bArr2, Arrays.copyOf(bArr, bArr2.length));
    }
}
