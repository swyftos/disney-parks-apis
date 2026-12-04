package C1;

import B1.k;
import N0.C0574a;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CeaSubtitle.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class f implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<M0.a> f374a;

    public f(List<M0.a> list) {
        this.f374a = list;
    }

    @Override // B1.k
    public int a(long j5) {
        return j5 < 0 ? 0 : -1;
    }

    @Override // B1.k
    public List<M0.a> b(long j5) {
        return j5 >= 0 ? this.f374a : Collections.EMPTY_LIST;
    }

    @Override // B1.k
    public long g(int i5) {
        C0574a.a(i5 == 0);
        return 0L;
    }

    @Override // B1.k
    public int i() {
        return 1;
    }
}
