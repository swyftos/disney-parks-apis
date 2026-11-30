package com.snap.camerakit.internal;

import java.util.logging.Level;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class e3 implements vs4 {
    public e44 a = e44.a(bt3.IDLE);
    public hi0 b;
    public final /* synthetic */ rs0 c;

    public e3(rs0 rs0Var) {
        this.c = rs0Var;
    }

    @Override // com.snap.camerakit.internal.vs4
    public final void a(e44 e44Var) {
        rs0.o.log(Level.FINE, "Received health status {0} for subchannel {1}", new Object[]{e44Var, this.b.a});
        this.a = e44Var;
        try {
            rs0 rs0Var = this.c;
            hi0 hi0Var = (hi0) rs0Var.g.get(rs0Var.h.a());
            if (hi0Var == null || hi0Var.c != this) {
                return;
            }
            this.c.h(this.b);
        } catch (IllegalStateException unused) {
            rs0.o.fine("Health listener received state change after subchannel was removed");
        }
    }
}
