package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.internal.util.HexUtils;
import com.assaabloy.seos.access.util.SeosException;
import java.math.BigInteger;
import java.util.Arrays;
import org.bouncycastle.util.BigIntegers;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήςςςςς, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0084 {

    /* JADX INFO: renamed from: ч04470447ч044704470447, reason: contains not printable characters */
    public static final int f41004470447044704470447 = 8;

    /* JADX INFO: renamed from: ччч0447044704470447, reason: contains not printable characters */
    private static final int f4110447044704470447 = 32;

    private C0084() {
    }

    /* JADX INFO: renamed from: Ѽ047C047CѼ047C047C047C, reason: contains not printable characters */
    public static byte[] m630047C047C047C047C047C(byte[] bArr) {
        if (bArr != null) {
            return Arrays.copyOf(bArr, 8);
        }
        return null;
    }

    /* JADX INFO: renamed from: ѼѼ047CѼ047C047C047C, reason: contains not printable characters */
    public static byte[] m631047C047C047C047C(BigInteger bigInteger) {
        return BigIntegers.asUnsignedByteArray(f4110447044704470447, bigInteger);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: ѼѼѼ047C047C047C047C, reason: contains not printable characters */
    public static void m632047C047C047C047C(byte[] bArr, byte[] bArr2) throws SeosException {
        if (!Arrays.equals(bArr, bArr2)) {
            throw new SeosException(GeneratedOutlineSupport.outline1("Invalid MAC, expected: ").append(HexUtils.toHex(bArr2)).append(", calculated: ").append(HexUtils.toHex(bArr)).toString());
        }
    }
}
