package p264u2;

import android.graphics.Path;
import p199p2.c;
import p199p2.g;
import p251t2.a;
import p251t2.d;

/* JADX INFO: compiled from: ShapeFill.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f54924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Path.FillType f54925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f54926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f54927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f54928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f54929f;

    public m(String str, boolean z10, Path.FillType fillType, a aVar, d dVar, boolean z11) {
        this.f54926c = str;
        this.f54924a = z10;
        this.f54925b = fillType;
        this.f54927d = aVar;
        this.f54928e = dVar;
        this.f54929f = z11;
    }

    @Override // p264u2.b
    public c a(com.airbnb.lottie.a aVar, p277v2.a aVar2) {
        return new g(aVar, aVar2, this);
    }

    public a b() {
        return this.f54927d;
    }

    public Path.FillType c() {
        return this.f54925b;
    }

    public String d() {
        return this.f54926c;
    }

    public d e() {
        return this.f54928e;
    }

    public boolean f() {
        return this.f54929f;
    }

    public String toString() {
        return "ShapeFill{color=, fillEnabled=" + this.f54924a + '}';
    }
}
