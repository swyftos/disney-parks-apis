package p112x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Quirks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<g0> f21212a;

    public k0(List<g0> list) {
        this.f21212a = new ArrayList(list);
    }

    public static String d(k0 k0Var) {
        ArrayList arrayList = new ArrayList();
        Iterator<g0> it = k0Var.f21212a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    public boolean a(Class<? extends g0> cls) {
        Iterator<g0> it = this.f21212a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next().getClass())) {
                return true;
            }
        }
        return false;
    }

    public <T extends g0> T b(Class<T> cls) {
        Iterator<g0> it = this.f21212a.iterator();
        while (it.hasNext()) {
            T t5 = (T) it.next();
            if (t5.getClass() == cls) {
                return t5;
            }
        }
        return null;
    }

    public <T extends g0> List<T> c(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (g0 g0Var : this.f21212a) {
            if (cls.isAssignableFrom(g0Var.getClass())) {
                arrayList.add(g0Var);
            }
        }
        return arrayList;
    }
}
