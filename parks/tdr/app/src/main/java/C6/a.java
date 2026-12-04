package C6;

import A6.b;
import C6.a.InterfaceC0003a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: PointQuadTree.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class a<T extends InterfaceC0003a> {
    private final A6.a a;
    private final int b;
    private Set<T> c;
    private List<a<T>> d;

    /* JADX INFO: renamed from: C6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PointQuadTree.java */
    public interface InterfaceC0003a {
        b b();
    }

    public a(double d, double d2, double d3, double d4) {
        this(new A6.a(d, d2, d3, d4));
    }

    private void c(double d, double d2, T t) {
        List<a<T>> list = this.d;
        if (list == null) {
            if (this.c == null) {
                this.c = new LinkedHashSet();
            }
            this.c.add(t);
            if (this.c.size() <= 50 || this.b >= 40) {
                return;
            }
            f();
            return;
        }
        A6.a aVar = this.a;
        if (d2 < aVar.f) {
            if (d < aVar.e) {
                list.get(0).c(d, d2, t);
                return;
            } else {
                list.get(1).c(d, d2, t);
                return;
            }
        }
        if (d < aVar.e) {
            list.get(2).c(d, d2, t);
        } else {
            list.get(3).c(d, d2, t);
        }
    }

    private void e(A6.a aVar, Collection<T> collection) {
        if (this.a.e(aVar)) {
            List<a<T>> list = this.d;
            if (list != null) {
                Iterator<a<T>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().e(aVar, collection);
                }
            } else if (this.c != null) {
                if (aVar.b(this.a)) {
                    collection.addAll(this.c);
                    return;
                }
                for (T t : this.c) {
                    if (aVar.c(t.b())) {
                        collection.add(t);
                    }
                }
            }
        }
    }

    private void f() {
        ArrayList arrayList = new ArrayList(4);
        this.d = arrayList;
        A6.a aVar = this.a;
        arrayList.add(new a(aVar.a, aVar.e, aVar.b, aVar.f, this.b + 1));
        List<a<T>> list = this.d;
        A6.a aVar2 = this.a;
        list.add(new a<>(aVar2.e, aVar2.c, aVar2.b, aVar2.f, this.b + 1));
        List<a<T>> list2 = this.d;
        A6.a aVar3 = this.a;
        list2.add(new a<>(aVar3.a, aVar3.e, aVar3.f, aVar3.d, this.b + 1));
        List<a<T>> list3 = this.d;
        A6.a aVar4 = this.a;
        list3.add(new a<>(aVar4.e, aVar4.c, aVar4.f, aVar4.d, this.b + 1));
        Set<T> set = this.c;
        this.c = null;
        for (T t : set) {
            c(t.b().a, t.b().b, t);
        }
    }

    public void a(T t) {
        b bVarB = t.b();
        if (this.a.a(bVarB.a, bVarB.b)) {
            c(bVarB.a, bVarB.b, t);
        }
    }

    public void b() {
        this.d = null;
        Set<T> set = this.c;
        if (set != null) {
            set.clear();
        }
    }

    public Collection<T> d(A6.a aVar) {
        ArrayList arrayList = new ArrayList();
        e(aVar, arrayList);
        return arrayList;
    }

    public a(A6.a aVar) {
        this(aVar, 0);
    }

    private a(double d, double d2, double d3, double d4, int i) {
        this(new A6.a(d, d2, d3, d4), i);
    }

    private a(A6.a aVar, int i) {
        this.d = null;
        this.a = aVar;
        this.b = i;
    }
}
