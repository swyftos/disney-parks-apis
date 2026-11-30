package com.disney.wdpro.park;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.disney.wdpro.park.monitor.LocationUpdateWorker;
import com.disney.wdpro.park.workmanager.DownLoadFileWorker;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Singleton
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/park/k6;", "Landroidx/work/w0;", "Lcom/disney/wdpro/park/monitor/f;", "locationDelegate", "Lb40/a;", "adapter", "Lcom/disney/wdpro/park/util/h;", "fileUtils", "<init>", "(Lcom/disney/wdpro/park/monitor/f;Lb40/a;Lcom/disney/wdpro/park/util/h;)V", "Landroid/content/Context;", "appContext", "", "workerClassName", "Landroidx/work/WorkerParameters;", "workerParameters", "Landroidx/work/z;", "a", "(Landroid/content/Context;Ljava/lang/String;Landroidx/work/WorkerParameters;)Landroidx/work/z;", "Lcom/disney/wdpro/park/monitor/f;", "Lb40/a;", "Lcom/disney/wdpro/park/util/h;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class k6 extends androidx.work.w0 {
    public static final int $stable = 8;

    @NotNull
    private final b40.a adapter;

    @NotNull
    private final com.disney.wdpro.dash.couchbase.h fileUtils;

    @NotNull
    private final com.disney.wdpro.park.monitor.f locationDelegate;

    @Inject
    public k6(@NotNull com.disney.wdpro.park.monitor.f fVar, @NotNull b40.a aVar, @NotNull com.disney.wdpro.dash.couchbase.h hVar) {
        Intrinsics.checkNotNullParameter(fVar, "locationDelegate");
        Intrinsics.checkNotNullParameter(aVar, "adapter");
        Intrinsics.checkNotNullParameter(hVar, "fileUtils");
        this.locationDelegate = fVar;
        this.adapter = aVar;
        this.fileUtils = hVar;
    }

    @Nullable
    public androidx.work.z a(@NotNull Context appContext, @NotNull String workerClassName, @NotNull WorkerParameters workerParameters) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(workerParameters, "workerParameters");
        if (Intrinsics.areEqual(workerClassName, LocationUpdateWorker.class.getName())) {
            return new LocationUpdateWorker(appContext, workerParameters, this.locationDelegate);
        }
        if (Intrinsics.areEqual(workerClassName, DownLoadFileWorker.class.getName())) {
            return new DownLoadFileWorker(appContext, workerParameters, this.adapter, this.fileUtils);
        }
        return null;
    }
}
