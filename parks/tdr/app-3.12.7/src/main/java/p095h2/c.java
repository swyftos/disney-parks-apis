package p095h2;

import java.util.ArrayList;
import java.util.List;
import p108i2.d;
import p134k2.p;

/* JADX INFO: compiled from: ConstraintController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class c<T> implements p082g2.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f33833a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f33834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d<T> f33835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f33836d;

    /* JADX INFO: compiled from: ConstraintController.java */
    public interface a {
        void a(List<String> list);

        void b(List<String> list);
    }

    c(d<T> dVar) {
        this.f33835c = dVar;
    }

    private void h(a aVar, T t10) {
        if (this.f33833a.isEmpty() || aVar == null) {
            return;
        }
        if (t10 == null || c(t10)) {
            aVar.b(this.f33833a);
        } else {
            aVar.a(this.f33833a);
        }
    }

    @Override // p082g2.a
    public void a(T t10) {
        this.f33834b = t10;
        h(this.f33836d, t10);
    }

    abstract boolean b(p pVar);

    abstract boolean c(T t10);

    public boolean d(String str) {
        T t10 = this.f33834b;
        return t10 != null && c(t10) && this.f33833a.contains(str);
    }

    public void e(Iterable<p> iterable) {
        this.f33833a.clear();
        for (p pVar : iterable) {
            if (b(pVar)) {
                this.f33833a.add(pVar.f47037a);
            }
        }
        if (this.f33833a.isEmpty()) {
            this.f33835c.c(this);
        } else {
            this.f33835c.a(this);
        }
        h(this.f33836d, this.f33834b);
    }

    public void f() {
        if (this.f33833a.isEmpty()) {
            return;
        }
        this.f33833a.clear();
        this.f33835c.c(this);
    }

    public void g(a aVar) {
        if (this.f33836d != aVar) {
            this.f33836d = aVar;
            h(aVar, this.f33834b);
        }
    }
}
