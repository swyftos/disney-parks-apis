package C5;

import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.C0819m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.F0;
import com.google.firebase.analytics.connector.internal.f;
import com.google.firebase.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public class b implements C5.a {
    private static volatile C5.a c;

    @VisibleForTesting
    final S4.a a;

    @VisibleForTesting
    final Map b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
    class a implements C5.a.InterfaceC0002a {
        final /* synthetic */ String a;

        a(String str) {
            this.a = str;
        }
    }

    b(S4.a aVar) {
        C0819m.l(aVar);
        this.a = aVar;
        this.b = new ConcurrentHashMap();
    }

    public static C5.a h(e eVar, Context context, p001a6.d dVar) {
        C0819m.l(eVar);
        C0819m.l(context);
        C0819m.l(dVar);
        C0819m.l(context.getApplicationContext());
        if (c == null) {
            synchronized (b.class) {
                try {
                    if (c == null) {
                        Bundle bundle = new Bundle(1);
                        if (eVar.t()) {
                            dVar.c(com.google.firebase.b.class, new Executor() { // from class: C5.c
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new p001a6.b() { // from class: C5.d
                                @Override // p001a6.b
                                public final void a(p001a6.a aVar) {
                                    b.i(aVar);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", eVar.s());
                        }
                        c = new b(F0.t(context, null, null, null, bundle).q());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    static /* synthetic */ void i(p001a6.a aVar) {
        boolean z = ((com.google.firebase.b) aVar.a()).a;
        synchronized (b.class) {
            ((b) C0819m.l(c)).a.i(z);
        }
    }

    private final boolean j(String str) {
        return (str.isEmpty() || !this.b.containsKey(str) || this.b.get(str) == null) ? false : true;
    }

    @Override // C5.a
    public void a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.b.i(str) && com.google.firebase.analytics.connector.internal.b.g(str2, bundle) && com.google.firebase.analytics.connector.internal.b.e(str, str2, bundle)) {
            com.google.firebase.analytics.connector.internal.b.d(str, str2, bundle);
            this.a.e(str, str2, bundle);
        }
    }

    @Override // C5.a
    public void b(String str, String str2, Object obj) {
        if (com.google.firebase.analytics.connector.internal.b.i(str) && com.google.firebase.analytics.connector.internal.b.j(str, str2)) {
            this.a.h(str, str2, obj);
        }
    }

    @Override // C5.a
    public C5.a.InterfaceC0002a c(String str, C5.a.b bVar) {
        Object fVar;
        C0819m.l(bVar);
        if (!com.google.firebase.analytics.connector.internal.b.i(str) || j(str)) {
            return null;
        }
        S4.a aVar = this.a;
        if ("fiam".equals(str)) {
            fVar = new com.google.firebase.analytics.connector.internal.d(aVar, bVar);
        } else {
            fVar = ("crash".equals(str) || "clx".equals(str)) ? new f(aVar, bVar) : null;
        }
        if (fVar == null) {
            return null;
        }
        this.b.put(str, fVar);
        return new a(str);
    }

    @Override // C5.a
    public void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        if (str2 == null || com.google.firebase.analytics.connector.internal.b.g(str2, bundle)) {
            this.a.a(str, str2, bundle);
        }
    }

    @Override // C5.a
    public Map<String, Object> d(boolean z) {
        return this.a.d(null, null, z);
    }

    @Override // C5.a
    public void e(C5.a.c cVar) {
        if (com.google.firebase.analytics.connector.internal.b.f(cVar)) {
            this.a.g(com.google.firebase.analytics.connector.internal.b.a(cVar));
        }
    }

    @Override // C5.a
    public int f(String str) {
        return this.a.c(str);
    }

    @Override // C5.a
    public List<C5.a.c> g(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        Iterator<Bundle> it = this.a.b(str, str2).iterator();
        while (it.hasNext()) {
            arrayList.add(com.google.firebase.analytics.connector.internal.b.b(it.next()));
        }
        return arrayList;
    }
}
