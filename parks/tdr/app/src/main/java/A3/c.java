package A3;

import A3.l;
import java.util.Queue;

/* JADX INFO: compiled from: BaseKeyPool.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
abstract class c<T extends l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f92a = R3.l.g(20);

    c() {
    }

    abstract T a();

    T b() {
        T tPoll = this.f92a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t5) {
        if (this.f92a.size() < 20) {
            this.f92a.offer(t5);
        }
    }
}
