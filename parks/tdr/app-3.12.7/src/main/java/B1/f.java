package B1;

import A1.k;
import M0.C1466a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CeaSubtitle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<L0.a> f534a;

    public f(List<L0.a> list) {
        this.f534a = list;
    }

    @Override // A1.k
    public int a(long j10) {
        return j10 < 0 ? 0 : -1;
    }

    @Override // A1.k
    public List<L0.a> b(long j10) {
        return j10 >= 0 ? this.f534a : Collections.EMPTY_LIST;
    }

    @Override // A1.k
    public long g(int i10) {
        C1466a.a(i10 == 0);
        return 0L;
    }

    @Override // A1.k
    public int i() {
        return 1;
    }
}
