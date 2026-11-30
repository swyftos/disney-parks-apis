package kq0;

import IRD.LDf;
import MjC.RVq;
import OYP.MpB;
import OcD.Rcw.InF.PbY;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.util.Patterns;
import com.disney.wdpro.opp.dine.common.DinePlanGuestStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.OppOrderState;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Instrumented
public class a {
    static String A = null;
    static PbY B = null;
    static String C = null;

    /* JADX INFO: Incorrect field signature: Llong; */
    static String D = null;
    static String E = null;
    static String F = null;
    static String G = null;
    static String H = null;
    static String I = null;
    static String J = null;
    static String K = null;
    static String L = null;
    static MQG M = null;
    static MpB N = null;
    static String O = null;
    static String P = null;
    static String Q = null;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String R = null;
    static String S = null;
    static String T = null;
    static String U = null;
    static String V = null;
    static String W = null;
    static String X = null;
    static String Y = null;
    static String Z = null;
    static LjL a0 = null;
    static LDf b0 = null;
    static String c0 = null;
    static String d0 = null;
    static String e0 = null;
    static String f0 = null;
    static String g0 = null;
    static String h0 = null;
    static String i0 = null;
    static String j0 = null;

    /* JADX INFO: Incorrect field signature: Lshort; */
    static String k0 = null;
    public static int l = 1942;
    static String l0;
    private static a m;
    static String m0;
    static String n;
    static String n0;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String o;
    static String o0;
    static String p;
    static String p0;
    static String q;
    static String q0;
    static String r;
    static String r0;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String s;
    static PxR t;
    static String u;
    static String v;
    static RVq w;
    static String x;
    static String y;
    static String z;
    private boolean a;
    private boolean b;

    /* JADX INFO: Incorrect field signature: LHiB; */
    private boolean c;

    /* JADX INFO: Incorrect field signature: LTQd/OMq; */
    private boolean d;
    private boolean e;
    private boolean f;
    private a g;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private c h;
    private b i;
    private final List j;
    private WeakReference k;

    static {
        b(false);
    }

    private a(Application application) {
        a aVar = a.NONE;
        this.g = aVar;
        c cVar = c.CONSOLE;
        this.h = cVar;
        this.j = new ArrayList();
        if (application != null) {
            try {
                t(application);
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
        if (a()) {
            this.g = a.DEFAULT;
        } else {
            this.g = aVar;
        }
        this.h = cVar;
        this.f = true;
    }

    private boolean a() {
        try {
            WeakReference weakReference = this.k;
            return (weakReference == null || weakReference.get() == null || (((Context) this.k.get()).getApplicationInfo().flags & 2) == 0) ? false : true;
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void b(boolean z2) {
        if (z2) {
            b(false);
        }
        n = s0.b("hsq{\\cMJPH\\NAC\fhkUMc vSZV\\\\");
        o = s0.b("\u000f=HcPcRF\nJ@BMF\fBmDKorYFJ\u001aZPR]V\u001cVWRs_SDw#cg(sfh,hM\u007fc`Jp:");
        p = s0.b("c\\H/fFj\u0003cg|bi\u007fe\u007fZ\u0010m@Esy");
        q = s0.b("tsymYg\u0001WE\tZBOI\fMq_C(tXW\u0013^\\N^]X\u001cT@HeP@@pjeg(tkc\u007fdP?");
        r = s0.b("lrlfZl\u0001OCZ\\B@H^\u000bbTJatY]]\u001a_Y^RXX");
        s = s0.b("hsq{\\cMJPH\\NAC\fDm\u0010O(bQQX]KWBPY\u001cOZSe_P");
        t = s0.b("dk}aA\"MJY]MIK_\fJgTG|i_\\\u0013\\XQ[[Y");
        u = s0.b("\u0001tv{PeSJ^P\bDFHO@+C\u0007(fQ[__]\u0018\u001a\u001e");
        v = s0.b("exnfVg\u0001LX@MIZLXBl^\u000e~a\\[W[M]S");
        w = s0.b("tsymYg\u0001WE\tZBID__fB\u000e|hU\u0012VL\\VC\u001eQUHFDn[FR*");
        x = s0.b("or8aPvVLXB\bC[_EEd\u0010GfiD[RVPBVJTSU");
        y = s0.b("uu}/`Pm\u0003LFZJOY\fBp\u0010Gfc_@A_ZL\u0019\u001epSIW\u0001d[@@moy3(ozy|x\u0018>?{Cv|wuzk9\u007fv}vrk0{~o\rJLZFFo\u0000L\\v\u0014v]idT]^\u0013pEoMX_A\u000btlz\rgkn} yG~nkWwc}\f|r`thz\rxjk1byPdCJE\bClL");
        z = s0.b("hsq{\\cMJPH\\NAC\fffDFgd\u0010q[_ZS\u0017x\\UWWE");
        A = s0.b("tssaZuO\u0003O[ZH\\");
        B = s0.b("uu}/vRs\u0003IFFAGJYYbDGgn\u0010scs\u0019^RJ^T\u001b\\Nt\u001eWNisfl|bj#,FC{\u007f}\u0006qqg\u007fzl~qs<}fl}lxmLEAG[I*@LU&Wm[(u]FV");
        C = s0.b("rxv|Zp\u0001GK]I\u0007XL@BgQZao^\u0012@OZ[R[YY_");
        D = s0.b("rxv|Zp\u0001GK]I\u0007XL@BgQZao^\u0012U[PTRZ");
        E = s0.b("gtvnY\"hM^LOUGYU\u000b@XKkk\u0010tRSU]S");
        F = s0.b("b^Y/ScHOOM");
        G = s0.b("brvi\\eTQK]AH@\rm{J\u0010hmtSZ\u0013tVL\u0017}RQK^Dt[P");
        H = s0.b("l|qa\u0015VIQOHL\u0007mEIHh\u0010hii\\WW");
        I = s0.b("uu}/vRs\u0003IFFAGJYYbDGgn\u0010scs\u0019^RJ^T\u001bT@iRQE*#Zemf}h,nLbe}C5`{\u007f9{xloyxg\"|ybg\u0002q\u007fb\u000fYy\r]^iOkKmf\t\u0014RJhRrNTOP\n'epHlv-jjdLi\u007feJx7~T|p`tqqAusoe6fP{\u0005MIQ\u0010\u007fHCf\u0004\f`fLl!WRBThZr\u0002\u001ahOIH\\ \u001e\u000bwcfxC}J\u007f%ofIrKH:pyx\u000fyCmum{0x`q\fQVD@UdQ&@\u007fAZiku\u001cFP^\u0019`o[I/RnI\\WScsm8HrXx\\j=L~[\tmPv~C\u007f@1R~t");
        J = s0.b("hsnnYkE\u0003\u007f{d\u0007mEIHh\u0010hii\\WW");
        K = s0.b("b^Y/\\q\u0001ME]\bB@LNGfT\u000ean\u0010F[_\u0019QYJX[ISUiQZ\u0001gkojct -Em\u0002h\u007fz\u0006bu}n9lx>trx\u007fwz}1vJA\rmlq*]AIgJg\u000fkc^X\u001dJh^s\u0019PYANhl1PvjD`{uNxjxLyy[Iwp\u007fnIvTqYX]SeP`IFB\r\u0019(S^-YIY)Ky!ptw\u0015gYs\u0018SnOX_]{EMlh%sOwJg%.@GmO\u0001pvbtI{Q#<sjiic;\u000e\nP@E[i]hC#OEme`X\u001bWZ[+nYNiMe\u0010X@Q/szt@uEr\u0007\u007fbBzNGm\u000fd|N9GsBi0Isjy~fjMs+HUfc\\U#L_\u007f xykonne(wgi");
        L = s0.b("uu}/VmOECN]UOYEDm\u0010oXI\u0010TVNZP\u0017X\\UWWE.\u001edMabyl(b`~yyG1dgC5w|hk}tj=~z`g>MCN\u0002M^\u000e_Be[DHc]9\u000fgvZQOIiDe\u0015\u001dQTLhz1Ffphm{yFd+jPxtlH}}uqwkY9wze6e^v\u0005TIW[&\u0007|bXI\rm[}`Z[E\u000f!^uLJs\u0001\u0012\u0017[\u007fRLgifc\tsBmfod\u0006|EL;}waIaG4}kn0mb`GCMF\u000bC\u007f]\u007fUnZ\u0003\u007flj\u001eQ[VE+iVNe\\r\\MU\flf||Pv\u0001pZ\u007f=Y|JB\u007fKt5VrH");
        M = s0.b("uu}/VmOECN]UOYEDm\u0010oXI\u0010TVNZP\u0017PRH\u001bQNmNXDpfn'(Jogcy\u0002uu{Cv`zuw8qks\u007fozmpy}kV]\rCNI*CBX&Nm]c");
        N = s0.b("\r=");
        O = s0.b("b^Y/\\q\u0001ME]\bB@LNGfT\u0000(M_@V\u001a]]C_TPH\b\u0001hJ@Qw9%&|bmehdAb>nMtyrs7{xs2rzgkh}<cRT\u0000Z]QlKDO+Ip@|gQ@\u0010Md\\/]R_F\tnfeGdvlzj=Gk\u007feSs:yQb>`o\u007fyFpy6or`");
        P = s0.b("exnfVg\u0001nE]AH@\roCfSE(FQ[__]");
        Q = s0.b("rxv|Zp\u0001gK]I\u0007m_IJwYAf sZVYR\u0018q_TP^V");
        R = s0.b("bMJ/vmOECN]UOYEDm\u0010oXI\u0010tVNZP\u0017x\\UWWE");
        S = s0.b("hsnnYkE\u0003\u007f{d\u0007JX^BmW\u000eanYFZ[UQM_IUT\\");
        T = s0.b("brvi\\eTQK]AH@\rm{J\u0010hmtSZ\u0013|XQ[[Y");
        U = s0.b("tsymYg\u0001WE\tOB@H^JwU\u000e|hU\u0012@_WKXL\u001dXZF@.");
        V = s0.b("bMJ/vmOECN]UOYEDm\u0010oXI\u0010TRSU]S");
        W = s0.b("brvi\\eTQK]AH@\rm{J\u0010XilYVRN\\\\");
        X = s0.b("bMJ/vmOECN]UOYEDm\u0010oXI\u0010tVNZP\u0017pRH\u001bqNmNXDpfn");
        Y = s0.b("brvi\\eTQK]AH@\rm{J\u0010Hii\\WW");
        Z = s0.b("hsq{\\cMJPH\\NAC\fFfDFgd\u0010TRSU]S");
        a0 = s0.b("kN8iPvBK\nZ]DMHIOfT");
        b0 = s0.b("bMJ/\u007fQ\u0001EO]KO\u000e^YH`UKleT");
        c0 = s0.b("dk}aA\"MJY]MIK_\fJgTKl CGPY\\KDXHPWK");
        d0 = s0.b("qq}nFg\u0001JD@\\NOAEQf\u0010Z`e\u0010awq\u0019QY\u001eIT^\u0012LaWZ\u0001pkxlic ");
        e0 = s0.b("\u001b=");
        f0 = s0.b("dk}aA\"mJY]MIK_\fyfWG{tBSGSVV\u0017x\\UWWE");
        g0 = s0.b("exnfVg\u0001lX@MIZLXBl^\u000eKhUQX\u001a\u007fY^RXX");
        h0 = s0.b("bMJ/vmOECN]UOYEDm\u0010}ag^S_\u001a_]C]U\u001c]SHl[P");
        i0 = s0.b("hsq{\\cMJPH\\NAC\fFfDFgd\u0010DRVP\\VJXX");
        j0 = s0.b("or8F[vDQDL\\\u0007mBBEfSZao^");
        k0 = s0.b("tsymYg\u0001WE\tZBOI\fMq_C(tXW\u0013^\\N^]X\u001cV]UiQZ\u0001wfdzgu ");
        l0 = s0.b("hsljRpHWS\tKOKNG\u0003p\u0019\u000enaY^V^\u0017\u0018gRX]HW\u0001cVQBo#cg|bi\u007fe\u007f[1sgCv\u007f3w|kd\u007fzyh3kp8ejG\u0004NAACeAH\u0002");
        m0 = s0.b("exnfVg\u0001LX@MIZLXBl^\u000e~a\\[W[MQXP\u001dZZ[MeZ");
        n0 = s0.b("exnfVg\u0001NE]AH@\r@BpDKfeB\u0012R^]]S\u001eNIXQDsMRThos");
        o0 = s0.b("bMJ/vmOECN]UOYEDm\u0010oXI\u0010DRVP\\VJXX");
        p0 = s0.b("vx8nGg\u0001QODGQGCK\u000bwXG{ VWRNLJR\u001eNST\\\u000f nXDepo)}tk-eeKeynJ|nvI]S?_mlwza\u007flxmL\b\r}[BcCJ\u0005&Tg[`mV\u0014TPsCeXY\u0012");
        q0 = s0.b("or8F[vDQDL\\\u0007MBBEfSZao^\u0012W_M]TJXX\u0015");
        r0 = s0.b("brvi\\eTQK]AH@\r\u007fBd^Od VWGYQ\u0018Q_TP^V");
    }

    private boolean c(String str) {
        if (str == null) {
            return false;
        }
        try {
            if (str.trim().isEmpty()) {
                return false;
            }
            new URL(str);
            return Patterns.WEB_URL.matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }

    private String d(b bVar) {
        switch (n0.a[bVar.ordinal()]) {
            case 1:
                return s;
            case 2:
                return S;
            case 3:
                return Z;
            case 4:
                return x;
            case DinePlanGuestStatus.MULTIPLE_RESERVATIONS /* 5 */:
                return i0;
            case OppOrderState.CANCELLED /* 6 */:
                return Y;
            case OppOrderState.REFUNDED /* 7 */:
                return W;
            case 8:
                return V;
            case OppOrderState.REFUND_FAILED /* 9 */:
                return o0;
            case OppOrderState.SETTLEMENT_FAILED /* 10 */:
                return c0;
            case OppOrderState.NOT_COLLECTED /* 11 */:
                return n0;
            case 12:
                return v;
            case 13:
                return C;
            case 14:
                return t;
            case 15:
                return r;
            case 16:
                return F;
            case 17:
                return m0;
            case 18:
                return D;
            case 19:
                return r0;
            case 20:
                return a0;
            case 21:
                return h0;
            case 22:
                return b0;
            default:
                return A;
        }
    }

    private boolean e() {
        try {
            return t.f();
        } catch (Exception unused) {
            return false;
        }
    }

    public static synchronized a p() {
        try {
            if (m == null) {
                m = new a(null);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m;
    }

    public static synchronized a q(Application application) {
        try {
            if (m == null) {
                m = new a(application);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m;
    }

    private void r() {
        this.b = false;
        this.c = false;
        if (l > 1941) {
            this.d = false;
            this.e = false;
            this.f = true;
            return;
        }
        while (true) {
            int i = l;
            int i2 = i + 13;
            if (i2 != 41) {
                if (i2 != 150) {
                    if (i2 != 307) {
                        if (i2 != 493) {
                        }
                    }
                    while (true) {
                        l = (l ^ 3145) % 77;
                    }
                } else {
                    l = (i >> 125) * 63;
                }
                l = ((l % 93) % 40) + i;
            }
            l = ((l + i) >> 41) ^ 5288;
            while (true) {
                l = (l ^ 3145) % 77;
            }
        }
    }

    private void s(String str, String str2) {
        try {
            if (this.h == c.NONE) {
                return;
            }
            if (str2.equals(l0)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = this.j.iterator();
                while (it.hasNext()) {
                    arrayList.add(d((b) it.next()));
                }
                str2 = this.j.size() + u + String.join((CharSequence) N, (Iterable<? extends CharSequence>) arrayList) + o;
            }
            if (this.h == c.CONSOLE) {
                LogInstrumentation.e(p, str + e0 + str2);
            }
            if (this.h != c.EXCEPTION) {
                return;
            }
            throw new RuntimeException(str + ":" + str2);
        } catch (Exception unused) {
        }
    }

    private boolean u() {
        try {
            return !this.j.isEmpty();
        } catch (Exception unused) {
            return false;
        }
    }

    public void f(Boolean bool) {
        try {
            if (this.g == a.NONE) {
                return;
            }
            if (bool.booleanValue()) {
                this.j.remove(b.CPR_JS_FETCH_FAILED);
                if (!u()) {
                    this.i = b.CPR_JS_FETCH_SUCCESS;
                }
                this.f = true;
                return;
            }
            b bVar = b.CPR_JS_FETCH_FAILED;
            this.i = bVar;
            if (!this.j.contains(bVar)) {
                this.j.add(bVar);
            }
            s(R, I);
        } catch (Exception unused) {
        }
    }

    public void g(boolean z2) {
        try {
            if (this.g == a.NONE) {
                return;
            }
            if (z2) {
                this.j.remove(b.CONFIG_FAILED);
                this.j.remove(b.INITIALIZATION_NO_NETWORK);
                if (u()) {
                    return;
                }
                this.i = b.CONFIG_VALIDATED;
                return;
            }
            b bVar = b.CONFIG_FAILED;
            this.i = bVar;
            if (!this.j.contains(bVar)) {
                this.j.add(bVar);
            }
            s(T, L);
        } catch (Exception unused) {
        }
    }

    public void h(boolean z2) {
        try {
            if (this.g == a.NONE) {
                return;
            }
            if (z2) {
                this.j.remove(b.CPR_CONFIG_FAILED);
                this.j.remove(b.INITIALIZATION_NO_NETWORK);
                if (u()) {
                    return;
                }
                this.i = b.CPR_CONFIG_VALIDATED;
                return;
            }
            b bVar = b.CPR_CONFIG_FAILED;
            this.i = bVar;
            if (!this.j.contains(bVar)) {
                this.j.add(bVar);
            }
            s(R, I);
        } catch (Exception unused) {
        }
    }

    public void i(Boolean bool) {
        try {
            if (this.g != a.NONE && !this.c) {
                this.c = true;
                if (!bool.booleanValue()) {
                    b bVar = b.DEVICE_MOTION_FAILED;
                    this.i = bVar;
                    this.j.add(bVar);
                    s(P, k0);
                }
                if (u()) {
                    return;
                }
                this.i = b.DEVICE_MOTION_VALIDATED;
            }
        } catch (Exception unused) {
        }
    }

    public void j(Boolean bool) {
        try {
            if (this.g != a.NONE && !this.d) {
                this.d = true;
                if (!bool.booleanValue()) {
                    b bVar = b.DEVICE_ORIENTATION_FAILED;
                    this.i = bVar;
                    this.j.add(bVar);
                    s(g0, q);
                }
                if (u()) {
                    return;
                }
                this.i = b.DEVICE_ORIENTATION_VALIDATED;
            }
        } catch (Exception unused) {
        }
    }

    public void k(Boolean bool) {
        try {
            if (this.g != a.NONE && !this.b) {
                this.b = true;
                if (!bool.booleanValue()) {
                    b bVar = b.EVENT_LISTENER_FAILED;
                    this.i = bVar;
                    this.j.add(bVar);
                    s(f0, w);
                }
                if (u()) {
                    return;
                }
                this.i = b.EVENT_LISTENER_VALIDATED;
            }
        } catch (Exception unused) {
        }
    }

    public void l() {
        a aVar;
        try {
            a aVar2 = this.g;
            if (aVar2 == a.NONE) {
                return;
            }
            a aVar3 = a.POW_WITH_CCA;
            if ((aVar2 == aVar3 || aVar2 == a.CCA) && !this.a) {
                List list = this.j;
                b bVar = b.CCA_FAILED;
                if (!list.contains(bVar)) {
                    this.j.add(bVar);
                }
                s(n, O);
            }
            if (this.a && (aVar = this.g) != aVar3 && aVar != a.CCA) {
                List list2 = this.j;
                b bVar2 = b.CCA_FAILED;
                if (!list2.contains(bVar2)) {
                    this.j.add(bVar2);
                }
                s(n, K);
            }
            if (!this.e) {
                List list3 = this.j;
                b bVar3 = b.JS_FETCH_FAILED;
                if (!list3.contains(bVar3)) {
                    this.j.add(bVar3);
                    s(G, M);
                }
            }
            if (!this.f) {
                List list4 = this.j;
                b bVar4 = b.CPR_JS_FETCH_FAILED;
                if (!list4.contains(bVar4)) {
                    this.j.add(bVar4);
                    s(X, B);
                }
            }
            if (u()) {
                s(E, l0);
            }
        } catch (Exception unused) {
        }
    }

    public void m(Boolean bool) {
        try {
            if (this.g == a.NONE) {
                return;
            }
            if (!bool.booleanValue()) {
                b bVar = b.SENSOR_DATA_FAILED;
                this.i = bVar;
                if (!this.j.contains(bVar)) {
                    this.j.add(bVar);
                }
                s(Q, U);
            }
            this.j.remove(b.SENSOR_DATA_FAILED);
            if (u()) {
                return;
            }
            this.i = b.SENSOR_DATA_VALIDATED;
        } catch (Exception unused) {
        }
    }

    public void n(String str, boolean z2) {
        String str2;
        String str3;
        try {
            if (this.g == a.NONE) {
                return;
            }
            r();
            this.j.clear();
            this.a = false;
            if (Looper.myLooper() != Looper.getMainLooper()) {
                b bVar = b.INITIALIZATION_BACKGROUND_THREAD;
                this.i = bVar;
                this.j.add(bVar);
                str2 = H;
                str3 = d0;
            } else if (!c(str)) {
                b bVar2 = b.INITIALIZATION_INVALID_URL;
                this.i = bVar2;
                this.j.add(bVar2);
                str2 = J;
                str3 = y;
            } else if (z2) {
                b bVar3 = b.INITIALIZATION_FAILED;
                this.i = bVar3;
                this.j.add(bVar3);
                str2 = z;
                str3 = p0;
            } else {
                if (e()) {
                    this.i = b.INITIALIZATION_VALIDATED;
                    return;
                }
                b bVar4 = b.INITIALIZATION_NO_NETWORK;
                this.i = bVar4;
                this.j.add(bVar4);
                str2 = j0;
                str3 = q0;
            }
            s(str2, str3);
        } catch (Exception unused) {
        }
    }

    public void o(Boolean bool) {
        try {
            if (this.g == a.NONE) {
                return;
            }
            if (bool.booleanValue()) {
                this.j.remove(b.JS_FETCH_FAILED);
                if (!u()) {
                    this.i = b.JS_FETCH_SUCCESS;
                }
                this.e = true;
                return;
            }
            b bVar = b.JS_FETCH_FAILED;
            this.i = bVar;
            if (!this.j.contains(bVar)) {
                this.j.add(bVar);
            }
            s(T, L);
        } catch (Exception unused) {
        }
    }

    public void t(Application application) {
        try {
            this.k = new WeakReference(application);
        } catch (Exception unused) {
        }
    }
}
