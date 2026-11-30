package bl;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.hkdlcore.di.managers.HKDLCommonResourceManager;
import hl.g;
import js.m;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000bÀ\u0006\u0003"}, d2 = {"Lbl/b;", C4Constants.LogDomain.DEFAULT, "Ljs/m;", "getFacilityRepository", "()Ljs/m;", "Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "getCommonResourceManager", "()Lcom/disney/hkdlcore/di/managers/HKDLCommonResourceManager;", "Lhl/g;", "a", "()Lhl/g;", "hkdl-fulfillment_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface b {
    g a();

    HKDLCommonResourceManager getCommonResourceManager();

    m getFacilityRepository();
}
