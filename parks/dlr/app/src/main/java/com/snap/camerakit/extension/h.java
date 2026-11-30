package com.snap.camerakit.extension;

import com.snap.camerakit.internal.hx;
import com.snap.camerakit.internal.o5;
import com.snap.camerakit.internal.vc0;
import com.snap.camerakit.internal.y7;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
public final class h implements Extension.Registry {
    public final ConcurrentHashMap a = new ConcurrentHashMap();

    public static final void a(h hVar, String str, Extension extension) {
        boolean zIsEmpty;
        vc0.j(hVar, "this$0");
        vc0.j(str, "$identifier");
        vc0.j(extension, "$extension");
        List list = y7.a;
        o5 o5Var = (o5) hVar.a.get(str);
        if (o5Var != null) {
            ReentrantLock reentrantLock = (ReentrantLock) o5Var.a;
            List list2 = (List) o5Var.b;
            List list3 = (List) o5Var.c;
            reentrantLock.lock();
            try {
                if (list2.remove(extension)) {
                    list = list3;
                }
                zIsEmpty = list2.isEmpty();
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        } else {
            zIsEmpty = false;
        }
        if (zIsEmpty) {
            hVar.a.remove(str);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((hx) it.next()).a(extension);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005c A[Catch: all -> 0x0058, TryCatch #0 {all -> 0x0058, blocks: (B:5:0x0023, B:6:0x002d, B:8:0x0033, B:10:0x0040, B:12:0x004c, B:17:0x0060, B:16:0x005c), top: B:27:0x0023 }] */
    @Override // com.snap.camerakit.extension.Extension.Registry
    public final Extension.Point extend(Object obj, String str, Extension.Transformer transformer) {
        Object value;
        vc0.j(obj, "extendable");
        vc0.j(str, "identifier");
        o5 o5Var = (o5) this.a.get(str);
        if (o5Var != null) {
            ReentrantLock reentrantLock = (ReentrantLock) o5Var.a;
            List<Extension> list = (List) o5Var.b;
            List list2 = (List) o5Var.c;
            reentrantLock.lock();
            try {
                Extension.Point pointJust = Extension.Point.INSTANCE.just(obj);
                for (Extension extension : list) {
                    vc0.g(extension, "null cannot be cast to non-null type com.snap.camerakit.extension.Extension<T of com.snap.camerakit.extension.SimpleRegistry.extend$lambda$8$lambda$7>");
                    if (transformer != null) {
                        value = transformer.invoke(pointJust.getValue(), extension);
                        if (value instanceof Closeable) {
                            list2.add(new f(extension, (Closeable) value));
                        }
                        if (value == null) {
                            value = pointJust.getValue();
                        }
                    } else {
                        value = pointJust.getValue();
                    }
                    Extension.Point pointExtend = extension.extend(value);
                    AtomicReference atomicReference = new AtomicReference(pointExtend);
                    list2.add(new d(extension, atomicReference));
                    pointJust = new e(pointExtend, pointJust, atomicReference);
                }
                reentrantLock.unlock();
                if (pointJust != null) {
                    return pointJust;
                }
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        return Extension.Point.INSTANCE.just(obj);
    }

    @Override // com.snap.camerakit.extension.Extension.Registry
    public final Closeable register(final Extension extension, final String str) {
        Object objPutIfAbsent;
        vc0.j(extension, "extension");
        vc0.j(str, "identifier");
        ConcurrentHashMap concurrentHashMap = this.a;
        Object o5Var = concurrentHashMap.get(str);
        if (o5Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(str, (o5Var = new o5(new ReentrantLock(), new ArrayList(), new ArrayList())))) != null) {
            o5Var = objPutIfAbsent;
        }
        o5 o5Var2 = (o5) o5Var;
        ReentrantLock reentrantLock = (ReentrantLock) o5Var2.a;
        List list = (List) o5Var2.b;
        reentrantLock.lock();
        try {
            list.add(extension);
            return new Closeable() { // from class: com.snap.camerakit.extension.g
                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() {
                    h.a(this.a, str, extension);
                }
            };
        } finally {
            reentrantLock.unlock();
        }
    }
}
