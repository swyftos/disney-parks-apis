package com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.ServerResponseException;
import com.disney.wdpro.opp.dine.data.services.order.mappers.VnCart2Mapper;
import com.disney.wdpro.opp.dine.data.services.order.mappers.VnMenuMapper;
import com.disney.wdpro.opp.dine.data.services.order.model.Cart;
import com.disney.wdpro.opp.dine.data.services.order.model.Facility;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.util.OppServicesCrashHelper;
import com.disney.wdpro.opp.dine.data.services.util.venuenext.SyncFMCallback;
import com.disney.wdpro.opp.dine.mvvm.cart.domain.entity.CartUpsellWrapper;
import com.disney.wdpro.opp.dine.service.manager.VnManager;
import com.google.gson.Gson;
import com.venuenext.vndisneywrapper.FMDataFacade;
import com.venuenext.vnfmdata.data.Menu;
import com.venuenext.vnfmdata.data.ProductGroup;
import com.venuenext.vnfmdata.data.Stand;
import com.venuenext.vnfmdata.utils.Utils;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0096@¢\u0006\u0002\u0010\u0019J\u0016\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\"\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApiImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApi;", "crashHelper", "Lcom/disney/wdpro/opp/dine/data/services/util/OppServicesCrashHelper;", "gson", "Lcom/google/gson/Gson;", "vnManager", "Lcom/disney/wdpro/opp/dine/service/manager/VnManager;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/util/OppServicesCrashHelper;Lcom/google/gson/Gson;Lcom/disney/wdpro/opp/dine/service/manager/VnManager;)V", "vnRecommendationsCallback", "Lcom/disney/wdpro/opp/dine/data/services/util/venuenext/SyncFMCallback;", "Lcom/venuenext/vnfmdata/utils/Utils$Recommendations$Suggestion;", "getVnRecommendationsCallback$annotations", "()V", "getVnRecommendationsCallback", "()Lcom/disney/wdpro/opp/dine/data/services/util/venuenext/SyncFMCallback;", "getCartUpsell", "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/CartUpsellWrapper;", "facility", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "cart", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;", "useDinePlanUpsell", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;Lcom/disney/wdpro/opp/dine/data/services/order/model/Cart;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getListGuestAffiliations", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCartUpsellApiImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CartUpsellApiImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApiImpl\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,118:1\n37#2,2:119\n*S KotlinDebug\n*F\n+ 1 CartUpsellApiImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/cart_shared/data/api/upsell/CartUpsellApiImpl\n*L\n55#1:119,2\n*E\n"})
public final class CartUpsellApiImpl implements CartUpsellApi {
    public static final int $stable = 8;

    @NotNull
    private final OppServicesCrashHelper crashHelper;

    @NotNull
    private final Gson gson;

    @NotNull
    private final VnManager vnManager;

    @NotNull
    private final SyncFMCallback<Utils.Recommendations.Suggestion> vnRecommendationsCallback;

    @Inject
    public CartUpsellApiImpl(@NotNull OppServicesCrashHelper oppServicesCrashHelper, @NotNull Gson gson, @NotNull VnManager vnManager) {
        Intrinsics.checkNotNullParameter(oppServicesCrashHelper, "crashHelper");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(vnManager, "vnManager");
        this.crashHelper = oppServicesCrashHelper;
        this.gson = gson;
        this.vnManager = vnManager;
        this.vnRecommendationsCallback = new SyncFMCallback<>();
    }

    private final List<String> getListGuestAffiliations(Facility facility) {
        List affiliations = facility.getAffiliations();
        if (affiliations == null || affiliations.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        List<String> affiliations2 = facility.getAffiliations();
        Intrinsics.checkNotNullExpressionValue(affiliations2, "getAffiliations(...)");
        return affiliations2;
    }

    public static /* synthetic */ void getVnRecommendationsCallback$annotations() {
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.cart_shared.data.api.upsell.CartUpsellApi
    @Nullable
    public Object getCartUpsell(@NotNull Facility facility, @NotNull Cart cart, boolean z, @NotNull Continuation<? super CartUpsellWrapper> continuation) {
        IllegalStateException illegalStateException;
        IllegalStateException illegalStateException2;
        Menu vnMenuFromStand;
        ProductGroup productGroup;
        MenuProduct menuProductBuildUpsellProduct = null;
        try {
            if (this.vnManager.isInitialized()) {
                Stand vnStand = facility.getVnStand();
                if (vnStand == null || (vnMenuFromStand = VnMenuMapper.getVnMenuFromStand(vnStand)) == null) {
                    illegalStateException2 = new IllegalStateException("Unable to fetch cart upsell. Failed to build request data.");
                } else {
                    FMDataFacade.getInstance().loadRecommendations(VnCart2Mapper.fillVnCart(FMDataFacade.getInstance().createCart(cart.getOrderUuid(), vnStand, vnMenuFromStand), cart), (String[]) getListGuestAffiliations(facility).toArray(new String[0]), z, this.vnRecommendationsCallback.getFMCallback());
                    Object result = this.vnRecommendationsCallback.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    Utils.Recommendations.Suggestion suggestion = (Utils.Recommendations.Suggestion) result;
                    if (suggestion.getItems().isEmpty()) {
                        return new CartUpsellWrapper(null, null);
                    }
                    ProductGroup.List productGroups = vnMenuFromStand.getProductGroups(suggestion.getItems());
                    if (productGroups == null || productGroups.isEmpty() || productGroups == null || (productGroup = (ProductGroup) productGroups.get(0)) == null) {
                        illegalStateException2 = new IllegalStateException("Unable to transform cart upsell response to menu product.");
                    } else {
                        menuProductBuildUpsellProduct = VnMenuMapper.buildUpsellProduct(productGroup, vnMenuFromStand.getMajorCategories(), facility.getId(), this.crashHelper, this.gson);
                        illegalStateException2 = null;
                    }
                }
            } else {
                illegalStateException2 = new IllegalStateException("Unable to fetch cart upsell. VenueNext SDK is not initialized.");
            }
        } catch (SocketTimeoutException e) {
            illegalStateException = new IllegalStateException("Connection timed out while fetching cart upsell", e);
            illegalStateException2 = illegalStateException;
        } catch (IOException e2) {
            illegalStateException = new IllegalStateException("Network error occurred while fetching cart upsell", e2);
            illegalStateException2 = illegalStateException;
        } catch (Exception e3) {
            String message = e3.getMessage();
            if (message == null) {
                message = "An unexpected error occurred while fetching cart upsell";
            }
            illegalStateException = new IllegalStateException(message, e3);
            illegalStateException2 = illegalStateException;
        } catch (ServerResponseException e4) {
            String message2 = e4.getMessage();
            if (message2 == null) {
                message2 = "HTTP error status code: " + e4.getHttpStatusCode() + " while fetching cart upsell";
            }
            illegalStateException = new IllegalStateException(message2, e4);
            illegalStateException2 = illegalStateException;
        }
        return new CartUpsellWrapper(menuProductBuildUpsellProduct, illegalStateException2);
    }

    @NotNull
    public final SyncFMCallback<Utils.Recommendations.Suggestion> getVnRecommendationsCallback() {
        return this.vnRecommendationsCallback;
    }
}
