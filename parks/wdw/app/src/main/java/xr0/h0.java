package xr0;

import com.disney.wdpro.my_plans_ui.util.MyPlansAnalytics;
import java.util.HashMap;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;

/* JADX INFO: loaded from: classes10.dex */
public class h0 {
    static String d;

    /* JADX INFO: Incorrect field signature: Ldouble; */
    static String e;
    static String f;

    /* JADX INFO: Incorrect field signature: Lshort; */
    private Map a = new HashMap();
    private final a b;
    private f c;

    private class a implements Observer {
        static String b;
        static String c;

        static {
            a(false);
        }

        private a() {
        }

        public static /* synthetic */ void a(boolean z) {
            if (z) {
                a(false);
            }
            b = s0.b("bD^IZaTPiAIIIHaJmQImr");
            c = s0.b("de{jEvHLD\tAI\u000e]^D`U]{i^U\u0013|V[BM\u001d_SSOg[\u0014Drfd}");
        }

        @Override // java.util.Observer
        public void update(Observable observable, Object obj) {
            if (obj != null) {
                try {
                    if (obj instanceof j0) {
                        j0 j0Var = (j0) obj;
                        if (h0.this.a.containsKey(Integer.valueOf(j0Var.b())) || h0.this.a.size() < 15) {
                            h0.this.a.put(Integer.valueOf(j0Var.b()), new j0(j0Var.b(), j0Var.f(), j0Var.e(), j0Var.d(), j0Var.c(), j0Var.a()));
                        }
                    }
                } catch (Exception e) {
                    a.a.h(b, c, new Throwable[]{e});
                    f0.b(e);
                }
            }
        }
    }

    static {
        f(false);
    }

    public h0() {
        a aVar = new a();
        this.b = aVar;
        f fVar = new f();
        this.c = fVar;
        fVar.addObserver(aVar);
    }

    public static /* synthetic */ void f(boolean z) {
        if (z) {
            f(false);
        }
        d = s0.b("de{jEvHLD\tAI\u000eJI_AQMcgB]FT]}A[SH");
        e = s0.b("gr{zF\"MJY]MIK_\fBp\u0010@}l\\\u0013");
        f = s0.b("bD^IZaTPiAIIIHaJmQImr");
    }

    public void b() {
        f fVar = this.c;
        if (fVar == null) {
            return;
        }
        try {
            fVar.deleteObservers();
            this.c = null;
        } catch (Exception unused) {
        }
    }

    public String c() {
        try {
            StringBuilder sb = new StringBuilder();
            for (j0 j0Var : this.a.values()) {
                sb.append(j0Var.b());
                sb.append(MyPlansAnalytics.COMMA_SEPARATOR);
                sb.append(j0Var.f());
                sb.append(MyPlansAnalytics.COMMA_SEPARATOR);
                sb.append(j0Var.e());
                sb.append(MyPlansAnalytics.COMMA_SEPARATOR);
                sb.append(j0Var.d());
                sb.append(MyPlansAnalytics.COMMA_SEPARATOR);
                sb.append(j0Var.c());
                sb.append(MyPlansAnalytics.COMMA_SEPARATOR);
                sb.append(j0Var.a());
                sb.append(";");
            }
            return sb.toString();
        } catch (Exception e2) {
            a.a.d(f, d, new Throwable[]{e2});
            f0.b(e2);
            return "";
        }
    }

    public f d() {
        if (this.c == null) {
            a.a.h(f, e, new Throwable[0]);
        }
        return this.c;
    }

    public void e() {
        this.a.clear();
    }
}
