package xg0;

import android.hardware.Camera;
import java.util.List;
import java.util.Timer;

/* JADX INFO: loaded from: hkdl-dex\classes4.dex */
public final class f4 implements Camera.AutoFocusCallback {
    public final /* synthetic */ f3 a;

    public f4(f3 f3Var) {
        this.a = f3Var;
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
            zg0.e.a(this.a, "Setting focus mode to {}", str);
            try {
                this.a.a.setParameters(parameters);
            } catch (RuntimeException e) {
                zg0.e.c(this.a, e, "Setting new camera parameters failed!", new Object[0]);
            }
        } catch (RuntimeException e2) {
            zg0.e.m(this, e2, "Failed to get camera parameters! Cannot set focus mode!", new Object[0]);
        }
    }

    @Override // android.hardware.Camera.AutoFocusCallback
    public final void onAutoFocus(boolean z, Camera camera) {
        fg0.b bVar;
        Camera camera2;
        f3 f3Var = this.a;
        fg0.b bVar2 = f3Var.g;
        if (bVar2 != null) {
            bVar2.e(f3Var.h);
        }
        this.a.c = false;
        this.a.j--;
        zg0.e.g(this.a, "Autofocus request ended with {}. Request count: {}", Boolean.valueOf(z), Integer.valueOf(this.a.j));
        p4 p4Var = this.a.i;
        u5 u5VarA = p4Var.a();
        if (u5VarA == null ? false : p4Var.h(u5VarA.j)) {
            zg0.e.g(this.a, "This is a device with untrusty focus. We will assume that focus has succeeded!", new Object[0]);
            z = true;
        }
        this.a.b = z;
        boolean z2 = this.a.b;
        f3 f3Var2 = this.a;
        int i = f3Var2.f;
        if (z) {
            Timer timer = f3Var2.d;
            if (timer != null) {
                timer.cancel();
            }
            Timer timer2 = new Timer();
            f3Var2.d = timer2;
            timer2.schedule(new w1(f3Var2), 3000L);
            zg0.e.k(f3Var2, "focus timer set", new Object[0]);
            this.a.f = 0;
            return;
        }
        if (f3Var2.e) {
            return;
        }
        f3 f3Var3 = this.a;
        int i2 = f3Var3.f + 1;
        f3Var3.f = i2;
        if (i2 % 2 == 0 && (camera2 = f3Var3.a) != null) {
            try {
                String focusMode = camera2.getParameters().getFocusMode();
                if ("macro".equals(focusMode)) {
                    a("auto");
                } else if ("auto".equals(focusMode)) {
                    a("macro");
                }
            } catch (RuntimeException e) {
                zg0.e.m(this, e, "Failed to get camera parameters. Cannot toggle autofocus mode!", new Object[0]);
            }
        }
        f3 f3Var4 = this.a;
        if (f3Var4.f == 4 && (bVar = f3Var4.g) != null) {
            bVar.a();
        }
        f3 f3Var5 = this.a;
        Timer timer3 = f3Var5.d;
        if (timer3 != null) {
            timer3.cancel();
        }
        Timer timer4 = new Timer();
        f3Var5.d = timer4;
        timer4.schedule(new w1(f3Var5), 3000L);
        zg0.e.k(f3Var5, "focus timer set", new Object[0]);
    }
}
