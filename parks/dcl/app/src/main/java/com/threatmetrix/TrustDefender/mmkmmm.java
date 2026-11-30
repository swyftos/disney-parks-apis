package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.InterruptedIOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.zip.CRC32;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.text.Typography;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.IOUtils;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* JADX INFO: loaded from: classes6.dex */
public class mmkmmm {

    /* JADX INFO: renamed from: b04170417З04170417З, reason: contains not printable characters */
    public static int f2267b0417041704170417 = 2;

    /* JADX INFO: renamed from: b0417ЗЗ04170417З, reason: contains not printable characters */
    public static int f2268b041704170417 = 0;

    /* JADX INFO: renamed from: b0417ЗЗЗЗЗ, reason: contains not printable characters */
    private static final String f2269b0417 = kkmkkk.m6355b041D041D041D(mmkmmm.class);

    /* JADX INFO: renamed from: bЗ0417З04170417З, reason: contains not printable characters */
    public static int f2270b041704170417 = 1;

    /* JADX INFO: renamed from: bЗ0417ЗЗЗЗ, reason: contains not printable characters */
    public static final int f2271b0417 = 16;

    /* JADX INFO: renamed from: bЗЗЗ04170417З, reason: contains not printable characters */
    public static int f2272b04170417 = 40;

    /* JADX INFO: renamed from: b04170417ЗЗЗЗ, reason: contains not printable characters */
    public long f2278b04170417 = 0;

    /* JADX INFO: renamed from: bЗЗ0417ЗЗЗ, reason: contains not printable characters */
    public long f2291b0417 = 0;

    /* JADX INFO: renamed from: b0417З0417ЗЗЗ, reason: contains not printable characters */
    public String f2281b04170417 = "";

    /* JADX INFO: renamed from: bЗ04170417ЗЗЗ, reason: contains not printable characters */
    public final ArrayList<String> f2286b04170417 = new ArrayList<>();

    /* JADX INFO: renamed from: b041704170417ЗЗЗ, reason: contains not printable characters */
    public HashSet<String> f2275b041704170417 = null;

    /* JADX INFO: renamed from: bЗЗЗ0417ЗЗ, reason: contains not printable characters */
    public String f2292b0417 = "";

    /* JADX INFO: renamed from: b0417ЗЗ0417ЗЗ, reason: contains not printable characters */
    public int f2282b04170417 = 0;

    /* JADX INFO: renamed from: bЗ0417З0417ЗЗ, reason: contains not printable characters */
    public int f2287b04170417 = 0;

    /* JADX INFO: renamed from: b04170417З0417ЗЗ, reason: contains not printable characters */
    public int f2276b041704170417 = 60;

    /* JADX INFO: renamed from: bЗЗ04170417ЗЗ, reason: contains not printable characters */
    public int f2289b04170417 = 500;

    /* JADX INFO: renamed from: b0417З04170417ЗЗ, reason: contains not printable characters */
    public int f2279b041704170417 = 6;

    /* JADX INFO: renamed from: bЗ041704170417ЗЗ, reason: contains not printable characters */
    public int f2284b041704170417 = 65535;

    /* JADX INFO: renamed from: b0417041704170417ЗЗ, reason: contains not printable characters */
    public int f2273b0417041704170417 = 0;

    /* JADX INFO: renamed from: bЗЗЗЗ0417З, reason: contains not printable characters */
    public int f2293b0417 = 0;

    /* JADX INFO: renamed from: b0417ЗЗЗ0417З, reason: contains not printable characters */
    public int f2283b04170417 = 0;

    /* JADX INFO: renamed from: bЗ0417ЗЗ0417З, reason: contains not printable characters */
    public int f2288b04170417 = 0;

    /* JADX INFO: renamed from: b04170417ЗЗ0417З, reason: contains not printable characters */
    public short[] f2277b041704170417 = null;

    /* JADX INFO: renamed from: bЗЗ0417З0417З, reason: contains not printable characters */
    public String f2290b04170417 = "";

    /* JADX INFO: renamed from: b0417З0417З0417З, reason: contains not printable characters */
    public String f2280b041704170417 = "";

    /* JADX INFO: renamed from: bЗ04170417З0417З, reason: contains not printable characters */
    public String f2285b041704170417 = "";

    /* JADX INFO: renamed from: b041704170417З0417З, reason: contains not printable characters */
    public final ArrayList<String> f2274b0417041704170417 = new ArrayList<>();

    static {
        int i = f2272b04170417;
        if (((f2270b041704170417 + i) * i) % f2267b0417041704170417 != f2268b041704170417) {
            f2272b04170417 = 46;
            f2268b041704170417 = m6841b042F042F042F042F();
            int i2 = f2272b04170417;
            if ((i2 * (f2270b041704170417 + i2)) % f2267b0417041704170417 != 0) {
                f2272b04170417 = m6841b042F042F042F042F();
                f2268b041704170417 = m6841b042F042F042F042F();
            }
        }
    }

    /* JADX INFO: renamed from: b042F042F042F042FЯ042F042F, reason: contains not printable characters */
    private void m6839b042F042F042F042F042F042F(XmlPullParser xmlPullParser) throws Exception {
        int next = xmlPullParser.next();
        String name = "";
        while (next != 1) {
            Class cls = Character.TYPE;
            if (next == 0) {
                try {
                    kkmkkk.mkmkkk.w(f2269b0417, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u001cІgjixЁЀϿ`cbqϺ", 'w', '1', (char) 1), String.class, cls, cls).invoke(null, "Iqvnc\u001epp\\lm\u0018[eXi`W_d\u000fbNS\u000b_WM_VJGWGELX", Character.valueOf(Typography.half), (char) 5));
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } else if (next == 2) {
                name = xmlPullParser.getName();
            } else if (next == 3) {
                String name2 = xmlPullParser.getName();
                int i = f2272b04170417;
                if (((f2270b041704170417 + i) * i) % f2267b0417041704170417 != f2268b041704170417) {
                    f2272b04170417 = 32;
                    f2268b041704170417 = m6841b042F042F042F042F();
                }
                try {
                    if (name2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("e˒ˑ032Aˌˋ*-,;ˆ", Typography.half, (char) 5), String.class, cls, cls, cls).invoke(null, ".2", 'O', (char) 14, (char) 3))) {
                        return;
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } else if (next != 4) {
                String str = f2269b0417;
                StringBuilder sb = new StringBuilder();
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("@ҫ\u0010\u0015\u0016'ҰұҲ\u0017\u001c\u001d.ҷ", 'O', (char) 14, (char) 3), String.class, cls, cls).invoke(null, "\u000e6;3(b7/%7.\"\u001f/\u001f\u001dW\u001c,\u001a\"'Q%)\u001f\u0013fK", (char) 155, (char) 5));
                    sb.append(next);
                    kkmkkk.mkmkkk.d(str, sb.toString());
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } else {
                int i2 = f2272b04170417;
                if ((i2 * (f2270b041704170417 + i2)) % f2267b0417041704170417 != 0) {
                    f2272b04170417 = m6841b042F042F042F042F();
                    f2268b041704170417 = m6841b042F042F042F042F();
                }
                if (name != null) {
                    try {
                        if (name.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0017Ѓfkl}ЈЉЊmrs\u0005Џ", (char) 149, (char) 224, (char) 0), String.class, cls, cls).invoke(null, "\u000f", Character.valueOf(Typography.greater), (char) 0))) {
                            this.f2286b04170417.add(xmlPullParser.getText());
                        } else {
                            String str2 = f2269b0417;
                            StringBuilder sb2 = new StringBuilder();
                            try {
                                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("!Ҍpuv\bґҒғw|}\u000fҘ", Typography.greater, (char) 0), String.class, cls, cls).invoke(null, "\\\u0005\n\u0002v1\u0005pu-ozx}muz%yqgypdaqa_fr2\u0017", Character.valueOf(Typography.cent), (char) 3));
                                sb2.append(name);
                                kkmkkk.mkmkkk.w(str2, sb2.toString());
                            } catch (InvocationTargetException e4) {
                                throw e4.getCause();
                            }
                        }
                    } catch (InvocationTargetException e5) {
                        throw e5.getCause();
                    }
                }
            }
            next = xmlPullParser.next();
        }
    }

    /* JADX INFO: renamed from: b042F042F042FЯЯ042F042F, reason: contains not printable characters */
    public static String m6840b042F042F042F042F042F(InputStream inputStream, String str, String str2) throws Exception {
        if (inputStream == null || mkmmkm.m6774b042F042F042F(str) || mkmmkm.m6774b042F042F042F(str2)) {
            return null;
        }
        try {
            byte[] bArrDecodeBase64 = Base64.decodeBase64(IOUtils.toByteArray(IOUtils.buffer(inputStream)));
            if (bArrDecodeBase64 != null && bArrDecodeBase64.length >= 32) {
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrDecodeBase64.length - 16);
                ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(16);
                int iMin = Math.min(bArrDecodeBase64.length, 32);
                int i = 0;
                while (i < iMin) {
                    int i2 = f2272b04170417;
                    if (((f2270b041704170417 + i2) * i2) % f2267b0417041704170417 != f2268b041704170417) {
                        f2272b04170417 = 9;
                        f2268b041704170417 = 20;
                    }
                    byteBufferAllocate.put(bArrDecodeBase64[i]);
                    byteBufferAllocate2.put(bArrDecodeBase64[i + 1]);
                    i += 2;
                }
                while (i < bArrDecodeBase64.length) {
                    byteBufferAllocate.put(bArrDecodeBase64[i]);
                    i++;
                }
                byte[] bArrM6848b042F042F042F = m6848b042F042F042F(byteBufferAllocate2.array(), str, str2);
                int i3 = f2272b04170417;
                if ((i3 * (f2270b041704170417 + i3)) % f2267b0417041704170417 != 0) {
                    f2272b04170417 = m6841b042F042F042F042F();
                    f2268b041704170417 = m6841b042F042F042F042F();
                }
                byte[] bArrM6846b042F042F042F042F = m6846b042F042F042F042F(byteBufferAllocate.array(), bArrM6848b042F042F042F);
                if (bArrM6846b042F042F042F042F == null) {
                    return null;
                }
                return new String(bArrM6846b042F042F042F042F, StandardCharsets.UTF_8);
            }
            return null;
        } catch (IOException | IllegalArgumentException e) {
            String str3 = f2269b0417;
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("uѡEJK\\ѦѧѨLQRcѭ", (char) 19, (char) 0);
            Class cls = Character.TYPE;
            try {
                kkmkkk.mkmkkk.e(str3, (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, ":\\g[`po`_se!Guvtx", '\'', (char) 4), e);
                return null;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: b042F042FЯЯЯ042F042F, reason: contains not printable characters */
    public static int m6841b042F042F042F042F() {
        return 62;
    }

    /* JADX INFO: renamed from: b042FЯ042F042FЯ042F042F, reason: contains not printable characters */
    private void m6842b042F042F042F042F042F(XmlPullParser xmlPullParser) throws Exception {
        int next = xmlPullParser.next();
        int i = f2272b04170417;
        if ((i * (m6843b042F042F042F042F() + i)) % f2267b0417041704170417 != 0) {
            f2272b04170417 = 9;
            f2268b041704170417 = 11;
        }
        String name = "";
        while (next != 1) {
            Class cls = Character.TYPE;
            if (next == 0) {
                try {
                    kkmkkk.mkmkkk.w(f2269b0417, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ΞΝ}\u0001\u007f\u000fΘΗwzy\tΒ", 'W', (char) 5), String.class, cls, cls, cls).invoke(null, "8bicZ\u0017km[mp\u001dbncvohry&{ip*\u0001zr\u0007\u007fut\u0007xx\u0002\u0010", (char) 243, (char) 130, (char) 0));
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                } catch (Exception e2) {
                    throw e2;
                }
            } else if (next == 2) {
                name = xmlPullParser.getName();
            } else if (next == 3) {
                try {
                    boolean zEquals = xmlPullParser.getName().equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("xɦɥCFETɠɟ=@?Nɚ", Typography.cent, (char) 3), String.class, cls, cls, cls).invoke(null, "S\\", (char) 188, 'P', (char) 3));
                    int i2 = f2272b04170417;
                    if ((i2 * (f2270b041704170417 + i2)) % f2267b0417041704170417 != 0) {
                        f2272b04170417 = 88;
                        f2268b041704170417 = m6841b042F042F042F042F();
                    }
                    if (zEquals) {
                        return;
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } else if (next != 4) {
                String str = f2269b0417;
                StringBuilder sb = new StringBuilder();
                try {
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("TҿӀ%*+<Ӆӆ+01BӋ", (char) 243, (char) 130, (char) 0), String.class, cls, cls, cls).invoke(null, "}&+#\u0018R'\u001f\u0015'\u001e\u0012\u000f\u001f\u000f\rG\f\u001c\n\u0012\u0017A\u0015\u0019\u000f\u0003V;", (char) 3, (char) 196, (char) 2));
                        sb.append(next);
                        kkmkkk.i(str, sb.toString());
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                } catch (Exception e5) {
                    throw e5;
                }
            } else if (name != null) {
                try {
                    if (name.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("*̖uxw\u0007̑̐̏nqp\u007f̊", (char) 155, (char) 5), String.class, cls, cls).invoke(null, "\u001e", 'W', (char) 5))) {
                        this.f2274b0417041704170417.add(xmlPullParser.getText());
                    } else {
                        String str2 = f2269b0417;
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("p՚@EFW՟ՠաGLM^զ", (char) 188, 'P', (char) 3), String.class, cls, cls).invoke(null, "\u0016@GA8tJ8?x=JJQCMT\u0001WQI]VLK]OOXf(\u000f", (char) 206, (char) 0));
                            sb2.append(name);
                            kkmkkk.mkmkkk.w(str2, sb2.toString());
                        } catch (InvocationTargetException e6) {
                            throw e6.getCause();
                        }
                    }
                } catch (InvocationTargetException e7) {
                    throw e7.getCause();
                }
            }
            next = xmlPullParser.next();
        }
    }

    /* JADX INFO: renamed from: b042FЯ042FЯЯ042F042F, reason: contains not printable characters */
    public static int m6843b042F042F042F042F() {
        return 1;
    }

    /* JADX INFO: renamed from: b042FЯЯ042FЯ042F042F, reason: contains not printable characters */
    private static int m6844b042F042F042F042F(byte[] bArr, byte[] bArr2) throws Throwable {
        try {
            throw null;
        } catch (Exception unused) {
            f2272b04170417 = 1;
            if (bArr != null && bArr2 != null) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byteArrayOutputStream.write(bArr);
                byteArrayOutputStream.write(bArr2);
                CRC32 crc32 = new CRC32();
                crc32.update(byteArrayOutputStream.toByteArray());
                return (int) crc32.getValue();
            }
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("OҺһ %&7ӀӁ&+,=ӆ", Typography.dollar, (char) 4);
            Class cls = Character.TYPE;
            try {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls, cls).invoke(null, "y\u001c\u001b\u0013\u0014\r\u0017I\n\u001a\u000e\u001b\u0012\t\u0011\u0016@\u0006\u000e\u0010<^l\\KI6\u0001y\r", Character.valueOf(Typography.amp), (char) 213, (char) 1));
                int i = f2272b04170417;
                if (((f2270b041704170417 + i) * i) % m6847b042F042F042F() == f2268b041704170417) {
                    throw illegalArgumentException;
                }
                f2272b04170417 = m6841b042F042F042F042F();
                f2268b041704170417 = 84;
                throw illegalArgumentException;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: bЯ042F042F042FЯ042F042F, reason: contains not printable characters */
    private void m6845b042F042F042F042F042F(XmlPullParser xmlPullParser) throws Exception {
        int i;
        int i2;
        int i3 = 1;
        int next = xmlPullParser.next();
        this.f2275b041704170417 = new HashSet<>();
        String name = "";
        while (next != i3) {
            Class cls = Character.TYPE;
            if (next != 0) {
                if (next == 2) {
                    i2 = i3;
                    name = xmlPullParser.getName();
                } else if (next != 3) {
                    if (next != 4) {
                        String str = f2269b0417;
                        StringBuilder sb = new StringBuilder();
                        try {
                            try {
                                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Vрп!$#2кй\u001b\u001e\u001d,д", '\f', (char) 2), String.class, cls, cls, cls).invoke(null, "S{\u0001xm(|tj|sgdtdb\u001daq_gl\u0017jndX,\u0011", (char) 175, 'B', (char) 2));
                                sb.append(next);
                                kkmkkk.mkmkkk.d(str, sb.toString());
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    } else if (name != null) {
                        try {
                            if (name.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("vٟٞGLM^٤٥MRSd٪", Typography.degree, (char) 4), String.class, cls, cls, cls).invoke(null, "}", Character.valueOf(Typography.dollar), (char) 216, (char) 1))) {
                                int i4 = f2272b04170417;
                                if ((i4 * (m6843b042F042F042F042F() + i4)) % f2267b0417041704170417 != 0) {
                                    f2272b04170417 = m6841b042F042F042F042F();
                                    f2268b041704170417 = m6841b042F042F042F042F();
                                }
                                this.f2275b041704170417.add(xmlPullParser.getText());
                            } else {
                                String str2 = f2269b0417;
                                StringBuilder sb2 = new StringBuilder();
                                try {
                                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("j͖͕587F͐͏/21@͊", Matrix.MATRIX_TYPE_RANDOM_REGULAR, (char) 3), String.class, cls, cls, cls).invoke(null, "\u001cDIA6pD05l/:8=-5:d91'90$!1!\u001f&2qV", (char) 21, (char) 233, (char) 1));
                                    sb2.append(name);
                                    kkmkkk.mkmkkk.w(str2, sb2.toString());
                                } catch (InvocationTargetException e3) {
                                    throw e3.getCause();
                                }
                            }
                        } catch (InvocationTargetException e4) {
                            throw e4.getCause();
                        }
                    }
                    i = 1;
                } else {
                    i2 = 1;
                    try {
                        if (xmlPullParser.getName().equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0018ԀcfetӻӺӹ\\_^mӴ", Typography.dollar, (char) 216, (char) 1), String.class, cls, cls).invoke(null, "AJ", '\f', (char) 2))) {
                            if (((f2272b04170417 + m6843b042F042F042F042F()) * f2272b04170417) % f2267b0417041704170417 != f2268b041704170417) {
                                f2272b04170417 = 88;
                                f2268b041704170417 = m6841b042F042F042F042F();
                                return;
                            }
                            return;
                        }
                    } catch (InvocationTargetException e5) {
                        throw e5.getCause();
                    } catch (Exception e6) {
                        throw e6;
                    }
                }
                i = i2;
            } else {
                i = i3;
                try {
                    kkmkkk.mkmkkk.w(f2269b0417, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("[ك+01Bوىي278Iُ", Typography.section, (char) 4), String.class, cls, cls).invoke(null, "Nv{sh#uuaqr\u001d`j]ne\\di\u0014gSX\u0010d\\Rd[OL\\LJQ]", Character.valueOf(Matrix.MATRIX_TYPE_RANDOM_REGULAR), (char) 3));
                } catch (InvocationTargetException e7) {
                    throw e7.getCause();
                }
            }
            next = xmlPullParser.next();
            i3 = i;
        }
    }

    /* JADX INFO: renamed from: bЯ042F042FЯЯ042F042F, reason: contains not printable characters */
    private static byte[] m6846b042F042F042F042F(byte[] bArr, byte[] bArr2) throws Exception {
        Class cls = Character.TYPE;
        if (bArr != null) {
            int i = f2272b04170417;
            if (((f2270b041704170417 + i) * i) % f2267b0417041704170417 != f2268b041704170417) {
                f2272b04170417 = 50;
                f2268b041704170417 = 11;
            }
            if (bArr2 != null) {
                try {
                    try {
                        try {
                            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u007fϪKNM\\ϥϤϣDGFUϞ", '1', (char) 5), String.class, cls, cls).invoke(null, "^an", '1', (char) 5));
                            try {
                                try {
                                    Cipher cipher = Cipher.getInstance((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u000eϸY\\[jϳϲϱRUTcϬ", '*', (char) 5), String.class, cls, cls).invoke(null, ".3B\u001f446#EA:K.J\\`agmg", Character.valueOf(Typography.dollar), (char) 4));
                                    cipher.init(2, secretKeySpec, new IvParameterSpec(new byte[16]));
                                    return cipher.doFinal(bArr);
                                } catch (Exception e) {
                                    throw e;
                                }
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e4) {
                        int i2 = f2272b04170417;
                        if (((f2270b041704170417 + i2) * i2) % f2267b0417041704170417 != f2268b041704170417) {
                            f2272b04170417 = m6841b042F042F042F042F();
                            f2268b041704170417 = 28;
                        }
                        try {
                            kkmkkk.e(f2269b0417, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u007fϪKNM\\ϥϤϣDGFUϞ", '1', (char) 5), String.class, cls, cls).invoke(null, "wyx\t\u0011\t\u000e:\u0001\u000f\u0010\u000e\u0012ZA", (char) 19, (char) 0), e4);
                            return null;
                        } catch (InvocationTargetException e5) {
                            throw e5.getCause();
                        }
                    }
                } catch (Exception e6) {
                    throw e6;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bЯЯ042FЯЯ042F042F, reason: contains not printable characters */
    public static int m6847b042F042F042F() {
        return 2;
    }

    /* JADX INFO: renamed from: bЯЯЯ042FЯ042F042F, reason: contains not printable characters */
    private static byte[] m6848b042F042F042F(byte[] bArr, String str, String str2) throws IOException, IllegalArgumentException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
        Charset charset = StandardCharsets.UTF_8;
        byteBufferAllocate.putInt(m6844b042F042F042F042F(bArr, str2.getBytes(charset)));
        byteBufferAllocate.putInt(m6844b042F042F042F042F(bArr, str.getBytes(charset)));
        byteBufferAllocate.putInt(m6844b042F042F042F042F(str2.getBytes(charset), bArr));
        byteBufferAllocate.putInt(m6844b042F042F042F042F(str.getBytes(charset), bArr));
        int i = f2272b04170417;
        if (((f2270b041704170417 + i) * i) % f2267b0417041704170417 != f2268b041704170417) {
            f2272b04170417 = m6841b042F042F042F042F();
            f2268b041704170417 = 67;
        }
        return byteBufferAllocate.array();
    }

    /* JADX INFO: renamed from: bЯЯЯЯ042F042F042F, reason: contains not printable characters */
    private void m6849b042F042F042F(XmlPullParser xmlPullParser) throws Exception {
        int i = 4;
        ArrayList arrayList = new ArrayList();
        String name = "";
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                this.f2277b041704170417 = kmmkkk.m6567b041D041D041D041D().m6587b041D041D041D((String[]) arrayList.toArray(new String[0]));
                return;
            }
            Class cls = Character.TYPE;
            if (next == 0) {
                try {
                    kkmkkk.mkmkkk.w(f2269b0417, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\\ՆՇ-23DՌՍ389JՒ", Matrix.MATRIX_TYPE_ZERO, (char) 158, (char) 3), String.class, cls, cls, cls).invoke(null, "(PUMB|OO;KLv:D7H?6>CmA-2i>6,>5)&6&$+7", (char) 207, '2', (char) 1));
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } else if (next == 2) {
                name = xmlPullParser.getName();
                if (((m6841b042F042F042F042F() + f2270b041704170417) * m6841b042F042F042F042F()) % f2267b0417041704170417 != f2268b041704170417) {
                    f2272b04170417 = m6841b042F042F042F042F();
                    f2268b041704170417 = m6841b042F042F042F042F();
                }
            } else if (next == 3) {
                String name2 = xmlPullParser.getName();
                int i2 = f2272b04170417;
                if (((f2270b041704170417 + i2) * i2) % f2267b0417041704170417 != f2268b041704170417) {
                    f2272b04170417 = m6841b042F042F042F042F();
                    f2268b041704170417 = m6841b042F042F042F042F();
                }
                try {
                    if (name2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u000bͶ͵UXWfͰͯORQ`ͪ", 'k', (char) 5), String.class, cls, cls, cls).invoke(null, "JS", Character.valueOf(Matrix.MATRIX_TYPE_ZERO), (char) 158, (char) 3))) {
                        return;
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } else if (next != i) {
                String str = f2269b0417;
                StringBuilder sb = new StringBuilder();
                try {
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u001a΅ehgv\u0380Ϳ;^a`o\u0379", (char) 3, (char) 196, (char) 2), String.class, cls, cls).invoke(null, "Z\u0005\f\u0006|9\u0010\n\u0002\u0016\u000f\u0005\u0004\u0016\b\bD\u000b\u001d\r\u0017\u001eJ &\u001e\u0014iP", Character.valueOf(Typography.degree), (char) 4));
                        sb.append(next);
                        kkmkkk.i(str, sb.toString());
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                } catch (Exception e4) {
                    throw e4;
                }
            } else if (name != null) {
                try {
                    if (name.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Dίή\u000f\u0012\u0011 ΩΨ\t\f\u000b\u001aΣ", (char) 207, '2', (char) 1), String.class, cls, cls, cls).invoke(null, "B", (char) 192, '0', (char) 3))) {
                        String text = xmlPullParser.getText();
                        if (text.indexOf(46) < 0) {
                            StringBuilder sb2 = new StringBuilder();
                            try {
                                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("2Ԝ\u0002\u0007\b\u0019ԡԢԣ\t\u000e\u000f Ԩ", (char) 206, (char) 0), String.class, cls, cls).invoke(null, "\n\u0016\u000b\u0018\u0014\r\u0007O\u0011\u0005\u0011\u000b\u0006\u000f\u000e\u0003\b\u0006D", 'k', (char) 5));
                                sb2.append(text);
                                text = sb2.toString();
                            } catch (InvocationTargetException e5) {
                                throw e5.getCause();
                            }
                        }
                        arrayList.add(text);
                    } else {
                        String str2 = f2269b0417;
                        StringBuilder sb3 = new StringBuilder();
                        try {
                            try {
                                sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("TԾ$)*;ՃՄՅ+01BՊ", (char) 192, '0', (char) 3), String.class, cls, cls).invoke(null, "?ipja\u001esah\"fsszlv}*\u0001zr\u0007\u007fut\u0007xx\u0002\u0010Q8", Character.valueOf(Typography.section), (char) 4));
                                sb3.append(name);
                                kkmkkk.mkmkkk.d(str2, sb3.toString());
                            } catch (InvocationTargetException e6) {
                                throw e6.getCause();
                            }
                        } catch (Exception e7) {
                            throw e7;
                        }
                    }
                } catch (InvocationTargetException e8) {
                    throw e8.getCause();
                }
            } else {
                continue;
            }
            i = 4;
        }
    }

    /* JADX INFO: renamed from: b042F042FЯ042FЯ042F042F, reason: contains not printable characters */
    public void m6850b042F042F042F042F042F(InputStream inputStream) throws Exception {
        XmlPullParser xmlPullParser;
        Character ch;
        String str;
        String name;
        Class cls = Character.TYPE;
        Character ch2 = (char) 4;
        int i = 2;
        int i2 = 1;
        Character ch3 = (char) 0;
        try {
            if (inputStream == null) {
                return;
            }
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                    int i3 = 3;
                    xmlPullParserNewPullParser.setInput(new InputStreamReader(inputStream));
                    int eventType = xmlPullParserNewPullParser.getEventType();
                    String str2 = null;
                    while (eventType != i2) {
                        int i4 = f2272b04170417;
                        if ((i4 * (i4 + f2270b041704170417)) % f2267b0417041704170417 != 0) {
                            f2272b04170417 = 29;
                            f2268b041704170417 = i3;
                        }
                        if (eventType == i) {
                            ch3 = ch3;
                            XmlPullParser xmlPullParser2 = xmlPullParserNewPullParser;
                            Character ch4 = ch2;
                            try {
                                if (xmlPullParser2.getName().equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("qךכBGHYנסHMN_צ", (char) 198, (char) 1), String.class, cls, cls, cls).invoke(null, "<@", (char) 19, Character.valueOf(Typography.times), (char) 3))) {
                                    xmlPullParser = xmlPullParser2;
                                    m6839b042F042F042F042F042F042F(xmlPullParser);
                                    ch = ch4;
                                } else {
                                    xmlPullParser = xmlPullParser2;
                                    ch = ch4;
                                    try {
                                        if (xmlPullParser.getName().equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u000eϸY\\[jϳϲϱRUTcϬ", (char) 28, (char) 3), String.class, cls, cls).invoke(null, "{\u0003", (char) 28, (char) 3))) {
                                            m6849b042F042F042F(xmlPullParser);
                                        } else {
                                            str = str2;
                                            try {
                                                if (xmlPullParser.getName().equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("xѢѡCFETќћ=@?Nі", ';', 'Q', (char) 1), String.class, cls, cls, cls).invoke(null, "cl", ';', 'Q', (char) 1))) {
                                                    m6845b042F042F042F042F042F(xmlPullParser);
                                                    name = str;
                                                } else {
                                                    try {
                                                        if (xmlPullParser.getName().equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0005ϱϲUZ[lϷϸ[`arϽ", ';', (char) 152, (char) 0), String.class, cls, cls, cls).invoke(null, "!(", (char) 172, 'v', (char) 2))) {
                                                            m6842b042F042F042F042F042F(xmlPullParser);
                                                            name = str;
                                                        } else {
                                                            name = xmlPullParser.getName();
                                                        }
                                                    } catch (InvocationTargetException e) {
                                                        throw e.getCause();
                                                    }
                                                }
                                            } catch (InvocationTargetException e2) {
                                                throw e2.getCause();
                                            }
                                        }
                                    } catch (InvocationTargetException e3) {
                                        throw e3.getCause();
                                    }
                                }
                                str = str2;
                                name = str;
                            } catch (InvocationTargetException e4) {
                                throw e4.getCause();
                            }
                        } else if (eventType != i3) {
                            if (eventType == 4 && str2 != null) {
                                XmlPullParser xmlPullParser3 = xmlPullParserNewPullParser;
                                try {
                                    if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("8ТС\u0003\u0006\u0005\u0014МЛ|\u007f~\u000eЖ", (char) 21, (char) 5), String.class, cls, cls, cls).invoke(null, ">", '#', (char) 219, ch3))) {
                                        this.f2281b04170417 = xmlPullParser3.getText();
                                        ch3 = ch3;
                                        str = str2;
                                        xmlPullParser = xmlPullParser3;
                                        ch = ch2;
                                    } else {
                                        Character ch5 = ch2;
                                        try {
                                            if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(")Ζx}~\u0010ΛΜΝ\u007f\u0005\u0006\u0017\u03a2", '#', (char) 219, (char) 0), String.class, cls, cls).invoke(null, "=", (char) 18, (char) 2))) {
                                                long jLongValue = Long.valueOf(xmlPullParser3.getText()).longValue();
                                                int i5 = f2272b04170417;
                                                if (((f2270b041704170417 + i5) * i5) % f2267b0417041704170417 != f2268b041704170417) {
                                                    f2272b04170417 = m6841b042F042F042F042F();
                                                    f2268b041704170417 = 8;
                                                }
                                                this.f2278b04170417 = jLongValue;
                                            } else {
                                                try {
                                                    if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("~ͪͩILKZͤͣCFET͞", 'q', (char) 5), String.class, cls, cls, cls).invoke(null, "u", (char) 233, '9', ch3))) {
                                                        this.f2291b0417 = Long.valueOf(xmlPullParser3.getText()).longValue();
                                                    } else {
                                                        try {
                                                            if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("eӐ5:;LӕӖӗ<ABSӜ", (char) 249, 'w', (char) 0), String.class, cls, cls).invoke(null, "q}m\u007fr", (char) 247, (char) 5))) {
                                                                this.f2292b0417 = xmlPullParser3.getText();
                                                            } else {
                                                                try {
                                                                    if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Pк\u001c\u001f\u001e-едг\u0015\u0018\u0017&Ю", (char) 18, (char) 2), String.class, cls, cls).invoke(null, "H", (char) 130, (char) 3))) {
                                                                        this.f2282b04170417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                    } else {
                                                                        try {
                                                                            if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0014Ӿӿdij{Ԅԅjop\u0002Ԋ", (char) 233, '9', (char) 0), String.class, cls, cls, cls).invoke(null, "Q", (char) 249, 'w', ch3))) {
                                                                                this.f2290b04170417 = xmlPullParser3.getText();
                                                                            } else {
                                                                                try {
                                                                                    if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("pɞ<?>Məɘɗ587Fɒ", (char) 247, (char) 5), String.class, cls, cls).invoke(null, "b", (char) 198, (char) 1))) {
                                                                                        this.f2285b041704170417 = xmlPullParser3.getText();
                                                                                    } else {
                                                                                        try {
                                                                                            if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("8Ԡԟ\u0003\u0006\u0005\u0014Ԛԙ|\u007f~\u000eԔ", (char) 21, (char) 233, (char) 1), String.class, cls, cls, cls).invoke(null, "TP", (char) 23, (char) 149, ch3))) {
                                                                                                this.f2280b041704170417 = xmlPullParser3.getText();
                                                                                            } else {
                                                                                                try {
                                                                                                    if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("sӞCHIZӣӤӥJOPaӪ", 'H', (char) 1), String.class, cls, cls).invoke(null, "db", 'H', (char) 1))) {
                                                                                                        this.f2287b04170417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                                                    } else {
                                                                                                        try {
                                                                                                            if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("o͚͛:=<K͕͔476E͏", (char) 175, 'B', (char) 2), String.class, cls, cls, cls).invoke(null, "wgh", ';', (char) 152, ch3))) {
                                                                                                                this.f2276b041704170417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                                                            } else {
                                                                                                                try {
                                                                                                                    if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Yˆ%('6ˁˀʿ\u001e! /ʺ", (char) 130, (char) 3), String.class, cls, cls).invoke(null, "+\u0019\u001d", (char) 21, (char) 5))) {
                                                                                                                        int i6 = f2272b04170417;
                                                                                                                        if (((f2270b041704170417 + i6) * i6) % f2267b0417041704170417 != f2268b041704170417) {
                                                                                                                            f2272b04170417 = 4;
                                                                                                                            f2268b041704170417 = 85;
                                                                                                                        }
                                                                                                                        this.f2289b04170417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                                                                    } else {
                                                                                                                        try {
                                                                                                                            if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("cϐ389Jϕϖϗ:?@QϜ", (char) 23, (char) 149, (char) 0), String.class, cls, cls).invoke(null, "9)6", 'c', ch3))) {
                                                                                                                                this.f2279b041704170417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                                                                            } else {
                                                                                                                                try {
                                                                                                                                    if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("NԸ\u001e#$5ԽԾԿ%*+<Մ", (char) 19, Typography.times, (char) 3), String.class, cls, cls).invoke(null, "\u0006u\u0007\u0007", (char) 143, ch5))) {
                                                                                                                                        this.f2284b041704170417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                                                                                    } else {
                                                                                                                                        try {
                                                                                                                                            if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Fұ\u0016\u001b\u001c-ҶҷҸ\u001d\"#4ҽ", 'c', (char) 0), String.class, cls, cls).invoke(null, "\b\t\f", (char) 150, ch5))) {
                                                                                                                                                this.f2273b0417041704170417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                                                                                            } else {
                                                                                                                                                try {
                                                                                                                                                    if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0013\u05fbbghy\u0600\u0601\u0602ino\u0001؇", (char) 143, (char) 4), String.class, cls, cls).invoke(null, "89A", (char) 244, ch3))) {
                                                                                                                                                        this.f2293b0417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                                                                                                    } else {
                                                                                                                                                        ch3 = ch3;
                                                                                                                                                        try {
                                                                                                                                                            if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(">̪\n\r\f\u001b̥̤̣\u0003\u0006\u0005\u0014̞", (char) 172, 'v', (char) 2), String.class, cls, cls).invoke(null, "^]j", 'q', (char) 5))) {
                                                                                                                                                                this.f2283b04170417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                                                                                                            } else {
                                                                                                                                                                try {
                                                                                                                                                                    if (str2.equals((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("XՂ(-.?ՇՈՉ/45FՎ", (char) 244, (char) 0), String.class, cls, cls).invoke(null, "&%6", '^', (char) 3))) {
                                                                                                                                                                        this.f2288b04170417 = Integer.valueOf(xmlPullParser3.getText()).intValue();
                                                                                                                                                                    }
                                                                                                                                                                } catch (InvocationTargetException e5) {
                                                                                                                                                                    throw e5.getCause();
                                                                                                                                                                }
                                                                                                                                                            }
                                                                                                                                                        } catch (InvocationTargetException e6) {
                                                                                                                                                            throw e6.getCause();
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                    str = str2;
                                                                                                                                                    xmlPullParser = xmlPullParser3;
                                                                                                                                                    ch = ch5;
                                                                                                                                                } catch (InvocationTargetException e7) {
                                                                                                                                                    throw e7.getCause();
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        } catch (InvocationTargetException e8) {
                                                                                                                                            throw e8.getCause();
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                    ch3 = ch3;
                                                                                                                                    str = str2;
                                                                                                                                    xmlPullParser = xmlPullParser3;
                                                                                                                                    ch = ch5;
                                                                                                                                } catch (InvocationTargetException e9) {
                                                                                                                                    throw e9.getCause();
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } catch (InvocationTargetException e10) {
                                                                                                                            throw e10.getCause();
                                                                                                                        }
                                                                                                                    }
                                                                                                                } catch (InvocationTargetException e11) {
                                                                                                                    throw e11.getCause();
                                                                                                                }
                                                                                                            }
                                                                                                        } catch (InvocationTargetException e12) {
                                                                                                            throw e12.getCause();
                                                                                                        }
                                                                                                    }
                                                                                                } catch (InvocationTargetException e13) {
                                                                                                    throw e13.getCause();
                                                                                                }
                                                                                            }
                                                                                        } catch (InvocationTargetException e14) {
                                                                                            throw e14.getCause();
                                                                                        }
                                                                                    }
                                                                                } catch (InvocationTargetException e15) {
                                                                                    throw e15.getCause();
                                                                                }
                                                                            }
                                                                        } catch (InvocationTargetException e16) {
                                                                            throw e16.getCause();
                                                                        }
                                                                    }
                                                                } catch (InvocationTargetException e17) {
                                                                    throw e17.getCause();
                                                                }
                                                            }
                                                        } catch (InvocationTargetException e18) {
                                                            throw e18.getCause();
                                                        }
                                                    }
                                                } catch (InvocationTargetException e19) {
                                                    throw e19.getCause();
                                                }
                                            }
                                            str = str2;
                                            xmlPullParser = xmlPullParser3;
                                            ch = ch5;
                                            ch3 = ch3;
                                        } catch (InvocationTargetException e20) {
                                            throw e20.getCause();
                                        }
                                    }
                                } catch (InvocationTargetException e21) {
                                    throw e21.getCause();
                                }
                            } else {
                                xmlPullParser = xmlPullParserNewPullParser;
                                ch = ch2;
                                str = str2;
                            }
                            name = str;
                        } else {
                            ch3 = ch3;
                            xmlPullParser = xmlPullParserNewPullParser;
                            ch = ch2;
                            name = null;
                        }
                        xmlPullParserNewPullParser = xmlPullParser;
                        eventType = xmlPullParser.next();
                        str2 = name;
                        ch2 = ch;
                        ch3 = ch3;
                        i = 2;
                        i2 = 1;
                        i3 = 3;
                    }
                } catch (Exception e22) {
                    throw e22;
                }
            } catch (InterruptedIOException unused) {
                throw new InterruptedIOException();
            } catch (IOException e23) {
                try {
                    kkmkkk.mkmkkk.e(f2269b0417, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("F̲\u0012\u0015\u0014#̭̬̫\u000b\u000e\r\u001c̦", '^', (char) 3), String.class, cls, cls).invoke(null, "fk;_\f\u000b\u0007\t", '1', (char) 5), (Throwable) e23);
                } catch (InvocationTargetException e24) {
                    throw e24.getCause();
                }
            } catch (XmlPullParserException e25) {
                try {
                    kkmkkk.e(f2269b0417, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("(ؐw|}\u000fؕؖؗ~\u0004\u0005\u0016\u061c", (char) 150, (char) 4), String.class, cls, cls).invoke(null, "\u0004wuHw\b\u0018\u0018\tBf\u0013\u0012\u000e\u0010", '*', (char) 5), e25);
                } catch (InvocationTargetException e26) {
                    throw e26.getCause();
                }
            }
        } catch (Exception e27) {
            throw e27;
        }
    }

    /* JADX INFO: renamed from: bЯ042FЯ042FЯ042F042F, reason: contains not printable characters */
    public boolean m6851b042F042F042F042F() {
        String str = this.f2281b04170417;
        return (str == null || str.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: bЯЯ042F042FЯ042F042F, reason: contains not printable characters */
    public void m6852b042F042F042F042F(InputStream inputStream, String str, String str2) throws Exception {
        String strM6840b042F042F042F042F042F = m6840b042F042F042F042F042F(inputStream, str, str2);
        if (strM6840b042F042F042F042F042F != null) {
            m6850b042F042F042F042F042F(new ByteArrayInputStream(strM6840b042F042F042F042F042F.getBytes(StandardCharsets.UTF_8)));
        }
    }
}
