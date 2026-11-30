package fb0;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: hkdl-dex\classes17.dex */
public final class c {
    private static final Map l = new HashMap();
    private final Context a;
    private final w0 b;
    private final Intent g;
    private final eb0.q k;
    private final List d = new ArrayList();
    private final Set e = new HashSet();
    private final Object f = new Object();
    private final IBinder.DeathRecipient i = new IBinder.DeathRecipient() { // from class: fb0.y0
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            c.a(this.a);
        }
    };
    private final AtomicInteger j = new AtomicInteger(0);
    private final String c = "SplitInstallService";
    private final WeakReference h = new WeakReference(null);

    public c(Context context, w0 w0Var, String str, Intent intent, eb0.q qVar, b bVar) {
        this.a = context;
        this.b = w0Var;
        this.g = intent;
        this.k = qVar;
    }

    public static /* synthetic */ void a(c cVar) {
        cVar.b.c("reportBinderDeath", new Object[0]);
        b bVar = (b) cVar.h.get();
        if (bVar != null) {
            cVar.b.c("calling onBinderDied", new Object[0]);
            bVar.zza();
        } else {
            cVar.b.c("%s : Binder has died.", cVar.c);
            Iterator it = cVar.d.iterator();
            while (it.hasNext()) {
                ((x0) it.next()).a(cVar.b());
            }
            cVar.d.clear();
        }
        synchronized (cVar.f) {
            cVar.c();
        }
    }

    private final RemoteException b() {
        return new RemoteException(String.valueOf(this.c).concat(" : Binder has died."));
    }

    private final void c() {
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((TaskCompletionSource) it.next()).trySetException(b());
        }
        this.e.clear();
    }
}
