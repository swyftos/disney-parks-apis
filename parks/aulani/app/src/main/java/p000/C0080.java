package p000;

import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.seos.access.util.SeosException;
import java.util.Arrays;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ήήςήςςς, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0080 {

    /* JADX INFO: renamed from: ч04470447ч0447ч0447, reason: contains not printable characters */
    private final byte[] f4060447044704470447;

    /* JADX INFO: renamed from: ч0447чч0447ч0447, reason: contains not printable characters */
    private final byte[] f407044704470447;

    /* JADX INFO: renamed from: чч0447ч0447ч0447, reason: contains not printable characters */
    private final byte[] f408044704470447;

    /* JADX INFO: renamed from: чччч0447ч0447, reason: contains not printable characters */
    private final byte[] f40904470447;

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    public C0080(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws SeosException {
        m611047C047C047C047C("randomIfd", bArr);
        m611047C047C047C047C("randomIcc", bArr2);
        m611047C047C047C047C("keyIfd", bArr3);
        m611047C047C047C047C("keyIcc", bArr4);
        this.f40904470447 = Arrays.copyOf(bArr, bArr.length);
        this.f407044704470447 = Arrays.copyOf(bArr2, bArr2.length);
        this.f408044704470447 = Arrays.copyOf(bArr3, bArr3.length);
        this.f4060447044704470447 = Arrays.copyOf(bArr4, bArr4.length);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.seos.access.util.SeosException */
    /* JADX INFO: renamed from: Ѽ047C047CѼ047CѼ047C, reason: contains not printable characters */
    private static void m611047C047C047C047C(String str, byte[] bArr) throws SeosException {
        if (bArr == null || bArr.length == 0) {
            throw new SeosException(GeneratedOutlineSupport.outline0(str, " generated during authentication is empty"));
        }
    }

    /* JADX INFO: renamed from: Ѽ047C047C047CѼѼ047C, reason: contains not printable characters */
    public byte[] m612047C047C047C047C() {
        byte[] bArr = this.f4060447044704470447;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: Ѽ047CѼѼ047CѼ047C, reason: contains not printable characters */
    public byte[] m613047C047C047C() {
        byte[] bArr = this.f407044704470447;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: ѼѼ047CѼ047CѼ047C, reason: contains not printable characters */
    public byte[] m614047C047C047C() {
        byte[] bArr = this.f40904470447;
        return Arrays.copyOf(bArr, bArr.length);
    }

    /* JADX INFO: renamed from: ѼѼѼѼ047CѼ047C, reason: contains not printable characters */
    public byte[] m615047C047C() {
        byte[] bArr = this.f408044704470447;
        return Arrays.copyOf(bArr, bArr.length);
    }
}
