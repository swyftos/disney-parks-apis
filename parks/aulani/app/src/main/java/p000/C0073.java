package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.crypto.SymmetricKeyPair;
import com.assaabloy.seos.access.internal.util.ArrayUtils;
import com.assaabloy.seos.access.internal.util.FluentOutputStream;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.InvalidCounterException;
import com.assaabloy.seos.access.util.SeosException;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήήςςςς, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0073 {

    /* JADX INFO: renamed from: ч0447чч044704470447, reason: contains not printable characters */
    public static final int f3840447044704470447 = 8;

    /* JADX INFO: renamed from: чч0447ч044704470447, reason: contains not printable characters */
    public static final int f3850447044704470447 = 16;

    /* JADX INFO: renamed from: ч044704470447ч04470447, reason: contains not printable characters */
    private static final byte[] f38304470447044704470447 = HexUtils.toBytes("81828384858687888990919293949596");

    /* JADX INFO: renamed from: чччч044704470447, reason: contains not printable characters */
    private static final byte[] f386044704470447 = HexUtils.toBytes("8181818181818181");

    private C0073() {
    }

    /* JADX INFO: renamed from: Ѽ047C047C047C047CѼ047C, reason: contains not printable characters */
    public static C0110 m572047C047C047C047C047C(SymmetricKeyPair symmetricKeyPair, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArrEncrypt = symmetricKeyPair.encryptionKey().encrypt(new FluentOutputStream().write(bArr).write(bArr2).write(bArr3).toByteArray(), new byte[symmetricKeyPair.encryptionAlgorithm().blockSize()], false);
        return new C0110(C0110.f46004470447044704470447, new FluentOutputStream().write(bArrEncrypt).write(C0084.m630047C047C047C047C047C(symmetricKeyPair.macKey().cmac(bArrEncrypt))).toByteArray());
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.InvalidCounterException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: Ѽ047C047C047CѼ047C047C, reason: contains not printable characters */
    public static void m573047C047C047C047C047C(SymmetricKeyPair symmetricKeyPair, byte[] bArr, short s, String str) throws SeosException, InvalidCounterException {
        if (Arrays.equals(bArr, C0454.m1678043E(symmetricKeyPair, s).m1679043E())) {
            return;
        }
        short s2 = ByteBuffer.wrap(bArr).getShort();
        if (!Arrays.equals(bArr, C0454.m1678043E(symmetricKeyPair, s2).m1679043E())) {
            throw new SeosException(GeneratedOutlineSupport.outline0("Cryptogram data validation failed: ", str));
        }
        throw new InvalidCounterException(s2);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: Ѽ047C047CѼѼ047C047C, reason: contains not printable characters */
    public static byte[] m574047C047C047C047C(byte[] bArr, SymmetricKeyPair symmetricKeyPair) throws SeosException {
        C0110 c0110M720047C047C047C047C = C0110.m720047C047C047C047C(bArr);
        if (!c0110M720047C047C047C047C.m1640043E043E(C0110.f46004470447044704470447)) {
            throw new SeosException("Invalid response, expected response tag in the authentication template");
        }
        byte[] bArrM1641043E043E = c0110M720047C047C047C047C.m1641043E043E(C0110.f46004470447044704470447);
        C0084.m632047C047C047C047C(C0084.m630047C047C047C047C047C(symmetricKeyPair.macKey().cmac(Arrays.copyOf(bArrM1641043E043E, bArrM1641043E043E.length - 8))), Arrays.copyOfRange(bArrM1641043E043E, bArrM1641043E043E.length - 8, bArrM1641043E043E.length));
        return symmetricKeyPair.encryptionKey().decrypt(Arrays.copyOf(bArrM1641043E043E, bArrM1641043E043E.length - 8), new byte[symmetricKeyPair.encryptionAlgorithm().blockSize()], false);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: Ѽ047CѼ047CѼ047C047C, reason: contains not printable characters */
    public static byte[] m575047C047C047C047C(byte[] bArr, SymmetricKeyPair symmetricKeyPair, byte[] bArr2, byte[] bArr3) throws SeosException {
        byte[] bArrM574047C047C047C047C = m574047C047C047C047C(bArr, symmetricKeyPair);
        m577047C047C047C047C(Arrays.copyOfRange(bArrM574047C047C047C047C, 0, 8), bArr2, "R.ICC");
        m577047C047C047C047C(Arrays.copyOfRange(bArrM574047C047C047C047C, 8, 16), bArr3, "R.IFD");
        return bArrM574047C047C047C047C;
    }

    /* JADX INFO: renamed from: Ѽ047CѼѼѼ047C047C, reason: contains not printable characters */
    public static byte[] m576047C047C047C(boolean z) {
        return m578047C047C047C(z, f38304470447044704470447, 16);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: ѼѼ047C047CѼ047C047C, reason: contains not printable characters */
    private static void m577047C047C047C047C(byte[] bArr, byte[] bArr2, String str) throws SeosException {
        if (!Arrays.equals(bArr, bArr2)) {
            throw new SeosException(GeneratedOutlineSupport.outline0("Cryptogram data validation failed: ", str));
        }
    }

    /* JADX INFO: renamed from: ѼѼ047CѼѼ047C047C, reason: contains not printable characters */
    private static byte[] m578047C047C047C(boolean z, byte[] bArr, int i) {
        if (z) {
            return ArrayUtils.copy(bArr);
        }
        byte[] bArr2 = new byte[i];
        new SecureRandom().nextBytes(bArr2);
        return bArr2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.InvalidCounterException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: ѼѼѼ047CѼ047C047C, reason: contains not printable characters */
    public static byte[] m579047C047C047C(byte[] bArr, SymmetricKeyPair symmetricKeyPair, short s, byte[] bArr2) throws SeosException, InvalidCounterException {
        byte[] bArrM574047C047C047C047C = m574047C047C047C047C(bArr, symmetricKeyPair);
        m573047C047C047C047C047C(symmetricKeyPair, Arrays.copyOfRange(bArrM574047C047C047C047C, 0, 8), s, "R.ICC");
        m577047C047C047C047C(Arrays.copyOfRange(bArrM574047C047C047C047C, 8, 16), bArr2, "R.IFD");
        return bArrM574047C047C047C047C;
    }

    /* JADX INFO: renamed from: ѼѼѼѼѼ047C047C, reason: contains not printable characters */
    public static byte[] m580047C047C(boolean z) {
        return m578047C047C047C(z, f386044704470447, 8);
    }
}
