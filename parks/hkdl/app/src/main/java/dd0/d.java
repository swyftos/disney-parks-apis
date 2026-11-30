package dd0;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class d {
    static final c a = new a();
    private static final Logger b = Logger.getLogger(d.class.getName());
    private static final ConcurrentHashMap<Integer, j> c = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, j> d = new ConcurrentHashMap<>();
    private static final Set<Integer> e = dd0.a.a();
    private static final Set<String> f = n.a();

    static class a implements c {
        a() {
        }

        @Override // dd0.c
        public InputStream a(String str) {
            return d.class.getResourceAsStream(str);
        }
    }

    private d() {
    }

    static <T> j a(T t, ConcurrentHashMap<T, j> concurrentHashMap, String str, c cVar) {
        j jVar = concurrentHashMap.get(t);
        if (jVar != null) {
            return jVar;
        }
        String str2 = str + "_" + t;
        List<j> listB = b(str2, cVar);
        if (listB.size() > 1) {
            b.log(Level.WARNING, "more than one metadata in file " + str2);
        }
        j jVar2 = listB.get(0);
        j jVarPutIfAbsent = concurrentHashMap.putIfAbsent(t, jVar2);
        return jVarPutIfAbsent != null ? jVarPutIfAbsent : jVar2;
    }

    private static List<j> b(String str, c cVar) {
        InputStream inputStreamA = cVar.a(str);
        if (inputStreamA == null) {
            throw new IllegalStateException("missing metadata: " + str);
        }
        List<j> listB = c(inputStreamA).b();
        if (listB.size() != 0) {
            return listB;
        }
        throw new IllegalStateException("empty metadata: " + str);
    }

    private static k c(InputStream inputStream) throws Throwable {
        ObjectInputStream objectInputStream = null;
        try {
            try {
                ObjectInputStream objectInputStream2 = new ObjectInputStream(inputStream);
                try {
                    k kVar = new k();
                    try {
                        kVar.readExternal(objectInputStream2);
                        try {
                            objectInputStream2.close();
                            return kVar;
                        } catch (IOException e2) {
                            b.log(Level.WARNING, "error closing input stream (ignored)", (Throwable) e2);
                            return kVar;
                        }
                    } catch (IOException e3) {
                        throw new RuntimeException("cannot load/parse metadata", e3);
                    }
                } catch (Throwable th) {
                    th = th;
                    objectInputStream = objectInputStream2;
                    try {
                        if (objectInputStream != null) {
                            objectInputStream.close();
                        } else {
                            inputStream.close();
                        }
                    } catch (IOException e4) {
                        b.log(Level.WARNING, "error closing input stream (ignored)", (Throwable) e4);
                    }
                    throw th;
                }
            } catch (IOException e5) {
                throw new RuntimeException("cannot load/parse metadata", e5);
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
