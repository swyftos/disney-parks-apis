package p320y6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p294w6.b;
import p320y6.a.InterfaceC0583a;

/* JADX INFO: compiled from: PointQuadTree.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class a<T extends InterfaceC0583a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p294w6.a f60937a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f60938b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set<T> f60939c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<a<T>> f60940d;

    /* JADX INFO: renamed from: y6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PointQuadTree.java */
    public interface InterfaceC0583a {
        b b();
    }

    public a(double d10, double d11, double d12, double d13) {
        this(new p294w6.a(d10, d11, d12, d13));
    }

    private void c(double d10, double d11, T t10) {
        List<a<T>> list = this.f60940d;
        if (list == null) {
            if (this.f60939c == null) {
                this.f60939c = new LinkedHashSet();
            }
            this.f60939c.add(t10);
            if (this.f60939c.size() <= 50 || this.f60938b >= 40) {
                return;
            }
            f();
            return;
        }
        p294w6.a aVar = this.f60937a;
        if (d11 < aVar.f57995f) {
            if (d10 < aVar.f57994e) {
                list.get(0).c(d10, d11, t10);
                return;
            } else {
                list.get(1).c(d10, d11, t10);
                return;
            }
        }
        if (d10 < aVar.f57994e) {
            list.get(2).c(d10, d11, t10);
        } else {
            list.get(3).c(d10, d11, t10);
        }
    }

    private void e(p294w6.a aVar, Collection<T> collection) {
        if (this.f60937a.e(aVar)) {
            List<a<T>> list = this.f60940d;
            if (list != null) {
                Iterator<a<T>> it = list.iterator();
                while (it.hasNext()) {
                    it.next().e(aVar, collection);
                }
            } else if (this.f60939c != null) {
                if (aVar.b(this.f60937a)) {
                    collection.addAll(this.f60939c);
                    return;
                }
                for (T t10 : this.f60939c) {
                    if (aVar.c(t10.b())) {
                        collection.add(t10);
                    }
                }
            }
        }
    }

    private void f() {
        ArrayList arrayList = new ArrayList(4);
        this.f60940d = arrayList;
        p294w6.a aVar = this.f60937a;
        arrayList.add(new a(aVar.f57990a, aVar.f57994e, aVar.f57991b, aVar.f57995f, this.f60938b + 1));
        List<a<T>> list = this.f60940d;
        p294w6.a aVar2 = this.f60937a;
        list.add(new a<>(aVar2.f57994e, aVar2.f57992c, aVar2.f57991b, aVar2.f57995f, this.f60938b + 1));
        List<a<T>> list2 = this.f60940d;
        p294w6.a aVar3 = this.f60937a;
        list2.add(new a<>(aVar3.f57990a, aVar3.f57994e, aVar3.f57995f, aVar3.f57993d, this.f60938b + 1));
        List<a<T>> list3 = this.f60940d;
        p294w6.a aVar4 = this.f60937a;
        list3.add(new a<>(aVar4.f57994e, aVar4.f57992c, aVar4.f57995f, aVar4.f57993d, this.f60938b + 1));
        Set<T> set = this.f60939c;
        this.f60939c = null;
        for (T t10 : set) {
            c(t10.b().f57996a, t10.b().f57997b, t10);
        }
    }

    public void a(T t10) {
        b bVarB = t10.b();
        if (this.f60937a.a(bVarB.f57996a, bVarB.f57997b)) {
            c(bVarB.f57996a, bVarB.f57997b, t10);
        }
    }

    public void b() {
        this.f60940d = null;
        Set<T> set = this.f60939c;
        if (set != null) {
            set.clear();
        }
    }

    public Collection<T> d(p294w6.a aVar) {
        ArrayList arrayList = new ArrayList();
        e(aVar, arrayList);
        return arrayList;
    }

    public a(p294w6.a aVar) {
        this(aVar, 0);
    }

    private a(double d10, double d11, double d12, double d13, int i10) {
        this(new p294w6.a(d10, d11, d12, d13), i10);
    }

    private a(p294w6.a aVar, int i10) {
        this.f60940d = null;
        this.f60937a = aVar;
        this.f60938b = i10;
    }
}
