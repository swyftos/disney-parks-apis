package com.go.disney.disneycruise.chat.data.remote;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public final class UserDataValues_Factory implements Factory<UserDataValues> {
    private final Provider<GuestData> guestDataProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private UserDataValues_Factory(Provider<GuestData> guestDataProvider, Provider<VoyageShipData> voyageShipDataProvider) {
        this.guestDataProvider = guestDataProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
    }

    /* JADX INFO: renamed from: get, reason: merged with bridge method [inline-methods] */
    public UserDataValues m582get() {
        return newInstance((GuestData) this.guestDataProvider.get(), (VoyageShipData) this.voyageShipDataProvider.get());
    }

    public static UserDataValues_Factory create(Provider<GuestData> guestDataProvider, Provider<VoyageShipData> voyageShipDataProvider) {
        return new UserDataValues_Factory(guestDataProvider, voyageShipDataProvider);
    }

    public static UserDataValues newInstance(GuestData guestData, VoyageShipData voyageShipData) {
        return new UserDataValues(guestData, voyageShipData);
    }
}
