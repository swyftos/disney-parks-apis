package xg;

import java.util.Queue;
import xg.l;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
abstract class c<T extends l> {
    private final Queue<T> a = ph.l.f(20);

    c() {
    }

    abstract T a();

    T b() {
        T tPoll = this.a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t) {
        if (this.a.size() < 20) {
            this.a.offer(t);
        }
    }
}
