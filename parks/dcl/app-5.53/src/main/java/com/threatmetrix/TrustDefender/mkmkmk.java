package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class mkmkmk implements kkxxkk {

    /* JADX INFO: renamed from: b04420442т044204420442, reason: contains not printable characters */
    public static int f2130b04420442044204420442 = 2;

    /* JADX INFO: renamed from: b0442т0442044204420442, reason: contains not printable characters */
    public static int f2131b04420442044204420442 = 1;

    /* JADX INFO: renamed from: b0442ттт04420442, reason: contains not printable characters */
    private static final String f2132b044204420442 = kkmkkk.m1514b041D041D041D(mkmkmk.class);

    /* JADX INFO: renamed from: bт0442т044204420442, reason: contains not printable characters */
    public static int f2133b0442044204420442 = 28;

    /* JADX INFO: renamed from: bтт0442044204420442, reason: contains not printable characters */
    public static int f2134b0442044204420442;

    /* JADX INFO: renamed from: bтттт04420442, reason: contains not printable characters */
    private final ReentrantReadWriteLock f2143b04420442 = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: bт0442тт04420442, reason: contains not printable characters */
    private volatile boolean f2140b044204420442 = false;

    /* JADX INFO: renamed from: b04420442тт04420442, reason: contains not printable characters */
    private volatile boolean f2136b0442044204420442 = false;

    /* JADX INFO: renamed from: bтт0442т04420442, reason: contains not printable characters */
    private volatile boolean f2141b044204420442 = false;

    /* JADX INFO: renamed from: b0442т0442т04420442, reason: contains not printable characters */
    private volatile boolean f2137b0442044204420442 = false;

    /* JADX INFO: renamed from: bт04420442т04420442, reason: contains not printable characters */
    private volatile boolean f2139b0442044204420442 = false;

    /* JADX INFO: renamed from: b044204420442т04420442, reason: contains not printable characters */
    private volatile boolean f2135b04420442044204420442 = false;

    /* JADX INFO: renamed from: bттт044204420442, reason: contains not printable characters */
    private CountDownLatch f2142b044204420442 = null;

    /* JADX INFO: renamed from: b0442тт044204420442, reason: contains not printable characters */
    private CountDownLatch f2138b0442044204420442 = null;

    /* JADX INFO: renamed from: b041F041F041F041F041FП, reason: contains not printable characters */
    public static int m1891b041F041F041F041F041F() {
        return 84;
    }

    /* JADX INFO: renamed from: b041FП041FПП041F, reason: contains not printable characters */
    private CountDownLatch m1892b041F041F041F(boolean z) {
        this.f2143b04420442.readLock().lock();
        try {
            if (!this.f2139b0442044204420442 || this.f2138b0442044204420442 == null || (z && !this.f2135b04420442044204420442)) {
                this.f2143b04420442.readLock().unlock();
                return null;
            }
            CountDownLatch countDownLatch = this.f2138b0442044204420442;
            ReentrantReadWriteLock reentrantReadWriteLock = this.f2143b04420442;
            int i = f2133b0442044204420442;
            int i2 = f2131b04420442044204420442;
            int i3 = f2130b04420442044204420442;
            if (((i + i2) * i) % i3 != f2134b0442044204420442) {
                if ((i * (i2 + i)) % i3 != 0) {
                    f2133b0442044204420442 = m1891b041F041F041F041F041F();
                    f2134b0442044204420442 = 93;
                }
                f2133b0442044204420442 = m1891b041F041F041F041F041F();
                f2134b0442044204420442 = m1891b041F041F041F041F041F();
            }
            reentrantReadWriteLock.readLock().unlock();
            return countDownLatch;
        } catch (Throwable th) {
            this.f2143b04420442.readLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: bП041F041F041F041FП, reason: contains not printable characters */
    public static int m1893b041F041F041F041F() {
        return 1;
    }

    /* JADX INFO: renamed from: bППППП041F, reason: contains not printable characters */
    public static int m1894b041F() {
        return 2;
    }

    /* JADX INFO: renamed from: b041F041F041F041FП041F, reason: contains not printable characters */
    public boolean m1895b041F041F041F041F041F() {
        this.f2143b04420442.writeLock().lock();
        try {
            if (!this.f2136b0442044204420442) {
                this.f2136b0442044204420442 = true;
                this.f2141b044204420442 = false;
                this.f2143b04420442.writeLock().unlock();
                return true;
            }
            ReentrantReadWriteLock reentrantReadWriteLock = this.f2143b04420442;
            int i = f2133b0442044204420442;
            if (((f2131b04420442044204420442 + i) * i) % f2130b04420442044204420442 != f2134b0442044204420442) {
                int iM1891b041F041F041F041F041F = m1891b041F041F041F041F041F();
                if ((iM1891b041F041F041F041F041F * (f2131b04420442044204420442 + iM1891b041F041F041F041F041F)) % f2130b04420442044204420442 != 0) {
                    f2133b0442044204420442 = m1891b041F041F041F041F041F();
                    f2134b0442044204420442 = m1891b041F041F041F041F041F();
                }
                f2133b0442044204420442 = 64;
                f2134b0442044204420442 = 13;
            }
            reentrantReadWriteLock.writeLock().unlock();
            return false;
        } catch (Throwable th) {
            this.f2143b04420442.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b041F041F041FПП041F, reason: contains not printable characters */
    public boolean m1896b041F041F041F041F() {
        CountDownLatch countDownLatch;
        this.f2143b04420442.readLock().lock();
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f2133b0442044204420442 = m1891b041F041F041F041F041F();
                try {
                    if (this.f2140b044204420442) {
                        countDownLatch = this.f2142b044204420442;
                        if (((f2133b0442044204420442 + m1893b041F041F041F041F()) * f2133b0442044204420442) % f2130b04420442044204420442 != f2134b0442044204420442) {
                            f2133b0442044204420442 = m1891b041F041F041F041F041F();
                            f2134b0442044204420442 = m1891b041F041F041F041F041F();
                        }
                    } else {
                        countDownLatch = null;
                    }
                    return countDownLatch != null && countDownLatch.getCount() > 0;
                } finally {
                    this.f2143b04420442.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: b041F041FП041FП041F, reason: contains not printable characters */
    public void m1897b041F041F041F041F() {
        this.f2143b04420442.writeLock().lock();
        try {
            this.f2140b044204420442 = false;
            this.f2136b0442044204420442 = false;
            this.f2139b0442044204420442 = false;
            this.f2135b04420442044204420442 = false;
            this.f2137b0442044204420442 = false;
            this.f2141b044204420442 = false;
        } finally {
            int i = f2133b0442044204420442;
            if ((i * (m1893b041F041F041F041F() + i)) % f2130b04420442044204420442 != 0) {
                int iM1891b041F041F041F041F041F = m1891b041F041F041F041F041F();
                f2133b0442044204420442 = iM1891b041F041F041F041F041F;
                f2130b04420442044204420442 = 25;
                if (((f2131b04420442044204420442 + iM1891b041F041F041F041F041F) * iM1891b041F041F041F041F041F) % 25 != f2134b0442044204420442) {
                    f2133b0442044204420442 = 61;
                    f2134b0442044204420442 = m1891b041F041F041F041F041F();
                }
            }
            this.f2143b04420442.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: b041F041FППП041F, reason: contains not printable characters */
    public void m1898b041F041F041F() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f2143b04420442;
        int i = f2133b0442044204420442;
        int i2 = (f2131b04420442044204420442 + i) * i;
        int iM1891b041F041F041F041F041F = m1891b041F041F041F041F041F();
        if ((iM1891b041F041F041F041F041F * (f2131b04420442044204420442 + iM1891b041F041F041F041F041F)) % f2130b04420442044204420442 != 0) {
            f2133b0442044204420442 = m1891b041F041F041F041F041F();
            f2134b0442044204420442 = m1891b041F041F041F041F041F();
        }
        if (i2 % f2130b04420442044204420442 != f2134b0442044204420442) {
            f2133b0442044204420442 = m1891b041F041F041F041F041F();
            f2134b0442044204420442 = m1891b041F041F041F041F041F();
        }
        reentrantReadWriteLock.writeLock().lock();
        try {
            this.f2136b0442044204420442 = false;
        } finally {
            this.f2143b04420442.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: b041FП041F041FП041F, reason: contains not printable characters */
    public boolean m1899b041F041F041F041F() throws Exception {
        String str = f2132b044204420442;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u0011ӻ`efwԀԁԂglm~ԇ", (char) 173, (char) 0);
        Class cls = Character.TYPE;
        try {
            kkmkkk.i(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "J|{krtwkog\u001frl\u001c^[g[\\b\u0015XbBRSZOTQ>MJV", ';', (char) 5));
            this.f2143b04420442.writeLock().lock();
            try {
                if (this.f2137b0442044204420442) {
                    return false;
                }
                this.f2137b0442044204420442 = true;
                return this.f2139b0442044204420442;
            } finally {
                int i = f2133b0442044204420442;
                if (((f2131b04420442044204420442 + i) * i) % f2130b04420442044204420442 != f2134b0442044204420442) {
                    f2133b0442044204420442 = m1891b041F041F041F041F041F();
                    f2134b0442044204420442 = 11;
                }
                this.f2143b04420442.writeLock().unlock();
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX INFO: renamed from: b041FПП041FП041F, reason: contains not printable characters */
    public boolean m1900b041F041F041F() {
        this.f2143b04420442.readLock().lock();
        if (((f2133b0442044204420442 + m1893b041F041F041F041F()) * f2133b0442044204420442) % f2130b04420442044204420442 != f2134b0442044204420442) {
            f2133b0442044204420442 = m1891b041F041F041F041F041F();
            f2134b0442044204420442 = m1891b041F041F041F041F041F();
        }
        try {
            return this.f2136b0442044204420442;
        } finally {
            this.f2143b04420442.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: b041FППП041F041F, reason: contains not printable characters */
    public boolean m1901b041F041F041F(int i) throws Exception {
        CountDownLatch countDownLatch;
        boolean zAwait;
        this.f2143b04420442.readLock().lock();
        try {
            boolean z = this.f2140b044204420442;
            Class cls = Character.TYPE;
            boolean z2 = false;
            if (!z || (countDownLatch = this.f2142b044204420442) == null) {
                String str = f2132b044204420442;
                int i2 = f2133b0442044204420442;
                if (((f2131b04420442044204420442 + i2) * i2) % f2130b04420442044204420442 != f2134b0442044204420442) {
                    f2133b0442044204420442 = 41;
                    f2134b0442044204420442 = 13;
                }
                try {
                    kkmkkk.i(str, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("9Τ\u0005\b\u0007\u0016ΟΞΝ}\u0001\u007f\u000fΘ", '8', (char) 3), String.class, cls, cls).invoke(null, "(,&0Z((,V\u001f#S#$ \u0017!\u0013 \u001fVI\u0017\u0017\u001b\u000e\u000e\u0012\nA\u0015\u000f>\u0015}\u0005\u000f9~\u0007\t", '`', (char) 5));
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            } else {
                this.f2143b04420442.readLock().unlock();
                String str2 = f2132b044204420442;
                try {
                    try {
                        kkmkkk.i(str2, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u007fϪKNM\\ϥϤϣDGFUϞ", 'b', (char) 2), String.class, cls, cls).invoke(null, "Ybisgkc\u001b`hj\u0017_c]g\u0012e_\u000fQ\\Y[VN\\L", 'T', (char) 3));
                        try {
                            zAwait = countDownLatch.await(i, TimeUnit.MILLISECONDS);
                            if (!zAwait) {
                                try {
                                    try {
                                        String str3 = (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("kϖ7:9HϑϐϏ032Aϊ", ';', (char) 5), String.class, cls, cls).invoke(null, "q\u0006\t\u007f}8\u0007\f\n4\u000bsz\u0005x|t,qy{(ptnx#vp bmjlg_m]", 'b', (char) 2);
                                        int i3 = f2133b0442044204420442;
                                        if ((i3 * (f2131b04420442044204420442 + i3)) % f2130b04420442044204420442 != 0) {
                                            f2133b0442044204420442 = m1891b041F041F041F041F041F();
                                            f2134b0442044204420442 = 95;
                                        }
                                        kkmkkk.e(str2, str3);
                                    } catch (InvocationTargetException e2) {
                                        throw e2.getCause();
                                    }
                                } catch (InterruptedException e3) {
                                    e = e3;
                                    try {
                                        kkmkkk.e(f2132b044204420442, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("+Җz\u007f\u0001\u0012қҜҝ\u0002\u0007\b\u0019Ң", (char) 128, '8', (char) 0), String.class, cls, cls).invoke(null, ".7>H<@8o5=?k482<f:4c&1.0+#1!Z#',\u001c(')#&\u0016\u0014", '8', (char) 3), e);
                                    } catch (InvocationTargetException e4) {
                                        throw e4.getCause();
                                    } catch (Exception e5) {
                                        throw e5;
                                    }
                                }
                            }
                        } catch (InterruptedException e6) {
                            e = e6;
                            zAwait = false;
                        }
                        this.f2143b04420442.readLock().lock();
                        try {
                            if (this.f2140b044204420442 && zAwait) {
                                z2 = true;
                            }
                        } finally {
                            this.f2143b04420442.readLock().unlock();
                        }
                    } catch (Exception e7) {
                        throw e7;
                    }
                } catch (InvocationTargetException e8) {
                    throw e8.getCause();
                }
            }
            return z2;
        } catch (Throwable th) {
            this.f2143b04420442.readLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b041FПППП041F, reason: contains not printable characters */
    public boolean m1902b041F041F() {
        int i = f2133b0442044204420442;
        if (((f2131b04420442044204420442 + i) * i) % f2130b04420442044204420442 != f2134b0442044204420442) {
            f2133b0442044204420442 = m1891b041F041F041F041F041F();
            f2134b0442044204420442 = m1891b041F041F041F041F041F();
        }
        this.f2143b04420442.writeLock().lock();
        try {
            if (!this.f2141b044204420442) {
                return false;
            }
            this.f2141b044204420442 = false;
            this.f2137b0442044204420442 = false;
            return true;
        } finally {
            this.f2143b04420442.writeLock().unlock();
        }
    }

    /* JADX INFO: renamed from: bП041F041F041FП041F, reason: contains not printable characters */
    public boolean m1903b041F041F041F041F() {
        this.f2143b04420442.writeLock().lock();
        try {
            if (this.f2140b044204420442) {
                if (((f2133b0442044204420442 + m1893b041F041F041F041F()) * f2133b0442044204420442) % f2130b04420442044204420442 != f2134b0442044204420442) {
                    f2133b0442044204420442 = m1891b041F041F041F041F041F();
                    f2134b0442044204420442 = m1891b041F041F041F041F041F();
                }
                return false;
            }
            this.f2140b044204420442 = true;
            CountDownLatch countDownLatch = new CountDownLatch(1);
            int i = f2133b0442044204420442;
            if ((i * (f2131b04420442044204420442 + i)) % f2130b04420442044204420442 != 0) {
                f2133b0442044204420442 = 52;
                f2134b0442044204420442 = 0;
            }
            this.f2142b044204420442 = countDownLatch;
            return true;
        } finally {
            this.f2143b04420442.writeLock().unlock();
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX INFO: renamed from: bП041F041FПП041F, reason: contains not printable characters */
    public boolean m1904b041F041F041F() {
        boolean z;
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f2133b0442044204420442 = m1891b041F041F041F041F041F();
                this.f2143b04420442.readLock().lock();
                try {
                    CountDownLatch countDownLatch = this.f2142b044204420442;
                    if (!this.f2140b044204420442 || countDownLatch == null) {
                        z = false;
                    } else {
                        long count = countDownLatch.getCount();
                        int i = f2133b0442044204420442;
                        if (((f2131b04420442044204420442 + i) * i) % f2130b04420442044204420442 != f2134b0442044204420442) {
                            f2133b0442044204420442 = 26;
                            f2134b0442044204420442 = m1891b041F041F041F041F041F();
                        }
                        if (count == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    return z;
                } finally {
                    this.f2143b04420442.readLock().unlock();
                }
            }
        }
    }

    /* JADX INFO: renamed from: bП041FП041FП041F, reason: contains not printable characters */
    public boolean m1905b041F041F041F(boolean z) {
        int i = 0;
        while (true) {
            try {
                i /= 0;
            } catch (Exception unused) {
                f2133b0442044204420442 = 53;
                while (true) {
                    try {
                        i /= 0;
                        if (((m1891b041F041F041F041F041F() + m1893b041F041F041F041F()) * m1891b041F041F041F041F041F()) % f2130b04420442044204420442 != f2134b0442044204420442) {
                            f2133b0442044204420442 = 84;
                            f2134b0442044204420442 = m1891b041F041F041F041F041F();
                        }
                    } catch (Exception unused2) {
                        f2133b0442044204420442 = 54;
                        CountDownLatch countDownLatchM1892b041F041F041F = m1892b041F041F041F(z);
                        return countDownLatchM1892b041F041F041F != null && countDownLatchM1892b041F041F041F.getCount() > 0;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX INFO: renamed from: bП041FПП041F041F, reason: contains not printable characters */
    public boolean m1906b041F041F041F(boolean z, Long l) throws Exception {
        char cAwait = 1;
        cAwait = 1;
        CountDownLatch countDownLatchM1892b041F041F041F = m1892b041F041F041F(z);
        if (countDownLatchM1892b041F041F041F == null) {
            return true;
        }
        String str = f2132b044204420442;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("mӘ=BCTӝӞӟDIJ[Ӥ", (char) 138, (char) 0);
        Class cls = Character.TYPE;
        try {
            try {
                kkmkkk.i(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "&\u0011\u001a&x#'\t\u001a\u0019'sZ\u0013\u001e'3)/)b*48f;,+9kA=n3@?C@:J<", (char) 173, (char) 0));
                try {
                    try {
                        if (l == null) {
                            countDownLatchM1892b041F041F041F.await();
                            while (true) {
                                try {
                                    int[] iArr = new int[-1];
                                } catch (Exception unused) {
                                    int iM1891b041F041F041F041F041F = m1891b041F041F041F041F041F();
                                    f2133b0442044204420442 = iM1891b041F041F041F041F041F;
                                    this = iM1891b041F041F041F041F041F;
                                }
                            }
                        } else {
                            cAwait = countDownLatchM1892b041F041F041F.await(l.longValue(), TimeUnit.MILLISECONDS);
                            this = this;
                        }
                        try {
                            throw null;
                        } catch (Exception unused2) {
                            f2133b0442044204420442 = m1891b041F041F041F041F041F();
                            return cAwait == true ? 1 : 0;
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (InterruptedException e2) {
                    if (this.isCancelled()) {
                        try {
                            kkmkkk.i(f2132b044204420442, (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("jєѓ587Fюэ/21@ш", (char) 183, (char) 191, cAwait), String.class, cls, cls, cls).invoke(null, "\u007fhoyJrtTc`l7\u001cdhm]ihjdgWU\u0010Qg\rOLXLMS", (char) 183, (char) 191, (char) 1));
                            return false;
                        } catch (InvocationTargetException e3) {
                            throw e3.getCause();
                        }
                    }
                    try {
                        kkmkkk.e(f2132b044204420442, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Gʴʳ\u0012\u0015\u0014#ʮʭ\f\u000f\u000e\u001dʨ", (char) 204, (char) 5), String.class, cls, cls, cls).invoke(null, "I29C\u0014<>\u001e-*6\u0001e\u001c%,6*.&]#+-Y,\u001b\u0018$T(\"Q\u0014\u001f\u001c\u001e\u0019\u0011\u001f\u000fH\u0011\u0015\u001a\n\u0016\u0015\u0017\u0011\u0014\u0004\u0002", 'l', (char) 189, (char) 1), e2);
                        return false;
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                }
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (Exception e6) {
            throw e6;
        }
    }

    /* JADX INFO: renamed from: bП041FППП041F, reason: contains not printable characters */
    public void m1907b041F041F(boolean z) {
        this.f2143b04420442.readLock().lock();
        try {
            this.f2140b044204420442 = z;
            CountDownLatch countDownLatch = this.f2142b044204420442;
            this.f2143b04420442.readLock().unlock();
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } catch (Throwable th) {
            ReentrantReadWriteLock reentrantReadWriteLock = this.f2143b04420442;
            int i = f2133b0442044204420442;
            if (((f2131b04420442044204420442 + i) * i) % f2130b04420442044204420442 != f2134b0442044204420442) {
                f2133b0442044204420442 = 57;
                f2134b0442044204420442 = m1891b041F041F041F041F041F();
            }
            reentrantReadWriteLock.readLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: bПП041F041FП041F, reason: contains not printable characters */
    public boolean m1908b041F041F041F() {
        int i = f2133b0442044204420442;
        if (((f2131b04420442044204420442 + i) * i) % f2130b04420442044204420442 != f2134b0442044204420442) {
            f2133b0442044204420442 = m1891b041F041F041F041F041F();
            f2134b0442044204420442 = 1;
        }
        this.f2143b04420442.writeLock().lock();
        try {
            if (this.f2141b044204420442) {
                this.f2143b04420442.writeLock().unlock();
                return false;
            }
            this.f2141b044204420442 = true;
            this.f2143b04420442.writeLock().unlock();
            int i2 = f2133b0442044204420442;
            if ((i2 * (f2131b04420442044204420442 + i2)) % m1894b041F() != 0) {
                f2133b0442044204420442 = 89;
                f2134b0442044204420442 = 78;
            }
            return true;
        } catch (Throwable th) {
            this.f2143b04420442.writeLock().unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: bПП041FПП041F, reason: contains not printable characters */
    public void m1909b041F041F() {
        CountDownLatch countDownLatch;
        this.f2143b04420442.readLock().lock();
        try {
            if (this.f2139b0442044204420442) {
                this.f2139b0442044204420442 = false;
                this.f2137b0442044204420442 = false;
                this.f2135b04420442044204420442 = false;
                countDownLatch = this.f2138b0442044204420442;
                int iM1891b041F041F041F041F041F = m1891b041F041F041F041F041F();
                if ((iM1891b041F041F041F041F041F * (f2131b04420442044204420442 + iM1891b041F041F041F041F041F)) % f2130b04420442044204420442 != 0) {
                    f2133b0442044204420442 = m1891b041F041F041F041F041F();
                    f2134b0442044204420442 = 83;
                }
            } else {
                countDownLatch = null;
            }
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        } finally {
            this.f2143b04420442.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: bППП041FП041F, reason: contains not printable characters */
    public boolean m1910b041F041F() {
        int i = f2133b0442044204420442;
        if ((i * (f2131b04420442044204420442 + i)) % f2130b04420442044204420442 != 0) {
            f2133b0442044204420442 = 30;
            f2134b0442044204420442 = 26;
        }
        this.f2143b04420442.readLock().lock();
        try {
            return this.f2140b044204420442;
        } finally {
            this.f2143b04420442.readLock().unlock();
        }
    }

    /* JADX INFO: renamed from: bПППП041F041F, reason: contains not printable characters */
    public boolean m1911b041F041F(boolean z) {
        this.f2143b04420442.writeLock().lock();
        try {
            if (!this.f2139b0442044204420442) {
                boolean z2 = this.f2137b0442044204420442;
                int i = f2133b0442044204420442;
                int i2 = f2131b04420442044204420442;
                int i3 = i * (i + i2);
                int i4 = f2130b04420442044204420442;
                if (i3 % i4 != 0) {
                    f2133b0442044204420442 = 49;
                    f2134b0442044204420442 = 4;
                    if (((i2 + 49) * 49) % i4 != 4) {
                        f2133b0442044204420442 = 43;
                        f2134b0442044204420442 = m1891b041F041F041F041F041F();
                    }
                }
                if (!z2) {
                    this.f2139b0442044204420442 = true;
                    this.f2138b0442044204420442 = new CountDownLatch(1);
                    this.f2135b04420442044204420442 = z;
                    this.f2143b04420442.writeLock().unlock();
                    return true;
                }
                String str = f2132b044204420442;
                String strM1426b043704370437 = wjjjjj.m1426b043704370437("4ҝҜ~\u0002\u0001\u0010җҖx{z\nґ", 'l', (char) 189, (char) 1);
                Class cls = Character.TYPE;
                try {
                    kkmkkk.i(str, (String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls, cls).invoke(null, "<>,>A!21?@<B<\u0010v9;IMPBB\u000b\u007fNCUOJJ\u0007I\\\nNM[QT\\]WW", (char) 128, '8', (char) 0));
                    this.f2137b0442044204420442 = false;
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            this.f2143b04420442.writeLock().unlock();
            return false;
        } catch (Throwable th) {
            this.f2143b04420442.writeLock().unlock();
            throw th;
        }
    }

    @Override // com.threatmetrix.TrustDefender.kkxxkk
    public boolean isCancelled() {
        this.f2143b04420442.readLock().lock();
        try {
            boolean z = this.f2141b044204420442;
            this.f2143b04420442.readLock().unlock();
            return z;
        } catch (Throwable th) {
            this.f2143b04420442.readLock().unlock();
            if (((f2133b0442044204420442 + m1893b041F041F041F041F()) * f2133b0442044204420442) % f2130b04420442044204420442 != f2134b0442044204420442) {
                f2133b0442044204420442 = 0;
                int iM1891b041F041F041F041F041F = m1891b041F041F041F041F041F();
                f2134b0442044204420442 = iM1891b041F041F041F041F041F;
                int i = f2133b0442044204420442;
                if (((f2131b04420442044204420442 + i) * i) % f2130b04420442044204420442 != iM1891b041F041F041F041F041F) {
                    f2133b0442044204420442 = m1891b041F041F041F041F041F();
                    f2134b0442044204420442 = 72;
                }
            }
            throw th;
        }
    }
}
