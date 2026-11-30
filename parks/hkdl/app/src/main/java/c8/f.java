package c8;

import b8.k;
import com.google.common.base.p;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class f implements k {
    private final List<y5.a> a;

    public f(List<y5.a> list) {
        this.a = list;
    }

    @Override // b8.k
    public long b(int i) {
        p.d(i == 0);
        return 0L;
    }

    @Override // b8.k
    public int c() {
        return 1;
    }

    @Override // b8.k
    public int d(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // b8.k
    public List<y5.a> e(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }
}
