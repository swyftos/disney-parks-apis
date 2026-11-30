package g8;

import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public abstract class q extends k6.g implements k {
    private k e;
    private long f;

    @Override // k6.g, k6.a
    public void c() {
        super.c();
        this.e = null;
    }

    @Override // g8.k
    public List<g6.a> getCues(long j) {
        return ((k) com.google.common.base.s.s(this.e)).getCues(j - this.f);
    }

    @Override // g8.k
    public long getEventTime(int i) {
        return ((k) com.google.common.base.s.s(this.e)).getEventTime(i) + this.f;
    }

    @Override // g8.k
    public int getEventTimeCount() {
        return ((k) com.google.common.base.s.s(this.e)).getEventTimeCount();
    }

    @Override // g8.k
    public int getNextEventTimeIndex(long j) {
        return ((k) com.google.common.base.s.s(this.e)).getNextEventTimeIndex(j - this.f);
    }

    public void o(long j, k kVar, long j2) {
        this.b = j;
        this.e = kVar;
        if (j2 != Long.MAX_VALUE) {
            j = j2;
        }
        this.f = j;
    }
}
