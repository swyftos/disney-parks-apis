package com.cyberfend.cyfsecurity;

import IhC.EVK.HRb.TUf;
import JDJ.Rmd.HtO.SUR;
import LvG.EBt.Pzp.OnT;
import OOe.FjH;
import RiC.GsX.Tzq;
import SNf.FJf.Rmi.Shz;
import Tqi.OxL.Gqq.TuY;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.EditText;
import com.couchbase.lite.internal.core.C4Constants;
import com.google.android.gms.location.DeviceOrientationRequest;
import hq0.a0;
import hq0.b0;
import hq0.c0;
import hq0.e0;
import hq0.f;
import hq0.f0;
import hq0.h;
import hq0.h0;
import hq0.j;
import hq0.k;
import hq0.l;
import hq0.l0;
import hq0.m0;
import hq0.n;
import hq0.p0;
import hq0.q;
import hq0.s0;
import hq0.u;
import hq0.v;
import hq0.v0;
import hq0.w0;
import hq0.x;
import hq0.z;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
public class b implements hq0.e {
    public static int u = 3889;
    public static int v = 8195;
    private Handler l;

    /* JADX INFO: Incorrect field signature: LKgS; */
    private volatile int n;
    private volatile int o;

    /* JADX INFO: Incorrect field signature: LMri/KJX; */
    private volatile int p;
    private static final a.b w = new a.b(new Pair(C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT), 0L, 0L);
    private static final ArrayList x = new ArrayList();
    private static boolean y = false;

    /* JADX INFO: Incorrect field signature: Lint; */
    private static boolean z = false;
    private static boolean A = false;
    private static boolean B = false;
    private final v0 a = new v0();
    private n b = null;
    private h0 c = null;
    private c0 d = null;
    private FjH e = null;
    private b0 f = null;
    private v g = null;
    private a0 h = null;
    private p0 i = null;
    private e0 j = null;
    private final Tzq k = new AtomicBoolean(false);
    private String m = null;
    private int q = -1;
    public Date r = null;
    private boolean s = false;
    private final ExecutorService t = Executors.newSingleThreadExecutor();

    class a implements Runnable {
        static String b;
        static String c;

        static {
            a(false);
        }

        a() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("doj`G\"EVX@F@\u000eHBHqI^|i_\\");
            c = s0.b("bD^BTl@DO[");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (SensorDataBuilder.b) {
                    return;
                }
                SensorDataBuilder.a().encryptKeyN();
            } catch (Exception e) {
                a.a.d(c, b, new Throwable[]{e});
            }
        }
    }

    /* JADX INFO: renamed from: com.cyberfend.cyfsecurity.b$b, reason: collision with other inner class name */
    class RunnableC0022b implements Runnable {
        static String b;
        static String c;

        static {
            a(false);
        }

        RunnableC0022b() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("bD^BTl@DO[");
            c = s0.b("doj`G\"EVX@F@\u000eIIHqI^|i_\\");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (SensorDataBuilder.b) {
                    return;
                }
                SensorDataBuilder.a().decryptN();
            } catch (Exception e) {
                a.a.d(b, c, new Throwable[]{e});
            }
        }
    }

    class c implements Runnable {
        static String b;
        static String c;

        static {
            a(false);
        }

        c() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("r~pjQwMFN\tZBH_IXk\u0010Hii\\WW");
            c = s0.b("bD^BTl@DO[");
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v5, types: [java.util.concurrent.atomic.AtomicBoolean] */
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    b.this.L();
                } catch (Exception e) {
                    a.a.d(c, b, new Throwable[]{e});
                }
            } finally {
                b.this.k.compareAndSet(true, false);
            }
        }
    }

    class d implements Runnable {
        static String b;
        static TUf c;
        final /* synthetic */ Nlc a;

        static {
            a(false);
        }

        d(b bVar) {
            this.a = bVar;
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("doj`G\"HM\nZMV[HB_jQB(m_FZUW\u0018D[LI^\\Be");
            c = s0.b("Riy}ACMOf@[SKCIY");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (com.cyberfend.cyfsecurity.c.y()) {
                    this.a.i0();
                    this.a.j0();
                    this.a.P();
                    this.a.g0();
                    this.a.h0();
                }
            } catch (Exception e) {
                a.a.d(c, b, new Throwable[]{e});
            }
        }
    }

    class e implements Runnable {
        static String A;
        static Shz B;
        static String C;
        static String D;
        static String E;
        static String F;
        static String G;
        static String H;

        /* JADX INFO: Incorrect field signature: Lshort; */
        static String I;
        static String J;
        static String K;
        static String L;
        static String M;
        static String N;
        static String O;
        static OnT P;
        static String Q;
        static String R;
        static String S;
        static String T;
        static String U;

        /* JADX INFO: Incorrect field signature: Lint; */
        static String V;
        static String b;
        static String c;
        static String d;
        static String e;
        static String f;
        static String g;
        static String h;
        static String i;
        static String j;
        static String k;
        static String l;
        static String m;
        static String n;
        static String o;
        static String p;
        static String q;
        static TuY r;
        static String s;
        static String t;
        static SUR u;
        static String v;
        static String w;
        static Kcp x;
        static String y;
        static String z;

        static {
            a(false);
        }

        e() {
        }

        public static /* synthetic */ void a(boolean z2) {
            if (z2) {
                a(false);
            }
            b = s0.b("\f,.?");
            c = s0.b("EpGk\\q");
            d = s0.b("\f,*>");
            e = s0.b("\f,/=");
            f = s0.b("\f,");
            g = s0.b("\f,(;");
            h = s0.b("noqj[v@WCFF\u0007K[IEwC\u000e|rYB__M\u0018^M\u001dRN^M,\u001eARmmm)mj~yu+Dp|cDtwx");
            i = s0.b("\f,,<");
            j = s0.b("QB}a");
            k = s0.b("\f,,;");
            l = s0.b("\f,)8");
            m = s0.b("\f,/>");
            n = s0.b("\f,.<");
            o = s0.b("Tm|nAgrFDZGUjLXJ@QM`e\u0010WAHVJ\r\u001e");
            p = s0.b("\f,(<");
            q = s0.b("\f,):");
            r = s0.b("Ex~n@nU|ZLZAA_AJmSK");
            s = s0.b("\r,");
            t = s0.b("\f,*?");
            u = s0.b("\f,(?");
            v = s0.b("UB}a");
            w = s0.b("\f,-?");
            x = s0.b("\f,,=");
            y = s0.b("\u00153*!\u0004");
            z = s0.b("\f,,:");
            A = s0.b("EpGz[p");
            B = s0.b("\f$(");
            C = s0.b("\f,.:");
            D = s0.b("\f/,?");
            E = s0.b("ErGj[");
            F = s0.b("\f,(=");
            G = s0.b("\f$)");
            H = s0.b("ErGz[p");
            I = s0.b("\f,.>");
            J = s0.b("EpGj[");
            K = s0.b("\f,)=");
            L = s0.b("bD^BTl@DO[");
            M = s0.b("\f, ?");
            N = s0.b("ErGk\\q");
            O = s0.b("\f%(");
            P = s0.b("\f,.9");
            Q = s0.b("\f,(7");
            R = s0.b("chqcQkOD\nZMI]B^\u000bgQZi:\u0010");
            S = s0.b("GB}a");
            T = s0.b("\f*(");
            U = s0.b("\f,(>");
            V = s0.b("lrlfZl\u0001F\\LFS]\rXYj@Bmt\u0010[@\u001aWM[R\u0011\u001cNAHnY\u0014Dis~p(aoa`iCr{");
        }

        /* JADX WARN: Code duplicated, block: B:124:0x034c A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:129:0x0359 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:134:0x0366 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:139:0x0373 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:144:0x0380 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:150:0x038f A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:156:0x045f  */
        /* JADX WARN: Code duplicated, block: B:158:0x0463 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:160:0x0469 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:161:0x0477  */
        /* JADX WARN: Code duplicated, block: B:165:0x0494 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:170:0x04bc A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:176:0x04ee  */
        /* JADX WARN: Code duplicated, block: B:179:0x04fb A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:180:0x0506  */
        /* JADX WARN: Code duplicated, block: B:183:0x064d A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:184:0x0656  */
        /* JADX WARN: Code duplicated, block: B:187:0x06a4 A[Catch: Exception -> 0x003f, TryCatch #0 {Exception -> 0x003f, blocks: (B:3:0x000b, B:5:0x0037, B:8:0x0042, B:11:0x0052, B:13:0x0074, B:28:0x00b5, B:30:0x0106, B:32:0x0116, B:33:0x0124, B:35:0x0147, B:36:0x0151, B:38:0x015e, B:39:0x0168, B:41:0x016c, B:44:0x0177, B:47:0x0185, B:49:0x018d, B:52:0x019d, B:54:0x01a5, B:56:0x01b1, B:66:0x01d8, B:76:0x0201, B:78:0x0215, B:80:0x0232, B:82:0x024c, B:84:0x0260, B:85:0x0272, B:89:0x028a, B:91:0x0290, B:94:0x029d, B:96:0x02a9, B:98:0x02b5, B:99:0x02bf, B:101:0x02d9, B:103:0x02f2, B:105:0x02fa, B:108:0x030f, B:110:0x0313, B:113:0x031d, B:115:0x0323, B:119:0x0330, B:121:0x0343, B:123:0x0347, B:126:0x0350, B:128:0x0354, B:131:0x035d, B:133:0x0361, B:136:0x036a, B:138:0x036e, B:141:0x0377, B:143:0x037b, B:146:0x0384, B:148:0x0388, B:151:0x0392, B:153:0x044d, B:155:0x0451, B:158:0x0463, B:160:0x0469, B:163:0x047b, B:165:0x0494, B:167:0x04a0, B:168:0x04b4, B:170:0x04bc, B:172:0x04c8, B:174:0x04e4, B:177:0x04ef, B:179:0x04fb, B:181:0x0508, B:183:0x064d, B:185:0x0657, B:187:0x06a4, B:189:0x06b0, B:193:0x06c0, B:195:0x06ce, B:197:0x06da, B:199:0x06f1, B:201:0x06fd, B:202:0x0711, B:204:0x071f, B:206:0x0723, B:208:0x072b, B:210:0x0731, B:211:0x073a, B:216:0x0755, B:218:0x0759, B:220:0x0763, B:222:0x076b, B:224:0x077e, B:223:0x0776, B:212:0x073d, B:213:0x0745, B:215:0x074b, B:150:0x038f, B:144:0x0380, B:139:0x0373, B:134:0x0366, B:129:0x0359, B:124:0x034c, B:75:0x01fe, B:65:0x01d5, B:68:0x01dc, B:70:0x01e8, B:71:0x01eb, B:73:0x01f7, B:58:0x01b5, B:60:0x01c1, B:61:0x01c4, B:63:0x01d0), top: B:228:0x000b, inners: #1, #2 }] */
        /* JADX WARN: Code duplicated, block: B:190:0x06bb  */
        /* JADX WARN: Code duplicated, block: B:192:0x06be A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:245:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        public void run() {
            String strW;
            String strT;
            String strV;
            String strL;
            String strK;
            boolean zX;
            boolean zY;
            int i2;
            String strValueOf;
            String strValueOf2;
            String strValueOf3;
            String strValueOf4;
            String strValueOf5;
            String strValueOf6;
            a.b bVar;
            String str;
            String str2;
            a.b bVar2;
            String str3;
            String str4;
            ArrayList arrayList;
            String str5;
            String strU;
            String str6;
            Object[] objArrU;
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            Object obj5;
            Object obj6;
            Object obj7;
            Object obj8;
            Object obj9;
            try {
                a.a.g(L, R + Thread.currentThread(), new Throwable[0]);
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (u.a().equals(r)) {
                    u.d(q.a());
                }
                String str7 = f;
                int i3 = com.cyberfend.cyfsecurity.c.p;
                if (b.this.j != null) {
                    strW = b.this.j.w();
                    strT = b.this.j.t();
                    strV = b.this.j.v();
                } else {
                    strW = str7;
                    strT = strW;
                    strV = C4Constants.LogDomain.DEFAULT;
                }
                if (b.this.h != null) {
                    try {
                        strL = b.this.h.L() != null ? b.this.h.L() : C4Constants.LogDomain.DEFAULT;
                    } catch (Exception unused) {
                        strL = str7;
                    }
                    try {
                        a0 a0Var = b.this.h;
                        Boolean bool = Boolean.TRUE;
                        strK = a0Var.K(bool) != null ? b.this.h.K(bool) : C4Constants.LogDomain.DEFAULT;
                    } catch (Exception unused2) {
                        strK = str7;
                    }
                } else {
                    strK = str7;
                    strL = strK;
                }
                String str8 = strW + "," + h.g(strW) + "," + String.valueOf(new Random().nextInt()) + "," + String.valueOf(w0.a / 2);
                a.b bVarF = b.this.e.f();
                a.b bVarF2 = b.this.d.f();
                if (bVarF == null) {
                    a.a.h(L, h, new Throwable[0]);
                    bVarF = b.w;
                }
                if (bVarF2 == null) {
                    a.a.h(L, V, new Throwable[0]);
                    bVarF2 = b.w;
                }
                String strE = b.this.e.e();
                String strE2 = b.this.d.e();
                Pair pair = new Pair(C4Constants.LogDomain.DEFAULT, 0L);
                if (b.this.f != null) {
                    pair = b.this.f.e();
                }
                Pair pair2 = new Pair(C4Constants.LogDomain.DEFAULT, 0L);
                if (b.this.b != null) {
                    pair2 = b.this.b.n();
                }
                String str9 = f;
                if (pair2 != null) {
                    str9 = (String) pair2.first;
                }
                String str10 = pair != null ? (String) pair.first : str9;
                String str11 = strK;
                String strC = b.this.c != null ? b.this.c.c() : str9;
                String str12 = strL;
                String strA = b.this.g != null ? b.this.g.a() : C4Constants.LogDomain.DEFAULT;
                String str13 = E;
                String str14 = strT;
                try {
                    if (b.this.e.i()) {
                        str13 = H;
                    } else if (!b.this.e.h()) {
                        str13 = N;
                    }
                } catch (Exception unused3) {
                    str13 = H;
                }
                String str15 = str13;
                String str16 = J;
                try {
                    if (b.this.d.i()) {
                        str16 = A;
                    } else if (!b.this.d.h()) {
                        str16 = c;
                    }
                } catch (Exception unused4) {
                    str16 = A;
                }
                String str17 = str16;
                String str18 = v;
                String str19 = str10;
                String str20 = S;
                String str21 = str9;
                String str22 = j;
                String str23 = strV;
                if (b.this.j != null) {
                    zX = b.this.j.x();
                    zY = b.this.j.y();
                } else {
                    zX = false;
                    zY = false;
                }
                String str24 = str15 + "," + str17 + "," + str18;
                if (zX) {
                    str24 = str24 + "," + str20;
                }
                if (zY) {
                    str24 = str24 + "," + str22;
                }
                long jUptimeMillis2 = (SystemClock.uptimeMillis() - jUptimeMillis) * 1000;
                int i4 = Looper.myLooper() != Looper.getMainLooper() ? 1 : 0;
                boolean zD = j.d();
                long jLongValue = pair2 != null ? ((Long) pair2.second).longValue() : 0L;
                if (pair != null) {
                    jLongValue += ((Long) pair.second).longValue();
                }
                if (bVarF != null) {
                    jLongValue += ((Long) bVarF.b).longValue();
                }
                if (bVarF2 != null) {
                    jLongValue += ((Long) bVarF2.b).longValue();
                }
                String str25 = strA;
                long j2 = jLongValue;
                String str26 = strC;
                long jCurrentTimeMillis = System.currentTimeMillis() - w0.a;
                String str27 = str24;
                long jO = b.this.b != null ? b.this.b.o() : 0L;
                long jF = b.this.f != null ? b.this.f.f() : 0L;
                int iIntValue = (bVarF == null || (obj9 = bVarF.c) == null) ? 0 : ((Long) obj9).intValue();
                if (bVarF2 != null) {
                    i2 = i4;
                    Object obj10 = bVarF2.c;
                    int iIntValue2 = obj10 != null ? ((Long) obj10).intValue() : 0;
                    long j3 = jF;
                    long j4 = jO;
                    long jG = b.g((int) j2, (int) (jO + j3 + ((long) iIntValue) + ((long) iIntValue2)), (int) jCurrentTimeMillis);
                    if (pair2 != null || (obj8 = pair2.second) == null) {
                        strValueOf = f;
                    } else {
                        strValueOf = String.valueOf(obj8);
                    }
                    if (pair != null || (obj7 = pair.second) == null) {
                        strValueOf2 = f;
                    } else {
                        strValueOf2 = String.valueOf(obj7);
                    }
                    if (bVarF != null || (obj6 = bVarF.b) == null) {
                        strValueOf3 = f;
                    } else {
                        strValueOf3 = String.valueOf(obj6);
                    }
                    if (bVarF2 != null || (obj5 = bVarF2.b) == null) {
                        strValueOf4 = f;
                    } else {
                        strValueOf4 = String.valueOf(obj5);
                    }
                    if (bVarF != null || (obj4 = bVarF.c) == null) {
                        strValueOf5 = f;
                    } else {
                        strValueOf5 = String.valueOf(obj4);
                    }
                    if (bVarF2 != null || (obj3 = bVarF2.c) == null) {
                        strValueOf6 = f;
                    } else {
                        strValueOf6 = String.valueOf(obj3);
                    }
                    bVar = bVarF2;
                    String str28 = (strValueOf + "," + strValueOf2 + "," + strValueOf3 + "," + strValueOf4 + "," + j2 + "," + jCurrentTimeMillis + "," + j4 + "," + j3 + "," + strValueOf5 + "," + strValueOf6 + "," + (w0.f * 1000) + "," + jUptimeMillis2 + "," + w0.g + "," + jG + "," + w0.a + "," + b.this.K() + "," + b.this.H() + "," + b.this.N()) + s;
                    String str29 = i2 + "," + (zD ? 1 : 0);
                    if (bVarF != null || (obj2 = bVarF.a) == null) {
                        str = null;
                        str2 = null;
                    } else {
                        str2 = (String) ((Pair) obj2).first;
                        str = (String) ((Pair) obj2).second;
                    }
                    if (bVar != null) {
                        bVar2 = bVar;
                        obj = bVar2.a;
                        if (obj != null) {
                            str4 = (String) ((Pair) obj).first;
                            str3 = (String) ((Pair) obj).second;
                        }
                        arrayList = new ArrayList();
                        arrayList.add(new Pair(C4Constants.LogDomain.DEFAULT, y));
                        if (b.this.i != null && b.this.i.T() != null) {
                            arrayList.add(new Pair(B, b.this.i.T()));
                        }
                        if (b.this.i != null || b.this.i.W() == null) {
                            str5 = C4Constants.LogDomain.DEFAULT;
                        } else {
                            String strW2 = b.this.i.W();
                            if (!h.d(strW2).equals(k.j().k())) {
                                b.this.b0(12);
                            }
                            str5 = strW2;
                        }
                        if (b.this.j.u() != null) {
                            strU = b.this.j.u();
                        } else {
                            strU = str7;
                        }
                        String strO = b.this.O();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        String str30 = str5;
                        linkedHashMap.put(T, new Pair(T, C4Constants.LogDomain.DEFAULT));
                        linkedHashMap.put(O, new Pair(O, C4Constants.LogDomain.DEFAULT));
                        linkedHashMap.put(d, new Pair(d, C4Constants.LogDomain.DEFAULT));
                        linkedHashMap.put(u, new Pair(u, str8));
                        linkedHashMap.put(U, new Pair(U, str27));
                        linkedHashMap.put(F, new Pair(F, str26));
                        linkedHashMap.put(p, new Pair(p, str25));
                        linkedHashMap.put(g, new Pair(g, str23));
                        linkedHashMap.put(Q, new Pair(Q, str21));
                        linkedHashMap.put(K, new Pair(K, u.a()));
                        linkedHashMap.put(l, new Pair(l, str19));
                        linkedHashMap.put(t, new Pair(t, u.b()));
                        linkedHashMap.put(k, new Pair(k, str));
                        linkedHashMap.put(b, new Pair(b, strE));
                        linkedHashMap.put(x, new Pair(x, str2));
                        linkedHashMap.put(z, new Pair(z, str3));
                        linkedHashMap.put(I, new Pair(I, strE2));
                        linkedHashMap.put(i, new Pair(i, str4));
                        linkedHashMap.put(w, new Pair(w, str29));
                        linkedHashMap.put(n, new Pair(n, str14));
                        linkedHashMap.put(C, new Pair(C, str12));
                        linkedHashMap.put(P, new Pair(P, str11));
                        String str31 = m;
                        String str32 = m;
                        if (b.this.m != null) {
                            str6 = b.this.m;
                        } else {
                            str6 = C4Constants.LogDomain.DEFAULT;
                        }
                        linkedHashMap.put(str31, new Pair(str32, str6));
                        linkedHashMap.put(D, new Pair(D, "0"));
                        linkedHashMap.put(e, new Pair(e, l.q().r()));
                        linkedHashMap.put(M, new Pair(M, strU));
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                        linkedHashMap2.put(q, new Pair(q, str28));
                        if (b.this.i != null || b.this.i.U() == null) {
                            objArrU = null;
                        } else {
                            objArrU = b.this.i.U();
                        }
                        if (bVarF != null || bVar2 == null) {
                        }
                        if (((Long) bVarF.c).longValue() >= 16 || ((Long) bVar2.c).longValue() >= 16) {
                            ArrayList<Pair<String, String>> arrayList2 = new ArrayList<>();
                            arrayList2.add(new Pair<>(C4Constants.LogDomain.DEFAULT, y));
                            if (b.this.i != null && b.this.i.T() != null) {
                                arrayList2.add(new Pair<>(B, b.this.i.T()));
                            }
                            arrayList2.add(new Pair<>(G, strO));
                            if (objArrU != null) {
                                for (Object obj11 : objArrU) {
                                    if (linkedHashMap2.containsKey(obj11) && linkedHashMap2.get(obj11) != null) {
                                        arrayList2.add((Pair) linkedHashMap2.get(obj11));
                                    }
                                }
                            } else {
                                Iterator it = linkedHashMap2.values().iterator();
                                while (it.hasNext()) {
                                    arrayList2.add((Pair) it.next());
                                }
                            }
                            k.j().s(!SensorDataBuilder.b ? SensorDataBuilder.a().buildN(arrayList2) : null, str30, b.this.i != null ? b.this.i.Z() : k.j().h(), strO);
                            return;
                        }
                        return;
                    }
                    bVar2 = bVar;
                    str3 = null;
                    str4 = null;
                    arrayList = new ArrayList();
                    arrayList.add(new Pair(C4Constants.LogDomain.DEFAULT, y));
                    if (b.this.i != null) {
                        arrayList.add(new Pair(B, b.this.i.T()));
                    }
                    if (b.this.i != null) {
                        str5 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str5 = C4Constants.LogDomain.DEFAULT;
                    }
                    if (b.this.j.u() != null) {
                        strU = b.this.j.u();
                    } else {
                        strU = str7;
                    }
                    String strO2 = b.this.O();
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    String str33 = str5;
                    linkedHashMap3.put(T, new Pair(T, C4Constants.LogDomain.DEFAULT));
                    linkedHashMap3.put(O, new Pair(O, C4Constants.LogDomain.DEFAULT));
                    linkedHashMap3.put(d, new Pair(d, C4Constants.LogDomain.DEFAULT));
                    linkedHashMap3.put(u, new Pair(u, str8));
                    linkedHashMap3.put(U, new Pair(U, str27));
                    linkedHashMap3.put(F, new Pair(F, str26));
                    linkedHashMap3.put(p, new Pair(p, str25));
                    linkedHashMap3.put(g, new Pair(g, str23));
                    linkedHashMap3.put(Q, new Pair(Q, str21));
                    linkedHashMap3.put(K, new Pair(K, u.a()));
                    linkedHashMap3.put(l, new Pair(l, str19));
                    linkedHashMap3.put(t, new Pair(t, u.b()));
                    linkedHashMap3.put(k, new Pair(k, str));
                    linkedHashMap3.put(b, new Pair(b, strE));
                    linkedHashMap3.put(x, new Pair(x, str2));
                    linkedHashMap3.put(z, new Pair(z, str3));
                    linkedHashMap3.put(I, new Pair(I, strE2));
                    linkedHashMap3.put(i, new Pair(i, str4));
                    linkedHashMap3.put(w, new Pair(w, str29));
                    linkedHashMap3.put(n, new Pair(n, str14));
                    linkedHashMap3.put(C, new Pair(C, str12));
                    linkedHashMap3.put(P, new Pair(P, str11));
                    String str34 = m;
                    String str35 = m;
                    if (b.this.m != null) {
                        str6 = b.this.m;
                    } else {
                        str6 = C4Constants.LogDomain.DEFAULT;
                    }
                    linkedHashMap3.put(str34, new Pair(str35, str6));
                    linkedHashMap3.put(D, new Pair(D, "0"));
                    linkedHashMap3.put(e, new Pair(e, l.q().r()));
                    linkedHashMap3.put(M, new Pair(M, strU));
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap(linkedHashMap3);
                    linkedHashMap4.put(q, new Pair(q, str28));
                    if (b.this.i != null) {
                        objArrU = null;
                    } else {
                        objArrU = null;
                    }
                    if (bVarF != null) {
                    }
                }
                i2 = i4;
                long j5 = jF;
                long j6 = jO;
                long jG2 = b.g((int) j2, (int) (jO + j5 + ((long) iIntValue) + ((long) iIntValue2)), (int) jCurrentTimeMillis);
                if (pair2 != null) {
                    strValueOf = f;
                } else {
                    strValueOf = f;
                }
                if (pair != null) {
                    strValueOf2 = f;
                } else {
                    strValueOf2 = f;
                }
                if (bVarF != null) {
                    strValueOf3 = f;
                } else {
                    strValueOf3 = f;
                }
                if (bVarF2 != null) {
                    strValueOf4 = f;
                } else {
                    strValueOf4 = f;
                }
                if (bVarF != null) {
                    strValueOf5 = f;
                } else {
                    strValueOf5 = f;
                }
                if (bVarF2 != null) {
                    strValueOf6 = f;
                } else {
                    strValueOf6 = f;
                }
                bVar = bVarF2;
                String str210 = (strValueOf + "," + strValueOf2 + "," + strValueOf3 + "," + strValueOf4 + "," + j2 + "," + jCurrentTimeMillis + "," + j6 + "," + j5 + "," + strValueOf5 + "," + strValueOf6 + "," + (w0.f * 1000) + "," + jUptimeMillis2 + "," + w0.g + "," + jG2 + "," + w0.a + "," + b.this.K() + "," + b.this.H() + "," + b.this.N()) + s;
                String str211 = i2 + "," + (zD ? 1 : 0);
                if (bVarF != null) {
                    str = null;
                    str2 = null;
                } else {
                    str = null;
                    str2 = null;
                }
                if (bVar != null) {
                    bVar2 = bVar;
                    obj = bVar2.a;
                    if (obj != null) {
                        str4 = (String) ((Pair) obj).first;
                        str3 = (String) ((Pair) obj).second;
                    }
                    arrayList = new ArrayList();
                    arrayList.add(new Pair(C4Constants.LogDomain.DEFAULT, y));
                    if (b.this.i != null) {
                        arrayList.add(new Pair(B, b.this.i.T()));
                    }
                    if (b.this.i != null) {
                        str5 = C4Constants.LogDomain.DEFAULT;
                    } else {
                        str5 = C4Constants.LogDomain.DEFAULT;
                    }
                    if (b.this.j.u() != null) {
                        strU = b.this.j.u();
                    } else {
                        strU = str7;
                    }
                    String strO3 = b.this.O();
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    String str36 = str5;
                    linkedHashMap5.put(T, new Pair(T, C4Constants.LogDomain.DEFAULT));
                    linkedHashMap5.put(O, new Pair(O, C4Constants.LogDomain.DEFAULT));
                    linkedHashMap5.put(d, new Pair(d, C4Constants.LogDomain.DEFAULT));
                    linkedHashMap5.put(u, new Pair(u, str8));
                    linkedHashMap5.put(U, new Pair(U, str27));
                    linkedHashMap5.put(F, new Pair(F, str26));
                    linkedHashMap5.put(p, new Pair(p, str25));
                    linkedHashMap5.put(g, new Pair(g, str23));
                    linkedHashMap5.put(Q, new Pair(Q, str21));
                    linkedHashMap5.put(K, new Pair(K, u.a()));
                    linkedHashMap5.put(l, new Pair(l, str19));
                    linkedHashMap5.put(t, new Pair(t, u.b()));
                    linkedHashMap5.put(k, new Pair(k, str));
                    linkedHashMap5.put(b, new Pair(b, strE));
                    linkedHashMap5.put(x, new Pair(x, str2));
                    linkedHashMap5.put(z, new Pair(z, str3));
                    linkedHashMap5.put(I, new Pair(I, strE2));
                    linkedHashMap5.put(i, new Pair(i, str4));
                    linkedHashMap5.put(w, new Pair(w, str211));
                    linkedHashMap5.put(n, new Pair(n, str14));
                    linkedHashMap5.put(C, new Pair(C, str12));
                    linkedHashMap5.put(P, new Pair(P, str11));
                    String str37 = m;
                    String str38 = m;
                    if (b.this.m != null) {
                        str6 = b.this.m;
                    } else {
                        str6 = C4Constants.LogDomain.DEFAULT;
                    }
                    linkedHashMap5.put(str37, new Pair(str38, str6));
                    linkedHashMap5.put(D, new Pair(D, "0"));
                    linkedHashMap5.put(e, new Pair(e, l.q().r()));
                    linkedHashMap5.put(M, new Pair(M, strU));
                    LinkedHashMap linkedHashMap6 = new LinkedHashMap(linkedHashMap5);
                    linkedHashMap6.put(q, new Pair(q, str210));
                    if (b.this.i != null) {
                        objArrU = null;
                    } else {
                        objArrU = null;
                    }
                    if (bVarF != null) {
                    }
                }
                bVar2 = bVar;
                str3 = null;
                str4 = null;
                arrayList = new ArrayList();
                arrayList.add(new Pair(C4Constants.LogDomain.DEFAULT, y));
                if (b.this.i != null) {
                    arrayList.add(new Pair(B, b.this.i.T()));
                }
                if (b.this.i != null) {
                    str5 = C4Constants.LogDomain.DEFAULT;
                } else {
                    str5 = C4Constants.LogDomain.DEFAULT;
                }
                if (b.this.j.u() != null) {
                    strU = b.this.j.u();
                } else {
                    strU = str7;
                }
                String strO4 = b.this.O();
                LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                String str39 = str5;
                linkedHashMap7.put(T, new Pair(T, C4Constants.LogDomain.DEFAULT));
                linkedHashMap7.put(O, new Pair(O, C4Constants.LogDomain.DEFAULT));
                linkedHashMap7.put(d, new Pair(d, C4Constants.LogDomain.DEFAULT));
                linkedHashMap7.put(u, new Pair(u, str8));
                linkedHashMap7.put(U, new Pair(U, str27));
                linkedHashMap7.put(F, new Pair(F, str26));
                linkedHashMap7.put(p, new Pair(p, str25));
                linkedHashMap7.put(g, new Pair(g, str23));
                linkedHashMap7.put(Q, new Pair(Q, str21));
                linkedHashMap7.put(K, new Pair(K, u.a()));
                linkedHashMap7.put(l, new Pair(l, str19));
                linkedHashMap7.put(t, new Pair(t, u.b()));
                linkedHashMap7.put(k, new Pair(k, str));
                linkedHashMap7.put(b, new Pair(b, strE));
                linkedHashMap7.put(x, new Pair(x, str2));
                linkedHashMap7.put(z, new Pair(z, str3));
                linkedHashMap7.put(I, new Pair(I, strE2));
                linkedHashMap7.put(i, new Pair(i, str4));
                linkedHashMap7.put(w, new Pair(w, str211));
                linkedHashMap7.put(n, new Pair(n, str14));
                linkedHashMap7.put(C, new Pair(C, str12));
                linkedHashMap7.put(P, new Pair(P, str11));
                String str310 = m;
                String str311 = m;
                if (b.this.m != null) {
                    str6 = b.this.m;
                } else {
                    str6 = C4Constants.LogDomain.DEFAULT;
                }
                linkedHashMap7.put(str310, new Pair(str311, str6));
                linkedHashMap7.put(D, new Pair(D, "0"));
                linkedHashMap7.put(e, new Pair(e, l.q().r()));
                linkedHashMap7.put(M, new Pair(M, strU));
                LinkedHashMap linkedHashMap8 = new LinkedHashMap(linkedHashMap7);
                linkedHashMap8.put(q, new Pair(q, str210));
                if (b.this.i != null) {
                    objArrU = null;
                } else {
                    objArrU = null;
                }
                if (bVarF != null) {
                }
            } catch (Exception e2) {
                a.a.d(L, o + e2.getMessage(), new Throwable[0]);
                f0.b(e2);
            }
        }
    }

    b() {
        this.l = null;
        try {
            this.l = new Handler(Looper.getMainLooper());
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("mtk{PlDQ\nAIIJAIY#Y@at\u0010TRSUME["), new Throwable[]{e2});
        }
    }

    static synchronized boolean B(Window window) {
        int iHashCode = window.hashCode();
        int i = 0;
        while (true) {
            ArrayList arrayList = x;
            if (i >= arrayList.size()) {
                arrayList.add(Integer.valueOf(iHashCode));
                return false;
            }
            if (iHashCode == ((Integer) arrayList.get(i)).intValue()) {
                return true;
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String O() {
        try {
            p0 p0Var = this.i;
            return p0Var != null ? p0Var.X() : k.j().g();
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("FxlLEpbEC`FAAkCYPU@{oBvRNX\u0018RLOSI\b\u0001") + e2.getMessage(), new Throwable[0]);
            return "0";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        int i = this.q + 1;
        this.q = i;
        if (i % 5 != 0) {
            return;
        }
        G();
    }

    public static void V(Window window) {
        int iHashCode = window.hashCode();
        int i = 0;
        while (true) {
            try {
                ArrayList arrayList = x;
                if (i >= arrayList.size()) {
                    return;
                }
                if (iHashCode == ((Integer) arrayList.get(i)).intValue()) {
                    arrayList.remove(Integer.valueOf(iHashCode));
                }
                i++;
            } catch (Exception unused) {
                return;
            }
        }
    }

    private boolean c() {
        int i;
        if (this.d.g() >= 16 || this.e.g() >= 16 || !k.j().r()) {
            return false;
        }
        if ((u ^ 3889) != 0) {
            do {
                i = u;
            } while (i + 39 != 31);
            u = (i * 94) ^ 1627;
        }
        return true;
    }

    private void d() {
        try {
            this.e.j();
            this.d.j();
        } catch (Exception e2) {
            f0.b(e2);
        }
    }

    private String e() {
        try {
            String strE = k.j().e();
            String str = C4Constants.LogDomain.DEFAULT;
            if (strE == null || strE.isEmpty()) {
                strE = C4Constants.LogDomain.DEFAULT;
            }
            try {
                if (this.k.compareAndSet(false, true)) {
                    if (this.l == null) {
                        this.l = new Handler(Looper.getMainLooper());
                    }
                    this.l.postDelayed(new c(), DeviceOrientationRequest.OUTPUT_PERIOD_FAST);
                }
            } catch (Exception e2) {
                a.a.d(s0.b("bD^BTl@DO["), s0.b("g|qcPf\u0001WE\t[DFHH^oU\u000e{e^A\\H\u0019\\VJ\\\u001cIWGr[GI"), new Throwable[]{e2});
                this.k.set(false);
            }
            String strZ = z();
            String strN = k.j().n();
            String strK0 = k0(l0.i().l());
            String strK1 = k0(m0.B().C());
            StringBuilder sb = new StringBuilder();
            sb.append(strE);
            sb.append("$");
            sb.append(strK0);
            sb.append("$");
            sb.append(strK1);
            sb.append("$");
            if (strN != null) {
                str = strN;
            }
            sb.append(str);
            sb.append("$");
            if (strZ == null) {
                strZ = s0.b("\u0011;>)\u0005$\u0007\u0005\u001a\u000f\u000e\u0001\u001a\u0003\u001e\u00052");
            }
            sb.append(strZ);
            return sb.toString();
        } catch (Exception e3) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("FxlLTaIFNzMI]B^obDO(fQ[__]"), new Throwable[]{e3});
            f0.b(e3);
            return s0.b("Ex~n@nU\u000eGFJNBH");
        }
    }

    private synchronized void f(Application application, String str, String str2, String str3, String str4) {
        if (application != null) {
            try {
                if (this.i != null) {
                    this.r = new Date();
                    this.i.N(application, str, str2, str3, str4);
                }
            } catch (Exception e2) {
                f0.b(e2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long g(int i, int i2, int i3) {
        int i4;
        int i5;
        int i6;
        long j = ((long) i) << 32;
        long j2 = i2;
        if ((v ^ 8195) == 0) {
            return za.a.b((j2 & 4294967295L) | j, i3);
        }
        while (true) {
            int i7 = v;
            int i8 = i7 + 13;
            if (i8 == 2) {
                v = ((i7 * 63) % 10) >> 108;
                if ((u ^ 3889) != 0) {
                    do {
                        i4 = u;
                        i5 = i4 + 52;
                        if (i5 == 21) {
                            while (true) {
                                u = (u ^ 1909) % 28;
                            }
                        }
                    } while (i5 != 72);
                    while (true) {
                        u = u + i4 + i4 + i4;
                    }
                }
            } else if (i8 != 6) {
                if (i8 == 98) {
                    while (true) {
                        v = (v % 77) % 114;
                    }
                }
            }
            v = (v % 48) % 56;
            if (u <= 3888) {
                while (true) {
                    i6 = u;
                    int i9 = i6 + 26;
                    if (i9 == 64) {
                        while (true) {
                            u = (u ^ 3386) >> 94;
                        }
                    } else if (i9 != 192) {
                        if (i9 == 382) {
                            u = ((u + i6) % 124) * 98;
                            break;
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    u = (u ^ 4943) + i6;
                    u = ((u + i6) % 124) * 98;
                }
            }
        }
    }

    private void h() {
        try {
            b0 b0Var = this.f;
            if (b0Var != null) {
                b0Var.h();
            }
            n nVar = this.b;
            if (nVar != null) {
                nVar.q();
            }
            h0 h0Var = this.c;
            if (h0Var != null) {
                h0Var.e();
            }
            u.c();
            w0.a();
        } catch (Exception e2) {
            f0.b(e2);
        }
    }

    private void i() {
        this.a.d(new d(this));
    }

    private String k0(String str) {
        return str != null ? str : C4Constants.LogDomain.DEFAULT;
    }

    private String z() {
        String strG;
        String strH;
        String strO;
        String strS;
        String strF = "0";
        try {
            p0 p0Var = this.i;
            if (p0Var != null) {
                strG = p0Var.X();
                strH = this.i.Z();
                strO = this.i.a0();
            } else {
                strG = k.j().g();
                strH = k.j().h();
                strO = k.j().o();
            }
            try {
                e0 e0Var = this.j;
                strS = e0Var != null ? e0Var.s() : null;
                if (strS == null || strS.isEmpty() || s0.b("\f,").equals(strS) || "0".equals(strS)) {
                    strS = k.j().f();
                } else {
                    try {
                        k.j().y(strS);
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
                strS = "0";
            }
            if (strO == null || strO.isEmpty()) {
                return strG + s0.b("\u0007;>") + strS + s0.b("\u0007;>") + strH + s0.b("\u0007;>") + s0.b("\u00153*!\u0004");
            }
            return strG + s0.b("\u0007;>") + strS + s0.b("\u0007;>") + strH + s0.b("\u0007;>") + s0.b("\u00153*!\u0004") + s0.b("\u0007;>") + strO;
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("ChqcQAQQy@OIOAhJwQ\u000emrB]A\u0000\u0019") + e2.getMessage(), new Throwable[0]);
            try {
                e0 e0Var2 = this.j;
                String strS2 = e0Var2 != null ? e0Var2.s() : null;
                if (strS2 == null || strS2.isEmpty() || s0.b("\f,").equals(strS2) || "0".equals(strS2)) {
                    strF = k.j().f();
                } else {
                    try {
                        k.j().y(strS2);
                    } catch (Throwable unused3) {
                    }
                    strF = strS2;
                }
            } catch (Throwable unused4) {
            }
            return s0.b("\u0011;>)") + strF + s0.b("\u0007;>?\u0013$\u0007") + s0.b("\u00153*!\u0004");
        }
    }

    public synchronized Boolean A() {
        if (this.r == null) {
            return Boolean.FALSE;
        }
        Date date = new Date();
        p0 p0Var = this.i;
        return Boolean.valueOf((date.getTime() - this.r.getTime()) / 1000 > ((long) ((p0Var == null || p0Var.V() <= 0) ? 3600 : this.i.V())));
    }

    public void C(Activity activity) {
        try {
            if (this.c != null) {
                ViewTreeObserver viewTreeObserver = activity.getWindow().getDecorView().getRootView().getViewTreeObserver();
                f fVarD = this.c.d();
                if (fVarD != null && viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalFocusChangeListener(fVarD);
                }
                this.c.b();
            }
        } catch (Exception e2) {
            f0.b(e2);
        }
    }

    public synchronized void D(Application application) {
        if (this.d != null) {
            return;
        }
        this.d = new c0(application, this);
    }

    public synchronized void E(Application application) {
        if (this.e != null) {
            return;
        }
        this.e = new z(application, this);
    }

    public void F() {
        try {
            new Thread(new RunnableC0022b()).start();
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("g|qcPf\u0001WE\t[SO_X\u000bgUMzy@FZUW\u0018CVOYZV"), new Throwable[]{e2});
        }
    }

    public void G() {
        try {
            new Thread(new a()).start();
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("g|qcPf\u0001WE\t[SO_X\u000bf^Mzy@FZUW\u0018CVOYZV"), new Throwable[]{e2});
        }
    }

    public int H() {
        return this.o;
    }

    public synchronized p0 I() {
        return this.i;
    }

    p0 J() {
        return this.i;
    }

    public int K() {
        return this.n;
    }

    synchronized String L() {
        try {
            a.a.g(s0.b("bD^BTl@DO["), s0.b("fxl{\\lF\u0003YLFTA_\fObDO"), new Throwable[0]);
            String strI = k.j().i();
            if (this.d == null || this.e == null) {
                a.a.d(s0.b("bD^BTl@DO["), s0.b("`vybTkcbz\t{ce\rEX#^A| Y\\ZNPY[WGY_"), new Throwable[0]);
                if (strI == null) {
                    strI = s0.b("Ex~n@nU\u000eGFJNBH");
                }
                return strI;
            }
            try {
                String strY = y();
                if (strY != null && !strY.isEmpty()) {
                    strI = strY;
                }
                hq0.a.p().l();
            } catch (Exception e2) {
                a.a.d(s0.b("bD^BTl@DO["), s0.b("g|qcPf\u0001WE\tOBZ\r_NmCAz TSG["), new Throwable[]{e2});
                f0.b(e2);
                hq0.a.p().m(Boolean.FALSE);
            }
            a.a.g(s0.b("bD^BTl@DO["), s0.b("rxv|Zp\u0001gK]I\u001d\u000e") + strI, new Throwable[0]);
            if (strI == null) {
                strI = s0.b("Ex~n@nU\u000eGFJNBH");
            }
            return strI;
        } catch (Throwable th) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("boq{\\a@O\nLZUA_\fBm\u0010ImtcW]IVJs_I]"), new Throwable[]{th});
            return s0.b("Ex~n@nU\u000eGFJNBH");
        }
    }

    public e0 M() {
        return this.j;
    }

    int N() {
        return this.p;
    }

    public synchronized void Q(Application application) {
        try {
            if (!A && application != null) {
                this.h = new a0(application);
                A = true;
                b();
            }
        } catch (Exception e2) {
            hq0.a.p().k(Boolean.FALSE);
            f0.b(e2);
            a(e2.getMessage(), gk.d.COMMON_ADDITIONAL_DEVICE_INFO_FAILURE);
        }
    }

    public synchronized void R(Application application) {
        if (!z) {
            v vVar = new v();
            this.g = vVar;
            application.registerActivityLifecycleCallbacks(vVar);
            z = true;
            b();
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0043  */
    /* JADX WARN: Code duplicated, block: B:29:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    public synchronized void S(Application application, String str, String str2, String str3, String str4) throws Throwable {
        Throwable th;
        b bVar;
        boolean z2;
        boolean z3 = true;
        try {
            if (application != null) {
                try {
                    if (B) {
                        try {
                            if (B || this.i == null) {
                                bVar = this;
                                String strB = s0.b("bD^BTl@DO[");
                                StringBuilder sb = new StringBuilder();
                                sb.append(s0.b("b|vaZv\u0001JD@\\NOAEQf\u0010j[C\u0010\u007fRTX_RL\u0007\u001cZBQ="));
                                if (application != null) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                sb.append(z2);
                                sb.append(s0.b("\r=||VKOJ^@IKGWIO>"));
                                sb.append(B);
                                sb.append(s0.b("\r=||VO@MKNMU\u0013"));
                                if (bVar.i == null) {
                                    z3 = false;
                                }
                                sb.append(z3);
                                a.a.h(strB, sb.toString(), new Throwable[0]);
                            } else {
                                bVar = this;
                                bVar.f(application, str, str2, str3, str4);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th = th;
                            throw th;
                        }
                    } else {
                        if (this.i != null) {
                            return;
                        }
                        this.r = new Date();
                        this.i = new p0(application, str, str2, str3, str4);
                        B = true;
                        b();
                        bVar = this;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } else if (B) {
                bVar = this;
                String strB2 = s0.b("bD^BTl@DO[");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(s0.b("b|vaZv\u0001JD@\\NOAEQf\u0010j[C\u0010\u007fRTX_RL\u0007\u001cZBQ="));
                if (application != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb2.append(z2);
                sb2.append(s0.b("\r=||VKOJ^@IKGWIO>"));
                sb2.append(B);
                sb2.append(s0.b("\r=||VO@MKNMU\u0013"));
                if (bVar.i == null) {
                    z3 = false;
                }
                sb2.append(z3);
                a.a.h(strB2, sb2.toString(), new Throwable[0]);
            } else {
                bVar = this;
                String strB3 = s0.b("bD^BTl@DO[");
                StringBuilder sb3 = new StringBuilder();
                sb3.append(s0.b("b|vaZv\u0001JD@\\NOAEQf\u0010j[C\u0010\u007fRTX_RL\u0007\u001cZBQ="));
                if (application != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                sb3.append(z2);
                sb3.append(s0.b("\r=||VKOJ^@IKGWIO>"));
                sb3.append(B);
                sb3.append(s0.b("\r=||VO@MKNMU\u0013"));
                if (bVar.i == null) {
                    z3 = false;
                }
                sb3.append(z3);
                a.a.h(strB3, sb3.toString(), new Throwable[0]);
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public synchronized void T(Application application) {
        if (!y && application != null) {
            try {
                e0 e0Var = new e0();
                this.j = e0Var;
                e0Var.C(application);
                y = true;
                b();
            } catch (Exception e2) {
                f0.b(e2);
                a(e2.getMessage(), gk.d.SYSTEM_INFO_FAILURE);
                hq0.a.p().k(Boolean.FALSE);
            }
        }
    }

    public synchronized Boolean U() {
        p0 p0Var;
        try {
            p0Var = this.i;
        } catch (Throwable th) {
            throw th;
        }
        return Boolean.valueOf(p0Var != null ? p0Var.b0().booleanValue() : false);
    }

    public void W(ViewGroup viewGroup) {
        try {
            List listA = x.a(viewGroup);
            for (int i = 0; i < listA.size(); i++) {
                View view = (View) listA.get(i);
                if (view instanceof EditText) {
                    this.b.m(view);
                }
            }
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    public void X(Activity activity, Window window) {
        Y(window);
    }

    public void Y(Window window) {
        try {
            b0 b0Var = this.f;
            if (b0Var != null) {
                b0Var.i(window);
            }
        } catch (Exception e2) {
            f0.b(e2);
        }
    }

    public void Z(String str) {
        this.m = str;
    }

    public synchronized void a(String str, gk.d dVar) {
        int i = com.cyberfend.cyfsecurity.c.p;
    }

    public void a0(int i) {
        this.o = i;
    }

    public synchronized void b() {
        int i = com.cyberfend.cyfsecurity.c.p;
    }

    public void b0(int i) {
        this.n = i;
    }

    public void c0(Activity activity) {
        try {
            if (this.b != null) {
                if (this.c == null) {
                    this.c = new h0();
                }
                ViewTreeObserver viewTreeObserver = activity.getWindow().getDecorView().getRootView().getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    f fVarD = this.c.d();
                    if (fVarD == null) {
                        a.a.h(s0.b("bD^BTl@DO["), s0.b("gr{zF\"MJY]MIK_\fBp\u0010@}l\\\t\u0013IRQGNTR\\\u0012SeY]Rpqk}ah`#"), new Throwable[0]);
                    } else {
                        viewTreeObserver.addOnGlobalFocusChangeListener(fVarD);
                        this.b.r(fVarD);
                    }
                }
            }
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("de{jEvHLD\tAI\u000eN^NbDGfg\u0010T\\YLK\u0017RTOOWOeL"), new Throwable[]{e2});
            f0.b(e2);
            hq0.a.p().k(Boolean.FALSE);
        }
    }

    public void d0(ViewGroup viewGroup, Context context) {
        try {
            for (View view : x.a(viewGroup)) {
                if (view instanceof EditText) {
                    if (!this.s) {
                        this.b = new n(context);
                        this.s = true;
                    }
                    a.a.c(s0.b("bD^BTl@DO["), s0.b("Mtk{PlDQ\nHLCGCK\u000be_\\(eT[GN\\@C\u001e") + view, new Throwable[0]);
                    this.b.p((EditText) view);
                }
            }
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("de{jEvHLD\tAI\u000eN^NbDGfg\u0010FVBM\u0018[WNH^\\Dr"), new Throwable[]{e2});
            f0.b(e2);
            hq0.a.p().k(Boolean.FALSE);
        }
    }

    public void e0(Window window) {
        try {
            if (this.f == null) {
                this.f = new b0();
            }
            this.f.g(window);
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("de{jEvHLD\tAI\u000eN^NbDGfg\u0010F\\OZP\u0017S\\RZUDr"), new Throwable[]{e2});
            f0.b(e2);
            hq0.a.p().k(Boolean.FALSE);
        }
    }

    void f0(int i) {
        this.p = i;
    }

    public synchronized void g0() {
        try {
            c0 c0Var = this.d;
            if (c0Var == null) {
                return;
            }
            c0Var.k();
            hq0.a.p().i(Boolean.TRUE);
        } catch (Exception e2) {
            a(e2.getMessage(), gk.d.MOTION_SENSOR_FAILURE);
            a.a.d(s0.b("bD^BTl@DO["), s0.b("de{jEvHLD\tAI\u000e^XJqDGfg\u0010_\\NPWY\u001eP]USFeL"), new Throwable[]{e2});
            f0.b(e2);
            hq0.a.p().i(Boolean.FALSE);
        }
    }

    public synchronized void h0() {
        try {
            FjH fjH = this.e;
            if (fjH == null) {
                return;
            }
            fjH.k();
            hq0.a.p().j(Boolean.TRUE);
        } catch (Exception e2) {
            a(e2.getMessage(), gk.d.ORIENTATION_SENSOR_FAILURE);
            hq0.a.p().j(Boolean.FALSE);
            a.a.d(s0.b("bD^BTl@DO["), s0.b("de{jEvHLD\tAI\u000e^XJqDGfg\u0010]AS\\VC_IUT\\\u0001m_Z@cfx"), new Throwable[]{e2});
            f0.b(e2);
        }
    }

    public synchronized void i0() {
        try {
            c0 c0Var = this.d;
            if (c0Var == null) {
            } else {
                c0Var.l();
            }
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("de{jEvHLD\tAI\u000e^XDs@Gfg\u0010_\\NPWY\u001eP]USFeL"), new Throwable[]{e2});
            f0.b(e2);
        }
    }

    public synchronized void j0() {
        try {
            FjH fjH = this.e;
            if (fjH == null) {
            } else {
                fjH.l();
            }
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("de{jEvHLD\tAI\u000e^XDs@Gfg\u0010]AS\\VC_IUT\\\u0001m_Z@cfx"), new Throwable[]{e2});
            f0.b(e2);
        }
    }

    public synchronized void l0() {
        try {
            c0 c0Var = this.d;
            if (c0Var != null && this.e != null) {
                if (c0Var.g() >= 16 || this.e.g() >= 16) {
                    this.t.execute(new e());
                    return;
                }
                return;
            }
            a.a.h(s0.b("bD^BTl@DO["), s0.b("lrlfZl\u000elX@MIZLXBl^\u000eea^ST_KK\u0017PRH\u001b[OiJ]@hjpll<.~gbRayaA5wryq}7kmxzgg0"), new Throwable[0]);
        } catch (Exception e2) {
            a.a.d(s0.b("bD^BTl@DO["), s0.b("Tm|nAgrFDZGUjLXJ@QM`e\u0010WK_ZMCQO\u001c^@SoL\u000e\u0001") + e2.getMessage(), new Throwable[0]);
            f0.b(e2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:194:0x089e A[Catch: all -> 0x009b, Exception -> 0x049b, OutOfMemoryError -> 0x049e, TryCatch #11 {all -> 0x009b, blocks: (B:3:0x0056, B:5:0x0093, B:13:0x00a9, B:15:0x00ad, B:16:0x00b8, B:18:0x00d8, B:20:0x00e0, B:23:0x00ea, B:26:0x010d, B:28:0x0111, B:30:0x0117, B:42:0x0143, B:44:0x0190, B:47:0x01a9, B:49:0x01c2, B:51:0x01d9, B:54:0x01e3, B:56:0x01ec, B:57:0x01f0, B:59:0x0204, B:60:0x0208, B:62:0x0210, B:64:0x0216, B:66:0x021e, B:68:0x0226, B:74:0x0241, B:76:0x0249, B:78:0x0251, B:84:0x026c, B:86:0x028a, B:88:0x029d, B:90:0x02b7, B:92:0x02cb, B:93:0x02dd, B:97:0x02f4, B:99:0x0333, B:101:0x0346, B:103:0x034a, B:105:0x0355, B:107:0x047a, B:110:0x0480, B:112:0x0486, B:118:0x04a3, B:120:0x04bd, B:122:0x04c7, B:124:0x04e3, B:127:0x04ee, B:129:0x04f6, B:132:0x0502, B:136:0x06b0, B:138:0x070f, B:140:0x0715, B:143:0x071f, B:145:0x0723, B:147:0x072b, B:149:0x0731, B:150:0x073a, B:152:0x0744, B:154:0x0776, B:156:0x077d, B:158:0x0795, B:163:0x07ac, B:165:0x07c3, B:167:0x07c9, B:168:0x07db, B:170:0x07eb, B:172:0x07ef, B:174:0x07f7, B:176:0x07fd, B:177:0x0806, B:182:0x0821, B:184:0x0825, B:185:0x082d, B:187:0x0831, B:189:0x083e, B:190:0x0847, B:192:0x0890, B:195:0x08a1, B:194:0x089e, B:188:0x0836, B:178:0x0809, B:179:0x0811, B:181:0x0817, B:151:0x073d, B:79:0x0256, B:81:0x025e, B:83:0x0267, B:69:0x022b, B:71:0x0233, B:73:0x023c, B:33:0x0122, B:35:0x0126, B:37:0x012e), top: B:225:0x0056 }] */
    String y() {
        b bVar;
        String str;
        String strV;
        String str2;
        a.b bVar2;
        boolean zX;
        boolean zY;
        String str3;
        a.b bVar3;
        String str4;
        try {
            try {
                try {
                    a.a.g(s0.b("bD^BTl@DO["), s0.b("chqcQkOD\nZMI]B^\u000bgQZi:\u0010") + Thread.currentThread(), new Throwable[0]);
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    if (u.a().equals(s0.b("Ex~n@nU|ZLZAA_AJmSK"))) {
                        u.d(q.a());
                    }
                    if (this.l == null) {
                        this.l = new Handler(Looper.getMainLooper());
                    }
                    String strB = s0.b("\f,");
                    String strB2 = s0.b("\f,");
                    String strB3 = s0.b("\f,");
                    String strB4 = s0.b("\f,");
                    String strB5 = s0.b("\f,");
                    int i = com.cyberfend.cyfsecurity.c.p;
                    if (c()) {
                        String strE = e();
                        i();
                        return strE;
                    }
                    e0 e0Var = this.j;
                    if (e0Var != null) {
                        String strW = e0Var.w();
                        String strT = this.j.t();
                        strV = this.j.v();
                        strB = strW;
                        str = strT;
                    } else {
                        str = strB2;
                        strV = C4Constants.LogDomain.DEFAULT;
                    }
                    a0 a0Var = this.h;
                    if (a0Var != null) {
                        try {
                            strB3 = a0Var.L() != null ? this.h.L() : C4Constants.LogDomain.DEFAULT;
                        } catch (Exception unused) {
                        }
                        try {
                            a0 a0Var2 = this.h;
                            str2 = "\f,,:";
                            try {
                                Boolean bool = Boolean.TRUE;
                                strB4 = a0Var2.K(bool) != null ? this.h.K(bool) : C4Constants.LogDomain.DEFAULT;
                            } catch (Exception unused2) {
                            }
                        } catch (Exception unused3) {
                            str2 = "\f,,:";
                        }
                    } else {
                        str2 = "\f,,:";
                    }
                    String str5 = strB3;
                    String str6 = strB4;
                    String str7 = strB + "," + h.g(strB) + "," + String.valueOf(new Random().nextInt()) + "," + String.valueOf(w0.a / 2);
                    a.b bVarF = this.e.f();
                    a.b bVarF2 = this.d.f();
                    if (bVarF == null) {
                        a.a.h(s0.b("bD^BTl@DO["), s0.b("noqj[v@WCFF\u0007K[IEwC\u000e|rYB__M\u0018^M\u001dRN^M,\u001eARmmm)mj~yu+Dp|cDtwx"), new Throwable[0]);
                        bVarF = w;
                    }
                    if (bVarF2 == 0) {
                        a.a.h(s0.b("bD^BTl@DO["), s0.b("lrlfZl\u0001F\\LFS]\rXYj@Bmt\u0010[@\u001aWM[R\u0011\u001cNAHnY\u0014Dis~p(aoa`iCr{"), new Throwable[0]);
                        bVar2 = w;
                    } else {
                        bVar2 = bVarF2;
                    }
                    String strE2 = this.e.e();
                    String strE3 = this.d.e();
                    Pair pair = new Pair(C4Constants.LogDomain.DEFAULT, 0L);
                    b0 b0Var = this.f;
                    Pair pairE = b0Var != null ? b0Var.e() : pair;
                    Pair pair2 = new Pair(C4Constants.LogDomain.DEFAULT, 0L);
                    n nVar = this.b;
                    if (nVar != null) {
                        pair2 = nVar.n();
                    }
                    String str8 = (String) pair2.first;
                    String str9 = (String) pairE.first;
                    String strB6 = s0.b("\f,");
                    h0 h0Var = this.c;
                    if (h0Var != null) {
                        strB6 = h0Var.c();
                    }
                    String str10 = strB6;
                    String str11 = str;
                    v vVar = this.g;
                    String strA = vVar != null ? vVar.a() : C4Constants.LogDomain.DEFAULT;
                    String strB7 = s0.b("ErGj[");
                    try {
                        if (this.e.i()) {
                            strB7 = s0.b("ErGz[p");
                        } else if (!this.e.h()) {
                            strB7 = s0.b("ErGk\\q");
                        }
                    } catch (Exception unused4) {
                        strB7 = s0.b("ErGz[p");
                    }
                    String str12 = strB7;
                    String strB8 = s0.b("EpGj[");
                    try {
                        if (this.d.i()) {
                            strB8 = s0.b("EpGz[p");
                        } else if (!this.d.h()) {
                            strB8 = s0.b("EpGk\\q");
                        }
                    } catch (Exception unused5) {
                        strB8 = s0.b("EpGz[p");
                    }
                    String str13 = strB8;
                    String strB9 = s0.b("UB}a");
                    String strB10 = s0.b("GB}a");
                    String str14 = strV;
                    String strB11 = s0.b("QB}a");
                    String str15 = strA;
                    e0 e0Var2 = this.j;
                    if (e0Var2 != null) {
                        zX = e0Var2.x();
                        zY = this.j.y();
                    } else {
                        zX = false;
                        zY = false;
                    }
                    String str16 = str12 + "," + str13 + "," + strB9;
                    if (zX) {
                        str16 = str16 + "," + strB10;
                    }
                    if (zY) {
                        str16 = str16 + "," + strB11;
                    }
                    long jUptimeMillis2 = (SystemClock.uptimeMillis() - jUptimeMillis) * 1000;
                    int i2 = Looper.myLooper() != Looper.getMainLooper() ? 1 : 0;
                    boolean zD = j.d();
                    long jLongValue = ((Long) pair2.second).longValue() + ((Long) pairE.second).longValue() + ((Long) bVarF.b).longValue() + ((Long) bVar2.b).longValue();
                    long jCurrentTimeMillis = System.currentTimeMillis() - w0.a;
                    n nVar2 = this.b;
                    long jO = nVar2 != null ? nVar2.o() : 0L;
                    b0 b0Var2 = this.f;
                    long jF = b0Var2 != null ? b0Var2.f() : 0L;
                    try {
                        String str17 = pair2.second + "," + pairE.second + "," + bVarF.b + "," + bVar2.b + "," + jLongValue + "," + jCurrentTimeMillis + "," + jO + "," + jF + "," + bVarF.c + "," + bVar2.c + "," + (w0.f * 1000) + "," + jUptimeMillis2 + "," + w0.g + "," + g((int) jLongValue, (int) (jO + jF + ((Long) bVarF.c).longValue() + ((Long) bVar2.c).longValue()), (int) jCurrentTimeMillis) + "," + w0.a + "," + K() + "," + H() + "," + N();
                        String str18 = str17 + s0.b("\r-");
                        String str19 = str17 + s0.b("\r,");
                        String str20 = i2 + "," + (zD ? 1 : 0);
                        Object obj = bVarF.a;
                        String str21 = (String) ((Pair) obj).first;
                        String str22 = (String) ((Pair) obj).second;
                        Object obj2 = bVar2.a;
                        String str23 = (String) ((Pair) obj2).first;
                        String str24 = (String) ((Pair) obj2).second;
                        ArrayList<Pair<String, String>> arrayList = new ArrayList<>();
                        arrayList.add(new Pair<>(C4Constants.LogDomain.DEFAULT, s0.b("\u00153*!\u0004")));
                        bVar = this;
                        try {
                            p0 p0Var = bVar.i;
                            if (p0Var != null && p0Var.T() != null) {
                                arrayList.add(new Pair<>(s0.b("\f$("), bVar.i.T()));
                            }
                            String strO = bVar.O();
                            arrayList.add(new Pair<>(s0.b("\f$)"), strO));
                            String strZ = bVar.z();
                            if (bVar.J() == null || bVar.J().W() == null) {
                                str3 = C4Constants.LogDomain.DEFAULT;
                            } else {
                                String strW2 = bVar.J().W();
                                if (!h.d(strW2).equals(k.j().k())) {
                                    bVar.b0(12);
                                }
                                str3 = strW2;
                            }
                            String strU = bVar.j.u() != null ? bVar.j.u() : strB5;
                            String str25 = str3;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            a.b bVar4 = bVar2;
                            a.b bVar5 = bVarF;
                            linkedHashMap.put(s0.b("\f*("), new Pair(s0.b("\f*("), C4Constants.LogDomain.DEFAULT));
                            linkedHashMap.put(s0.b("\f%("), new Pair(s0.b("\f%("), C4Constants.LogDomain.DEFAULT));
                            linkedHashMap.put(s0.b("\f,*>"), new Pair(s0.b("\f,*>"), C4Constants.LogDomain.DEFAULT));
                            linkedHashMap.put(s0.b("\f,(?"), new Pair(s0.b("\f,(?"), str7));
                            linkedHashMap.put(s0.b("\f,(>"), new Pair(s0.b("\f,(>"), str16));
                            linkedHashMap.put(s0.b("\f,(="), new Pair(s0.b("\f,(="), str10));
                            linkedHashMap.put(s0.b("\f,(<"), new Pair(s0.b("\f,(<"), str15));
                            linkedHashMap.put(s0.b("\f,(;"), new Pair(s0.b("\f,(;"), str14));
                            linkedHashMap.put(s0.b("\f,(7"), new Pair(s0.b("\f,(7"), str8));
                            linkedHashMap.put(s0.b("\f,)="), new Pair(s0.b("\f,)="), u.a()));
                            linkedHashMap.put(s0.b("\f,):"), new Pair(s0.b("\f,):"), str18));
                            linkedHashMap.put(s0.b("\f,)8"), new Pair(s0.b("\f,)8"), str9));
                            linkedHashMap.put(s0.b("\f,*?"), new Pair(s0.b("\f,*?"), u.b()));
                            linkedHashMap.put(s0.b("\f,,;"), new Pair(s0.b("\f,,;"), str22));
                            linkedHashMap.put(s0.b("\f,.?"), new Pair(s0.b("\f,.?"), strE2));
                            linkedHashMap.put(s0.b("\f,,="), new Pair(s0.b("\f,,="), str21));
                            linkedHashMap.put(s0.b(str2), new Pair(s0.b(str2), str24));
                            linkedHashMap.put(s0.b("\f,.>"), new Pair(s0.b("\f,.>"), strE3));
                            linkedHashMap.put(s0.b((String) r9), new Pair(s0.b("\f,,<"), str23));
                            linkedHashMap.put(s0.b("\f,-?"), new Pair(s0.b("\f,-?"), str20));
                            linkedHashMap.put(s0.b("\f,.<"), new Pair(s0.b("\f,.<"), str11));
                            linkedHashMap.put(s0.b("\f,.:"), new Pair(s0.b("\f,.:"), str5));
                            linkedHashMap.put(s0.b("\f,.9"), new Pair(s0.b("\f,.9"), str6));
                            String strB12 = s0.b("\f,/>");
                            String strB13 = s0.b("\f,/>");
                            String str26 = bVar.m;
                            if (str26 == null) {
                                str26 = C4Constants.LogDomain.DEFAULT;
                            }
                            linkedHashMap.put(strB12, new Pair(strB13, str26));
                            linkedHashMap.put(s0.b("\f/,?"), new Pair(s0.b("\f/,?"), "0"));
                            linkedHashMap.put(s0.b("\f,/="), new Pair(s0.b("\f,/="), l.q().r()));
                            linkedHashMap.put(s0.b("\f, ?"), new Pair(s0.b("\f, ?"), strU));
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(linkedHashMap);
                            linkedHashMap3.put(s0.b("\f,):"), new Pair(s0.b("\f,):"), str19));
                            p0 p0Var2 = bVar.i;
                            String[] strArrU = (p0Var2 == null || p0Var2.U() == null) ? null : bVar.i.U();
                            if (strArrU != null) {
                                for (String str27 : strArrU) {
                                    if (linkedHashMap2.containsKey(str27) && linkedHashMap2.get(str27) != null) {
                                        arrayList.add((Pair) linkedHashMap2.get(str27));
                                    }
                                }
                            } else {
                                arrayList.addAll(linkedHashMap2.values());
                            }
                            a.a.g(s0.b("bD^BTl@DO["), s0.b("qqyf[/cVCELtKC_DqtO|a\u001dfZW\\\u0002\u0017") + (SystemClock.uptimeMillis() - jUptimeMillis) + s0.b("Ln"), new Throwable[0]);
                            if (SensorDataBuilder.b) {
                                return s0.b("Ex~n@nU\u000eGFJNBH");
                            }
                            String strBuildN = SensorDataBuilder.a().buildN(arrayList);
                            if (((Long) bVar5.c).longValue() < 16) {
                                bVar3 = bVar4;
                                if (((Long) bVar3.c).longValue() < 16) {
                                    str4 = str25;
                                }
                                String str28 = strBuildN + "$" + l0.i().l() + "$" + m0.B().C() + "$" + str4 + "$" + strZ;
                                bVar.h();
                                if (((Long) bVar5.c).longValue() < 128 || ((Long) bVar3.c).longValue() >= 128) {
                                    bVar.d();
                                }
                                bVar.i();
                                return str28;
                            }
                            bVar3 = bVar4;
                            ArrayList<Pair<String, String>> arrayList2 = new ArrayList<>();
                            arrayList2.add(new Pair<>(C4Constants.LogDomain.DEFAULT, s0.b("\u00153*!\u0004")));
                            p0 p0Var3 = bVar.i;
                            if (p0Var3 != null && p0Var3.T() != null) {
                                arrayList2.add(new Pair<>(s0.b("\f$("), bVar.i.T()));
                            }
                            arrayList2.add(new Pair<>(s0.b("\f$)"), strO));
                            if (strArrU != null) {
                                for (String str29 : strArrU) {
                                    if (linkedHashMap3.containsKey(str29) && linkedHashMap3.get(str29) != null) {
                                        arrayList2.add((Pair) linkedHashMap3.get(str29));
                                    }
                                }
                            } else {
                                Iterator it = linkedHashMap3.values().iterator();
                                while (it.hasNext()) {
                                    arrayList2.add((Pair) it.next());
                                }
                            }
                            String strBuildN2 = SensorDataBuilder.b ? null : SensorDataBuilder.a().buildN(arrayList2);
                            p0 p0Var4 = bVar.i;
                            str4 = str25;
                            k.j().s(strBuildN2, str4, p0Var4 != null ? p0Var4.Z() : k.j().h(), strO);
                            String str210 = strBuildN + "$" + l0.i().l() + "$" + m0.B().C() + "$" + str4 + "$" + strZ;
                            bVar.h();
                            if (((Long) bVar5.c).longValue() < 128) {
                                bVar.d();
                            } else {
                                bVar.d();
                            }
                            bVar.i();
                            return str210;
                        } catch (Exception e2) {
                            e = e2;
                            a.a.d(s0.b("bD^BTl@DO["), s0.b("de{jEvHLD\tAI\u000eOYBoT}mnC]A~XLV"), new Throwable[]{e});
                            f0.b(e);
                            try {
                                String strE4 = bVar.e();
                                bVar.i();
                                return strE4;
                            } catch (Exception e3) {
                                a.a.d(s0.b("bD^BTl@DO["), s0.b("g|qcPf\u0001WE\tOBZ\rOJ`XKl CW]IVJ\u0017Z\\HZ"), new Throwable[]{e3});
                                return s0.b("Ex~n@nU\u000eGFJNBH");
                            }
                        } catch (OutOfMemoryError e4) {
                            e = e4;
                            a.a.d(s0.b("bD^BTl@DO["), s0.b("nhl@SODNE[Qb\\_CY#Y@(bE[_^j]YMRN\u007fSUa"), new Throwable[]{e});
                            try {
                                if (bVar.c()) {
                                    String strE5 = bVar.e();
                                    bVar.i();
                                    return strE5;
                                }
                            } catch (Exception e5) {
                                a.a.d(s0.b("bD^BTl@DO["), s0.b("g|qcPf\u0001WE\tOBZ\rOJ`XKl CW]IVJ\u0017Z\\HZ\u0012@fJQS$LED"), new Throwable[]{e5});
                            }
                            return s0.b("Ex~n@nU\u000eGFJNBH");
                        }
                    } catch (Exception e6) {
                        e = e6;
                        bVar = this;
                    } catch (OutOfMemoryError e7) {
                        e = e7;
                        bVar = this;
                    }
                } catch (Exception e8) {
                    e = e8;
                    bVar = this;
                }
            } catch (Throwable th) {
                a.a.d(s0.b("bD^BTl@DO["), s0.b("ts}wEgBWOM\bB\\_CY#Y@(bE[_^j]YMRN\u007fSUa"), new Throwable[]{th});
                return s0.b("Ex~n@nU\u000eGFJNBH");
            }
        } catch (OutOfMemoryError e9) {
            e = e9;
            bVar = this;
        }
    }
}
