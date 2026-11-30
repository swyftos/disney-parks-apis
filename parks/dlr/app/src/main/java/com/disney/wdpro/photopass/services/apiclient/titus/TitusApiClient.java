package com.disney.wdpro.photopass.services.apiclient.titus;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.midichlorian.annotations.Cacheable;
import com.disney.wdpro.photopass.services.apiclient.PhotoPassCacheRegions;
import com.disney.wdpro.photopass.services.model.titus.TitusOrder;
import com.disney.wdpro.photopass.services.model.titus.TitusPaymentSession;
import com.disney.wdpro.photopass.services.model.titus.TitusProduct;
import com.disney.wdpro.photopass.services.model.titus.request.TitusConfirmOrderRequest;
import com.disney.wdpro.photopass.services.model.titus.request.TitusItemRequest;
import com.disney.wdpro.photopass.services.model.titus.request.TitusOrderRequest;
import com.google.ar.core.ImageMetadata;
import java.io.IOException;
import java.util.Date;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J/\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H'¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0018\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H&¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/photopass/services/apiclient/titus/TitusApiClient;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "", "sku", "Ljava/util/Date;", "purchaseDate", "conversationID", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/photopass/services/model/titus/TitusProduct;", "findProductById", "(Ljava/lang/String;Ljava/util/Date;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/photopass/services/model/titus/request/TitusItemRequest;", "itemRequest", "Lcom/disney/wdpro/photopass/services/model/titus/TitusOrder;", "addItemToOrder", "(Lcom/disney/wdpro/photopass/services/model/titus/request/TitusItemRequest;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/photopass/services/model/titus/request/TitusOrderRequest;", "orderRequest", "Lcom/disney/wdpro/photopass/services/model/titus/TitusPaymentSession;", "initializePaymentSession", "(Lcom/disney/wdpro/photopass/services/model/titus/request/TitusOrderRequest;Ljava/lang/String;)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/photopass/services/model/titus/request/TitusConfirmOrderRequest;", "confirmOrderRequest", "orderId", "confirmOrder", "(Lcom/disney/wdpro/photopass/services/model/titus/request/TitusConfirmOrderRequest;Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/photopass/services/model/titus/TitusOrder;", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public interface TitusApiClient extends CacheContextModifier<TitusApiClient> {
    @NotNull
    f0<TitusOrder> addItemToOrder(@NotNull TitusItemRequest itemRequest, @NotNull String conversationID) throws IOException;

    @Nullable
    TitusOrder confirmOrder(@NotNull TitusConfirmOrderRequest confirmOrderRequest, @NotNull String orderId, @NotNull String conversationID) throws IOException;

    @Cacheable(region = PhotoPassCacheRegions.TITUS_CACHE_REGION)
    @NotNull
    f0<TitusProduct> findProductById(@NotNull String sku, @NotNull Date purchaseDate, @NotNull String conversationID) throws IOException;

    @NotNull
    f0<TitusPaymentSession> initializePaymentSession(@NotNull TitusOrderRequest orderRequest, @NotNull String conversationID) throws IOException;
}
