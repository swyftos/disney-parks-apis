package i40;

import android.content.Context;
import androidx.lifecycle.m0;
import androidx.work.b0;
import androidx.work.d0;
import androidx.work.e;
import androidx.work.f;
import androidx.work.k0;
import androidx.work.l;
import androidx.work.m;
import androidx.work.s0;
import androidx.work.t0;
import com.disney.wdpro.park.k6;
import com.disney.wdpro.park.monitor.LocationUpdateWorker;
import com.disney.wdpro.park.workmanager.DownLoadFileWorker;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0015"}, d2 = {"Li40/a;", "", "Landroid/content/Context;", "context", "Lcom/disney/wdpro/park/k6;", "parkWorkerFactory", "<init>", "(Landroid/content/Context;Lcom/disney/wdpro/park/k6;)V", "", "b", "()V", "c", "", "url", "Landroidx/lifecycle/m0;", "Landroidx/work/s0;", "a", "(Ljava/lang/String;)Landroidx/lifecycle/m0;", "Landroid/content/Context;", "Lcom/disney/wdpro/park/k6;", "Companion", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private static final String DOWNLOAD_FILE_BACKGROUND_TASK = "DownloadFileBackgroundTask";

    @NotNull
    private static final String LOCATION_UPDATE_BACKGROUND_TASK = "LocationUpdateBackgroundTask";
    private static final long LOCATION_UPDATE_BACKGROUND_TASK_INTERVAL = 12;

    @NotNull
    private final Context context;

    @NotNull
    private final k6 parkWorkerFactory;
    public static final int $stable = 8;

    @Inject
    public a(@NotNull Context context, @NotNull k6 k6Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(k6Var, "parkWorkerFactory");
        this.context = context;
        this.parkWorkerFactory = k6Var;
    }

    private final void b() {
        t0.a.a(this.context).g(LOCATION_UPDATE_BACKGROUND_TASK, l.KEEP, new k0.a(LocationUpdateWorker.class, LOCATION_UPDATE_BACKGROUND_TASK_INTERVAL, TimeUnit.HOURS).j(new e.a().b(b0.CONNECTED).a()).b());
    }

    @NotNull
    public final m0<s0> a(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        d0.a aVarJ = new d0.a(DownLoadFileWorker.class).j(new e.a().b(b0.CONNECTED).a());
        f.a aVar = new f.a();
        aVar.i("url", url);
        aVarJ.m(aVar.a());
        d0 d0VarB = aVarJ.b();
        t0.a aVar2 = t0.a;
        aVar2.a(this.context).h(DOWNLOAD_FILE_BACKGROUND_TASK, m.KEEP, d0VarB);
        return aVar2.a(this.context).l(d0VarB.a());
    }

    public final void c() {
        b();
    }
}
