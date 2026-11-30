package h8;

import com.google.common.base.s;
import g8.k;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class f implements k {
    private final List<g6.a> a;

    public f(List<g6.a> list) {
        this.a = list;
    }

    @Override // g8.k
    public List<g6.a> getCues(long j) {
        return j >= 0 ? this.a : Collections.EMPTY_LIST;
    }

    @Override // g8.k
    public long getEventTime(int i) {
        s.d(i == 0);
        return 0L;
    }

    @Override // g8.k
    public int getEventTimeCount() {
        return 1;
    }

    @Override // g8.k
    public int getNextEventTimeIndex(long j) {
        return j < 0 ? 0 : -1;
    }
}
