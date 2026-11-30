package ah;

import ah.l;
import java.util.Queue;

/* JADX INFO: loaded from: classes13.dex */
abstract class c<T extends l> {
    private final Queue<T> a = sh.l.f(20);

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
