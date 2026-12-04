package H6;

import java.lang.ref.ReferenceQueue;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: H6.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class C0181a {
    private final ReferenceQueue a = new ReferenceQueue();
    private final Set b = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: H6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
    public interface InterfaceC0006a {
        void a();
    }

    private C0181a() {
    }

    public static C0181a a() {
        C0181a c0181a = new C0181a();
        c0181a.b(c0181a, new Runnable() { // from class: H6.p
            @Override // java.lang.Runnable
            public final void run() {
            }
        });
        final ReferenceQueue referenceQueue = c0181a.a;
        final Set set = c0181a.b;
        Thread thread = new Thread(new Runnable() { // from class: H6.q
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
        return c0181a;
    }

    public InterfaceC0006a b(Object obj, Runnable runnable) {
        s sVar = new s(obj, this.a, this.b, runnable, null);
        this.b.add(sVar);
        return sVar;
    }
}
