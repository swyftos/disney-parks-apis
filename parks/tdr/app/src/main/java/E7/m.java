package E7;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import jp.tokyodisneyresort.portalapp.exceptions.OfflineException;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import qb.D;
import qb.w;

/* JADX INFO: compiled from: NetworkStateInterceptor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"LE7/m;", "Lqb/w;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lqb/w$a;", "chain", "Lqb/D;", "a", "(Lqb/w$a;)Lqb/D;", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class m implements w {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    public m(Context context) {
        t.f(context, "context");
        this.context = context;
    }

    public D a(w.a chain) throws OfflineException {
        NetworkInfo activeNetworkInfo;
        t.f(chain, "chain");
        Object systemService = this.context.getSystemService("connectivity");
        ConnectivityManager connectivityManager = systemService instanceof ConnectivityManager ? (ConnectivityManager) systemService : null;
        if ((connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null) == null || !((activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.isConnected())) {
            throw new OfflineException();
        }
        return chain.b(chain.request());
    }
}
