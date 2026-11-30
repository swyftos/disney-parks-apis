package com.disney.wdpro.opp.dine.data.services.arrival;

import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowRequestModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ThawArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J8\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u000bH&J&\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0005H&J\u001c\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H&J\u0012\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005H&J\u001a\u0010\u0014\u001a\u00020\u00152\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0017H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0018À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/ArrivalWindowServiceApiClient;", "", "getAllArrivalWindows", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", ServicesConstants.URL_PARAM_MENU_START_TIME, "", ServicesConstants.URL_PARAM_MENU_END_TIME, "getArrivalWindowsByFacility", "facilityId", ServicesConstants.URL_PARAM_SWID, ServicesConstants.URL_PARAM_FILTER_BY_INTERVAL, "", "freezeArrivalWindow", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", ServicesConstants.OFFER_ID, "thawArrivalWindows", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ThawArrivalWindowResponseModel;", "requestId", "cancelArrivalWindow", "bookingId", "modifyGuestArrivalWindow", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "requestModel", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface ArrivalWindowServiceApiClient {
    boolean cancelArrivalWindow(@Nullable String bookingId) throws IOException;

    @NotNull
    FreezeArrivalWindowResponseModel freezeArrivalWindow(@Nullable String offerId, @Nullable String swid, @Nullable String facilityId) throws IOException;

    @NotNull
    ArrivalWindowResponseModel getAllArrivalWindows() throws IOException;

    @NotNull
    ArrivalWindowResponseModel getAllArrivalWindows(@NotNull String startTime, @NotNull String endTime) throws IOException;

    @NotNull
    ArrivalWindowResponseModel getArrivalWindowsByFacility(@Nullable String facilityId, @Nullable String swid, @Nullable String startTime, @Nullable String endTime, boolean filterByInterval) throws IOException;

    @NotNull
    ModifyArrivalWindowResponseModel modifyGuestArrivalWindow(@Nullable String swid, @NotNull ModifyArrivalWindowRequestModel requestModel) throws IOException;

    @NotNull
    ThawArrivalWindowResponseModel thawArrivalWindows(@Nullable String requestId, @Nullable String offerId) throws IOException;
}
