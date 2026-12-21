package com.disney.cruise.disneycruise.vmtm;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.httpclient.Interceptor;
import com.disney.wdpro.mblecore.common.MbleUserInfo;
import com.go.disney.disneycruise.cache.GuestData;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MbleUserInfoInstance.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\n\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/disney/cruise/disneycruise/vmtm/MbleUserInfoInstance;", "Lcom/disney/wdpro/mblecore/common/MbleUserInfo;", "interceptor", "Lcom/disney/cruise/disneycruise/vmtm/MbleAuthInterceptorInstance;", "guestData", "Lcom/go/disney/disneycruise/cache/GuestData;", "<init>", "(Lcom/disney/cruise/disneycruise/vmtm/MbleAuthInterceptorInstance;Lcom/go/disney/disneycruise/cache/GuestData;)V", "getMbleAuthInterceptor", "Lcom/disney/wdpro/httpclient/Interceptor;", "getUserSwid", "", "disney-dcl_release"}, k = 1, mv = {2, 1, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class MbleUserInfoInstance implements MbleUserInfo {
    private final GuestData guestData;
    private final MbleAuthInterceptorInstance interceptor;

    @Inject
    public MbleUserInfoInstance(MbleAuthInterceptorInstance mbleAuthInterceptorInstance, GuestData guestData) {
        Intrinsics.checkNotNullParameter(mbleAuthInterceptorInstance, "interceptor");
        Intrinsics.checkNotNullParameter(guestData, "guestData");
        this.interceptor = mbleAuthInterceptorInstance;
        this.guestData = guestData;
    }

    public Interceptor getMbleAuthInterceptor() {
        return this.interceptor;
    }

    public String getUserSwid() {
        return this.guestData.getCastawayId();
    }
}
