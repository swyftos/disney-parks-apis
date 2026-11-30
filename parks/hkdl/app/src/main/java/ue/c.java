package ue;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.r;
import org.json.JSONObject;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class c {
    private final d a;
    private final a b;
    private final h c;
    private final String d;

    private c(d dVar, a aVar, h hVar, String str) {
        this.a = dVar;
        this.b = aVar;
        this.c = hVar;
        this.d = str;
    }

    private String a(int i, Context context, Intent intent) {
        if (!h(i)) {
            return "Request code cannot be Integer.MIN_VALUE";
        }
        if (!g(context)) {
            return "The return url scheme was not set up, incorrectly set up, or more than one Activity on this device defines the same url scheme in it's Android Manifest. See https://github.com/braintree/browser-switch-android for more information on setting up a return url scheme.";
        }
        if (f(context)) {
            return null;
        }
        StringBuilder sb = new StringBuilder("No installed activities can open this URL");
        Uri data = intent.getData();
        if (data != null) {
            sb.append(String.format(": %s", data.toString()));
        }
        return sb.toString();
    }

    private boolean f(Context context) {
        return this.b.b(context);
    }

    private boolean g(Context context) {
        return this.b.a(context, this.a.a(this.d));
    }

    private boolean h(int i) {
        return i != Integer.MIN_VALUE;
    }

    public static c i(String str) {
        return new c(d.c(), a.c(), h.c(), str);
    }

    void b(Intent intent, Context context) {
        if (intent == null) {
            return;
        }
        Uri data = intent.getData();
        i iVarB = this.c.b(context);
        if (iVarB == null || data == null) {
            return;
        }
        iVarB.g(data);
        iVarB.f("SUCCESS");
        this.c.d(iVarB, context);
    }

    public void c(Fragment fragment) {
        if (!(fragment instanceof f)) {
            throw new IllegalArgumentException("Fragment must implement BrowserSwitchListener.");
        }
        d(fragment, (f) fragment);
    }

    public void d(Fragment fragment, f fVar) {
        r activity = fragment.getActivity();
        if (activity == null) {
            throw new IllegalStateException("Fragment must be attached to an activity.");
        }
        e(activity, fVar);
    }

    public void e(r rVar, f fVar) {
        j jVar;
        Context applicationContext = rVar.getApplicationContext();
        i iVarB = this.c.b(applicationContext);
        if (iVarB != null) {
            this.c.a(applicationContext);
            int iC = iVarB.c();
            JSONObject jSONObjectB = iVarB.b();
            Uri uri = null;
            if (iVarB.d().equalsIgnoreCase("SUCCESS")) {
                Uri uriE = iVarB.e();
                jVar = new j(1, null, jSONObjectB);
                uri = uriE;
            } else {
                jVar = new j(2, null, jSONObjectB);
            }
            fVar.onBrowserSwitchResult(iC, jVar, uri);
        }
    }

    public void j(g gVar, Fragment fragment) {
        if (!(fragment instanceof f)) {
            throw new IllegalArgumentException("Fragment must implement BrowserSwitchListener.");
        }
        k(gVar, fragment, (f) fragment);
    }

    public void k(g gVar, Fragment fragment, f fVar) {
        r activity = fragment.getActivity();
        if (activity == null) {
            throw new IllegalStateException("Fragment must be attached to an activity.");
        }
        l(gVar, activity, fVar);
    }

    public void l(g gVar, r rVar, f fVar) {
        Context applicationContext = rVar.getApplicationContext();
        Intent intentA = gVar.a() != null ? gVar.a() : this.a.b(applicationContext, gVar.d());
        int iC = gVar.c();
        String strA = a(iC, applicationContext, intentA);
        if (strA != null) {
            fVar.onBrowserSwitchResult(iC, new j(3, strA), null);
        } else {
            this.c.d(new i(iC, intentA.getData(), "PENDING", gVar.b()), applicationContext);
            applicationContext.startActivity(intentA);
        }
    }
}
