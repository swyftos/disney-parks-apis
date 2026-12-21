package L3;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p291w3.j;

/* JADX INFO: compiled from: ResourceDecoderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f5349a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, List<a<?, ?>>> f5350b = new HashMap();

    /* JADX INFO: compiled from: ResourceDecoderRegistry.java */
    private static class a<T, R> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<T> f5351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Class<R> f5352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final j<T, R> f5353c;

        public a(Class<T> cls, Class<R> cls2, j<T, R> jVar) {
            this.f5351a = cls;
            this.f5352b = cls2;
            this.f5353c = jVar;
        }

        public boolean a(Class<?> cls, Class<?> cls2) {
            return this.f5351a.isAssignableFrom(cls) && cls2.isAssignableFrom(this.f5352b);
        }
    }

    private synchronized List<a<?, ?>> c(String str) {
        List<a<?, ?>> arrayList;
        try {
            if (!this.f5349a.contains(str)) {
                this.f5349a.add(str);
            }
            arrayList = this.f5350b.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.f5350b.put(str, arrayList);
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
        Iterator<String> it = this.f5349a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f5350b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2)) {
                        arrayList.add(aVar.f5353c);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized <T, R> List<Class<R>> d(Class<T> cls, Class<R> cls2) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<String> it = this.f5349a.iterator();
        while (it.hasNext()) {
            List<a<?, ?>> list = this.f5350b.get(it.next());
            if (list != null) {
                for (a<?, ?> aVar : list) {
                    if (aVar.a(cls, cls2) && !arrayList.contains(aVar.f5352b)) {
                        arrayList.add(aVar.f5352b);
                    }
                }
            }
        }
        return arrayList;
    }

    public synchronized void e(List<String> list) {
        try {
            ArrayList<String> arrayList = new ArrayList(this.f5349a);
            this.f5349a.clear();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                this.f5349a.add(it.next());
            }
            for (String str : arrayList) {
                if (!list.contains(str)) {
                    this.f5349a.add(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
