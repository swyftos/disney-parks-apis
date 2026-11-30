package a6;

import com.google.common.base.p;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f719a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayDeque<e0> f720b = new ArrayDeque<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ArrayDeque<a> f721c = new ArrayDeque<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PriorityQueue<a> f722d = new PriorityQueue<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f723e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a f724f;

    private static final class a implements Comparable<a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f726b = -9223372036854775807L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<e0> f725a = new ArrayList();

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f726b, aVar.f726b);
        }

        public void c(long j6, e0 e0Var) {
            p.d(j6 != -9223372036854775807L);
            p.y(this.f725a.isEmpty());
            this.f726b = j6;
            this.f725a.add(e0Var);
        }
    }

    public interface b {
        void a(long j6, e0 e0Var);
    }

    public j(b bVar) {
        this.f719a = bVar;
    }

    private e0 c(e0 e0Var) {
        e0 e0Var2 = this.f720b.isEmpty() ? new e0() : this.f720b.pop();
        e0Var2.b0(e0Var.a());
        System.arraycopy(e0Var.f(), e0Var.g(), e0Var2.f(), 0, e0Var2.a());
        return e0Var2;
    }

    private void e(int i6) {
        while (this.f722d.size() > i6) {
            a aVar = (a) t0.i(this.f722d.poll());
            for (int i7 = 0; i7 < aVar.f725a.size(); i7++) {
                this.f719a.a(aVar.f726b, aVar.f725a.get(i7));
                this.f720b.push(aVar.f725a.get(i7));
            }
            aVar.f725a.clear();
            a aVar2 = this.f724f;
            if (aVar2 != null && aVar2.f726b == aVar.f726b) {
                this.f724f = null;
            }
            this.f721c.push(aVar);
        }
    }

    public void a(long j6, e0 e0Var) {
        int i6;
        if (j6 == -9223372036854775807L || (i6 = this.f723e) == 0 || (i6 != -1 && this.f722d.size() >= this.f723e && j6 < ((a) t0.i(this.f722d.peek())).f726b)) {
            this.f719a.a(j6, e0Var);
            return;
        }
        e0 e0VarC = c(e0Var);
        a aVar = this.f724f;
        if (aVar != null && j6 == aVar.f726b) {
            aVar.f725a.add(e0VarC);
            return;
        }
        a aVar2 = this.f721c.isEmpty() ? new a() : this.f721c.pop();
        aVar2.c(j6, e0VarC);
        this.f722d.add(aVar2);
        this.f724f = aVar2;
        int i7 = this.f723e;
        if (i7 != -1) {
            e(i7);
        }
    }

    public void b() {
        this.f722d.clear();
    }

    public void d() {
        e(0);
    }

    public int f() {
        return this.f723e;
    }

    public void g(int i6) {
        p.y(i6 >= 0);
        this.f723e = i6;
        e(i6);
    }
}
