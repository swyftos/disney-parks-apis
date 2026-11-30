package i6;

import com.google.common.base.s;
import h6.c0;
import h6.q0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class j {
    private final b a;
    private final ArrayDeque<c0> b = new ArrayDeque<>();
    private final ArrayDeque<a> c = new ArrayDeque<>();
    private final PriorityQueue<a> d = new PriorityQueue<>();
    private int e = -1;
    private a f;

    private static final class a implements Comparable<a> {
        public long b = -9223372036854775807L;
        public final List<c0> a = new ArrayList();

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.b, aVar.b);
        }

        public void c(long j, c0 c0Var) {
            s.d(j != -9223372036854775807L);
            s.y(this.a.isEmpty());
            this.b = j;
            this.a.add(c0Var);
        }
    }

    public interface b {
        void a(long j, c0 c0Var);
    }

    public j(b bVar) {
        this.a = bVar;
    }

    private c0 c(c0 c0Var) {
        c0 c0Var2 = this.b.isEmpty() ? new c0() : this.b.pop();
        c0Var2.b0(c0Var.a());
        System.arraycopy(c0Var.f(), c0Var.g(), c0Var2.f(), 0, c0Var2.a());
        return c0Var2;
    }

    private void e(int i) {
        while (this.d.size() > i) {
            a aVar = (a) q0.i(this.d.poll());
            for (int i2 = 0; i2 < aVar.a.size(); i2++) {
                this.a.a(aVar.b, aVar.a.get(i2));
                this.b.push(aVar.a.get(i2));
            }
            aVar.a.clear();
            a aVar2 = this.f;
            if (aVar2 != null && aVar2.b == aVar.b) {
                this.f = null;
            }
            this.c.push(aVar);
        }
    }

    public void a(long j, c0 c0Var) {
        int i;
        if (j == -9223372036854775807L || (i = this.e) == 0 || (i != -1 && this.d.size() >= this.e && j < ((a) q0.i(this.d.peek())).b)) {
            this.a.a(j, c0Var);
            return;
        }
        c0 c0VarC = c(c0Var);
        a aVar = this.f;
        if (aVar != null && j == aVar.b) {
            aVar.a.add(c0VarC);
            return;
        }
        a aVar2 = this.c.isEmpty() ? new a() : this.c.pop();
        aVar2.c(j, c0VarC);
        this.d.add(aVar2);
        this.f = aVar2;
        int i2 = this.e;
        if (i2 != -1) {
            e(i2);
        }
    }

    public void b() {
        this.d.clear();
    }

    public void d() {
        e(0);
    }

    public int f() {
        return this.e;
    }

    public void g(int i) {
        s.y(i >= 0);
        this.e = i;
        e(i);
    }
}
