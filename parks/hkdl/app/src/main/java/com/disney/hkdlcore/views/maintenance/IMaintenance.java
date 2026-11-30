package com.disney.hkdlcore.views.maintenance;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.domain.entity.MaintenanceDomain;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H&J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlcore/views/maintenance/IMaintenance;", C4Constants.LogDomain.DEFAULT, "maintenanceDomainIfRequired", "Lcom/disney/hkdlcore/domain/entity/MaintenanceDomain;", "maintenanceTitle", C4Constants.LogDomain.DEFAULT, "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface IMaintenance {
    MaintenanceDomain maintenanceDomainIfRequired();

    String maintenanceTitle();
}
