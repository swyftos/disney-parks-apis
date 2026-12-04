package p106v2;

import android.graphics.Paint;
import java.util.List;
import p082q2.r;
import p101u2.d;

/* JADX INFO: compiled from: ShapeStroke.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class p implements p106v2.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p101u2.b f20360b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<p101u2.b> f20361c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p101u2.a f20362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f20363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p101u2.b f20364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final b f20365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c f20366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f20367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f20368j;

    /* JADX INFO: compiled from: ShapeStroke.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20369a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f20370b;

        static {
            int[] iArr = new int[c.values().length];
            f20370b = iArr;
            try {
                iArr[c.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20370b[c.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20370b[c.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[b.values().length];
            f20369a = iArr2;
            try {
                iArr2[b.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20369a[b.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20369a[b.UNKNOWN.ordinal()] = 3;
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
            int i5 = a.f20369a[ordinal()];
            if (i5 != 1) {
                return i5 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND;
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
            int i5 = a.f20370b[ordinal()];
            if (i5 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i5 == 2) {
                return Paint.Join.MITER;
            }
            if (i5 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    public p(String str, p101u2.b bVar, List<p101u2.b> list, p101u2.a aVar, d dVar, p101u2.b bVar2, b bVar3, c cVar, float f5, boolean z4) {
        this.f20359a = str;
        this.f20360b = bVar;
        this.f20361c = list;
        this.f20362d = aVar;
        this.f20363e = dVar;
        this.f20364f = bVar2;
        this.f20365g = bVar3;
        this.f20366h = cVar;
        this.f20367i = f5;
        this.f20368j = z4;
    }

    @Override // p106v2.b
    public p082q2.c a(com.airbnb.lottie.a aVar, p110w2.a aVar2) {
        return new r(aVar, aVar2, this);
    }

    public b b() {
        return this.f20365g;
    }

    public p101u2.a c() {
        return this.f20362d;
    }

    public p101u2.b d() {
        return this.f20360b;
    }

    public c e() {
        return this.f20366h;
    }

    public List<p101u2.b> f() {
        return this.f20361c;
    }

    public float g() {
        return this.f20367i;
    }

    public String h() {
        return this.f20359a;
    }

    public d i() {
        return this.f20363e;
    }

    public p101u2.b j() {
        return this.f20364f;
    }

    public boolean k() {
        return this.f20368j;
    }
}
