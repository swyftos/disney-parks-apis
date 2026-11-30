package com.snap.camerakit.internal;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.looksery.sdk.touch.PanGestureDetector;
import com.looksery.sdk.touch.RotateGestureDetector;
import com.looksery.sdk.touch.Touch;
import com.looksery.sdk.touch.TouchConverter;
import com.looksery.sdk.touch.TouchEvent;
import java.util.HashSet;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class yt4 implements uk4 {
    public final gb2 a;
    public final hc b;
    public final w20 c;
    public final z61 d;
    public final ScaleGestureDetector e;
    public final PanGestureDetector f;
    public final RotateGestureDetector g;
    public final GestureDetector h;
    public final HashSet i;
    public final in3 j;

    public yt4(Context context, gb2 gb2Var, q32 q32Var, hc hcVar, w20 w20Var, boolean z) {
        vc0.j(context, "context");
        vc0.j(gb2Var, "lensCore");
        vc0.j(q32Var, "fallbackGestureHandler");
        vc0.j(hcVar, "inputImageSizeProvider");
        this.a = gb2Var;
        this.b = hcVar;
        this.c = w20Var;
        et4 et4Var = new et4(u74.b);
        z61 z61Var = new z61(z ? new TouchConverter.MotionEventValidationPredicate() { // from class: com.snap.camerakit.internal.wt4
            public final boolean isValid(MotionEvent motionEvent) {
                return yt4.b(motionEvent);
            }
        } : new TouchConverter.MotionEventValidationPredicate() { // from class: com.snap.camerakit.internal.xt4
            public final boolean isValid(MotionEvent motionEvent) {
                return yt4.c(motionEvent);
            }
        });
        this.d = z61Var;
        this.e = new ScaleGestureDetector(context, new hs5(gb2Var, z61Var, q32Var), (Handler) et4Var.getValue());
        this.f = new PanGestureDetector(context, new jc(gb2Var, z61Var, q32Var));
        this.g = new RotateGestureDetector(new mg3(gb2Var, z61Var));
        this.h = new GestureDetector(context, new k02(gb2Var, z61Var, q32Var), (Handler) et4Var.getValue());
        this.i = new HashSet();
        this.j = new in3();
    }

    public static final boolean b(MotionEvent motionEvent) {
        return true;
    }

    public static final boolean c(MotionEvent motionEvent) {
        return motionEvent.isFromSource(2);
    }

    @Override // com.snap.camerakit.internal.uk4
    public final boolean a(View view, MotionEvent motionEvent) {
        vc0.j(view, "view");
        vc0.j(motionEvent, "motionEvent");
        z61 z61Var = this.d;
        vz2 vz2Var = (vz2) this.b.a();
        int iIntValue = ((Number) this.c.a()).intValue();
        if (z61Var.b.a != view.getWidth() || z61Var.b.b != view.getHeight()) {
            z61Var.b = new vz2(view.getWidth(), view.getHeight());
        }
        vz2 vz2Var2 = z61Var.c;
        int i = vz2Var2.a;
        int i2 = vz2Var.a;
        if (i != i2 || vz2Var2.b != vz2Var.b) {
            z61Var.c = new vz2(i2, vz2Var.b);
        }
        z61Var.d = iIntValue;
        TouchEvent touchEventCreate = TouchEvent.create(z61Var.toTouches((Object) null, motionEvent), motionEvent.getEventTime());
        if (touchEventCreate.isValid()) {
            Touch[] touchesArray = touchEventCreate.getTouchesArray();
            vc0.i(touchesArray, "touchEvent.touchesArray");
            for (Touch touch : touchesArray) {
                Touch.State state = touch.getState();
                int i3 = state == null ? -1 : bx3.a[state.ordinal()];
                if (i3 == 1) {
                    gb2 gb2Var = this.a;
                    boolean z = gb2Var.i;
                    rb6 rb6Var = gb2Var.c;
                    if (vc0.f((!rb6Var.e.a() || z) ? null : Boolean.valueOf(((zs) rb6Var.e.getValue()).a.shouldBlockTouch(touch)), Boolean.TRUE)) {
                        this.i.add(Integer.valueOf(touch.getId()));
                        this.j.a(u92.a);
                    }
                } else if (i3 == 2 || i3 == 3) {
                    this.i.remove(Integer.valueOf(touch.getId()));
                    this.j.a(u92.a);
                }
            }
            gb2 gb2Var2 = this.a;
            bk4 bk4Var = new bk4(touchEventCreate);
            gb2Var2.getClass();
            gb2Var2.b(bk4Var);
        }
        this.e.onTouchEvent(motionEvent);
        this.f.onTouchEvent(motionEvent);
        this.g.onTouchEvent(motionEvent);
        this.h.onTouchEvent(motionEvent);
        return this.i.size() > 0;
    }
}
