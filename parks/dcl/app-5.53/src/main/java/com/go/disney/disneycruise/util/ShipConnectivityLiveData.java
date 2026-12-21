package com.go.disney.disneycruise.util;

import android.app.Application;
import com.go.disney.disneycruise.network.NetworkConnectionHelper;
import javax.inject.Inject;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class ShipConnectivityLiveData extends NetworkConnectivityLiveData {
    private final NetworkConnectionHelper connectionHelper;

    @Inject
    public ShipConnectivityLiveData(Application application, NetworkConnectionHelper networkConnectionHelper) {
        super(application, networkConnectionHelper);
        this.connectionHelper = networkConnectionHelper;
    }

    @Deprecated
    public boolean isConnectedToShipNetwork() {
        return isConnected();
    }

    @Override // com.go.disney.disneycruise.util.NetworkConnectivityLiveData
    public boolean isConnected() {
        return this.connectionHelper.isConnectedToShipNetwork();
    }
}
