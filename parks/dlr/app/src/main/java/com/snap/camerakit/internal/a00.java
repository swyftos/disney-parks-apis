package com.snap.camerakit.internal;

import java.util.Collection;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class a00 {
    public static void a(yf3 yf3Var, jz0 jz0Var, au auVar, au auVar2) {
        int iAddAndGet = 1;
        while (true) {
            yf3 yf3Var2 = yf3Var;
            jz0 jz0Var2 = jz0Var;
            au auVar3 = auVar;
            au auVar4 = auVar2;
            if (b(auVar2.e, yf3Var.isEmpty(), jz0Var2, yf3Var2, auVar3, auVar4)) {
                return;
            }
            while (true) {
                boolean z = auVar4.e;
                Object objPoll = yf3Var2.poll();
                boolean z2 = objPoll == null;
                boolean z3 = z2;
                if (b(z, z2, jz0Var2, yf3Var2, auVar3, auVar4)) {
                    return;
                }
                if (z3) {
                    break;
                } else {
                    auVar4.b.a((Collection) objPoll);
                }
            }
            iAddAndGet = auVar4.a.addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            jz0Var = jz0Var2;
            yf3Var = yf3Var2;
            auVar = auVar3;
            auVar2 = auVar4;
        }
    }

    public static boolean b(boolean z, boolean z2, jz0 jz0Var, zy2 zy2Var, au auVar, au auVar2) {
        if (auVar2.d) {
            zy2Var.clear();
            auVar.c();
            return true;
        }
        if (!z || !z2) {
            return false;
        }
        auVar.c();
        jz0Var.a();
        return true;
    }
}
