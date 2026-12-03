package M3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p116x3.j;

/* JADX INFO: compiled from: ResourceDecoderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f3026a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f3027b = new HashMap();

    /* JADX INFO: compiled from: ResourceDecoderRegistry.java */
    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f3028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f3029b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final j<T, R> f3030c;

        public a(Class<T> cls, Class<R> cls2, j<T, R> jVar) {
            this.f3028a = cls;
            this.f3029b = cls2;
            this.f3030c = jVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f3028a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f3029b);
        }
    }

    private synchronized List<a<?, ?>> c(String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f3026a.contains(str)) {
                this.f3026a.add(str);
            }
            arrayList = this.f3027b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f3027b.put(str, arrayList);
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized <T, R> void a(String str, j<T, R> jVar, Class<T> cls, Class<R> cls2) {
        c(str).add(new a<>(cls, cls2, jVar));
    }

    public synchronized <T, R> List<j<T, R>> b(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f3026a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f3027b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f3030c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f3026a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f3027b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f3029b)) {
                        arrayList.add(aVar.f3029b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f3026a);
            this.f3026a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f3026a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f3026a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
