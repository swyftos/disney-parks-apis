package p332z5;

import X5.a;
import X5.d;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.common.internal.C2608m;
import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.measurement.F0;
import com.google.firebase.analytics.connector.internal.f;
import com.google.firebase.e;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public class b implements p332z5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile p332z5.a f61314c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @VisibleForTesting
    final R4.a f61315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @VisibleForTesting
    final Map f61316b;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.1.0 */
    class a implements p332z5.a.InterfaceC0595a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f61317a;

        a(String str) {
            this.f61317a = str;
        }
    }

    b(R4.a aVar) {
        C2608m.l(aVar);
        this.f61315a = aVar;
        this.f61316b = new ConcurrentHashMap();
    }

    public static p332z5.a d(e eVar, Context context, d dVar) {
        C2608m.l(eVar);
        C2608m.l(context);
        C2608m.l(dVar);
        C2608m.l(context.getApplicationContext());
        if (f61314c == null) {
            synchronized (b.class) {
                try {
                    if (f61314c == null) {
                        Bundle bundle = new Bundle(1);
                        if (eVar.t()) {
                            dVar.c(com.google.firebase.b.class, new Executor() { // from class: z5.c
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new X5.b() { // from class: z5.d
                                @Override // X5.b
                                public final void a(a aVar) {
                                    b.e(aVar);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", eVar.s());
                        }
                        f61314c = new b(F0.t(context, null, null, null, bundle).q());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f61314c;
    }

    static /* synthetic */ void e(X5.a aVar) {
        boolean z10 = ((com.google.firebase.b) aVar.a()).f31760a;
        synchronized (b.class) {
            ((b) C2608m.l(f61314c)).f61315a.d(z10);
        }
    }

    private final boolean f(String str) {
        return (str.isEmpty() || !this.f61316b.containsKey(str) || this.f61316b.get(str) == null) ? false : true;
    }

    @Override // p332z5.a
    public void a(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.b.f(str) && com.google.firebase.analytics.connector.internal.b.d(str2, bundle) && com.google.firebase.analytics.connector.internal.b.c(str, str2, bundle)) {
            com.google.firebase.analytics.connector.internal.b.b(str, str2, bundle);
            this.f61315a.a(str, str2, bundle);
        }
    }

    @Override // p332z5.a
    public void b(String str, String str2, Object obj) {
        if (com.google.firebase.analytics.connector.internal.b.f(str) && com.google.firebase.analytics.connector.internal.b.g(str, str2)) {
            this.f61315a.c(str, str2, obj);
        }
    }

    @Override // p332z5.a
    public p332z5.a.InterfaceC0595a c(String str, z5.a.b bVar) {
        Object fVar;
        C2608m.l(bVar);
        if (!com.google.firebase.analytics.connector.internal.b.f(str) || f(str)) {
            return null;
        }
        R4.a aVar = this.f61315a;
        if ("fiam".equals(str)) {
            fVar = new com.google.firebase.analytics.connector.internal.d(aVar, bVar);
        } else {
            fVar = ("crash".equals(str) || "clx".equals(str)) ? new f(aVar, bVar) : null;
        }
        if (fVar == null) {
            return null;
        }
        this.f61316b.put(str, fVar);
        return new a(str);
    }
}
