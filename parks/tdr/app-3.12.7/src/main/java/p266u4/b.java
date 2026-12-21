package p266u4;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzft;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@VisibleForTesting
public final class b extends d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static List<Runnable> f55006h = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f55007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Set<Object> f55008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f55009g;

    @VisibleForTesting
    public b(zzbv zzbvVar) {
        super(zzbvVar);
        this.f55008f = new HashSet();
    }

    public static void c() {
        synchronized (b.class) {
            try {
                List<Runnable> list = f55006h;
                if (list != null) {
                    Iterator<Runnable> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().run();
                    }
                    f55006h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(boolean z10) {
        this.f55009g = z10;
    }

    public final void d() {
        zzft zzftVarZzq = a().zzq();
        zzftVarZzq.zzf();
        if (zzftVarZzq.zze()) {
            b(zzftVarZzq.zzc());
        }
        zzftVarZzq.zzf();
        this.f55007e = true;
    }
}
