package P0;

import N0.C0574a;
import N0.G;
import java.util.ArrayList;

/* JADX INFO: compiled from: BaseDataSource.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f3621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<o> f3622b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f3623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private g f3624d;

    protected a(boolean z4) {
        this.f3621a = z4;
    }

    @Override // P0.d
    public final void d(o oVar) {
        C0574a.e(oVar);
        if (this.f3622b.contains(oVar)) {
            return;
        }
        this.f3622b.add(oVar);
        this.f3623c++;
    }

    protected final void p(int i5) {
        g gVar = (g) G.h(this.f3624d);
        for (int i6 = 0; i6 < this.f3623c; i6++) {
            this.f3622b.get(i6).g(this, gVar, this.f3621a, i5);
        }
    }

    protected final void q() {
        g gVar = (g) G.h(this.f3624d);
        for (int i5 = 0; i5 < this.f3623c; i5++) {
            this.f3622b.get(i5).e(this, gVar, this.f3621a);
        }
        this.f3624d = null;
    }

    protected final void r(g gVar) {
        for (int i5 = 0; i5 < this.f3623c; i5++) {
            this.f3622b.get(i5).d(this, gVar, this.f3621a);
        }
    }

    protected final void s(g gVar) {
        this.f3624d = gVar;
        for (int i5 = 0; i5 < this.f3623c; i5++) {
            this.f3622b.get(i5).f(this, gVar, this.f3621a);
        }
    }
}
