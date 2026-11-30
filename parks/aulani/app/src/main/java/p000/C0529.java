package p000;

import android.content.ContentResolver;
import android.content.Context;
import com.android.tools.r8.GeneratedOutlineSupport;
import com.assaabloy.mobilekeys.api.internal.InternalErrorCode;
import com.assaabloy.mobilekeys.api.internal.util.ApiException;
import com.assaabloy.mobilekeys.common.tools.HexUtils;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.Arrays;
import org.bouncycastle.crypto.digests.MD5Digest;

/* JADX INFO: renamed from: νεββρλνλοϕγώγθθ.όϕόϕόϕό, reason: contains not printable characters */
/* JADX INFO: loaded from: aulani-dex\classes8.dex */
public class C0529 extends AbstractC0494 {

    /* JADX INFO: renamed from: Ї04070407ЇЇЇЇ, reason: contains not printable characters */
    public static int f247704070407 = 78;

    /* JADX INFO: renamed from: Ї0407Ї0407ЇЇЇ, reason: contains not printable characters */
    public static int f247804070407 = 1;

    /* JADX INFO: renamed from: ЇЇ04070407ЇЇЇ, reason: contains not printable characters */
    public static int f247904070407 = 2;

    /* JADX INFO: renamed from: ЇЇЇ0407ЇЇЇ, reason: contains not printable characters */
    public static int f24800407;

    /* JADX INFO: renamed from: ю044Eю044Eююю, reason: contains not printable characters */
    private static final String f2481044E044E;

    /* JADX INFO: renamed from: юю044E044Eююю, reason: contains not printable characters */
    private final Context f2482044E044E;

    static {
        char cM1520046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053621);
        char cM1523046D046D046D046D = (char) (C0421.m1523046D046D046D046D() ^ (-2116079859));
        if (((f247704070407 + m205604070407()) * f247704070407) % f247904070407 != f24800407) {
            f247704070407 = m2055040704070407();
            f24800407 = m2055040704070407();
            int i = f247704070407;
            if ((i * (f247804070407 + i)) % m20540407040704070407() != 0) {
                f247704070407 = 94;
                f24800407 = m2055040704070407();
            }
        }
        f2481044E044E = C0441.m1557040F040F040F040F("&|\u0001\u0016f{DTN^\u0016", cM1520046D046D046D, cM1523046D046D046D046D, (char) (C0421.m1523046D046D046D046D() ^ (-2116079834)));
    }

    public C0529(Context context) {
        this.f2482044E044E = context;
    }

    /* JADX INFO: renamed from: Ї0407040704070407ЇЇ, reason: contains not printable characters */
    public static int m20540407040704070407() {
        return 2;
    }

    /* JADX INFO: renamed from: Ї040704070407ЇЇЇ, reason: contains not printable characters */
    public static int m2055040704070407() {
        return 74;
    }

    /* JADX INFO: renamed from: ЇЇ0407Ї0407ЇЇ, reason: contains not printable characters */
    public static int m205604070407() {
        return 1;
    }

    /* JADX INFO: renamed from: ЇЇЇЇЇ0407Ї, reason: contains not printable characters */
    public static int m20570407() {
        return 0;
    }

    /* JADX INFO: renamed from: ѨѨѨ04680468ѨѨ, reason: contains not printable characters */
    private void m205804680468(byte[] bArr) {
        FileOutputStream fileOutputStream = null;
        try {
            try {
                Context context = this.f2482044E044E;
                String strM1559040F040F040F = C0441.m1559040F040F040F("%\u001f\u0011\u001f\u001a\u0012\u001a\u0012p\n!", (char) (C0420.m1522046D046D() ^ 831682898), (char) (C0419.m1520046D046D046D() ^ 402053595));
                int i = f247704070407;
                if (((f247804070407 + i) * i) % f247904070407 != f24800407) {
                    f247704070407 = m2055040704070407();
                    f24800407 = 18;
                }
                try {
                    FileOutputStream fileOutputStream2 = (FileOutputStream) Class.forName(C0441.m1559040F040F040F("hvm|zuq<r\u007f\u007f\u0007x\u0003\nDZ\b\b\u000f\u0001\u0015\u0012", (char) (C0421.m1523046D046D046D046D() ^ (-2116079709)), (char) (C0421.m1523046D046D046D046D() ^ (-2116079833)))).getMethod(C0441.m1557040F040F040F040F(";oWZ9<@)\n\u0011r2$E", (char) (C0419.m1520046D046D046D() ^ 402053520), (char) (C0418.m1516046D046D046D() ^ 1672317525), (char) (C0419.m1520046D046D046D() ^ 402053592)), Class.forName(C0441.m1559040F040F040F("ME[G\u0015TJXR\u001a@baY_Y", (char) (C0419.m1520046D046D046D() ^ 402053393), (char) (C0421.m1523046D046D046D046D() ^ (-2116079828)))), Integer.TYPE).invoke(context, strM1559040F040F040F, 0);
                    fileOutputStream2.write(bArr);
                    try {
                        fileOutputStream2.close();
                    } catch (IOException unused) {
                    }
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (IOException unused2) {
                throw new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED);
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    fileOutputStream.close();
                    int i2 = f247704070407;
                    if ((i2 * (f247804070407 + i2)) % f247904070407 != 0) {
                        f247704070407 = 60;
                        f24800407 = m2055040704070407();
                    }
                } catch (IOException unused3) {
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ѩ046804680468ѨѨѨ, reason: contains not printable characters */
    public String m2059046804680468() throws Exception {
        ContentResolver contentResolver = this.f2482044E044E.getContentResolver();
        char cM1520046D046D046D = (char) (C0419.m1520046D046D046D() ^ 402053440);
        int iM1520046D046D046D = C0419.m1520046D046D046D();
        int i = f247704070407;
        if ((i * (m205604070407() + i)) % f247904070407 != 0) {
            f247704070407 = 67;
            f24800407 = m2055040704070407();
        }
        try {
            String str = (String) Class.forName(C0441.m1559040F040F040F("(4)62+%m/0,2$\u001e\u001e*d\t\u001a('\u001b\u001f\u0017\"Q\u007f\u0011\u000e\u001f\u001b\r", (char) (C0419.m1520046D046D046D() ^ 402053449), (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)))).getMethod(C0441.m1559040F040F040F(".-9\u001976*06", (char) (C0420.m1522046D046D() ^ 831682886), (char) (C0419.m1520046D046D046D() ^ 402053594)), Class.forName(C0441.m1557040F040F040F040F("o}t\u0004\u0002|xCy\u0007\u0007\u000e\u007f\n\u0011Ka\u000f\u000f\u0016\b\u0012\u0019w\f\u001b\u0018\u0016!\u0011\u001f", (char) (C0418.m1516046D046D046D() ^ 1672317491), (char) (C0419.m1520046D046D046D() ^ 402053469), (char) (C0421.m1523046D046D046D046D() ^ (-2116079835)))), Class.forName(C0441.m1557040F040F040F040F("E8;\u0004\r\\\u0003yh_Ej\\\u0019\b%", (char) (C0420.m1522046D046D() ^ 831682906), (char) (C0420.m1522046D046D() ^ 831683009), (char) (C0419.m1520046D046D046D() ^ 402053592)))).invoke(null, contentResolver, C0441.m1557040F040F040F040F("o{p}yrlfoi", cM1520046D046D046D, (char) (iM1520046D046D046D ^ 402053490), (char) (C0419.m1520046D046D046D() ^ 402053594)));
            if (str.length() % 2 == 0) {
                return str;
            }
            char cM1516046D046D046D = (char) (C0418.m1516046D046D046D() ^ 1672317646);
            int iM1520046D046D046D2 = C0419.m1520046D046D046D();
            int i2 = f247704070407;
            if ((i2 * (f247804070407 + i2)) % f247904070407 != 0) {
                f247704070407 = m2055040704070407();
                f24800407 = m2055040704070407();
            }
            return GeneratedOutlineSupport.outline0(C0441.m1559040F040F040F("<", cM1516046D046D046D, (char) (iM1520046D046D046D2 ^ 402053599)), str);
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    @Override // p000.AbstractC0494
    /* JADX INFO: renamed from: Ѩ04680468Ѩ0468ѨѨ */
    public byte[] mo1903046804680468() throws Exception {
        try {
            Class.forName(C0441.m1557040F040F040F040F("̶̛̝̘̟̱̗̝̞̎̌̍̕̚̕\u0014̫̬̭̙̔̕̚", (char) (C0418.m1516046D046D046D() ^ 1672317496), (char) (C0421.m1523046D046D046D046D() ^ (-2116079727)), (char) (C0418.m1516046D046D046D() ^ 1672317488))).getMethod(C0441.m1557040F040F040F040F("ӟѕ\u0002z(\"\u001eVC=ɂƸ̦", (char) (C0419.m1520046D046D046D() ^ 402053377), (char) (C0419.m1520046D046D046D() ^ 402053457), (char) (C0418.m1516046D046D046D() ^ 1672317491)), new Class[0]).invoke(null, new Object[0]);
            MD5Digest mD5Digest = new MD5Digest();
            byte[] bArrM20620468 = m20620468();
            int i = f247704070407;
            if (((f247804070407 + i) * i) % f247904070407 != m20570407()) {
                f247704070407 = 92;
                int iM2055040704070407 = m2055040704070407();
                f24800407 = iM2055040704070407;
                int i2 = f247704070407;
                if (((f247804070407 + i2) * i2) % f247904070407 != iM2055040704070407) {
                    f247704070407 = 73;
                    f24800407 = 36;
                }
            }
            mD5Digest.update(bArrM20620468, 0, 16);
            mD5Digest.update(m206104680468(), 0, 16);
            mD5Digest.update(mo191204680468(), 0, 16);
            byte[] bArr = new byte[16];
            mD5Digest.doFinal(bArr, 0);
            return bArr;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    @Override // p000.AbstractC0494
    /* JADX INFO: renamed from: Ѩ0468Ѩ0468ѨѨѨ */
    public void mo190404680468() throws Exception {
        Context context = this.f2482044E044E;
        char cM1522046D046D = (char) (C0420.m1522046D046D() ^ 831682926);
        int iM1520046D046D046D = C0419.m1520046D046D046D();
        int i = f247704070407;
        int i2 = f247804070407;
        int i3 = i * (i + i2);
        int i4 = f247904070407;
        if (i3 % i4 != 0) {
            f247704070407 = 26;
            f24800407 = 7;
        }
        char c = (char) (iM1520046D046D046D ^ 402053595);
        int i5 = f247704070407;
        if (((i2 + i5) * i5) % i4 != f24800407) {
            f247704070407 = 78;
            f24800407 = 65;
        }
        try {
            ((Boolean) Class.forName(C0441.m1559040F040F040F("5C:IGB>\t?LLSEOV\u0011'TT[Ma^", (char) (C0420.m1522046D046D() ^ 831683048), (char) (C0420.m1522046D046D() ^ 831682822))).getMethod(C0441.m1557040F040F040F040F("\u001e\nB\\}\rCCGO", (char) (C0420.m1522046D046D() ^ 831682851), (char) (C0420.m1522046D046D() ^ 831683008), (char) (C0419.m1520046D046D046D() ^ 402053598)), Class.forName(C0441.m1557040F040F040F040F("\u0019\u0011'\u0013` \u0016$\u001ee\f.-%+%", (char) (C0418.m1516046D046D046D() ^ 1672317465), (char) (C0419.m1520046D046D046D() ^ 402053594), (char) (C0418.m1516046D046D046D() ^ 1672317492)))).invoke(context, C0441.m1559040F040F040F("\t\u0003t\u0003\u0006}\u0006}d}\u0015", cM1522046D046D, c))).booleanValue();
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x010f: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:37:0x010f */
    /* JADX INFO: renamed from: Ѩ0468ѨѨ0468ѨѨ */
    public byte[] mo191204680468() throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        FileInputStream fileInputStream3 = null;
        try {
            try {
                try {
                    Context context = this.f2482044E044E;
                    int i = f247704070407;
                    if (((f247804070407 + i) * i) % f247904070407 != f24800407) {
                        f247704070407 = m2055040704070407();
                        f24800407 = m2055040704070407();
                    }
                    try {
                        fileInputStream2 = (FileInputStream) Class.forName(C0441.m1559040F040F040F("K&_ONm\u000f\nrlCq2/3\u0014n\u000fWW\fx\u001d", (char) (C0421.m1523046D046D046D046D() ^ (-2116079826)), (char) (C0420.m1522046D046D() ^ 831682824))).getMethod(C0441.m1557040F040F040F040F("''\u001b#y\u001c\u001e\u0016x\u001d\u001e\" ", (char) (C0421.m1523046D046D046D046D() ^ (-2116079839)), (char) (C0420.m1522046D046D() ^ 831682875), (char) (C0418.m1516046D046D046D() ^ 1672317493)), Class.forName(C0441.m1557040F040F040F040F("\u001dy.UnX4p\u000ef9/PN8(", (char) (C0418.m1516046D046D046D() ^ 1672317446), (char) (C0421.m1523046D046D046D046D() ^ (-2116079817)), (char) (C0418.m1516046D046D046D() ^ 1672317495)))).invoke(context, C0441.m1557040F040F040F040F("Zk0\u0015+yTc\u001d\r7", (char) (C0419.m1520046D046D046D() ^ 402053434), (char) (C0419.m1520046D046D046D() ^ 402053581), (char) (C0419.m1520046D046D046D() ^ 402053596)));
                        try {
                            byte[] bArr = new byte[16];
                            if (fileInputStream2.read(bArr) != 16) {
                                throw new IOException(C0441.m1559040F040F040F("Gclpjj'|x*}qnr/\b\u0004s\u0004\u0005~\u0005~8\u0005\u007f\u0015<\u0004\u0011\u0001\b\u000f\b\u0012\u0019E\r\u001a\u0018\u0017J\u0012\u0016\u001a\u0014", (char) (C0420.m1522046D046D() ^ 831682817), (char) (C0419.m1520046D046D046D() ^ 402053593)));
                            }
                            try {
                                fileInputStream2.close();
                            } catch (IOException unused) {
                            }
                            return bArr;
                        } catch (FileNotFoundException unused2) {
                            byte[] bArrM206004680468 = m206004680468();
                            m205804680468(bArrM206004680468);
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                    while (true) {
                                        try {
                                            int[] iArr = new int[-1];
                                        } catch (Exception unused3) {
                                            f247704070407 = m2055040704070407();
                                            try {
                                                throw null;
                                            } catch (Exception unused4) {
                                                f247704070407 = 78;
                                                return bArrM206004680468;
                                            }
                                        }
                                    }
                                } catch (IOException unused5) {
                                }
                            }
                            return bArrM206004680468;
                        } catch (IOException unused6) {
                            throw new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED);
                        }
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileInputStream3 != null) {
                        try {
                            fileInputStream3.close();
                        } catch (IOException unused7) {
                        }
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused8) {
                fileInputStream2 = null;
            } catch (IOException unused9) {
            }
        } catch (Throwable th2) {
            th = th2;
            fileInputStream3 = fileInputStream;
        }
    }

    /* JADX INFO: renamed from: ѨѨ04680468ѨѨѨ, reason: contains not printable characters */
    public byte[] m206004680468() {
        SecureRandom secureRandom = new SecureRandom();
        int i = f247704070407;
        int i2 = f247804070407;
        if (((i + i2) * i) % f247904070407 != 0) {
            f247704070407 = 63;
            f24800407 = 44;
        }
        if ((i * (i2 + i)) % m20540407040704070407() != 0) {
            f247704070407 = m2055040704070407();
            f24800407 = 77;
        }
        byte[] bArr = new byte[16];
        secureRandom.nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: com.assaabloy.mobilekeys.api.internal.util.ApiException */
    /* JADX INFO: renamed from: ѨѨ0468Ѩ0468ѨѨ, reason: contains not printable characters */
    public byte[] m206104680468() throws ApiException {
        try {
            Double d = (Double) Class.forName(C0441.m1559040F040F040F("RH\\F\u0012OCOW\u001d;N`S", (char) (C0420.m1522046D046D() ^ 831682919), (char) (C0420.m1522046D046D() ^ 831682817))).getDeclaredField(C0441.m1557040F040F040F040F("@:", (char) (C0419.m1520046D046D046D() ^ 402053433), (char) (C0419.m1520046D046D046D() ^ 402053417), (char) (C0418.m1516046D046D046D() ^ 1672317488))).get(null);
            int i = f247704070407;
            if ((i * (f247804070407 + i)) % f247904070407 != 0) {
                f247704070407 = 26;
                f24800407 = 29;
            }
            Double d2 = (Double) Class.forName(C0441.m1559040F040F040F("&\u001c0\u001ae#\u0017#\u001b`u %\u0011\u001a\u0012", (char) (C0420.m1522046D046D() ^ 831682884), (char) (C0421.m1523046D046D046D046D() ^ (-2116079838)))).getDeclaredField(C0441.m1559040F040F040F("K@X`XDPZK", (char) (C0418.m1516046D046D046D() ^ 1672317641), (char) (C0419.m1520046D046D046D() ^ 402053597))).get(null);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(d.doubleValue());
            double dDoubleValue = d2.doubleValue();
            int i2 = f247704070407;
            if (((f247804070407 + i2) * i2) % m20540407040704070407() != f24800407) {
                f247704070407 = 48;
                f24800407 = m2055040704070407();
            }
            double dLongBitsToDouble = Double.longBitsToDouble(jDoubleToRawLongBits ^ Double.doubleToRawLongBits(dDoubleValue));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(32);
            while (byteBufferAllocate.position() < 16) {
                byteBufferAllocate.putDouble(d.doubleValue()).putDouble(dLongBitsToDouble);
            }
            Class.forName(C0441.m1559040F040F040F("ME[G\u0015VRY\u0019.fbT2fXYYg", (char) (C0421.m1523046D046D046D046D() ^ (-2116079723)), (char) (C0419.m1520046D046D046D() ^ 402053597))).getMethod(C0441.m1559040F040F040F("W[NP^", (char) (C0420.m1522046D046D() ^ 831683046), (char) (C0419.m1520046D046D046D() ^ 402053593)), Class.forName(C0441.m1559040F040F040F("zp\u0005n:ysx6I\u007fyiRteeq", (char) (C0418.m1516046D046D046D() ^ 1672317457), (char) (C0419.m1520046D046D046D() ^ 402053599)))).invoke(byteBufferAllocate, Class.forName(C0441.m1557040F040F040F040F("\u0005|\u0013~L\u000e\n\u0011Pe\u001e\u001a\fv\u001b\u000e\u0010\u001e", (char) (831683046 ^ C0420.m1522046D046D()), (char) (C0419.m1520046D046D046D() ^ 402053526), (char) (1672317488 ^ C0418.m1516046D046D046D()))).getField(C0441.m1559040F040F040F("LJVWPJeLVMSLZ", (char) (C0420.m1522046D046D() ^ 831682943), (char) (C0418.m1516046D046D046D() ^ 1672317494))).get(null));
            return Arrays.copyOf(byteBufferAllocate.array(), 16);
        } catch (Exception unused) {
            throw new ApiException(InternalErrorCode.DATA_STORAGE_ENCRYPTION_FAILED);
        }
    }

    /* JADX INFO: renamed from: ѨѨѨѨ0468ѨѨ, reason: contains not printable characters */
    public byte[] m20620468() throws Exception {
        String strM2059046804680468 = m2059046804680468();
        int iM2055040704070407 = m2055040704070407();
        if ((iM2055040704070407 * (f247804070407 + iM2055040704070407)) % f247904070407 != 0) {
            f247704070407 = m2055040704070407();
            f24800407 = 65;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f247704070407 = 32;
                while (byteArrayOutputStream.size() < 16) {
                    byte[] bytes = HexUtils.toBytes(strM2059046804680468);
                    byteArrayOutputStream.write(bytes, 0, bytes.length);
                }
                return Arrays.copyOf(byteArrayOutputStream.toByteArray(), 16);
            }
        }
    }
}
