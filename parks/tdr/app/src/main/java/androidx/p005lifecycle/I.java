package androidx.p005lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: ViewModel.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<String, Object> f9671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Closeable> f9672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f9673c;

    public I() {
        this.f9671a = new HashMap();
        this.f9672b = new LinkedHashSet();
        this.f9673c = false;
    }

    private static void s(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e5) {
                throw new RuntimeException(e5);
            }
        }
    }

    final void r() {
        this.f9673c = true;
        Map<String, Object> map = this.f9671a;
        if (map != null) {
            synchronized (map) {
                try {
                    Iterator<Object> it = this.f9671a.values().iterator();
                    while (it.hasNext()) {
                        s(it.next());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        Set<Closeable> set = this.f9672b;
        if (set != null) {
            synchronized (set) {
                try {
                    Iterator<Closeable> it2 = this.f9672b.iterator();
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
        T t5;
        Map<String, Object> map = this.f9671a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t5 = (T) this.f9671a.get(str);
        }
        return t5;
    }

    <T> T v(String str, T t5) {
        Object obj;
        synchronized (this.f9671a) {
            try {
                obj = this.f9671a.get(str);
                if (obj == null) {
                    this.f9671a.put(str, t5);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            t5 = (T) obj;
        }
        if (this.f9673c) {
            s(t5);
        }
        return t5;
    }

    public I(Closeable... closeableArr) {
        this.f9671a = new HashMap();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f9672b = linkedHashSet;
        this.f9673c = false;
        linkedHashSet.addAll(Arrays.asList(closeableArr));
    }

    protected void u() {
    }
}
