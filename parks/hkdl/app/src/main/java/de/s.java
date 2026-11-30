package de;

import android.graphics.Paint;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes12.dex */
public class s implements c {
    private final String a;
    private final ce.b b;
    private final List<ce.b> c;
    private final ce.a d;
    private final ce.d e;
    private final ce.b f;
    private final a g;
    private final b h;
    private final float i;
    private final boolean j;

    public enum a {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int iOrdinal = ordinal();
            if (iOrdinal != 0) {
                return iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    public enum b {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int iOrdinal = ordinal();
            if (iOrdinal == 0) {
                return Paint.Join.MITER;
            }
            if (iOrdinal == 1) {
                return Paint.Join.ROUND;
            }
            if (iOrdinal != 2) {
                return null;
            }
            return Paint.Join.BEVEL;
        }
    }

    public s(String str, ce.b bVar, List<ce.b> list, ce.a aVar, ce.d dVar, ce.b bVar2, a aVar2, b bVar3, float f, boolean z) {
        this.a = str;
        this.b = bVar;
        this.c = list;
        this.d = aVar;
        this.e = dVar;
        this.f = bVar2;
        this.g = aVar2;
        this.h = bVar3;
        this.i = f;
        this.j = z;
    }

    @Override // de.c
    public wd.c a(com.airbnb.lottie.p pVar, ud.j jVar, ee.b bVar) {
        return new wd.t(pVar, bVar, this);
    }

    public a b() {
        return this.g;
    }

    public ce.a c() {
        return this.d;
    }

    public ce.b d() {
        return this.b;
    }

    public b e() {
        return this.h;
    }

    public List<ce.b> f() {
        return this.c;
    }

    public float g() {
        return this.i;
    }

    public String h() {
        return this.a;
    }

    public ce.d i() {
        return this.e;
    }

    public ce.b j() {
        return this.f;
    }

    public boolean k() {
        return this.j;
    }
}
