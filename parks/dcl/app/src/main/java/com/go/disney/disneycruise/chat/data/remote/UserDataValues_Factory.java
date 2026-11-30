package com.go.disney.disneycruise.chat.data.remote;

import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* JADX INFO: loaded from: classes5.dex */
public final class UserDataValues_Factory implements Factory<UserDataValues> {
    private final Provider<GuestData> guestDataProvider;
    private final Provider<VoyageShipData> voyageShipDataProvider;

    private UserDataValues_Factory(Provider<GuestData> guestDataProvider, Provider<VoyageShipData> voyageShipDataProvider) {
        this.guestDataProvider = guestDataProvider;
        this.voyageShipDataProvider = voyageShipDataProvider;
    }

    @Override // javax.inject.Provider
    public UserDataValues get() {
        return newInstance(this.guestDataProvider.get(), this.voyageShipDataProvider.get());
    }

    public static UserDataValues_Factory create(Provider<GuestData> guestDataProvider, Provider<VoyageShipData> voyageShipDataProvider) {
        return new UserDataValues_Factory(guestDataProvider, voyageShipDataProvider);
    }

    public static UserDataValues newInstance(GuestData guestData, VoyageShipData voyageShipData) {
        return new UserDataValues(guestData, voyageShipData);
    }
}
