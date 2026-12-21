package com.threatmetrix.TrustDefender;

import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
public class kkmmkk {

    /* JADX INFO: renamed from: b044A044A044A044Aъ044A, reason: contains not printable characters */
    public static int f1592b044A044A044A044A044A = 0;

    /* JADX INFO: renamed from: b044A044A044Aъъ044A, reason: contains not printable characters */
    private static final String f1593b044A044A044A044A;

    /* JADX INFO: renamed from: b044Aъъ044Aъ044A, reason: contains not printable characters */
    private static final boolean f1594b044A044A044A;

    /* JADX INFO: renamed from: b044Aъъъ044A044A, reason: contains not printable characters */
    public static int f1595b044A044A044A = 2;

    /* JADX INFO: renamed from: bъ044A044A044Aъ044A, reason: contains not printable characters */
    public static int f1596b044A044A044A044A = 69;

    /* JADX INFO: renamed from: bъъъ044Aъ044A, reason: contains not printable characters */
    public static final Executor f1597b044A044A;

    /* JADX INFO: renamed from: bъъъъ044A044A, reason: contains not printable characters */
    public static int f1598b044A044A = 1;

    /* JADX INFO: renamed from: b044A044Aъ044Aъ044A, reason: contains not printable characters */
    private final ReadWriteLock f1599b044A044A044A044A;

    /* JADX INFO: renamed from: b044Aъ044A044Aъ044A, reason: contains not printable characters */
    private final Lock f1600b044A044A044A044A;

    /* JADX INFO: renamed from: bъ044Aъ044Aъ044A, reason: contains not printable characters */
    private final ArrayList<kmmmkk> f1601b044A044A044A = new ArrayList<>();

    /* JADX INFO: renamed from: bъъ044A044Aъ044A, reason: contains not printable characters */
    private final Lock f1602b044A044A044A;

    public final class mkmmkk implements Runnable {

        /* JADX INFO: renamed from: b044A044Aъъ044A044A, reason: contains not printable characters */
        public static int f1603b044A044A044A044A = 65;

        /* JADX INFO: renamed from: b044Aъ044Aъ044A044A, reason: contains not printable characters */
        public static int f1604b044A044A044A044A = 2;

        /* JADX INFO: renamed from: bъ044A044Aъ044A044A, reason: contains not printable characters */
        public static int f1605b044A044A044A044A = 0;

        /* JADX INFO: renamed from: bъъ044Aъ044A044A, reason: contains not printable characters */
        public static int f1606b044A044A044A = 1;

        /* JADX INFO: renamed from: bъ044Aъъ044A044A, reason: contains not printable characters */
        public final Thread f1607b044A044A044A;

        public mkmmkk(Thread thread) {
            this.f1607b044A044A044A = thread;
        }

        /* JADX INFO: renamed from: b04190419ЙЙ04190419, reason: contains not printable characters */
        public static int m1556b0419041904190419() {
            return 94;
        }

        @Override // java.lang.Runnable
        public void run() throws Exception {
            String strM1548b041904190419 = kkmmkk.m1548b041904190419();
            StringBuilder sb = new StringBuilder();
            String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u0017ЁЀadcrϻϺ[^]lϵ", 'K', (char) 2);
            Class cls = Character.TYPE;
            try {
                String str = (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls, cls).invoke(null, "\ty\u0002vz~v.vz\u007fo{z|vy$wq!THB7\u001c", (char) 193, 'W', (char) 1);
                int i = f1603b044A044A044A044A;
                if ((i * (f1606b044A044A044A + i)) % f1604b044A044A044A044A != 0) {
                    f1603b044A044A044A044A = 46;
                    f1606b044A044A044A = m1556b0419041904190419();
                }
                sb.append(str);
                sb.append(this.f1607b044A044A044A.getId());
                kkmkkk.i(strM1548b041904190419, sb.toString());
                this.f1607b044A044A044A.interrupt();
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x007d  */
    static {
        boolean z;
        String strM1514b041D041D041D = kkmkkk.m1514b041D041D041D(kkmmkk.class);
        f1593b044A044A044A044A = strM1514b041D041D041D;
        f1597b044A044A = Executors.newFixedThreadPool(6);
        String strM1426b043704370437 = wjjjjj.m1426b043704370437("wϢCFETϝϜϛ<?>Mϖ", (char) 193, 'W', (char) 1);
        Class cls = Character.TYPE;
        try {
            String property = System.getProperty((String) gdddgd.class.getMethod(strM1426b043704370437, String.class, cls, cls).invoke(null, "^ThR\u001ee[\u001bbP\\\\QVT", '\f', (char) 2));
            if (property != null) {
                try {
                    z = property.equals((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("xѤHMN_ѩѪѫOTUfѰ", (char) 22, (char) 0), String.class, cls, cls).invoke(null, "UPQNO", (char) 173, (char) 5));
                } catch (InvocationTargetException e) {
                    throw e.getCause();
                }
            }
            f1594b044A044A044A = z;
            if (z) {
                try {
                    String str = (String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\\ׅ׆-23D\u05cb\u05cc389Jב", (char) 216, (char) 159, (char) 3), String.class, cls, cls, cls).invoke(null, "<mkhcm kqlr-/'ln~po\u0002ss<1sv\t~\rx\r\u0003\t\u0003<\u0004\u007f\f\r\u0004\u0004\u0007\u0010E\u0019\u0017\u001e\u001e\u0014\u001a\u0012", (char) 216, (char) 159, (char) 3);
                    int iM1546b0419041904190419 = f1596b044A044A044A044A + m1546b0419041904190419();
                    int i = f1596b044A044A044A044A;
                    int i2 = f1595b044A044A044A;
                    if ((iM1546b0419041904190419 * i) % i2 != f1592b044A044A044A044A044A) {
                        if ((i * (f1598b044A044A + i)) % i2 != 0) {
                            f1596b044A044A044A044A = m1547b0419041904190419();
                            f1592b044A044A044A044A044A = m1547b0419041904190419();
                        }
                        f1596b044A044A044A044A = m1547b0419041904190419();
                        f1592b044A044A044A044A044A = m1547b0419041904190419();
                    }
                    kkmkkk.i(strM1514b041D041D041D, str);
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        }
    }

    public kkmmkk() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f1599b044A044A044A044A = reentrantReadWriteLock;
        this.f1602b044A044A044A = reentrantReadWriteLock.readLock();
        this.f1600b044A044A044A044A = reentrantReadWriteLock.writeLock();
    }

    /* JADX INFO: renamed from: b041904190419Й04190419, reason: contains not printable characters */
    public static int m1543b04190419041904190419() {
        return 2;
    }

    /* JADX INFO: renamed from: b04190419Й041904190419, reason: contains not printable characters */
    private static void m1544b04190419041904190419(Thread thread) {
        Executor executor = f1597b044A044A;
        mkmmkk mkmmkkVar = new mkmmkk(thread);
        int i = f1596b044A044A044A044A;
        if ((i * (f1598b044A044A + i)) % f1595b044A044A044A != 0) {
            f1596b044A044A044A044A = m1547b0419041904190419();
            f1592b044A044A044A044A044A = 10;
        }
        executor.execute(mkmmkkVar);
        int i2 = f1596b044A044A044A044A;
        if ((i2 * (f1598b044A044A + i2)) % f1595b044A044A044A != 0) {
            f1596b044A044A044A044A = m1547b0419041904190419();
            f1592b044A044A044A044A044A = 39;
        }
    }

    /* JADX INFO: renamed from: b0419Й0419041904190419, reason: contains not printable characters */
    private void m1545b04190419041904190419() {
        Iterator<kmmmkk> it = this.f1601b044A044A044A.iterator();
        while (it.hasNext()) {
            m1544b04190419041904190419(it.next());
            int i = f1596b044A044A044A044A;
            if (((f1598b044A044A + i) * i) % f1595b044A044A044A != f1592b044A044A044A044A044A) {
                f1596b044A044A044A044A = 67;
                f1592b044A044A044A044A044A = 74;
            }
        }
    }

    /* JADX INFO: renamed from: b0419ЙЙ041904190419, reason: contains not printable characters */
    public static int m1546b0419041904190419() {
        return 1;
    }

    /* JADX INFO: renamed from: bЙ04190419Й04190419, reason: contains not printable characters */
    public static int m1547b0419041904190419() {
        return 54;
    }

    /* JADX INFO: renamed from: bЙЙ0419Й04190419, reason: contains not printable characters */
    public static /* synthetic */ String m1548b041904190419() {
        String str = f1593b044A044A044A044A;
        int i = f1596b044A044A044A044A;
        if ((i * (f1598b044A044A + i)) % f1595b044A044A044A != 0) {
            f1596b044A044A044A044A = 35;
            f1592b044A044A044A044A044A = 5;
        }
        return str;
    }

    /* JADX INFO: renamed from: bЙЙЙ041904190419, reason: contains not printable characters */
    public static int m1549b041904190419() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v4, types: [boolean, char] */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX INFO: renamed from: bП041FПППП, reason: contains not printable characters */
    public static boolean m1550b041F(Thread thread, boolean z, int i) throws Exception {
        int i2;
        boolean z2;
        ?? r16;
        String str = f1593b044A044A044A044A;
        StringBuilder sb = new StringBuilder();
        char c = 212;
        ?? r5 = 0;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("8Ԣ\b\r\u000e\u001fԧԨԩ\u000f\u0014\u0015&Ԯ", (char) 212, (char) 0);
        Class cls = Character.TYPE;
        try {
            try {
                sb.append((String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "~gnxlph emo\u001cobk]XZ\u0015hb\u0012T_\\^YQ_O\t\u0015\u0007", (char) 247, (char) 2));
                sb.append(thread.getId());
                kkmkkk.i(str, sb.toString());
                if (f1594b044A044A044A) {
                    int i3 = i / 100;
                    i2 = 100;
                    if (i3 >= 100) {
                        i2 = i3;
                    }
                } else {
                    i2 = i;
                }
                boolean z3 = false;
                int i4 = 0;
                while (true) {
                    try {
                        thread.join(i2);
                        c = c;
                        r16 = r5 == true ? 1 : 0;
                        z2 = z3;
                    } catch (InterruptedException e) {
                        if (z) {
                            try {
                                kkmkkk.i(f1593b044A044A044A044A, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Vр\"%$3лкй\u001b\u001e\u001d,д", '\f', (char) 2), String.class, cls, cls).invoke(null, "\\OXJEG\u0002KOHL", '\b', (char) 3), e);
                            } catch (InvocationTargetException e2) {
                                throw e2.getCause();
                            }
                        }
                        int i5 = f1596b044A044A044A044A;
                        if (((f1598b044A044A + i5) * i5) % m1543b04190419041904190419() != f1592b044A044A044A044A044A) {
                            f1596b044A044A044A044A = 45;
                            f1592b044A044A044A044A044A = m1547b0419041904190419();
                        }
                        z2 = true;
                        r16 = r5;
                    }
                    i4 += i2;
                    if (!thread.isAlive() || i4 >= i || z2) {
                        break;
                    }
                    r5 = r16;
                    c = c;
                    z3 = z2;
                }
                int i6 = f1596b044A044A044A044A;
                if (((f1598b044A044A + i6) * i6) % m1543b04190419041904190419() != f1592b044A044A044A044A044A) {
                    f1596b044A044A044A044A = m1547b0419041904190419();
                    f1592b044A044A044A044A044A = 16;
                }
                if (!thread.isAlive()) {
                    return true;
                }
                if (!z2) {
                    Exception exc = new Exception();
                    exc.setStackTrace(thread.getStackTrace());
                    String str2 = f1593b044A044A044A044A;
                    StringBuilder sb2 = new StringBuilder();
                    try {
                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0006˲QTSb˭ˬ˫JML[˦", (char) 173, (char) 5), String.class, cls, cls).invoke(null, "@FAG\u0002\u0004{QGLEPWW\u0004J^WQ[OO\u0018\rPdd\u0011f[fZW[\u0018bm\u001boqgkl!com{k'0*39,`\u0003ps|2\b\u0007vy|8\t\u0001;pfb?", Character.valueOf(c), Character.valueOf(r16)));
                        sb2.append(thread.getId());
                        kkmkkk.w(str2, sb2.toString(), exc);
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                }
                return r16;
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        } catch (Exception e5) {
            throw e5;
        }
    }

    /* JADX INFO: renamed from: b0419Й0419Й04190419, reason: contains not printable characters */
    public kmmmkk m1551b0419041904190419(Runnable runnable) throws Exception {
        Class cls = Character.TYPE;
        if (runnable == null) {
            return null;
        }
        try {
            kmmmkk kmmmkkVar = new kmmmkk(runnable);
            if (runnable instanceof xkkkxx) {
                xkkkxx xkkkxxVar = (xkkkxx) runnable;
                String str = f1593b044A044A044A044A;
                StringBuilder sb = new StringBuilder();
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("i͕587F͐͏͎.10?͉", (char) 247, (char) 2), String.class, cls, cls).invoke(null, "Ptu{\u0002{5\u000b\u007f\u000b~{\u007f<fbY@", (char) 198, (char) 1));
                    sb.append(kmmmkkVar.getId());
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437(".̚y|{\u000b̔̓̕rut\u0004̎", 'f', (char) 3), String.class, cls, cls).invoke(null, "R\u0018 \"hM", (char) 229, (char) 5));
                        String str2 = xkkkxxVar.f2318b044C044C044C;
                        int i = f1596b044A044A044A044A;
                        if (((f1598b044A044A + i) * i) % f1595b044A044A044A != f1592b044A044A044A044A044A) {
                            f1596b044A044A044A044A = m1547b0419041904190419();
                            f1592b044A044A044A044A044A = m1547b0419041904190419();
                        }
                        sb.append(str2);
                        kkmkkk.i(str, sb.toString());
                        this.f1600b044A044A044A044A.lock();
                        try {
                            this.f1601b044A044A044A.add(kmmmkkVar);
                            this.f1600b044A044A044A044A.unlock();
                        } catch (Throwable th) {
                            this.f1600b044A044A044A044A.unlock();
                            throw th;
                        }
                    } catch (InvocationTargetException e) {
                        throw e.getCause();
                    }
                } catch (InvocationTargetException e2) {
                    throw e2.getCause();
                }
            }
            kmmmkkVar.start();
            int i2 = f1596b044A044A044A044A;
            if (((f1598b044A044A + i2) * i2) % f1595b044A044A044A != f1592b044A044A044A044A044A) {
                f1596b044A044A044A044A = 6;
                f1592b044A044A044A044A044A = m1547b0419041904190419();
            }
            return kmmmkkVar;
        } catch (RuntimeException e3) {
            try {
                kkmkkk.mkmkkk.e(f1593b044A044A044A044A, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Jд\u0016\u0019\u0018'ЯЮЭ\u000f\u0012\u0011 Ш", '\b', (char) 3), String.class, cls, cls).invoke(null, "\u0012,35-+e93b%3% 2\"[)\u001f-/&( S%\u0017\"%\u0014!!", 'f', (char) 3), (Throwable) e3);
                return null;
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: b041FППППП, reason: contains not printable characters */
    public void m1552b041F(int i) throws Exception {
        String str = f1593b044A044A044A044A;
        String strM1425b043704370437 = wjjjjj.m1425b043704370437("\u0015ʂ`cbqɽɼɻY\\[jɶ", (char) 229, (char) 5);
        Class cls = Character.TYPE;
        try {
            kkmkkk.i(str, (String) gdddgd.class.getMethod(strM1425b043704370437, String.class, cls, cls).invoke(null, "WZincmeke\u001frfsxixz'txmv", '\'', (char) 4));
            try {
                this.f1602b044A044A044A.lock();
                for (kmmmkk kmmmkkVar : this.f1601b044A044A044A) {
                    int i2 = f1596b044A044A044A044A;
                    if ((i2 * (f1598b044A044A + i2)) % f1595b044A044A044A != 0) {
                        f1596b044A044A044A044A = m1547b0419041904190419();
                        f1592b044A044A044A044A044A = m1547b0419041904190419();
                    }
                    int i3 = f1596b044A044A044A044A;
                    if ((i3 * (f1598b044A044A + i3)) % f1595b044A044A044A != 0) {
                        f1596b044A044A044A044A = m1547b0419041904190419();
                        f1592b044A044A044A044A044A = m1547b0419041904190419();
                    }
                    m1550b041F(kmmmkkVar, true, i);
                }
                this.f1602b044A044A044A.unlock();
            } catch (Throwable th) {
                this.f1602b044A044A044A.unlock();
                throw th;
            }
        } catch (InvocationTargetException e) {
            throw e.getCause();
        } catch (Exception e2) {
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x01e2 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:16:0x008f, B:18:0x0095, B:20:0x009c, B:25:0x00a7, B:84:0x01dc, B:86:0x01e2, B:88:0x01e6, B:89:0x01e8, B:91:0x021c, B:93:0x0222, B:95:0x0235, B:96:0x0239, B:28:0x00b0, B:29:0x00b4, B:35:0x00c7, B:37:0x00cd, B:39:0x00d9, B:41:0x00e1, B:43:0x010a, B:45:0x0110, B:58:0x015b, B:59:0x015f, B:64:0x016b, B:66:0x0196, B:68:0x019c, B:70:0x01b3, B:76:0x01c2, B:77:0x01c6, B:99:0x023d), top: B:130:0x008f, inners: #10 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01e6 A[Catch: all -> 0x00a1, TryCatch #0 {all -> 0x00a1, blocks: (B:16:0x008f, B:18:0x0095, B:20:0x009c, B:25:0x00a7, B:84:0x01dc, B:86:0x01e2, B:88:0x01e6, B:89:0x01e8, B:91:0x021c, B:93:0x0222, B:95:0x0235, B:96:0x0239, B:28:0x00b0, B:29:0x00b4, B:35:0x00c7, B:37:0x00cd, B:39:0x00d9, B:41:0x00e1, B:43:0x010a, B:45:0x0110, B:58:0x015b, B:59:0x015f, B:64:0x016b, B:66:0x0196, B:68:0x019c, B:70:0x01b3, B:76:0x01c2, B:77:0x01c6, B:99:0x023d), top: B:130:0x008f, inners: #10 }] */
    /* JADX INFO: renamed from: bЙ04190419041904190419, reason: contains not printable characters */
    public THMStatusCode m1553b04190419041904190419(boolean z, mkmkmk mkmkmkVar, int i) throws Exception {
        Character ch;
        char c;
        char c2;
        Character ch2 = (char) 2;
        Class cls = Character.TYPE;
        THMStatusCode tHMStatusCode = THMStatusCode.THM_NotYet;
        dgddgg dgddggVar = new dgddgg();
        try {
            try {
                this.f1602b044A044A044A.lockInterruptibly();
                Iterator<kmmmkk> it = this.f1601b044A044A044A.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        c = '-';
                        break;
                    }
                    kmmmkk next = it.next();
                    if (mkmkmkVar.isCancelled() || Thread.currentThread().isInterrupted()) {
                        c = '-';
                        tHMStatusCode = THMStatusCode.THM_Interrupted_Error;
                        break;
                    }
                    Character ch3 = ch2;
                    try {
                        try {
                            next.join(i);
                            if (next.getState() != Thread.State.TERMINATED) {
                                try {
                                    c = '-';
                                    ch = ch3;
                                    try {
                                        try {
                                            try {
                                                kkmkkk.e(f1593b044A044A044A044A, (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Zυτ%('6οξ\u001f\"!0ι", '-', (char) 3), String.class, cls, cls, cls).invoke(null, "#NLKA>NBGEu=5F@wDn1<9;6.<,*d&((02$]1$ Y-!$\u001b$)'Q\u0016(\u001f\u0017\u001f\u0011\u000fUH\t\t\u0015\u0017\u0018\f\u0010\b", 'q', (char) 173, ch));
                                                tHMStatusCode = THMStatusCode.THM_NetworkTimeout_Error;
                                                if (!z) {
                                                    m1545b04190419041904190419();
                                                    break;
                                                }
                                                m1544b04190419041904190419(next);
                                                ch2 = ch;
                                            } catch (Throwable th) {
                                                th = th;
                                                try {
                                                    try {
                                                        dgddggVar.m1253b044B044B044B((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("[хф&)(7по #\"1й", (char) 7, (char) 2), String.class, cls, cls, cls).invoke(null, "|elv!fnp\u001dj`npgia\u0015h[dVQSa", (char) 154, (char) 159, (char) 1), (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0007ѲV[\\mѷѸѹ]bctѾ", (char) 18, (char) 1), String.class, cls, cls).invoke(null, "p^ej", (char) 7, ch));
                                                        this.f1602b044A044A044A.unlock();
                                                        throw th;
                                                    } catch (InvocationTargetException e) {
                                                        throw e.getCause();
                                                    }
                                                } catch (InvocationTargetException e2) {
                                                    throw e2.getCause();
                                                }
                                            }
                                        } catch (InterruptedException e3) {
                                            e = e3;
                                            if (!mkmkmkVar.isCancelled()) {
                                                if (tHMStatusCode == THMStatusCode.THM_NotYet) {
                                                    tHMStatusCode = THMStatusCode.THM_Connection_Error;
                                                }
                                                m1545b04190419041904190419();
                                                Thread threadCurrentThread = Thread.currentThread();
                                                String str = f1593b044A044A044A044A;
                                                StringBuilder sb = new StringBuilder();
                                                try {
                                                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("qךכBGHYנסHMN_צ", (char) 198, (char) 1), String.class, cls, cls, cls).invoke(null, ")\u001e)\u001d\u001a\u001eZ&,'-y`6+-8e;0;/,0l\u000bn$\u001a\u0016r", '_', (char) 211, (char) 3));
                                                    sb.append(threadCurrentThread.getId());
                                                    kkmkkk.i(str, sb.toString(), e);
                                                } catch (InvocationTargetException e4) {
                                                    throw e4.getCause();
                                                }
                                            }
                                        }
                                    } catch (InvocationTargetException e5) {
                                        throw e5.getCause();
                                    }
                                } catch (InterruptedException e6) {
                                    e = e6;
                                    c = '-';
                                    ch = ch3;
                                }
                            } else {
                                c = '-';
                                ch = ch3;
                                try {
                                    xkkkxx httpRunner = next.getHttpRunner();
                                    if (httpRunner != null) {
                                        THMStatusCode statusCode = next.getHttpRunner().getStatusCode();
                                        THMStatusCode tHMStatusCode2 = THMStatusCode.THM_OK;
                                        if (statusCode != tHMStatusCode2 || httpRunner.m2051b042D042D042D() == 200) {
                                            if (statusCode != tHMStatusCode2) {
                                                String str2 = f1593b044A044A044A044A;
                                                StringBuilder sb2 = new StringBuilder();
                                                c2 = 3;
                                                try {
                                                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("\u0017րfkl}օֆևmrs\u0005\u058c", '_', (char) 211, (char) 3), String.class, cls, cls).invoke(null, ":ggh`_qgnn!thxzxumm*~\u0001n\u0003\u0005\u00041L", (char) 251, (char) 4));
                                                    sb2.append(httpRunner.getStatusCode().getDesc());
                                                    kkmkkk.i(str2, sb2.toString());
                                                    if (z) {
                                                        tHMStatusCode = statusCode;
                                                    } else {
                                                        try {
                                                            m1545b04190419041904190419();
                                                            tHMStatusCode = statusCode;
                                                            break;
                                                        } catch (InterruptedException e7) {
                                                            e = e7;
                                                            tHMStatusCode = statusCode;
                                                            if (!mkmkmkVar.isCancelled()) {
                                                                if (tHMStatusCode == THMStatusCode.THM_NotYet) {
                                                                    tHMStatusCode = THMStatusCode.THM_Connection_Error;
                                                                }
                                                                m1545b04190419041904190419();
                                                                Thread threadCurrentThread2 = Thread.currentThread();
                                                                String str3 = f1593b044A044A044A044A;
                                                                StringBuilder sb3 = new StringBuilder();
                                                                sb3.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("qךכBGHYנסHMN_צ", (char) 198, (char) 1), String.class, cls, cls, cls).invoke(null, ")\u001e)\u001d\u001a\u001eZ&,'-y`6+-8e;0;/,0l\u000bn$\u001a\u0016r", '_', (char) 211, (char) 3));
                                                                sb3.append(threadCurrentThread2.getId());
                                                                kkmkkk.i(str3, sb3.toString(), e);
                                                            }
                                                        }
                                                    }
                                                } catch (InvocationTargetException e8) {
                                                    throw e8.getCause();
                                                }
                                            }
                                            ch2 = ch;
                                            it = it;
                                        } else {
                                            String str4 = f1593b044A044A044A044A;
                                            StringBuilder sb4 = new StringBuilder();
                                            try {
                                                try {
                                                    sb4.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("Yܿ)./@݄݆݅056G\u074b", (char) 251, (char) 4), String.class, cls, cls).invoke(null, "e\u0013\u0013\u0014\f\u000b\u001d\u0013\u001a\u001aL \u0014$&$!\u0019\u0019U\u001f,-*Z/1\u001f354a&3)+\u0001", '`', (char) 4));
                                                    sb4.append(httpRunner.m2051b042D042D042D());
                                                    kkmkkk.i(str4, sb4.toString());
                                                    tHMStatusCode = THMStatusCode.THM_Connection_Error;
                                                    int i2 = f1596b044A044A044A044A;
                                                    int i3 = f1598b044A044A;
                                                    int i4 = f1595b044A044A044A;
                                                    if (((i2 + i3) * i2) % i4 != f1592b044A044A044A044A044A) {
                                                        if ((i2 * (i3 + i2)) % i4 != 0) {
                                                            f1596b044A044A044A044A = m1547b0419041904190419();
                                                            f1592b044A044A044A044A044A = m1547b0419041904190419();
                                                        }
                                                        f1596b044A044A044A044A = 75;
                                                        f1592b044A044A044A044A044A = m1547b0419041904190419();
                                                    }
                                                    if (!z) {
                                                        m1545b04190419041904190419();
                                                        break;
                                                    }
                                                    c2 = 3;
                                                    ch2 = ch;
                                                    it = it;
                                                } catch (InvocationTargetException e9) {
                                                    throw e9.getCause();
                                                }
                                            } catch (InterruptedException e10) {
                                                e = e10;
                                                tHMStatusCode = tHMStatusCode;
                                                if (!mkmkmkVar.isCancelled()) {
                                                    if (tHMStatusCode == THMStatusCode.THM_NotYet) {
                                                        tHMStatusCode = THMStatusCode.THM_Connection_Error;
                                                    }
                                                    m1545b04190419041904190419();
                                                    Thread threadCurrentThread3 = Thread.currentThread();
                                                    String str5 = f1593b044A044A044A044A;
                                                    StringBuilder sb5 = new StringBuilder();
                                                    sb5.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("qךכBGHYנסHMN_צ", (char) 198, (char) 1), String.class, cls, cls, cls).invoke(null, ")\u001e)\u001d\u001a\u001eZ&,'-y`6+-8e;0;/,0l\u000bn$\u001a\u0016r", '_', (char) 211, (char) 3));
                                                    sb5.append(threadCurrentThread3.getId());
                                                    kkmkkk.i(str5, sb5.toString(), e);
                                                }
                                            }
                                        }
                                        if (!mkmkmkVar.isCancelled()) {
                                            if (tHMStatusCode == THMStatusCode.THM_NotYet) {
                                                tHMStatusCode = THMStatusCode.THM_Connection_Error;
                                            }
                                            m1545b04190419041904190419();
                                            Thread threadCurrentThread4 = Thread.currentThread();
                                            String str6 = f1593b044A044A044A044A;
                                            StringBuilder sb6 = new StringBuilder();
                                            sb6.append((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("qךכBGHYנסHMN_צ", (char) 198, (char) 1), String.class, cls, cls, cls).invoke(null, ")\u001e)\u001d\u001a\u001eZ&,'-y`6+-8e;0;/,0l\u000bn$\u001a\u0016r", '_', (char) 211, (char) 3));
                                            sb6.append(threadCurrentThread4.getId());
                                            kkmkkk.i(str6, sb6.toString(), e);
                                        }
                                    }
                                    c2 = 3;
                                    tHMStatusCode = tHMStatusCode;
                                    ch2 = ch;
                                    it = it;
                                } catch (InterruptedException e11) {
                                    e = e11;
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            ch = ch3;
                            dgddggVar.m1253b044B044B044B((String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("[хф&)(7по #\"1й", (char) 7, (char) 2), String.class, cls, cls, cls).invoke(null, "|elv!fnp\u001dj`npgia\u0015h[dVQSa", (char) 154, (char) 159, (char) 1), (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("\u0007ѲV[\\mѷѸѹ]bctѾ", (char) 18, (char) 1), String.class, cls, cls).invoke(null, "p^ej", (char) 7, ch));
                            this.f1602b044A044A044A.unlock();
                            throw th;
                        }
                    } catch (InterruptedException e12) {
                        e = e12;
                    }
                }
                try {
                    try {
                        dgddggVar.m1253b044B044B044B((String) gdddgd.class.getMethod(wjjjjj.m1426b043704370437("gё365Dьыъ,/.=х", (char) 154, (char) 159, (char) 1), String.class, cls, cls).invoke(null, "\u001c\u0007\u0010\u001cH\u0010\u001a\u001eL\u001c\u0014$(!%\u001fT*\u001f*\u001e\u001b\u001f/", (char) 18, (char) 1), (String) gdddgd.class.getMethod(wjjjjj.m1425b043704370437("XӃ(-.?ӈӉӊ/45Fӏ", '\'', (char) 4), String.class, cls, cls).invoke(null, "o]di", Character.valueOf(c), (char) 3));
                        this.f1602b044A044A044A.unlock();
                        return tHMStatusCode == THMStatusCode.THM_NotYet ? THMStatusCode.THM_OK : tHMStatusCode;
                    } catch (InvocationTargetException e13) {
                        throw e13.getCause();
                    }
                } catch (InvocationTargetException e14) {
                    throw e14.getCause();
                }
            } catch (Exception e15) {
                throw e15;
            }
        } catch (Throwable th3) {
            th = th3;
            ch = ch2;
        }
    }

    /* JADX INFO: renamed from: bЙ0419Й041904190419, reason: contains not printable characters */
    public void m1554b0419041904190419() {
        try {
            this.f1600b044A044A044A044A.lock();
            ArrayList<kmmmkk> arrayList = this.f1601b044A044A044A;
            int i = f1596b044A044A044A044A;
            if ((i * (f1598b044A044A + i)) % f1595b044A044A044A != 0) {
                f1596b044A044A044A044A = m1547b0419041904190419();
                f1592b044A044A044A044A044A = m1547b0419041904190419();
            }
            arrayList.clear();
            this.f1600b044A044A044A044A.unlock();
        } catch (Throwable th) {
            this.f1600b044A044A044A044A.unlock();
            if (((m1547b0419041904190419() + f1598b044A044A) * m1547b0419041904190419()) % f1595b044A044A044A != f1592b044A044A044A044A044A) {
                f1596b044A044A044A044A = m1547b0419041904190419();
                f1592b044A044A044A044A044A = 18;
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: bЙЙ0419041904190419, reason: contains not printable characters */
    public void m1555b0419041904190419() {
        try {
            this.f1602b044A044A044A.lock();
            for (kmmmkk kmmmkkVar : this.f1601b044A044A044A) {
                m1545b04190419041904190419();
                int i = f1596b044A044A044A044A;
                if (((f1598b044A044A + i) * i) % f1595b044A044A044A != f1592b044A044A044A044A044A) {
                    int iM1547b0419041904190419 = m1547b0419041904190419();
                    if ((iM1547b0419041904190419 * (f1598b044A044A + iM1547b0419041904190419)) % f1595b044A044A044A != 0) {
                        f1596b044A044A044A044A = m1547b0419041904190419();
                        f1592b044A044A044A044A044A = 62;
                    }
                    f1596b044A044A044A044A = 25;
                    f1592b044A044A044A044A044A = m1547b0419041904190419();
                }
            }
            this.f1602b044A044A044A.unlock();
        } catch (Throwable th) {
            this.f1602b044A044A044A.unlock();
            throw th;
        }
    }
}
