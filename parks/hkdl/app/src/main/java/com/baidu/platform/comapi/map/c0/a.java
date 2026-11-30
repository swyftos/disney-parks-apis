package com.baidu.platform.comapi.map.c0;

import android.view.MotionEvent;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class a {
    public static final C0122a a = new C0122a(new b(0.0d, 0.0d), new b(1.0d, 0.0d));
    public static final C0122a b = new C0122a(new b(0.0d, 0.0d), new b(0.0d, 1.0d));
    public static final C0122a c = new C0122a(new b(0.0d, 1.0d), new b(0.0d, 0.0d));

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.c0.a$a, reason: collision with other inner class name */
    public static class C0122a {
        public b a;
        public b b;

        public C0122a(b bVar, b bVar2) {
            this.a = bVar;
            this.b = bVar2;
        }

        public b a() {
            b bVar = this.a;
            double d = bVar.a;
            b bVar2 = this.b;
            return new b((d + bVar2.a) / 2.0d, (bVar.b + bVar2.b) / 2.0d);
        }

        public double b() {
            b bVar = this.a;
            double d = bVar.a;
            b bVar2 = this.b;
            double d2 = d - bVar2.a;
            double d3 = bVar.b - bVar2.b;
            return Math.sqrt((d2 * d2) + (d3 * d3));
        }

        public d c() {
            b bVar = this.b;
            double d = bVar.a;
            b bVar2 = this.a;
            return new d(d - bVar2.a, bVar.b - bVar2.b);
        }

        public String toString() {
            return C0122a.class.getSimpleName() + "  a : " + this.a.toString() + " b : " + this.b.toString();
        }

        public static C0122a a(MotionEvent motionEvent) {
            return new C0122a(new b(motionEvent.getX(0), motionEvent.getY(0)), new b(motionEvent.getX(1), motionEvent.getY(1)));
        }
    }

    public static class b {
        public double a;
        public double b;

        public b(double d, double d2) {
            this.a = d;
            this.b = d2;
        }

        public String toString() {
            return b.class.getSimpleName() + " x : " + this.a + " y : " + this.b;
        }
    }

    public static class c {
        public final double a;
        public final double b;
        public final d c;

        public c(C0122a c0122a, C0122a c0122a2) {
            this.c = new d(c0122a.a(), c0122a2.a());
            this.b = c0122a2.b() / c0122a.b();
            this.a = d.a(c0122a.c(), c0122a2.c());
        }

        public String toString() {
            return c.class.getSimpleName() + " rotate : " + this.a + " scale : " + (this.b * 100.0d) + " move : " + this.c.toString();
        }
    }

    public static class d {
        public double a;
        public double b;

        public d(double d, double d2) {
            this.a = d;
            this.b = d2;
        }

        public static double a(d dVar, d dVar2) {
            double dAtan2 = Math.atan2(dVar.b, dVar.a) - Math.atan2(dVar2.b, dVar2.a);
            if (dAtan2 > 3.141592653589793d) {
                dAtan2 -= 6.283185307179586d;
            } else if (dAtan2 < -3.141592653589793d) {
                dAtan2 += 6.283185307179586d;
            }
            return (dAtan2 * 180.0d) / 3.141592653589793d;
        }

        public String toString() {
            return d.class.getSimpleName() + " x : " + this.a + " y : " + this.b;
        }

        public d(b bVar, b bVar2) {
            this.a = bVar2.a - bVar.a;
            this.b = bVar2.b - bVar.b;
        }
    }
}
