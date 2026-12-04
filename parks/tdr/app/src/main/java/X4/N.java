package X4;

import android.app.Activity;
import com.google.android.gms.common.api.internal.InterfaceC0788g;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class N extends LifecycleCallback {
    private final List b;

    private N(InterfaceC0788g interfaceC0788g) {
        super(interfaceC0788g);
        this.b = new ArrayList();
        this.a.b("TaskOnStopCallback", this);
    }

    public static N l(Activity activity) {
        N n;
        InterfaceC0788g interfaceC0788gC = LifecycleCallback.c(activity);
        synchronized (interfaceC0788gC) {
            try {
                n = (N) interfaceC0788gC.c("TaskOnStopCallback", N.class);
                if (n == null) {
                    n = new N(interfaceC0788gC);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return n;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        synchronized (this.b) {
            try {
                Iterator it = this.b.iterator();
                while (it.hasNext()) {
                    I i = (I) ((WeakReference) it.next()).get();
                    if (i != null) {
                        i.c();
                    }
                }
                this.b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(I i) {
        synchronized (this.b) {
            this.b.add(new WeakReference(i));
        }
    }
}
