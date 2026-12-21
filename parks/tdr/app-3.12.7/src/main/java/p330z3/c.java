package p330z3;

import java.util.Queue;
import p330z3.l;

/* JADX INFO: compiled from: BaseKeyPool.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
abstract class c<T extends l> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue<T> f61272a = Q3.l.g(20);

    c() {
    }

    abstract T a();

    T b() {
        T tPoll = this.f61272a.poll();
        return tPoll == null ? (T) a() : tPoll;
    }

    public void c(T t10) {
        if (this.f61272a.size() < 20) {
            this.f61272a.offer(t10);
        }
    }
}
