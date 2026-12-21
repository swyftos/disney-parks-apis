package com.go.disney.disneycruise.athome.manager;

import com.disney.wdpro.midichlorian.annotations.Async;
import com.go.disney.disneycruise.athome.model.OlciPassportTokenParams;
import com.go.disney.disneycruise.athome.model.myplans.MyPlans;
import com.go.disney.disneycruise.athome.model.reservation.Item;
import com.go.disney.disneycruise.athome.model.reservation.ReservationDataClass;
import com.go.disney.disneycruise.common.model.MyPlansScreenModel;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public interface APIRepo {
    @Async
    void cancelActivity(ResponseListener<String> listener, String confirmationNo, String confirmationId);

    @Async
    void getClientPassToken(ResponseListener<String> listener, OlciPassportTokenParams olciPassportTokenParams);

    @Async
    void getExploreData(String shipName);

    @Async
    void getMyPlansData(ResponseListener<MyPlans> listener, String swid, String confirmationNo);

    @Async
    void getMyPlansScreenData(ResponseListener<MyPlansScreenModel> listener, String endPoint);

    @Async
    void getPassportToken(ResponseListener<String> listener, String swidId, String confirmationNo);

    @Async
    void getReservationDetails(ResponseListener<Item> listener, String reservationId);

    @Async
    void getReservationList(ResponseListener<ReservationDataClass> listener, String swidId);
}
