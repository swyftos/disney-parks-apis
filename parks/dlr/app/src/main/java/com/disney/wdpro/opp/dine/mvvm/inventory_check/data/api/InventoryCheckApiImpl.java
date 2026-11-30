package com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.disney.wdpro.opp.dine.data.services.util.HttpApiClientExtKt;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.base.OppResponse;
import com.disney.wdpro.opp.dine.mvvm.core.data.api.moo.url.MooUrlBuilder;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.entity.InventoryResponse;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B=\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ+\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00172\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u0010H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001f¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilder;", "bodyBuilder", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "urlBuilder", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "appVersionName", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilder;Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/httpclient/h$a;Ljava/lang/String;Lcom/disney/wdpro/analytics/o;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuids", "url", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/entity/InventoryResponse;", "makeRequest", "(Ljava/util/List;Ljava/lang/String;)Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/base/OppResponse;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi$InventoryCheckResponseEvent;", "inventoryCheck", "(Ljava/util/List;)Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryCheckApi$InventoryCheckResponseEvent;", "Lcom/disney/wdpro/opp/dine/mvvm/inventory_check/data/api/InventoryBodyBuilder;", "Lcom/disney/wdpro/opp/dine/mvvm/core/data/api/moo/url/MooUrlBuilder;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/httpclient/h$a;", "Ljava/lang/String;", "Lcom/disney/wdpro/analytics/o;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class InventoryCheckApiImpl implements InventoryCheckApi {
    public static final int $stable = 8;

    @NotNull
    private final String appVersionName;

    @NotNull
    private final InventoryBodyBuilder bodyBuilder;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final h.a decoder;

    @NotNull
    private final y oAuthApiClient;

    @NotNull
    private final MooUrlBuilder urlBuilder;

    @Inject
    public InventoryCheckApiImpl(@NotNull InventoryBodyBuilder inventoryBodyBuilder, @NotNull MooUrlBuilder mooUrlBuilder, @NotNull y yVar, @Named("MobileOrderCustomDecoderInjectName") @NotNull h.a aVar, @Named("MobileOrderCurrentAppVersionName") @NotNull String str, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(inventoryBodyBuilder, "bodyBuilder");
        Intrinsics.checkNotNullParameter(mooUrlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(aVar, "decoder");
        Intrinsics.checkNotNullParameter(str, "appVersionName");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.bodyBuilder = inventoryBodyBuilder;
        this.urlBuilder = mooUrlBuilder;
        this.oAuthApiClient = yVar;
        this.decoder = aVar;
        this.appVersionName = str;
        this.crashHelper = oVar;
    }

    private final OppResponse<InventoryResponse> makeRequest(List<String> uuids, String url) {
        f0 f0VarI = null;
        l.d dVarP = y.a.d(this.oAuthApiClient.d(url, InventoryResponse.class), (List) null, 1, (Object) null).q(60000).v(60000).d().r(i0.class).p(this.bodyBuilder.buildBody(uuids));
        Intrinsics.checkNotNullExpressionValue(dVarP, "withBody(...)");
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        HttpApiClientExtKt.setupMooRequestBuilder(HttpApiClientExtKt.withNewRelicHeader(dVarP, currentSessionId), this.decoder, this.appVersionName);
        try {
            f0VarI = dVarP.i();
            e = null;
        } catch (Exception e) {
            e = e;
        }
        return new OppResponse<>(f0VarI, e);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.inventory_check.data.api.InventoryCheckApi
    @NotNull
    public InventoryCheckApi.InventoryCheckResponseEvent inventoryCheck(@NotNull List<String> uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        InventoryCheckApi.InventoryCheckResponseEvent inventoryCheckResponseEvent = new InventoryCheckApi.InventoryCheckResponseEvent();
        OppResponse<InventoryResponse> oppResponseMakeRequest = makeRequest(uuids, this.urlBuilder.buildInventoryUrl());
        if (oppResponseMakeRequest.getError() != null) {
            inventoryCheckResponseEvent.setException(oppResponseMakeRequest.getError());
            return inventoryCheckResponseEvent;
        }
        inventoryCheckResponseEvent.setResult(oppResponseMakeRequest.getPayload());
        return inventoryCheckResponseEvent;
    }
}
