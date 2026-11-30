package com.disney.wdpro.park.monitor;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.z;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/park/monitor/LocationUpdateWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "Lcom/disney/wdpro/park/monitor/f;", "locationUpdateDelegate", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/disney/wdpro/park/monitor/f;)V", "Landroidx/work/z$a;", "doWork", "()Landroidx/work/z$a;", "Lcom/disney/wdpro/park/monitor/f;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LocationUpdateWorker extends Worker {
    public static final int $stable = 8;

    @NotNull
    private final f locationUpdateDelegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Inject
    public LocationUpdateWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters, @NotNull f fVar) {
        super(context, workerParameters);
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParams");
        Intrinsics.checkNotNullParameter(fVar, "locationUpdateDelegate");
        this.locationUpdateDelegate = fVar;
    }

    @NotNull
    public z.a doWork() {
        f.e(this.locationUpdateDelegate, true, false, false, 4, null);
        z.a aVarD = z.a.d();
        Intrinsics.checkNotNullExpressionValue(aVarD, "success(...)");
        return aVarD;
    }
}
