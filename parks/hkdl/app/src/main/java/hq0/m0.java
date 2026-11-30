package hq0;

import Ehu.RnT.NRI.Tqr;
import android.app.Application;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes16.dex */
@Instrumented
public class m0 extends l0 {
    private static final String I = "m0";
    private static final m0 J = new m0();
    private String C;
    private String D;
    private Tqr E;
    private String G;
    private long F = System.currentTimeMillis();
    private String H = "";

    class a implements Runnable {
        final /* synthetic */ GVT a;

        a(m0 m0Var) {
            this.a = m0Var;
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                GVT gvt = this.a;
                gvt.y(gvt.k());
            } catch (Exception e) {
                f0.b(e);
            }
        }
    }

    interface b {
        void a();

        void b();

        void c(String str);

        void d(float f);

        void onFinish();
    }

    private m0() {
    }

    public static m0 B() {
        return J;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 6051. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public boolean y(java.lang.String r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hq0.m0.y(java.lang.String):boolean");
    }

    void A(b bVar, String str) {
        try {
            this.E = bVar;
            if (m() == 1 || m() == 3) {
                return;
            }
            this.G = str;
            j(100L, 1);
        } catch (Exception e) {
            f0.b(e);
        }
    }

    public synchronized String C() {
        if (this.C != null && System.currentTimeMillis() <= this.F) {
            return this.C;
        }
        return "";
    }

    void D() {
        try {
            if (m() == 1) {
                v(2);
            } else if (m() == 3) {
                v(0);
            }
        } catch (Exception e) {
            f0.b(e);
        }
    }

    @Override // hq0.l0
    String f() {
        StringBuilder sb = new StringBuilder(h() + s0.b("\u000eBzb\u001aeDWuYIUO@_\u0014wI^m=CVX\u0017Z[V"));
        try {
            String str = this.G;
            if (str != null && !str.equals("")) {
                sb.append(s0.b("\u0007~waAgYW\u0017"));
                sb.append(URLEncoder.encode(this.G, s0.b("tI^\"\r")));
            }
            String str2 = this.H;
            if (str2 != null && !str2.equals("")) {
                sb.append(s0.b("\u0007myvYm@G\u0017"));
                sb.append(URLEncoder.encode(this.H, s0.b("tI^\"\r")));
            }
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        this.H = "";
        return sb.toString();
    }

    @Override // hq0.l0
    public void o(Application application, String str, JSONObject jSONObject) {
        g(application, str);
    }

    @Override // hq0.l0
    protected void q(String str) {
        a.a.d(I, s0.b("doj`G8\u0001") + str, new Throwable[0]);
        this.E.onFinish();
        this.E.c(str);
    }

    @Override // hq0.l0
    protected void r() {
        try {
            super.r();
            this.E.onFinish();
            this.E.a();
            v(0);
        } catch (Exception e) {
            f0.b(e);
        }
    }

    @Override // hq0.l0
    protected void s() {
        try {
            new Thread(new a(this)).start();
        } catch (Exception e) {
            f0.b(e);
        }
    }

    @Override // hq0.l0
    protected void t(int i) {
        try {
            this.E.d(i / 10.0f);
        } catch (Exception e) {
            f0.b(e);
        }
    }
}
