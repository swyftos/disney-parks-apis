package com.disney.wdpro.zootopia_ui_lib.http;

import com.disney.wdpro.facialpass.FacialPassConstants;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.OAuthApiClient;
import com.disney.wdpro.zootopia_ui_lib.ZootopiaEnvironment;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaSpeciesInfoResponse;
import com.disney.wdpro.zootopia_ui_lib.model.ZootopiaZidInfoResponse;
import com.disney.wdpro.zootopia_ui_lib.model.requestparams.ZootopiaActivateTicketRequestParams;
import com.disney.wdpro.zootopia_ui_lib.model.requestparams.ZootopiaGetZidInfoRequestParams;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.TicketListResponse;
import com.disney.wdpro.zootopia_ui_lib.model.ticketlist.ZootopiaActivateTicketResponse;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0013H\u0016R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApiImpl;", "Lcom/disney/wdpro/zootopia_ui_lib/http/ZootopiaApi;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/OAuthApiClient;", "environment", "Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;", "<init>", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;)V", "getOAuthApiClient", "()Lcom/disney/wdpro/httpclient/OAuthApiClient;", "setOAuthApiClient", "(Lcom/disney/wdpro/httpclient/OAuthApiClient;)V", "getEnvironment", "()Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;", "setEnvironment", "(Lcom/disney/wdpro/zootopia_ui_lib/ZootopiaEnvironment;)V", "requestTicketList", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/TicketListResponse;", "swid", "", "sendActivateTicketRequest", "Lcom/disney/wdpro/zootopia_ui_lib/model/ticketlist/ZootopiaActivateTicketResponse;", "zid", FacialPassConstants.KEY_REQUEST_OPT_OUT_VISUAL_ID, "requestZidInfo", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaZidInfoResponse;", "requestSpeciesInfo", "Lcom/disney/wdpro/zootopia_ui_lib/model/ZootopiaSpeciesInfoResponse;", "speciesId", "zootopia-ui-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class ZootopiaApiImpl implements ZootopiaApi {
    private ZootopiaEnvironment environment;
    private OAuthApiClient oAuthApiClient;

    @Inject
    public ZootopiaApiImpl(OAuthApiClient oAuthApiClient, ZootopiaEnvironment environment) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(environment, "environment");
        this.oAuthApiClient = oAuthApiClient;
        this.environment = environment;
    }

    public final ZootopiaEnvironment getEnvironment() {
        return this.environment;
    }

    public final OAuthApiClient getOAuthApiClient() {
        return this.oAuthApiClient;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApi
    public ZootopiaSpeciesInfoResponse requestSpeciesInfo(String speciesId) {
        Intrinsics.checkNotNullParameter(speciesId, "speciesId");
        Object payload = this.oAuthApiClient.get(this.environment.getZootopiaBaseUrl() + ZootopiaApiPathConstant.PATH_SPECIES_INFO, ZootopiaSpeciesInfoResponse.class).withGuestAuthentication().withParam("speciesId", speciesId).acceptsJson().setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (ZootopiaSpeciesInfoResponse) payload;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApi
    public TicketListResponse requestTicketList(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Object payload = this.oAuthApiClient.get(this.environment.getZootopiaBaseUrl() + ZootopiaApiPathConstant.PATH_TICKET_LIST, TicketListResponse.class).withGuestAuthentication().appendPath(String.valueOf(swid)).acceptsJson().addAllMediaContentTypeHeader().withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (TicketListResponse) payload;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApi
    public ZootopiaZidInfoResponse requestZidInfo(String swid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Object payload = this.oAuthApiClient.post(this.environment.getZootopiaBaseUrl() + ZootopiaApiPathConstant.PATH_ZID_INFO, ZootopiaZidInfoResponse.class).withGuestAuthentication().acceptsJson().withResponseDecoder(new Decoder.GsonDecoder()).setJsonContentType().withBody(new ZootopiaGetZidInfoRequestParams(swid)).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (ZootopiaZidInfoResponse) payload;
    }

    @Override // com.disney.wdpro.zootopia_ui_lib.http.ZootopiaApi
    public ZootopiaActivateTicketResponse sendActivateTicketRequest(String swid, String zid, String vid) {
        Intrinsics.checkNotNullParameter(swid, "swid");
        Intrinsics.checkNotNullParameter(zid, "zid");
        Intrinsics.checkNotNullParameter(vid, "vid");
        Object payload = this.oAuthApiClient.post(this.environment.getZootopiaBaseUrl() + ZootopiaApiPathConstant.PATH_ACTIVATE_TICKET, ZootopiaActivateTicketResponse.class).withGuestAuthentication().setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder()).acceptsJson().withBody(new ZootopiaActivateTicketRequestParams(swid, zid, vid, null, 8, null)).execute().getPayload();
        Intrinsics.checkNotNullExpressionValue(payload, "getPayload(...)");
        return (ZootopiaActivateTicketResponse) payload;
    }

    public final void setEnvironment(ZootopiaEnvironment zootopiaEnvironment) {
        Intrinsics.checkNotNullParameter(zootopiaEnvironment, "<set-?>");
        this.environment = zootopiaEnvironment;
    }

    public final void setOAuthApiClient(OAuthApiClient oAuthApiClient) {
        Intrinsics.checkNotNullParameter(oAuthApiClient, "<set-?>");
        this.oAuthApiClient = oAuthApiClient;
    }
}
