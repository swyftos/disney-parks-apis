package androidx.p013lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ViewModel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f19023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Closeable> f19024b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f19025c;

    public I() {
        this.f19023a = new HashMap();
        this.f19024b = new LinkedHashSet();
        this.f19025c = false;
    }

    private static void s(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    final void r() {
        this.f19025c = true;
        Map<String, Object> map = this.f19023a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator<Object> it = this.f19023a.values().iterator();
                    while (it.hasNext()) {
                        s(it.next());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Set<Closeable> set = this.f19024b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator<Closeable> it2 = this.f19024b.iterator();
                    while (it2.hasNext()) {
                        s(it2.next());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        u();
    }

    <T> T t(String str) {
        T t10;
        Map<String, Object> map = this.f19023a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t10 = (T) this.f19023a.get(str);
        }
        return t10;
    }

    <T> T v(String str, T t10) {
        Object obj;
        synchronized (this.f19023a) {
            try {
                obj = this.f19023a.get(str);
                if (obj == null) {
                    this.f19023a.put(str, t10);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            t10 = (T) obj;
        }
        if (this.f19025c) {
            s(t10);
        }
        return t10;
    }

    public I(Closeable... closeableArr) {
        this.f19023a = new HashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f19024b = linkedHashSet;
        this.f19025c = false;
        linkedHashSet.addAll(Arrays.asList(closeableArr));
    }

    protected void u() {
    }
}
