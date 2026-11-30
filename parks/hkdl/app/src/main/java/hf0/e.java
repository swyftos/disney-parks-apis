package hf0;

import com.launchdarkly.sdk.android.i1;
import com.launchdarkly.sdk.android.u0;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class e {
    private String a;
    private String b;
    private String c;
    private String d;
    ff0.c e = ff0.c.r(u0.a(), e.class.getSimpleName());

    private void j(String str, t4.b<String> bVar, String str2, ff0.c cVar) {
        if (str2 == null) {
            bVar.accept(str2);
            return;
        }
        String strG = i1.g(str2);
        String strL = i1.l(strG);
        if (strL != null) {
            cVar.q("Issue setting {} value '{}'. {}", str, strG, strL);
        } else {
            bVar.accept(strG);
        }
    }

    public e e(String str) {
        j("applicationId", new t4.b() { // from class: hf0.d
            public final void accept(Object obj) {
                this.a.a = (String) obj;
            }
        }, str, this.e);
        return this;
    }

    public e f(String str) {
        j("applicationName", new t4.b() { // from class: hf0.b
            public final void accept(Object obj) {
                this.a.b = (String) obj;
            }
        }, str, this.e);
        return this;
    }

    public e g(String str) {
        j("applicationVersion", new t4.b() { // from class: hf0.c
            public final void accept(Object obj) {
                this.a.c = (String) obj;
            }
        }, str, this.e);
        return this;
    }

    public e h(String str) {
        j("applicationVersionName", new t4.b() { // from class: hf0.a
            public final void accept(Object obj) {
                this.a.d = (String) obj;
            }
        }, str, this.e);
        return this;
    }

    public jf0.a i() {
        return new jf0.a(this.a, this.c, this.b, this.d);
    }
}
