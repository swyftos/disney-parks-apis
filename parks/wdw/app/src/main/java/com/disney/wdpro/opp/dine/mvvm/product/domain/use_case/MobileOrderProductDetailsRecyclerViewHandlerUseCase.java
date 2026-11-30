package com.disney.wdpro.opp.dine.mvvm.product.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.DinePlanBannerStatus;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductState;
import com.disney.wdpro.opp.dine.ui.model.ComboModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModelsWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductDetailsRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import java.util.HashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001Jp\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2&\u0010\u000f\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010j\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011\u0018\u0001`\u00122\u0006\u0010\u0013\u001a\u00020\u0007H&J*\u0010\u0014\u001a\u00020\u00152\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0013\u001a\u00020\u0007H&J\u001a\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H&J\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001e\u001a\u00020\u0005H&J\u001e\u0010\u001f\u001a\u0004\u0018\u00010\u001d2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010 H&J\"\u0010!\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u001aH&J>\u0010#\u001a\u00020$2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\"\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00110\u0010j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0011`\u0012H&J\u001c\u0010%\u001a\u00020$2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010&H&J.\u0010'\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010&2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&J\u001a\u0010(\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H&J,\u0010)\u001a\u00020$2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0016\u001a\u00020&2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\"\u001a\u00020\u001aH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006*À\u0006\u0001"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCase;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "createProductDetailsRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "customLabel", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "gifLoopCount", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dinePlanBannerStatus", "Lcom/disney/wdpro/opp/dine/common/DinePlanBannerStatus;", "productState", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;", "menuProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "linkedProduct", "selectedModifiers", "Ljava/util/HashMap;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;", "Lkotlin/collections/HashMap;", "requiredModifierAdapterViewType", "handleComboMealSelection", "Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", "modifier", "selectedModifierItem", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;", "checkAreAllModifiersSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "productDetailsRecyclerModelWrapper", "findOptionalModifiersWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;", "parentId", "onOptionalModifierContainerSelected", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;", "updateProductPriceView", "isComboMealModifier", "restoreSelectedModifiers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "collapseAllModifiers", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", "onUpsellModifierSelected", "isParentItemUpsellOptionSelected", "selectModifierUpsell", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface MobileOrderProductDetailsRecyclerViewHandlerUseCase {
    boolean checkAreAllModifiersSelected(@NotNull ProductState productState, @Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper);

    void collapseAllModifiers(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @Nullable ProductModifierRecyclerModel modifier);

    @NotNull
    ProductDetailsRecyclerModelWrapper createProductDetailsRecyclerModel(@Nullable String customLabel, int gifLoopCount, @Nullable DinePlanBannerStatus dinePlanBannerStatus, @NotNull ProductState productState, @Nullable MenuProduct menuProduct, @Nullable MenuProduct linkedProduct, @Nullable HashMap<String, CartEntryModifier> selectedModifiers, int requiredModifierAdapterViewType);

    @Nullable
    OptionalModifierRecyclerModelsWrapper findOptionalModifiersWrapper(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @NotNull String parentId);

    @NotNull
    ComboModifierRecyclerModel handleComboMealSelection(@NotNull ProductState productState, @NotNull ComboModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem, int requiredModifierAdapterViewType);

    int isParentItemUpsellOptionSelected(@NotNull ProductState productState, @Nullable ProductModifierItemRecyclerModel selectedModifierItem);

    @Nullable
    OptionalModifierRecyclerModelsWrapper onOptionalModifierContainerSelected(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @Nullable OptionalModifierRecyclerModel modifier);

    boolean onUpsellModifierSelected(@NotNull ProductState productState, @Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @Nullable ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem);

    void restoreSelectedModifiers(@NotNull ProductState productState, @Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @NotNull HashMap<String, CartEntryModifier> selectedModifiers);

    void selectModifierUpsell(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @NotNull ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem, boolean isComboMealModifier);

    int updateProductPriceView(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @NotNull ProductState productState, boolean isComboMealModifier);
}
