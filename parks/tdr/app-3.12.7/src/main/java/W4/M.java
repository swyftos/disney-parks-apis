package W4;

import android.app.Activity;
import com.google.android.gms.common.api.internal.InterfaceC2577g;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class M extends LifecycleCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f12679b;

    private M(InterfaceC2577g interfaceC2577g) {
        super(interfaceC2577g);
        this.f12679b = new ArrayList();
        this.f26412a.a("TaskOnStopCallback", this);
    }

    public static M l(Activity activity) {
        M m10;
        InterfaceC2577g interfaceC2577gC = LifecycleCallback.c(activity);
        synchronized (interfaceC2577gC) {
            try {
                m10 = (M) interfaceC2577gC.e("TaskOnStopCallback", M.class);
                if (m10 == null) {
                    m10 = new M(interfaceC2577gC);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return m10;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        synchronized (this.f12679b) {
            try {
                Iterator it = this.f12679b.iterator();
                while (it.hasNext()) {
                    H h10 = (H) ((WeakReference) it.next()).get();
                    if (h10 != null) {
                        h10.c();
                    }
                }
                this.f12679b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void m(H h10) {
        synchronized (this.f12679b) {
            this.f12679b.add(new WeakReference(h10));
        }
    }
}
