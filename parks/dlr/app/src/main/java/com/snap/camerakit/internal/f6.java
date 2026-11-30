package com.snap.camerakit.internal;

import com.looksery.sdk.listener.HintsListener;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class f6 implements HintsListener {
    public final /* synthetic */ e10 a;

    public f6(e10 e10Var) {
        this.a = e10Var;
    }

    public final void hideHint(String str) {
        vc0.j(str, "filterId");
        fu0.a.a("DefaultHintProcessor", "try to hide hint for lens = ".concat(str), new Object[0]);
        String string = str.toString();
        kw0 tb0Var = rn.l(string) ? sl0.a : new tb0(string);
        tb0 tb0Var2 = tb0Var instanceof tb0 ? (tb0) tb0Var : null;
        if (tb0Var2 != null) {
            this.a.a.a(new el4(tb0Var2));
        }
    }

    public final void showHint(String str, String str2) {
        vc0.j(str, "filterId");
        vc0.j(str2, "hintId");
        fu0.a.a("DefaultHintProcessor", "try show hint with id = " + str2 + " for lens = " + str, new Object[0]);
        String string = str.toString();
        kw0 tb0Var = rn.l(string) ? sl0.a : new tb0(string);
        String string2 = str2.toString();
        kw0 tb0Var2 = rn.l(string2) ? sl0.a : new tb0(string2);
        if ((tb0Var instanceof tb0) && (tb0Var2 instanceof tb0)) {
            this.a.a.a(new bv4((tb0) tb0Var, (tb0) tb0Var2));
        }
    }
}
