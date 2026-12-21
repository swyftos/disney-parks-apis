package p300x;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Quirks.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<g0> f60007a;

    public k0(List<g0> list) {
        this.f60007a = new ArrayList(list);
    }

    public static String d(k0 k0Var) {
        ArrayList arrayList = new ArrayList();
        Iterator<g0> it = k0Var.f60007a.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getClass().getSimpleName());
        }
        return String.join(" | ", arrayList);
    }

    public boolean a(Class<? extends g0> cls) {
        Iterator<g0> it = this.f60007a.iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next().getClass())) {
                return true;
            }
        }
        return false;
    }

    public <T extends g0> T b(Class<T> cls) {
        Iterator<g0> it = this.f60007a.iterator();
        while (it.hasNext()) {
            T t10 = (T) it.next();
            if (t10.getClass() == cls) {
                return t10;
            }
        }
        return null;
    }

    public <T extends g0> List<T> c(Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        for (g0 g0Var : this.f60007a) {
            if (cls.isAssignableFrom(g0Var.getClass())) {
                arrayList.add(g0Var);
            }
        }
        return arrayList;
    }
}
