package H6;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class s extends PhantomReference implements C0181a.InterfaceC0006a {
    private final Set a;
    private final Runnable b;

    /* synthetic */ s(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, r rVar) {
        super(obj, referenceQueue);
        this.a = set;
        this.b = runnable;
    }

    @Override // H6.C0181a.InterfaceC0006a
    public final void a() {
        if (this.a.remove(this)) {
            clear();
            this.b.run();
        }
    }
}
