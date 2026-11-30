package com.threatmetrix.TrustDefender;

import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: loaded from: classes6.dex */
public class xkkkkk {

    /* JADX INFO: renamed from: b04100410А0410АА, reason: contains not printable characters */
    public static int f2343b041004100410 = 1;

    /* JADX INFO: renamed from: b0410А04100410АА, reason: contains not printable characters */
    public static int f2344b041004100410 = 94;

    /* JADX INFO: renamed from: b0410АА0410АА, reason: contains not printable characters */
    private static final String f2345b04100410;

    /* JADX INFO: renamed from: bА0410А0410АА, reason: contains not printable characters */
    public static int f2346b04100410 = 0;

    /* JADX INFO: renamed from: bАА04100410АА, reason: contains not printable characters */
    public static int f2347b04100410 = 2;

    /* JADX INFO: renamed from: com.threatmetrix.TrustDefender.xkkkkk$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: b0410041004100410АА, reason: contains not printable characters */
        public static int f2348b0410041004100410 = 0;

        /* JADX INFO: renamed from: bА041004100410АА, reason: contains not printable characters */
        public static final /* synthetic */ int[] f2349b041004100410;

        /* JADX INFO: renamed from: bАААА0410А, reason: contains not printable characters */
        public static int f2350b0410 = 2;

        static {
            int i;
            int[] iArr = new int[xxkkkk.values().length];
            f2349b041004100410 = iArr;
            try {
                try {
                    iArr[xxkkkk.MD5.ordinal()] = 1;
                    while (true) {
                        i /= 0;
                    }
                } catch (NoSuchFieldError unused) {
                }
                f2349b041004100410[xxkkkk.SHA256.ordinal()] = 2;
                i = 0;
            } catch (Exception | NoSuchFieldError unused2) {
            }
        }

        /* JADX INFO: renamed from: b04380438ии0438и, reason: contains not printable characters */
        public static int m6881b043804380438() {
            return 1;
        }

        /* JADX INFO: renamed from: bии0438и0438и, reason: contains not printable characters */
        public static int m6882b04380438() {
            return 93;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class xxkkkk {
        public static final xxkkkk MD5;
        public static final xxkkkk SHA256;

        /* JADX INFO: renamed from: b04100410АА0410А, reason: contains not printable characters */
        private static final /* synthetic */ xxkkkk[] f2351b041004100410;

        /* JADX INFO: renamed from: b0410ААА0410А, reason: contains not printable characters */
        public int f2352b04100410;

        /* JADX INFO: renamed from: bА0410АА0410А, reason: contains not printable characters */
        public String f2353b04100410;

        static {
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("3ԝԞ\u0004\t\n\u001bԣԤ\n\u000f\u0010!ԩ", (char) 207, (char) 0);
            Class cls = Character.TYPE;
            try {
                try {
                    xxkkkk xxkkkkVar = new xxkkkk((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "\u001d\u0015\u0007", '2', (char) 225, (char) 0), 0, 0, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("1ʞʝ{~}\rʘʗuxw\u0007ʒ", Typography.times, (char) 5), String.class, cls, cls, cls).invoke(null, "\u0006{k", (char) 5, (char) 188, (char) 1));
                    if (((m6883b0438043804380438() + m6886b04380438()) * m6883b0438043804380438()) % m6885b043804380438() != m6884b043804380438()) {
                        int iM6883b0438043804380438 = ((m6883b0438043804380438() + m6886b04380438()) * m6883b0438043804380438()) % m6885b043804380438();
                        m6884b043804380438();
                    }
                    MD5 = xxkkkkVar;
                    try {
                        try {
                            xxkkkk xxkkkkVar2 = new xxkkkk((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("2Ο\u0002\u0007\b\u0019ΤΥΦ\t\u000e\u000f Ϋ", '2', (char) 225, (char) 0), String.class, cls, cls).invoke(null, "$\u001a\u0014\u0006\n\f", (char) 207, (char) 0), 1, 1, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u001bԃfihwӾӽӼ_bapӷ", (char) 5, (char) 188, (char) 1), String.class, cls, cls).invoke(null, "\"\u0016\u000ex|~~", Character.valueOf(Typography.times), (char) 5));
                            SHA256 = xxkkkkVar2;
                            f2351b041004100410 = new xxkkkk[]{xxkkkkVar, xxkkkkVar2};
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
        }

        private xxkkkk(String str, int i, int i2, String str2) {
            super(str, i);
            this.f2352b04100410 = i2;
            this.f2353b04100410 = str2;
        }

        /* JADX INFO: renamed from: b043804380438и0438и, reason: contains not printable characters */
        public static int m6883b0438043804380438() {
            return 77;
        }

        /* JADX INFO: renamed from: b0438и0438и0438и, reason: contains not printable characters */
        public static int m6884b043804380438() {
            return 0;
        }

        /* JADX INFO: renamed from: bи04380438и0438и, reason: contains not printable characters */
        public static int m6885b043804380438() {
            return 2;
        }

        /* JADX INFO: renamed from: bиии04380438и, reason: contains not printable characters */
        public static int m6886b04380438() {
            return 1;
        }

        public static xxkkkk valueOf(String str) {
            xxkkkk xxkkkkVar = (xxkkkk) Enum.valueOf(xxkkkk.class, str);
            int iM6883b0438043804380438 = ((m6883b0438043804380438() + m6886b04380438()) * m6883b0438043804380438()) % m6885b043804380438();
            m6884b043804380438();
            return xxkkkkVar;
        }

        public static xxkkkk[] values() {
            return (xxkkkk[]) f2351b041004100410.clone();
        }
    }

    static {
        String strM6355b041D041D041D = kkmkkk.m6355b041D041D041D(xkkkkk.class);
        int i = f2344b041004100410;
        int i2 = f2343b041004100410;
        int i3 = (i + i2) * i;
        int i4 = f2347b04100410;
        if ((i * (i2 + i)) % i4 != 0) {
            f2344b041004100410 = m6878b043804380438();
            f2346b04100410 = m6878b043804380438();
        }
        if (i3 % i4 != f2346b04100410) {
            f2344b041004100410 = m6878b043804380438();
            f2346b04100410 = m6878b043804380438();
        }
        f2345b04100410 = strM6355b041D041D041D;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        throw null;
     */
    /* JADX INFO: renamed from: b04380438и04380438и, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static MessageDigest m6877b0438043804380438(String str) throws Exception {
        try {
            throw null;
        } catch (Exception unused) {
            if (!kmmkkk.m6567b041D041D041D041D().m6602b041D041D041D041D()) {
                try {
                    try {
                        return MessageDigest.getInstance(str);
                    } catch (NoSuchAlgorithmException e) {
                        String str2 = f2345b04100410;
                        StringBuilder sb = new StringBuilder();
                        sb.append(str);
                        String strM6266b043704370437 = wjjjjj.m6266b043704370437("?Ϊ\u000b\u000e\r\u001cΥΤΣ\u0004\u0007\u0006\u0015Ξ", '6', (char) 3);
                        Class cls = Character.TYPE;
                        try {
                            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "|@DA>KKu;5<>64", '6', (char) 3));
                            kkmkkk.mkmkkk.e(str2, sb.toString(), (Throwable) e);
                            while (true) {
                                try {
                                    int[] iArr = new int[-1];
                                } catch (Exception unused2) {
                                    int i = 2;
                                    while (true) {
                                        try {
                                            try {
                                                i /= 0;
                                            } catch (Exception unused3) {
                                                throw null;
                                            }
                                        } catch (Exception unused4) {
                                            return null;
                                        }
                                    }
                                }
                            }
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                } catch (Exception e3) {
                    throw e3;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: b0438ии04380438и, reason: contains not printable characters */
    public static int m6878b043804380438() {
        return 69;
    }

    /* JADX INFO: renamed from: bи0438и04380438и, reason: contains not printable characters */
    public static String m6879b043804380438(kkxkxx.kkkxxx kkkxxxVar, xxkkkk xxkkkkVar) throws InterruptedException {
        String strM6520b04130413 = kkxkxx.m6520b04130413(kkkxxxVar);
        String str = f2345b04100410;
        int i = f2344b041004100410;
        if (((f2343b041004100410 + i) * i) % f2347b04100410 != f2346b04100410) {
            f2344b041004100410 = m6878b043804380438();
            f2346b04100410 = 34;
        }
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u0001ŰLON]ūŪũEHGVŤ", (char) 244, (char) 3);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u0012\r\u0012\u000e}~\\\u0001\tO4", (char) 244, (char) 3));
            sb.append(strM6520b04130413);
            kkmkkk.i(str, sb.toString());
            int iM6878b043804380438 = m6878b043804380438();
            if ((iM6878b043804380438 * (f2343b041004100410 + iM6878b043804380438)) % f2347b04100410 != 0) {
                f2344b041004100410 = 50;
                f2346b04100410 = 72;
            }
            if (mkmmkm.m6766b042F042F042F(strM6520b04130413)) {
                return m6880b043804380438(strM6520b04130413, xxkkkkVar);
            }
            return null;
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: bии043804380438и, reason: contains not printable characters */
    private static String m6880b043804380438(String str, xxkkkk xxkkkkVar) throws Exception {
        String str2;
        char c;
        char c2;
        String strReplace;
        if (kmmkkk.m6567b041D041D041D041D().m6602b041D041D041D041D()) {
            return kmmkkk.m6567b041D041D041D041D().m6586b041D041D041D041D(str, xxkkkkVar);
        }
        String str3 = f2345b04100410;
        int i = f2344b041004100410;
        if ((i * (f2343b041004100410 + i)) % f2347b04100410 != 0) {
            f2344b041004100410 = m6878b043804380438();
            f2346b04100410 = 29;
        }
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("Zˇˆ%('6ˁˀ\u001f\"!0ʻ", (char) 255, (char) 134, (char) 2);
        Class cls = Character.TYPE;
        try {
            try {
                kkmkkk.mkmkkk.d(str3, (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "\u001f9CB>B:q3129l@:i6)5',)'a$/##\\\"*,X \u0018)\u001d\u001d!\u0019", '/', (char) 135, (char) 1));
                try {
                    FileInputStream fileInputStream = new FileInputStream(str);
                    MessageDigest messageDigestM6877b0438043804380438 = m6877b0438043804380438(xxkkkkVar.f2353b04100410);
                    char c3 = 'A';
                    try {
                        if (AnonymousClass1.f2349b041004100410[xxkkkkVar.ordinal()] != 1) {
                            try {
                                str2 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(";Ҥ\u0007\n\t\u0018ҟҞҝ\u007f\u0003\u0002\u0011Ҙ", '/', (char) 135, (char) 1), String.class, cls, cls).invoke(null, "\u0019)&d", (char) 131, (char) 3);
                            } catch (InvocationTargetException e) {
                                throw e.getCause();
                            }
                        } else {
                            try {
                                str2 = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("DЮЭ\u000f\u0012\u0011 ШЧ\t\f\u000b\u001aТ", 'A', '#', (char) 1), String.class, cls, cls, cls).invoke(null, "N[Y\u001a", Character.valueOf(AbstractJsonLexerKt.STRING_ESC), (char) 6, (char) 1);
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        }
                        if (messageDigestM6877b0438043804380438 == null) {
                            return null;
                        }
                        byte[] bArr = new byte[8192];
                        try {
                            try {
                                while (true) {
                                    c = c3;
                                    try {
                                        try {
                                            int i2 = fileInputStream.read(bArr);
                                            c2 = 129;
                                            if (i2 <= 0) {
                                                break;
                                            }
                                            try {
                                                messageDigestM6877b0438043804380438.update(bArr, 0, i2);
                                                c3 = c;
                                            } catch (IOException e3) {
                                                e = e3;
                                            }
                                            e = e3;
                                        } catch (Throwable th) {
                                            try {
                                                fileInputStream.close();
                                                throw th;
                                            } catch (IOException e4) {
                                                try {
                                                    kkmkkk.mkmkkk.e(f2345b04100410, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Mʺʹ\u0018\u001b\u001a)ʴʳ\u0012\u0015\u0014#ʮ", (char) 201, (char) 5), String.class, cls, cls, cls).invoke(null, "=oYZdg[`^\u000f][\fNVX[PTL\u00040&\u0016\u007fHLMQOyLLI;6A", (char) 255, (char) 134, (char) 2), (Throwable) e4);
                                                    throw th;
                                                } catch (InvocationTargetException e5) {
                                                    throw e5.getCause();
                                                }
                                            }
                                        }
                                    } catch (IOException e6) {
                                        e = e6;
                                        c2 = 129;
                                    }
                                    try {
                                        kkmkkk.mkmkkk.e(f2345b04100410, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("V˃˂!$#2ʽʼ\u001b\u001e\u001d,ʷ", (char) 131, (char) 3), String.class, cls, cls, cls).invoke(null, "IcWYd^\u001aok\u001dnqodgvw%lptn*q{\u007f.wq\u0005z|\u0003|", Character.valueOf(c2), 'q', (char) 3), (Throwable) e);
                                        try {
                                            fileInputStream.close();
                                        } catch (IOException e7) {
                                            try {
                                                kkmkkk.mkmkkk.e(f2345b04100410, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Cή\u000f\u0012\u0011 ΩΨΧ\b\u000b\n\u0019\u03a2", 'O', (char) 5), String.class, cls, cls).invoke(null, "0bLMWZNSQ\u0002PN~AIKNCG?v#\u0019\tr;?@DBl??<.)4", (char) 201, (char) 5), (Throwable) e7);
                                            } catch (InvocationTargetException e8) {
                                                throw e8.getCause();
                                            }
                                        }
                                        strReplace = null;
                                        String str4 = f2345b04100410;
                                        StringBuilder sb = new StringBuilder();
                                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("VՀ&+,=ՅՆՇ-23DՌ", c2, 'q', (char) 3), String.class, cls, cls).invoke(null, "(OS}\u0017{", 'O', (char) 5));
                                        sb.append(strReplace);
                                        kkmkkk.mkmkkk.d(str4, sb.toString());
                                        return strReplace;
                                    } catch (InvocationTargetException e9) {
                                        throw e9.getCause();
                                    }
                                }
                                fileInputStream.close();
                            } catch (IOException e10) {
                                try {
                                    kkmkkk.mkmkkk.e(f2345b04100410, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\f϶ϵVYXgϰϯPSRaϪ", AbstractJsonLexerKt.STRING_ESC, (char) 6, (char) 1), String.class, cls, cls, cls).invoke(null, "'YCDNQEJHxGEu8@BE:>6m\u001a\u0010\u007fi267;9c663% +", Character.valueOf(c), '#', (char) 1), (Throwable) e10);
                                } catch (InvocationTargetException e11) {
                                    throw e11.getCause();
                                }
                            }
                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("VՀ&+,=ՅՆՇ-23DՌ", c2, 'q', (char) 3), String.class, cls, cls).invoke(null, "(OS}\u0017{", 'O', (char) 5));
                            sb.append(strReplace);
                            kkmkkk.mkmkkk.d(str4, sb.toString());
                            return strReplace;
                        } catch (InvocationTargetException e12) {
                            throw e12.getCause();
                        }
                        strReplace = String.format(str2, new BigInteger(1, messageDigestM6877b0438043804380438.digest()).toString(16)).replace(SafeJsonPrimitive.NULL_CHAR, '0');
                        if (((m6878b043804380438() + f2343b041004100410) * m6878b043804380438()) % f2347b04100410 != f2346b04100410) {
                            f2346b04100410 = 97;
                        }
                        String str5 = f2345b04100410;
                        StringBuilder sb2 = new StringBuilder();
                    } catch (Exception e13) {
                        throw e13;
                    }
                } catch (FileNotFoundException e14) {
                    try {
                        kkmkkk.mkmkkk.e(f2345b04100410, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("2Ԝ\u0002\u0007\b\u0019ԡԢԣ\t\u000e\u000f Ԩ", 'g', (char) 1), String.class, cls, cls).invoke(null, "\u0015I58DI?FFxQCEIC~GFVWMSM\u0007.RVP5[^ddDfeYVc", 'g', (char) 1), (Throwable) e14);
                        return null;
                    } catch (InvocationTargetException e15) {
                        throw e15.getCause();
                    }
                }
            } catch (InvocationTargetException e16) {
                throw e16.getCause();
            }
        } catch (Exception e17) {
            throw e17;
        }
    }
}
