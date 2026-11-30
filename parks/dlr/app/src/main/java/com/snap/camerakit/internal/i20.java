package com.snap.camerakit.internal;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import android.view.WindowManager;
import com.wdpr.ee.ra.rahybrid.WebViewBridge;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public abstract class i20 {
    public static final int a(Display display) {
        vc0.j(display, "<this>");
        int rotation = display.getRotation();
        if (rotation == 0) {
            return 0;
        }
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return n36.MERLIN_AUTH_ERROR_EVENT_FIELD_NUMBER;
        }
        if (rotation == 3) {
            return n36.BITMOJI_APP_KEYBOARD_MAIN_VC_DID_APPEAR_COLD_FIELD_NUMBER;
        }
        throw new IllegalArgumentException("Unexpected Surface rotation: " + display.getRotation());
    }

    public static final Display b(Context context) {
        vc0.j(context, "<this>");
        Object systemService = context.getSystemService(WebViewBridge.JAVASCRIPT_WINDOW_PREFIX);
        WindowManager windowManager = systemService instanceof WindowManager ? (WindowManager) systemService : null;
        if (windowManager != null) {
            return windowManager.getDefaultDisplay();
        }
        return null;
    }

    public static final s32 c(final Context context, final hx hxVar) {
        vc0.j(hxVar, "orientationToRotationMapper");
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.f20
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                i20.e(context, hxVar, oj5Var);
            }
        }).f0();
    }

    public static final void d(Context context, rr rrVar) {
        vc0.j(context, "$baseContext");
        vc0.j(rrVar, "$componentCallbacks");
        context.unregisterComponentCallbacks(rrVar);
    }

    public static final void e(Context context, hx hxVar, oj5 oj5Var) {
        vc0.j(context, "$this_observeActualDisplayRotation");
        vc0.j(hxVar, "$orientationToRotationMapper");
        vc0.j(oj5Var, "emitter");
        final ch chVar = new ch(context, hxVar, oj5Var);
        if (!chVar.canDetectOrientation()) {
            ((bs3) oj5Var).a();
            return;
        }
        chVar.enable();
        d04.b((bs3) oj5Var, gc0.i(new jz4() { // from class: com.snap.camerakit.internal.g20
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                i20.g(chVar);
            }
        }));
    }

    public static final void f(final Context context, oj5 oj5Var) {
        vc0.j(context, "$this_observeDefaultDisplayRotation");
        vc0.j(oj5Var, "emitter");
        Display displayB = b(context);
        ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
        Context baseContext = contextWrapper != null ? contextWrapper.getBaseContext() : null;
        if (baseContext != null) {
            context = baseContext;
        }
        bs3 bs3Var = (bs3) oj5Var;
        bs3Var.a(Integer.valueOf(displayB != null ? a(displayB) : 0));
        final rr rrVar = new rr(oj5Var, displayB);
        context.registerComponentCallbacks(rrVar);
        d04.b(bs3Var, gc0.i(new jz4() { // from class: com.snap.camerakit.internal.h20
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                i20.d(context, rrVar);
            }
        }));
    }

    public static final void g(ch chVar) {
        vc0.j(chVar, "$orientationListener");
        chVar.disable();
    }

    public static final fk1 h(final Context context) {
        return bd4.r(new u0() { // from class: com.snap.camerakit.internal.e20
            @Override // com.snap.camerakit.internal.u0
            public final void a(oj5 oj5Var) {
                i20.f(context, oj5Var);
            }
        }).f0().r0().B0();
    }
}
