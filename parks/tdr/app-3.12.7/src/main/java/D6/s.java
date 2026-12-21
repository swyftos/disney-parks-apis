package D6;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class s extends PhantomReference implements C0761a.InterfaceC0025a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f1602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f1603b;

    /* synthetic */ s(Object obj, ReferenceQueue referenceQueue, Set set, Runnable runnable, r rVar) {
        super(obj, referenceQueue);
        this.f1602a = set;
        this.f1603b = runnable;
    }

    @Override // D6.C0761a.InterfaceC0025a
    public final void a() {
        if (this.f1602a.remove(this)) {
            clear();
            this.f1603b.run();
        }
    }
}
