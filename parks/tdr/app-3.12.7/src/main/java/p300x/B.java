package p300x;

import androidx.camera.core.CameraUnavailableException;
import androidx.camera.core.InitializationException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p261u.O;

/* JADX INFO: compiled from: CameraRepository.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f59916a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, InterfaceC5677z> f59917b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set<InterfaceC5677z> f59918c = new HashSet();

    public LinkedHashSet<InterfaceC5677z> a() {
        LinkedHashSet<InterfaceC5677z> linkedHashSet;
        synchronized (this.f59916a) {
            linkedHashSet = new LinkedHashSet<>(this.f59917b.values());
        }
        return linkedHashSet;
    }

    public void b(InterfaceC5675x interfaceC5675x) throws InitializationException {
        synchronized (this.f59916a) {
            try {
                for (String str : interfaceC5675x.b()) {
                    O.a("CameraRepository", "Added camera: " + str);
                    this.f59917b.put(str, interfaceC5675x.a(str));
                }
            } catch (CameraUnavailableException e10) {
                throw new InitializationException(e10);
            }
        }
    }
}
