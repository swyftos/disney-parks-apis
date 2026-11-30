package androidx.work;

/* JADX INFO: loaded from: aulani-dex\classes3.dex */
public class SystemClock implements Clock {
    @Override // androidx.work.Clock
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
