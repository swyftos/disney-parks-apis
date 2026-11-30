package lh0;

import android.hardware.Camera;
import java.util.List;
import java.util.Timer;

/* JADX INFO: loaded from: classes3.dex */
public final class g4 implements Camera.AutoFocusCallback {
    public final /* synthetic */ g3 a;

    public g4(g3 g3Var) {
        this.a = g3Var;
    }

    public final void a(String str) {
        Camera camera = this.a.a;
        if (camera == null) {
            return;
        }
        try {
            Camera.Parameters parameters = camera.getParameters();
            List<String> supportedFocusModes = parameters.getSupportedFocusModes();
            String focusMode = parameters.getFocusMode();
            if (supportedFocusModes == null || !supportedFocusModes.contains(str) || str.equals(focusMode)) {
                return;
            }
            parameters.setFocusMode(str);
            com.microblink.blinkcard.util.b.a(this.a, "Setting focus mode to {}", str);
            try {
                this.a.a.setParameters(parameters);
            } catch (RuntimeException e) {
                com.microblink.blinkcard.util.b.c(this.a, e, "Setting new camera parameters failed!", new Object[0]);
            }
        } catch (RuntimeException e2) {
            com.microblink.blinkcard.util.b.m(this, e2, "Failed to get camera parameters! Cannot set focus mode!", new Object[0]);
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z, Camera camera) {
        tg0.b bVar;
        Camera camera2;
        g3 g3Var = this.a;
        tg0.b bVar2 = g3Var.g;
        if (bVar2 != null) {
            bVar2.g(g3Var.h);
        }
        this.a.c = false;
        this.a.j--;
        com.microblink.blinkcard.util.b.g(this.a, "Autofocus request ended with {}. Request count: {}", Boolean.valueOf(z), Integer.valueOf(this.a.j));
        q4 q4Var = this.a.i;
        v5 v5VarA = q4Var.a();
        if (v5VarA == null ? false : q4Var.h(v5VarA.j)) {
            com.microblink.blinkcard.util.b.g(this.a, "This is a device with untrusty focus. We will assume that focus has succeeded!", new Object[0]);
            z = true;
        }
        this.a.b = z;
        boolean z2 = this.a.b;
        g3 g3Var2 = this.a;
        int i = g3Var2.f;
        if (z) {
            Timer timer = g3Var2.d;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer();
            g3Var2.d = timer2;
            timer2.schedule(new w1(g3Var2), 3000L);
            com.microblink.blinkcard.util.b.k(g3Var2, "focus timer set", new Object[0]);
            this.a.f = 0;
            return;
        }
        if (g3Var2.e) {
            return;
        }
        g3 g3Var3 = this.a;
        int i2 = g3Var3.f + 1;
        g3Var3.f = i2;
        if (i2 % 2 == 0 && (camera2 = g3Var3.a) != null) {
            try {
                String focusMode = camera2.getParameters().getFocusMode();
                if ("macro".equals(focusMode)) {
                    a("auto");
                } else if ("auto".equals(focusMode)) {
                    a("macro");
                }
            } catch (RuntimeException e) {
                com.microblink.blinkcard.util.b.m(this, e, "Failed to get camera parameters. Cannot toggle autofocus mode!", new Object[0]);
            }
        }
        g3 g3Var4 = this.a;
        if (g3Var4.f == 4 && (bVar = g3Var4.g) != null) {
            bVar.a();
        }
        g3 g3Var5 = this.a;
        Timer timer3 = g3Var5.d;
        if (timer3 != null) {
            timer3.cancel();
        }
        Timer timer4 = new Timer();
        g3Var5.d = timer4;
        timer4.schedule(new w1(g3Var5), 3000L);
        com.microblink.blinkcard.util.b.k(g3Var5, "focus timer set", new Object[0]);
    }
}
