package p000;

import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.seos.access.domain.SeosTag;
import java.io.IOException;
import java.util.Enumeration;
import org.bouncycastle.asn1.ASN1InputStream;
import org.bouncycastle.asn1.ASN1Integer;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.ααδδαδδ, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0198 {

    /* JADX INFO: renamed from: Ѷ0476Ѷ0476ѶѶ0476, reason: contains not printable characters */
    private final String f710047604760476;

    /* JADX INFO: renamed from: ѶѶ04760476ѶѶ0476, reason: contains not printable characters */
    private final int f711047604760476;

    /* JADX INFO: renamed from: ѶѶѶ0476ѶѶ0476, reason: contains not printable characters */
    private final int f71204760476;

    /* JADX INFO: renamed from: ѶѶ0476ѶѶѶ0476, reason: contains not printable characters */
    public static final SeosTag f70904760476 = new SeosTag(65281);

    /* JADX INFO: renamed from: Ѷ04760476ѶѶѶ0476, reason: contains not printable characters */
    public static final C0198 f708047604760476 = new C0198(1, null, -1);

    public C0198(int i, String str, int i2) {
        this.f71204760476 = i;
        this.f710047604760476 = str;
        this.f711047604760476 = i2;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ї0457ї045704570457ї, reason: contains not printable characters */
    public static C0198 m9990457045704570457(byte[] bArr) throws ApiException {
        try {
            ASN1InputStream aSN1InputStream = new ASN1InputStream(bArr);
            try {
                Enumeration objects = aSN1InputStream.readObject().getObjects();
                int iIntValue = ((ASN1Integer) objects.nextElement()).getValue().intValue();
                if (iIntValue != 1) {
                    throw new ApiException(InternalErrorCode.INTERNAL_ERROR, C0441.m1559040F040F040F("3\u0016kV7sCW\u0002&pC\u007f\u000f\r)\u001a\u0002fb\u0011u=\u000f\u0016Q[8K\f\rz~yl+Ejkx.\u001c6i02.|\nX", (char) (C0421.m1523046D046D046D046D() ^ (-2116079635)), (char) (C0420.m1522046D046D() ^ 831682824)) + iIntValue);
                }
                C0198 c0198 = new C0198(iIntValue, String.valueOf(((ASN1Integer) objects.nextElement()).getPositiveValue()), ((ASN1Integer) objects.nextElement()).getPositiveValue().intValue());
                aSN1InputStream.close();
                return c0198;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        aSN1InputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (IOException e) {
            throw new ApiException(InternalErrorCode.INTERNAL_ERROR, e, C0441.m1557040F040F040F040F("`o\u0018\u000f0S~u\u0019=.SLo\u00120,R?u\r}[M-n{r\u0018O,", (char) (C0418.m1516046D046D046D() ^ 1672317521), (char) (C0419.m1520046D046D046D() ^ 402053454), (char) (C0420.m1522046D046D() ^ 831682822)));
        }
    }

    /* JADX INFO: renamed from: ї04570457045704570457ї, reason: contains not printable characters */
    public int m100004570457045704570457() {
        return this.f71204760476;
    }

    /* JADX INFO: renamed from: ї04570457ї04570457ї, reason: contains not printable characters */
    public int m10010457045704570457() {
        return this.f711047604760476;
    }

    /* JADX INFO: renamed from: її0457045704570457ї, reason: contains not printable characters */
    public String m10020457045704570457() {
        return this.f710047604760476;
    }

    /* JADX INFO: renamed from: їїї045704570457ї, reason: contains not printable characters */
    public boolean m1003045704570457() {
        return this != f708047604760476;
    }
}
