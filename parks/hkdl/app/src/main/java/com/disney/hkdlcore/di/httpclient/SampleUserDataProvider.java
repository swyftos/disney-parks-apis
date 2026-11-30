package com.disney.hkdlcore.di.httpclient;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.authentication.UserDataProvider;
import com.disney.wdpro.httpclient.authentication.model.UserBaseProfile;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: hkdl-dex\classes13.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J \u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\tH\u0016¨\u0006\u000e"}, d2 = {"Lcom/disney/hkdlcore/di/httpclient/SampleUserDataProvider;", "Lcom/disney/wdpro/httpclient/authentication/UserDataProvider;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "provideUserData", "baseProfile", "Lcom/disney/wdpro/httpclient/authentication/model/UserBaseProfile;", "authToken", C4Constants.LogDomain.DEFAULT, "refreshJwtToken", "p0", "p1", "p2", "hkdl-core-lib_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class SampleUserDataProvider implements UserDataProvider<Object> {
    public static final int $stable = 0;

    public Object provideUserData(UserBaseProfile baseProfile, String authToken) {
        Intrinsics.checkNotNullParameter(baseProfile, "baseProfile");
        Intrinsics.checkNotNullParameter(authToken, "authToken");
        return new Object();
    }

    public String refreshJwtToken(String p0, String p1, String p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        return C4Constants.LogDomain.DEFAULT;
    }
}
