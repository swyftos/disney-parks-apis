package com.snap.camerakit.internal;

import android.os.Handler;
import android.os.Message;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class rk0 implements y82, Handler.Callback {
    public final Handler a;
    public final /* synthetic */ fv0 b;

    public rk0(fv0 fv0Var, wi2 wi2Var) {
        this.b = fv0Var;
        Handler handlerI = up3.i(this);
        this.a = handlerI;
        wi2Var.h(this, handlerI);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i = message.arg1;
        int i2 = message.arg2;
        int i3 = up3.a;
        long j = ((((long) i) & KeyboardMap.kValueMask) << 32) | (KeyboardMap.kValueMask & ((long) i2));
        fv0 fv0Var = this.b;
        if (this == fv0Var.j1) {
            if (j == LongCompanionObject.MAX_VALUE) {
                fv0Var.w0 = true;
            } else {
                try {
                    fv0Var.O(j);
                    fv0Var.o0();
                    fv0Var.y0.getClass();
                    fv0Var.R0 = true;
                    if (!fv0Var.P0) {
                        fv0Var.P0 = true;
                        fv0Var.F0.g(fv0Var.L0);
                        fv0Var.N0 = true;
                    }
                    fv0Var.B(j);
                } catch (mi1 e) {
                    this.b.x0 = e;
                }
            }
        }
        return true;
    }
}
