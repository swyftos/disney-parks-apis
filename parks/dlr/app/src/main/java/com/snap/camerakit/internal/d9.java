package com.snap.camerakit.internal;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class d9 extends vy4 {
    @Override // com.snap.camerakit.internal.vy4
    public final void a(m40 m40Var, m40 m40Var2) {
        m40Var.b = m40Var2;
    }

    @Override // com.snap.camerakit.internal.vy4
    public final void b(m40 m40Var, Thread thread) {
        m40Var.a = thread;
    }

    @Override // com.snap.camerakit.internal.vy4
    public final boolean c(je0 je0Var, m40 m40Var, m40 m40Var2) {
        synchronized (je0Var) {
            try {
                if (je0Var.c != m40Var) {
                    return false;
                }
                je0Var.c = m40Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.vy4
    public final boolean d(je0 je0Var, s26 s26Var) {
        s26 s26Var2 = s26.b;
        synchronized (je0Var) {
            try {
                if (je0Var.b != s26Var) {
                    return false;
                }
                je0Var.b = s26Var2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.snap.camerakit.internal.vy4
    public final boolean e(je0 je0Var, Object obj, Object obj2) {
        synchronized (je0Var) {
            try {
                if (je0Var.a != obj) {
                    return false;
                }
                je0Var.a = obj2;
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
