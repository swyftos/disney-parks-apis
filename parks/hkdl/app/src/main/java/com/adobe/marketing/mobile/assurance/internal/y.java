package com.adobe.marketing.mobile.assurance.internal;

import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Bundle;
import apptentive.com.android.feedback.notifications.NotificationUtils;
import com.adobe.marketing.mobile.Assurance;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
class y {
    private final c a;
    private final d0 b;
    private final List<q> c;
    private final e d;
    private final b e;
    private x f;
    private List<k> g;
    private final w0 h;
    private final a0 i;

    class a implements a0 {
        a() {
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.a0
        public void a() {
            if (y.this.g == null) {
                return;
            }
            y.this.g.clear();
            y.this.g = null;
        }

        @Override // com.adobe.marketing.mobile.assurance.internal.a0
        public void b(f fVar) {
        }
    }

    static class b {
        b() {
        }

        x a(String str, String str2, g gVar, d0 d0Var, List<q> list, e eVar, List<k> list2, a0 a0Var, v0 v0Var) {
            return new x(d0Var, str, str2, gVar, eVar, list, list2, v0Var, a0Var);
        }
    }

    static class c implements Application.ActivityLifecycleCallbacks {
        private final y a;

        c(y yVar) {
            this.a = yVar;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Uri data = activity.getIntent().getData();
            if (data != null) {
                Assurance.b(data.toString());
            }
            ed.t.e("Assurance", "AssuranceSessionOrchestrator", "Session Activity Hook - onActivityCreated called " + activity.getClass().getCanonicalName(), new Object[0]);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ed.t.e("Assurance", "AssuranceSessionOrchestrator", "Session Activity Hook - onActivityResumed called " + activity.getClass().getCanonicalName(), new Object[0]);
            x xVarD = this.a.d();
            if (xVarD != null) {
                xVarD.s(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }
    }

    y(Application application, d0 d0Var, List<q> list, e eVar) {
        this(application, d0Var, list, eVar, new b());
    }

    synchronized void c(String str, g gVar, String str2, a0 a0Var, v0 v0Var) {
        if (this.f != null) {
            ed.t.b("Assurance", "AssuranceSessionOrchestrator", "An active session already exists. Cannot create a new one.", new Object[0]);
            return;
        }
        x xVarA = this.e.a(str, str2, gVar, this.b, this.c, this.d, this.g, a0Var, v0Var);
        this.f = xVarA;
        xVarA.v(this.i);
        this.b.k(str);
        this.f.j();
    }

    x d() {
        return this.f;
    }

    void e(k kVar) {
        if (kVar == null) {
            return;
        }
        x xVar = this.f;
        if (xVar != null) {
            xVar.u(kVar);
        }
        List<k> list = this.g;
        if (list != null) {
            list.add(kVar);
        }
    }

    boolean f() {
        String strA = this.d.a();
        ed.t.a("Assurance", "AssuranceSessionOrchestrator", "Attempting to reconnect to stored URL: " + strA, new Object[0]);
        if (td.m.a(strA)) {
            return false;
        }
        Uri uri = Uri.parse(strA);
        String queryParameter = uri.getQueryParameter("sessionId");
        if (td.m.a(queryParameter)) {
            return false;
        }
        String queryParameter2 = uri.getQueryParameter(NotificationUtils.KEY_TOKEN);
        if (td.m.a(queryParameter2)) {
            return false;
        }
        g gVarB = e0.b(uri);
        ed.t.e("Assurance", "AssuranceSessionOrchestrator", "Initializing Assurance session. %s using stored connection details:%s ", queryParameter, strA);
        c(queryParameter, gVarB, queryParameter2, null, v0.PIN);
        return true;
    }

    synchronized void g(boolean z) {
        try {
            ed.t.a("Assurance", "AssuranceSessionOrchestrator", "Terminating active session purging Assurance shared state", new Object[0]);
            if (z && this.g != null) {
                ed.t.a("Assurance", "AssuranceSessionOrchestrator", "Clearing the queued events.", new Object[0]);
                this.g.clear();
                this.g = null;
            }
            this.b.a();
            x xVar = this.f;
            if (xVar != null) {
                xVar.w(this.i);
                this.f.k();
                this.f = null;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    y(Application application, d0 d0Var, List<q> list, e eVar, b bVar) {
        this.i = new a();
        this.b = d0Var;
        this.c = list;
        this.d = eVar;
        c cVar = new c(this);
        this.a = cVar;
        this.g = new ArrayList();
        this.e = bVar;
        w0 w0Var = new w0(this);
        this.h = w0Var;
        application.registerActivityLifecycleCallbacks(cVar);
        d.a.c(d0Var, w0Var);
    }
}
