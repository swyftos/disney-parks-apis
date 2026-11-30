package com.baidu.platform.comapi.map.c0;

import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    private MapController a;
    private com.baidu.platform.comapi.map.c0.e.b b;
    private com.baidu.platform.comapi.map.c0.e.a c;
    com.baidu.platform.comapi.map.c0.e.a.InterfaceC0123a d = new a();

    class a implements com.baidu.platform.comapi.map.c0.e.a.InterfaceC0123a {
        a() {
        }

        @Override // com.baidu.platform.comapi.map.c0.e.a.InterfaceC0123a
        public boolean a(com.baidu.platform.comapi.map.c0.e.a aVar) {
            if (!b.this.a.isTwoTouchClickZoomEnabled()) {
                return false;
            }
            b.this.a.setActingTwoClickZoom(true);
            b.this.a.getGestureMonitor().b(b.this.a.getZoomLevel() - 1.0f);
            b.this.a.mapStatusChangeStart();
            b.this.a.MapMsgProc(8193, 4, 0);
            if (b.this.a.isNaviMode() && b.this.a.getNaviMapViewListener() != null) {
                b.this.a.getNaviMapViewListener().onAction(521, null);
            }
            return true;
        }
    }

    public b(MapController mapController) {
        this.a = mapController;
        this.b = new com.baidu.platform.comapi.map.c0.e.b(new com.baidu.platform.comapi.map.c0.f.b(mapController));
        this.c = new com.baidu.platform.comapi.map.c0.e.a(this.d, mapController);
    }

    public void a(MotionEvent motionEvent) {
        this.b.b(motionEvent);
        this.c.b(motionEvent);
    }
}
