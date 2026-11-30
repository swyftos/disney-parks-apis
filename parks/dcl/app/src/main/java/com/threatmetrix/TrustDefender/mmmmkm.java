package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.security.KeyChain;
import android.security.keystore.KeyGenParameterSpec;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.util.Calendar;
import javax.security.auth.x500.X500Principal;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class mmmmkm {

    /* JADX INFO: renamed from: b04480448шшшш, reason: contains not printable characters */
    public static int f2338b04480448 = 0;

    /* JADX INFO: renamed from: b0448ш0448шшш, reason: contains not printable characters */
    public static int f2339b04480448 = 2;

    /* JADX INFO: renamed from: b0448шшшшш, reason: contains not printable characters */
    private static final String f2340b0448;

    /* JADX INFO: renamed from: bш0448шшшш, reason: contains not printable characters */
    public static int f2341b0448 = 67;

    /* JADX INFO: renamed from: bшш0448шшш, reason: contains not printable characters */
    public static int f2342b0448 = 1;

    static {
        int i = f2341b0448;
        if ((i * (m6874b042F042F042F042F042F() + i)) % f2339b04480448 != 0) {
            f2341b0448 = 92;
            f2338b04480448 = m6876b042F042F();
        }
        f2340b0448 = kkmkkk.m6355b041D041D041D(mkkmmm.class);
    }

    /* JADX INFO: renamed from: b042F042F042F042FЯ042FЯ, reason: contains not printable characters */
    public static int m6874b042F042F042F042F042F() {
        return 1;
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: b042FЯЯЯ042F042FЯ, reason: contains not printable characters */
    public static KeyPair m6875b042F042F042F(String str, String str2, String str3, String str4, BigInteger bigInteger, Calendar calendar, Calendar calendar2, boolean z, boolean z2, byte[] bArr) throws Exception {
        boolean zM7015b044E044E044E = xxxxkk.kxxkxk.m7015b044E044E044E();
        int i = f2341b0448;
        if (((f2342b0448 + i) * i) % f2339b04480448 != f2338b04480448) {
            f2341b0448 = m6876b042F042F();
            f2338b04480448 = 42;
        }
        Class cls = Character.TYPE;
        try {
            if (!zM7015b044E044E044E) {
                try {
                    kkmkkk.mkmkkk.d(f2340b0448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("TԾԿ%*+<ՄՅ+01BՊ", 'P', (char) 4), String.class, cls, cls, cls).invoke(null, "\u001d<J\u0004R~GFPHVFZL\bTOd_\u0019\u000eaUbg\\fZZ\u0017[e[nobq\u001fasg#rtz'i\u007fktxnp{u?", 'y', (char) 159, (char) 0));
                    return null;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            if (!KeyChain.isKeyAlgorithmSupported(str)) {
                return null;
            }
            try {
                try {
                    try {
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str, str2);
                        try {
                            try {
                                KeyGenParameterSpec.Builder certificateSerialNumber = new KeyGenParameterSpec.Builder(str3, 4).setDigests((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("#ЏАsxy\u000bЕЖy~\u007f\u0011Л", Matrix.MATRIX_TYPE_RANDOM_LT, (char) 139, (char) 0), String.class, cls, cls, cls).invoke(null, "\u0014\n\u0004pvz|", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_LT), (char) 139, (char) 0)).setCertificateSerialNumber(bigInteger);
                                StringBuilder sb = new StringBuilder();
                                try {
                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("_ό/45Fϑϒϓ6;<MϘ", '6', (char) 184, (char) 0), String.class, cls, cls).invoke(null, "JTB", Character.valueOf(Typography.section), (char) 3));
                                    sb.append(str4);
                                    KeyGenParameterSpec.Builder certificateNotAfter = certificateSerialNumber.setCertificateSubject(new X500Principal(sb.toString())).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime());
                                    if (xxxxkk.xkkkxk.kxkkxk.f2578b04180418041804180418 >= 24) {
                                        kkkkmm.m6272b042F042F042F042F(certificateNotAfter, bArr);
                                    }
                                    try {
                                        if (((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("iɗ587Fɒɑɐ.10?ɋ", Typography.section, (char) 3), String.class, cls, cls).invoke(null, "DF5", 'P', (char) 4)).equals(str)) {
                                            int i2 = f2341b0448;
                                            if (((f2342b0448 + i2) * i2) % f2339b04480448 != f2338b04480448) {
                                                f2341b0448 = 15;
                                                f2338b04480448 = m6876b042F042F();
                                            }
                                            try {
                                                certificateNotAfter.setSignaturePaddings((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("<Ш\f\u0011\u0012#ЭЮЯ\u0013\u0018\u0019*д", 'y', (char) 159, (char) 0), String.class, cls, cls).invoke(null, "\n\u0006~\u0010n", Character.valueOf(AbstractJsonLexerKt.STRING_ESC), (char) 1));
                                            } catch (InvocationTargetException e2) {
                                                throw e2.getCause();
                                            }
                                        }
                                        if (z) {
                                            certificateNotAfter.setUserAuthenticationRequired(true);
                                            certificateNotAfter.setUserAuthenticationValidityDurationSeconds(60);
                                        }
                                        keyPairGenerator.initialize(certificateNotAfter.build());
                                        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
                                        if (keyPairGenerateKeyPair == null || !z2 || mkkmmm.m6726b042F042F042F042F042F(keyPairGenerateKeyPair.getPrivate(), str2)) {
                                            return keyPairGenerateKeyPair;
                                        }
                                        return null;
                                    } catch (InvocationTargetException e3) {
                                        throw e3.getCause();
                                    }
                                } catch (InvocationTargetException e4) {
                                    throw e4.getCause();
                                }
                            } catch (InvalidAlgorithmParameterException e5) {
                                e = e5;
                                try {
                                    kkmkkk.i(f2340b0448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437(">ШЧ\t\f\u000b\u001aТС\u0003\u0006\u0005\u0014М", (char) 18, (char) 5), String.class, cls, cls, cls).invoke(null, "@_m'u\"fvjg{m)Up\u0006]ox\u00031\u000e\u0011", '6', (char) 184, (char) 0), e.toString());
                                    return null;
                                } catch (InvocationTargetException e6) {
                                    throw e6.getCause();
                                }
                            }
                        } catch (InvocationTargetException e7) {
                            throw e7.getCause();
                        }
                    } catch (Exception e8) {
                        throw e8;
                    }
                } catch (InvalidAlgorithmParameterException e9) {
                    e = e9;
                }
            } catch (NoSuchAlgorithmException e10) {
                try {
                    kkmkkk.mkmkkk.i(f2340b0448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("bՌ278IՑՒՓ9>?P\u0558", (char) 127, (char) 1), String.class, cls, cls).invoke(null, "Cbp*x%iymj~p,Xs\t`r{\u00064\u0011\u0014", (char) 127, (char) 1), e10.toString());
                    return null;
                } catch (InvocationTargetException e11) {
                    throw e11.getCause();
                }
            } catch (NoSuchProviderException e12) {
                try {
                    kkmkkk.i(f2340b0448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u001cԆkpq\u0003ԋԌԍrwx\nԒ", AbstractJsonLexerKt.STRING_ESC, (char) 1), String.class, cls, cls).invoke(null, "\u001f<H\u007fLv9G94F6o\u001a3F\u001c,3;gBC", (char) 18, (char) 5), e12.toString());
                    return null;
                } catch (InvocationTargetException e13) {
                    throw e13.getCause();
                }
            } catch (Throwable th) {
                try {
                    kkmkkk.e(f2340b0448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0002ϬMPO^ϧϦϥFIHWϠ", SafeJsonPrimitive.NULL_CHAR, (char) 3), String.class, cls, cls).invoke(null, "b\u007f\fC\u0010:|\u000b|w\ny3]v\n_ov~+\u0006\u0007", Character.valueOf(SafeJsonPrimitive.NULL_CHAR), (char) 3), th.toString());
                    return null;
                } catch (InvocationTargetException e14) {
                    throw e14.getCause();
                }
            }
        } catch (Exception e15) {
            throw e15;
        }
    }

    /* JADX INFO: renamed from: bЯЯЯЯ042F042FЯ, reason: contains not printable characters */
    public static int m6876b042F042F() {
        return 97;
    }
}
