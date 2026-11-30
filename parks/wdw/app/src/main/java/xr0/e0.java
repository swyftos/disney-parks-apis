package xr0;

import android.app.Application;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Pair;
import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes10.dex */
public class e0 {
    static String q;
    static String r;
    static String s;
    static String t;
    static String u;
    static String v;
    static String w;

    /* JADX INFO: Incorrect field signature: Llong; */
    static String x;
    static String y;
    private final String a = s;
    private final c b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private Boolean k;
    private Boolean l;
    private boolean m;
    private boolean n;

    /* JADX INFO: Incorrect field signature: Lshort; */
    private String o;
    private String p;

    class a implements Runnable {
        static String c;
        static String d;

        /* JADX INFO: Incorrect field signature: Ldouble; */
        static String e;
        static String f;
        static String g;

        /* JADX INFO: Incorrect field signature: Lint; */
        final /* synthetic */ Application a;

        static {
            a(false);
        }

        a(Application application) {
            this.a = application;
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            c = s0.b("exnfVghMLF\u0005sG@I\u0011#");
            d = s0.b("\f,");
            e = s0.b("Ln");
            f = s0.b("bD^\\LqUFG`FAA`MEbWKz");
            g = s0.b("exnfVghMLF\u0005\u0007]YMYwUJ");
        }

        @Override // java.lang.Runnable
        public void run() {
            a.a.g(f, g, new Throwable[0]);
            try {
                e0 e0Var = e0.this;
                e0Var.c = e0Var.b.i(this.a);
                e0.this.B(this.a);
                long jUptimeMillis = SystemClock.uptimeMillis();
                e0.this.h = c.e(this.a);
                if (e0.this.h != null && !e0.this.h.isEmpty() && !d.equals(e0.this.h) && !"0".equals(e0.this.h)) {
                    try {
                        k.j().y(e0.this.h);
                    } catch (Throwable unused) {
                    }
                }
                e0 e0Var2 = e0.this;
                e0Var2.d = e0Var2.b.l(this.a);
                e0 e0Var3 = e0.this;
                e0Var3.e = e0Var3.b.k(this.a);
                e0 e0Var4 = e0.this;
                e0Var4.f = e0Var4.b.f(this.a);
                e0 e0Var5 = e0.this;
                e0Var5.g = e0Var5.b.j();
                e0.this.j = k0.b();
                e0.this.i = k0.c(this.a);
                e0 e0Var6 = e0.this;
                e0Var6.p = e0Var6.z();
                w0.f = SystemClock.uptimeMillis() - jUptimeMillis;
                e0 e0Var7 = e0.this;
                e0Var7.m = e0Var7.b.n(this.a);
                e0 e0Var8 = e0.this;
                e0Var8.n = e0Var8.b.o(this.a);
                e0 e0Var9 = e0.this;
                e0Var9.o = e0Var9.b.h(this.a);
                a.a.g(f, c + w0.f + e, new Throwable[0]);
            } catch (Exception e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    static {
        A(false);
    }

    public e0() {
        String str = t;
        this.c = str;
        this.d = str;
        this.e = str;
        this.f = str;
        this.g = str;
        this.h = str;
        this.i = str;
        this.j = str;
        Boolean bool = Boolean.FALSE;
        this.k = bool;
        this.l = bool;
        this.p = w;
        this.b = new c();
    }

    public static /* synthetic */ void A(boolean z) {
        if (z) {
            A(false);
        }
        q = s0.b("Brvi\\eTQOM");
        r = s0.b("@s|}ZkE\rBHZCYL^N-E]j.QQGSVV\u0019kn~dauAjq");
        s = s0.b("bD^\\LqUFG`FAA`MEbWKz");
        t = s0.b("\f,");
        u = s0.b("@yz");
        v = s0.b("\f/4<\u0019/\u0014\u0013\u0006\u0004\u001b\u0017\u001f");
        w = s0.b("Ex~n@nU\u000eCGNH");
        x = s0.b("de{jEvHLD\tAI\u000eJI_MUYLeF[P_pVQQ");
        y = s0.b("BrvaPaUFN");
    }

    private boolean a(Bundle bundle) {
        try {
            return bundle.getBoolean(u, false);
        } catch (Exception unused) {
            return false;
        }
    }

    private boolean b(Bundle bundle) {
        try {
            return bundle.getBoolean(y, false) && bundle.getBoolean(q, false);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String z() {
        try {
            ArrayList<Pair> arrayList = new ArrayList();
            arrayList.add(new Pair(v, this.b.g()));
            StringBuilder sb = new StringBuilder();
            for (Pair pair : arrayList) {
                sb.append(pair.first);
                sb.append(MyPlansAnalytics.COMMA_SEPARATOR);
                sb.append(pair.second);
            }
            return sb.toString();
        } catch (Exception e) {
            a.a.d(s, x, new Throwable[]{e});
            f0.b(e);
            return w;
        }
    }

    public void B(Application application) {
        Boolean boolValueOf;
        try {
            Intent intentRegisterReceiver = application.registerReceiver(null, new IntentFilter(r));
            if (intentRegisterReceiver == null || intentRegisterReceiver.getExtras() == null) {
                boolValueOf = Boolean.FALSE;
                this.l = boolValueOf;
            } else {
                Bundle extras = intentRegisterReceiver.getExtras();
                this.l = Boolean.valueOf(a(extras));
                boolValueOf = Boolean.valueOf(b(extras));
            }
            this.k = boolValueOf;
        } catch (Exception unused) {
        }
    }

    public void C(Application application) {
        try {
            r(application);
        } catch (Exception unused) {
        }
    }

    public void r(Application application) {
        try {
            new Thread(new a(application)).start();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String s() {
        return this.h;
    }

    public String t() {
        return this.d + MyPlansAnalytics.COMMA_SEPARATOR + this.e + MyPlansAnalytics.COMMA_SEPARATOR + this.f + MyPlansAnalytics.COMMA_SEPARATOR + this.g + MyPlansAnalytics.COMMA_SEPARATOR + this.i + MyPlansAnalytics.COMMA_SEPARATOR + this.j + MyPlansAnalytics.COMMA_SEPARATOR + this.l + MyPlansAnalytics.COMMA_SEPARATOR + this.k;
    }

    public String u() {
        return this.o;
    }

    public String v() {
        return this.p;
    }

    public String w() {
        return this.c;
    }

    public boolean x() {
        return this.m;
    }

    public boolean y() {
        return this.n;
    }
}
