package p112x;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtendedCameraConfigProviderStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f21149a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Object, InterfaceC1459u> f21150b = new HashMap();

    public static InterfaceC1459u a(Object obj) {
        InterfaceC1459u interfaceC1459u;
        synchronized (f21149a) {
            interfaceC1459u = f21150b.get(obj);
        }
        return interfaceC1459u == null ? InterfaceC1459u.f21280a : interfaceC1459u;
    }
}
