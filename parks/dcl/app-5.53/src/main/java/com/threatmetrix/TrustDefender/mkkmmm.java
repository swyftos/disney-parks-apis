package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.security.KeyChain;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.spec.InvalidKeySpecException;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class mkkmmm {

    /* JADX INFO: renamed from: b044804480448ш04480448, reason: contains not printable characters */
    public static int f2119b04480448044804480448 = 1;

    /* JADX INFO: renamed from: b0448ш0448ш04480448, reason: contains not printable characters */
    public static int f2120b0448044804480448 = 50;

    /* JADX INFO: renamed from: bш04480448ш04480448, reason: contains not printable characters */
    public static int f2121b0448044804480448 = 0;

    /* JADX INFO: renamed from: bшш0448ш04480448, reason: contains not printable characters */
    private static final String f2122b044804480448;

    /* JADX INFO: renamed from: bшшш044804480448, reason: contains not printable characters */
    public static int f2123b044804480448 = 2;

    static {
        String strM1514b041D041D041D = kkmkkk.m1514b041D041D041D(mkkmmm.class);
        int i = f2120b0448044804480448;
        if ((i * (f2119b04480448044804480448 + i)) % f2123b044804480448 != 0) {
            f2120b0448044804480448 = m1886b042F042F042F042F();
            f2121b0448044804480448 = 25;
        }
        f2122b044804480448 = strM1514b041D041D041D;
        int i2 = f2120b0448044804480448;
        if ((i2 * (f2119b04480448044804480448 + i2)) % f2123b044804480448 != 0) {
            f2120b0448044804480448 = 68;
            f2121b0448044804480448 = 32;
        }
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: b042FЯ042F042F042FЯ042F, reason: contains not printable characters */
    public static KeyPair m1884b042F042F042F042F042F(String str, String str2, String str3) throws Exception {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        boolean zM2174b044E044E044E = xxxxkk.kxxkxk.m2174b044E044E044E();
        Class cls = Character.TYPE;
        if (!zM2174b044E044E044E) {
            try {
                kkmkkk.mkmkkk.d(f2122b044804480448, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("BȰ\u000e\u0011\u0010\u001fȫȪȩ\u0007\n\t\u0018Ȥ", (char) 180, (char) 3), String.class, cls, cls).invoke(null, "\u00174@wDn52:0<*<,e0)<5l_1#.1$,\u001e\u001cV\u0019!\u0015&%\u0016#N\u000f\u001f\u0011J\u0018\u0018\u001cF\u0007\u001b\u0005\f\u000e\u0002\u0002\u000b\u0003J", '9', (char) 3));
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
                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str, str2);
                c5 = '@';
                try {
                    c4 = 5;
                    c = 1;
                    c2 = 210;
                    c3 = 'Q';
                    try {
                        try {
                            KeyGenParameterSpec.Builder digests = new KeyGenParameterSpec.Builder(str3, 5).setDigests((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("1НО\u0002\u0007\b\u0019УФ\b\r\u000e\u001fЩ", 'o', (char) 160, (char) 0), String.class, cls, cls, cls).invoke(null, "UIA,022", 'Q', (char) 210, (char) 1));
                            try {
                                if (((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Aά\r\u0010\u000f\u001eΧΦΥ\u0006\t\b\u0017Π", (char) 160, (char) 2), String.class, cls, cls).invoke(null, "11\u001e", (char) 160, (char) 2)).equals(str)) {
                                    try {
                                        digests = digests.setSignaturePaddings((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("6Ρ\u0002\u0005\u0004\u0013ΜΛΚz}|\fΕ", '9', (char) 3), String.class, cls, cls).invoke(null, "\u000f\t\u007f\u000fk", '@', (char) 3));
                                    } catch (InvocationTargetException e2) {
                                        throw e2.getCause();
                                    }
                                }
                                keyPairGenerator.initialize(digests.build());
                                return keyPairGenerator.generateKeyPair();
                            } catch (InvocationTargetException e3) {
                                throw e3.getCause();
                            }
                        } catch (InvocationTargetException e4) {
                            throw e4.getCause();
                        }
                    } catch (InvalidAlgorithmParameterException e5) {
                        e = e5;
                        try {
                            kkmkkk.i(f2122b044804480448, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0018ЂcfetϽϼϻ\\_^m϶", '%', c4), String.class, cls, cls).invoke(null, "~\u001c(_,V\u0019'\u0019\u0014&\u0016Oy\u0013&{\f\u0013\u001bG\"#", (char) 195, (char) 2), e.toString());
                            return null;
                        } catch (InvocationTargetException e6) {
                            throw e6.getCause();
                        }
                    } catch (NoSuchProviderException e7) {
                        e = e7;
                        String str4 = f2122b044804480448;
                        int i = f2120b0448044804480448;
                        if (((f2119b04480448044804480448 + i) * i) % f2123b044804480448 != f2121b0448044804480448) {
                            f2120b0448044804480448 = 57;
                            f2121b0448044804480448 = m1886b042F042F042F042F();
                        }
                        try {
                            kkmkkk.i(str4, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u001eΉilkz΄\u0383\u0382bedsͽ", (char) 195, (char) 2), String.class, cls, cls).invoke(null, "x\u0016\"Y&P\u0013!\u0013\u000e \u0010Is\r u\u0006\r\u0015A\u001c\u001d", '%', Character.valueOf(c4)), e.toString());
                            int i2 = f2120b0448044804480448;
                            if (((f2119b04480448044804480448 + i2) * i2) % f2123b044804480448 != f2121b0448044804480448) {
                                f2120b0448044804480448 = 41;
                                f2121b0448044804480448 = 61;
                            }
                            return null;
                        } catch (InvocationTargetException e8) {
                            throw e8.getCause();
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            kkmkkk.e(f2122b044804480448, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("dӍ032AӈӇӆ),+:Ӂ", c3, c2, c), String.class, cls, cls).invoke(null, "q\u000f\u001bR\u001fI\f\u001a\f\u0007\u0019\tBl\u0006\u0019n~\u0006\u000e:A\u000b\r\u0005\n}\u0001w1u\bqr|\u007fsxv0&\u0001\u0002", (char) 208, (char) 2), th.toString());
                            return null;
                        } catch (InvocationTargetException e9) {
                            throw e9.getCause();
                        }
                    }
                } catch (NoSuchAlgorithmException e10) {
                    e = e10;
                    try {
                        kkmkkk.mkmkkk.i(f2122b044804480448, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("!Όlon}·Ά΅ehgv\u0380", c5, (char) 3), String.class, cls, cls).invoke(null, "n\u000e\u001cU$P\u0015%\u0019\u0016*\u001cW\u0004\u001f4\f\u001e'1_<?", 'c', (char) 4), e.toString());
                        return null;
                    } catch (InvocationTargetException e11) {
                        throw e11.getCause();
                    }
                }
            } catch (NoSuchAlgorithmException e12) {
                e = e12;
                c5 = '@';
            }
        } catch (InvalidAlgorithmParameterException e13) {
            e = e13;
            c4 = 5;
        } catch (NoSuchProviderException e14) {
            e = e14;
            c4 = 5;
        } catch (Throwable th2) {
            th = th2;
            c = 1;
            c2 = 210;
            c3 = 'Q';
        }
    }

    @TargetApi(23)
    /* JADX INFO: renamed from: bЯ042F042F042F042FЯ042F, reason: contains not printable characters */
    public static boolean m1885b042F042F042F042F042F(PrivateKey privateKey, String str) throws Exception {
        char c;
        boolean zM2174b044E044E044E = xxxxkk.kxxkxk.m2174b044E044E044E();
        Class cls = Character.TYPE;
        if (!zM2174b044E044E044E) {
            try {
                kkmkkk.mkmkkk.d(f2122b044804480448, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u000eշ]bctռսվdij{փ", 'c', (char) 4), String.class, cls, cls).invoke(null, "e\u0005\u0013L\u001bG\f\u0012\u0010\u000f\u0018M\u001a\u0015*Q'-%\u001bbW+\u001f,1&0$$`%/%89,;h+=1l<>Dp3I5>B8:E?\t", (char) 223, (char) 4));
                return false;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        if (privateKey != null && xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418 >= 23) {
            try {
                try {
                    try {
                        String algorithm = privateKey.getAlgorithm();
                        int i = f2120b0448044804480448;
                        c = 2;
                        if (((i + f2119b04480448044804480448) * i) % f2123b044804480448 != f2121b0448044804480448) {
                            f2120b0448044804480448 = m1886b042F042F042F042F();
                            f2121b0448044804480448 = 6;
                        }
                        try {
                            KeyInfo keyInfo = (KeyInfo) KeyFactory.getInstance(algorithm, str).getKeySpec(privateKey, KeyInfo.class);
                            String str2 = f2122b044804480448;
                            StringBuilder sb = new StringBuilder();
                            try {
                                try {
                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("`Պ056GՏՐՑ7<=NՖ", '~', (char) 1), String.class, cls, cls).invoke(null, "\u0011)9*<%5'`\" !(!\u001fY", (char) 230, (char) 3));
                                    sb.append(keyInfo.isInsideSecureHardware());
                                    kkmkkk.mkmkkk.d(str2, sb.toString());
                                    return keyInfo.isInsideSecureHardware();
                                } catch (NoSuchProviderException e2) {
                                    e = e2;
                                    try {
                                        kkmkkk.i(f2122b044804480448, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u007fӪOTUfӯӰӱV[\\mӶ", '4', (char) 4), String.class, cls, cls).invoke(null, "A`n(v#gwkh|n*Vq\u0007^py\u00042\u000f\u0012", '~', (char) 1), e.toString());
                                        return false;
                                    } catch (InvocationTargetException e3) {
                                        throw e3.getCause();
                                    }
                                }
                            } catch (InvocationTargetException e4) {
                                throw e4.getCause();
                            }
                        } catch (NoSuchAlgorithmException e5) {
                            e = e5;
                            try {
                                kkmkkk.mkmkkk.i(f2122b044804480448, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0011ͼ\\_^mͷͶ͵UXWfͰ", (char) 208, c), String.class, cls, cls).invoke(null, "`\u007f\u000eG\u0016B\u0010\u0014\u0007\u000bG\u001d\u0012\u0010Kw\u0013(\u0003%!%\u0019T14", '4', (char) 4), e.toString());
                                return false;
                            } catch (InvocationTargetException e6) {
                                throw e6.getCause();
                            }
                        } catch (InvalidKeySpecException e7) {
                            e = e7;
                            String str3 = f2122b044804480448;
                            try {
                                String str4 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("+ƚƙuxw\u0007ƔƓorq\u0001Ǝ", (char) 230, (char) 3), String.class, cls, cls, cls).invoke(null, "Xu\u00029\u00060r\u0001rm\u007fo)Sl\u007fUelt!{|", (char) 29, (char) 204, Character.valueOf(c));
                                int i2 = f2120b0448044804480448;
                                if (((f2119b04480448044804480448 + i2) * i2) % f2123b044804480448 != f2121b0448044804480448) {
                                    f2120b0448044804480448 = 86;
                                    f2121b0448044804480448 = m1886b042F042F042F042F();
                                }
                                kkmkkk.i(str3, str4, e.toString());
                                return false;
                            } catch (InvocationTargetException e8) {
                                throw e8.getCause();
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            kkmkkk.e(f2122b044804480448, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0005۫TYZk۰۱۲[`ar۷", (char) 223, (char) 4), String.class, cls, cls).invoke(null, "b\u007f\fC\u0010:|\u000b|w\ny3]v\n_ov~+2{}uznqh\"fxbcmpdig!\u0017qr", Character.valueOf(SafeJsonPrimitive.NULL_CHAR), (char) 3), th.toString());
                            return false;
                        } catch (InvocationTargetException e9) {
                            throw e9.getCause();
                        }
                    }
                } catch (NoSuchProviderException e10) {
                    e = e10;
                }
            } catch (NoSuchAlgorithmException e11) {
                e = e11;
                c = 2;
            } catch (InvalidKeySpecException e12) {
                e = e12;
                c = 2;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: bЯЯ042F042F042FЯ042F, reason: contains not printable characters */
    public static int m1886b042F042F042F042F() {
        return 79;
    }
}
