package com.disney.wdpro.opp.dine.mvvm.product.domain.ext;

import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.domain.model.PriceSumCustomized;
import com.disney.wdpro.opp.dine.ui.model.ComboModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModelsWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.RequiredModifierRecyclerModel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u0000*\n\u0000\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u001a\u0010\u0010\u0004\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00060\u0002\u001a\u0010\u0010\u0007\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\b0\u0002\u001a\n\u0010\t\u001a\u00020\n*\u00020\u000b¨\u0006\f"}, d2 = {"getPriceSum", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "getOptionalPriceSumCustomized", "Lcom/disney/wdpro/opp/dine/mvvm/product/domain/model/PriceSumCustomized;", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;", "getComboPriceSumCustomized", "Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", "toProductModifierItemRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "opp-dine-ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderListModifierExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderListModifierExt.kt\ncom/disney/wdpro/opp/dine/mvvm/product/domain/ext/MobileOrderListModifierExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n1869#2,2:120\n1869#2,2:122\n1869#2,2:124\n*S KotlinDebug\n*F\n+ 1 MobileOrderListModifierExt.kt\ncom/disney/wdpro/opp/dine/mvvm/product/domain/ext/MobileOrderListModifierExtKt\n*L\n23#1:120,2\n50#1:122,2\n78#1:124,2\n*E\n"})
public final class MobileOrderListModifierExtKt {
    @NotNull
    public static final PriceSumCustomized getComboPriceSumCustomized(@NotNull List<? extends ComboModifierRecyclerModel> list) {
        ProductModifierItemRecyclerModel productModifierItemRecyclerModel;
        Intrinsics.checkNotNullParameter(list, "<this>");
        int priceSum = 0;
        boolean zIsCustomized = false;
        for (ComboModifierRecyclerModel comboModifierRecyclerModel : list) {
            List requiredModifierRecyclerModels = comboModifierRecyclerModel.getRequiredModifierRecyclerModels();
            List list2 = requiredModifierRecyclerModels;
            if (list2 != null && !list2.isEmpty()) {
                priceSum += getPriceSum(requiredModifierRecyclerModels);
            }
            String selectedModifierId = comboModifierRecyclerModel.getSelectedModifierId();
            Map modifierMap = comboModifierRecyclerModel.getModifierMap();
            if (selectedModifierId != null && selectedModifierId.length() != 0 && modifierMap != null && !modifierMap.isEmpty() && (productModifierItemRecyclerModel = (ProductModifierItemRecyclerModel) modifierMap.get(selectedModifierId)) != null) {
                priceSum += productModifierItemRecyclerModel.getPrice();
            }
            if (priceSum > 0) {
                zIsCustomized = true;
            }
            OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper = comboModifierRecyclerModel.getOptionalModifierRecyclerModelsWrapper();
            if (optionalModifierRecyclerModelsWrapper != null) {
                List optionalModifierRecyclerModels = optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels();
                Intrinsics.checkNotNullExpressionValue(optionalModifierRecyclerModels, "getOptionalModifierRecyclerModels(...)");
                PriceSumCustomized optionalPriceSumCustomized = getOptionalPriceSumCustomized(optionalModifierRecyclerModels);
                priceSum += optionalPriceSumCustomized.getPriceSum();
                zIsCustomized = optionalPriceSumCustomized.isCustomized();
            }
        }
        return new PriceSumCustomized(priceSum, zIsCustomized);
    }

    @NotNull
    public static final PriceSumCustomized getOptionalPriceSumCustomized(@NotNull List<? extends OptionalModifierRecyclerModel> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        int price = 0;
        boolean z = false;
        for (OptionalModifierRecyclerModel optionalModifierRecyclerModel : list) {
            ProductModifierItemRecyclerModel selectedModifier = optionalModifierRecyclerModel.getSelectedModifier();
            if (selectedModifier != null) {
                price += selectedModifier.getPrice();
            }
            if (optionalModifierRecyclerModel.isCustomized()) {
                z = true;
            }
        }
        return new PriceSumCustomized(price, z);
    }

    public static final int getPriceSum(@Nullable List<? extends RequiredModifierRecyclerModel> list) {
        int price = 0;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ProductModifierItemRecyclerModel selectedModifier = ((RequiredModifierRecyclerModel) it.next()).getSelectedModifier();
                if (selectedModifier != null) {
                    price += selectedModifier.getPrice();
                }
            }
        }
        return price;
    }

    @NotNull
    public static final ProductModifierItemRecyclerModel toProductModifierItemRecyclerModel(@NotNull MenuProduct menuProduct) {
        Intrinsics.checkNotNullParameter(menuProduct, "<this>");
        ProductModifierItemRecyclerModel productModifierItemRecyclerModelBuild = new ProductModifierItemRecyclerModel.Builder().setId(menuProduct.getId()).setSkuId(menuProduct.getSkuId()).setName(menuProduct.getName()).setPrice(menuProduct.getPrice()).setMenuProduct(menuProduct).build();
        Intrinsics.checkNotNullExpressionValue(productModifierItemRecyclerModelBuild, "build(...)");
        return productModifierItemRecyclerModelBuild;
    }
}
