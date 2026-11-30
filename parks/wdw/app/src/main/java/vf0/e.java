package vf0;

import com.launchdarkly.sdk.android.i1;
import com.launchdarkly.sdk.android.u0;

/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private String a;
    private String b;
    private String c;
    private String d;
    tf0.c e = tf0.c.r(u0.a(), e.class.getSimpleName());

    private void j(String str, x4.b<String> bVar, String str2, tf0.c cVar) {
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
        j("applicationId", new x4.b() { // from class: vf0.d
            public final void accept(Object obj) {
                this.a.a = (String) obj;
            }
        }, str, this.e);
        return this;
    }

    public e f(String str) {
        j("applicationName", new x4.b() { // from class: vf0.b
            public final void accept(Object obj) {
                this.a.b = (String) obj;
            }
        }, str, this.e);
        return this;
    }

    public e g(String str) {
        j("applicationVersion", new x4.b() { // from class: vf0.c
            public final void accept(Object obj) {
                this.a.c = (String) obj;
            }
        }, str, this.e);
        return this;
    }

    public e h(String str) {
        j("applicationVersionName", new x4.b() { // from class: vf0.a
            public final void accept(Object obj) {
                this.a.d = (String) obj;
            }
        }, str, this.e);
        return this;
    }

    public xf0.a i() {
        return new xf0.a(this.a, this.c, this.b, this.d);
    }
}
