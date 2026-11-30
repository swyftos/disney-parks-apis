package kq0;

import IMm.LKI.SzN;
import android.app.Application;
import android.os.SystemClock;
import com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.OrionGeniePlusV2PurchaseFlowActivity;
import com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.URLConnectionInstrumentation;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Instrumented
public class l0 {
    private static final Locale A = Locale.US;
    private static final l0 B = new l0();
    public static int y = 7879;
    public static int z = 1272;
    private String a;
    private String e;
    private long f;
    private long g;
    private long h;
    private long i;

    /* JADX INFO: Incorrect field signature: Llong; */
    private long j;
    private String k;
    private Lij l;
    private long m;
    private SzN n;
    private int o;
    private int p;

    /* JADX INFO: Incorrect field signature: Lint; */
    private long q;

    /* JADX INFO: Incorrect field signature: LMOF/THg/QvO/MLv; */
    private int d = -1;
    private ArrayList r = new ArrayList();
    private ArrayList s = new ArrayList();
    private Hmk t = new ArrayList();

    /* JADX INFO: Incorrect field signature: Lshort; */
    private String u = "";
    private String v = "";
    private int w = 0;
    private String x = "";

    /* JADX INFO: Incorrect field signature: Ldouble; */
    private int b = 0;
    private int c = 0;

    class a extends TimerTask {
        final /* synthetic */ int a;

        /* JADX INFO: renamed from: kq0.l0$a$a, reason: collision with other inner class name */
        class RunnableC0011a implements Runnable {
            RunnableC0011a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                l0.this.c(aVar.a);
            }
        }

        a(int i) {
            this.a = i;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            new Thread(new RunnableC0011a()).start();
        }
    }

    class b extends TimerTask {
        final /* synthetic */ int a;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() throws Throwable {
                b bVar = b.this;
                l0.this.b(bVar.a);
            }
        }

        b(int i) {
            this.a = i;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            new Thread(new a()).start();
        }
    }

    l0() {
    }

    private void a(long j, int i) {
        if (j > 0) {
            try {
                new Timer().schedule(new a(i), j);
            } catch (IllegalArgumentException e) {
                a.a.d(s0.b("qrO"), s0.b("de{jEvHLD\u0013") + e, new Throwable[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Infinite loop detected, blocks: 23, insns: 0 */
    /* JADX WARN: Code duplicated, block: B:89:0x01a1  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00fc, code lost:
    
        if ((kq0.l0.y ^ 7879) != 0) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x012c, code lost:
    
        if (kq0.l0.y <= 7878) goto L112;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x012e, code lost:
    
        r2 = kq0.l0.y;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0133, code lost:
    
        if ((r2 + com.disney.wdpro.opp.dine.data.services.order.OppErrorCodes.INVALID_PARAMETERS) == 3) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0136, code lost:
    
        kq0.l0.y = (kq0.l0.y + r2) % 25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void b(int i) throws Throwable {
        HttpURLConnection httpURLConnection;
        boolean zBooleanValue;
        int i2;
        int i3;
        int i4;
        synchronized (this) {
            try {
                int i5 = this.b;
                if (i5 != 0) {
                    if (i5 == 2) {
                        r();
                    }
                    return;
                }
                this.b = 1;
                String strB = s0.b("qrO");
                String strB2 = s0.b("fxl{\\lF\u0003zF\u007f\u0007~L^JnUZmrC\u0012UHVU\u0017\u007fV]VSH.\u0010\u001a\u0003");
                a.a.g(strB, strB2, new Throwable[0]);
                ?? r1 = 0;
                jSONObject = null;
                JSONObject jSONObject = null;
                try {
                    try {
                        httpURLConnection = (HttpURLConnection) URLConnectionInstrumentation.openConnection(new URL(f()).openConnection());
                        try {
                            httpURLConnection.setReadTimeout(OrionGeniePlusV2PurchaseFlowActivity.FLOW_CANCELED_REQUEST_CODE);
                            httpURLConnection.setConnectTimeout(15000);
                            httpURLConnection.setRequestMethod(s0.b("fXL"));
                            httpURLConnection.setUseCaches(false);
                            httpURLConnection.setRequestProperty(s0.b("tn}}\u0018CFFD]"), c.m());
                            if (httpURLConnection.getResponseCode() != 200) {
                                zBooleanValue = false;
                            } else {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                StringBuffer stringBuffer = new StringBuffer();
                                while (true) {
                                    String line = bufferedReader.readLine();
                                    if (line == null) {
                                        break;
                                    } else {
                                        stringBuffer.append(line);
                                    }
                                }
                                bufferedReader.close();
                                jSONObject = new JSONObject(stringBuffer.toString());
                                zBooleanValue = true;
                            }
                            httpURLConnection.disconnect();
                            if (z <= 1271) {
                                while (true) {
                                    int i6 = z;
                                    int i7 = i6 + OppErrorCodes.INVALID_PARAMETERS;
                                    if (i7 == 35) {
                                        i4 = ((i6 ^ 2412) % 61) * 96;
                                        break;
                                    } else if (i7 == 130) {
                                        i4 = ((i6 ^ 2590) >> 7) * 76;
                                        break;
                                    }
                                }
                                z = i4;
                            }
                        } catch (JSONException e) {
                            e = e;
                            a.a.d(s0.b("qrO"), s0.b("kNWApzBFZ]AH@\u0017") + e.toString(), new Throwable[0]);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            zBooleanValue = false;
                        } catch (Exception e2) {
                            e = e2;
                            a.a.d(s0.b("qrO"), s0.b("de{jEvHLD\u0013") + e.toString(), new Throwable[0]);
                            e.printStackTrace();
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            zBooleanValue = false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        r1 = strB2;
                        if (r1 != 0) {
                            r1.disconnect();
                        }
                        throw th;
                    }
                } catch (JSONException e3) {
                    e = e3;
                    httpURLConnection = null;
                } catch (Exception e4) {
                    e = e4;
                    httpURLConnection = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r1 != 0) {
                        r1.disconnect();
                    }
                    throw th;
                }
                if (jSONObject != null) {
                    try {
                        zBooleanValue = p(jSONObject, i).booleanValue();
                    } catch (Exception e5) {
                        f0.b(e5);
                        return;
                    }
                }
                if (!zBooleanValue) {
                    q(s0.b("fxl/ecSBGZ\bB\\_CY"));
                    if (i != 1 && (i3 = this.c) < 10) {
                        this.c = i3 + 1;
                        j(5000L, i);
                    }
                    v(0);
                    return;
                }
                if ((z ^ 1272) == 0) {
                    return;
                }
                while (true) {
                    i2 = z;
                    int i8 = i2 + 182;
                    if (i8 != 1) {
                        if (i8 == 108) {
                            z = ((z % 30) % 62) + i2;
                            break;
                        } else if (i8 == 162) {
                            while (true) {
                                z = ((z % 67) ^ 3132) % 90;
                            }
                        }
                    } else {
                        break;
                    }
                }
                while (true) {
                    z = z + i2 + i2;
                    z = ((z % 30) % 62) + i2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        String str;
        String str2;
        long j;
        String str3 = "Bru\u007f@vDsXFGAaK{Dq[\u0014(";
        if (this.b == 2) {
            x();
            return;
        }
        String str4 = "qrO";
        a.a.g(s0.b("qrO"), s0.b("Bru\u007f@vDsXFGAaK{Dq[\u0002(CXS_V\\VP[\u001d\u007fTGOt\u0004\u0014") + this.o, new Throwable[0]);
        this.x = s0.b("rrty\\lF\u0003gj\u0012\u0007") + this.o;
        try {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j2 = this.g + ((long) this.o);
            Random random = new Random();
            DecimalFormat decimalFormat = (DecimalFormat) NumberFormat.getNumberInstance(A);
            decimalFormat.applyPattern(s0.b("\u00023;,\u0016!\u0002\u0000\t\n\u000b\u0004\r\u000e"));
            boolean z2 = false;
            long jUptimeMillis2 = 0;
            while (!z2) {
                String str5 = decimalFormat.format(random.nextDouble());
                String str6 = ((String) this.n) + j2 + str5;
                MessageDigest messageDigest = MessageDigest.getInstance(s0.b("rUY\"\u00077\u0017"));
                messageDigest.update(str6.getBytes());
                if (u(messageDigest.digest(), j2) != 0) {
                    str = str3;
                    str2 = str4;
                    j = jUptimeMillis;
                    int i2 = this.p + 1;
                    this.p = i2;
                    if (i2 % OppErrorCodes.MOO_FIELD_VALIDATION_ERRORS == 0) {
                        jUptimeMillis2 = SystemClock.uptimeMillis() - j;
                        long j3 = this.j;
                        if (jUptimeMillis2 > j3 && this.b != 2) {
                            a(j3 + 1000, i);
                            break;
                        }
                    }
                } else {
                    long jUptimeMillis3 = SystemClock.uptimeMillis();
                    jUptimeMillis2 = jUptimeMillis3 - jUptimeMillis;
                    str = str3;
                    str2 = str4;
                    try {
                        long j4 = jUptimeMillis3 - this.q;
                        String strB = s0.b(str2);
                        StringBuilder sb = new StringBuilder();
                        j = jUptimeMillis;
                        sb.append(s0.b("buycYgODO\t\u0000"));
                        sb.append(str6);
                        sb.append(s0.b("\b="));
                        sb.append(this.o);
                        sb.append(s0.b("\u0001nwcCgE\u0003K]\bNZH^JwYAf:\u0010"));
                        sb.append(this.p);
                        sb.append(s0.b("\u0001tv/"));
                        sb.append(j4);
                        sb.append(s0.b("Ln"));
                        a.a.g(strB, sb.toString(), new Throwable[0]);
                        this.r.add(str5);
                        this.t.add(Integer.valueOf(this.p));
                        this.s.add(Long.valueOf(j4));
                        z2 = true;
                    } catch (NoSuchAlgorithmException e) {
                        e = e;
                        a.a.d(s0.b(str2), s0.b(str) + e.toString(), new Throwable[0]);
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        a.a.d(s0.b(str2), s0.b(str) + e.toString(), new Throwable[0]);
                        return;
                    }
                }
                if (this.b == 2) {
                    x();
                    return;
                } else {
                    str3 = str;
                    str4 = str2;
                    jUptimeMillis = j;
                }
            }
            if (z2) {
                this.o++;
                this.q = SystemClock.uptimeMillis();
                t(this.o);
                if (this.o < 10) {
                    this.p = 0;
                    a(this.h + jUptimeMillis2, i);
                    return;
                }
                this.p = 0;
                w();
                this.r = new ArrayList();
                this.s = new ArrayList();
                this.t = new ArrayList();
                v(0);
                if (SystemClock.uptimeMillis() - this.m > this.f * 1000 && i == 0) {
                    j(100L, i);
                }
                s();
            }
        } catch (NoSuchAlgorithmException e3) {
            e = e3;
            str = str3;
            str2 = str4;
        } catch (Exception e4) {
            e = e4;
            str = str3;
            str2 = str4;
        }
    }

    public static l0 i() {
        return B;
    }

    private Boolean p(JSONObject jSONObject, int i) {
        try {
            this.d = jSONObject.getInt(s0.b("Lr|j"));
            this.e = jSONObject.getString(s0.b("OrvlP"));
            this.f = jSONObject.getLong(s0.b("Uit"));
            this.g = jSONObject.getLong(s0.b("Et~i\\aTO^P"));
            this.h = jSONObject.getLong(s0.b("UtujZwU"));
            if (i == 0) {
                this.i = jSONObject.getLong("n");
            }
            this.j = jSONObject.getLong(s0.b("RBlfXgNV^"));
            this.k = jSONObject.getString(s0.b("Bu}l^qTN"));
            if (this.d != 0) {
                this.x = s0.b("dsymYgE");
                this.c = 0;
                this.m = SystemClock.uptimeMillis();
                this.n = ((String) this.l) + this.m + this.e;
                this.u = ((String) this.l) + ";" + this.m + ";" + this.e + ";" + this.g + ";" + this.k;
                this.q = SystemClock.uptimeMillis();
                this.o = 0;
                if (this.b == 2) {
                    a.a.h(s0.b("qrO"), s0.b("b|vlPn\u0001dO]\bwO_MFp"), new Throwable[0]);
                    r();
                    return Boolean.TRUE;
                }
                a(100L, i);
            } else {
                v(0);
                this.x = s0.b("etknWnDG");
            }
            if (i == 0) {
                j(this.f * 1000, i);
            }
            return Boolean.TRUE;
        } catch (Exception e) {
            a.a.d(s0.b("qrO"), s0.b("de{jEvHLD\u0013") + e, new Throwable[0]);
            e.printStackTrace();
            return Boolean.FALSE;
        }
    }

    private long u(byte[] bArr, long j) {
        long j2 = 0;
        for (byte b2 : bArr) {
            try {
                j2 = ((j2 << 8) | ((long) (b2 & 255))) % j;
            } catch (Exception e) {
                f0.b(e);
                return j2;
            }
        }
        return j2;
    }

    private void w() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.u);
            sb.append(";");
            Iterator it = this.r.iterator();
            while (it.hasNext()) {
                sb.append((String) it.next());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(";");
            Iterator it2 = this.s.iterator();
            while (it2.hasNext()) {
                sb.append((Long) it2.next());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.append(";");
            Iterator it3 = this.t.iterator();
            while (it3.hasNext()) {
                sb.append((Integer) it3.next());
                sb.append(",");
            }
            sb.deleteCharAt(sb.length() - 1);
            synchronized (this) {
                this.v = sb.toString();
                this.w = 0;
            }
            a.a.g(s0.b("qrO"), s0.b("qrO/qcUB\u0010\t") + this.v, new Throwable[0]);
            long jUptimeMillis = SystemClock.uptimeMillis() - this.m;
            a.a.g(s0.b("qrO"), s0.b("utuj\u0015v@HOG\bSA\r_DoFK(P_e\u0013YQY[RXR\\W\u001b ") + jUptimeMillis + s0.b("Ln"), new Throwable[0]);
            this.x = s0.b("rrtyPf\u0001JD\t") + jUptimeMillis + s0.b("Ln");
        } catch (Exception e) {
            f0.b(e);
        }
    }

    private void x() {
        this.o = 0;
        this.p = 0;
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = new ArrayList();
        r();
    }

    String f() {
        return this.a + s0.b("\u000eBzb\u001aeDWuYIUO@_\u0014wI^m=CVX\u0017IW@");
    }

    void g(Application application, String str) {
        if (application == null || str == null) {
            return;
        }
        this.a = str;
        this.l = c.e(application);
    }

    String h() {
        return this.a;
    }

    void j(long j, int i) {
        if (j > 0) {
            try {
                new Timer().schedule(new b(i), j);
            } catch (IllegalArgumentException e) {
                a.a.d(s0.b("qrO"), s0.b("de{jEvHLD\u0013") + e, new Throwable[0]);
            }
        }
    }

    String k() {
        return this.v;
    }

    public synchronized String l() {
        if (this.d == 0) {
            return "";
        }
        if (this.v.length() == 0) {
            if (this.u.length() == 0) {
                return k.j().l();
            }
            return this.u;
        }
        int i = this.w + 1;
        this.w = i;
        if (i >= this.i * 0.9d) {
            j(100L, 0);
        }
        return this.v;
    }

    int m() {
        return this.b;
    }

    long n() {
        return this.f;
    }

    public void o(Application application, String str, JSONObject jSONObject) {
        g(application, str);
        if (jSONObject == null) {
            j(1000L, 0);
        } else {
            p(jSONObject, 0);
        }
    }

    protected void q(String str) {
        a.a.d(s0.b("qrO"), s0.b("doj`G8\u0001") + str, new Throwable[0]);
    }

    protected void r() {
    }

    protected void s() {
        k.j().t(this.v);
    }

    protected void t(int i) {
    }

    void v(int i) {
        synchronized (this) {
            this.b = i;
        }
    }
}
