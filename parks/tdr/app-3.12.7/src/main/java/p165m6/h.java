package p165m6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: JsonArray.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class h extends k implements Iterable<k> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<k> f47879a;

    public h() {
        this.f47879a = new ArrayList();
    }

    @Override // p165m6.k
    public int d() {
        if (this.f47879a.size() == 1) {
            return this.f47879a.get(0).d();
        }
        throw new IllegalStateException();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof h) && ((h) obj).f47879a.equals(this.f47879a);
        }
        return true;
    }

    public int hashCode() {
        return this.f47879a.hashCode();
    }

    @Override // java.lang.Iterable
    public Iterator<k> iterator() {
        return this.f47879a.iterator();
    }

    @Override // p165m6.k
    public String j() {
        if (this.f47879a.size() == 1) {
            return this.f47879a.get(0).j();
        }
        throw new IllegalStateException();
    }

    public void t(k kVar) {
        if (kVar == null) {
            kVar = l.f47880a;
        }
        this.f47879a.add(kVar);
    }

    @Override // p165m6.k
    /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
    public h a() {
        if (this.f47879a.isEmpty()) {
            return new h();
        }
        h hVar = new h(this.f47879a.size());
        Iterator<k> it = this.f47879a.iterator();
        while (it.hasNext()) {
            hVar.t(it.next().a());
        }
        return hVar;
    }

    public h(int i10) {
        this.f47879a = new ArrayList(i10);
    }
}
