package ke;

import android.graphics.Paint;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes24.dex */
public class s implements c {
    private final String a;
    private final je.b b;
    private final List<je.b> c;
    private final je.a d;
    private final je.d e;
    private final je.b f;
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

    public s(String str, je.b bVar, List<je.b> list, je.a aVar, je.d dVar, je.b bVar2, a aVar2, b bVar3, float f, boolean z) {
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

    @Override // ke.c
    public de.c a(com.airbnb.lottie.p pVar, be.j jVar, le.b bVar) {
        return new de.t(pVar, bVar, this);
    }

    public a b() {
        return this.g;
    }

    public je.a c() {
        return this.d;
    }

    public je.b d() {
        return this.b;
    }

    public b e() {
        return this.h;
    }

    public List<je.b> f() {
        return this.c;
    }

    public float g() {
        return this.i;
    }

    public String h() {
        return this.a;
    }

    public je.d i() {
        return this.e;
    }

    public je.b j() {
        return this.f;
    }

    public boolean k() {
        return this.j;
    }
}
