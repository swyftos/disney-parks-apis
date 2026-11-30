package com.snap.camerakit.internal;

import com.looksery.sdk.Logger;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class he2 implements pq2 {
    public final /* synthetic */ no2 a;

    public he2(no2 no2Var) {
        this.a = no2Var;
    }

    @Override // com.snap.camerakit.internal.pq2
    public final Object a(Object obj) {
        pw2 pw2Var;
        y56 y56Var = (y56) obj;
        vc0.j(y56Var, "<name for destructuring parameter 0>");
        Logger.LogLevel logLevel = (Logger.LogLevel) y56Var.a;
        String str = (String) y56Var.b;
        km2 km2Var = pw2.Companion;
        String strName = logLevel.name();
        km2Var.getClass();
        vc0.j(strName, "name");
        pw2[] pw2VarArrValues = pw2.values();
        int length = pw2VarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                pw2Var = null;
                break;
            }
            pw2Var = pw2VarArrValues[i];
            if (vc0.f(pw2Var.name(), strName)) {
                break;
            }
            i++;
        }
        if (pw2Var == null) {
            pw2Var = pw2.DEBUG;
        }
        this.a.getClass();
        return new k63(ec6.a.a(TimeUnit.MILLISECONDS), pw2Var, str);
    }
}
