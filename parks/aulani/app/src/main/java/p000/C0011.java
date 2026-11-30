package p000;

import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.άάάρράά, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0011 {

    /* JADX INFO: renamed from: т04420442т044204420442, reason: contains not printable characters */
    public static int f8104420442044204420442 = 2;

    /* JADX INFO: renamed from: т0442тт044204420442, reason: contains not printable characters */
    public static int f820442044204420442 = 0;

    /* JADX INFO: renamed from: тт0442т044204420442, reason: contains not printable characters */
    public static int f830442044204420442 = 1;

    /* JADX INFO: renamed from: тттт044204420442, reason: contains not printable characters */
    public static int f84044204420442 = 86;

    /* JADX INFO: renamed from: Ѕ0405ЅЅЅЅЅ, reason: contains not printable characters */
    public static byte[] m1180405(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C0441.m1559040F040F040F("\u0006\t\u0016", (char) (C0418.m1516046D046D046D() ^ 1672317582), (char) (C0420.m1522046D046D() ^ 831682823)));
        int iM1522046D046D = C0420.m1522046D046D() ^ 831682834;
        int i = f84044204420442;
        int i2 = f830442044204420442;
        if (((i + i2) * i) % f8104420442044204420442 != 0) {
            try {
                if (((i2 + i) * i) % ((Integer) Class.forName(C0441.m1559040F040F040F("гЬЪЫлжйинєгяелм4вгдъызи", (char) (C0419.m1520046D046D046D() ^ 402053549), (char) (C0420.m1522046D046D() ^ 831682818))).getMethod(C0441.m1557040F040F040F040F("˺dgfc˵_ba^[^]ZWZYVSVUR", (char) (C0419.m1520046D046D046D() ^ 402053478), (char) (C0418.m1516046D046D046D() ^ 1672317631), (char) (831682818 ^ C0420.m1522046D046D())), new Class[0]).invoke(null, new Object[0])).intValue() != f820442044204420442) {
                    try {
                        f84044204420442 = ((Integer) Class.forName(C0441.m1559040F040F040F("̢̢̨̛̙̜̙̜̱̔̎̌̐̏̕\u0003́̀˿̓̒˼˻", (char) (C0421.m1523046D046D046D046D() ^ (-2116079682)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).getMethod(C0441.m1557040F040F040F040F("мθ˶0h#\u0013S$DlH\u0003v\u000fi@\u001e\u007f", (char) (C0420.m1522046D046D() ^ 831682819), (char) (C0419.m1520046D046D046D() ^ 402053543), (char) (C0421.m1523046D046D046D046D() ^ (-2116079840))), new Class[0]).invoke(null, new Object[0])).intValue();
                        f820442044204420442 = 58;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
                f84044204420442 = 99;
                f820442044204420442 = 10;
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            } catch (Exception e4) {
                throw e4;
            }
        }
        Cipher cipher = Cipher.getInstance(C0441.m1557040F040F040F040F("SI\u0006S\u001e\u000f>\u001cs`\u0007\t!.mbx0#N", (char) iM1522046D046D, (char) (C0418.m1516046D046D046D() ^ 1672317605), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838))));
        cipher.init(1, secretKeySpec, ivParameterSpec);
        return cipher.doFinal(bArr);
    }

    /* JADX INFO: renamed from: ЅЅ0405ЅЅЅЅ, reason: contains not printable characters */
    public static InputStream m1190405(InputStream inputStream, byte[] bArr, byte[] bArr2) throws Exception {
        int i = f84044204420442;
        if (((f830442044204420442 + i) * i) % f8104420442044204420442 != f820442044204420442) {
            f84044204420442 = 64;
            f820442044204420442 = 27;
        }
        try {
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, C0441.m1559040F040F040F(";>O", (char) (C0418.m1516046D046D046D() ^ 1672317490), (char) (C0420.m1522046D046D() ^ 831682816)));
            char cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682910);
            int i2 = f84044204420442;
            int i3 = f830442044204420442;
            int i4 = i2 + i3;
            if (((i3 + i2) * i2) % f8104420442044204420442 != 0) {
                try {
                    f84044204420442 = ((Integer) Class.forName(C0441.m1559040F040F040F("ҠҙҗҘҨңҦҥҪӁҠҼҢҨҩ\"ҟҠҡҷҸҤҥ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079674)), (char) (C0419.m1520046D046D046D() ^ 402053593))).getMethod(C0441.m1557040F040F040F040F("ʒʑʐy|{xuxwtqtspmpol", (char) (C0420.m1522046D046D() ^ 831683024), (char) (C0418.m1516046D046D046D() ^ 1672317652), (char) (C0418.m1516046D046D046D() ^ 1672317494)), new Class[0]).invoke(null, new Object[0])).intValue();
                    try {
                        f820442044204420442 = ((Integer) Class.forName(C0441.m1557040F040F040F040F("ͻͲͮͭͻʹ͵Ͳ͵Ίͧ\u0381ͥͩͨ\\͚͙͕͔ͬͫ͘", (char) (C0420.m1522046D046D() ^ 831682829), (char) (C0419.m1520046D046D046D() ^ 402053614), (char) (402053593 ^ C0419.m1520046D046D046D()))).getMethod(C0441.m1559040F040F040F("ӯӰԽk?\n(.\u000bOG+\u007f}cD\u000f|S", (char) (C0420.m1522046D046D() ^ 831682989), (char) (C0420.m1522046D046D() ^ 831682821)), new Class[0]).invoke(null, new Object[0])).intValue();
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
            if ((i4 * i2) % f8104420442044204420442 != f820442044204420442) {
                f84044204420442 = 77;
                try {
                    f820442044204420442 = ((Integer) Class.forName(C0441.m1557040F040F040F040F("Ͱͩͧͨ\u0378ͳͶ͵ͺΑͰΌͲ\u0378\u0379oͯͰͱ·Έʹ͵", (char) (C0421.m1523046D046D046D046D() ^ (-2116079794)), (char) (C0420.m1522046D046D() ^ 831683000), (char) (C0418.m1516046D046D046D() ^ 1672317488))).getMethod(C0441.m1557040F040F040F040F("\u0378ͷͶadc`]`_\\Y\\[XUXWT", (char) (C0421.m1523046D046D046D046D() ^ (-2116079657)), (char) (C0418.m1516046D046D046D() ^ 1672317468), (char) (C0418.m1516046D046D046D() ^ 1672317493)), new Class[0]).invoke(null, new Object[0])).intValue();
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                } catch (Exception e4) {
                    throw e4;
                }
            }
            Cipher cipher = Cipher.getInstance(C0441.m1559040F040F040F("\u0004WsrG\u001b<@(\u0004}k\u00189>\u001cxo=2", cM1522046D046D, (char) (C0420.m1522046D046D() ^ 831682824)));
            cipher.init(2, secretKeySpec, ivParameterSpec);
            return new C0044(inputStream, cipher);
        } catch (Exception e5) {
            throw new IOException(e5.getMessage());
        }
    }

    /* JADX INFO: renamed from: т0442т0442044204420442, reason: contains not printable characters */
    public static int m12004420442044204420442() {
        return 2;
    }

    /* JADX INFO: renamed from: ттт0442044204420442, reason: contains not printable characters */
    public static int m1210442044204420442() {
        return 35;
    }

    /* JADX INFO: renamed from: цц04460446044604460446, reason: contains not printable characters */
    public static byte[] m12204460446044604460446(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr3);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C0441.m1559040F040F040F(">CR", (char) (C0420.m1522046D046D() ^ 831682942), (char) (C0419.m1520046D046D046D() ^ 402053586)));
        int iM1520046D046D046D = C0419.m1520046D046D046D();
        int i = f84044204420442;
        if ((i * (f830442044204420442 + i)) % f8104420442044204420442 != 0) {
            try {
                f84044204420442 = ((Integer) Class.forName(C0441.m1557040F040F040F040F("ϻׂ\u05ec֛ڮԣՠ̱Ң\u008eɧ̋ϑУŊ\bˣܠݗŎ\u07b8πɹ", (char) (C0418.m1516046D046D046D() ^ 1672317450), (char) (C0420.m1522046D046D() ^ 831683025), (char) (C0420.m1522046D046D() ^ 831682819))).getMethod(C0441.m1557040F040F040F040F("̬̫̪\u0015\u0018\u0017\u0014\u0011\u0014\u0013\u0010\r\u0010\u000f\f\t\f\u000b\b", (char) (C0419.m1520046D046D046D() ^ 402053483), (char) (C0421.m1523046D046D046D046D() ^ (-2116079805)), (char) (C0418.m1516046D046D046D() ^ 1672317494)), new Class[0]).invoke(null, new Object[0])).intValue();
                f820442044204420442 = 71;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        Cipher cipher = Cipher.getInstance(C0441.m1559040F040F040F("\u001dF\t\n(\u0005_\u0015\u0012\u001e\u0016Bs\u001b2Ty\u0017Ud", (char) (iM1520046D046D046D ^ 402053450), (char) (C0419.m1520046D046D046D() ^ 402053587)));
        cipher.init(2, secretKeySpec, ivParameterSpec);
        int i2 = f84044204420442;
        try {
            try {
                if (((f830442044204420442 + i2) * i2) % ((Integer) Class.forName(C0441.m1559040F040F040F("ɋɂȾȽɋɄɅɂɅɚȷɑȵȹȸ*ȪȩȨȼȻȥȤ", (char) (C0419.m1520046D046D046D() ^ 402053474), (char) (C0418.m1516046D046D046D() ^ 1672317495))).getMethod(C0441.m1559040F040F040F("ӳchihӸhmnmlqrqpuvutyzy", (char) (C0419.m1520046D046D046D() ^ 402053482), (char) (C0418.m1516046D046D046D() ^ 1672317494)), new Class[0]).invoke(null, new Object[0])).intValue() != f820442044204420442) {
                    int i3 = f84044204420442;
                    if ((i3 * (f830442044204420442 + i3)) % f8104420442044204420442 != 0) {
                        f84044204420442 = 98;
                        try {
                            f820442044204420442 = ((Integer) Class.forName(C0441.m1559040F040F040F("ĻĲĮĭĻĴĵĲĵŊħŁĥĩĨ\u0018ĚęĘĬīĕĔ", (char) (C0419.m1520046D046D046D() ^ 402053389), (char) (C0420.m1522046D046D() ^ 831682820))).getMethod(C0441.m1559040F040F040F("мло+212/&%&#*)*'\u001e\u001d\u001e", (char) (C0421.m1523046D046D046D046D() ^ (-2116079837)), (char) (C0419.m1520046D046D046D() ^ 402053595)), new Class[0]).invoke(null, new Object[0])).intValue();
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    }
                    try {
                        f84044204420442 = ((Integer) Class.forName(C0441.m1559040F040F040F("ϻϴϲϳЃϾЁЀЅМϻЗϽЃЄ{ϺϻϼВГϿЀ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079845)), (char) (C0418.m1516046D046D046D() ^ 1672317494))).getMethod(C0441.m1559040F040F040F("ӪӫӬ\\aba`efedijihmnm", (char) (C0418.m1516046D046D046D() ^ 1672317596), (char) (C0418.m1516046D046D046D() ^ 1672317494)), new Class[0]).invoke(null, new Object[0])).intValue();
                        try {
                            f820442044204420442 = ((Integer) Class.forName(C0441.m1557040F040F040F040F("ЇԍӖΠǍߞǕے܆Ⱥȸ˟јρ\u0099.߈ɰ˒ڂڊÍȅ", (char) (C0420.m1522046D046D() ^ 831682890), (char) (C0421.m1523046D046D046D046D() ^ (-2116079869)), (char) (C0420.m1522046D046D() ^ 831682819))).getMethod(C0441.m1559040F040F040F("̴̳̲\u001d \u001f\u001c\u0019\u001c\u001b\u0018\u0015\u0018\u0017\u0014\u0011\u0014\u0013\u0010", (char) (C0419.m1520046D046D046D() ^ 402053505), (char) (C0418.m1516046D046D046D() ^ 1672317488)), new Class[0]).invoke(null, new Object[0])).intValue();
                        } catch (InvocationTargetException e4) {
                            throw e4.getCause();
                        }
                    } catch (InvocationTargetException e5) {
                        throw e5.getCause();
                    }
                }
                return cipher.doFinal(bArr);
            } catch (InvocationTargetException e6) {
                throw e6.getCause();
            }
        } catch (Exception e7) {
            throw e7;
        }
    }
}
