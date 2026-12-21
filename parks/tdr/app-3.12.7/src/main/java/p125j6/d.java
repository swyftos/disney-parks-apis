package p125j6;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: GlobalLibraryVersionRegistrar.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile d f37600b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set<f> f37601a = new HashSet();

    d() {
    }

    public static d a() {
        d dVar;
        d dVar2 = f37600b;
        if (dVar2 != null) {
            return dVar2;
        }
        synchronized (d.class) {
            try {
                dVar = f37600b;
                if (dVar == null) {
                    dVar = new d();
                    f37600b = dVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    Set<f> b() {
        Set<f> setUnmodifiableSet;
        synchronized (this.f37601a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.f37601a);
        }
        return setUnmodifiableSet;
    }
}
