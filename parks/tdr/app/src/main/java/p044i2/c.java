package p044i2;

import java.util.ArrayList;
import java.util.List;
import p049j2.d;
import p059l2.p;

/* JADX INFO: compiled from: ConstraintController.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class c<T> implements p039h2.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f17670a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f17671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private d<T> f17672c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private a f17673d;

    /* JADX INFO: compiled from: ConstraintController.java */
    public interface a {
        void a(List<String> list);

        void b(List<String> list);
    }

    c(d<T> dVar) {
        this.f17672c = dVar;
    }

    private void h(a aVar, T t5) {
        if (this.f17670a.isEmpty() || aVar == null) {
            return;
        }
        if (t5 == null || c(t5)) {
            aVar.b(this.f17670a);
        } else {
            aVar.a(this.f17670a);
        }
    }

    @Override // p039h2.a
    public void a(T t5) {
        this.f17671b = t5;
        h(this.f17673d, t5);
    }

    abstract boolean b(p pVar);

    abstract boolean c(T t5);

    public boolean d(String str) {
        T t5 = this.f17671b;
        return t5 != null && c(t5) && this.f17670a.contains(str);
    }

    public void e(Iterable<p> iterable) {
        this.f17670a.clear();
        for (p pVar : iterable) {
            if (b(pVar)) {
                this.f17670a.add(pVar.f18075a);
            }
        }
        if (this.f17670a.isEmpty()) {
            this.f17672c.c(this);
        } else {
            this.f17672c.a(this);
        }
        h(this.f17673d, this.f17671b);
    }

    public void f() {
        if (this.f17670a.isEmpty()) {
            return;
        }
        this.f17670a.clear();
        this.f17672c.c(this);
    }

    public void g(a aVar) {
        if (this.f17673d != aVar) {
            this.f17673d = aVar;
            h(aVar, this.f17671b);
        }
    }
}
