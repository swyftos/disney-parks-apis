package com.snap.camerakit.internal;

import java.io.IOException;
import java.net.Socket;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class ek3 implements Runnable {
    public final /* synthetic */ ah4 a;

    public ek3(ah4 ah4Var) {
        this.a = ah4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            ah4 ah4Var = this.a;
            np2 np2Var = ah4Var.i;
            if (np2Var != null) {
                ox3 ox3Var = ah4Var.b;
                long j = ox3Var.b;
                if (j > 0) {
                    np2Var.Z1(j, ox3Var);
                }
            }
        } catch (IOException e) {
            ((qk3) this.a.d).m(e);
        }
        ah4 ah4Var2 = this.a;
        ox3 ox3Var2 = ah4Var2.b;
        try {
            np2 np2Var2 = ah4Var2.i;
            if (np2Var2 != null) {
                np2Var2.close();
            }
        } catch (IOException e2) {
            ((qk3) this.a.d).m(e2);
        }
        try {
            Socket socket = this.a.j;
            if (socket != null) {
                socket.close();
            }
        } catch (IOException e3) {
            ((qk3) this.a.d).m(e3);
        }
    }
}
