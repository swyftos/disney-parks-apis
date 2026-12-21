package com.go.disney.disneycruise.onboard.data.guest;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.go.disney.disneycruise.cache.GuestData;
import com.go.disney.disneycruise.cache.VoyageShipData;
import com.go.disney.disneycruise.onboard.data.guest.model.AccountStatus;
import com.go.disney.disneycruise.onboard.data.guest.model.GuestChatInfo;
import com.go.disney.disneycruise.onboard.remote.GuestApiClient;
import com.go.disney.disneycruise.onboard.remote.MegalodonCallback;
import com.go.disney.disneycruise.vo.Resource;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class GuestRepository {
    private final GuestApiClient guestApiClient;
    private final GuestData guestData;
    private final VoyageShipData voyageShipData;

    public GuestRepository(GuestApiClient guestApiClient, VoyageShipData voyageShipData, GuestData guestData) {
        this.guestApiClient = guestApiClient;
        this.voyageShipData = voyageShipData;
        this.guestData = guestData;
    }

    public LiveData<Resource<AccountStatus>> checkGuestStatus() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        mutableLiveData.setValue(Resource.loading(null));
        this.guestApiClient.lookupGuest(this.voyageShipData.getVoyageNumber(), String.valueOf(this.guestData.getChatNumber()), new MegalodonCallback<GuestChatInfo>() { // from class: com.go.disney.disneycruise.onboard.data.guest.GuestRepository.1
            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseSuccess(GuestChatInfo guestChatInfo, boolean fromCache) {
                mutableLiveData.setValue(Resource.success(guestChatInfo.getAccountStatus()));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onResponseError(int errorCode) {
                mutableLiveData.setValue(Resource.error("Error code: " + errorCode, null));
            }

            @Override // com.go.disney.disneycruise.onboard.remote.MegalodonCallback
            public void onFailure(Exception e) {
                mutableLiveData.setValue(Resource.error(e.toString(), null));
            }
        });
        return mutableLiveData;
    }

    public void checkGuestStatus(MegalodonCallback<GuestChatInfo> megalodonCallback) {
        this.guestApiClient.lookupGuest(this.voyageShipData.getVoyageNumber(), String.valueOf(this.guestData.getChatNumber()), megalodonCallback);
    }
}
