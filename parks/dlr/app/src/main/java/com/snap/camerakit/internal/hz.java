package com.snap.camerakit.internal;

import android.view.MotionEvent;
import android.view.View;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hz extends ec2 implements fv3 {
    public final /* synthetic */ uk4 b;
    public final /* synthetic */ Set c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz(uk4 uk4Var, Set set, boolean z) {
        super(2);
        this.b = uk4Var;
        this.c = set;
        this.d = z;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    @Override // com.snap.camerakit.internal.fv3
    public final Object a(Object obj, Object obj2) {
        boolean z;
        View view = (View) obj;
        MotionEvent motionEvent = (MotionEvent) obj2;
        vc0.j(view, "view");
        vc0.j(motionEvent, "event");
        if (this.b.a(view, motionEvent)) {
            z = true;
        } else {
            Set set = this.c;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (true) {
                    if (it.hasNext()) {
                        k50 k50Var = (k50) it.next();
                        k50Var.getClass();
                        if (k50Var.b.e) {
                        }
                    } else if (this.d) {
                        z = false;
                    }
                    z = true;
                }
            } else if (this.d) {
                z = false;
            } else {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
