package p039cb;

import Ta.m;
import Xa.H0;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlinx.coroutines.internal.MainDispatcherFactory;
import p144kotlin.Metadata;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcb/q;", "", "<init>", "()V", "LXa/H0;", "a", "()LXa/H0;", "b", "LXa/H0;", "dispatcher", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f23307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final H0 dispatcher;

    static {
        q qVar = new q();
        f23307a = qVar;
        C.f("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = qVar.a();
    }

    private q() {
    }

    private final H0 a() {
        Object next;
        H0 h0E;
        try {
            List listQ = m.Q(m.g(ServiceLoader.load(MainDispatcherFactory.class, MainDispatcherFactory.class.getClassLoader()).iterator()));
            Iterator it = listQ.iterator();
            if (it.hasNext()) {
                next = it.next();
                if (it.hasNext()) {
                    int iC = ((MainDispatcherFactory) next).c();
                    do {
                        Object next2 = it.next();
                        int iC2 = ((MainDispatcherFactory) next2).c();
                        if (iC < iC2) {
                            next = next2;
                            iC = iC2;
                        }
                    } while (it.hasNext());
                }
            } else {
                next = null;
            }
            MainDispatcherFactory mainDispatcherFactory = (MainDispatcherFactory) next;
            if (mainDispatcherFactory != null && (h0E = r.e(mainDispatcherFactory, listQ)) != null) {
                return h0E;
            }
            r.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            r.b(th, null, 2, null);
            return null;
        }
    }
}
