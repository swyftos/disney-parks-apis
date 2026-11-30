package com.disney.hkdlcore.domain;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.data.datasource.RemoteMaintenanceDataSource;
import java.util.Timer;
import java.util.TimerTask;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import ln0.d0;
import ln0.k;
import ln0.s0;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Singleton
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0006R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000eR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\nR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lcom/disney/hkdlcore/domain/MaintenanceUseCase;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/hkdlcore/data/datasource/RemoteMaintenanceDataSource;", "remoteMaintenanceDataSource", "<init>", "(Lcom/disney/hkdlcore/data/datasource/RemoteMaintenanceDataSource;)V", "Lcom/disney/hkdlcore/data/datasource/RemoteMaintenanceDataSource;", "Lln0/d0;", C4Constants.LogDomain.DEFAULT, "_isCommerceMaintenance", "Lln0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "isCommerceMaintenance", "Lkotlinx/coroutines/flow/StateFlow;", "()Lkotlinx/coroutines/flow/StateFlow;", "_isFulfillmentMaintenance", "isFulfillmentMaintenance", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MaintenanceUseCase {
    public static final int $stable = 8;
    private final d0<Boolean> _isCommerceMaintenance;
    private final d0<Boolean> _isFulfillmentMaintenance;
    private final StateFlow<Boolean> isCommerceMaintenance;
    private final StateFlow<Boolean> isFulfillmentMaintenance;
    private final RemoteMaintenanceDataSource remoteMaintenanceDataSource;

    @Inject
    public MaintenanceUseCase(RemoteMaintenanceDataSource remoteMaintenanceDataSource) {
        Intrinsics.checkNotNullParameter(remoteMaintenanceDataSource, "remoteMaintenanceDataSource");
        this.remoteMaintenanceDataSource = remoteMaintenanceDataSource;
        Boolean bool = Boolean.FALSE;
        d0<Boolean> d0VarA = s0.a(bool);
        this._isCommerceMaintenance = d0VarA;
        this.isCommerceMaintenance = k.c(d0VarA);
        d0<Boolean> d0VarA2 = s0.a(bool);
        this._isFulfillmentMaintenance = d0VarA2;
        this.isFulfillmentMaintenance = k.c(d0VarA2);
        final p0 p0VarA = q0.a(i2.b((f2) null, 1, (Object) null).plus(g1.b()));
        new Timer().schedule(new TimerTask() { // from class: com.disney.hkdlcore.domain.MaintenanceUseCase.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                i.d(p0VarA, (CoroutineContext) null, (r0) null, new MaintenanceUseCase$1$run$1(this, null), 3, (Object) null);
            }
        }, 0L, 60000L);
    }

    public final StateFlow<Boolean> isCommerceMaintenance() {
        return this.isCommerceMaintenance;
    }

    public final StateFlow<Boolean> isFulfillmentMaintenance() {
        return this.isFulfillmentMaintenance;
    }
}
