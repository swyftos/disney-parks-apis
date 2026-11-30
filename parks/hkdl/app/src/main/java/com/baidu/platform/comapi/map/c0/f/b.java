package com.baidu.platform.comapi.map.c0.f;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.MapController;
import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b implements com.baidu.platform.comapi.map.c0.e.b.a {
    private LinkedList<com.baidu.platform.comapi.map.c0.a.C0122a> a = new LinkedList<>();
    private com.baidu.platform.comapi.map.c0.d b;
    private MapController c;
    private boolean d;
    private a e;
    private int f;

    public b(MapController mapController) {
        com.baidu.platform.comapi.map.c0.d dVar = new com.baidu.platform.comapi.map.c0.d();
        this.b = dVar;
        this.d = false;
        this.c = mapController;
        this.f = dVar.c / 3;
    }

    private void c(com.baidu.platform.comapi.map.c0.e.b bVar) {
        if (this.c.isOverlookGestureEnable()) {
            this.e.a(bVar, (Pair<com.baidu.platform.comapi.map.c0.a.d, com.baidu.platform.comapi.map.c0.a.d>) null);
            c cVar = new c(this.c);
            this.e = cVar;
            cVar.a(bVar);
        }
    }

    private void d(com.baidu.platform.comapi.map.c0.e.b bVar) {
        if (this.a.size() < 5) {
            this.a.addLast(bVar.c);
            this.b.a(bVar.d);
        } else if (!this.d && this.a.size() == 5 && a()) {
            c(bVar);
        }
    }

    @Override // com.baidu.platform.comapi.map.c0.e.b.a
    public boolean a(com.baidu.platform.comapi.map.c0.e.b bVar, MotionEvent motionEvent) {
        d(bVar);
        if (this.a.size() == 1) {
            this.e.a(bVar);
        }
        this.e.a(bVar, motionEvent);
        return true;
    }

    @Override // com.baidu.platform.comapi.map.c0.e.b.a
    public boolean b(com.baidu.platform.comapi.map.c0.e.b bVar) {
        this.a.clear();
        this.b.b();
        this.e = new d(this.c);
        this.d = false;
        return true;
    }

    @Override // com.baidu.platform.comapi.map.c0.e.b.a
    public boolean a(com.baidu.platform.comapi.map.c0.e.b bVar) {
        Pair<com.baidu.platform.comapi.map.c0.a.d, com.baidu.platform.comapi.map.c0.a.d> pairC = this.b.c();
        this.b.a();
        this.e.a(bVar, pairC);
        return true;
    }

    private boolean a() {
        int iA;
        double dA;
        this.d = true;
        Iterator<com.baidu.platform.comapi.map.c0.a.C0122a> it = this.a.iterator();
        while (it.hasNext()) {
            double dA2 = com.baidu.platform.comapi.map.c0.a.d.a(com.baidu.platform.comapi.map.c0.a.a.c(), it.next().c());
            if (Math.abs(dA2) > 45.0d && Math.abs(dA2) < 135.0d) {
                return false;
            }
        }
        Pair<com.baidu.platform.comapi.map.c0.a.d, com.baidu.platform.comapi.map.c0.a.d> pairC = this.b.c();
        com.baidu.platform.comapi.map.c0.a.d dVar = (com.baidu.platform.comapi.map.c0.a.d) pairC.first;
        com.baidu.platform.comapi.map.c0.a.d dVar2 = (com.baidu.platform.comapi.map.c0.a.d) pairC.second;
        boolean z = Math.abs(dVar.b) > ((double) this.f) && Math.abs(dVar2.b) > ((double) this.f);
        com.baidu.platform.comapi.map.c0.a.C0122a first = this.a.getFirst();
        com.baidu.platform.comapi.map.c0.a.C0122a last = this.a.getLast();
        com.baidu.platform.comapi.map.c0.a.C0122a c0122a = new com.baidu.platform.comapi.map.c0.a.C0122a(last.a, first.a);
        com.baidu.platform.comapi.map.c0.a.C0122a c0122a2 = new com.baidu.platform.comapi.map.c0.a.C0122a(last.b, first.b);
        if (dVar.b > 0.0d && dVar2.b > 0.0d) {
            com.baidu.platform.comapi.map.c0.a.d dVarC = c0122a.c();
            com.baidu.platform.comapi.map.c0.a.C0122a c0122a3 = com.baidu.platform.comapi.map.c0.a.c;
            iA = (int) com.baidu.platform.comapi.map.c0.a.d.a(dVarC, c0122a3.c());
            dA = com.baidu.platform.comapi.map.c0.a.d.a(c0122a2.c(), c0122a3.c());
        } else {
            com.baidu.platform.comapi.map.c0.a.d dVarC2 = c0122a.c();
            com.baidu.platform.comapi.map.c0.a.C0122a c0122a4 = com.baidu.platform.comapi.map.c0.a.b;
            iA = (int) com.baidu.platform.comapi.map.c0.a.d.a(dVarC2, c0122a4.c());
            dA = com.baidu.platform.comapi.map.c0.a.d.a(c0122a2.c(), c0122a4.c());
        }
        return z && (Math.abs(iA) < 40 && Math.abs((int) dA) < 40);
    }
}
