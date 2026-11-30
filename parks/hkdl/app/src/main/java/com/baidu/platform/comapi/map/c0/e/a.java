package com.baidu.platform.comapi.map.c0.e;

import android.graphics.Point;
import android.view.MotionEvent;
import com.baidu.mapsdkplatform.comapi.map.s;
import com.baidu.platform.comapi.map.MapController;
import com.baidu.platform.comapi.map.v;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    private long a = 0;
    private boolean b = false;
    private com.baidu.platform.comapi.map.c0.a.C0122a c;
    private MapController d;
    private InterfaceC0123a e;

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.e.a$a, reason: collision with other inner class name */
    public interface InterfaceC0123a {
        boolean a(a aVar);
    }

    public a(InterfaceC0123a interfaceC0123a, MapController mapController) {
        this.e = interfaceC0123a;
        this.d = mapController;
    }

    private void a(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2 || this.c == null) {
            return;
        }
        com.baidu.platform.comapi.map.c0.a.C0122a c0122aA = com.baidu.platform.comapi.map.c0.a.C0122a.a(motionEvent);
        com.baidu.platform.comapi.map.c0.a.C0122a c0122a = new com.baidu.platform.comapi.map.c0.a.C0122a(this.c.a, c0122aA.a);
        com.baidu.platform.comapi.map.c0.a.C0122a c0122a2 = new com.baidu.platform.comapi.map.c0.a.C0122a(this.c.b, c0122aA.b);
        double dAbs = Math.abs(c0122a.b());
        boolean z = dAbs < 20.0d && Math.abs(c0122a2.b()) < 20.0d;
        boolean z2 = System.currentTimeMillis() - this.a < 200;
        if (this.d != null) {
            float x = motionEvent.getX(1) - motionEvent.getX(0);
            float y = motionEvent.getY(1) - motionEvent.getY();
            Point point = new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY());
            Point point2 = new Point((int) (motionEvent.getRawX() + x), (int) (motionEvent.getRawY() + y));
            this.d.getMapView();
            if (z && z2 && this.b) {
                List<v> listeners = this.d.getListeners();
                s mapStatusInner = this.d.getMapStatusInner();
                if (listeners != null) {
                    for (int i = 0; i < listeners.size(); i++) {
                        v vVar = listeners.get(i);
                        if (vVar != null && vVar.a(point, point2, mapStatusInner)) {
                            return;
                        }
                    }
                }
                this.e.a(this);
            }
        }
    }

    private void c(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() != 2) {
            return;
        }
        this.c = com.baidu.platform.comapi.map.c0.a.C0122a.a(motionEvent);
        this.b = true;
    }

    public void b(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a = System.currentTimeMillis();
            return;
        }
        if (action != 5) {
            if (action != 6) {
                if (action != 261) {
                    if (action != 262) {
                        return;
                    }
                }
            }
            a(motionEvent);
            a();
            return;
        }
        c(motionEvent);
    }

    private void a() {
        this.b = false;
        this.c = null;
        this.a = 0L;
    }
}
