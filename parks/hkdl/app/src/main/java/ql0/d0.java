package ql0;

import com.newrelic.agent.android.instrumentation.Instrumented;

/* JADX INFO: loaded from: hkdl-dex\classes10.dex */
@Instrumented
class d0 extends c0 {
    public i O() {
        return null;
    }

    public void P() {
    }

    @Override // ql0.c0
    public void e() {
    }

    @Override // ql0.c0
    public void p(int i, String str) {
    }

    @Override // ql0.c0
    public boolean r() {
        return false;
    }

    @Override // ql0.c0
    public void v(j0 j0Var, c cVar) {
        try {
            j0Var.c().getString("url");
        } catch (Exception e) {
            j.b("Caught Exception ServerRequestCreateUrl onRequestSucceeded: " + e.getMessage() + " stacktrace: " + j.j(e));
        }
    }

    @Override // ql0.c0
    protected boolean x() {
        return true;
    }
}
