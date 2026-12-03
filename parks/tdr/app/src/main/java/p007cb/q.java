package p007cb;

import Ta.m;
import Xa.F0;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;
import kotlinx.coroutines.internal.MainDispatcherFactory;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;

/* JADX INFO: compiled from: MainDispatchers.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcb/q;", "", "<init>", "()V", "LXa/F0;", "a", "()LXa/F0;", "b", "LXa/F0;", "dispatcher", "kotlinx-coroutines-core"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public final class q {
    public static final q a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final F0 dispatcher;

    static {
        q qVar = new q();
        a = qVar;
        C.f("kotlinx.coroutines.fast.service.loader", true);
        dispatcher = qVar.a();
    }

    private q() {
    }

    private final F0 a() {
        Object next;
        F0 f0E;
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
            if (mainDispatcherFactory != null && (f0E = r.e(mainDispatcherFactory, listQ)) != null) {
                return f0E;
            }
            r.b(null, null, 3, null);
            return null;
        } catch (Throwable th) {
            r.b(th, null, 2, null);
            return null;
        }
    }
}
