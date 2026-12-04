package com.bumptech.glide.load.data;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DataRewinderRegistry.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e.a<?> f15645b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, e.a<?>> f15646a = new HashMap();

    /* JADX INFO: compiled from: DataRewinderRegistry.java */
    class a implements e.a<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.data.e.a
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.e.a
        public e<Object> b(Object obj) {
            return new b(obj);
        }
    }

    public synchronized <T> e<T> a(T t5) {
        e.a<?> aVar;
        try {
            R3.k.d(t5);
            aVar = this.f15646a.get(t5.getClass());
            if (aVar == null) {
                for (e.a<?> aVar2 : this.f15646a.values()) {
                    if (aVar2.a().isAssignableFrom(t5.getClass())) {
                        aVar = aVar2;
                        break;
                    }
                }
            }
            if (aVar == null) {
                aVar = f15645b;
            }
        } catch (Throwable th) {
            throw th;
        }
        return (e<T>) aVar.b(t5);
    }

    public synchronized void b(e.a<?> aVar) {
        this.f15646a.put(aVar.a(), aVar);
    }

    /* JADX INFO: compiled from: DataRewinderRegistry.java */
    private static final class b implements e<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f15647a;

        b(Object obj) {
            this.f15647a = obj;
        }

        @Override // com.bumptech.glide.load.data.e
        public Object a() {
            return this.f15647a;
        }

        @Override // com.bumptech.glide.load.data.e
        public void b() {
        }
    }
}
