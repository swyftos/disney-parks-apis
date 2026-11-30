package com.disney.wdpro.zootopia_ui_lib.http;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaSpeciesInfoResponse;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaZidInfoResponse;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.TicketListResponse;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaActivateTicketResponse;
import kotlin.Metadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J \u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0005H&J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0005H&¨\u0006\u000fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApi;", "", "requestTicketList", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/TicketListResponse;", "swid", "", "sendActivateTicketRequest", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaActivateTicketResponse;", "zid", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "requestZidInfo", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaZidInfoResponse;", "requestSpeciesInfo", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaSpeciesInfoResponse;", "speciesId", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public interface ZootopiaApi {
    ZootopiaSpeciesInfoResponse requestSpeciesInfo(String speciesId);

    TicketListResponse requestTicketList(String swid);

    ZootopiaZidInfoResponse requestZidInfo(String swid);

    ZootopiaActivateTicketResponse sendActivateTicketRequest(String swid, String zid, String vid);
}
