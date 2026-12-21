package p264u2;

import android.graphics.Paint;
import java.util.List;
import p199p2.r;
import p251t2.d;

/* JADX INFO: compiled from: ShapeStroke.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class p implements p264u2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f54937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p251t2.b f54938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<p251t2.b> f54939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p251t2.a f54940d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f54941e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p251t2.b f54942f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f54943g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f54944h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f54945i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f54946j;

    /* JADX INFO: compiled from: ShapeStroke.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f54947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f54948b;

        static {
            int[] iArr = new int[c.values().length];
            f54948b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f54948b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f54948b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f54947a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f54947a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f54947a[b.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum b {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap a() {
            int i10 = a.f54947a[ordinal()];
            if (i10 != 1) {
                return i10 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
            }
            return Paint.Cap.BUTT;
        }
    }

    /* JADX INFO: compiled from: ShapeStroke.java */
    public enum c {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join a() {
            int i10 = a.f54948b[ordinal()];
            if (i10 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i10 == 2) {
                return Paint.Join.MITER;
            }
            if (i10 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public p(String str, p251t2.b bVar, List<p251t2.b> list, p251t2.a aVar, d dVar, p251t2.b bVar2, b bVar3, c cVar, float f10, boolean z10) {
        this.f54937a = str;
        this.f54938b = bVar;
        this.f54939c = list;
        this.f54940d = aVar;
        this.f54941e = dVar;
        this.f54942f = bVar2;
        this.f54943g = bVar3;
        this.f54944h = cVar;
        this.f54945i = f10;
        this.f54946j = z10;
    }

    @Override // p264u2.b
    public p199p2.c a(com.airbnb.lottie.a aVar, p277v2.a aVar2) {
        return new r(aVar, aVar2, this);
    }

    public b b() {
        return this.f54943g;
    }

    public p251t2.a c() {
        return this.f54940d;
    }

    public p251t2.b d() {
        return this.f54938b;
    }

    public c e() {
        return this.f54944h;
    }

    public List<p251t2.b> f() {
        return this.f54939c;
    }

    public float g() {
        return this.f54945i;
    }

    public String h() {
        return this.f54937a;
    }

    public d i() {
        return this.f54941e;
    }

    public p251t2.b j() {
        return this.f54942f;
    }

    public boolean k() {
        return this.f54946j;
    }
}
