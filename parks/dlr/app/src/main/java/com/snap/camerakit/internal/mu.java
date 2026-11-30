package com.snap.camerakit.internal;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class mu implements pq2 {
    public final /* synthetic */ xe0 a;

    public mu(xe0 xe0Var) {
        this.a = xe0Var;
    }

    public static final void b(final xe0 xe0Var, final View view, gu guVar) {
        vc0.j(xe0Var, "this$0");
        vc0.j(view, "$view");
        vc0.j(guVar, "emitter");
        fv3 fv3Var = xe0Var.d;
        Context context = view.getContext();
        vc0.i(context, "view.context");
        final GestureDetector gestureDetector = (GestureDetector) fv3Var.a(context, new wj(xe0Var, guVar));
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.snap.camerakit.internal.eu
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return mu.c(gestureDetector, xe0Var, view2, motionEvent);
            }
        });
        d04.b((m9) guVar, gc0.i(new jz4() { // from class: com.snap.camerakit.internal.fu
            @Override // com.snap.camerakit.internal.jz4
            public final void run() {
                mu.d(view);
            }
        }));
    }

    public static final boolean c(GestureDetector gestureDetector, xe0 xe0Var, View view, MotionEvent motionEvent) {
        vc0.j(gestureDetector, "$gestureDetector");
        vc0.j(xe0Var, "this$0");
        if (gestureDetector.onTouchEvent(motionEvent)) {
            return true;
        }
        View view2 = (View) xe0Var.b.a();
        if (view2 != null) {
            return view2.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public static final void d(View view) {
        vc0.j(view, "$view");
        view.setOnTouchListener(null);
    }

    @Override // com.snap.camerakit.internal.pq2
    public final qj a(final View view) {
        vc0.j(view, "view");
        final xe0 xe0Var = this.a;
        return ep4.a(new h34() { // from class: com.snap.camerakit.internal.du
            @Override // com.snap.camerakit.internal.h34
            public final void a(gu guVar) {
                mu.b(xe0Var, view, guVar);
            }
        });
    }
}
