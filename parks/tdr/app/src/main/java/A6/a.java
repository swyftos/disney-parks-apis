package A6;

/* JADX INFO: compiled from: Bounds.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;

    public a(double d, double d2, double d3, double d4) {
        this.a = d;
        this.b = d3;
        this.c = d2;
        this.d = d4;
        this.e = (d + d2) / 2.0d;
        this.f = (d3 + d4) / 2.0d;
    }

    public boolean a(double d, double d2) {
        return this.a <= d && d <= this.c && this.b <= d2 && d2 <= this.d;
    }

    public boolean b(a aVar) {
        return aVar.a >= this.a && aVar.c <= this.c && aVar.b >= this.b && aVar.d <= this.d;
    }

    public boolean c(b bVar) {
        return a(bVar.a, bVar.b);
    }

    public boolean d(double d, double d2, double d3, double d4) {
        return d < this.c && this.a < d2 && d3 < this.d && this.b < d4;
    }

    public boolean e(a aVar) {
        return d(aVar.a, aVar.c, aVar.b, aVar.d);
    }
}
