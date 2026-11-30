package com.snap.camerakit.internal;

import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class is extends iq3 {
    public w61 a;

    @Override // com.snap.camerakit.internal.iq3
    public final void a(uf3 uf3Var, String str) {
        w61 w61Var = this.a;
        Level levelD = fb4.d(uf3Var);
        if (kh5.c.isLoggable(levelD)) {
            kh5.a(w61Var, levelD, str);
        }
    }

    @Override // com.snap.camerakit.internal.iq3
    public final void b(uf3 uf3Var, String str, Object... objArr) {
        w61 w61Var = this.a;
        Level levelD = fb4.d(uf3Var);
        if (kh5.c.isLoggable(levelD)) {
            kh5.a(w61Var, levelD, MessageFormat.format(str, objArr));
        }
    }
}
