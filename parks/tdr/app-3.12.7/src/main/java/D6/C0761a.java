package D6;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: D6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class C0761a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ReferenceQueue f1539a = new ReferenceQueue();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f1540b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: D6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public interface InterfaceC0025a {
        void a();
    }

    private C0761a() {
    }

    public static C0761a a() {
        C0761a c0761a = new C0761a();
        c0761a.b(c0761a, new Runnable() { // from class: D6.p
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = c0761a.f1539a;
        final Set set = c0761a.f1540b;
        Thread thread = new Thread(new Runnable() { // from class: D6.q
            @Override // java.lang.Runnable
            public final void run() {
                ReferenceQueue referenceQueue2 = referenceQueue;
                while (!set.isEmpty()) {
                    try {
                        ((s) referenceQueue2.remove()).a();
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }, "MlKitCleaner");
        thread.setDaemon(true);
        thread.start();
        return c0761a;
    }

    public InterfaceC0025a b(Object obj, Runnable runnable) {
        s sVar = new s(obj, this.f1539a, this.f1540b, runnable, null);
        this.f1540b.add(sVar);
        return sVar;
    }
}
