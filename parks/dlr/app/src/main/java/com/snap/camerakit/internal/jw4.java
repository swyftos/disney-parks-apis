package com.snap.camerakit.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class jw4 implements Runnable {
    public final /* synthetic */ hc a;
    public final /* synthetic */ hx b;
    public final /* synthetic */ cs1 c;
    public final /* synthetic */ r8 d;

    public jw4(hc hcVar, hx hxVar, cs1 cs1Var, r8 r8Var) {
        this.a = hcVar;
        this.b = hxVar;
        this.c = cs1Var;
        this.d = r8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            Object objA = this.a.a();
            hx hxVar = this.b;
            cs1 cs1Var = this.c;
            r8 r8Var = this.d;
            y35 y35Var = (y35) ((o53) objA);
            y35Var.b();
            try {
                cs1Var.a(new dr((String) hxVar.a(7938), (String) hxVar.a(7937), (String) hxVar.a(7936), (String) hxVar.a(35724), (String) hxVar.a(35724), (String) hxVar.a(7939), r8Var.a(TimeUnit.MILLISECONDS)));
                wf3.d(y35Var.b);
                o53 o53Var = (o53) objA;
                if (o53Var != null) {
                    try {
                        ((y35) o53Var).close();
                    } catch (q72 e) {
                        fu0.a.d("DiagnosticsRecordCollectors", e, "Failure while releasing EGL wrapper", new Object[0]);
                    }
                }
            } catch (Throwable th) {
                wf3.d(y35Var.b);
                throw th;
            }
        } catch (q72 e2) {
            fu0.a.d("DiagnosticsRecordCollectors", e2, "Failure while querying OpenGL info", new Object[0]);
        }
    }
}
