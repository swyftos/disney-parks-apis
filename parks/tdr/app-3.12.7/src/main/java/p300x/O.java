package p300x;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: ExtendedCameraConfigProviderStore.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f59944a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Object, InterfaceC5672u> f59945b = new HashMap();

    public static InterfaceC5672u a(Object obj) {
        InterfaceC5672u interfaceC5672u;
        synchronized (f59944a) {
            interfaceC5672u = f59945b.get(obj);
        }
        return interfaceC5672u == null ? InterfaceC5672u.f60075a : interfaceC5672u;
    }
}
