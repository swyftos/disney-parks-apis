package com.threatmetrix.TrustDefender;

import android.annotation.TargetApi;
import android.content.Context;
import android.security.KeyChain;
import android.security.KeyPairGeneratorSpec;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import javax.security.auth.x500.X500Principal;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class mkkkmm {

    /* JADX INFO: renamed from: b0448044804480448шш, reason: contains not printable characters */
    public static int f2104b0448044804480448 = 1;

    /* JADX INFO: renamed from: b04480448ш0448шш, reason: contains not printable characters */
    private static final String f2105b044804480448;

    /* JADX INFO: renamed from: b0448ш04480448шш, reason: contains not printable characters */
    public static final String f2106b044804480448;

    /* JADX INFO: renamed from: b0448шшш0448ш, reason: contains not printable characters */
    public static int f2107b04480448 = 42;

    /* JADX INFO: renamed from: bш044804480448шш, reason: contains not printable characters */
    public static final String f2108b044804480448;

    /* JADX INFO: renamed from: bш0448ш0448шш, reason: contains not printable characters */
    private static final String f2109b04480448;

    /* JADX INFO: renamed from: bш0448шш0448ш, reason: contains not printable characters */
    public static int f2110b04480448 = 0;

    /* JADX INFO: renamed from: bшш04480448шш, reason: contains not printable characters */
    private static final String f2111b04480448;

    /* JADX INFO: renamed from: bшшшш0448ш, reason: contains not printable characters */
    public static int f2112b0448 = 2;

    public static class kkmkmm {

        /* JADX INFO: renamed from: b04480448ш04480448ш, reason: contains not printable characters */
        public final mkmkmm f2119b0448044804480448;

        /* JADX INFO: renamed from: bшш044804480448ш, reason: contains not printable characters */
        public final String f2120b044804480448;

        public kkmkmm(mkmkmm mkmkmmVar, String str) {
            this.f2119b0448044804480448 = mkmkmmVar;
            this.f2120b044804480448 = str;
        }
    }

    public private static class kmmkmm implements mmmkmm {

        /* JADX INFO: renamed from: b04480448шшш0448, reason: contains not printable characters */
        public static int f2121b044804480448 = 83;

        /* JADX INFO: renamed from: b0448ш0448шш0448, reason: contains not printable characters */
        public static int f2122b044804480448 = 1;

        /* JADX INFO: renamed from: bш04480448шш0448, reason: contains not printable characters */
        public static int f2123b044804480448 = 2;

        /* JADX INFO: renamed from: bшш0448шш0448, reason: contains not printable characters */
        public static int f2124b04480448;

        /* JADX INFO: renamed from: b0448шшшш0448, reason: contains not printable characters */
        public final BigInteger f2125b04480448;

        /* JADX INFO: renamed from: bш0448шшш0448, reason: contains not printable characters */
        public final byte[] f2126b04480448;

        /* JADX INFO: renamed from: bшшшшш0448, reason: contains not printable characters */
        public final PrivateKey f2127b0448;

        public kmmkmm(PrivateKey privateKey, BigInteger bigInteger, byte[] bArr) {
            this.f2127b0448 = privateKey;
            this.f2125b04480448 = bigInteger;
            this.f2126b04480448 = bArr;
        }

        /* JADX INFO: renamed from: bЯЯЯЯЯЯ042F, reason: contains not printable characters */
        public static int m6701b042F() {
            return 16;
        }

        @Override // com.threatmetrix.TrustDefender.mkkkmm.mmmkmm
        public byte[] getOid() {
            int i = f2121b044804480448;
            if (((f2122b044804480448 + i) * i) % f2123b044804480448 != f2124b04480448) {
                f2121b044804480448 = m6701b042F();
                int iM6701b042F = m6701b042F();
                f2124b04480448 = iM6701b042F;
                int i2 = f2121b044804480448;
                if (((f2122b044804480448 + i2) * i2) % f2123b044804480448 != iM6701b042F) {
                    f2121b044804480448 = m6701b042F();
                    f2124b04480448 = 33;
                }
            }
            return mkkkmm.m6692b042F042F(this.f2127b0448);
        }

        @Override // com.threatmetrix.TrustDefender.mkkkmm.mmmkmm
        public BigInteger getSerialNumber() {
            BigInteger bigInteger = this.f2125b04480448;
            int i = f2121b044804480448;
            int i2 = f2122b044804480448;
            int i3 = (i + i2) * i;
            if ((i * (i2 + i)) % f2123b044804480448 != 0) {
                f2121b044804480448 = m6701b042F();
                f2124b04480448 = m6701b042F();
            }
            if (i3 % f2123b044804480448 != f2124b04480448) {
                f2121b044804480448 = 94;
                f2124b04480448 = m6701b042F();
            }
            return bigInteger;
        }

        @Override // com.threatmetrix.TrustDefender.mkkkmm.mmmkmm
        public byte[] getSubject() {
            byte[] bArr = this.f2126b04480448;
            int i = f2121b044804480448;
            if (((f2122b044804480448 + i) * i) % f2123b044804480448 != f2124b04480448) {
                f2121b044804480448 = m6701b042F();
                f2124b04480448 = 48;
            }
            return bArr;
        }

        @Override // com.threatmetrix.TrustDefender.mkkkmm.mmmkmm
        public byte[] signData(byte[] bArr) {
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    if (((f2121b044804480448 + f2122b044804480448) * f2121b044804480448) % f2123b044804480448 != f2124b04480448) {
                        f2121b044804480448 = 42;
                        f2124b04480448 = m6701b042F();
                    }
                    return mkkkmm.m6687b042F042F(this.f2127b0448, bArr);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class mkmkmm {
        public static final mkmkmm CONTEXT_NOT_FOUND;
        public static final mkmkmm MISSING_FUNCTION;
        public static final mkmkmm MISSING_PARAMETER;
        public static final mkmkmm NOT_SUPPORTED;
        public static final mkmkmm REGISTERED;
        public static final mkmkmm REGISTRATION_CANCELLED;
        public static final mkmkmm REGISTRATION_FAILED;
        public static final mkmkmm STEPUP_CANCELLED;
        public static final mkmkmm STEPUP_COMPLETE;
        public static final mkmkmm STEPUP_FAILED;

        /* JADX INFO: renamed from: b04480448044804480448ш, reason: contains not printable characters */
        private static final /* synthetic */ mkmkmm[] f2128b04480448044804480448;

        /* JADX INFO: renamed from: b0448ш044804480448ш, reason: contains not printable characters */
        public final String f2129b0448044804480448;

        /* JADX INFO: renamed from: bш0448044804480448ш, reason: contains not printable characters */
        public final THMStatusCode f2130b0448044804480448;

        static {
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u000e۴۵^cduۺۻdij{܀", (char) 226, (char) 4);
            Class cls = Character.TYPE;
            try {
                try {
                    String str = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "hclk`d\\scScQ\\SaQ]", 'j', (char) 248, (char) 2);
                    try {
                        String str2 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("}˪ILKZ˥ˤˣBEDS˞", 'j', (char) 248, (char) 2), String.class, cls, cls).invoke(null, "snwvkog~n^n\\g^l\\h", 'Y', (char) 2);
                        THMStatusCode tHMStatusCode = THMStatusCode.THM_Internal_Error;
                        mkmkmm mkmkmmVar = new mkmkmm(str, 0, str2, tHMStatusCode);
                        MISSING_PARAMETER = mkmkmmVar;
                        try {
                            try {
                                mkmkmm mkmkmmVar2 = new mkmkmm((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0016Ԁejk|ԅԆԇlqr\u0004Ԍ", Typography.section, (char) 11, (char) 3), String.class, cls, cls).invoke(null, "\u001f!'3(+'((,/!!", (char) 207, (char) 0), 1, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Cʰʯ\u000e\u0011\u0010\u001fʪʩ\b\u000b\n\u0019ʤ", (char) 206, (char) 5), String.class, cls, cls, cls).invoke(null, "UUYcVWQPNPQA?", 'r', (char) 248, (char) 1), THMStatusCode.THM_StrongAuth_Unsupported);
                                NOT_SUPPORTED = mkmkmmVar2;
                                try {
                                    try {
                                        mkmkmm mkmkmmVar3 = new mkmkmm((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\tϳϲSVUdϭϬMPO^ϧ", 'Y', (char) 2), String.class, cls, cls, cls).invoke(null, "EBMNEKE^FVPFXNUU", (char) 216, (char) 30, (char) 3), 2, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0), String.class, cls, cls).invoke(null, "ZWbcZ`Zs[ke[mcjj", '\r', (char) 0), tHMStatusCode);
                                        MISSING_FUNCTION = mkmkmmVar3;
                                        try {
                                            try {
                                                String str3 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0005ѰѱUZ[lѶѷ[`arѼ", (char) 17, (char) 1), String.class, cls, cls, cls).invoke(null, "\u001e\u0012\u0015\u0018#%$\u0014(\u001e%%7\u001f\u001b$(\"\"", 'M', Character.valueOf(AbstractJsonLexerKt.END_OBJ), (char) 3);
                                                try {
                                                    String str4 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("/ЙИy|{\u000bГВsvu\u0005Ѝ", '\b', '+', (char) 2), String.class, cls, cls, cls).invoke(null, "6*-0;=<,@6==O73<@::", 'u', (char) 236, (char) 3);
                                                    THMStatusCode tHMStatusCode2 = THMStatusCode.THM_StrongAuth_Failed;
                                                    mkmkmm mkmkmmVar4 = new mkmkmm(str3, 3, str4, tHMStatusCode2);
                                                    REGISTRATION_FAILED = mkmkmmVar4;
                                                    try {
                                                        String str5 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("|զLQRcիլխSXYjղ", (char) 140, (char) 1), String.class, cls, cls).invoke(null, "^RUXcedTh^eew\\[i_bjkee", (char) 139, (char) 0);
                                                        try {
                                                            String str6 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Sξ\u001f\"!0ιθη\u0018\u001b\u001a)β", 'G', (char) 5), String.class, cls, cls).invoke(null, "l`cfqsrbvlss\u0006jiwmpxyss", (char) 140, (char) 1);
                                                            THMStatusCode tHMStatusCode3 = THMStatusCode.THM_StrongAuth_Cancelled;
                                                            mkmkmm mkmkmmVar5 = new mkmkmm(str5, 4, str6, tHMStatusCode3);
                                                            REGISTRATION_CANCELLED = mkmkmmVar5;
                                                            try {
                                                                try {
                                                                    mkmkmm mkmkmmVar6 = new mkmkmm((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("oћ?DEVѠѡѢFKL]ѧ", '\r', (char) 0), String.class, cls, cls).invoke(null, "4?=B2D?I77;E+380%", 'G', (char) 5), 5, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(".Ԙ}\u0003\u0004\u0015ԝԞԟ\u0005\n\u000b\u001cԤ", 'M', AbstractJsonLexerKt.END_OBJ, (char) 3), String.class, cls, cls).invoke(null, "+649);6@..2<\"*/'\u001c", (char) 139, (char) 5), tHMStatusCode2);
                                                                    CONTEXT_NOT_FOUND = mkmkmmVar6;
                                                                    try {
                                                                        try {
                                                                            mkmkmm mkmkmmVar7 = new mkmkmm((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("DҭҬ\u000f\u0012\u0011 ҧҦ\t\f\u000b\u001aҡ", Typography.less, (char) 157, (char) 1), String.class, cls, cls, cls).invoke(null, "\u0002\u0002q{\u007fy\bmgnphf", 'W', (char) 133, (char) 1), 6, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("_щ+.-<фут$'&5н", (char) 1, (char) 3), String.class, cls, cls).invoke(null, "uwiu{w\boktxrr", (char) 17, (char) 1), tHMStatusCode2);
                                                                            int iM6704b042F042F042F042F042F = m6704b042F042F042F042F042F();
                                                                            int iM6702b042F042F042F042F042F042F = (iM6704b042F042F042F042F042F * (m6702b042F042F042F042F042F042F() + iM6704b042F042F042F042F042F)) % m6703b042F042F042F042F042F();
                                                                            STEPUP_FAILED = mkmkmmVar7;
                                                                            try {
                                                                                try {
                                                                                    mkmkmm mkmkmmVar8 = new mkmkmm((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("J̶̵\u0015\u0018\u0017&̰̯\u000f\u0012\u0011 ̪", (char) 139, (char) 5), String.class, cls, cls, cls).invoke(null, "  \u0010\u001a\u001e\u0018&\t\u0006\u0012\u0006\u0007\r\f\u0004\u0002", '\b', '+', (char) 2), 7, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0011Ѻѹ[^]lѴѳUXWfѮ", 'W', (char) 133, (char) 1), String.class, cls, cls, cls).invoke(null, "\u0007\tz\u0007\r\t\u0019}|\u000b\u0001\u0004\f\r\u0007\u0007", Character.valueOf(Typography.section), (char) 11, (char) 3), tHMStatusCode3);
                                                                                    STEPUP_CANCELLED = mkmkmmVar8;
                                                                                    try {
                                                                                        String str7 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("F֯\u0016\u001b\u001c-ִֵֶ\u001d\"#4ֻ", 'u', (char) 236, (char) 3), String.class, cls, cls).invoke(null, "3%&'00 ,\u001e\u001c", (char) 206, (char) 5);
                                                                                        try {
                                                                                            String str8 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("nәӚ?DEVӟӠEJK\\ӥ", (char) 139, (char) 0), String.class, cls, cls, cls).invoke(null, "4&'(11!-\u001f\u001d", Character.valueOf(Typography.less), (char) 157, (char) 1);
                                                                                            THMStatusCode tHMStatusCode4 = THMStatusCode.THM_OK;
                                                                                            mkmkmm mkmkmmVar9 = new mkmkmm(str7, 8, str8, tHMStatusCode4);
                                                                                            REGISTERED = mkmkmmVar9;
                                                                                            try {
                                                                                                try {
                                                                                                    mkmkmm mkmkmmVar10 = new mkmkmm((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("iӒ587FӍӌӋ.10?ӆ", 'r', (char) 248, (char) 1), String.class, cls, cls).invoke(null, "PP@JNHV9DAC>6D4", (char) 1, (char) 3), 9, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("ZՄՅ+01BՊՋ167HՐ", (char) 216, (char) 30, (char) 3), String.class, cls, cls, cls).invoke(null, "66&04.<\u001f*')$\u001c*\u001a", '\r', (char) 16, (char) 2), tHMStatusCode4);
                                                                                                    STEPUP_COMPLETE = mkmkmmVar10;
                                                                                                    int iM6704b042F042F042F042F042F2 = ((m6704b042F042F042F042F042F() + m6702b042F042F042F042F042F042F()) * m6704b042F042F042F042F042F()) % m6703b042F042F042F042F042F();
                                                                                                    m6705b042F042F042F042F();
                                                                                                    f2128b04480448044804480448 = new mkmkmm[]{mkmkmmVar, mkmkmmVar2, mkmkmmVar3, mkmkmmVar4, mkmkmmVar5, mkmkmmVar6, mkmkmmVar7, mkmkmmVar8, mkmkmmVar9, mkmkmmVar10};
                                                                                                } catch (InvocationTargetException e) {
                                                                                                    throw e.getCause();
                                                                                                }
                                                                                            } catch (InvocationTargetException e2) {
                                                                                                throw e2.getCause();
                                                                                            }
                                                                                        } catch (InvocationTargetException e3) {
                                                                                            throw e3.getCause();
                                                                                        }
                                                                                    } catch (InvocationTargetException e4) {
                                                                                        throw e4.getCause();
                                                                                    }
                                                                                } catch (InvocationTargetException e5) {
                                                                                    throw e5.getCause();
                                                                                }
                                                                            } catch (InvocationTargetException e6) {
                                                                                throw e6.getCause();
                                                                            }
                                                                        } catch (InvocationTargetException e7) {
                                                                            throw e7.getCause();
                                                                        }
                                                                    } catch (InvocationTargetException e8) {
                                                                        throw e8.getCause();
                                                                    }
                                                                } catch (InvocationTargetException e9) {
                                                                    throw e9.getCause();
                                                                }
                                                            } catch (InvocationTargetException e10) {
                                                                throw e10.getCause();
                                                            }
                                                        } catch (InvocationTargetException e11) {
                                                            throw e11.getCause();
                                                        }
                                                    } catch (InvocationTargetException e12) {
                                                        throw e12.getCause();
                                                    }
                                                } catch (InvocationTargetException e13) {
                                                    throw e13.getCause();
                                                }
                                            } catch (Exception e14) {
                                                throw e14;
                                            }
                                        } catch (InvocationTargetException e15) {
                                            throw e15.getCause();
                                        }
                                    } catch (InvocationTargetException e16) {
                                        throw e16.getCause();
                                    }
                                } catch (InvocationTargetException e17) {
                                    throw e17.getCause();
                                }
                            } catch (InvocationTargetException e18) {
                                throw e18.getCause();
                            }
                        } catch (InvocationTargetException e19) {
                            throw e19.getCause();
                        }
                    } catch (InvocationTargetException e20) {
                        throw e20.getCause();
                    }
                } catch (InvocationTargetException e21) {
                    throw e21.getCause();
                }
            } catch (Exception e22) {
                throw e22;
            }
        }

        private mkmkmm(String str, int i, String str2, THMStatusCode tHMStatusCode) {
            super(str, i);
            this.f2129b0448044804480448 = str2;
            this.f2130b0448044804480448 = tHMStatusCode;
        }

        /* JADX INFO: renamed from: b042F042F042F042F042F042FЯ, reason: contains not printable characters */
        public static int m6702b042F042F042F042F042F042F() {
            return 1;
        }

        /* JADX INFO: renamed from: b042FЯ042F042F042F042FЯ, reason: contains not printable characters */
        public static int m6703b042F042F042F042F042F() {
            return 2;
        }

        /* JADX INFO: renamed from: bЯ042F042F042F042F042FЯ, reason: contains not printable characters */
        public static int m6704b042F042F042F042F042F() {
            return 71;
        }

        /* JADX INFO: renamed from: bЯЯ042F042F042F042FЯ, reason: contains not printable characters */
        public static int m6705b042F042F042F042F() {
            return 0;
        }

        public static mkmkmm valueOf(String str) {
            Enum enumValueOf = Enum.valueOf(mkmkmm.class, str);
            if (((m6704b042F042F042F042F042F() + m6702b042F042F042F042F042F042F()) * m6704b042F042F042F042F042F()) % m6703b042F042F042F042F042F() != m6705b042F042F042F042F()) {
                int iM6704b042F042F042F042F042F = m6704b042F042F042F042F042F();
                int iM6702b042F042F042F042F042F042F = (iM6704b042F042F042F042F042F * (m6702b042F042F042F042F042F042F() + iM6704b042F042F042F042F042F)) % m6703b042F042F042F042F042F();
            }
            return (mkmkmm) enumValueOf;
        }

        public static mkmkmm[] values() {
            mkmkmm[] mkmkmmVarArr = f2128b04480448044804480448;
            if (((m6704b042F042F042F042F042F() + m6702b042F042F042F042F042F042F()) * m6704b042F042F042F042F042F()) % m6703b042F042F042F042F042F() != m6705b042F042F042F042F()) {
                int iM6704b042F042F042F042F042F = ((m6704b042F042F042F042F042F() + m6702b042F042F042F042F042F042F()) * m6704b042F042F042F042F042F()) % m6703b042F042F042F042F042F();
                m6705b042F042F042F042F();
            }
            return (mkmkmm[]) mkmkmmVarArr.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class mmkkmm {
        public static final mmkkmm THM_DEVICE_PRESENCE;
        public static final mmkkmm THM_UNKNOWN_METHOD;
        public static final mmkkmm THM_USER_PRESENCE;

        /* JADX INFO: renamed from: bш0448ш04480448ш, reason: contains not printable characters */
        private static final /* synthetic */ mmkkmm[] f2131b044804480448;

        /* JADX INFO: renamed from: b0448шш04480448ш, reason: contains not printable characters */
        public final String f2132b044804480448;

        static {
            int i = 1;
            while (true) {
                try {
                    i /= 0;
                } catch (Exception unused) {
                    String strM6266b043704370437 = wjjjjj.m6266b043704370437("JԴ\u001a\u001f 1ԹԺԻ!&'8Հ", 's', (char) 1);
                    Class cls = Character.TYPE;
                    try {
                        try {
                            try {
                                THM_UNKNOWN_METHOD = new mmkkmm((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u0015\b\f\u001d\u0012\n\u0006\b\b\u000f\u0005\u0015\u0002x\u0007y\u007fs", '?', (char) 2), 0, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("0қ\u007f\u0005\u0006\u0017ҠҡҢ\u0007\f\r\u001eҧ", 'M', (char) 0), String.class, cls, cls).invoke(null, "]WUY[d\\\\UeZbX", 's', (char) 1));
                                try {
                                    try {
                                        try {
                                            THM_USER_PRESENCE = new mmkkmm((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0001ͬLON]ͧͦͥEHGV͠", (char) 224, (char) 2), String.class, cls, cls).invoke(null, "\"\u0017\u001d0'&\u0019'5'*\u001e- * #", 'M', (char) 0), 1, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("#Ѝnqp\u007fЈЇІgjixЁ", '?', (char) 2), String.class, cls, cls).invoke(null, "d\\fb_P\\YZLYJRFG", (char) 143, (char) 2));
                                            try {
                                                try {
                                                    THM_DEVICE_PRESENCE = new mmkkmm((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Rν\u001e! /θηζ\u0017\u001a\u0019(α", (char) 143, (char) 2), String.class, cls, cls).invoke(null, "\u0002v|\u0010uw\n}x{\u0017\t\f\u007f\u000f\u0002\f\u0002\u0005", (char) 142, (char) 4), 2, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0010\u05f8_dev\u05fd\u05fe\u05fffkl}\u0604", (char) 142, (char) 4), String.class, cls, cls).invoke(null, " \u001a&\u0013\u0015'\u001b\u0016\u0019%(\u001c+\u001e(\u001e!", (char) 226, (char) 4));
                                                    int iM6709b042F042F042F042F = ((m6709b042F042F042F042F() + m6708b042F042F042F042F()) * m6709b042F042F042F042F()) % m6706b042F042F042F042F042F();
                                                    m6710b042F042F042F();
                                                    f2131b044804480448 = new mmkkmm[]{THM_UNKNOWN_METHOD, THM_USER_PRESENCE, THM_DEVICE_PRESENCE};
                                                    return;
                                                } catch (InvocationTargetException e) {
                                                    throw e.getCause();
                                                }
                                            } catch (InvocationTargetException e2) {
                                                throw e2.getCause();
                                            }
                                        } catch (InvocationTargetException e3) {
                                            throw e3.getCause();
                                        }
                                    } catch (InvocationTargetException e4) {
                                        throw e4.getCause();
                                    }
                                } catch (Exception e5) {
                                    throw e5;
                                }
                            } catch (InvocationTargetException e6) {
                                throw e6.getCause();
                            }
                        } catch (InvocationTargetException e7) {
                            throw e7.getCause();
                        }
                    } catch (Exception e8) {
                        throw e8;
                    }
                }
            }
        }

        private mmkkmm(String str, int i, String str2) {
            super(str, i);
            this.f2132b044804480448 = str2;
        }

        /* JADX INFO: renamed from: b042F042F042FЯ042F042FЯ, reason: contains not printable characters */
        public static int m6706b042F042F042F042F042F() {
            return 2;
        }

        /* JADX INFO: renamed from: b042F042FЯ042F042F042FЯ, reason: contains not printable characters */
        public static mmkkmm m6707b042F042F042F042F042F(String str) {
            int iM6709b042F042F042F042F = ((m6709b042F042F042F042F() + m6708b042F042F042F042F()) * m6709b042F042F042F042F()) % m6706b042F042F042F042F042F();
            m6710b042F042F042F();
            int iM6709b042F042F042F042F2 = ((m6709b042F042F042F042F() + m6708b042F042F042F042F()) * m6709b042F042F042F042F()) % m6706b042F042F042F042F042F();
            m6710b042F042F042F();
            for (mmkkmm mmkkmmVar : values()) {
                if (str.equals(mmkkmmVar.f2132b044804480448)) {
                    return mmkkmmVar;
                }
            }
            return THM_UNKNOWN_METHOD;
        }

        /* JADX INFO: renamed from: b042FЯЯ042F042F042FЯ, reason: contains not printable characters */
        public static int m6708b042F042F042F042F() {
            return 1;
        }

        /* JADX INFO: renamed from: bЯ042FЯ042F042F042FЯ, reason: contains not printable characters */
        public static int m6709b042F042F042F042F() {
            return 81;
        }

        /* JADX INFO: renamed from: bЯЯЯ042F042F042FЯ, reason: contains not printable characters */
        public static int m6710b042F042F042F() {
            return 0;
        }

        public static mmkkmm valueOf(String str) {
            mmkkmm mmkkmmVar = (mmkkmm) Enum.valueOf(mmkkmm.class, str);
            int iM6709b042F042F042F042F = ((m6709b042F042F042F042F() + m6708b042F042F042F042F()) * m6709b042F042F042F042F()) % m6706b042F042F042F042F042F();
            m6710b042F042F042F();
            int iM6709b042F042F042F042F2 = ((m6709b042F042F042F042F() + m6708b042F042F042F042F()) * m6709b042F042F042F042F()) % m6706b042F042F042F042F042F();
            m6710b042F042F042F();
            return mmkkmmVar;
        }

        public static mmkkmm[] values() {
            int iM6709b042F042F042F042F = m6709b042F042F042F042F();
            int iM6708b042F042F042F042F = (iM6709b042F042F042F042F * (m6708b042F042F042F042F() + iM6709b042F042F042F042F)) % m6706b042F042F042F042F042F();
            return (mmkkmm[]) f2131b044804480448.clone();
        }
    }

    public private interface mmmkmm {
        byte[] getOid();

        BigInteger getSerialNumber();

        byte[] getSubject();

        byte[] signData(byte[] bArr);
    }

    static {
        String str = f2105b044804480448;
        int i = f2107b04480448;
        if (((f2104b0448044804480448 + i) * i) % f2112b0448 != f2110b04480448) {
            f2107b04480448 = m6689b042F042F042F();
            f2110b04480448 = m6689b042F042F042F();
        }
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("OҺ\u001f$%6ҿӀӁ&+,=ӆ", (char) 211, 'g', (char) 0);
        Class cls = Character.TYPE;
        try {
            try {
                f2105b044804480448 = (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, str, 'H', (char) 1);
                try {
                    f2111b04480448 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("[ӆ+01BӋӌӍ278IӒ", 'x', (char) 0), String.class, cls, cls).invoke(null, f2111b04480448, (char) 253, (char) 0);
                    String str2 = f2106b044804480448;
                    int i2 = f2107b04480448;
                    if (((f2104b0448044804480448 + i2) * i2) % f2112b0448 != f2110b04480448) {
                        f2107b04480448 = m6689b042F042F042F();
                        f2110b04480448 = m6689b042F042F042F();
                    }
                    try {
                        f2106b044804480448 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(".Λ}\u0003\u0004\u0015ΠΡ\u03a2\u0005\n\u000b\u001cΧ", (char) 1, (char) 180, (char) 0), String.class, cls, cls).invoke(null, str2, (char) 136, (char) 4);
                        try {
                            f2108b044804480448 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ԝ\u0003\b\t\u001aԢԣԤ\n\u000f\u0010!ԩ", 'E', (char) 4), String.class, cls, cls).invoke(null, f2108b044804480448, (char) 192, (char) 3);
                            f2109b04480448 = kkmkkk.m6355b041D041D041D(mkkkmm.class);
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                } catch (Exception e4) {
                    throw e4;
                }
            } catch (Exception e5) {
                throw e5;
            }
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b042F042F042F042FЯЯ042F, reason: contains not printable characters */
    private static byte[] m6678b042F042F042F042F042F(String str) throws Throwable {
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\nѵѶZ_`qѻѼ`efwҁ", '\r', (char) 4);
        Class cls = Character.TYPE;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "\u0005ztagkm", Character.valueOf(AbstractJsonLexerKt.BEGIN_LIST), Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_UT), (char) 3));
                try {
                    messageDigest.update(str.getBytes(Charset.forName((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("gՑ7<=NՖ\u0557\u0558>CDU՝", (char) 218, ')', (char) 3), String.class, cls, cls).invoke(null, "\u0015\u0015\bO[", (char) 206, (char) 1))));
                    byte[] bArrDigest = messageDigest.digest();
                    messageDigest.reset();
                    int i = f2107b04480448;
                    if (((f2104b0448044804480448 + i) * i) % f2112b0448 != f2110b04480448) {
                        f2107b04480448 = 18;
                        f2110b04480448 = 42;
                    }
                    return kkxkkk.m6468b0438043804380438(Arrays.asList(new HashSet(Arrays.asList(Arrays.asList(kkxkkk.f1757b0410041004100410, mkmmkm.m6758b042F042F042F(bArrDigest))))));
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (NoSuchAlgorithmException unused) {
                return null;
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    /* JADX INFO: renamed from: b042F042F042FЯЯЯ042F, reason: contains not printable characters */
    public static int m6679b042F042F042F042F() {
        return 1;
    }

    /* JADX INFO: renamed from: b042F042FЯ042FЯЯ042F, reason: contains not printable characters */
    public static kkmkmm m6680b042F042F042F042F(mkmkmm mkmkmmVar, String str) {
        int i = f2107b04480448;
        int iM6679b042F042F042F042F = i * (m6679b042F042F042F042F() + i);
        int i2 = f2112b0448;
        if (iM6679b042F042F042F042F % i2 != 0) {
            int i3 = f2107b04480448;
            if (((f2104b0448044804480448 + i3) * i3) % i2 != m6685b042F042F042F()) {
                f2107b04480448 = 39;
                f2110b04480448 = m6689b042F042F042F();
            }
            f2107b04480448 = 33;
            f2110b04480448 = m6689b042F042F042F();
        }
        return new kkmkmm(mkmkmmVar, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b042F042FЯЯ042FЯ042F, reason: contains not printable characters */
    private static kkmkmm m6681b042F042F042F042F(String str, byte[] bArr, mmkkmm mmkkmmVar, mmmkmm mmmkmmVar) throws Exception {
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("\u0016ҁ҂fkl}҇҈lqr\u0004ҍ", (char) 4, '/', (char) 3);
        Class cls = Character.TYPE;
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "B6.\u0019\u001d\u001f\u001f", Character.valueOf(AbstractJsonLexerKt.COMMA), (char) 27, (char) 1));
                try {
                    try {
                        byte[] bytes = str.getBytes(Charset.forName((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0014ӾchizԃԄԅjop\u0002Ԋ", AbstractJsonLexerKt.BEGIN_LIST, Matrix.MATRIX_TYPE_RANDOM_UT, (char) 3), String.class, cls, cls).invoke(null, "$\"\u0013Xb", 'Q', (char) 2)));
                        messageDigest.update(bytes);
                        byte[] bArrDigest = messageDigest.digest();
                        messageDigest.reset();
                        HashSet hashSet = new HashSet(3);
                        hashSet.add(Arrays.asList(kkxkkk.f1746b04100410041004100410, new HashSet(Arrays.asList(kkxkkk.m6467b04380438043804380438(bArrDigest)))));
                        hashSet.add(Arrays.asList(kkxkkk.f1767b0410, new HashSet(Arrays.asList(kkxkkk.m6467b04380438043804380438(bArr)))));
                        byte[] bArr2 = kkxkkk.f1756b04100410;
                        byte[] bArr3 = kkxkkk.f1750b041004100410;
                        hashSet.add(Arrays.asList(bArr2, new HashSet(Arrays.asList(bArr3))));
                        hashSet.add(Arrays.asList(kkxkkk.f1761b04100410, new HashSet(Arrays.asList(kkxkkk.m6467b04380438043804380438(mmkkmmVar.f2132b044804480448.getBytes())))));
                        byte[] bArrM6468b0438043804380438 = kkxkkk.m6468b0438043804380438(hashSet);
                        String str2 = f2109b04480448;
                        StringBuilder sb = new StringBuilder();
                        try {
                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("R̾̽\u001d \u001f.̸̷\u0017\u001a\u0019(̲", Matrix.MATRIX_TYPE_ZERO, (char) 3), String.class, cls, cls, cls).invoke(null, "\t>>3k.BCB:4HH:I\u0011w", 'l', '%', (char) 0));
                            sb.append(mkmmkm.m6758b042F042F042F(bArrM6468b0438043804380438));
                            kkmkkk.mkmkkk.d(str2, sb.toString());
                            byte[] bArrSignData = mmmkmmVar.signData(bArrM6468b0438043804380438);
                            if (bArrSignData == null) {
                                try {
                                    kkmkkk.mkmkkk.e(str2, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0011ϻϺ[^]lϵϴUXWfϯ", 'F', (char) 11, (char) 2), String.class, cls, cls, cls).invoke(null, "LCBJ>RTRF\u0002LW\u0005T\\TU\n]Qaca^Z`Z\u0014HJ<HNJZB>GKEE", '1', Character.valueOf(Typography.times), (char) 0));
                                    mkmkmm mkmkmmVar = mkmkmm.STEPUP_FAILED;
                                    int i = f2107b04480448;
                                    if (((f2104b0448044804480448 + i) * i) % f2112b0448 != f2110b04480448) {
                                        f2107b04480448 = m6689b042F042F042F();
                                        f2110b04480448 = m6689b042F042F042F();
                                    }
                                    return m6680b042F042F042F042F(mkmkmmVar, null);
                                } catch (InvocationTargetException e) {
                                    throw e.getCause();
                                }
                            }
                            int iM6689b042F042F042F = m6689b042F042F042F();
                            if ((iM6689b042F042F042F * (f2104b0448044804480448 + iM6689b042F042F042F)) % f2112b0448 != 0) {
                                f2107b04480448 = m6689b042F042F042F();
                                f2110b04480448 = m6689b042F042F042F();
                            }
                            byte[] bArr4 = kkxkkk.f1753b041004100410;
                            HashSet hashSet2 = new HashSet(Collections.singletonList(Arrays.asList(bArr4, null)));
                            List listAsList = Arrays.asList(bArr3, kkxkkk.m6472b043804380438(Collections.singletonList(kkxkkk.m6467b04380438043804380438(bytes)), (byte) 2, (byte) 0));
                            int i2 = f2107b04480448;
                            if (((f2104b0448044804480448 + i2) * i2) % m6696b042F042F() != f2110b04480448) {
                                f2107b04480448 = 64;
                                f2110b04480448 = m6689b042F042F042F();
                            }
                            return m6680b042F042F042F042F(mkmkmm.STEPUP_COMPLETE, mkmmkm.m6758b042F042F042F(kkxkkk.m6468b0438043804380438(Arrays.asList(kkxkkk.f1764b04100410, kkxkkk.m6472b043804380438(Collections.singletonList(Arrays.asList(1, hashSet2, listAsList, new HashSet(Collections.singletonList(Arrays.asList(1, Arrays.asList(mmmkmmVar.getSubject(), mmmkmmVar.getSerialNumber()), Arrays.asList(bArr4, null), kkxkkk.m6472b043804380438(bArrM6468b0438043804380438, (byte) 2, (byte) 0), Arrays.asList(mmmkmmVar.getOid()), kkxkkk.m6467b04380438043804380438(bArrSignData)))))), (byte) 2, (byte) 0)))));
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                } catch (UnsupportedCharsetException unused) {
                    return m6680b042F042F042F042F(mkmkmm.MISSING_PARAMETER, null);
                } catch (IllegalArgumentException unused2) {
                    return m6680b042F042F042F042F(mkmkmm.MISSING_PARAMETER, null);
                }
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        } catch (NoSuchAlgorithmException unused3) {
            return m6680b042F042F042F042F(mkmkmm.NOT_SUPPORTED, null);
        }
    }

    /* JADX INFO: renamed from: b042F042FЯЯЯЯ042F, reason: contains not printable characters */
    public static /* synthetic */ byte[] m6682b042F042F042F(String str) {
        int i = f2107b04480448;
        int i2 = f2104b0448044804480448;
        if (((i + i2) * i) % f2112b0448 != f2110b04480448) {
            f2107b04480448 = m6689b042F042F042F();
            f2110b04480448 = m6689b042F042F042F();
        }
        if (((i + i2) * f2107b04480448) % f2112b0448 != f2110b04480448) {
            f2107b04480448 = 8;
            f2110b04480448 = m6689b042F042F042F();
        }
        return m6678b042F042F042F042F042F(str);
    }

    /* JADX INFO: renamed from: b042FЯ042F042FЯЯ042F, reason: contains not printable characters */
    private static byte[] m6683b042F042F042F042F(PrivateKey privateKey) throws Exception {
        int i = f2107b04480448;
        if (((f2104b0448044804480448 + i) * i) % f2112b0448 != f2110b04480448) {
            f2107b04480448 = m6689b042F042F042F();
            f2110b04480448 = 44;
        }
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("<Ԧԧ\r\u0012\u0013$Ԭԭ\u0013\u0018\u0019*Բ", 'H', (char) 4);
        Class cls = Character.TYPE;
        try {
            String str = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "\u001b\u0018", (char) 15, (char) 227, (char) 1);
            int iM6689b042F042F042F = m6689b042F042F042F();
            if ((iM6689b042F042F042F * (f2104b0448044804480448 + iM6689b042F042F042F)) % f2112b0448 != 0) {
                f2104b0448044804480448 = m6689b042F042F042F();
            }
            return str.equalsIgnoreCase(privateKey.getAlgorithm()) ? kkxkkk.f1762b041004100410 : kkxkkk.f1751b0410041004100410;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: b042FЯ042FЯЯЯ042F, reason: contains not printable characters */
    public static StrongAuth.AuthenticationStatus m6684b042F042F042F(Context context, String str, String str2, StrongAuth.StrongAuthCallback strongAuthCallback) throws Throwable {
        if (strongAuthCallback != null) {
            try {
                throw null;
            } catch (Exception unused) {
                f2107b04480448 = m6689b042F042F042F();
                if (xxxxkk.xkkkxk.kxkkxk.f2578b04180418041804180418 >= 21) {
                    StrongAuth.AuthenticationStatus authenticationStatusM6633b042F042F042F = kmmmkm.m6633b042F042F042F(context, str, str2, strongAuthCallback);
                    int i = f2107b04480448;
                    if (((f2104b0448044804480448 + i) * i) % m6696b042F042F() != f2110b04480448) {
                        f2107b04480448 = 65;
                        f2110b04480448 = m6689b042F042F042F();
                    }
                    return authenticationStatusM6633b042F042F042F;
                }
            }
        }
        return StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_NOT_POSSIBLE;
    }

    /* JADX INFO: renamed from: b042FЯЯ042FЯЯ042F, reason: contains not printable characters */
    public static int m6685b042F042F042F() {
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:163:0x04a5  */
    @TargetApi(18)
    /* JADX INFO: renamed from: b042FЯЯЯ042FЯ042F, reason: contains not printable characters */
    public static kkmkmm m6686b042F042F042F(kkxkxx.kkkxxx kkkxxxVar, mmkkmm mmkkmmVar, String str, String str2, String str3, byte[] bArr, StrongAuth.StrongAuthCallback strongAuthCallback) throws Exception {
        int i;
        Character ch;
        if (mmkkmmVar != mmkkmm.THM_USER_PRESENCE) {
            return m6680b042F042F042F042F(mkmkmm.MISSING_FUNCTION, null);
        }
        if (mkmmkm.m6774b042F042F042F(str3)) {
            return m6680b042F042F042F042F(mkmkmm.MISSING_PARAMETER, null);
        }
        String strM6756b042F042F042F = mkmmkm.m6756b042F042F042F(str3);
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("]ɋ),+:ɆɅɄ\"%$3ȿ", (char) 171, (char) 3);
        Class cls = Character.TYPE;
        try {
            try {
                String strConcat = ((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "Kjnmo@bddneguWIQZ|{yysN\u0004\u0004x", (char) 245, (char) 0)).concat(str3);
                StrongAuth.AuthenticationStatus authenticationStatusM6684b042F042F042F = m6684b042F042F042F(kkkxxxVar.f1802b041B041B041B, str, str2, strongAuthCallback);
                if (authenticationStatusM6684b042F042F042F == StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_NOT_POSSIBLE) {
                    try {
                        kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("mז=BCTכלםDIJ[ע", (char) 196, (char) 1), String.class, cls, cls).invoke(null, "Tfghqqam\u001a?Y`bjfX,\u0011>^b\r_`ZYWYZJH\u000f\u0002BUSFBJOC<9K?DBrA?<Hm=;>=2*3+d*24`\u0001\u000f\u0007\\mkdX", (char) 211, (char) 3));
                        return m6680b042F042F042F042F(mkmkmm.NOT_SUPPORTED, null);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                }
                if (authenticationStatusM6684b042F042F042F == StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_CANCELLED) {
                    try {
                        kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0019҄hmn\u007f҉Ҋҋotu\u0007Ґ", '6', (char) 0), String.class, cls, cls).invoke(null, "FXYZccS_\f1KRT\\XJ\u001e\u00037TEQ}@=I=>DC;9s4GE84<A5.+=164", (char) 131, (char) 3));
                        return m6680b042F042F042F042F(mkmkmm.REGISTRATION_CANCELLED, null);
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                }
                char c = 147;
                try {
                    if (authenticationStatusM6684b042F042F042F != StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_OK) {
                        try {
                            kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("/ЛМ\u007f\u0005\u0006\u0017СТ\u0006\u000b\f\u001dЧ", 'M', (char) 128, (char) 0), String.class, cls, cls, cls).invoke(null, "J^adoqcq GclpzxlB)_~q\u007f.syu\u0001:\t5\u0007\n\b|\u007f\u0001\u0001=\u0016\t\u0015\nB\u0005\u001a\u001a\u000f\r\u0017\u001e\u0014\u000f\u000e\"\u0018\u001f\u001f", (char) 226, (char) 147, (char) 3));
                            return m6680b042F042F042F042F(mkmkmm.REGISTRATION_FAILED, null);
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    }
                    try {
                        try {
                            KeyStore keyStore = KeyStore.getInstance((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("YՃ)./@ՈՉՊ056GՏ", (char) 245, (char) 0), String.class, cls, cls).invoke(null, "<h]jf_Y?XkDd^`R", (char) 171, (char) 3));
                            keyStore.load(null);
                            try {
                                keyStore.deleteEntry(strConcat);
                            } catch (Exception unused) {
                                String str4 = f2109b04480448;
                                StringBuilder sb = new StringBuilder();
                                try {
                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("IҴҵ\u001a\u001f 1Һһ %&7Ӏ", '`', (char) 6, (char) 3), String.class, cls, cls, cls).invoke(null, "9MPS^`R`\u000f6R[_ig[1\u0018<[i#q\u001eousih$trk(to\u0005\u007f-t~\u0003K2", '`', (char) 6, (char) 3));
                                    sb.append(strConcat);
                                    kkmkkk.mkmkkk.d(str4, sb.toString());
                                } catch (InvocationTargetException e4) {
                                    throw e4.getCause();
                                }
                            }
                            BigInteger bigInteger = new BigInteger(32, new Random());
                            Calendar calendar = Calendar.getInstance();
                            Calendar calendar2 = Calendar.getInstance();
                            calendar2.add(1, 5);
                            try {
                                String str5 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("dǓ032AǎǍǌ),+:Ǉ", (char) 211, (char) 3), String.class, cls, cls).invoke(null, "{z", '6', (char) 0);
                                Context context = kkkxxxVar.f1802b041B041B041B;
                                String str6 = null;
                                try {
                                    String str7 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("&АЏpsr\u0002ЊЉjml{Є", Typography.less, (char) 2), String.class, cls, cls, cls).invoke(null, "O{p}yrlRk~Wwqse", (char) 19, Character.valueOf(Typography.nbsp), (char) 1);
                                    int i2 = f2107b04480448;
                                    if ((i2 * (f2104b0448044804480448 + i2)) % f2112b0448 != 0) {
                                        f2107b04480448 = m6689b042F042F042F();
                                        f2110b04480448 = 93;
                                    }
                                    KeyPair keyPairM6693b042F042F042F = m6693b042F042F042F(str5, context, str7, strConcat, strM6756b042F042F042F, bigInteger, calendar, calendar2, true, true, bArr);
                                    if (keyPairM6693b042F042F042F == null) {
                                        try {
                                            String str8 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("aǐǏ,/.=Ǌǉ&)(7Ǆ", (char) 212, (char) 3), String.class, cls, cls, cls).invoke(null, "\u001a\u001a\u0007", '7', (char) 1, (char) 2);
                                            Context context2 = kkkxxxVar.f1802b041B041B041B;
                                            str6 = null;
                                            try {
                                                String str9 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("8Ԡ\u0004\u0007\u0006\u0015ԛԚԙ|\u007f~\u000eԔ", (char) 15, (char) 227, (char) 1), String.class, cls, cls).invoke(null, "Gul{ytpXs\tc\u0006\u0002\u0006y", (char) 6, (char) 0);
                                                int i3 = f2107b04480448;
                                                if ((i3 * (f2104b0448044804480448 + i3)) % f2112b0448 != 0) {
                                                    f2107b04480448 = 39;
                                                    f2110b04480448 = m6689b042F042F042F();
                                                }
                                                keyPairM6693b042F042F042F = m6693b042F042F042F(str8, context2, str9, strConcat, strM6756b042F042F042F, bigInteger, calendar, calendar2, true, true, bArr);
                                            } catch (InvocationTargetException e5) {
                                                throw e5.getCause();
                                            }
                                        } catch (InvocationTargetException e6) {
                                            throw e6.getCause();
                                        }
                                    }
                                    if (keyPairM6693b042F042F042F == null) {
                                        ch = 'O';
                                        try {
                                            str6 = null;
                                            try {
                                                keyPairM6693b042F042F042F = m6693b042F042F042F((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("pәӘ;>=LӓӒ587FӍ", (char) 19, Typography.nbsp, (char) 1), String.class, cls, cls, cls).invoke(null, "ML", 79, (char) 198, (char) 0), kkkxxxVar.f1802b041B041B041B, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("*Дuxw\u0007ЏЎЍnqp\u007fЈ", '7', (char) 1, (char) 2), String.class, cls, cls).invoke(null, "`\r\u0002\u000f\u000b\u0004}c|\u0010h\t\u0003\u0005v", (char) 223, (char) 2), strConcat, strM6756b042F042F042F, bigInteger, calendar, calendar2, true, false, bArr);
                                            } catch (InvocationTargetException e7) {
                                                throw e7.getCause();
                                            }
                                        } catch (InvocationTargetException e8) {
                                            throw e8.getCause();
                                        }
                                    } else {
                                        ch = r1;
                                    }
                                    if (keyPairM6693b042F042F042F == null || keyPairM6693b042F042F042F.getPrivate() == null || keyPairM6693b042F042F042F.getPublic() == null) {
                                        return m6680b042F042F042F042F(mkmkmm.REGISTRATION_FAILED, null);
                                    }
                                    try {
                                        try {
                                            Certificate[] certificateChain = keyStore.getCertificateChain(strConcat);
                                            try {
                                                if (certificateChain.length == 0) {
                                                    return m6680b042F042F042F042F(mkmkmm.REGISTRATION_FAILED, null);
                                                }
                                                if (certificateChain.length == 1) {
                                                    Certificate certificate = certificateChain[0];
                                                    if (certificate instanceof X509Certificate) {
                                                        X509Certificate x509Certificate = (X509Certificate) certificate;
                                                        byte[] signature = x509Certificate.getSignature();
                                                        if (signature != null) {
                                                            if (signature.length <= 2) {
                                                            }
                                                        }
                                                        byte[] tBSCertificate = x509Certificate.getTBSCertificate();
                                                        byte[] bArrM6691b042F042F042F = m6691b042F042F042F(keyPairM6693b042F042F042F.getPrivate(), tBSCertificate);
                                                        if (bArrM6691b042F042F042F != null) {
                                                            return m6680b042F042F042F042F(mkmkmm.REGISTERED, mkmmkm.m6758b042F042F042F(kkxkkk.m6468b0438043804380438(Arrays.asList(tBSCertificate, Arrays.asList(m6683b042F042F042F042F(keyPairM6693b042F042F042F.getPrivate())), kkxkkk.m6479b043804380438(bArrM6691b042F042F042F)))));
                                                        }
                                                        try {
                                                            kkmkkk.mkmkkk.e(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("V˃˂!$#2ʽʼ\u001b\u001e\u001d,ʷ", (char) 131, (char) 3), String.class, cls, cls, cls).invoke(null, "\u0001wv~r\u0007\t\u0007z6\u0001\f9\t\u0011\t\n>\u0012\u0006\u0016\u0018\u0016\u0013\u000f\u0015\u000fHj  \u0015\u007f\u0014#&\u001e'a\u0007z}\u0001\f\u000e\r|\u0011\u0007\u000e\u000e \b\u0004\r\u0011\u000b\u000b", (char) 255, (char) 242, (char) 0));
                                                            return m6680b042F042F042F042F(mkmkmm.REGISTRATION_FAILED, null);
                                                        } catch (InvocationTargetException e9) {
                                                            throw e9.getCause();
                                                        }
                                                    }
                                                }
                                                byte[] encoded = certificateChain[0].getEncoded();
                                                StringBuilder sb2 = new StringBuilder(((encoded.length * 2) + 1) * certificateChain.length);
                                                sb2.append(mkmmkm.m6758b042F042F042F(encoded));
                                                int i4 = 1;
                                                while (i4 < certificateChain.length) {
                                                    char c2 = c;
                                                    try {
                                                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Z׃ׄ+01B\u05c9\u05ca167H\u05cf", (char) 226, c2, (char) 3), String.class, cls, cls, cls).invoke(null, "\"", ch, (char) 165, (char) 3));
                                                        sb2.append(mkmmkm.m6758b042F042F042F(certificateChain[i4].getEncoded()));
                                                        i4++;
                                                        c = c2;
                                                    } catch (InvocationTargetException e10) {
                                                        throw e10.getCause();
                                                    }
                                                }
                                                return m6680b042F042F042F042F(mkmkmm.REGISTERED, sb2.toString());
                                            } catch (CertificateException unused2) {
                                                return m6680b042F042F042F042F(mkmkmm.REGISTRATION_FAILED, str6);
                                            }
                                        } catch (CertificateException unused3) {
                                            str6 = null;
                                        }
                                    } catch (KeyStoreException unused4) {
                                        return m6680b042F042F042F042F(mkmkmm.REGISTRATION_FAILED, null);
                                    }
                                } catch (InvocationTargetException e11) {
                                    throw e11.getCause();
                                }
                            } catch (InvocationTargetException e12) {
                                throw e12.getCause();
                            }
                        } catch (Exception unused5) {
                            try {
                                kkmkkk.mkmkkk.d(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0010˼[^]l˷˶˵TWVe˰", 'p', (char) 3), String.class, cls, cls).invoke(null, "]qtw\u0003\u0005v\u00053Zv\u007f\u0004\u000e\f\u007fU<`\u007f\u000eG\u0016B\u000b\n\u001aF\u0013\u000e#\u001e \u001c \u0014", (char) 196, (char) 1));
                                mkmkmm mkmkmmVar = mkmkmm.REGISTRATION_FAILED;
                                i = f2107b04480448;
                                if (((f2104b0448044804480448 + i) * i) % f2112b0448 != f2110b04480448) {
                                    f2107b04480448 = m6689b042F042F042F();
                                    f2110b04480448 = 57;
                                }
                                return m6680b042F042F042F042F(mkmkmmVar, null);
                            } catch (InvocationTargetException e13) {
                                throw e13.getCause();
                            }
                        }
                    } catch (InvocationTargetException e14) {
                        try {
                            throw e14.getCause();
                        } catch (Exception unused6) {
                            kkmkkk.mkmkkk.d(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0010˼[^]l˷˶˵TWVe˰", 'p', (char) 3), String.class, cls, cls).invoke(null, "]qtw\u0003\u0005v\u00053Zv\u007f\u0004\u000e\f\u007fU<`\u007f\u000eG\u0016B\u000b\n\u001aF\u0013\u000e#\u001e \u001c \u0014", (char) 196, (char) 1));
                            mkmkmm mkmkmmVar2 = mkmkmm.REGISTRATION_FAILED;
                            i = f2107b04480448;
                            if (((f2104b0448044804480448 + i) * i) % f2112b0448 != f2110b04480448) {
                                f2107b04480448 = m6689b042F042F042F();
                                f2110b04480448 = 57;
                            }
                            return m6680b042F042F042F042F(mkmkmmVar2, null);
                        }
                    }
                } catch (Exception e15) {
                    throw e15;
                }
            } catch (InvocationTargetException e16) {
                throw e16.getCause();
            }
        } catch (Exception e17) {
            throw e17;
        }
    }

    /* JADX INFO: renamed from: b042FЯЯЯЯЯ042F, reason: contains not printable characters */
    public static /* synthetic */ byte[] m6687b042F042F(PrivateKey privateKey, byte[] bArr) {
        int i = f2107b04480448;
        int i2 = f2104b0448044804480448;
        int i3 = f2112b0448;
        if (((i + i2) * i) % i3 != f2110b04480448) {
            if (((i2 + i) * i) % i3 != m6685b042F042F042F()) {
                f2107b04480448 = 28;
                f2110b04480448 = m6689b042F042F042F();
            }
            f2107b04480448 = m6689b042F042F042F();
            f2110b04480448 = 67;
        }
        return m6691b042F042F042F(privateKey, bArr);
    }

    /* JADX INFO: renamed from: bЯ042F042F042FЯЯ042F, reason: contains not printable characters */
    private static kmmkmm m6688b042F042F042F042F(String str) throws Throwable {
        byte[] bArrM6678b042F042F042F042F042F;
        BigInteger serialNumber;
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("5Ҟҝ\u007f\u0003\u0002\u0011Ҙҗy|{\u000bҒ", (char) 134, (char) 216, (char) 1);
        Class cls = Character.TYPE;
        try {
            String strConcat = ((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "\u0003 \"\u001f\u001fm\u000e\u000e\f\u0014\t\t\u0015tdjq\u0012\u000f\u000b\t\u0001Y\r\u000b}", 'F', (char) 11, (char) 2)).concat(str);
            try {
                try {
                    try {
                        KeyStore keyStore = KeyStore.getInstance((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0013Ͻϼ]`_nϷ϶WZYhϱ", (char) 146, 'C', (char) 1), String.class, cls, cls, cls).invoke(null, "t#\u001a)'\"\u001e\u0006!6\u00113/3'", (char) 4, '/', (char) 3));
                        keyStore.load(null);
                        KeyStore.Entry entry = keyStore.getEntry(strConcat, null);
                        if (!(entry instanceof KeyStore.PrivateKeyEntry)) {
                            return null;
                        }
                        KeyStore.PrivateKeyEntry privateKeyEntry = (KeyStore.PrivateKeyEntry) entry;
                        PrivateKey privateKey = privateKeyEntry.getPrivateKey();
                        Certificate certificate = privateKeyEntry.getCertificate();
                        if (certificate instanceof X509Certificate) {
                            serialNumber = ((X509Certificate) certificate).getSerialNumber();
                            bArrM6678b042F042F042F042F042F = ((X509Certificate) certificate).getSubjectX500Principal().getEncoded();
                            int i = f2107b04480448;
                            if ((i * (f2104b0448044804480448 + i)) % f2112b0448 != 0) {
                                f2107b04480448 = m6689b042F042F042F();
                                f2110b04480448 = 13;
                            }
                        } else {
                            BigInteger bigInteger = BigInteger.ZERO;
                            bArrM6678b042F042F042F042F042F = m6678b042F042F042F042F042F(str);
                            serialNumber = bigInteger;
                        }
                        return new kmmkmm(privateKey, serialNumber, bArrM6678b042F042F042F042F042F);
                    } catch (KeyStoreException unused) {
                        int i2 = f2107b04480448;
                        if ((i2 * (f2104b0448044804480448 + i2)) % f2112b0448 != 0) {
                            f2107b04480448 = m6689b042F042F042F();
                            f2110b04480448 = 9;
                        }
                        return null;
                    }
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } catch (IOException | NoSuchAlgorithmException | UnrecoverableEntryException | CertificateException unused2) {
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    /* JADX INFO: renamed from: bЯ042F042FЯЯЯ042F, reason: contains not printable characters */
    public static int m6689b042F042F042F() {
        return 47;
    }

    /* JADX INFO: renamed from: bЯ042FЯ042FЯЯ042F, reason: contains not printable characters */
    private static kkmkmm m6690b042F042F042F(kkxkxx.kkkxxx kkkxxxVar, String str, String str2, String str3, byte[] bArr, mmkkmm mmkkmmVar, StrongAuth.StrongAuthCallback strongAuthCallback) throws Exception {
        StrongAuth.AuthenticationStatus authenticationStatusPrompt = StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_NOT_POSSIBLE;
        boolean z = strongAuthCallback instanceof StrongAuth.StrongAuthPromptCallback;
        Class cls = Character.TYPE;
        if (z) {
            try {
                authenticationStatusPrompt = ((StrongAuth.StrongAuthPromptCallback) strongAuthCallback).prompt(str2, str, str3);
            } catch (Throwable th) {
                String str4 = f2109b04480448;
                StringBuilder sb = new StringBuilder();
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Gְֱ\u0018\u001d\u001e/ֶַ\u001e#$5ּ", Typography.degree, (char) 178, (char) 3), String.class, cls, cls, cls).invoke(null, "B\\ThaWVhZZ\u0017]q]`lqgnn!qfgzxymm*\u0003tr|/sr~\u007f}\u0004}7\t\f\n\t\r\u0012>\u0003\u0002\u000e\u000f\u0006\u0006\t\u0012G", (char) 211, 'g', (char) 0));
                    sb.append(th.toString());
                    kkmkkk.e(str4, sb.toString());
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
        }
        StrongAuth.AuthenticationStatus authenticationStatus = StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_NOT_POSSIBLE;
        if (authenticationStatusPrompt == authenticationStatus) {
            authenticationStatusPrompt = m6684b042F042F042F(kkkxxxVar.f1802b041B041B041B, str2, str3, strongAuthCallback);
        }
        if (authenticationStatusPrompt == StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_OK) {
            return m6697b042F042F(kkkxxxVar, str, str3, bArr, mmkkmmVar);
        }
        if (authenticationStatusPrompt == StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_CANCELLED) {
            try {
                kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(";ΨΩ\f\u0011\u0012#ήί\u0012\u0017\u0018)δ", '1', Typography.times, (char) 0), String.class, cls, cls, cls).invoke(null, "\u001fA3?%Aq\u00195>BLJ>\u0014z1PCQ\u007fDCQGJRSMM\nLaaVT^e[VUi_ff", (char) 1, (char) 180, (char) 0));
                return m6680b042F042F042F042F(mkmkmm.STEPUP_CANCELLED, null);
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
        if (authenticationStatusPrompt == authenticationStatus) {
            try {
                kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("|˩HKJYˤˣˢADCR˝", (char) 216, (char) 139, (char) 2), String.class, cls, cls).invoke(null, "Ln`lRn\u001fFbkoywkA(J\u007f\u007ftr|\u0004yts\b}\u0005\u00057\u0007\t\u000f;\r\r\u0012\u0013\n\u0004\u000f\t", 'x', (char) 0));
                return m6680b042F042F042F042F(mkmkmm.NOT_SUPPORTED, null);
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        }
        String str5 = f2109b04480448;
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("hӓ8=>OӘәӚ?DEVӟ", (char) 133, (char) 0), String.class, cls, cls).invoke(null, "q\u0012\u0002\fo\n8]w~\u0001\t\u0005vJ/o\u0003\u0001sow|pifxlqo rr^ppm\u0019aj\u0016", (char) 224, (char) 2));
            sb2.append(authenticationStatusPrompt);
            kkmkkk.mkmkkk.e(str5, sb2.toString());
            return m6680b042F042F042F042F(mkmkmm.STEPUP_FAILED, null);
        } catch (InvocationTargetException e4) {
            throw e4.getCause();
        }
    }

    /* JADX INFO: renamed from: bЯ042FЯЯ042FЯ042F, reason: contains not printable characters */
    private static byte[] m6691b042F042F042F(PrivateKey privateKey, byte[] bArr) throws Throwable {
        Object objInvoke;
        Class cls = Character.TYPE;
        try {
            if (!xxxxkk.kxxkxk.m7014b044E044E044E()) {
                try {
                    kkmkkk.mkmkkk.d(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0002ϬϫLON]ϦϥFIHWϠ", '0', (char) 5), String.class, cls, cls, cls).invoke(null, "'DP\bT~QFCI\u0006xJ<GJ=E75o2:.?>/<g(8*c115_ 4\u001e%'\u001b\u001b$\u001cc", (char) 233, 'N', (char) 1));
                    return null;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            try {
                if (((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Fα\u0012\u0015\u0014#άΫΪ\u000b\u000e\r\u001cΥ", (char) 233, 'N', (char) 1), String.class, cls, cls).invoke(null, "da", '0', (char) 5)).equalsIgnoreCase(privateKey.getAlgorithm())) {
                    int i = f2107b04480448;
                    if (((f2104b0448044804480448 + i) * i) % f2112b0448 != f2110b04480448) {
                        f2107b04480448 = 45;
                        f2110b04480448 = m6689b042F042F042F();
                    }
                    try {
                        objInvoke = gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0019΄\u0383cfet;ͽ]`_n\u0378", 'd', (char) 5), String.class, cls, cls, cls).invoke(null, "&\u001a\u0012\u0002\u0004\u0004D5?2\u000e\u000b\u000b\u0019\u0006", (char) 134, (char) 216, (char) 1);
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                } else {
                    try {
                        objInvoke = gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\"ЎЏrwx\nДЕx}~\u0010К", 'h', (char) 168, (char) 0), String.class, cls, cls, cls).invoke(null, "\u0004wo_aa\"\u0013\u001d\u0010xxe", (char) 146, 'C', (char) 1);
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                }
                Signature signature = Signature.getInstance((String) objInvoke);
                signature.initSign(privateKey);
                signature.update(bArr);
                return signature.sign();
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        } catch (InvalidKeyException e5) {
            try {
                kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0007ɴRUTcɯɮɭKNM\\ɨ", (char) 236, (char) 5), String.class, cls, cls).invoke(null, "3P\\\u0014`\u000b]ROU\u0006YLH\u0002JNOSQ{VW", Character.valueOf(Matrix.MATRIX_TYPE_ZERO), (char) 3), e5.toString());
                return null;
            } catch (InvocationTargetException e6) {
                throw e6.getCause();
            }
        } catch (NoSuchAlgorithmException e7) {
            try {
                kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("vןFKL]פץצMRSd\u05eb", (char) 190, (char) 211, (char) 3), String.class, cls, cls).invoke(null, "j\n\u0018Q L!\u0018\u0017\u001fQ'\u001c\u001aU &)//[8;", '\r', (char) 4), e7.toString());
                return null;
            } catch (InvocationTargetException e8) {
                throw e8.getCause();
            }
        } catch (SignatureException e9) {
            try {
                kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Yτσ$'&5ξν\u001e! /θ", (char) 136, (char) 2), String.class, cls, cls, cls).invoke(null, "Hgu/}*~ut|/\u0005yw3}\u0004\u0007\r\r9\u0016\u0019", (char) 218, ')', (char) 3), e9.toString());
                if (((m6689b042F042F042F() + m6679b042F042F042F042F()) * m6689b042F042F042F()) % f2112b0448 != f2110b04480448) {
                    f2107b04480448 = m6689b042F042F042F();
                    f2110b04480448 = m6689b042F042F042F();
                }
                return null;
            } catch (InvocationTargetException e10) {
                throw e10.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: bЯ042FЯЯЯЯ042F, reason: contains not printable characters */
    public static /* synthetic */ byte[] m6692b042F042F(PrivateKey privateKey) throws Exception {
        byte[] bArrM6683b042F042F042F042F = m6683b042F042F042F042F(privateKey);
        int i = f2107b04480448;
        int i2 = f2104b0448044804480448;
        int i3 = f2112b0448;
        int i4 = ((i + i2) * i) % i3;
        if ((i * (i2 + i)) % i3 != 0) {
            f2107b04480448 = m6689b042F042F042F();
            f2110b04480448 = 52;
        }
        if (i4 != f2110b04480448) {
            f2107b04480448 = m6689b042F042F042F();
            f2110b04480448 = 21;
        }
        return bArrM6683b042F042F042F042F;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ed A[Catch: InvalidAlgorithmParameterException -> 0x0052, IllegalStateException -> 0x00f3, NoSuchAlgorithmException -> 0x00f5, NoSuchProviderException -> 0x00f8, Exception -> 0x0212, TRY_ENTER, TryCatch #1 {InvalidAlgorithmParameterException -> 0x0052, blocks: (B:11:0x003a, B:22:0x0055, B:36:0x00b9, B:38:0x00bf, B:39:0x00e8, B:41:0x00ed, B:49:0x00fb, B:53:0x0116, B:54:0x011d, B:57:0x0123, B:58:0x0127), top: B:92:0x003a }] */
    /* JADX WARN: Code duplicated, block: B:52:0x010c  */
    @TargetApi(18)
    /* JADX INFO: renamed from: bЯЯ042F042FЯЯ042F, reason: contains not printable characters */
    private static KeyPair m6693b042F042F042F(String str, Context context, String str2, String str3, String str4, BigInteger bigInteger, Calendar calendar, Calendar calendar2, boolean z, boolean z2, byte[] bArr) throws Exception {
        char c;
        char c2;
        String str5;
        Object objInvoke;
        NoSuchProviderException e;
        int i;
        int i2;
        KeyPairGeneratorSpec.Builder endDate;
        int i3;
        if (!KeyChain.isKeyAlgorithmSupported(str)) {
            return null;
        }
        if (xxxxkk.kxxkxk.m7015b044E044E044E()) {
            return mmmmkm.m6875b042F042F042F(str, str2, str3, str4, bigInteger, calendar, calendar2, z, z2, bArr);
        }
        Class cls = Character.TYPE;
        try {
            try {
                if (z2) {
                    try {
                        try {
                            try {
                                if (!KeyChain.isBoundKeyAlgorithm(str)) {
                                    return null;
                                }
                                i = xxxxkk.xkkkxk.kxkkxk.f2578b04180418041804180418;
                                try {
                                    if (i >= xxxxkk.xkkkxk.xxkkxk.f2607b0416 && i < 23 && xxxxkk.kxxkxk.m7010b044E044E044E044E()) {
                                        KeyPairGeneratorSpec.Builder builder = new KeyPairGeneratorSpec.Builder(context);
                                        i2 = f2107b04480448;
                                        if (((f2104b0448044804480448 + i2) * i2) % f2112b0448 != f2110b04480448) {
                                            f2107b04480448 = 73;
                                            f2110b04480448 = m6689b042F042F042F();
                                        }
                                        KeyPairGeneratorSpec.Builder alias = builder.setAlias(str3);
                                        StringBuilder sb = new StringBuilder();
                                        c2 = 2;
                                        c = 0;
                                        try {
                                            try {
                                                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("hєѕ9>?Pњћ?DEVѠ", (char) 6, (char) 0), String.class, cls, cls, cls).invoke(null, "WcS", (char) 190, (char) 211, (char) 3));
                                                sb.append(str4);
                                                endDate = alias.setSubject(new X500Principal(sb.toString())).setSerialNumber(bigInteger).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime());
                                                endDate.setKeyType(str);
                                                if (z) {
                                                    endDate.setEncryptionRequired();
                                                }
                                                KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str, str2);
                                                i3 = f2107b04480448;
                                                if (((f2104b0448044804480448 + i3) * i3) % f2112b0448 != f2110b04480448) {
                                                    f2107b04480448 = 91;
                                                    f2110b04480448 = m6689b042F042F042F();
                                                }
                                                keyPairGenerator.initialize(endDate.build());
                                                return keyPairGenerator.generateKeyPair();
                                            } catch (InvocationTargetException e2) {
                                                throw e2.getCause();
                                            }
                                        } catch (IllegalStateException e3) {
                                            e = e3;
                                            str5 = f2109b04480448;
                                            try {
                                                objInvoke = gdddgd.class.getMethod(wjjjjj.m6267b043704370437("XՂՃ)./@ՈՉ/45FՎ", 'O', (char) 165, (char) 3), String.class, cls, cls, cls).invoke(null, "\u0003\"0i8d)9-*>0k\u00183H 2;E\u007ft:<NB=@{FQ~NPV\u0003TWU[ML^PP\rPh\u0010aSfglei\\(JDJ\u001dy|", 'h', (char) 168, Character.valueOf(c));
                                                kkmkkk.mkmkkk.i(str5, (String) objInvoke, e.toString());
                                                return null;
                                            } catch (InvocationTargetException e4) {
                                                throw e4.getCause();
                                            }
                                        } catch (NoSuchAlgorithmException e5) {
                                            e = e5;
                                            str5 = f2109b04480448;
                                            try {
                                                objInvoke = gdddgd.class.getMethod(wjjjjj.m6267b043704370437("oћ?DEVѠѡѢFKL]ѧ", (char) 255, (char) 242, c), String.class, cls, cls).invoke(null, ":Wc\u001bg\u0012TbTOaQ\u000b5Na7GNV\u0003]^", (char) 136, Character.valueOf(c2));
                                                kkmkkk.mkmkkk.i(str5, (String) objInvoke, e.toString());
                                                return null;
                                            } catch (InvocationTargetException e6) {
                                                throw e6.getCause();
                                            }
                                        } catch (NoSuchProviderException e7) {
                                            e = e7;
                                            try {
                                                kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0002ͭMPO^ͨͧͦFIHW͡", (char) 223, c2), String.class, cls, cls).invoke(null, "g\u0005\u0011H\u0015?\u0002\u0010\u0002|\u000f~8b{\u000fdt{\u00040\u000b\f", (char) 236, (char) 5), e.toString());
                                                return null;
                                            } catch (InvocationTargetException e8) {
                                                throw e8.getCause();
                                            }
                                        }
                                    }
                                } catch (InvalidAlgorithmParameterException e9) {
                                    e = e9;
                                    try {
                                        kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("jϗ:?@QϜϝϞAFGXϣ", 'O', (char) 198, (char) 0), String.class, cls, cls).invoke(null, "y\u0017#Z'Q\u0014\"\u0014\u000f!\u0011Jt\u000e!v\u0007\u000e\u0016B\u001d\u001e", 'd', (char) 5), e.toString());
                                    } catch (InvocationTargetException e10) {
                                        throw e10.getCause();
                                    }
                                } catch (NoSuchProviderException e11) {
                                    e = e11;
                                    c2 = 2;
                                    kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0002ͭMPO^ͨͧͦFIHW͡", (char) 223, c2), String.class, cls, cls).invoke(null, "g\u0005\u0011H\u0015?\u0002\u0010\u0002|\u000f~8b{\u000fdt{\u00040\u000b\f", (char) 236, (char) 5), e.toString());
                                    return null;
                                }
                            } catch (InvalidAlgorithmParameterException e12) {
                                e = e12;
                                kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("jϗ:?@QϜϝϞAFGXϣ", 'O', (char) 198, (char) 0), String.class, cls, cls).invoke(null, "y\u0017#Z'Q\u0014\"\u0014\u000f!\u0011Jt\u000e!v\u0007\u000e\u0016B\u001d\u001e", 'd', (char) 5), e.toString());
                                return null;
                            }
                        } catch (NoSuchProviderException e13) {
                            e = e13;
                            c2 = 2;
                            kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0002ͭMPO^ͨͧͦFIHW͡", (char) 223, c2), String.class, cls, cls).invoke(null, "g\u0005\u0011H\u0015?\u0002\u0010\u0002|\u000f~8b{\u000fdt{\u00040\u000b\f", (char) 236, (char) 5), e.toString());
                            return null;
                        }
                    } catch (IllegalStateException e14) {
                        e = e14;
                        c = 0;
                        str5 = f2109b04480448;
                        objInvoke = gdddgd.class.getMethod(wjjjjj.m6267b043704370437("XՂՃ)./@ՈՉ/45FՎ", 'O', (char) 165, (char) 3), String.class, cls, cls, cls).invoke(null, "\u0003\"0i8d)9-*>0k\u00183H 2;E\u007ft:<NB=@{FQ~NPV\u0003TWU[ML^PP\rPh\u0010aSfglei\\(JDJ\u001dy|", 'h', (char) 168, Character.valueOf(c));
                        kkmkkk.mkmkkk.i(str5, (String) objInvoke, e.toString());
                        return null;
                    } catch (NoSuchAlgorithmException e15) {
                        e = e15;
                        c = 0;
                        c2 = 2;
                        str5 = f2109b04480448;
                        objInvoke = gdddgd.class.getMethod(wjjjjj.m6267b043704370437("oћ?DEVѠѡѢFKL]ѧ", (char) 255, (char) 242, c), String.class, cls, cls).invoke(null, ":Wc\u001bg\u0012TbTOaQ\u000b5Na7GNV\u0003]^", (char) 136, Character.valueOf(c2));
                        kkmkkk.mkmkkk.i(str5, (String) objInvoke, e.toString());
                        return null;
                    }
                } else {
                    i = xxxxkk.xkkkxk.kxkkxk.f2578b04180418041804180418;
                    if (i >= xxxxkk.xkkkxk.xxkkxk.f2607b0416) {
                        KeyPairGeneratorSpec.Builder builder2 = new KeyPairGeneratorSpec.Builder(context);
                        i2 = f2107b04480448;
                        if (((f2104b0448044804480448 + i2) * i2) % f2112b0448 != f2110b04480448) {
                            f2107b04480448 = 73;
                            f2110b04480448 = m6689b042F042F042F();
                        }
                        KeyPairGeneratorSpec.Builder alias2 = builder2.setAlias(str3);
                        StringBuilder sb2 = new StringBuilder();
                        c2 = 2;
                        c = 0;
                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("hєѕ9>?Pњћ?DEVѠ", (char) 6, (char) 0), String.class, cls, cls, cls).invoke(null, "WcS", (char) 190, (char) 211, (char) 3));
                        sb2.append(str4);
                        endDate = alias2.setSubject(new X500Principal(sb2.toString())).setSerialNumber(bigInteger).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime());
                        endDate.setKeyType(str);
                        if (z) {
                            endDate.setEncryptionRequired();
                        }
                        KeyPairGenerator keyPairGenerator2 = KeyPairGenerator.getInstance(str, str2);
                        i3 = f2107b04480448;
                        if (((f2104b0448044804480448 + i3) * i3) % f2112b0448 != f2110b04480448) {
                            f2107b04480448 = 91;
                            f2110b04480448 = m6689b042F042F042F();
                        }
                        keyPairGenerator2.initialize(endDate.build());
                        return keyPairGenerator2.generateKeyPair();
                    }
                }
                return null;
            } catch (Exception e16) {
                throw e16;
            }
        } catch (Exception e17) {
            throw e17;
        }
    }

    /* JADX INFO: renamed from: bЯЯ042FЯ042FЯ042F, reason: contains not printable characters */
    public static kkmkmm m6694b042F042F042F(kkxkxx.kkkxxx kkkxxxVar, mmkkmm mmkkmmVar, String str, String str2, String str3, byte[] bArr, StrongAuth.StrongAuthCallback strongAuthCallback) {
        if (mmkkmmVar != mmkkmm.THM_USER_PRESENCE) {
            return mmkkmmVar == mmkkmm.THM_DEVICE_PRESENCE ? m6690b042F042F042F(kkkxxxVar, str3, str, str2, bArr, mmkkmmVar, strongAuthCallback) : m6680b042F042F042F042F(mkmkmm.MISSING_FUNCTION, null);
        }
        int iM6689b042F042F042F = m6689b042F042F042F();
        int i = f2104b0448044804480448;
        int i2 = iM6689b042F042F042F * (iM6689b042F042F042F + i);
        int i3 = f2112b0448;
        if (i2 % i3 != 0) {
            int i4 = f2107b04480448;
            if (((i + i4) * i4) % i3 != m6685b042F042F042F()) {
                f2107b04480448 = m6689b042F042F042F();
                f2110b04480448 = m6689b042F042F042F();
            }
            f2107b04480448 = m6689b042F042F042F();
            f2110b04480448 = m6689b042F042F042F();
        }
        return m6695b042F042F(kkkxxxVar, str3, str, str2, bArr, mmkkmmVar, strongAuthCallback);
    }

    /* JADX INFO: renamed from: bЯЯ042FЯЯЯ042F, reason: contains not printable characters */
    private static kkmkmm m6695b042F042F(kkxkxx.kkkxxx kkkxxxVar, String str, String str2, String str3, byte[] bArr, mmkkmm mmkkmmVar, StrongAuth.StrongAuthCallback strongAuthCallback) throws Throwable {
        mkmkmm mkmkmmVar;
        StrongAuth.AuthenticationStatus authenticationStatusM6684b042F042F042F = m6684b042F042F042F(kkkxxxVar.f1802b041B041B041B, str2, str3, strongAuthCallback);
        StrongAuth.AuthenticationStatus authenticationStatus = StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_NOT_POSSIBLE;
        Class cls = Character.TYPE;
        if (authenticationStatusM6684b042F042F042F == authenticationStatus) {
            try {
                kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0011ϻϺ[^]lϵϴUXWfϯ", 'Q', (char) 2), String.class, cls, cls, cls).invoke(null, "m\u000e}\bk\u00064Ysz|\u0005\u0001rF+K~|oksxlebthmk\u001cdm\u0019gebn\u0014Yac\u00100>6\f\u001d\u001b\u0014", (char) 216, (char) 139, (char) 2));
                int i = 4;
                while (true) {
                    try {
                        i /= 0;
                    } catch (Exception unused) {
                        f2107b04480448 = 36;
                        mkmkmmVar = mkmkmm.NOT_SUPPORTED;
                    }
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } else if (authenticationStatusM6684b042F042F042F == StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_CANCELLED) {
            String str4 = f2109b04480448;
            int i2 = f2107b04480448;
            if ((i2 * (m6679b042F042F042F042F() + i2)) % f2112b0448 != 0) {
                f2107b04480448 = 69;
                f2110b04480448 = m6689b042F042F042F();
            }
            try {
                kkmkkk.i(str4, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Qлк\u001c\u001f\u001e-ед\u0016\u0019\u0018'Я", AbstractJsonLexerKt.COMMA, (char) 27, (char) 1), String.class, cls, cls, cls).invoke(null, "8ZLX>Z\u000b2NW[ecW-\u0014Ji\\j\u0019]\\j`cklff#ezzomw~ton\u0003x\u007f\u007f", Character.valueOf(Typography.degree), (char) 178, (char) 3));
                mkmkmmVar = mkmkmm.STEPUP_CANCELLED;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        } else if (authenticationStatusM6684b042F042F042F != StrongAuth.AuthenticationStatus.THM_STRONG_AUTH_OK) {
            try {
                kkmkkk.i(f2109b04480448, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0002תQVWhׯװױX]^o\u05f6", (char) 206, (char) 1), String.class, cls, cls).invoke(null, "Y{my_{,Sox|\u0007\u0005xN5k\u000b}\f:\u007f\u0006\u0002\rF\u0015A\u0013\u0016\u0014\t\f\r\rI\"\u0015!\u0016N\u0011&&\u001b\u0019#* \u001b\u001a.$++", (char) 133, (char) 0));
                mkmkmmVar = mkmkmm.STEPUP_FAILED;
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        } else {
            kmmkmm kmmkmmVarM6688b042F042F042F042F = m6688b042F042F042F042F(str);
            if (kmmkmmVarM6688b042F042F042F042F != null) {
                return m6681b042F042F042F042F(str3, bArr, mmkkmmVar, kmmkmmVarM6688b042F042F042F042F);
            }
            mkmkmmVar = mkmkmm.CONTEXT_NOT_FOUND;
        }
        return m6680b042F042F042F042F(mkmkmmVar, null);
    }

    /* JADX INFO: renamed from: bЯЯЯ042FЯЯ042F, reason: contains not printable characters */
    public static int m6696b042F042F() {
        return 2;
    }

    /* JADX INFO: renamed from: bЯЯЯЯ042FЯ042F, reason: contains not printable characters */
    private static kkmkmm m6697b042F042F(final kkxkxx.kkkxxx kkkxxxVar, final String str, String str2, byte[] bArr, mmkkmm mmkkmmVar) throws Exception {
        if (kkkmmm.isAvailable(kkkxxxVar)) {
            PrivateKey privateKey = kkkmmm.f1551b0448044804480448;
            return privateKey == null ? m6680b042F042F042F042F(mkmkmm.CONTEXT_NOT_FOUND, null) : m6681b042F042F042F042F(str2, bArr, mmkkmmVar, new kmmkmm(privateKey, BigInteger.valueOf(kkkmmm.f1546b0448044804480448), m6678b042F042F042F042F042F(str)));
        }
        if (kmmkkk.m6567b041D041D041D041D().m6602b041D041D041D041D()) {
            mmmkmm mmmkmmVar = new mmmkmm() { // from class: com.threatmetrix.TrustDefender.mkkkmm.1

                /* JADX INFO: renamed from: b044804480448ш0448ш, reason: contains not printable characters */
                public static int f2113b0448044804480448 = 1;

                /* JADX INFO: renamed from: b0448ш0448ш0448ш, reason: contains not printable characters */
                public static int f2114b044804480448 = 38;

                /* JADX INFO: renamed from: bш04480448ш0448ш, reason: contains not printable characters */
                public static int f2115b044804480448 = 0;

                /* JADX INFO: renamed from: bшшш04480448ш, reason: contains not printable characters */
                public static int f2116b04480448 = 2;

                /* JADX INFO: renamed from: b042FЯ042FЯ042F042FЯ, reason: contains not printable characters */
                public static int m6698b042F042F042F042F() {
                    return 38;
                }

                /* JADX INFO: renamed from: bЯ042F042FЯ042F042FЯ, reason: contains not printable characters */
                public static int m6699b042F042F042F042F() {
                    return 0;
                }

                /* JADX INFO: renamed from: bЯЯ042FЯ042F042FЯ, reason: contains not printable characters */
                public static int m6700b042F042F042F() {
                    return 1;
                }

                @Override // com.threatmetrix.TrustDefender.mkkkmm.mmmkmm
                public byte[] getOid() {
                    byte[] bArr2 = kkxkkk.f1762b041004100410;
                    if (((f2114b044804480448 + m6700b042F042F042F()) * f2114b044804480448) % f2116b04480448 != m6699b042F042F042F042F()) {
                        f2114b044804480448 = m6698b042F042F042F042F();
                        f2115b044804480448 = m6698b042F042F042F042F();
                    }
                    return bArr2;
                }

                @Override // com.threatmetrix.TrustDefender.mkkkmm.mmmkmm
                public BigInteger getSerialNumber() {
                    BigInteger bigInteger = BigInteger.ZERO;
                    int i = f2114b044804480448;
                    if ((i * (f2113b0448044804480448 + i)) % f2116b04480448 != 0) {
                        int iM6698b042F042F042F042F = m6698b042F042F042F042F();
                        f2114b044804480448 = iM6698b042F042F042F042F;
                        f2115b044804480448 = 41;
                        if (((f2113b0448044804480448 + iM6698b042F042F042F042F) * iM6698b042F042F042F042F) % f2116b04480448 != 41) {
                            f2114b044804480448 = m6698b042F042F042F042F();
                            f2115b044804480448 = m6698b042F042F042F042F();
                        }
                    }
                    return bigInteger;
                }

                @Override // com.threatmetrix.TrustDefender.mkkkmm.mmmkmm
                public byte[] getSubject() {
                    int i = f2114b044804480448;
                    if ((i * (f2113b0448044804480448 + i)) % f2116b04480448 != 0) {
                        f2114b044804480448 = m6698b042F042F042F042F();
                        f2115b044804480448 = 15;
                    }
                    String str3 = str;
                    int i2 = f2114b044804480448;
                    if ((i2 * (f2113b0448044804480448 + i2)) % f2116b04480448 != 0) {
                        f2114b044804480448 = m6698b042F042F042F042F();
                        f2115b044804480448 = 2;
                    }
                    return mkkkmm.m6682b042F042F042F(str3);
                }

                @Override // com.threatmetrix.TrustDefender.mkkkmm.mmmkmm
                public byte[] signData(byte[] bArr2) {
                    kmmkkk kmmkkkVarM6567b041D041D041D041D = kmmkkk.m6567b041D041D041D041D();
                    Context context = kkkxxxVar.f1802b041B041B041B;
                    int i = f2114b044804480448;
                    if (((f2113b0448044804480448 + i) * i) % f2116b04480448 != f2115b044804480448) {
                        f2114b044804480448 = m6698b042F042F042F042F();
                        int iM6698b042F042F042F042F = m6698b042F042F042F042F();
                        f2115b044804480448 = iM6698b042F042F042F042F;
                        int i2 = f2114b044804480448;
                        if (((f2113b0448044804480448 + i2) * i2) % f2116b04480448 != iM6698b042F042F042F042F) {
                            f2114b044804480448 = m6698b042F042F042F042F();
                            f2115b044804480448 = m6698b042F042F042F042F();
                        }
                    }
                    return kmmkkkVarM6567b041D041D041D041D.m6589b04190419(bArr2, context.getContentResolver());
                }
            };
            if (((f2107b04480448 + m6679b042F042F042F042F()) * f2107b04480448) % f2112b0448 != f2110b04480448) {
                f2107b04480448 = 98;
                f2110b04480448 = m6689b042F042F042F();
            }
            kkmkmm kkmkmmVarM6681b042F042F042F042F = m6681b042F042F042F042F(str2, bArr, mmkkmmVar, mmmkmmVar);
            int i = f2107b04480448;
            if ((i * (f2104b0448044804480448 + i)) % f2112b0448 != 0) {
                f2107b04480448 = 40;
                f2110b04480448 = 82;
            }
            return kkmkmmVarM6681b042F042F042F042F;
        }
        try {
            PrivateKey privateKey2 = mkkmkm.f2148b044504450445;
            return privateKey2 == null ? m6680b042F042F042F042F(mkmkmm.CONTEXT_NOT_FOUND, null) : m6681b042F042F042F042F(str2, bArr, mmkkmmVar, new kmmkmm(privateKey2, BigInteger.valueOf(mkkmkm.f2134b04450445044504450445), m6678b042F042F042F042F042F(str)));
        } catch (Throwable th) {
            String str3 = f2109b04480448;
            String strM6267b043704370437 = wjjjjj.m6267b043704370437("*ҕy~\u007f\u0011ҚқҜ\u0001\u0006\u0007\u0018ҡ", 'l', '%', (char) 0);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str3, (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls).invoke(null, "\u0018D4J:uGJH<GAJ}VIUJ\u0003WYXVVP\n40", 'E', (char) 4), th);
                return m6680b042F042F042F042F(mkmkmm.NOT_SUPPORTED, null);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }
}
