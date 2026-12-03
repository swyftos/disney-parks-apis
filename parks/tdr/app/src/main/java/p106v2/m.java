package p106v2;

import android.graphics.Path;
import p082q2.c;
import p082q2.g;
import p101u2.a;
import p101u2.d;

/* JADX INFO: compiled from: ShapeFill.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f20346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f20347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f20348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f20349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f20350e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f20351f;

    public m(String str, boolean z4, Path.FillType fillType, a aVar, d dVar, boolean z5) {
        this.f20348c = str;
        this.f20346a = z4;
        this.f20347b = fillType;
        this.f20349d = aVar;
        this.f20350e = dVar;
        this.f20351f = z5;
    }

    @Override // p106v2.b
    public c a(com.airbnb.lottie.a aVar, p110w2.a aVar2) {
        return new g(aVar, aVar2, this);
    }

    public a b() {
        return this.f20349d;
    }

    public Path.FillType c() {
        return this.f20347b;
    }

    public String d() {
        return this.f20348c;
    }

    public d e() {
        return this.f20350e;
    }

    public boolean f() {
        return this.f20351f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f20346a + '}';
    }
}
