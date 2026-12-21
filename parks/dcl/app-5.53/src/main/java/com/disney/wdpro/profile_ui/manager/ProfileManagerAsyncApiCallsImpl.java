package com.disney.wdpro.profile_ui.manager;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.commons.ParkAppConfiguration;
import com.disney.wdpro.service.business.PaymentApiClient;
import com.disney.wdpro.service.business.UserApiClient;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProfileManagerAsyncApiCallsImpl.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCallsImpl;", "Lcom/disney/wdpro/profile_ui/manager/ProfileManagerAsyncApiCalls;", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "parkAppConfiguration", "Lcom/disney/wdpro/service/business/UserApiClient;", "userApiClient", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "paymentApiClient", "<init>", "(Lcom/disney/wdpro/commons/ParkAppConfiguration;Lcom/disney/wdpro/service/business/UserApiClient;Lcom/disney/wdpro/service/business/PaymentApiClient;)V", "Lcom/disney/wdpro/commons/ParkAppConfiguration;", "Lcom/disney/wdpro/service/business/UserApiClient;", "Lcom/disney/wdpro/service/business/PaymentApiClient;", "profile-ui_release"}, k = 1, mv = {1, 8, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class ProfileManagerAsyncApiCallsImpl implements ProfileManagerAsyncApiCalls {
    private final ParkAppConfiguration parkAppConfiguration;
    private final PaymentApiClient paymentApiClient;
    private final UserApiClient userApiClient;

    @Inject
    public ProfileManagerAsyncApiCallsImpl(ParkAppConfiguration parkAppConfiguration, UserApiClient userApiClient, PaymentApiClient paymentApiClient) {
        Intrinsics.checkNotNullParameter(parkAppConfiguration, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(userApiClient, "userApiClient");
        Intrinsics.checkNotNullParameter(paymentApiClient, "paymentApiClient");
        this.parkAppConfiguration = parkAppConfiguration;
        this.userApiClient = userApiClient;
        this.paymentApiClient = paymentApiClient;
    }
}
