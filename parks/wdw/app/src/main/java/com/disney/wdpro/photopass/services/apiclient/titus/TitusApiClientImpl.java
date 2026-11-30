package com.disney.wdpro.photopass.services.apiclient.titus;

import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.photopass.services.apiclient.titus.ext.HttpRequestBuilderKt;
import com.disney.wdpro.photopass.services.configuration.PhotoPassServicesConfig;
import com.disney.wdpro.photopass.services.configuration.PhotoPassTitusURLProvider;
import com.disney.wdpro.photopass.services.model.titus.TitusOrder;
import com.disney.wdpro.photopass.services.model.titus.TitusPaymentSession;
import com.disney.wdpro.photopass.services.model.titus.TitusProduct;
import com.disney.wdpro.photopass.services.model.titus.request.TitusConfirmOrderRequest;
import com.disney.wdpro.photopass.services.model.titus.request.TitusItemRequest;
import com.disney.wdpro.photopass.services.model.titus.request.TitusOrderRequest;
import com.disney.wdpro.photopass.services.utils.PhotoPassConstants;
import com.disney.wdpro.photopass.services.utils.PhotoPassFormatHelper;
import com.disney.wdpro.photopass.services.utils.PhotoPassModelValidator;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Date;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00132\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u00132\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001f\u0010 J)\u0010$\u001a\u0004\u0018\u00010\u00192\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0001H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0001H\u0016¢\u0006\u0004\b(\u0010'R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010+R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010,R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010-¨\u0006."}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/titus/TitusApiClientImpl;", "Lcom/disney/wdpro/photopass/services/apiclient/titus/TitusApiClient;", "Lcom/disney/wdpro/httpclient/x;", "oauthApiClient", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "oauthManager", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassTitusURLProvider;", "urlProvider", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "servicesConfig", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "formatHelper", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassTitusURLProvider;Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;)V", "", "sku", "Ljava/util/Date;", "purchaseDate", "conversationID", "Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/photopass/services/model/titus/TitusProduct;", "findProductById", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/photopass/services/model/titus/request/TitusItemRequest;", "itemRequest", "Lcom/disney/wdpro/photopass/services/model/titus/TitusOrder;", "addItemToOrder", "(Lcom/disney/wdpro/photopass/services/model/titus/request/TitusItemRequest;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/photopass/services/model/titus/request/TitusOrderRequest;", "orderRequest", "Lcom/disney/wdpro/photopass/services/model/titus/TitusPaymentSession;", "initializePaymentSession", "(Lcom/disney/wdpro/photopass/services/model/titus/request/TitusOrderRequest;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/photopass/services/model/titus/request/TitusConfirmOrderRequest;", "confirmOrderRequest", CheckoutConstants.ANALYTICS_ORDER_ID, "confirmOrder", "(Lcom/disney/wdpro/photopass/services/model/titus/request/TitusConfirmOrderRequest;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/photopass/services/model/titus/TitusOrder;", "noCache", "()Lcom/disney/wdpro/photopass/services/apiclient/titus/TitusApiClient;", "preload", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassTitusURLProvider;", "Lcom/disney/wdpro/photopass/services/configuration/PhotoPassServicesConfig;", "Lcom/disney/wdpro/photopass/services/utils/PhotoPassFormatHelper;", "photopass-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class TitusApiClientImpl implements TitusApiClient {

    @NotNull
    private PhotoPassFormatHelper formatHelper;

    @NotNull
    private x oauthApiClient;

    @NotNull
    private AuthenticationManager oauthManager;

    @NotNull
    private PhotoPassServicesConfig servicesConfig;

    @NotNull
    private PhotoPassTitusURLProvider urlProvider;

    @Inject
    public TitusApiClientImpl(@NotNull x xVar, @NotNull AuthenticationManager authenticationManager, @NotNull PhotoPassTitusURLProvider photoPassTitusURLProvider, @NotNull PhotoPassServicesConfig photoPassServicesConfig, @NotNull PhotoPassFormatHelper photoPassFormatHelper) {
        Intrinsics.checkNotNullParameter(xVar, "oauthApiClient");
        Intrinsics.checkNotNullParameter(authenticationManager, "oauthManager");
        Intrinsics.checkNotNullParameter(photoPassTitusURLProvider, "urlProvider");
        Intrinsics.checkNotNullParameter(photoPassServicesConfig, "servicesConfig");
        Intrinsics.checkNotNullParameter(photoPassFormatHelper, "formatHelper");
        this.oauthApiClient = xVar;
        this.oauthManager = authenticationManager;
        this.urlProvider = photoPassTitusURLProvider;
        this.servicesConfig = photoPassServicesConfig;
        this.formatHelper = photoPassFormatHelper;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.titus.TitusApiClient
    @NotNull
    public e0<TitusOrder> addItemToOrder(@NotNull TitusItemRequest itemRequest, @NotNull String conversationID) {
        Intrinsics.checkNotNullParameter(itemRequest, "itemRequest");
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        l.d dVarD = x.a.d(this.oauthApiClient.d(this.urlProvider.titusBaseServiceUrl(), TitusOrder.class), (List) null, 1, (Object) null);
        dVarD.d();
        dVarD.m();
        dVarD.t(PhotoPassConstants.APP_IDENTIFIER, this.servicesConfig.getParkAffiliation().getAppId());
        HttpRequestBuilderKt.withTitusBaseHeaders$default(dVarD, conversationID, null, 2, null);
        dVarD.f(PhotoPassConstants.INSTANCE.getTITUS_ADD_ITEM_TO_ORDER_URL());
        dVarD.y(new h.a(new PhotoPassModelValidator()));
        dVarD.p(itemRequest);
        e0<TitusOrder> e0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.titus.TitusApiClient
    @Nullable
    public TitusOrder confirmOrder(@NotNull TitusConfirmOrderRequest confirmOrderRequest, @NotNull String orderId, @NotNull String conversationID) {
        Intrinsics.checkNotNullParameter(confirmOrderRequest, "confirmOrderRequest");
        Intrinsics.checkNotNullParameter(orderId, CheckoutConstants.ANALYTICS_ORDER_ID);
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        l.d dVarD = x.a.d(this.oauthApiClient.d(this.urlProvider.titusBaseServiceUrl(), TitusOrder.class), (List) null, 1, (Object) null);
        dVarD.d();
        dVarD.m();
        HttpRequestBuilderKt.withTitusBaseHeaders$default(dVarD, conversationID, null, 2, null);
        dVarD.t(PhotoPassConstants.TITUS_HEADER_ORDER_ID, orderId);
        dVarD.f(PhotoPassConstants.INSTANCE.getTITUS_CONFIRM_ORDER_URL());
        dVarD.y(new h.a(new PhotoPassModelValidator()));
        dVarD.p(GsonInstrumentation.toJson(new Gson(), confirmOrderRequest));
        e0 e0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        if (e0VarI.d() == 200) {
            return (TitusOrder) e0VarI.c();
        }
        return null;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.titus.TitusApiClient
    @NotNull
    public e0<TitusProduct> findProductById(@NotNull String sku, @NotNull Date purchaseDate, @NotNull String conversationID) {
        Intrinsics.checkNotNullParameter(sku, "sku");
        Intrinsics.checkNotNullParameter(purchaseDate, "purchaseDate");
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        l.d dVarD = x.a.d(this.oauthApiClient.c(this.urlProvider.titusBaseServiceUrl(), TitusProduct.class), (List) null, 1, (Object) null);
        dVarD.d();
        dVarD.t(PhotoPassConstants.APP_IDENTIFIER, this.servicesConfig.getParkAffiliation().getAppId());
        HttpRequestBuilderKt.withTitusBaseHeaders$default(dVarD, conversationID, null, 2, null);
        dVarD.t(PhotoPassConstants.TITUS_HEADER_DATE, this.formatHelper.applyOneClickPurchaseDate(purchaseDate));
        dVarD.t(PhotoPassConstants.TITUS_HEADER_PRODUCT_SKU, sku);
        dVarD.f(PhotoPassConstants.INSTANCE.getTITUS_FIND_PRODUCT_BY_ID_URL());
        dVarD.y(new h.a(new PhotoPassModelValidator()));
        e0<TitusProduct> e0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }

    @Override // com.disney.wdpro.photopass.services.apiclient.titus.TitusApiClient
    @NotNull
    public e0<TitusPaymentSession> initializePaymentSession(@NotNull TitusOrderRequest orderRequest, @NotNull String conversationID) {
        Intrinsics.checkNotNullParameter(orderRequest, "orderRequest");
        Intrinsics.checkNotNullParameter(conversationID, "conversationID");
        l.d dVarD = x.a.d(this.oauthApiClient.d(this.urlProvider.titusBaseServiceUrl(), TitusPaymentSession.class), (List) null, 1, (Object) null);
        dVarD.d();
        dVarD.m();
        HttpRequestBuilderKt.withTitusBaseHeaders$default(dVarD, conversationID, null, 2, null);
        dVarD.t(PhotoPassConstants.TITUS_X_USER_ID, this.oauthManager.getUserSwid());
        dVarD.o();
        dVarD.f(PhotoPassConstants.INSTANCE.getTITUS_INIT_PAYMENT_SESSION_URL());
        dVarD.y(new h.a(new PhotoPassModelValidator()));
        dVarD.p(orderRequest);
        e0<TitusPaymentSession> e0VarI = dVarD.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public TitusApiClient m189noCache() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NotImplementedError */
    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public TitusApiClient m190preload() throws NotImplementedError {
        throw new NotImplementedError("An operation is not implemented: Not yet implemented");
    }
}
