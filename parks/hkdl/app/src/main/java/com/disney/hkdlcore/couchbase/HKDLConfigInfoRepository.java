package com.disney.hkdlcore.couchbase;

import com.couchbase.lite.internal.core.C4Constants;
import dp.g;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0007À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlcore/couchbase/HKDLConfigInfoRepository;", C4Constants.LogDomain.DEFAULT, "Ldp/g;", "Lcom/disney/hkdlcore/couchbase/HKDLConfigInfo;", "getHkdlConfig", "()Ldp/g;", "hkdlConfig", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLConfigInfoRepository {
    g<HKDLConfigInfo> getHkdlConfig();
}
