package c6;

import java.util.ArrayList;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public abstract class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f10858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<d0> f10859b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private k f10861d;

    protected b(boolean z6) {
        this.f10858a = z6;
    }

    @Override // c6.g
    public final void addTransferListener(d0 d0Var) {
        com.google.common.base.p.s(d0Var);
        if (this.f10859b.contains(d0Var)) {
            return;
        }
        this.f10859b.add(d0Var);
        this.f10860c++;
    }

    protected final void q(int i6) {
        k kVar = (k) t0.i(this.f10861d);
        for (int i7 = 0; i7 < this.f10860c; i7++) {
            this.f10859b.get(i7).e(this, kVar, this.f10858a, i6);
        }
    }

    protected final void r() {
        k kVar = (k) t0.i(this.f10861d);
        for (int i6 = 0; i6 < this.f10860c; i6++) {
            this.f10859b.get(i6).d(this, kVar, this.f10858a);
        }
        this.f10861d = null;
    }

    protected final void s(k kVar) {
        for (int i6 = 0; i6 < this.f10860c; i6++) {
            this.f10859b.get(i6).c(this, kVar, this.f10858a);
        }
    }

    protected final void t(k kVar) {
        this.f10861d = kVar;
        for (int i6 = 0; i6 < this.f10860c; i6++) {
            this.f10859b.get(i6).i(this, kVar, this.f10858a);
        }
    }
}
