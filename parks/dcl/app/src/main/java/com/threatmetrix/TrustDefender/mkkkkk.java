package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes6.dex */
public class mkkkkk extends ddgdgg {

    /* JADX INFO: renamed from: b04220422ТТТТ, reason: contains not printable characters */
    public static int f2095b04220422 = 0;

    /* JADX INFO: renamed from: b0422ТТТТТ, reason: contains not printable characters */
    public static int f2096b0422 = 92;

    /* JADX INFO: renamed from: bЛ041BЛ041B041B041B, reason: contains not printable characters */
    private static final String f2097b041B041B041B041B;

    /* JADX INFO: renamed from: bТ0422ТТТТ, reason: contains not printable characters */
    public static int f2098b0422 = 1;

    /* JADX INFO: renamed from: bТТ0422ТТТ, reason: contains not printable characters */
    public static int f2099b0422 = 2;

    /* JADX INFO: renamed from: b041B041BЛ041B041B041B, reason: contains not printable characters */
    private URL f2100b041B041B041B041B041B;

    /* JADX INFO: renamed from: b041BЛ041B041B041B041B, reason: contains not printable characters */
    private int f2101b041B041B041B041B041B;

    /* JADX INFO: renamed from: bЛ041B041B041B041B041B, reason: contains not printable characters */
    private final ggddgg f2102b041B041B041B041B041B;

    /* JADX INFO: renamed from: bЛЛ041B041B041B041B, reason: contains not printable characters */
    private HttpURLConnection f2103b041B041B041B041B;

    static {
        String strM6355b041D041D041D = kkmkkk.m6355b041D041D041D(mkkkkk.class);
        int i = f2096b0422;
        if (((f2098b0422 + i) * i) % f2099b0422 != f2095b04220422) {
            f2096b0422 = m6675b0413041304130413();
            f2095b04220422 = m6675b0413041304130413();
        }
        f2097b041B041B041B041B = strM6355b041D041D041D;
    }

    public mkkkkk(kxxxxx kxxxxxVar, kkxxkk kkxxkkVar, List<String> list, List<String> list2, ggddgg ggddggVar) {
        super(kxxxxxVar, kkxxkkVar, list, list2);
        this.f2100b041B041B041B041B041B = null;
        this.f2103b041B041B041B041B = null;
        this.f2101b041B041B041B041B041B = -1;
        this.f2102b041B041B041B041B041B = ggddggVar;
    }

    /* JADX INFO: renamed from: b041304130413Г04130413, reason: contains not printable characters */
    public static int m6671b04130413041304130413() {
        return 0;
    }

    /* JADX INFO: renamed from: b0413Г0413Г04130413, reason: contains not printable characters */
    public static int m6672b0413041304130413() {
        return 2;
    }

    /* JADX INFO: renamed from: b0413ГГ041304130413, reason: contains not printable characters */
    private static byte[] m6673b0413041304130413(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length());
        if (((m6675b0413041304130413() + f2098b0422) * m6675b0413041304130413()) % f2099b0422 != f2095b04220422) {
            f2096b0422 = 7;
            f2095b04220422 = 92;
        }
        GZIPOutputStream gZIPOutputStream = null;
        try {
            GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream2.write(str.getBytes());
                gZIPOutputStream2.close();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                th = th;
                gZIPOutputStream = gZIPOutputStream2;
                if (gZIPOutputStream != null) {
                    gZIPOutputStream.close();
                    int i = f2096b0422;
                    if ((i * (f2098b0422 + i)) % f2099b0422 != 0) {
                        f2096b0422 = m6675b0413041304130413();
                        f2095b04220422 = 43;
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: b041DН041DННН, reason: contains not printable characters */
    private static String m6674b041D041D(kkkkxx kkkkxxVar) throws Exception {
        int i = f2096b0422;
        if ((i * (f2098b0422 + i)) % f2099b0422 != 0) {
            f2096b0422 = 28;
            f2095b04220422 = 85;
        }
        if (kkkkxxVar == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Map.Entry<String, String> entry : kkkkxxVar.entrySet()) {
            Class cls = Character.TYPE;
            if (z) {
                try {
                    throw null;
                } catch (Exception unused) {
                    f2096b0422 = 96;
                    z = false;
                }
            } else {
                try {
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("?Щ\u000b\u000e\r\u001cФУТ\u0004\u0007\u0006\u0015Н", '#', (char) 2), String.class, cls, cls).invoke(null, "'", '*', (char) 3));
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
            sb.append(mkmmkm.m6786b042F(entry.getKey()));
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("+Җҗ{\u0001\u0002\u0013Ҝҝ\u0002\u0007\b\u0019Ң", 'H', (char) 0), String.class, cls, cls, cls).invoke(null, "6", 'd', 'k', (char) 0));
                sb.append(mkmmkm.m6786b042F(entry.getValue()));
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: bГ04130413Г04130413, reason: contains not printable characters */
    public static int m6675b0413041304130413() {
        return 99;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:265:0x0580
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:143)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:58)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
        */
    /* JADX INFO: renamed from: bГГ0413041304130413, reason: contains not printable characters */
    private java.net.HttpURLConnection m6676b0413041304130413(java.lang.String r30, byte[] r31, boolean r32) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException {
        /*
            Method dump skipped, instruction units count: 2040
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.threatmetrix.TrustDefender.mkkkkk.m6676b0413041304130413(java.lang.String, byte[], boolean):java.net.HttpURLConnection");
    }

    /* JADX INFO: renamed from: bГГГ041304130413, reason: contains not printable characters */
    public static int m6677b041304130413() {
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: b04130413Г041304130413 */
    public long mo6071b04130413041304130413(String str) throws Throwable {
        long j;
        int i = f2096b0422;
        if (((f2098b0422 + i) * i) % f2099b0422 != f2095b04220422) {
            f2096b0422 = 66;
            f2095b04220422 = 14;
        }
        HttpURLConnection httpURLConnectionM6676b0413041304130413 = m6676b0413041304130413(str, null, false);
        Class cls = Character.TYPE;
        if (httpURLConnectionM6676b0413041304130413 == null) {
            String str2 = f2097b041B041B041B041B;
            StringBuilder sb = new StringBuilder();
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("zŪũEHGVŤţ?BAPŞ", (char) 246, (char) 3), String.class, cls, cls, cls).invoke(null, "\u0003001)(:077i1-6:DB6\fr76DvFHNz?OC@TF\u0002FSSTLK]SZZ\rb^\u0010", 'F', (char) 134, (char) 0));
                sb.append(str);
                kkmkkk.e(str2, sb.toString());
                return -1L;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        int i2 = f2096b0422;
        if (((f2098b0422 + i2) * i2) % f2099b0422 != m6671b04130413041304130413()) {
            f2096b0422 = m6675b0413041304130413();
            f2095b04220422 = m6675b0413041304130413();
        }
        this.f2100b041B041B041B041B041B = httpURLConnectionM6676b0413041304130413.getURL();
        this.f2103b041B041B041B041B = httpURLConnectionM6676b0413041304130413;
        try {
            try {
                long jIntValue = ((Integer) HttpURLConnection.class.getMethod(wjjjjj.m6266b043704370437("@=K(:GCA?C4\u0011<00", (char) 140, (char) 3), null).invoke(httpURLConnectionM6676b0413041304130413, null)).intValue();
                this.f2101b041B041B041B041B041B = (int) jIntValue;
                return jIntValue;
            } catch (IOException e2) {
                e = e2;
                j = HttpURLConnection.class;
                String str3 = f2097b041B041B041B041B;
                StringBuilder sb2 = new StringBuilder();
                try {
                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("cώ/21@ωψχ(+*9ς", '*', (char) 3), String.class, cls, cls).invoke(null, "[\u0007\u0005\u0004yv\u0007z\u007f}.smtv~zl&-", (char) 246, (char) 3));
                    sb2.append(str);
                    try {
                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("[ч+01Bьэю278Iѓ", 'd', 'k', (char) 0), String.class, cls, cls).invoke(null, "\u0002\u0012v", (char) 140, (char) 3));
                        kkmkkk.e(str3, sb2.toString(), e);
                        m6076b044B044B044B044B(e);
                        return j;
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            }
        } catch (IOException e5) {
            e = e5;
            j = -1;
            String str4 = f2097b041B041B041B041B;
            StringBuilder sb3 = new StringBuilder();
            sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("cώ/21@ωψχ(+*9ς", '*', (char) 3), String.class, cls, cls).invoke(null, "[\u0007\u0005\u0004yv\u0007z\u007f}.smtv~zl&-", (char) 246, (char) 3));
            sb3.append(str);
            sb3.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("[ч+01Bьэю278Iѓ", 'd', 'k', (char) 0), String.class, cls, cls).invoke(null, "\u0002\u0012v", (char) 140, (char) 3));
            kkmkkk.e(str4, sb3.toString(), e);
            m6076b044B044B044B044B(e);
            return j;
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: b0413Г0413041304130413 */
    public String mo6072b04130413041304130413() {
        int i = f2096b0422;
        if (((f2098b0422 + i) * i) % f2099b0422 != f2095b04220422) {
            if (((i + m6677b041304130413()) * f2096b0422) % f2099b0422 != m6671b04130413041304130413()) {
                f2096b0422 = m6675b0413041304130413();
                f2095b04220422 = m6675b0413041304130413();
            }
            f2096b0422 = 23;
            f2095b04220422 = 15;
        }
        URL url = this.f2100b041B041B041B041B041B;
        if (url == null) {
            return null;
        }
        return url.getHost();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0071  */
    /* JADX WARN: Code duplicated, block: B:24:0x007d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x007e  */
    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: b041D041DНННН */
    public long mo6073b041D041D(String str, kkkkxx kkkkxxVar) throws Exception {
        long j;
        byte[] bArrM6673b0413041304130413;
        boolean z;
        HttpURLConnection httpURLConnectionM6676b0413041304130413;
        try {
            String strM6674b041D041D = m6674b041D041D(kkkkxxVar);
            int i = f2096b0422;
            if (((f2098b0422 + i) * i) % f2099b0422 != f2095b04220422) {
                f2096b0422 = 55;
                f2095b04220422 = 54;
            }
            boolean z2 = ((kxxxxx) this.f1194b0412041204120412).f2094b041B041B041B;
            Class cls = Character.TYPE;
            try {
                if (z2) {
                    try {
                        bArrM6673b0413041304130413 = m6673b0413041304130413(strM6674b041D041D);
                        z = true;
                        j = -1;
                    } catch (IOException e) {
                        j = -1;
                        try {
                            kkmkkk.e(f2097b041B041B041B041B, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("&Аqts\u0003ЋЊЉjml{Є", (char) 20, (char) 3), String.class, cls, cls).invoke(null, " =IHHLv9DACD6CBn", '#', (char) 2), e);
                            z = false;
                            bArrM6673b0413041304130413 = null;
                        } catch (InvocationTargetException e2) {
                            throw e2.getCause();
                        }
                    }
                    if (bArrM6673b0413041304130413 == null) {
                        bArrM6673b0413041304130413 = strM6674b041D041D.getBytes();
                    }
                    httpURLConnectionM6676b0413041304130413 = m6676b0413041304130413(str, bArrM6673b0413041304130413, z);
                    if (httpURLConnectionM6676b0413041304130413 == null) {
                        return j;
                    }
                    this.f2100b041B041B041B041B041B = httpURLConnectionM6676b0413041304130413.getURL();
                    this.f2103b041B041B041B041B = httpURLConnectionM6676b0413041304130413;
                    try {
                        try {
                            long jIntValue = ((Integer) HttpURLConnection.class.getMethod(wjjjjj.m6267b043704370437("\b\u0005\u0013o\u0002\u000f\u000b\t\u0007\u000b{X\u0004ww", (char) 249, (char) 27, (char) 1), null).invoke(httpURLConnectionM6676b0413041304130413, null)).intValue();
                            this.f2101b041B041B041B041B041B = (int) jIntValue;
                            return jIntValue;
                        } catch (IOException e3) {
                            String str2 = f2097b041B041B041B041B;
                            int i2 = f2096b0422;
                            if ((i2 * (f2098b0422 + i2)) % f2099b0422 != 0) {
                                f2096b0422 = 67;
                                f2095b04220422 = m6675b0413041304130413();
                            }
                            try {
                                kkmkkk.e(str2, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437(" Њknm|ЅЄЃdgfuϾ", 'B', (char) 2), String.class, cls, cls).invoke(null, "\f+9:<Bn@@EGt", 'H', (char) 0), e3);
                                return j;
                            } catch (InvocationTargetException e4) {
                                throw e4.getCause();
                            }
                        }
                    } catch (InvocationTargetException e5) {
                        throw e5.getCause();
                    }
                }
                j = -1;
                z = false;
                bArrM6673b0413041304130413 = null;
                if (bArrM6673b0413041304130413 == null) {
                    bArrM6673b0413041304130413 = strM6674b041D041D.getBytes();
                }
                httpURLConnectionM6676b0413041304130413 = m6676b0413041304130413(str, bArrM6673b0413041304130413, z);
                if (httpURLConnectionM6676b0413041304130413 == null) {
                    return j;
                }
                this.f2100b041B041B041B041B041B = httpURLConnectionM6676b0413041304130413.getURL();
                this.f2103b041B041B041B041B = httpURLConnectionM6676b0413041304130413;
                long jIntValue2 = ((Integer) HttpURLConnection.class.getMethod(wjjjjj.m6267b043704370437("\b\u0005\u0013o\u0002\u000f\u000b\t\u0007\u000b{X\u0004ww", (char) 249, (char) 27, (char) 1), null).invoke(httpURLConnectionM6676b0413041304130413, null)).intValue();
                this.f2101b041B041B041B041B041B = (int) jIntValue2;
                return jIntValue2;
            } catch (Exception e6) {
                throw e6;
            }
        } catch (InterruptedException unused) {
            return -1L;
        } catch (Exception e7) {
            throw e7;
        }
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: b041DННННН */
    public InputStream mo6074b041D() throws IOException {
        HttpURLConnection httpURLConnection = this.f2103b041B041B041B041B;
        int i = f2096b0422;
        if (((f2098b0422 + i) * i) % f2099b0422 != f2095b04220422) {
            f2096b0422 = 66;
            f2095b04220422 = m6675b0413041304130413();
        }
        if (httpURLConnection != null) {
            return this.f2103b041B041B041B041B.getInputStream();
        }
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f2096b0422 = 12;
                return null;
            }
        }
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bГ04130413041304130413 */
    public int mo6079b04130413041304130413() {
        int i = this.f2101b041B041B041B041B041B;
        int i2 = f2096b0422;
        int i3 = f2098b0422;
        if (((i2 + i3) * i2) % f2099b0422 != f2095b04220422) {
            if ((i2 * (i3 + i2)) % m6672b0413041304130413() != 0) {
                f2096b0422 = m6675b0413041304130413();
                f2095b04220422 = 53;
            }
            f2096b0422 = 16;
            f2095b04220422 = m6675b0413041304130413();
        }
        return i;
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bГ0413Г041304130413 */
    public void mo6080b0413041304130413() {
        int i = f2096b0422;
        if ((i * (f2098b0422 + i)) % f2099b0422 != 0) {
            f2096b0422 = 51;
            f2095b04220422 = m6675b0413041304130413();
        }
        HttpURLConnection httpURLConnection = this.f2103b041B041B041B041B;
        int i2 = f2096b0422;
        if ((i2 * (f2098b0422 + i2)) % f2099b0422 != 0) {
            f2096b0422 = m6675b0413041304130413();
            f2095b04220422 = 38;
        }
        if (httpURLConnection != null) {
            this.f2103b041B041B041B041B.disconnect();
            this.f2103b041B041B041B041B = null;
        }
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bГГ0413Г04130413 */
    public void mo6081b041304130413() {
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bН041DНННН */
    public String mo6082b041D() {
        URL url = this.f2100b041B041B041B041B041B;
        if (url == null) {
            return null;
        }
        return url.toString();
    }

    @Override // com.threatmetrix.TrustDefender.ddgdgg
    /* JADX INFO: renamed from: bНН041DННН */
    public void mo6083b041D() {
        mo6080b0413041304130413();
        this.f2100b041B041B041B041B041B = null;
        this.f2103b041B041B041B041B = null;
        int i = 5;
        while (true) {
            try {
                i /= 0;
            } catch (Exception unused) {
                f2096b0422 = m6675b0413041304130413();
                try {
                    throw null;
                } catch (Exception unused2) {
                    f2096b0422 = 50;
                    while (true) {
                        try {
                            int[] iArr = new int[-1];
                        } catch (Exception unused3) {
                            f2096b0422 = 69;
                            try {
                                throw null;
                            } catch (Exception unused4) {
                                f2096b0422 = m6675b0413041304130413();
                                this.f2101b041B041B041B041B041B = -1;
                                return;
                            }
                        }
                    }
                }
            }
        }
    }
}
