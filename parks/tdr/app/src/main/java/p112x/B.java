package p112x;

import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p098u.O;

/* JADX INFO: compiled from: CameraRepository.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21121a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, InterfaceC1464z> f21122b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<InterfaceC1464z> f21123c = new HashSet();

    public LinkedHashSet<InterfaceC1464z> a() {
        LinkedHashSet<InterfaceC1464z> linkedHashSet;
        synchronized (this.f21121a) {
            linkedHashSet = new LinkedHashSet<>(this.f21122b.values());
        }
        return linkedHashSet;
    }

    public void b(InterfaceC1462x interfaceC1462x) throws InitializationException {
        synchronized (this.f21121a) {
            try {
                for (String str : interfaceC1462x.b()) {
                    O.a("CameraRepository", "Added camera: " + str);
                    this.f21122b.put(str, interfaceC1462x.a(str));
                }
            } catch (CameraUnavailableException e5) {
                throw new InitializationException(e5);
            }
        }
    }
}
