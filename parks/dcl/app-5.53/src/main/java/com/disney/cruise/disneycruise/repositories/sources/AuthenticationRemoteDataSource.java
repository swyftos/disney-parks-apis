package com.disney.cruise.disneycruise.repositories.sources;

import com.go.disney.disneycruise.model.AuthenticationInfo;
import com.go.disney.disneycruise.onboard.model.ReservationInfo;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class AuthenticationRemoteDataSource {
    private final GuestApiClient client;

    @Inject
    public AuthenticationRemoteDataSource(GuestApiClient client) {
        this.client = client;
    }

    public void login(final ReservationInfo reservationInfo, DclApiCallback<AuthenticationInfo> callback) {
        this.client.authenticate(reservationInfo, callback);
    }
}
