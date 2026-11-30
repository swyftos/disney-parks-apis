package com.disney.hkdlar.di.interfaces;

import com.couchbase.lite.internal.core.C4Constants;
import kotlin.Metadata;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/disney/hkdlar/di/interfaces/HKDLAREnvironment;", C4Constants.LogDomain.DEFAULT, "getARAPIBaseUrl", C4Constants.LogDomain.DEFAULT, "getARCDNBaseUrl", "getEnvName", "hkdl-ar-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface HKDLAREnvironment {
    String getARAPIBaseUrl();

    String getARCDNBaseUrl();

    String getEnvName();
}
