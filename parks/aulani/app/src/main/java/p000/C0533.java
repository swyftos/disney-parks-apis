package p000;

import android.content.SharedPreferences;
import com.assaabloy.seos.access.internal.util.HexUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.bouncycastle.crypto.digests.SHA256Digest;
import org.bouncycastle.util.encoders.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόϕϕϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public final class C0533 implements InterfaceC0503 {

    /* JADX INFO: renamed from: Ї040704070407Ї04070407, reason: contains not printable characters */
    public static int f249104070407040704070407 = 18;

    /* JADX INFO: renamed from: Ї0407ЇЇ040704070407, reason: contains not printable characters */
    public static int f24920407040704070407 = 1;

    /* JADX INFO: renamed from: ЇЇ0407Ї040704070407, reason: contains not printable characters */
    public static int f24930407040704070407 = 2;

    /* JADX INFO: renamed from: ЇЇЇЇ040704070407, reason: contains not printable characters */
    public static int f2494040704070407;

    /* JADX INFO: renamed from: ю044E044E044E044Eюю, reason: contains not printable characters */
    private final Logger f2495044E044E044E044E;

    /* JADX INFO: renamed from: ю044Eююю044Eю, reason: contains not printable characters */
    private final SharedPreferences f2496044E044E;

    /* JADX INFO: renamed from: юю044Eюю044Eю, reason: contains not printable characters */
    private final InterfaceC0305 f2497044E044E;

    /* JADX INFO: renamed from: ююююю044Eю, reason: contains not printable characters */
    private String f2498044E;

    public C0533(SharedPreferences sharedPreferences, InterfaceC0305 interfaceC0305) {
        Intrinsics.checkParameterIsNotNull(sharedPreferences, C0441.m1559040F040F040F("\u0002\u0005xzz\t|\u0007|\u007f\u000f", (char) (C0421.m1523046D046D046D046D() ^ (-2116079646)), (char) (C0418.m1516046D046D046D() ^ 1672317490)));
        Intrinsics.checkParameterIsNotNull(interfaceC0305, C0441.m1557040F040F040F040F("u\bw\u0002\tbw\u0006y\u0001\u007f\u000e", (char) (C0418.m1516046D046D046D() ^ 1672317600), (char) (C0418.m1516046D046D046D() ^ 1672317518), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))));
        this.f2496044E044E = sharedPreferences;
        this.f2497044E044E = interfaceC0305;
        Logger logger = LoggerFactory.getLogger((Class<?>) C0533.class);
        if (logger == null) {
            Intrinsics.throwNpe();
        }
        this.f2495044E044E044E044E = logger;
        this.f2498044E = "";
    }

    /* JADX INFO: renamed from: Ї04070407Ї040704070407, reason: contains not printable characters */
    public static int m207304070407040704070407() {
        return 14;
    }

    /* JADX INFO: renamed from: ЇЇЇ0407040704070407, reason: contains not printable characters */
    public static int m20740407040704070407() {
        return 1;
    }

    /* JADX INFO: renamed from: Ѩ04680468ѨѨѨ0468, reason: contains not printable characters */
    private final boolean m2075046804680468(byte[][] bArr, String str, SharedPreferences sharedPreferences, InterfaceC0305 interfaceC0305) throws Exception {
        try {
            try {
                long jLongValue = ((Long) Class.forName(C0441.m1559040F040F040F("`netrmi4v{7]\u0005\u007f\u0002s|S}\u0002v\u007f", (char) (C0420.m1522046D046D() ^ 831682985), (char) (C0420.m1522046D046D() ^ 831682825))).getMethod(C0441.m1559040F040F040F("&, .0!\u001f\f\u001e\u0019#*\u001e!\u0018", (char) (C0418.m1516046D046D046D() ^ 1672317600), (char) (C0420.m1522046D046D() ^ 831682820)), new Class[0]).invoke(null, new Object[0])).longValue();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(C0441.m1559040F040F040F("rvzt{\u0003}\u007firyLnd", (char) (C0421.m1523046D046D046D046D() ^ (-2116079786)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835))), C0083.m626042A042A042A042A(bArr));
                editorEdit.putString(C0441.m1557040F040F040F040F("\u0010\u0012\u0014\fx\u001e\u0017\u0017\u0007\u000eb\u0007\u0003\u007f\u0007\u000e\u000f\u0006\\\u0005x", (char) (C0419.m1520046D046D046D() ^ 402053620), (char) (C0420.m1522046D046D() ^ 831683031), (char) (C0420.m1522046D046D() ^ 831682817)), str);
                boolean zCommit = editorEdit.commit();
                try {
                    int iLongValue = (int) (((Long) Class.forName(C0441.m1557040F040F040F040F("AS\u0012h*lo\u0002\bTW\u0002p3|2\u0003`R\u001aV'", (char) (C0421.m1523046D046D046D046D() ^ (-2116079621)), (char) (C0419.m1520046D046D046D() ^ 402053473), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).getMethod(C0441.m1559040F040F040F("{\u0004y\n\u000e\u0001\u0001o\u0004\u0001\r\u0016\f\u0011\n", (char) (C0420.m1522046D046D() ^ 831682965), (char) (C0420.m1522046D046D() ^ 831682818)), new Class[0]).invoke(null, new Object[0])).longValue() - jLongValue);
                    Integer.valueOf(iLongValue);
                    int i = f249104070407040704070407;
                    if (((f24920407040704070407 + i) * i) % f24930407040704070407 != f2494040704070407) {
                        f249104070407040704070407 = m207304070407040704070407();
                        f2494040704070407 = m207304070407040704070407();
                    }
                    interfaceC0305.mo1160047104710471(new C0303(iLongValue, iLongValue));
                    return zCommit;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (Exception e2) {
                throw e2;
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    /* JADX INFO: renamed from: ѨѨѨ0468ѨѨ0468, reason: contains not printable characters */
    private final String m207604680468(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString(C0441.m1559040F040F040F("!%%\u001f2902\u0018!$v%\u001b", (char) (C0418.m1516046D046D046D() ^ 1672317454), (char) (C0419.m1520046D046D046D() ^ 402053594)), null);
    }

    @Override // p000.InterfaceC0503
    /* JADX INFO: renamed from: Ѩ0468Ѩ0468ѨѨ0468 */
    public C0516 mo1917046804680468() throws Exception {
        try {
            try {
                Class.forName(C0441.m1559040F040F040F("заЮЯпкнмсјзѓйпр8жзэюялм", (char) (C0419.m1520046D046D046D() ^ 402053537), (char) (C0419.m1520046D046D046D() ^ 402053593))).getMethod(C0441.m1557040F040F040F040F("єԄa\u0018Dz(\\\u000bA̳ѣғ", (char) (C0420.m1522046D046D() ^ 831682895), (char) (C0420.m1522046D046D() ^ 831682992), (char) (C0418.m1516046D046D046D() ^ 1672317491)), new Class[0]).invoke(null, new Object[0]);
                String strM207604680468 = m207604680468(this.f2496044E044E);
                int i = f249104070407040704070407;
                if (((f24920407040704070407 + i) * i) % f24930407040704070407 != f2494040704070407) {
                    f249104070407040704070407 = 15;
                    f2494040704070407 = m207304070407040704070407();
                }
                if (strM207604680468 == null) {
                    return new C0516(null, null);
                }
                try {
                    long jLongValue = ((Long) Class.forName(C0441.m1559040F040F040F("lzq\u0001vqm8rw3Yxsug\t_\n\u000ez\u0004", (char) (C0421.m1523046D046D046D046D() ^ (-2116079658)), (char) (C0419.m1520046D046D046D() ^ 402053595))).getMethod(C0441.m1557040F040F040F040F(":\u0012\u0015q\u0003CP\f-u\u000fdg:@", (char) (C0418.m1516046D046D046D() ^ 1672317598), (char) (C0419.m1520046D046D046D() ^ 402053419), (char) (C0418.m1516046D046D046D() ^ 1672317490)), new Class[0]).invoke(null, new Object[0])).longValue();
                    String string = this.f2496044E044E.getString(C0441.m1559040F040F040F("}\u007f\u0002yf\f\u0005\u0005t{Ptpmt{|sJrf", (char) (C0419.m1520046D046D046D() ^ 402053436), (char) (C0420.m1522046D046D() ^ 831682823)), "");
                    this.f2498044E = string != null ? string : "";
                    byte[][] bArrM625042A042A042A = C0083.m625042A042A042A(strM207604680468);
                    try {
                        this.f2497044E044E.mo1160047104710471(new C0241((int) (((Long) Class.forName(C0441.m1557040F040F040F040F("H\b}\u0010\r\u000b\u0006S\u0015\rGp\u0017\u0015\u0016\u000b\u0013\\\u0006\r\u0001\r", (char) (C0418.m1516046D046D046D() ^ 1672317522), (char) (C0418.m1516046D046D046D() ^ 1672317515), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).getMethod(C0441.m1559040F040F040F("u{o}\u007fpn[mhrympg", (char) (C0418.m1516046D046D046D() ^ 1672317457), (char) (C0418.m1516046D046D046D() ^ 1672317488)), new Class[0]).invoke(null, new Object[0])).longValue() - jLongValue)));
                        String string2 = this.f2496044E044E.getString(C0441.m1559040F040F040F("rlZhogkc>Wj5eY", (char) (C0420.m1522046D046D() ^ 831682948), (char) (C0419.m1520046D046D046D() ^ 402053595)), null);
                        return new C0516(bArrM625042A042A042A, string2 != null ? HexUtils.toBytes(string2) : null);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (Exception e3) {
                throw e3;
            }
        } catch (InvocationTargetException e4) {
            throw e4.getCause();
        }
    }

    @Override // p000.InterfaceC0503
    /* JADX INFO: renamed from: ѨѨ04680468ѨѨ0468 */
    public boolean mo1918046804680468(byte[][] bArr) throws Exception {
        try {
            Class.forName(C0441.m1557040F040F040F040F("іяэюўљќћѠѷіѲјўџWѕіѬѭѮњћ", (char) (C0418.m1516046D046D046D() ^ 1672317650), (char) (C0420.m1522046D046D() ^ 831682893), (char) (C0418.m1516046D046D046D() ^ 1672317488))).getMethod(C0441.m1559040F040F040F("҄҅274:6;8>ҎҏҐ", (char) (C0418.m1516046D046D046D() ^ 1672317515), (char) (C0418.m1516046D046D046D() ^ 1672317494)), new Class[0]).invoke(null, new Object[0]);
            Intrinsics.checkParameterIsNotNull(bArr, C0441.m1557040F040F040F040F("^`bZGleeU\\", (char) (C0420.m1522046D046D() ^ 831682923), (char) (C0419.m1520046D046D046D() ^ 402053433), (char) (C0418.m1516046D046D046D() ^ 1672317493)));
            Iterable iterableAsIterable = ArraysKt.asIterable(bArr);
            SHA256Digest sHA256Digest = new SHA256Digest();
            Iterator it = iterableAsIterable.iterator();
            while (true) {
                if (((f249104070407040704070407 + m20740407040704070407()) * f249104070407040704070407) % f24930407040704070407 != f2494040704070407) {
                    f249104070407040704070407 = 38;
                    f2494040704070407 = 99;
                }
                if (!it.hasNext()) {
                    break;
                }
                byte[] bArr2 = (byte[]) it.next();
                sHA256Digest.update(bArr2, 0, bArr2.length);
            }
            byte[] bArr3 = new byte[sHA256Digest.getDigestSize()];
            sHA256Digest.doFinal(bArr3, 0);
            String base64String = Base64.toBase64String(bArr3);
            Intrinsics.checkExpressionValueIsNotNull(base64String, C0441.m1557040F040F040F040F("N@\u001ac\u0004eCe\u0016Piq\u0010\u001b%Z\u001eg\u001c_msToZ=f", (char) (C0418.m1516046D046D046D() ^ 1672317496), (char) (C0419.m1520046D046D046D() ^ 402053420), (char) (C0420.m1522046D046D() ^ 831682819)));
            if (Intrinsics.areEqual(this.f2498044E, base64String)) {
                return false;
            }
            m2075046804680468(bArr, base64String, this.f2496044E044E, this.f2497044E044E);
            this.f2498044E = base64String;
            return true;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        }
    }

    @Override // p000.InterfaceC0503
    /* JADX INFO: renamed from: ѨѨ0468ѨѨѨ0468 */
    public void mo191904680468() {
        SharedPreferences.Editor editorClear = this.f2496044E044E.edit().clear();
        int i = f249104070407040704070407;
        if (((f24920407040704070407 + i) * i) % f24930407040704070407 != f2494040704070407) {
            f249104070407040704070407 = m207304070407040704070407();
            f2494040704070407 = m207304070407040704070407();
        }
        editorClear.commit();
    }
}
