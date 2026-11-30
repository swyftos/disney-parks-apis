package com.baidu.platform.comapi.map.c0.e;

import android.util.Pair;
import android.view.MotionEvent;
import com.baidu.platform.comapi.map.c0.d;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class b {
    public com.baidu.platform.comapi.map.c0.a.C0122a a;
    public com.baidu.platform.comapi.map.c0.a.C0122a b;
    public com.baidu.platform.comapi.map.c0.a.C0122a c;
    public MotionEvent d;
    private a f;
    public d e = new d();
    private boolean g = false;

    public interface a {
        boolean a(b bVar);

        boolean a(b bVar, MotionEvent motionEvent);

        boolean b(b bVar);
    }

    public b(a aVar) {
        this.f = aVar;
    }

    private void a() {
        this.e.b();
        this.a = null;
        this.b = null;
        this.c = null;
        this.g = true;
        this.f.b(this);
    }

    private void c(MotionEvent motionEvent) {
        com.baidu.platform.comapi.map.c0.a.C0122a c0122aA = com.baidu.platform.comapi.map.c0.a.C0122a.a(motionEvent);
        com.baidu.platform.comapi.map.c0.a.C0122a c0122a = this.c;
        if (c0122a == null) {
            c0122a = c0122aA;
        }
        this.b = c0122a;
        this.c = c0122aA;
        if (this.a == null) {
            this.a = c0122aA;
        }
    }

    public void b(MotionEvent motionEvent) {
        this.d = motionEvent;
        int action = motionEvent.getAction();
        if (action == 2) {
            if (this.g) {
                a(motionEvent);
                return;
            } else {
                if (motionEvent.getPointerCount() == 2) {
                    a();
                    return;
                }
                return;
            }
        }
        if (action != 6) {
            if (action == 261) {
                if (this.g) {
                    return;
                }
                a();
                return;
            } else if (action != 262) {
                return;
            }
        }
        if (this.g) {
            b();
        }
    }

    private void a(MotionEvent motionEvent) {
        this.e.a(motionEvent);
        Pair<com.baidu.platform.comapi.map.c0.a.d, com.baidu.platform.comapi.map.c0.a.d> pairC = this.e.c();
        if (motionEvent.getPointerCount() == 2) {
            if (Math.abs(((com.baidu.platform.comapi.map.c0.a.d) pairC.first).a) > 0.0d || Math.abs(((com.baidu.platform.comapi.map.c0.a.d) pairC.first).b) > 0.0d || Math.abs(((com.baidu.platform.comapi.map.c0.a.d) pairC.second).a) > 0.0d || Math.abs(((com.baidu.platform.comapi.map.c0.a.d) pairC.second).b) > 0.0d) {
                c(motionEvent);
                this.f.a(this, motionEvent);
            }
        }
    }

    private void b() {
        this.e.a();
        this.g = false;
        this.f.a(this);
    }
}
