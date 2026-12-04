package p062v4;

import com.google.android.gms.common.util.VisibleForTesting;
import com.google.android.gms.internal.gtm.zzbv;
import com.google.android.gms.internal.gtm.zzft;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-analytics-impl@@17.0.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@VisibleForTesting
public final class b extends d {
    private static List<Runnable> h = new ArrayList();
    private boolean e;
    private Set<Object> f;
    private boolean g;

    @VisibleForTesting
    public b(zzbv zzbvVar) {
        super(zzbvVar);
        this.f = new HashSet();
    }

    public static void c() {
        synchronized (b.class) {
            try {
                List<Runnable> list = h;
                if (list != null) {
                    Iterator<Runnable> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().run();
                    }
                    h = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void b(boolean z) {
        this.g = z;
    }

    public final void d() {
        zzft zzftVarZzq = a().zzq();
        zzftVarZzq.zzf();
        if (zzftVarZzq.zze()) {
            b(zzftVarZzq.zzc());
        }
        zzftVarZzq.zzf();
        this.e = true;
    }
}
