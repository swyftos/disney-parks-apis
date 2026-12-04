package p106v2;

import p082q2.c;
import p082q2.s;
import p101u2.b;

/* JADX INFO: compiled from: ShapeTrimPath.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class q implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f20379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f20380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f20381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f20382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f20383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f20384f;

    /* JADX INFO: compiled from: ShapeTrimPath.java */
    public enum a {
        SIMULTANEOUSLY,
        INDIVIDUALLY;

        public static a a(int i5) {
            if (i5 == 1) {
                return SIMULTANEOUSLY;
            }
            if (i5 == 2) {
                return INDIVIDUALLY;
            }
            throw new IllegalArgumentException("Unknown trim path type " + i5);
        }
    }

    public q(String str, a aVar, b bVar, b bVar2, b bVar3, boolean z4) {
        this.f20379a = str;
        this.f20380b = aVar;
        this.f20381c = bVar;
        this.f20382d = bVar2;
        this.f20383e = bVar3;
        this.f20384f = z4;
    }

    @Override // p106v2.b
    public c a(com.airbnb.lottie.a aVar, p110w2.a aVar2) {
        return new s(aVar2, this);
    }

    public b b() {
        return this.f20382d;
    }

    public String c() {
        return this.f20379a;
    }

    public b d() {
        return this.f20383e;
    }

    public b e() {
        return this.f20381c;
    }

    public a f() {
        return this.f20380b;
    }

    public boolean g() {
        return this.f20384f;
    }

    public String toString() {
        return "Trim Path: {start: " + this.f20381c + ", end: " + this.f20382d + ", offset: " + this.f20383e + "}";
    }
}
