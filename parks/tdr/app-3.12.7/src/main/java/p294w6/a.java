package p294w6;

/* JADX INFO: compiled from: Bounds.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f57990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f57991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f57992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f57993d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f57994e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f57995f;

    public a(double d10, double d11, double d12, double d13) {
        this.f57990a = d10;
        this.f57991b = d12;
        this.f57992c = d11;
        this.f57993d = d13;
        this.f57994e = (d10 + d11) / 2.0d;
        this.f57995f = (d12 + d13) / 2.0d;
    }

    public boolean a(double d10, double d11) {
        return this.f57990a <= d10 && d10 <= this.f57992c && this.f57991b <= d11 && d11 <= this.f57993d;
    }

    public boolean b(a aVar) {
        return aVar.f57990a >= this.f57990a && aVar.f57992c <= this.f57992c && aVar.f57991b >= this.f57991b && aVar.f57993d <= this.f57993d;
    }

    public boolean c(b bVar) {
        return a(bVar.f57996a, bVar.f57997b);
    }

    public boolean d(double d10, double d11, double d12, double d13) {
        return d10 < this.f57992c && this.f57990a < d11 && d12 < this.f57993d && this.f57991b < d13;
    }

    public boolean e(a aVar) {
        return d(aVar.f57990a, aVar.f57992c, aVar.f57991b, aVar.f57993d);
    }
}
