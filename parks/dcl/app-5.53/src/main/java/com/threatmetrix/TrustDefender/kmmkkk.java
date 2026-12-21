package com.threatmetrix.TrustDefender;

import android.content.ContentResolver;
import android.content.Context;
import com.newrelic.agent.android.util.SafeJsonPrimitive;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import com.threatmetrix.TrustDefender.xxxxkk.kkxxxk;
import java.io.File;
import java.io.FilenameFilter;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class kmmkkk {

    /* JADX INFO: renamed from: b0422042204220422Т0422, reason: contains not printable characters */
    public static final int f1809b04220422042204220422 = 3;

    /* JADX INFO: renamed from: b042204220422ТТ0422, reason: contains not printable characters */
    public static final int f1810b0422042204220422 = 35;

    /* JADX INFO: renamed from: b04220422Т042204220422, reason: contains not printable characters */
    public static int f1811b04220422042204220422 = 0;

    /* JADX INFO: renamed from: b04220422Т0422Т0422, reason: contains not printable characters */
    public static final int f1812b0422042204220422 = 16;

    /* JADX INFO: renamed from: b0422Т0422042204220422, reason: contains not printable characters */
    public static int f1813b04220422042204220422 = 2;

    /* JADX INFO: renamed from: b0422Т04220422Т0422, reason: contains not printable characters */
    public static final int f1814b0422042204220422 = 1;

    /* JADX INFO: renamed from: b0422Т0422ТТ0422, reason: contains not printable characters */
    public static final int f1815b042204220422 = 2;

    /* JADX INFO: renamed from: b0422ТТ0422Т0422, reason: contains not printable characters */
    public static final int f1816b042204220422 = 39;

    /* JADX INFO: renamed from: b0422ТТТ04220422, reason: contains not printable characters */
    public static final int f1817b042204220422 = 5;

    /* JADX INFO: renamed from: b0422ТТТТ0422, reason: contains not printable characters */
    private static final String f1818b04220422 = kkmkkk.m1514b041D041D041D(kmmkkk.class);

    /* JADX INFO: renamed from: bТ042204220422Т0422, reason: contains not printable characters */
    public static final int f1819b0422042204220422 = 2;

    /* JADX INFO: renamed from: bТ04220422ТТ0422, reason: contains not printable characters */
    public static final int f1820b042204220422 = 32;

    /* JADX INFO: renamed from: bТ0422Т042204220422, reason: contains not printable characters */
    public static int f1821b0422042204220422 = 12;

    /* JADX INFO: renamed from: bТ0422Т0422Т0422, reason: contains not printable characters */
    public static final int f1822b042204220422 = 8;

    /* JADX INFO: renamed from: bТ0422ТТТ0422, reason: contains not printable characters */
    private static final Lock f1823b04220422;

    /* JADX INFO: renamed from: bТТ0422042204220422, reason: contains not printable characters */
    public static int f1824b0422042204220422 = 1;

    /* JADX INFO: renamed from: bТТ04220422Т0422, reason: contains not printable characters */
    public static final int f1825b042204220422 = 0;

    /* JADX INFO: renamed from: bТТ0422ТТ0422, reason: contains not printable characters */
    public static final int f1826b04220422 = 1;

    /* JADX INFO: renamed from: bТТТ0422Т0422, reason: contains not printable characters */
    public static final int f1827b04220422 = 4;

    /* JADX INFO: renamed from: bТТТТ04220422, reason: contains not printable characters */
    public static final int f1828b04220422 = 4;

    /* JADX INFO: renamed from: bТТТТТ0422, reason: contains not printable characters */
    private static volatile kmmkkk f1829b0422;

    /* JADX INFO: renamed from: b042204220422Т04220422, reason: contains not printable characters */
    public int f1830b04220422042204220422;

    /* JADX INFO: renamed from: b04220422ТТТ0422, reason: contains not printable characters */
    private final NativeGathererHelper f1832b042204220422;

    /* JADX INFO: renamed from: b0422Т0422Т04220422, reason: contains not printable characters */
    public String[] f1833b0422042204220422;

    /* JADX INFO: renamed from: b0422ТТ042204220422, reason: contains not printable characters */
    private final Lock f1834b0422042204220422;

    /* JADX INFO: renamed from: bТ04220422Т04220422, reason: contains not printable characters */
    public boolean f1835b0422042204220422;

    /* JADX INFO: renamed from: bТТТ042204220422, reason: contains not printable characters */
    public boolean f1838b042204220422;

    /* JADX INFO: renamed from: bТ0422ТТ04220422, reason: contains not printable characters */
    private String[] f1836b042204220422 = null;

    /* JADX INFO: renamed from: b04220422ТТ04220422, reason: contains not printable characters */
    private long f1831b0422042204220422 = 0;

    /* JADX INFO: renamed from: bТТ0422Т04220422, reason: contains not printable characters */
    private boolean f1837b042204220422 = false;

    static {
        ReentrantLock reentrantLock = new ReentrantLock();
        int i = f1821b0422042204220422;
        if ((i * (m1730b041D() + i)) % f1813b04220422042204220422 != 0) {
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            int iM1725b041D041D041D041D041D = m1725b041D041D041D041D041D();
            f1811b04220422042204220422 = iM1725b041D041D041D041D041D;
            int i2 = f1821b0422042204220422;
            if (((f1824b0422042204220422 + i2) * i2) % f1813b04220422042204220422 != iM1725b041D041D041D041D041D) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = 96;
            }
        }
        f1823b04220422 = reentrantLock;
    }

    private kmmkkk() throws Throwable {
        String strM1426b043704370437 = wjjjjj.m1426b043704370437("ZӃ&)(7ҾҽҼ\u001f\"!0ҷ", 'E', (char) 188, (char) 1);
        Class cls = Character.TYPE;
        try {
            try {
                this.f1833b0422042204220422 = new String[]{(String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "R\u0016\u001b\u0014\u0014\u0004\u000bK|\u000b\n", '.', (char) 5), (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\tʹTWVeͯͮͭMPO^ͨ", (char) 28, (char) 188, (char) 2), String.class, cls, cls).invoke(null, "\u0010U\\WYKT\u0017Y\\Tb\u001aO_`", (char) 159, (char) 4)};
                this.f1835b0422042204220422 = false;
                this.f1830b04220422042204220422 = 0;
                this.f1838b042204220422 = false;
                this.f1834b0422042204220422 = new ReentrantLock();
                this.f1832b042204220422 = new NativeGathererHelper();
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    /* JADX INFO: renamed from: b041D041D041D041D041DН, reason: contains not printable characters */
    public static int m1725b041D041D041D041D041D() {
        return 75;
    }

    /* JADX INFO: renamed from: b041D041DНН041D041D, reason: contains not printable characters */
    public static kmmkkk m1726b041D041D041D041D() {
        if (f1829b0422 == null) {
            try {
                f1823b04220422.lock();
                if (f1829b0422 == null) {
                    kmmkkk kmmkkkVar = new kmmkkk();
                    int i = f1821b0422042204220422;
                    if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                        f1821b0422042204220422 = m1725b041D041D041D041D041D();
                        f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                    }
                    f1829b0422 = kmmkkkVar;
                }
            } finally {
                f1823b04220422.unlock();
            }
        }
        return f1829b0422;
    }

    /* JADX INFO: renamed from: b041DН041DНН041D, reason: contains not printable characters */
    private String[] m1727b041D041D041D(Context context) throws Throwable {
        if (this.f1836b042204220422 != null && TimeUnit.SECONDS.convert(System.nanoTime() - this.f1831b0422042204220422, TimeUnit.NANOSECONDS) < 60) {
            return this.f1836b042204220422;
        }
        String str = f1818b04220422;
        if (((f1821b0422042204220422 + m1730b041D()) * f1821b0422042204220422) % f1813b04220422042204220422 != f1811b04220422042204220422) {
            f1821b0422042204220422 = 27;
            f1811b04220422042204220422 = 3;
        }
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("\r\u0378ͷWZYhͲͱQTSbͬ", (char) 212, (char) 2);
        Class cls = Character.TYPE;
        try {
            kkmkkk.i(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "y\u001a\u0006\u0016\u0017\u000b\u000f\u0007>\u000e}\u0010\u00039~\u0001\u0005y4y\u0002\u00040p~x", (char) 28, (char) 188, (char) 2));
            this.f1831b0422042204220422 = System.nanoTime();
            ArrayList<String> arrayListM2141b041E041E041E = new xxxxkk().new kkxxxk(context).m2141b041E041E041E();
            try {
                throw null;
            } catch (Exception unused) {
                f1821b0422042204220422 = 92;
                int i = 5;
                while (true) {
                    try {
                        i /= 0;
                    } catch (Exception unused2) {
                        f1821b0422042204220422 = m1725b041D041D041D041D041D();
                        String str2 = f1818b04220422;
                        StringBuilder sb = new StringBuilder();
                        try {
                            sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("`Ӌ056GӐӑӒ7<=Nӗ", '}', (char) 0), String.class, cls, cls).invoke(null, " \"&\u001bv\u0005~\u0003\u0013%\u0018\"M\u0013\u001b \u0018\rG`E", (char) 235, (char) 3));
                            sb.append(arrayListM2141b041E041E041E.size());
                            kkmkkk.i(str2, sb.toString());
                            this.f1836b042204220422 = (String[]) arrayListM2141b041E041E041E.toArray(new String[arrayListM2141b041E041E041E.size()]);
                            return this.f1836b042204220422;
                        } catch (InvocationTargetException e) {
                            throw e.getCause();
                        }
                    }
                }
            }
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    /* JADX INFO: renamed from: b041DНННН041D, reason: contains not printable characters */
    public static int m1728b041D041D() {
        return 2;
    }

    /* JADX INFO: renamed from: bН041DННН041D, reason: contains not printable characters */
    public static int m1729b041D041D() {
        return 0;
    }

    /* JADX INFO: renamed from: bННННН041D, reason: contains not printable characters */
    public static int m1730b041D() {
        return 1;
    }

    /* JADX INFO: renamed from: b041904190419ЙЙЙ, reason: contains not printable characters */
    public String m1731b041904190419(String str) throws Exception {
        try {
            if (this.f1838b042204220422 && str != null) {
                return this.f1832b042204220422.urlEncode(str);
            }
        } catch (Throwable th) {
            String str2 = f1818b04220422;
            if (((m1725b041D041D041D041D041D() + m1730b041D()) * m1725b041D041D041D041D041D()) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("`ۇ056Gیۍێ7<=Nۓ", (char) 211, (char) 4);
            Class cls = Character.TYPE;
            try {
                String str3 = (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "l\u0001\u0015\u000b\u0019\tD\t\u0016\f\u000ec", (char) 142, (char) 1);
                if (((f1821b0422042204220422 + m1730b041D()) * f1821b0422042204220422) % m1728b041D041D() != m1729b041D041D()) {
                    f1821b0422042204220422 = m1725b041D041D041D041D041D();
                    f1811b04220422042204220422 = 98;
                }
                kkmkkk.e(str2, str3, th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b04190419ЙЙЙЙ, reason: contains not printable characters */
    public void m1732b04190419(int i) {
        try {
            if (this.f1838b042204220422) {
                int i2 = f1821b0422042204220422;
                if (((f1824b0422042204220422 + i2) * i2) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                    f1821b0422042204220422 = 7;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                    int i3 = f1821b0422042204220422;
                    if ((i3 * (f1824b0422042204220422 + i3)) % f1813b04220422042204220422 != 0) {
                        f1821b0422042204220422 = 41;
                        f1811b04220422042204220422 = 82;
                    }
                }
                this.f1832b042204220422.setInfoLogging(i);
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("[ӆӇ,12CӌӍ278IӒ", '<', (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "5GYMYG\u0001CNBB\u0016", Character.valueOf(SafeJsonPrimitive.NULL_CHAR), (char) 134, (char) 1), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
    }

    /* JADX INFO: renamed from: b0419Й0419ЙЙЙ, reason: contains not printable characters */
    public String m1733b04190419(byte[] bArr) throws Exception {
        String strSha256 = null;
        try {
            if (this.f1838b042204220422 && bArr != null) {
                NativeGathererHelper nativeGathererHelper = this.f1832b042204220422;
                int i = f1821b0422042204220422;
                if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                    f1821b0422042204220422 = 89;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
                strSha256 = nativeGathererHelper.sha256(bArr);
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u0001ժիQVWhհձW\\]nն", (char) 142, (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "u\b\u001a\u000e\u001a\bA\u0004\u000f\u0003\u0003V", (char) 144, 'G', (char) 2), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        if (((f1821b0422042204220422 + m1730b041D()) * f1821b0422042204220422) % f1813b04220422042204220422 != f1811b04220422042204220422) {
            f1821b0422042204220422 = 84;
            f1811b04220422042204220422 = 85;
        }
        return strSha256;
    }

    /* JADX INFO: renamed from: b0419ЙЙ0419ЙЙ, reason: contains not printable characters */
    public int m1734b04190419() throws Throwable {
        try {
            if (this.f1838b042204220422) {
                return this.f1832b042204220422.waitUntilCancelled();
            }
            return -1;
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("cя389Jєѕі:?@Qћ", (char) 1, (char) 0);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "\u0016*>4B2m2?57\r", 'c', (char) 1), th);
                return -1;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: b0419ЙЙЙЙЙ, reason: contains not printable characters */
    public String m1735b0419(String str) throws Exception {
        int i = f1821b0422042204220422;
        if ((i * (m1730b041D() + i)) % f1813b04220422042204220422 != 0) {
            f1821b0422042204220422 = 43;
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        try {
            if (this.f1838b042204220422) {
                int i2 = f1821b0422042204220422;
                if ((i2 * (m1730b041D() + i2)) % f1813b04220422042204220422 != 0) {
                    f1821b0422042204220422 = 49;
                    f1811b04220422042204220422 = 91;
                }
                if (str != null) {
                    return this.f1832b042204220422.md5(str);
                }
            }
        } catch (Throwable th) {
            String str2 = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("<ΧΦ\u0007\n\t\u0018ΡΠ\u0001\u0004\u0003\u0012Λ", (char) 165, (char) 2);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str2, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "\u0018*<0<*c&1%%x", '5', (char) 255, (char) 2), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b041D041D041D041DН041D, reason: contains not printable characters */
    public String m1736b041D041D041D041D041D() {
        try {
            if (this.f1838b042204220422) {
                return this.f1832b042204220422.getBinaryArch();
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("\u0012ɿɾ\\_^mɹɸVYXgɳ", (char) 231, (char) 230, (char) 2);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "\u0017+?5C3n3@68\u000e", (char) 221, 'i', (char) 3), th);
                int i = f1821b0422042204220422;
                if ((i * (f1824b0422042204220422 + i)) % f1813b04220422042204220422 != 0) {
                    int iM1725b041D041D041D041D041D = m1725b041D041D041D041D041D();
                    if ((iM1725b041D041D041D041D041D * (f1824b0422042204220422 + iM1725b041D041D041D041D041D)) % f1813b04220422042204220422 != 0) {
                        f1821b0422042204220422 = 3;
                        f1811b04220422042204220422 = 52;
                    }
                    f1821b0422042204220422 = m1725b041D041D041D041D041D();
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b041D041D041DН041D041D, reason: contains not printable characters */
    public ggdgdg.SelinuxMode m1737b041D041D041D041D041D() throws InterruptedException {
        ggdgdg.SelinuxMode selinuxMode;
        int selinuxMode2;
        Class cls = Character.TYPE;
        try {
            selinuxMode = (!this.f1838b042204220422 || ((selinuxMode2 = this.f1832b042204220422.getSelinuxMode()) < 0 && selinuxMode2 > 4)) ? null : ggdgdg.SelinuxMode.values()[selinuxMode2];
        } catch (Throwable th) {
            try {
                kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0007ѰѯQTSbѪѩKNM\\Ѥ", (char) 172, (char) 208, (char) 1), String.class, cls, cls, cls).invoke(null, "\u0014(<2@0k0=35\u000b", '\"', '\\', (char) 0), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        boolean zInterrupted = Thread.interrupted();
        int iM1730b041D = f1821b0422042204220422 + m1730b041D();
        int i = f1821b0422042204220422;
        int i2 = f1813b04220422042204220422;
        if ((iM1730b041D * i) % i2 != f1811b04220422042204220422) {
            if ((i * (f1824b0422042204220422 + i)) % i2 != 0) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            f1811b04220422042204220422 = 88;
        }
        if (!zInterrupted) {
            return selinuxMode;
        }
        try {
            kkmkkk.i(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("[كل,12Cىي278Iُ", (char) 167, (char) 4), String.class, cls, cls, cls).invoke(null, "\u0012'2&#'c.4;-;<@<Am35E76H::\u0003wMBMKTGMG", (char) 143, (char) 172, (char) 3));
            throw new InterruptedException();
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    /* JADX INFO: renamed from: b041D041D041DНН041D, reason: contains not printable characters */
    public kkmkmk[] m1738b041D041D041D041D(kkxkxx.kkkxxx kkkxxxVar) throws Exception {
        kkmkmk[] kkmkmkVarArr;
        Class cls = Character.TYPE;
        int i = f1821b0422042204220422;
        if ((i * (f1824b0422042204220422 + i)) % f1813b04220422042204220422 != 0) {
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        try {
            kkmkmkVarArr = this.f1838b042204220422 ? (kkmkmk[]) this.f1832b042204220422.findInstalledProcs(kkkxxxVar.f1761b041B041B041B, kkmkmk.class, xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418) : null;
        } catch (Throwable th) {
            try {
                kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("i͕͔476E͏͎.10?͉", (char) 247, (char) 2), String.class, cls, cls, cls).invoke(null, "J\\nbn\\\u0016XcWW+", (char) 147, (char) 143, (char) 1), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        if (!Thread.interrupted()) {
            return kkmkmkVarArr;
        }
        try {
            kkmkkk.i(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0003ɰɯMPO^ɪɩGJIXɤ", (char) 238, (char) 5), String.class, cls, cls, cls).invoke(null, "\u000b +\u001f\u001c \\'-4&4595:f,.>0/A33{pF;FDM@F@", (char) 176, (char) 249, (char) 0));
            InterruptedException interruptedException = new InterruptedException();
            int i2 = f1821b0422042204220422;
            if (((f1824b0422042204220422 + i2) * i2) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            throw interruptedException;
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: b041D041DН041D041D041D, reason: contains not printable characters */
    public boolean m1739b041D041D041D041D041D(String str, boolean z, boolean z2) {
        boolean z3 = this.f1838b042204220422;
        int i = f1821b0422042204220422;
        if ((i * (f1824b0422042204220422 + i)) % f1813b04220422042204220422 != 0) {
            f1821b0422042204220422 = 14;
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        if (z3) {
            return true;
        }
        try {
            this.f1834b0422042204220422.lock();
            boolean z4 = this.f1838b042204220422;
            if (z4) {
                this.f1834b0422042204220422.unlock();
                return z4;
            }
            try {
                this.f1838b042204220422 = this.f1832b042204220422.m1106b041904190419(str, z, z2);
            } catch (UnsatisfiedLinkError e) {
                String str2 = f1818b04220422;
                String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u001cƋƊfihwƅƄ`cbqſ", (char) 235, (char) 3);
                Class cls = Character.TYPE;
                try {
                    kkmkkk.mkmkkk.e(str2, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "FXj^jX\u0012T_SS'", 'E', (char) 188, (char) 1), (Throwable) e);
                    this.f1838b042204220422 = false;
                    this.f1834b0422042204220422.unlock();
                    return this.f1838b042204220422;
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            } catch (Throwable unused) {
                this.f1838b042204220422 = false;
            }
            this.f1834b0422042204220422.unlock();
            return this.f1838b042204220422;
        } catch (Throwable th) {
            Lock lock = this.f1834b0422042204220422;
            int i2 = f1821b0422042204220422;
            if ((i2 * (m1730b041D() + i2)) % f1813b04220422042204220422 != 0) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = 72;
            }
            lock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b041D041DН041DН041D, reason: contains not printable characters */
    public kkmkmk[] m1740b041D041D041D041D(kkxkxx.kkkxxx kkkxxxVar) throws Throwable {
        kkmkmk[] kkmkmkVarArr;
        Class cls = Character.TYPE;
        try {
            if (this.f1838b042204220422) {
                kkmkmkVarArr = (kkmkmk[]) this.f1832b042204220422.findRunningProcs(kkkxxxVar.f1761b041B041B041B, kkmkmk.class, xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418);
                if (!Thread.interrupted()) {
                    return kkmkmkVarArr;
                }
                try {
                    kkmkkk.i(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("^ш*-,;утс#&%4м", (char) 147, (char) 143, (char) 1), String.class, cls, cls).invoke(null, "J]fXSU\u0010X\\aQ]\\^X[\u0006IIWGDTDB\t{OBKGN?C;", (char) 215, (char) 3));
                    throw new InterruptedException();
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            Random random = new Random();
            if (!this.f1837b042204220422) {
                return null;
            }
            kkmkmk kkmkmkVar = new kkmkmk(m1756b041D041D041D041D(1), m1756b041D041D041D041D(1), new short[]{1}, random.nextLong(), random.nextInt());
            int i = f1821b0422042204220422;
            int i2 = f1824b0422042204220422;
            int i3 = f1813b04220422042204220422;
            int i4 = ((i + i2) * i) % i3;
            int i5 = f1811b04220422042204220422;
            if (i4 != i5) {
                if (((i2 + i) * i) % i3 != i5) {
                    f1821b0422042204220422 = 34;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
                f1821b0422042204220422 = 50;
                f1811b04220422042204220422 = 89;
            }
            return new kkmkmk[]{kkmkmkVar};
        } catch (Throwable th) {
            try {
                kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0019Ѕhmn\u007fЊЋЌotu\u0007Б", (char) 176, (char) 249, (char) 0), String.class, cls, cls).invoke(null, "\u001e2F<J:u:G=?\u0015", (char) 230, (char) 1), th);
                kkmkmkVarArr = null;
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: b041D041DННН041D, reason: contains not printable characters */
    public int m1741b041D041D041D() throws Throwable {
        try {
            if (this.f1838b042204220422) {
                return this.f1832b042204220422.cancel();
            }
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    f1821b0422042204220422 = 15;
                    while (true) {
                        try {
                            int[] iArr2 = new int[-1];
                        } catch (Exception unused2) {
                            f1821b0422042204220422 = m1725b041D041D041D041D041D();
                            int i = f1821b0422042204220422;
                            if ((i * (f1824b0422042204220422 + i)) % f1813b04220422042204220422 != 0) {
                                f1821b0422042204220422 = 31;
                                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("4Ԟԟ\u0005\n\u000b\u001cԤԥ\u000b\u0010\u0011\"Ԫ", 'h', (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "\u001d1E;I9t9F<>\u0014", (char) 27, (char) 178, (char) 3), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: b041DН041D041D041D041D, reason: contains not printable characters */
    public boolean m1742b041D041D041D041D041D() {
        int i = f1821b0422042204220422;
        int i2 = f1824b0422042204220422;
        int i3 = (i + i2) * i;
        int i4 = f1813b04220422042204220422;
        if (i3 % i4 != f1811b04220422042204220422) {
            f1821b0422042204220422 = 80;
            f1811b04220422042204220422 = 29;
        }
        boolean z = this.f1835b0422042204220422;
        int i5 = f1821b0422042204220422;
        if ((i5 * (i2 + i5)) % i4 != 0) {
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        return z;
    }

    /* JADX INFO: renamed from: b041DН041D041DН041D, reason: contains not printable characters */
    public kkkmkk.mkkmkk[] m1743b041D041D041D041D() throws Exception {
        try {
            if (this.f1838b042204220422) {
                return (kkkmkk.mkkmkk[]) this.f1832b042204220422.getAddresses(kkkmkk.mkkmkk.class);
            }
            if (!this.f1837b042204220422) {
                return null;
            }
            int i = f1821b0422042204220422;
            int i2 = f1824b0422042204220422;
            int i3 = f1813b04220422042204220422;
            if (((i + i2) * i) % i3 != f1811b04220422042204220422) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f1821b0422042204220422 = m1725b041D041D041D041D041D();
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
                f1821b0422042204220422 = 75;
                f1811b04220422042204220422 = 51;
            }
            return new kkkmkk.mkkmkk[]{new kkkmkk.mkkmkk(m1756b041D041D041D041D(1), m1756b041D041D041D041D(1), InetAddress.getAllByName(""))};
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437(":ҥ\n\u000f\u0010!ҪҫҬ\u0011\u0016\u0017(ұ", (char) 29, (char) 4);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "o\u0002\u0014\b\u0014\u0002;}\t||P", '^', (char) 2), th);
                return null;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
    }

    /* JADX INFO: renamed from: b041DН041DН041D041D, reason: contains not printable characters */
    public String[] m1744b041D041D041D041D(String[] strArr) throws Throwable {
        try {
            if (this.f1838b042204220422) {
                return this.f1832b042204220422.getPackageInfo(strArr);
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("\fǺǹVYXgǴǳPSRaǮ", (char) 198, (char) 3);
            Class cls = Character.TYPE;
            try {
                String str2 = (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "r\u0005\u0017\u000b\u0017\u0005>\u0001\f\u007f\u007fS", (char) 172, (char) 208, (char) 1);
                int iM1725b041D041D041D041D041D = m1725b041D041D041D041D041D() + m1730b041D();
                int i = f1821b0422042204220422;
                if ((i * (f1824b0422042204220422 + i)) % f1813b04220422042204220422 != 0) {
                    f1821b0422042204220422 = 17;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
                if ((iM1725b041D041D041D041D041D * m1725b041D041D041D041D041D()) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                    f1821b0422042204220422 = 20;
                    f1811b04220422042204220422 = 51;
                }
                kkmkkk.e(str, str2, th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b041DНН041D041D041D, reason: contains not printable characters */
    public String m1745b041D041D041D041D(String str, xkkkkk.xxkkkk xxkkkkVar) throws Exception {
        String strHashFile;
        Class cls = Character.TYPE;
        try {
            strHashFile = (this.f1838b042204220422 && mkmmkm.m1925b042F042F042F(str)) ? this.f1832b042204220422.hashFile(str, xxkkkkVar.f2311b04100410) : null;
        } catch (Throwable th) {
            try {
                kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("Hд\u0018\u001d\u001e/йкл\u001f$%6р", '.', 'H', (char) 0), String.class, cls, cls).invoke(null, " 4H>L<w<I?A\u0017", 'h', (char) 1), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        if (!Thread.interrupted()) {
            return strHashFile;
        }
        String str2 = f1818b04220422;
        try {
            String str3 = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437(",̘wzy\t̓̒̑psr\u0002̌", '5', (char) 255, (char) 2), String.class, cls, cls).invoke(null, "Ujuifj'qw~p~\u007f\u0004\u007f\u00051vx\tzy\f}}F;\u0011\u0006\u0011\u000f\u0018\u000b\u0011\u000b", (char) 1, (char) 0);
            int i = f1821b0422042204220422;
            int i2 = f1824b0422042204220422 + i;
            int iM1725b041D041D041D041D041D = m1725b041D041D041D041D041D();
            if ((iM1725b041D041D041D041D041D * (m1730b041D() + iM1725b041D041D041D041D041D)) % m1728b041D041D() != 0) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = 45;
            }
            if ((i * i2) % f1813b04220422042204220422 != 0) {
                f1821b0422042204220422 = 48;
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            kkmkkk.i(str2, str3);
            throw new InterruptedException();
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: b041DНН041DН041D, reason: contains not printable characters */
    public short[] m1746b041D041D041D(String[] strArr) throws Throwable {
        try {
            if (this.f1838b042204220422) {
                return this.f1832b042204220422.findPermissions(strArr);
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            int i = f1821b0422042204220422;
            if ((i * (f1824b0422042204220422 + i)) % f1813b04220422042204220422 != 0) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = 5;
            }
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("\u0010Ϻ[^]lϵϴϳTWVeϮ", (char) 163, 'Q', (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "\u001c.@4@.g*5))|", (char) 177, (char) 2), th);
                int i2 = f1821b0422042204220422;
                if ((i2 * (f1824b0422042204220422 + i2)) % f1813b04220422042204220422 != 0) {
                    f1821b0422042204220422 = 26;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b041DННН041D041D, reason: contains not printable characters */
    public String m1747b041D041D041D(kkxkxx.kkkxxx kkkxxxVar) throws Exception {
        try {
            if (this.f1838b042204220422) {
                return this.f1832b042204220422.getConnections(kkkxxxVar.f1761b041B041B041B);
            }
            int i = f1821b0422042204220422;
            if ((i * (m1730b041D() + i)) % f1813b04220422042204220422 != 0) {
                f1821b0422042204220422 = 92;
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            int i2 = f1821b0422042204220422;
            if (((f1824b0422042204220422 + i2) * i2) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = 51;
            }
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("\rն\\absջռսchizւ", (char) 226, 'F', (char) 3);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "G[oesc\u001fcpfh>", '<', (char) 1), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bЙ04190419ЙЙЙ, reason: contains not printable characters */
    public byte[] m1748b04190419(byte[] bArr, ContentResolver contentResolver) throws Throwable {
        try {
            if (this.f1838b042204220422) {
                return this.f1832b042204220422.sign(bArr, contentResolver);
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            int i = f1821b0422042204220422;
            if ((i * (f1824b0422042204220422 + i)) % m1728b041D041D() != 0) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = 94;
            }
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("'\u0590v{|\u000e֖֕֗}\u0003\u0004\u0015֜", (char) 161, (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "w\n\u001c\u0010\u001c\nC\u0006\u0011\u0005\u0005X", (char) 198, (char) 3), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bЙ0419Й0419ЙЙ, reason: contains not printable characters */
    public String m1749b04190419(String str, String str2) throws Throwable {
        int i = f1821b0422042204220422;
        if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != m1729b041D041D()) {
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        String strXor = null;
        try {
            if (this.f1838b042204220422 && str2 != null && str != null && str2.length() > 0 && !str.isEmpty()) {
                strXor = this.f1832b042204220422.xor(str, str2);
            }
            int i2 = f1821b0422042204220422;
            if (((f1824b0422042204220422 + i2) * i2) % f1813b04220422042204220422 != m1729b041D041D()) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = 78;
            }
            return strXor;
        } catch (Throwable th) {
            String str3 = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("~ѪѫOTUfѰѱUZ[lѶ", (char) 14, (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str3, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "{\u000e \u0014 \u000eG\n\u0015\t\t\\", (char) 163, 'Q', (char) 1), th);
                return null;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: bЙ0419ЙЙЙЙ, reason: contains not printable characters */
    public int m1750b0419(String str, String str2) throws Exception {
        Class cls = Character.TYPE;
        int config = -1;
        try {
            if (this.f1838b042204220422 && str != null && str2 != null) {
                int i = f1821b0422042204220422;
                if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != m1729b041D041D()) {
                    f1821b0422042204220422 = m1725b041D041D041D041D041D();
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
                config = this.f1832b042204220422.setConfig(str, str2);
            }
        } catch (Throwable th) {
            try {
                kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("iג9>?Pחטי@EFWמ", (char) 194, (char) 1), String.class, cls, cls).invoke(null, "(:L@L:s6A55\t", (char) 165, (char) 2), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        if (!Thread.interrupted()) {
            return config;
        }
        try {
            kkmkkk.i(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\n͵UXWfͰͯͮNQP_ͩ", (char) 144, 'G', (char) 2), String.class, cls, cls).invoke(null, "7JSE@B|EIN>JIKEHr66D41A1/uh</84;,0(", '4', (char) 3));
            InterruptedException interruptedException = new InterruptedException();
            int i2 = f1821b0422042204220422;
            if ((i2 * (f1824b0422042204220422 + i2)) % f1813b04220422042204220422 != 0) {
                f1821b0422042204220422 = 67;
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            throw interruptedException;
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: bЙЙ0419ЙЙЙ, reason: contains not printable characters */
    public String m1751b0419(byte[] bArr) throws Exception {
        try {
            if (this.f1838b042204220422 && bArr != null) {
                int i = f1821b0422042204220422;
                if ((i * (m1730b041D() + i)) % f1813b04220422042204220422 != 0) {
                    f1821b0422042204220422 = 98;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                    int i2 = f1821b0422042204220422;
                    if ((i2 * (f1824b0422042204220422 + i2)) % f1813b04220422042204220422 != 0) {
                        f1821b0422042204220422 = m1725b041D041D041D041D041D();
                        f1811b04220422042204220422 = 88;
                    }
                }
                return this.f1832b042204220422.sha1(bArr);
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("oӘ;>=LӓӒӑ476Eӌ", '#', (char) 175, (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "Ui}s\u0002q-q~tvL", (char) 194, (char) 1), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bЙЙЙ0419ЙЙ, reason: contains not printable characters */
    public String m1752b0419(String str) {
        try {
            if (this.f1838b042204220422) {
                return this.f1832b042204220422.validatePackage(str);
            }
        } catch (Throwable th) {
            String str2 = f1818b04220422;
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("IҲұ\u0014\u0017\u0016%Ҭҫ\u000e\u0011\u0010\u001fҦ", SafeJsonPrimitive.NULL_CHAR, (char) 134, (char) 1);
            Class cls = Character.TYPE;
            try {
                String str3 = (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "L^pdp^\u0018ZeYY-", 'Y', 'W', (char) 1);
                int i = f1821b0422042204220422;
                if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                    f1821b0422042204220422 = 64;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                    int i2 = f1821b0422042204220422;
                    if ((i2 * (f1824b0422042204220422 + i2)) % f1813b04220422042204220422 != 0) {
                        f1821b0422042204220422 = m1725b041D041D041D041D041D();
                        f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                    }
                }
                kkmkkk.e(str2, str3, th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bН041D041D041D041D041D, reason: contains not printable characters */
    public String m1753b041D041D041D041D041D() throws Exception {
        int iJniDetectedDebugStatus;
        boolean z = true;
        try {
            iJniDetectedDebugStatus = this.f1838b042204220422 ? this.f1832b042204220422.jniDetectedDebugStatus() : -1;
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u0004ϮORQ`ϩϨϧHKJYϢ", '^', (char) 2);
            Class cls = Character.TYPE;
            try {
                String str2 = (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "\u0013';1?/j/<24\n", (char) 161, (char) 1);
                int i = f1821b0422042204220422;
                if ((i * (f1824b0422042204220422 + i)) % f1813b04220422042204220422 != 0) {
                    f1821b0422042204220422 = 90;
                    f1811b04220422042204220422 = 64;
                }
                kkmkkk.e(str, str2, th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        if (-1 == iJniDetectedDebugStatus) {
            return "";
        }
        if (iJniDetectedDebugStatus > 0) {
            int i2 = f1821b0422042204220422;
            if (((f1824b0422042204220422 + i2) * i2) % f1813b04220422042204220422 != m1729b041D041D()) {
                f1821b0422042204220422 = 96;
                f1811b04220422042204220422 = 70;
            }
        } else {
            z = false;
        }
        return String.valueOf(z);
    }

    /* JADX INFO: renamed from: bН041D041D041D041DН, reason: contains not printable characters */
    public mkkmkm.kmkmkm m1754b041D041D041D041D(String str, String str2, kkxkxx.kkkxxx kkkxxxVar) throws Throwable {
        try {
            if (this.f1838b042204220422) {
                String[] strArrAttestStrongID = this.f1832b042204220422.attestStrongID(str, str2, kkkxxxVar.f1761b041B041B041B, xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418);
                if (strArrAttestStrongID.length == 1) {
                    mkkmkm.kmkmkm kmkmkmVar = new mkkmkm.kmkmkm();
                    kmkmkmVar.f2117b0449 = strArrAttestStrongID[0];
                    return kmkmkmVar;
                }
                if (strArrAttestStrongID.length != 5) {
                    return null;
                }
                mkkmkm.kmkmkm kmkmkmVar2 = new mkkmkm.kmkmkm();
                kmkmkmVar2.f2116b04450445044504450445 = strArrAttestStrongID[4];
                kmkmkmVar2.f2115b0449 = strArrAttestStrongID[0];
                int i = f1821b0422042204220422;
                int i2 = f1824b0422042204220422;
                int i3 = i * (i + i2);
                int i4 = f1813b04220422042204220422;
                if (i3 % i4 != 0) {
                    f1821b0422042204220422 = 20;
                    f1811b04220422042204220422 = 0;
                }
                kmkmkmVar2.f2113b04490449 = strArrAttestStrongID[2];
                int i5 = f1821b0422042204220422;
                if (((i2 + i5) * i5) % i4 != f1811b04220422042204220422) {
                    f1821b0422042204220422 = 2;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
                kmkmkmVar2.f2118b0449 = strArrAttestStrongID[1];
                kmkmkmVar2.f2114b04490449 = strArrAttestStrongID[3];
                kmkmkmVar2.f2117b0449 = null;
                return kmkmkmVar2;
            }
        } catch (Throwable th) {
            String str3 = f1818b04220422;
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("`ъ,/.=хфу%('6о", 'Y', 'W', (char) 1);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str3, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "G[oesc\u001fcpfh>", (char) 167, (char) 4), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: bН041D041D041DН041D, reason: contains not printable characters */
    public long m1755b041D041D041D041D(String str) {
        try {
            if (!this.f1838b042204220422) {
                return 0L;
            }
            long appTime = this.f1832b042204220422.getAppTime(str);
            int i = f1821b0422042204220422;
            if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                if ((i * (m1730b041D() + i)) % f1813b04220422042204220422 != 0) {
                    f1821b0422042204220422 = m1725b041D041D041D041D041D();
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = 13;
            }
            return appTime;
        } catch (Throwable th) {
            String str2 = f1818b04220422;
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("RҽҾ#():Ӄӄ)./@Ӊ", 'f', '\t', (char) 3);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str2, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "x\r!\u0017%\u0015P\u0015\"\u0018\u001ao", (char) 226, 'F', (char) 3), th);
                return 0L;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: bН041D041DН041D041D, reason: contains not printable characters */
    public String m1756b041D041D041D041D(int i) throws Throwable {
        try {
            if (!this.f1838b042204220422 || i <= 0) {
                return null;
            }
            try {
                throw null;
            } catch (Exception unused) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                return this.f1832b042204220422.getRandomString(i);
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("/ЙИy|{\u000bГВsvu\u0005Ѝ", (char) 17, (char) 3);
            Class cls = Character.TYPE;
            try {
                String str2 = (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "[m\u007fs\u007fm'ithh<", '#', (char) 175, (char) 1);
                int i2 = f1821b0422042204220422;
                if ((i2 * (f1824b0422042204220422 + i2)) % f1813b04220422042204220422 != 0) {
                    f1821b0422042204220422 = 11;
                    f1811b04220422042204220422 = 23;
                }
                kkmkkk.e(str, str2, th);
                return null;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: bН041D041DНН041D, reason: contains not printable characters */
    public kkmkmk[] m1757b041D041D041D(kkxkxx.kkkxxx kkkxxxVar) throws Exception {
        kkmkmk[] kkmkmkVarArr;
        Class cls = Character.TYPE;
        try {
            kkmkmkVarArr = this.f1838b042204220422 ? (kkmkmk[]) this.f1832b042204220422.findAllProcs(kkkxxxVar.f1761b041B041B041B, kkmkmk.class, xxxxkk.xkkkxk.kxkkxk.f2537b04180418041804180418) : null;
        } catch (Throwable th) {
            try {
                try {
                    kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("0Λ{~}\rΖΕΔtwv\u0006Ώ", (char) 177, (char) 2), String.class, cls, cls).invoke(null, "Ugymyg!cnbb6", (char) 247, (char) 2), th);
                } catch (Exception e) {
                    throw e;
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
        if (!Thread.interrupted()) {
            return kkmkmkVarArr;
        }
        String str = f1818b04220422;
        int i = f1821b0422042204220422;
        if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
            int iM1725b041D041D041D041D041D = m1725b041D041D041D041D041D();
            int i2 = f1821b0422042204220422;
            if (((f1824b0422042204220422 + i2) * i2) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                f1821b0422042204220422 = 2;
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            f1821b0422042204220422 = iM1725b041D041D041D041D041D;
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        try {
            kkmkkk.i(str, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0018҃glm~҈҉Ҋnst\u0006ҏ", '\f', ')', (char) 3), String.class, cls, cls).invoke(null, "t\b\u0011\u0003}\u007f:\u0003\u0007\f{\b\u0007\t\u0003\u00060ss\u0002qn~nl3&yluqxime", (char) 238, (char) 5));
            throw new InterruptedException();
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    /* JADX INFO: renamed from: bН041DН041D041D041D, reason: contains not printable characters */
    public boolean m1758b041D041D041D041D(kkxkxx.kkkxxx kkkxxxVar, boolean z, boolean z2) {
        String absolutePath = kkkxxxVar.f1761b041B041B041B.getFilesDir().getAbsolutePath();
        String strM2119b044E044E = new xxxxkk.kkkkxk(kkkxxxVar).m2119b044E044E();
        boolean zM1739b041D041D041D041D041D = m1739b041D041D041D041D041D(absolutePath, z, z2);
        int i = f1821b0422042204220422;
        if (((f1824b0422042204220422 + i) * i) % m1728b041D041D() != f1811b04220422042204220422) {
            f1821b0422042204220422 = 67;
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        if (!zM1739b041D041D041D041D041D) {
            FilenameFilter filenameFilter = new FilenameFilter() { // from class: com.threatmetrix.TrustDefender.kmmkkk.1

                /* JADX INFO: renamed from: b044A044Aъъъъ, reason: contains not printable characters */
                public static int f1839b044A044A = 1;

                /* JADX INFO: renamed from: b044Aъъъъъ, reason: contains not printable characters */
                public static int f1840b044A = 77;

                /* JADX INFO: renamed from: bъ044Aъъъъ, reason: contains not printable characters */
                public static int f1841b044A = 0;

                /* JADX INFO: renamed from: bъъ044Aъъъ, reason: contains not printable characters */
                public static int f1842b044A = 2;

                /* JADX INFO: renamed from: b041DН041D041D041DН, reason: contains not printable characters */
                public static int m1768b041D041D041D041D() {
                    return 74;
                }

                @Override // java.io.FilenameFilter
                public boolean accept(File file, String str) throws Exception {
                    int i2 = f1840b044A;
                    int i3 = f1839b044A044A;
                    int i4 = (i2 + i3) * i2;
                    int i5 = f1842b044A;
                    if (((i3 + i2) * i2) % i5 != f1841b044A) {
                        f1840b044A = m1768b041D041D041D041D();
                        f1841b044A = m1768b041D041D041D041D();
                    }
                    if (i4 % i5 != f1841b044A) {
                        f1840b044A = 66;
                        f1841b044A = m1768b041D041D041D041D();
                    }
                    String strM1425b043704370437 = wjjjjj.m1425b043704370437("pӛ@EFWӠӡӢGLM^ӧ", '/', (char) 4);
                    Class cls = Character.TYPE;
                    try {
                        return str.contains((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "D5?\u007f\t\u0003\n\u0004\u000f\f\u0007EJF", (char) 230, (char) 1));
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
            };
            File file = new File(strM2119b044E044E);
            int i2 = f1821b0422042204220422;
            if ((i2 * (f1824b0422042204220422 + i2)) % f1813b04220422042204220422 != 0) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            String[] list = file.list(filenameFilter);
            if (list != null && list.length != 0) {
                this.f1835b0422042204220422 = true;
            }
        }
        return this.f1838b042204220422;
    }

    /* JADX INFO: renamed from: bН041DН041DН041D, reason: contains not printable characters */
    public String[] m1759b041D041D041D(short[] sArr) throws Exception {
        try {
            if (this.f1838b042204220422) {
                return this.f1832b042204220422.findPermissions(sArr);
            }
            while (true) {
                try {
                    int[] iArr = new int[-1];
                } catch (Exception unused) {
                    f1821b0422042204220422 = 63;
                    try {
                        throw null;
                    } catch (Exception unused2) {
                        f1821b0422042204220422 = 52;
                        int i = 1;
                        while (true) {
                            try {
                                i /= 0;
                                int i2 = f1821b0422042204220422;
                                if (((f1824b0422042204220422 + i2) * i2) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                                    f1821b0422042204220422 = m1725b041D041D041D041D041D();
                                    f1811b04220422042204220422 = 9;
                                }
                            } catch (Exception unused3) {
                                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            String str = f1818b04220422;
            String strM1426b043704370437 = wjjjjj.m1426b043704370437("+֔֕{\u0001\u0002\u0013֛֚\u0002\u0007\b\u0019֠", (char) 221, 'i', (char) 3);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "\u0004\u0018,\"0 [ -#%z", '\f', ')', (char) 3), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x005d  */
    /* JADX INFO: renamed from: bН041DНН041D041D, reason: contains not printable characters */
    public List<String> m1760b041D041D041D(String str) throws InterruptedException {
        List<String> listAsList;
        Class cls = Character.TYPE;
        try {
            if (!this.f1838b042204220422 || str == null) {
                listAsList = null;
            } else {
                String[] fontList = this.f1832b042204220422.getFontList(str);
                int i = f1821b0422042204220422;
                if ((i * (f1824b0422042204220422 + i)) % f1813b04220422042204220422 != 0) {
                    f1821b0422042204220422 = 14;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
                if (fontList != null) {
                    listAsList = Arrays.asList(fontList);
                } else {
                    listAsList = null;
                }
            }
        } catch (Throwable th) {
            try {
                kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("2ؚ\u0002\u0007\b\u0019؟ؠء\t\u000e\u000f ئ", (char) 230, (char) 1), String.class, cls, cls).invoke(null, "\u001b-?3?-f)4(({", (char) 17, (char) 3), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        boolean zInterrupted = Thread.interrupted();
        int i2 = f1821b0422042204220422;
        if ((i2 * (f1824b0422042204220422 + i2)) % f1813b04220422042204220422 != 0) {
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            f1811b04220422042204220422 = 40;
        }
        if (!zInterrupted) {
            return listAsList;
        }
        try {
            kkmkkk.i(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("XǇ$'&5ǂǁǀ\u001d \u001f.ƻ", (char) 215, (char) 3), String.class, cls, cls).invoke(null, "Rgrfcg$nt{m{|\u0001|\u0002.su\u0006wv\tzzC8\u000e\u0003\u000e\f\u0015\b\u000e\b", (char) 211, (char) 4));
            throw new InterruptedException();
        } catch (InvocationTargetException e2) {
            throw e2.getCause();
        }
    }

    /* JADX INFO: renamed from: bНН041D041D041D041D, reason: contains not printable characters */
    public boolean m1761b041D041D041D041D() {
        int i = f1821b0422042204220422;
        if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        try {
            throw null;
        } catch (Exception unused) {
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            int i2 = 3;
            while (true) {
                try {
                    i2 /= 0;
                } catch (Exception unused2) {
                    f1821b0422042204220422 = 98;
                    while (true) {
                        try {
                            i2 /= 0;
                        } catch (Exception unused3) {
                            f1821b0422042204220422 = m1725b041D041D041D041D041D();
                            return this.f1838b042204220422;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: bНН041D041DН041D, reason: contains not printable characters */
    public void m1762b041D041D041D() {
        if (this.f1838b042204220422) {
            int i = f1821b0422042204220422;
            if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                f1821b0422042204220422 = 80;
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            if ((i * (f1824b0422042204220422 + i)) % m1728b041D041D() != 0) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            this.f1832b042204220422.finit();
        }
        this.f1838b042204220422 = false;
        this.f1837b042204220422 = false;
    }

    /* JADX INFO: renamed from: bНН041DН041D041D, reason: contains not printable characters */
    public String[] m1763b041D041D041D() throws Exception {
        String[] networkInfo;
        Class cls = Character.TYPE;
        int i = f1821b0422042204220422;
        if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        try {
            if (this.f1838b042204220422) {
                NativeGathererHelper nativeGathererHelper = this.f1832b042204220422;
                int i2 = f1821b0422042204220422;
                if ((i2 * (f1824b0422042204220422 + i2)) % f1813b04220422042204220422 != 0) {
                    f1821b0422042204220422 = 45;
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
                networkInfo = nativeGathererHelper.getNetworkInfo();
            } else {
                networkInfo = null;
            }
        } catch (Throwable th) {
            try {
                try {
                    kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("(Дw|}\u000fЙКЛ~\u0004\u0005\u0016Р", '\"', '\\', (char) 0), String.class, cls, cls).invoke(null, "j~\u0013\t\u0017\u0007B\u0007\u0014\n\fa", (char) 14, (char) 1), th);
                } catch (Exception e) {
                    throw e;
                }
            } catch (InvocationTargetException e2) {
                throw e2.getCause();
            }
        }
        if (!Thread.interrupted()) {
            return networkInfo;
        }
        try {
            kkmkkk.i(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437(" ։֊puv\b֏\u0590v{|\u000e֕", (char) 143, (char) 172, (char) 3), String.class, cls, cls, cls).invoke(null, "\u0004\u0017 \u0012\r\u000fI\u0012\u0016\u001b\u000b\u0017\u0016\u0018\u0012\u0015?\u0003\u0003\u0011\u0001}\u000e}{B5\t{\u0005\u0001\bx|t", (char) 231, (char) 230, (char) 2));
            throw new InterruptedException();
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    /* JADX INFO: renamed from: bНН041DНН041D, reason: contains not printable characters */
    public String[] m1764b041D041D(String[] strArr) throws Throwable {
        char c;
        char c2;
        char c3;
        String[] strArrCheckURLs;
        String str;
        Class cls = Character.TYPE;
        try {
            String str2 = f1818b04220422;
            StringBuilder sb = new StringBuilder();
            try {
                if (this.f1838b042204220422) {
                    c = 0;
                    c2 = '9';
                    c3 = 'p';
                    try {
                        str = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("*Ԕy~\u007f\u0011ԙԚԛ\u0001\u0006\u0007\u0018Ԡ", 'c', (char) 1), String.class, cls, cls).invoke(null, "1q\u0006ovxllum'", (char) 206, (char) 3);
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } else {
                    c = 0;
                    c2 = '9';
                    c3 = 'p';
                    try {
                        str = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0015\u0380`cbqͻͺ\u0379Y\\[jʹ", (char) 204, (char) 2), String.class, cls, cls).invoke(null, "88<f';%,.\"\"+#\\", (char) 18, (char) 3);
                        int i = f1821b0422042204220422;
                        if ((i * (f1824b0422042204220422 + i)) % f1813b04220422042204220422 != 0) {
                            f1821b0422042204220422 = 2;
                            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                        }
                    } catch (InvocationTargetException e2) {
                        throw e2.getCause();
                    }
                }
                sb.append(str);
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437(":ҥ\n\u000f\u0010!ҪҫҬ\u0011\u0016\u0017(ұ", (char) 29, (char) 4), String.class, cls, cls).invoke(null, "w\u001fIPJA}", (char) 29, (char) 4));
                    sb.append(this.f1830b04220422042204220422);
                    kkmkkk.i(str2, sb.toString());
                    strArrCheckURLs = (!this.f1838b042204220422 || strArr == null) ? null : this.f1832b042204220422.checkURLs(strArr);
                    int i2 = f1821b0422042204220422;
                    if ((i2 * (f1824b0422042204220422 + i2)) % f1813b04220422042204220422 != 0) {
                        f1821b0422042204220422 = m1725b041D041D041D041D041D();
                        f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                    }
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            } catch (Throwable th) {
                th = th;
                try {
                    kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("1ԛԜ\u0002\u0007\b\u0019ԡԢ\b\r\u000e\u001fԧ", (char) 27, (char) 178, (char) 3), String.class, cls, cls, cls).invoke(null, "\u0006\u001a.$2\"]\"/%'|", Character.valueOf(c3), Character.valueOf(c2), Character.valueOf(c)), th);
                    strArrCheckURLs = null;
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            }
        } catch (Throwable th2) {
            th = th2;
            c = 0;
            c2 = '9';
            c3 = 'p';
        }
        if (!Thread.interrupted()) {
            return strArrCheckURLs;
        }
        try {
            kkmkkk.i(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u001a҅ino\u0001ҊҋҌpuv\bґ", c3, c2, c), String.class, cls, cls).invoke(null, "\u0007\u001a#\u0015\u0010\u0012L\u0015\u0019\u001e\u000e\u001a\u0019\u001b\u0015\u0018B\u0006\u0006\u0014\u0004\u0001\u0011\u0001~E8\f~\b\u0004\u000b{\u007fw", (char) 204, (char) 2));
            throw new InterruptedException();
        } catch (InvocationTargetException e5) {
            throw e5.getCause();
        }
    }

    /* JADX INFO: renamed from: bННН041D041D041D, reason: contains not printable characters */
    public long m1765b041D041D041D(String str) throws Exception {
        while (true) {
            try {
                int[] iArr = new int[-1];
                int i = f1821b0422042204220422;
                if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                    f1821b0422042204220422 = m1725b041D041D041D041D041D();
                    f1811b04220422042204220422 = m1725b041D041D041D041D041D();
                }
            } catch (Exception unused) {
                f1821b0422042204220422 = 35;
                try {
                    if (this.f1838b042204220422) {
                        return this.f1832b042204220422.getTamperCode(str);
                    }
                    return 0L;
                } catch (Throwable th) {
                    String str2 = f1818b04220422;
                    String strM1425b043704370437 = wjjjjj.m1425b043704370437("2ؚ\u0002\u0007\b\u0019؟ؠء\t\u000e\u000f ئ", (char) 230, (char) 1);
                    Class cls = Character.TYPE;
                    try {
                        kkmkkk.e(str2, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "&:NDRB}BOEG\u001d", (char) 29, (char) 4), th);
                        return 0L;
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    } catch (Exception e2) {
                        throw e2;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: bННН041DН041D, reason: contains not printable characters */
    public void m1766b041D041D(kkxkxx.kkkxxx kkkxxxVar, int i, int i2, int i3) throws Exception {
        String[] strArrM1727b041D041D041D;
        Class cls = Character.TYPE;
        try {
            if (this.f1838b042204220422) {
                if (this.f1837b042204220422 && (i & 16) == 0) {
                    strArrM1727b041D041D041D = null;
                } else {
                    strArrM1727b041D041D041D = m1727b041D041D041D(kkkxxxVar.f1761b041B041B041B);
                    this.f1833b0422042204220422 = strArrM1727b041D041D041D;
                }
                if (!this.f1837b042204220422) {
                    this.f1832b042204220422.initPackageManager();
                    this.f1837b042204220422 = true;
                }
                this.f1832b042204220422.findPackages(strArrM1727b041D041D041D, i2, i3, i);
            }
            int i4 = f1821b0422042204220422;
            if (((f1824b0422042204220422 + i4) * i4) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                f1821b0422042204220422 = 14;
                f1811b04220422042204220422 = 59;
            }
        } catch (Throwable th) {
            try {
                kkmkkk.e(f1818b04220422, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437(",Жwzy\tБАЏpsr\u0002Њ", (char) 18, (char) 3), String.class, cls, cls).invoke(null, "x\u000b\u001d\u0011\u001d\u000bD\u0007\u0012\u0006\u0006Y", (char) 212, (char) 2), th);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
        if (Thread.interrupted()) {
            String str = f1818b04220422;
            int i5 = f1821b0422042204220422;
            if ((i5 * (f1824b0422042204220422 + i5)) % f1813b04220422042204220422 != 0) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            try {
                kkmkkk.i(str, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("sǢ?BAPǝǜǛ8;:Iǖ", (char) 206, (char) 3), String.class, cls, cls).invoke(null, "Rgrfcg$nt{m{|\u0001|\u0002.su\u0006wv\tzzC8\u000e\u0003\u000e\f\u0015\b\u000e\b", '}', (char) 0));
                throw new InterruptedException();
            } catch (InvocationTargetException e3) {
                throw e3.getCause();
            } catch (Exception e4) {
                throw e4;
            }
        }
    }

    /* JADX INFO: renamed from: bНННН041D041D, reason: contains not printable characters */
    public String m1767b041D041D(String str) throws Exception {
        int i = f1821b0422042204220422;
        if (((f1824b0422042204220422 + i) * i) % f1813b04220422042204220422 != f1811b04220422042204220422) {
            f1821b0422042204220422 = m1725b041D041D041D041D041D();
            f1811b04220422042204220422 = m1725b041D041D041D041D041D();
        }
        String config = null;
        try {
            if (this.f1838b042204220422 && str != null) {
                config = this.f1832b042204220422.getConfig(str);
            }
            if (((f1821b0422042204220422 + m1730b041D()) * f1821b0422042204220422) % f1813b04220422042204220422 != f1811b04220422042204220422) {
                f1821b0422042204220422 = m1725b041D041D041D041D041D();
                f1811b04220422042204220422 = m1725b041D041D041D041D041D();
            }
            return config;
        } catch (Throwable th) {
            String str2 = f1818b04220422;
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("Eΰί\u0010\u0013\u0012!ΪΩ\n\r\f\u001bΤ", '4', (char) 3);
            Class cls = Character.TYPE;
            try {
                kkmkkk.e(str2, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "4H\\R`P\fP]SU+", '.', 'H', (char) 0), th);
                return null;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
    }
}
