package com.threatmetrix.TrustDefender;

import android.os.Handler;
import android.os.Looper;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.threatmetrix.TrustDefender.internal.gdddgd;
import com.threatmetrix.TrustDefender.internal.wjjjjj;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.bouncycastle.pqc.math.linearalgebra.Matrix;

/* JADX INFO: loaded from: classes6.dex */
public class kkkxkk extends xxxkkk {

    /* JADX INFO: renamed from: b043304330433г04330433, reason: contains not printable characters */
    public static int f1557b04330433043304330433 = 2;

    /* JADX INFO: renamed from: b0433г0433г04330433, reason: contains not printable characters */
    public static int f1558b0433043304330433 = 93;

    /* JADX INFO: renamed from: bг043304330433г0433, reason: contains not printable characters */
    private static final String f1559b0433043304330433 = kkmkkk.m6355b041D041D041D(kkkxkk.class);

    /* JADX INFO: renamed from: bг04330433г04330433, reason: contains not printable characters */
    public static int f1560b0433043304330433 = 0;

    /* JADX INFO: renamed from: bггг043304330433, reason: contains not printable characters */
    public static int f1561b043304330433 = 1;

    /* JADX INFO: renamed from: b0433043304330433г0433, reason: contains not printable characters */
    private final kkxkxx.kkkxxx f1562b04330433043304330433;

    /* JADX INFO: renamed from: b04330433гг04330433, reason: contains not printable characters */
    private final xkxxxx f1563b0433043304330433;

    /* JADX INFO: renamed from: b0433ггг04330433, reason: contains not printable characters */
    private boolean f1564b043304330433;

    /* JADX INFO: renamed from: bг0433гг04330433, reason: contains not printable characters */
    private CountDownLatch f1565b043304330433 = null;

    /* JADX INFO: renamed from: bгг0433г04330433, reason: contains not printable characters */
    private final long f1566b043304330433;

    /* JADX INFO: renamed from: bгггг04330433, reason: contains not printable characters */
    private final kmkkkk f1567b04330433;

    public static class xxkxkk implements Runnable {

        /* JADX INFO: renamed from: b041804180418ИИИ, reason: contains not printable characters */
        public static int f1578b041804180418 = 58;

        /* JADX INFO: renamed from: b0418ИИ0418ИИ, reason: contains not printable characters */
        public static int f1579b04180418 = 1;

        /* JADX INFO: renamed from: bИИИ0418ИИ, reason: contains not printable characters */
        public static int f1580b0418 = 2;

        /* JADX INFO: renamed from: b0418И0418ИИИ, reason: contains not printable characters */
        public xkxxxx f1581b04180418 = null;

        /* JADX INFO: renamed from: bИ04180418ИИИ, reason: contains not printable characters */
        public final CountDownLatch f1582b04180418;

        public xxkxkk(CountDownLatch countDownLatch) {
            this.f1582b04180418 = countDownLatch;
        }

        /* JADX INFO: renamed from: b044Eююююю, reason: contains not printable characters */
        public static int m6338b044E() {
            return 1;
        }

        /* JADX INFO: renamed from: bи04380438043804380438, reason: contains not printable characters */
        public static int m6339b04380438043804380438() {
            return 32;
        }

        @Override // java.lang.Runnable
        public void run() {
            NoSuchMethodError noSuchMethodError = new NoSuchMethodError();
            int i = f1578b041804180418;
            if ((i * (m6338b044E() + i)) % f1580b0418 == 0) {
                throw noSuchMethodError;
            }
            f1578b041804180418 = 51;
            f1580b0418 = m6339b04380438043804380438();
            throw noSuchMethodError;
        }
    }

    public kkkxkk(kkxkxx.kkkxxx kkkxxxVar, long j) throws Throwable {
        this.f1564b043304330433 = false;
        this.f1562b04330433043304330433 = kkkxxxVar;
        this.f1566b043304330433 = j;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Handler handler = new Handler(Looper.getMainLooper());
        this.f1567b04330433 = new kmkkkk(xkxxxx.m6922b04130413() || xkxxxx.m6915b04130413041304130413() ? countDownLatch : null);
        String str = f1559b0433043304330433;
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("0Ԛ\u007f\u0005\u0006\u0017ԟԠԡ\u0007\f\r\u001eԦ", 'D', (char) 4);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u00148B:@:sD<=wBHDP'1$XFEXXTX\u0007WW\n@5\rbWbVSW\u0014ji`f`\u001ag]qag:!", 'D', (char) 4));
            sb.append(countDownLatch.hashCode());
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u001dֆևmrs\u0005\u058c֍sxy\u000b֒", 'q', (char) 199, (char) 3), String.class, cls, cls, cls).invoke(null, "Z3&2'_$1829\u007ff", 'q', (char) 199, (char) 3));
                sb.append(countDownLatch.getCount());
                kkmkkk.i(str, sb.toString());
                xxkxkk xxkxkkVar = new xxkxkk(countDownLatch) { // from class: com.threatmetrix.TrustDefender.kkkxkk.1

                    /* JADX INFO: renamed from: b04330433г043304330433, reason: contains not printable characters */
                    public static int f1568b04330433043304330433 = 0;

                    /* JADX INFO: renamed from: b0433г0433043304330433, reason: contains not printable characters */
                    public static int f1569b04330433043304330433 = 2;

                    /* JADX INFO: renamed from: bг0433г043304330433, reason: contains not printable characters */
                    public static int f1570b0433043304330433 = 74;

                    /* JADX INFO: renamed from: bгг0433043304330433, reason: contains not printable characters */
                    public static int f1571b0433043304330433 = 1;

                    @Override // com.threatmetrix.TrustDefender.kkkxkk.xxkxkk, java.lang.Runnable
                    public void run() throws Exception {
                        String strM6330b044E = kkkxkk.m6330b044E();
                        String strM6267b043704370437 = wjjjjj.m6267b043704370437("!Ό\u038bknm|Ά΅ehgv\u0380", (char) 206, (char) 14, (char) 1);
                        Class cls2 = Character.TYPE;
                        try {
                            try {
                                kkmkkk.i(strM6330b044E, (String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls2, cls2, cls2).invoke(null, "\u0002\u001f)($( W $\u001e(|\u0005u(\u0014\u0011\" \u001a\u001cPPFRD\u0013\u0011Auh>\u0012\u0005\u000e\u007fz|", (char) 206, (char) 14, (char) 1));
                                xkxxxx xkxxxxVar = new xkxxxx(kkkxkk.m6323b044E044E(kkkxkk.this).f1802b041B041B041B, kkkxkk.m6332b044E(kkkxkk.this), true);
                                try {
                                    xkxxxxVar.init();
                                    int i = 3;
                                    while (true) {
                                        try {
                                            i /= 0;
                                        } catch (Exception unused) {
                                            this.f1581b04180418 = xkxxxxVar;
                                            try {
                                                try {
                                                    kkmkkk.i(kkkxkk.m6330b044E(), (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0014̀_bap˻˺˹X[Zi˴", (char) 193, (char) 139, (char) 2), String.class, cls2, cls2).invoke(null, "QY\u0005I[GD\u007fHLFPz=HEGB:H8", Character.valueOf(AbstractJsonLexerKt.END_LIST), (char) 3));
                                                    if (this.f1582b04180418 != null) {
                                                        String strM6330b044E2 = kkkxkk.m6330b044E();
                                                        StringBuilder sb2 = new StringBuilder();
                                                        try {
                                                            sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("jії;@ARќѝAFGXѢ", (char) 4, (char) 1), String.class, cls2, cls2, cls2).invoke(null, "\u001c$O\u0014&\u0012\u000fJ\u0013\u0017\u0011\u001bE\b\u0013\u0018\u0010\u0015\u0004\u000e\u0015\u000b;\u0010\r\u0002\u0006}5\u0001t\u0007txI.", (char) 193, (char) 139, (char) 2));
                                                            sb2.append(this.f1582b04180418.hashCode());
                                                            try {
                                                                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0001ѬPUVgѱѲѳW\\]nѸ", '\n', (char) 4), String.class, cls2, cls2).invoke(null, ">\u0017\n\u0016\u000bC\b\u0015\u001c\u0016\u001dcJ", '\n', (char) 4));
                                                                sb2.append(this.f1582b04180418.getCount());
                                                                kkmkkk.i(strM6330b044E2, sb2.toString());
                                                                this.f1582b04180418.countDown();
                                                                return;
                                                            } catch (InvocationTargetException e) {
                                                                throw e.getCause();
                                                            }
                                                        } catch (InvocationTargetException e2) {
                                                            throw e2.getCause();
                                                        }
                                                    }
                                                    return;
                                                } catch (InvocationTargetException e3) {
                                                    throw e3.getCause();
                                                }
                                            } catch (Exception e4) {
                                                throw e4;
                                            }
                                        }
                                    }
                                } catch (InterruptedException unused2) {
                                    try {
                                        kkmkkk.e(kkkxkk.m6330b044E(), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("I̵\u0015\u0018\u0017&̰̯̮\u000e\u0011\u0010\u001f̩", AbstractJsonLexerKt.END_LIST, (char) 3), String.class, cls2, cls2).invoke(null, "Qw~p~\u007f\u0004\u007f\u0005vv3}\u0004\u007f\f\u0002\b\u0002;\u0007\u0011>\u0005\u000f\t\f\u0012\n", (char) 4, (char) 1));
                                    } catch (InvocationTargetException e5) {
                                        throw e5.getCause();
                                    }
                                }
                            } catch (Exception e6) {
                                throw e6;
                            }
                        } catch (InvocationTargetException e7) {
                            throw e7.getCause();
                        }
                    }
                };
                handler.post(xxkxkkVar);
                if (countDownLatch.await(10L, TimeUnit.SECONDS)) {
                    this.f1563b0433043304330433 = xxkxkkVar.f1581b04180418;
                    return;
                }
                this.f1564b043304330433 = true;
                StringBuilder sb2 = new StringBuilder();
                try {
                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("dǓ032AǎǍǌ),+:Ǉ", (char) 211, (char) 3), String.class, cls, cls).invoke(null, "koisHPAs_\\mkeg\u0014aa\u0011bTa][Y]N\bMXTQ\u00037*\u007fSFOA<>x:<<DF8qE9<3<A?i>;04,c,0*4^*\u001e0\u001e\"rW", (char) 211, (char) 3));
                    sb2.append(countDownLatch.hashCode());
                    try {
                        sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("k˘˗698G˒ˑ032Aˌ", (char) 153, (char) 219, (char) 2), String.class, cls, cls, cls).invoke(null, ")\u007fpzm$fqvns8\u001d", (char) 153, (char) 219, (char) 2));
                        sb2.append(countDownLatch.getCount());
                        kkmkkk.e(str, sb2.toString());
                        throw new InterruptedException();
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

    /* JADX INFO: renamed from: b044E044E044E044Eюю, reason: contains not printable characters */
    private boolean m6320b044E044E044E044E() {
        if (this.f1564b043304330433) {
            return false;
        }
        int i = f1558b0433043304330433;
        if (((f1561b043304330433 + i) * i) % f1557b04330433043304330433 == f1560b0433043304330433) {
            return true;
        }
        int iM6333b044E = m6333b044E();
        f1558b0433043304330433 = iM6333b044E;
        f1560b0433043304330433 = 19;
        if (((f1561b043304330433 + iM6333b044E) * iM6333b044E) % m6328b044E044E() == f1560b0433043304330433) {
            return true;
        }
        f1558b0433043304330433 = 35;
        f1560b0433043304330433 = 55;
        return true;
    }

    /* JADX INFO: renamed from: b044E044E044Eююю, reason: contains not printable characters */
    public static int m6321b044E044E044E() {
        return 0;
    }

    /* JADX INFO: renamed from: b044E044Eю044Eюю, reason: contains not printable characters */
    private static String m6322b044E044E044E(String str, String str2, ArrayList<HashMap<String, String>> arrayList) throws Exception {
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("jі:?@QћќѝAFGXѢ", '\b', (char) 0);
        Class cls = Character.TYPE;
        try {
            try {
                String strReplace = (String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "njv~q", '\b', (char) 0);
                HashMap<String, String> mapM6329b044E044E = m6329b044E044E(arrayList, str);
                int i = f1558b0433043304330433;
                if (((f1561b043304330433 + i) * i) % f1557b04330433043304330433 != f1560b0433043304330433) {
                    f1558b0433043304330433 = m6333b044E();
                    f1560b0433043304330433 = m6333b044E();
                }
                if (mapM6329b044E044E != null) {
                    try {
                        String str3 = mapM6329b044E044E.get((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("yѥINO`ѪѫѬPUVgѱ", (char) 23, (char) 0), String.class, cls, cls).invoke(null, "\u0005x\u0006~", (char) 22, (char) 0));
                        if (str3 != null) {
                            try {
                                strReplace = str3.replace((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u000e\u05f6]bct\u05fb\u05fc\u05fddij{\u0602", (char) 212, (char) 1), String.class, cls, cls).invoke(null, "ry{}\u007f\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$&(*,suwy{}\u007f\u0002\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e \"$ky+", (char) 23, (char) 0), "");
                                boolean zIsEmpty = strReplace.isEmpty();
                                int i2 = f1558b0433043304330433;
                                if ((i2 * (f1561b043304330433 + i2)) % f1557b04330433043304330433 != 0) {
                                    f1558b0433043304330433 = 27;
                                    f1560b0433043304330433 = m6333b044E();
                                }
                                if (!zIsEmpty) {
                                    try {
                                        strReplace = (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(":֣\n\u000f\u0010!֪֨֩\u0011\u0016\u0017(֯", 'X', (char) 253, (char) 3), String.class, cls, cls).invoke(null, " \u001f#\u0014", (char) 212, (char) 1);
                                    } catch (InvocationTargetException e) {
                                        throw e.getCause();
                                    } catch (Exception e2) {
                                        throw e2;
                                    }
                                }
                            } catch (InvocationTargetException e3) {
                                throw e3.getCause();
                            }
                        }
                    } catch (InvocationTargetException e4) {
                        throw e4.getCause();
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("/ԙ~\u0004\u0005\u0016ԞԟԠ\u0006\u000b\f\u001dԥ", (char) 203, (char) 0), String.class, cls, cls).invoke(null, "+", (char) 203, (char) 0));
                    sb.append(strReplace);
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("xѤѥINO`ѪѫOTUfѰ", (char) 22, (char) 0), String.class, cls, cls, cls).invoke(null, "x", 'X', (char) 253, (char) 3));
                        return sb.toString();
                    } catch (InvocationTargetException e5) {
                        throw e5.getCause();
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

    /* JADX INFO: renamed from: b044E044Eюююю, reason: contains not printable characters */
    public static /* synthetic */ kkxkxx.kkkxxx m6323b044E044E(kkkxkk kkkxkkVar) {
        kkxkxx.kkkxxx kkkxxxVar = kkkxkkVar.f1562b04330433043304330433;
        int i = f1558b0433043304330433;
        if ((i * (f1561b043304330433 + i)) % f1557b04330433043304330433 != 0) {
            f1558b0433043304330433 = m6333b044E();
            f1560b0433043304330433 = m6333b044E();
        }
        int i2 = f1558b0433043304330433;
        if (((f1561b043304330433 + i2) * i2) % f1557b04330433043304330433 != f1560b0433043304330433) {
            f1558b0433043304330433 = m6333b044E();
            f1560b0433043304330433 = m6333b044E();
        }
        return kkkxxxVar;
    }

    /* JADX INFO: renamed from: b044Eю044E044Eюю, reason: contains not printable characters */
    private void m6324b044E044E044E() throws Exception {
        ArrayList<String> arrayList;
        int i;
        Character chValueOf = Character.valueOf(AbstractJsonLexerKt.COLON);
        kmkkkk kmkkkkVar = this.f1567b04330433;
        Class cls = Character.TYPE;
        if (kmkkkkVar == null || (arrayList = kmkkkkVar.f1842b04220422) == null) {
            try {
                kkmkkk.wtf(f1559b0433043304330433, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("3ΞΝ}\u0001\u007f\u000fΘΗwzy\tΒ", AbstractJsonLexerKt.COLON, (char) 3), String.class, cls, cls, cls).invoke(null, "2LHNJVLEQOZMM\nXKWa8^eWeZVY\\", chValueOf, (char) 161, (char) 3));
                return;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        if ((this.f1566b043304330433 & 32) == 0 || arrayList.size() <= 0) {
            i = 0;
        } else {
            String str = this.f1567b04330433.f1842b04220422.get(0);
            if (str == null || str.isEmpty()) {
                this.f2422b043304330433 = "";
            } else {
                m6327b044E044E044E(str);
            }
            i = 1;
        }
        if (Thread.currentThread().isInterrupted() || (this.f1566b043304330433 & 4) == 0 || this.f1567b04330433.f1842b04220422.size() <= i) {
            return;
        }
        String str2 = this.f1567b04330433.f1842b04220422.get(i);
        int i2 = i + 1;
        if (str2 == null || str2.isEmpty()) {
            this.f2420b0433043304330433 = 0;
        } else {
            try {
                this.f2420b0433043304330433 = Integer.parseInt(str2);
            } catch (NumberFormatException e2) {
                try {
                    kkmkkk.e(f1559b0433043304330433, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("4̠\u007f\u0003\u0002\u0011̛̙̚x{z\n̔", 'd', (char) 3), String.class, cls, cls).invoke(null, "829;31k?9h+64;)56", 'd', (char) 3), e2);
                    this.f2420b0433043304330433 = 0;
                } catch (InvocationTargetException e3) {
                    throw e3.getCause();
                }
            }
        }
        if (this.f2420b0433043304330433 > 0 && this.f1567b04330433.f1842b04220422.size() > i2) {
            this.f2427b04330433 = this.f1567b04330433.f1842b04220422.get(i2);
        }
        String str3 = this.f2427b04330433;
        if (str3 != null) {
            this.f2423b043304330433 = mkmmkm.m6782b042F(str3);
            String str4 = f1559b0433043304330433;
            int i3 = f1558b0433043304330433;
            int iM6326b044E044E = i3 * (m6326b044E044E() + i3);
            if (((f1558b0433043304330433 + m6326b044E044E()) * f1558b0433043304330433) % m6328b044E044E() != f1560b0433043304330433) {
                f1558b0433043304330433 = 10;
                f1560b0433043304330433 = m6333b044E();
            }
            if (iM6326b044E044E % f1557b04330433043304330433 != 0) {
                f1558b0433043304330433 = m6333b044E();
                f1560b0433043304330433 = 36;
            }
            StringBuilder sb = new StringBuilder();
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("UӀ%*+<ӅӆӇ,12Cӌ", Typography.amp, (char) 4), String.class, cls, cls).invoke(null, "\u0018?C\b", chValueOf, (char) 3));
                sb.append(this.f2427b04330433);
                kkmkkk.i(str4, sb.toString());
            } catch (InvocationTargetException e4) {
                throw e4.getCause();
            }
        } else {
            this.f2423b043304330433 = "";
        }
        String str5 = f1559b0433043304330433;
        StringBuilder sb2 = new StringBuilder();
        try {
            sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Tֽ־%*+<׃ׄ+01B\u05c9", Typography.middleDot, (char) 184, (char) 3), String.class, cls, cls, cls).invoke(null, "9bh\u0015c`e^\u001a", Character.valueOf(Typography.middleDot), (char) 184, (char) 3));
            sb2.append(this.f2420b0433043304330433);
            try {
                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("?ԩ\u000f\u0014\u0015&Ԯԯ\u0530\u0016\u001b\u001c-Ե", AbstractJsonLexerKt.COLON, (char) 161, (char) 3), String.class, cls, cls).invoke(null, "-", Character.valueOf(Typography.amp), (char) 4));
                String str6 = this.f2427b04330433;
                sb2.append(str6 != null ? str6 : "");
                kkmkkk.i(str5, sb2.toString());
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }

    /* JADX INFO: renamed from: b044Eю044Eююю, reason: contains not printable characters */
    public static /* synthetic */ void m6325b044E044E(kkkxkk kkkxkkVar) throws Exception {
        kkkxkkVar.m6331b044E044E();
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f1558b0433043304330433 = m6333b044E();
                return;
            }
        }
    }

    /* JADX INFO: renamed from: b044Eюю044Eюю, reason: contains not printable characters */
    public static int m6326b044E044E() {
        return 1;
    }

    /* JADX INFO: renamed from: bю044E044E044Eюю, reason: contains not printable characters */
    private void m6327b044E044E044E(String str) throws Exception {
        Character ch = 'C';
        char c = 1;
        String strM6267b043704370437 = wjjjjj.m6267b043704370437("pќѝAFGXѢѣGLM^Ѩ", (char) 171, (char) 157, (char) 0);
        Class cls = Character.TYPE;
        try {
            try {
                String strReplaceAll = str.replaceAll((String) gdddgd.class.getMethod(strM6267b043704370437, String.class, cls, cls, cls).invoke(null, "6KVZW_Xti\\hW\u0017Wnba~sfraM", (char) 171, (char) 157, (char) 0), "");
                this.f2426b04330433 = strReplaceAll;
                this.f2422b043304330433 = mkmmkm.m6782b042F(strReplaceAll);
                ArrayList arrayList = new ArrayList();
                int i = f1558b0433043304330433;
                if ((i * (f1561b043304330433 + i)) % f1557b04330433043304330433 != 0) {
                    f1558b0433043304330433 = 63;
                    f1560b0433043304330433 = m6333b044E();
                    int i2 = f1558b0433043304330433;
                    if ((i2 * (i2 + f1561b043304330433)) % m6328b044E044E() != 0) {
                        f1558b0433043304330433 = m6333b044E();
                        f1560b0433043304330433 = 5;
                    }
                }
                try {
                    String[] strArrSplit = str.split((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("1ЛК{~}\rЕДuxw\u0007Џ", '\b', ')', (char) 2), String.class, cls, cls, cls).invoke(null, "\u000b \u0012\u000f*\u001d\u000e\u0018\u0005", '\b', ')', (char) 2));
                    int length = strArrSplit.length;
                    int i3 = 0;
                    while (i3 < length) {
                        String str2 = strArrSplit[i3];
                        if (Thread.currentThread().isInterrupted()) {
                            return;
                        }
                        HashMap map = new HashMap();
                        String[] strArr = strArrSplit;
                        int i4 = length;
                        int i5 = i3;
                        Character ch2 = ch;
                        try {
                            String[] strArrSplit2 = str2.split((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("^шч),+:тс#&%4м", (char) 4, (char) 2), String.class, cls, cls, cls).invoke(null, "irtoul\u0007yjta", (char) 216, (char) 7, (char) 1));
                            if (strArrSplit2.length == 4) {
                                try {
                                    try {
                                        map.put((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("R̾̽\u001d \u001f.̸̷\u0017\u001a\u0019(̲", (char) 197, 'I', (char) 2), String.class, cls, cls, cls).invoke(null, "$\u0018%\u001e", '\'', (char) 240, (char) 0), strArrSplit2[0]);
                                        try {
                                            map.put((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0011۷`efwۼ۽۾glm~܃", (char) 227, (char) 4), String.class, cls, cls).invoke(null, "]_n_ogotjqq", Character.valueOf(Typography.section), (char) 4), strArrSplit2[c]);
                                            try {
                                                map.put((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("1֛֚\u0002\u0007\b\u0019֠֡\b\r\u000e\u001f֦", 'q', (char) 219, (char) 3), String.class, cls, cls, cls).invoke(null, "gkoisgtm", Character.valueOf(Typography.degree), (char) 206, (char) 3), strArrSplit2[2]);
                                                try {
                                                    map.put((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0010ͻͺZ]\\k͵ʹTWVeͯ", (char) 216, (char) 7, c), String.class, cls, cls, cls).invoke(null, "JBJBNA", '_', (char) 188, (char) 1), strArrSplit2[3]);
                                                    arrayList.add(map);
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
                            }
                            i3 = i5 + 1;
                            strArrSplit = strArr;
                            length = i4;
                            ch = ch2;
                            c = 1;
                        } catch (InvocationTargetException e6) {
                            throw e6.getCause();
                        }
                    }
                    Character ch3 = ch;
                    this.f2421b043304330433 = Integer.toString(arrayList.size());
                    StringBuilder sb = new StringBuilder();
                    try {
                        try {
                            sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\\ц(+*9срп!$#2к", (char) 2, (char) 3), String.class, cls, cls).invoke(null, "\r0#\u001c#\u000b\u001f\"\u0019R\u0002\u001d%\u0016Z\u0016\u001a", (char) 192, (char) 3), (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("GҰү\u0012\u0015\u0014#Ҫҩ\f\u000f\u000e\u001dҤ", 'E', Typography.copyright, (char) 1), String.class, cls, cls, cls).invoke(null, "?<F9<B4GLA<EOEJC", 'q', (char) 219, (char) 3), arrayList));
                            try {
                                try {
                                    sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("@ҩ\f\u000f\u000e\u001dҤңҢ\u0005\b\u0007\u0016ҝ", '_', (char) 188, (char) 1), String.class, cls, cls).invoke(null, "Fhrdf @aok][m", (char) 210, (char) 3), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u001eȌilkzȇȆȅbedsȀ", (char) 192, (char) 3), String.class, cls, cls).invoke(null, "lgo`aeUVXbTVOPQ_[MK]", (char) 4, (char) 2), arrayList));
                                    try {
                                        try {
                                            sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0006\u05eeUZ[l׳״\u05f5\\abs\u05fa", (char) 208, (char) 1), String.class, cls, cls).invoke(null, "CYmW", ch3, (char) 5), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0015ȃ`cbqǾǽǼY\\[jǷ", (char) 195, (char) 3), String.class, cls, cls).invoke(null, "\u001f\u001c&\u0019\u001c\"\u0014 \u0018.\u001a", (char) 227, (char) 4), arrayList));
                                            try {
                                                try {
                                                    sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("]׆-23D\u05cb\u05cc\u05cd49:Kג", (char) 218, (char) 158, (char) 3), String.class, cls, cls).invoke(null, "vzlF}\u0012\u000f\"\u0011\u001f", (char) 208, (char) 1), (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437(";Φ\u0007\n\t\u0018ΡΠΟ\u007f\u0003\u0002\u0011Κ", 'o', '7', (char) 2), String.class, cls, cls).invoke(null, "dak^agYnrd]uifyhv", Character.valueOf(AbstractJsonLexerKt.BEGIN_OBJ), (char) 4), arrayList));
                                                    try {
                                                        try {
                                                            sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Vֿ&+,=ׅׄ׆-23D\u05cb", AbstractJsonLexerKt.BEGIN_OBJ, (char) 4), String.class, cls, cls).invoke(null, "-TJ]S", 'f', (char) 0), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("IҴҵ\u001a\u001f 1Һһ %&7Ӏ", 'f', (char) 0), String.class, cls, cls, cls).invoke(null, "UPXIJN>DI=NB", (char) 141, '\r', (char) 2), arrayList));
                                                            try {
                                                                try {
                                                                    sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("[φ'*)8ρπο #\"1κ", 'C', (char) 5), String.class, cls, cls).invoke(null, "\n\u001b\u001f\u0014\u001e% Kw\u000f\r\u0011\bEt\u0010\u0004\u001b\u0006\u0012", (char) 195, (char) 3), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("kїј<ABSѝўBGHYѣ", (char) 3, (char) 4), String.class, cls, cls, cls).invoke(null, "khrehn`ylriu~{hwppvon\u0001}s\ry\b", (char) 218, (char) 158, (char) 3), arrayList));
                                                                    try {
                                                                        try {
                                                                            sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0012ӼӽbghyԂԃhmn\u007fԈ", Matrix.MATRIX_TYPE_ZERO, 'T', (char) 3), String.class, cls, cls, cls).invoke(null, ",ACL:F?;88C", 'o', '7', (char) 2), (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0018΅Άhmn\u007f\u038bΌnst\u0006Α", '\'', (char) 240, (char) 0), String.class, cls, cls, cls).invoke(null, "`[cTUYI\\QS\\JVOKHHS", (char) 197, 'I', (char) 2), arrayList));
                                                                            try {
                                                                                try {
                                                                                    sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("[ك+01Bوىي278Iُ", Typography.section, (char) 4), String.class, cls, cls).invoke(null, "[olx-^{q\u000bw\u0006", (char) 3, (char) 4), (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("c\u05cc\u05cd49:Kגד:?@Qט", Typography.degree, (char) 206, (char) 3), String.class, cls, cls, cls).invoke(null, " \u001d'\u001a\u001d#\u0015)\u001d\u001a&+(\u001e7$2", Character.valueOf(Matrix.MATRIX_TYPE_ZERO), 'T', (char) 3), arrayList));
                                                                                    try {
                                                                                        try {
                                                                                            sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("&ґuz{\rҖҗҘ|\u0002\u0003\u0014ҝ", 'C', (char) 0), String.class, cls, cls).invoke(null, "\u0017-5*3 +A1l\u00128B65GCG", ch3, (char) 0), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437(",ؔ{\u0001\u0002\u0013ؙؚ؛\u0003\b\t\u001aؠ", (char) 227, (char) 1), String.class, cls, cls).invoke(null, "!\u001e(\u001b\u001e$\u0016+!)\u001e'4\u001f5%", (char) 175, (char) 0), arrayList));
                                                                                            try {
                                                                                                try {
                                                                                                    sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("&ҏҎpsr\u0002҉҈jml{҃", (char) 128, (char) 195, (char) 1), String.class, cls, cls, cls).invoke(null, ";0&", 'E', Character.valueOf(Typography.copyright), (char) 1), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0013ӽbghyԂԃԄino\u0001ԉ", (char) 175, (char) 0), String.class, cls, cls).invoke(null, ":7A47=/G>63EB8Q>L", (char) 227, (char) 1), arrayList));
                                                                                                    try {
                                                                                                        try {
                                                                                                            sb.append(m6322b044E044E044E((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Gβα\u0012\u0015\u0014#άΫ\f\u000f\u000e\u001dΦ", (char) 141, '\r', (char) 2), String.class, cls, cls, cls).invoke(null, "\b(8\",\u0015\u0010", (char) 128, (char) 195, (char) 1), (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("gǖ365DǑǐǏ,/.=Ǌ", (char) 210, (char) 3), String.class, cls, cls).invoke(null, "jem^_cSWWgQ[d_", (char) 2, (char) 3), arrayList));
                                                                                                            String string = sb.toString();
                                                                                                            this.f2425b04330433 = string;
                                                                                                            String str3 = f1559b0433043304330433;
                                                                                                            StringBuilder sb2 = new StringBuilder();
                                                                                                            try {
                                                                                                                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("Yτ%('6οξν\u001e! /θ", (char) 136, (char) 2), String.class, cls, cls).invoke(null, ">ei", (char) 136, (char) 2));
                                                                                                                sb2.append(this.f2421b043304330433);
                                                                                                                try {
                                                                                                                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("vӡFKL]ӦӧӨMRSdӭ", (char) 147, (char) 0), String.class, cls, cls).invoke(null, CoreConstants.Wrapper.Type.NONE, (char) 147, (char) 0));
                                                                                                                    sb2.append(string);
                                                                                                                    kkmkkk.i(str3, sb2.toString());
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
                                                                                    } catch (InvocationTargetException e14) {
                                                                                        throw e14.getCause();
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
                                                    } catch (InvocationTargetException e22) {
                                                        throw e22.getCause();
                                                    }
                                                } catch (InvocationTargetException e23) {
                                                    throw e23.getCause();
                                                }
                                            } catch (InvocationTargetException e24) {
                                                throw e24.getCause();
                                            }
                                        } catch (InvocationTargetException e25) {
                                            throw e25.getCause();
                                        }
                                    } catch (InvocationTargetException e26) {
                                        throw e26.getCause();
                                    }
                                } catch (InvocationTargetException e27) {
                                    throw e27.getCause();
                                }
                            } catch (InvocationTargetException e28) {
                                throw e28.getCause();
                            }
                        } catch (InvocationTargetException e29) {
                            throw e29.getCause();
                        }
                    } catch (InvocationTargetException e30) {
                        throw e30.getCause();
                    }
                } catch (InvocationTargetException e31) {
                    throw e31.getCause();
                }
            } catch (Exception e32) {
                throw e32;
            }
        } catch (InvocationTargetException e33) {
            throw e33.getCause();
        }
    }

    /* JADX INFO: renamed from: bю044E044Eююю, reason: contains not printable characters */
    public static int m6328b044E044E() {
        return 2;
    }

    /* JADX INFO: renamed from: bю044Eю044Eюю, reason: contains not printable characters */
    private static HashMap<String, String> m6329b044E044E(ArrayList<HashMap<String, String>> arrayList, String str) throws Throwable {
        Iterator<HashMap<String, String>> it = arrayList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            int i = f1558b0433043304330433;
            if ((i * (f1561b043304330433 + i)) % f1557b04330433043304330433 != 0) {
                f1558b0433043304330433 = 10;
                f1560b0433043304330433 = 66;
            }
            if (!zHasNext) {
                return null;
            }
            HashMap<String, String> next = it.next();
            String strM6266b043704370437 = wjjjjj.m6266b043704370437("zףJOPaרשתQVWhׯ", (char) 135, (char) 4);
            Class cls = Character.TYPE;
            try {
                String str2 = next.get((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "\u0007z\b\u0001", (char) 135, (char) 4));
                if (str2 != null) {
                    Locale locale = Locale.US;
                    if (str2.toLowerCase(locale).contains(str.toLowerCase(locale))) {
                        return next;
                    }
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
    }

    /* JADX INFO: renamed from: bю044Eюююю, reason: contains not printable characters */
    public static /* synthetic */ String m6330b044E() {
        while (true) {
            try {
                int[] iArr = new int[-1];
            } catch (Exception unused) {
                f1558b0433043304330433 = m6333b044E();
                int i = 4;
                while (true) {
                    try {
                        i /= 0;
                        int i2 = f1558b0433043304330433;
                        if ((i2 * (f1561b043304330433 + i2)) % f1557b04330433043304330433 != 0) {
                            f1558b0433043304330433 = m6333b044E();
                            f1560b0433043304330433 = 0;
                        }
                    } catch (Exception unused2) {
                        f1558b0433043304330433 = 6;
                        try {
                            throw null;
                        } catch (Exception unused3) {
                            f1558b0433043304330433 = m6333b044E();
                            return f1559b0433043304330433;
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: bюю044E044Eюю, reason: contains not printable characters */
    private void m6331b044E044E() throws Exception {
        if (Thread.currentThread().isInterrupted()) {
            return;
        }
        long j = this.f1566b043304330433 & 32;
        Class cls = Character.TYPE;
        if (j != 0) {
            xkxxxx xkxxxxVar = this.f1563b0433043304330433;
            int i = f1558b0433043304330433;
            if (((f1561b043304330433 + i) * i) % f1557b04330433043304330433 != m6321b044E044E044E()) {
                f1558b0433043304330433 = m6333b044E();
                f1560b0433043304330433 = m6333b044E();
            }
            try {
                String strM6923b0413041304130413 = xkxxxxVar.m6923b0413041304130413((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("cэь.10?чц(+*9с", 'w', 'x', (char) 1), String.class, cls, cls, cls).invoke(null, ")ftl`pdig\u0018\u001f\u001f\u0015o\u0013hRb\u000f^YaRSW[FYYVLPH\u001d\u0006\u0005\t{D\u0017\t\u0013v<DFryA\r=/C52+=79s508)*.2\u0019l\u0019uY\"sV$\u0016*\u001c\u0019\u0012$\u001e Z\u001c\u0017\u001f\u0010\u0011\u0015\u0019R\u0010\b\u0010\b\u0014\u0007X\rX\tz\u000f\u0001}v\t\u0003\u0005?\u0001{\u0004tuy}dq21b-#}! ojrcdhlWjjg]aY\u0011\u001b,\u000e]\u001aYKVM\u0007\u0011\u0005\u000b\u001f(*%+\"</ *\u0017~v\u0001tD\u000166C2@6<?386fpdj~\b\n\u0005\u000b\u0002\u001c\u000f\u007f\nv^V`T$`\u0018\u001a\u001c\u0014\u001c\u000e\u0019\u0010ISGMajlgmd~qblYA9C7\u0007C\u0001x\u0001x\u0005w<\u0002{^~{qum--#-!';PB?ZM>H5\u001d0\u0014p\u0012cUcc_Z\u000bZU]NOSWBUURHLD\u0017X\u0003\u0001\u0001\u0012", 'w', 'x', (char) 1));
                if (mkmmkm.m6766b042F042F042F(strM6923b0413041304130413)) {
                    m6327b044E044E044E(strM6923b0413041304130413);
                }
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        }
        if (Thread.currentThread().isInterrupted() || (this.f1566b043304330433 & 4) == 0) {
            return;
        }
        try {
            String strM6923b0413041304130414 = this.f1563b0433043304330433.m6923b0413041304130413((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("cӎӏ49:KӔӕ:?@QӚ", 'q', (char) 15, (char) 3), String.class, cls, cls, cls).invoke(null, "ocymlg{w{8xuzsc\n\u0002w\u0007B\u0002{\u0006\u007f\u000e\u0003", 'q', (char) 15, (char) 3));
            if (strM6923b0413041304130414 != null) {
                try {
                    this.f2420b0433043304330433 = Integer.parseInt(strM6923b0413041304130414);
                } catch (NumberFormatException e2) {
                    try {
                        kkmkkk.e(f1559b0433043304330433, (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\fǺǹVYXgǴǳPSRaǮ", (char) 198, (char) 3), String.class, cls, cls, cls).invoke(null, "\u001d\u0017\u001e \u0018\u0016P$\u001eM\u0010\u001b\u0019 \u000e\u001a\u001b", '3', 'i', (char) 1), e2);
                    } catch (InvocationTargetException e3) {
                        throw e3.getCause();
                    }
                }
            }
            int i2 = f1558b0433043304330433;
            if ((i2 * (f1561b043304330433 + i2)) % f1557b04330433043304330433 != 0) {
                f1558b0433043304330433 = 80;
                f1560b0433043304330433 = m6333b044E();
            }
            try {
                String strM6923b0413041304130415 = this.f1563b0433043304330433.m6923b0413041304130413((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0012ϼ]`_nϷ϶ϵVYXgϰ", '(', (char) 5), String.class, cls, cls).invoke(null, "Q\u000f\u001d\u0015\t\u0019\r\u0012\u0010@GG=\u0018;\u0011z\u000b7\u0004~\u0002xq\u0005\u0005\u0002w{sH104'oB4>\"goq\u001e%r\\l\u0019e4dVj\\YRd^`\u001bYTWN<`VJW>\u0012>\u001b~G\u0019{I;OA>7ICE\u007f>9<3!E;/<u3+3+7*{-{,\u001e2$!\u001a,&(b!\u001c\u001f\u0016\u0004(\u001e\u0012\u001f\u0006\u0013SR\u0004ND\u001fBA\u000e\t\f\u0003{\u000f\u000f\f\u0002\u0006}5?P2~>\u0004\b}qF*\u0007(ykyyup!mhkb[nnkae]0q\u001c\u001a\u001a+", (char) 198, (char) 3));
                this.f2427b04330433 = strM6923b0413041304130415;
                if (strM6923b0413041304130415 == null) {
                    this.f2423b043304330433 = "";
                    return;
                }
                this.f2423b043304330433 = mkmmkm.m6782b042F(strM6923b0413041304130415);
                String str = f1559b0433043304330433;
                StringBuilder sb = new StringBuilder();
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0019҂dgfuѽѼѻ]`_nѶ", '3', 'i', (char) 1), String.class, cls, cls).invoke(null, "v\u001e\"f", '(', (char) 5));
                    sb.append(this.f2427b04330433);
                    kkmkkk.i(str, sb.toString());
                } catch (InvocationTargetException e4) {
                    throw e4.getCause();
                }
            } catch (InvocationTargetException e5) {
                throw e5.getCause();
            }
        } catch (InvocationTargetException e6) {
            throw e6.getCause();
        }
    }

    /* JADX INFO: renamed from: bюю044Eююю, reason: contains not printable characters */
    public static /* synthetic */ kmkkkk m6332b044E(kkkxkk kkkxkkVar) {
        kmkkkk kmkkkkVar = kkkxkkVar.f1567b04330433;
        if (((m6333b044E() + f1561b043304330433) * m6333b044E()) % f1557b04330433043304330433 != f1560b0433043304330433) {
            f1558b0433043304330433 = m6333b044E();
            f1560b0433043304330433 = 41;
        }
        int i = f1558b0433043304330433;
        if ((i * (f1561b043304330433 + i)) % f1557b04330433043304330433 != 0) {
            f1558b0433043304330433 = 63;
            f1560b0433043304330433 = m6333b044E();
        }
        return kmkkkkVar;
    }

    /* JADX INFO: renamed from: bююю044Eюю, reason: contains not printable characters */
    public static int m6333b044E() {
        return 90;
    }

    @Override // com.threatmetrix.TrustDefender.xxxkkk
    /* JADX INFO: renamed from: b04380438ии04380438, reason: contains not printable characters */
    public boolean mo6334b0438043804380438() throws Exception {
        int i;
        int i2 = f1558b0433043304330433;
        if ((i2 * (f1561b043304330433 + i2)) % f1557b04330433043304330433 != 0) {
            f1558b0433043304330433 = m6333b044E();
            f1560b0433043304330433 = m6333b044E();
        }
        boolean z = false;
        if ((this.f1566b043304330433 & 38) == 0 || !m6320b044E044E044E044E()) {
            return false;
        }
        if (xkxxxx.m6922b04130413() || xkxxxx.m6915b04130413041304130413()) {
            int i3 = f1558b0433043304330433;
            if (((f1561b043304330433 + i3) * i3) % f1557b04330433043304330433 != f1560b0433043304330433) {
                f1558b0433043304330433 = 78;
                f1560b0433043304330433 = 73;
            }
            z = true;
        }
        if (z) {
            long j = this.f1566b043304330433;
            i = (32 & j) != 0 ? 2 : 1;
            if ((j & 4) != 0) {
                i += 2;
            }
        } else {
            i = 1;
        }
        this.f1565b043304330433 = new CountDownLatch(i);
        Handler handler = new Handler(Looper.getMainLooper());
        String str = f1559b0433043304330433;
        StringBuilder sb = new StringBuilder();
        String strM6266b043704370437 = wjjjjj.m6266b043704370437("\u000b۱Z_`q۶۷۸afgx۽", (char) 225, (char) 4);
        Class cls = Character.TYPE;
        try {
            sb.append((String) gdddgd.class.getMethod(strM6266b043704370437, String.class, cls, cls).invoke(null, "n\u0013\u001d\u0015\u001b\u0015N\u001f\u0017\u0018R\u001b\u001a*x*(1.!/\u0007-&0a22d\u001b\u0010g=2=1.2nED;A;tB8L<B\u0015{", (char) 225, (char) 4));
            sb.append(this.f1565b043304330433.hashCode());
            try {
                sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u0018Ԃglm~ԇԈԉnst\u0006Ԏ", Matrix.MATRIX_TYPE_ZERO, (char) 1), String.class, cls, cls).invoke(null, "U.!-\"Z\u001f,3-4za", Character.valueOf(Matrix.MATRIX_TYPE_ZERO), (char) 1));
                sb.append(i);
                kkmkkk.i(str, sb.toString());
                this.f1567b04330433.m6561b041D041D(z ? this.f1565b043304330433 : null);
                handler.post(new xxkxkk(this.f1565b043304330433) { // from class: com.threatmetrix.TrustDefender.kkkxkk.2

                    /* JADX INFO: renamed from: b04180418ИИИИ, reason: contains not printable characters */
                    public static int f1573b04180418 = 2;

                    /* JADX INFO: renamed from: b0418ИИИИИ, reason: contains not printable characters */
                    public static int f1574b0418 = 70;

                    /* JADX INFO: renamed from: bИ0418ИИИИ, reason: contains not printable characters */
                    public static int f1575b0418 = 1;

                    /* JADX INFO: renamed from: bИИ0418ИИИ, reason: contains not printable characters */
                    public static int f1576b0418;

                    /* JADX INFO: renamed from: b0438и0438043804380438, reason: contains not printable characters */
                    public static int m6337b04380438043804380438() {
                        return 66;
                    }

                    @Override // com.threatmetrix.TrustDefender.kkkxkk.xxkxkk, java.lang.Runnable
                    public void run() throws Exception {
                        Class cls2 = Character.TYPE;
                        try {
                            try {
                                try {
                                    kkmkkk.i(kkkxkk.m6330b044E(), (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("Cʰʯ\u000e\u0011\u0010\u001fʪʩ\b\u000b\n\u0019ʤ", (char) 240, (char) 172, (char) 2), String.class, cls2, cls2, cls2).invoke(null, "$AKJFJBy@=K\u0018GCJE6B\u0018<3;rrhtf53c\u0018\u000b`4'0\"\u001d\u001f", (char) 240, (char) 172, (char) 2));
                                    try {
                                        kkkxkk.m6325b044E044E(kkkxkk.this);
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (InvocationTargetException e2) {
                                    throw e2.getCause();
                                }
                            } catch (Exception e3) {
                                throw e3;
                            }
                        } catch (InterruptedException e4) {
                            int i4 = f1574b0418;
                            if ((i4 * (f1575b0418 + i4)) % f1573b04180418 != 0) {
                                f1574b0418 = m6337b04380438043804380438();
                                f1575b0418 = m6337b04380438043804380438();
                            }
                            String strM6330b044E = kkkxkk.m6330b044E();
                            try {
                                String str2 = (String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\u001dԇlqr\u0004ԌԍԎsxy\u000bԓ", (char) 185, (char) 0), String.class, cls2, cls2).invoke(null, "\"!1\u007f1/85(6\u000e4-7h39@2@AEAF88", (char) 185, (char) 0);
                                int i5 = f1574b0418;
                                if (((f1575b0418 + i5) * i5) % f1573b04180418 != f1576b0418) {
                                    f1574b0418 = 79;
                                    f1576b0418 = m6337b04380438043804380438();
                                }
                                kkmkkk.i(strM6330b044E, str2, e4);
                            } catch (InvocationTargetException e5) {
                                throw e5.getCause();
                            }
                        }
                        if (this.f1582b04180418 != null) {
                            String strM6330b044E2 = kkkxkk.m6330b044E();
                            StringBuilder sb2 = new StringBuilder();
                            try {
                                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("+Җz\u007f\u0001\u0012қҜҝ\u0002\u0007\b\u0019Ң", (char) 24, (char) 4), String.class, cls2, cls2).invoke(null, "0/?\u000e?=FC6D\u001cB;Ev;HOIPAMVN\u0001WVMSM\u0007TJ^NT'\u000e", (char) 24, (char) 4));
                                sb2.append(this.f1582b04180418.hashCode());
                                try {
                                    sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437(" Њknm|ЅЄЃdgfuϾ", (char) 22, (char) 3), String.class, cls2, cls2).invoke(null, "]4%/\"X\u001b&+#(lQ", (char) 22, (char) 3));
                                    sb2.append(this.f1582b04180418.getCount());
                                    kkmkkk.i(strM6330b044E2, sb2.toString());
                                    this.f1582b04180418.countDown();
                                } catch (InvocationTargetException e6) {
                                    throw e6.getCause();
                                }
                            } catch (InvocationTargetException e7) {
                                throw e7.getCause();
                            }
                        }
                    }
                });
                return true;
            } catch (InvocationTargetException e) {
                throw e.getCause();
            } catch (Exception e2) {
                throw e2;
            }
        } catch (InvocationTargetException e3) {
            throw e3.getCause();
        } catch (Exception e4) {
            throw e4;
        }
    }

    @Override // com.threatmetrix.TrustDefender.xxxkkk
    /* JADX INFO: renamed from: bии0438043804380438, reason: contains not printable characters */
    public void mo6335b0438043804380438(boolean z) throws Exception {
        Class cls = Character.TYPE;
        if (this.f1565b043304330433 != null) {
            try {
                String str = f1559b0433043304330433;
                StringBuilder sb = new StringBuilder();
                try {
                    sb.append((String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("sџCHIZѤѥѦJOPaѫ", Typography.half, (char) 172, (char) 0), String.class, cls, cls).invoke(null, "B-6B8>8q9CGu>=M\u001cMKTQDR*PIS\u0005ZV\bOSYU`VTT\u001d\u0012_UiY_2\u0019", (char) 164, (char) 1));
                    sb.append(this.f1565b043304330433.getCount());
                    int i = f1558b0433043304330433;
                    if ((i * (f1561b043304330433 + i)) % f1557b04330433043304330433 != 0) {
                        f1558b0433043304330433 = m6333b044E();
                        f1560b0433043304330433 = m6333b044E();
                    }
                    try {
                        sb.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("-֖֗}\u0003\u0004\u0015֜֝\u0004\t\n\u001b֢", (char) 164, (char) 1), String.class, cls, cls, cls).invoke(null, "1?3", Character.valueOf(Typography.half), (char) 172, (char) 0));
                        sb.append(this.f1565b043304330433.hashCode());
                        kkmkkk.i(str, sb.toString());
                        if (this.f1565b043304330433.await(10L, TimeUnit.SECONDS)) {
                            if (z) {
                                if (!xkxxxx.m6922b04130413() && !xkxxxx.m6915b04130413041304130413()) {
                                    return;
                                }
                                m6324b044E044E044E();
                                return;
                            }
                            return;
                        }
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("\r\u05f5\\abs\u05fa\u05fb\u05fcchiz\u0601", (char) 141, (char) 4), String.class, cls, cls).invoke(null, "vu\u0006T\u0006\u0004\r\n|\u000bb\t\u0002\f=\r\u000f@\u0014\b\u0017\u0015\u0015\u0015\u001b\u000eI\u0011\u001e\u001c\u001bN\u0005yQ'\u001c'\u001b\u0018\u001cX\u001c \",0$_5+0)4;;g>=4:4m;1E5;\u000et", (char) 198, (char) 1));
                            sb2.append(this.f1565b043304330433.hashCode());
                            int i2 = f1558b0433043304330433;
                            if ((i2 * (f1561b043304330433 + i2)) % f1557b04330433043304330433 != 0) {
                                f1558b0433043304330433 = 65;
                                f1560b0433043304330433 = m6333b044E();
                            }
                            try {
                                sb2.append((String) gdddgd.class.getMethod(wjjjjj.m6266b043704370437("qךAFGXןנסHMN_צ", (char) 198, (char) 1), String.class, cls, cls).invoke(null, "J#\u0016\"\u0017O\u0014!(\")oV", (char) 141, (char) 4));
                                sb2.append(this.f1565b043304330433.getCount());
                                kkmkkk.e(str, sb2.toString());
                                this.f1564b043304330433 = true;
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
            } catch (InterruptedException e5) {
                try {
                    kkmkkk.e(f1559b0433043304330433, (String) gdddgd.class.getMethod(wjjjjj.m6267b043704370437("\u0013;ͽ]`_n\u0378ͷWZYhͲ", AbstractJsonLexerKt.BEGIN_LIST, 's', (char) 2), String.class, cls, cls, cls).invoke(null, "\u0018\u0015#o\u001f\u001b\"\u001d\u000e\u001ao\u0014\u000b\u0013B\u000b\u000f\u0014\u0004\u0010\u000f\u0011\u000b\u000e}{", Character.valueOf(AbstractJsonLexerKt.BEGIN_LIST), 's', (char) 2), e5);
                } catch (InvocationTargetException e6) {
                    throw e6.getCause();
                }
            }
        }
    }

    @Override // com.threatmetrix.TrustDefender.xxxkkk
    /* JADX INFO: renamed from: bиии043804380438, reason: contains not printable characters */
    public String mo6336b043804380438() {
        if (this.f2426b04330433 == null) {
            this.f2424b043304330433 = this.f1564b043304330433 ? xkxxxx.m6920b041304130413(this.f1562b04330433043304330433) : this.f1563b0433043304330433.m6924b0413041304130413(this.f1562b04330433043304330433);
        }
        if (((f1558b0433043304330433 + m6326b044E044E()) * f1558b0433043304330433) % m6328b044E044E() != f1560b0433043304330433) {
            int i = f1558b0433043304330433;
            if ((i * (m6326b044E044E() + i)) % f1557b04330433043304330433 != 0) {
                f1558b0433043304330433 = m6333b044E();
                f1560b0433043304330433 = m6333b044E();
            }
            f1558b0433043304330433 = m6333b044E();
            f1560b0433043304330433 = m6333b044E();
        }
        return this.f2424b043304330433;
    }
}
