package com.disney.wdpro.opp.dine.data.services.arrival;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowError;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.FreezeArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowRequestModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ModifyArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.arrival.model.ThawArrivalWindowResponseModel;
import com.disney.wdpro.opp.dine.data.services.di.MobileOrderServiceModule;
import com.disney.wdpro.opp.dine.data.services.util.HttpApiClientExtKt;
import com.disney.wdpro.opp.dine.data.services.util.RequestBuilderUtils;
import com.disney.wdpro.opp.dine.data.services.util.ServicesConstants;
import com.disney.wdpro.opp.dine.data.services.util.UrlBuilder;
import java.io.IOException;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B5\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0013J?\u0010\u0018\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J-\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b \u0010!J\u0019\u0010#\u001a\u00020\u00162\b\u0010\"\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020'2\b\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010+R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010,R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010-R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010.¨\u0006/"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/arrival/ArrivalWindowServiceApiClientImpl;", "Lcom/disney/wdpro/opp/dine/data/services/arrival/ArrivalWindowServiceApiClient;", "Lcom/disney/wdpro/opp/dine/data/services/util/UrlBuilder;", "urlBuilder", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", "", "appVersionName", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/util/UrlBuilder;Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/h$a;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "getAllArrivalWindows", "()Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", ServicesConstants.URL_PARAM_MENU_START_TIME, ServicesConstants.URL_PARAM_MENU_END_TIME, "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", "facilityId", ServicesConstants.URL_PARAM_SWID, "", ServicesConstants.URL_PARAM_FILTER_BY_INTERVAL, "getArrivalWindowsByFacility", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ArrivalWindowResponseModel;", ServicesConstants.OFFER_ID, "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "freezeArrivalWindow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/arrival/model/FreezeArrivalWindowResponseModel;", "requestId", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ThawArrivalWindowResponseModel;", "thawArrivalWindows", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ThawArrivalWindowResponseModel;", "bookingId", "cancelArrivalWindow", "(Ljava/lang/String;)Z", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel;", "requestModel", "Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "modifyGuestArrivalWindow", "(Ljava/lang/String;Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowRequestModel;)Lcom/disney/wdpro/opp/dine/data/services/arrival/model/ModifyArrivalWindowResponseModel;", "Lcom/disney/wdpro/opp/dine/data/services/util/UrlBuilder;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/h$a;", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/o;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ArrivalWindowServiceApiClientImpl implements ArrivalWindowServiceApiClient {
    public static final int $stable = 8;

    @NotNull
    private final String appVersionName;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final h.a decoder;

    @NotNull
    private final y oAuthApiClient;

    @NotNull
    private final UrlBuilder urlBuilder;

    @Inject
    public ArrivalWindowServiceApiClientImpl(@NotNull UrlBuilder urlBuilder, @NotNull y yVar, @Named(MobileOrderServiceModule.OPP_GSON_DECODER_INJECT_NAME) @NotNull h.a aVar, @Named(MobileOrderServiceModule.OPP_CURRENT_APP_VERSION_NAME) @NotNull String str, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(urlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(aVar, "decoder");
        Intrinsics.checkNotNullParameter(str, "appVersionName");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.urlBuilder = urlBuilder;
        this.oAuthApiClient = yVar;
        this.decoder = aVar;
        this.appVersionName = str;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient
    public boolean cancelArrivalWindow(@Nullable String bookingId) throws IOException {
        l.d dVarR = y.a.d(this.oAuthApiClient.b(this.urlBuilder.buildCancelArrivalWindowUrl(bookingId), String.class), (List) null, 1, (Object) null).q(60000).v(60000).r(ArrivalWindowError.class);
        Intrinsics.checkNotNull(dVarR);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        HttpApiClientExtKt.withNewRelicHeader(dVarR, currentSessionId);
        RequestBuilderUtils.setupRequestBuilderWithRequestIDInterceptor(dVarR, this.decoder).i();
        return true;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient
    @NotNull
    public FreezeArrivalWindowResponseModel freezeArrivalWindow(@Nullable String offerId, @Nullable String swid, @Nullable String facilityId) throws IOException {
        l.d dVarR = y.a.d(this.oAuthApiClient.d(this.urlBuilder.buildFreezeArrivalWindowsUrl(offerId, swid), FreezeArrivalWindowResponseModel.class), (List) null, 1, (Object) null).q(60000).v(60000).r(ArrivalWindowError.class);
        Intrinsics.checkNotNull(dVarR);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        HttpApiClientExtKt.withNewRelicHeader(dVarR, currentSessionId);
        FreezeArrivalWindowResponseModel freezeArrivalWindowResponseModel = (FreezeArrivalWindowResponseModel) RequestBuilderUtils.setupRequestBuilderWithRequestIDInterceptor(dVarR, this.decoder).i().c();
        freezeArrivalWindowResponseModel.setFacilityId(facilityId);
        Intrinsics.checkNotNull(freezeArrivalWindowResponseModel);
        return freezeArrivalWindowResponseModel;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient
    @NotNull
    public ArrivalWindowResponseModel getAllArrivalWindows() {
        l.d dVarR = y.a.d(this.oAuthApiClient.c(this.urlBuilder.buildGetAllArrivalWindowsUrl(), ArrivalWindowResponseModel.class), (List) null, 1, (Object) null).q(60000).v(60000).r(ArrivalWindowError.class);
        Intrinsics.checkNotNull(dVarR);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        HttpApiClientExtKt.withNewRelicHeader(dVarR, currentSessionId);
        Object objC = RequestBuilderUtils.setupRequestBuilderWithRequestIDInterceptor(dVarR, this.decoder).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (ArrivalWindowResponseModel) objC;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient
    @NotNull
    public ArrivalWindowResponseModel getArrivalWindowsByFacility(@Nullable String facilityId, @Nullable String swid, @Nullable String startTime, @Nullable String endTime, boolean filterByInterval) throws IOException {
        l.d dVarR = y.a.d(this.oAuthApiClient.c(this.urlBuilder.buildGetArrivalWindowsByFacilityUrl(facilityId, swid, startTime, endTime, filterByInterval), ArrivalWindowResponseModel.class), (List) null, 1, (Object) null).q(60000).v(60000).r(ArrivalWindowError.class);
        Intrinsics.checkNotNull(dVarR);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        HttpApiClientExtKt.withNewRelicHeader(dVarR, currentSessionId);
        Object objC = RequestBuilderUtils.setupRequestBuilderWithRequestIDInterceptor(dVarR, this.decoder).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (ArrivalWindowResponseModel) objC;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient
    @NotNull
    public ModifyArrivalWindowResponseModel modifyGuestArrivalWindow(@Nullable String swid, @NotNull ModifyArrivalWindowRequestModel requestModel) throws IOException {
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        l.d dVarR = y.a.d(this.oAuthApiClient.d(this.urlBuilder.buildModifyGuestArrivalWindowUrl(swid), ModifyArrivalWindowResponseModel.class), (List) null, 1, (Object) null).q(60000).v(60000).d().p(requestModel).r(i0.class);
        Intrinsics.checkNotNull(dVarR);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        HttpApiClientExtKt.withNewRelicHeader(dVarR, currentSessionId);
        Object objC = RequestBuilderUtils.setupMooRequestBuilder(dVarR, this.decoder, this.appVersionName).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (ModifyArrivalWindowResponseModel) objC;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient
    @NotNull
    public ThawArrivalWindowResponseModel thawArrivalWindows(@Nullable String requestId, @Nullable String offerId) throws IOException {
        l.d dVarR = y.a.d(this.oAuthApiClient.b(this.urlBuilder.buildThawArrivalWindowsUrl(requestId, offerId), ThawArrivalWindowResponseModel.class), (List) null, 1, (Object) null).q(60000).v(60000).r(ArrivalWindowError.class);
        Intrinsics.checkNotNull(dVarR);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        HttpApiClientExtKt.withNewRelicHeader(dVarR, currentSessionId);
        Object objC = RequestBuilderUtils.setupRequestBuilderWithRequestIDInterceptor(dVarR, this.decoder).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (ThawArrivalWindowResponseModel) objC;
    }

    @Override // com.disney.wdpro.opp.dine.data.services.arrival.ArrivalWindowServiceApiClient
    @NotNull
    public ArrivalWindowResponseModel getAllArrivalWindows(@NotNull String startTime, @NotNull String endTime) {
        Intrinsics.checkNotNullParameter(startTime, ServicesConstants.URL_PARAM_MENU_START_TIME);
        Intrinsics.checkNotNullParameter(endTime, ServicesConstants.URL_PARAM_MENU_END_TIME);
        l.d dVarR = y.a.d(this.oAuthApiClient.c(this.urlBuilder.buildGetArrivalWindowsWithTimeRange(startTime, endTime), ArrivalWindowResponseModel.class), (List) null, 1, (Object) null).q(60000).v(60000).r(ArrivalWindowError.class);
        Intrinsics.checkNotNull(dVarR);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        HttpApiClientExtKt.withNewRelicHeader(dVarR, currentSessionId);
        Object objC = RequestBuilderUtils.setupRequestBuilderWithRequestIDInterceptor(dVarR, this.decoder).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (ArrivalWindowResponseModel) objC;
    }
}
