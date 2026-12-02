package com.disney.cruise.disneycruise.repositories.sources;

import com.go.disney.disneycruise.model.AuthenticationInfo;
import com.go.disney.disneycruise.onboard.model.ReservationInfo;
import com.go.disney.disneycruise.onboard.remote.DclApiCallback;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dcl-dex\classes3.dex */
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
