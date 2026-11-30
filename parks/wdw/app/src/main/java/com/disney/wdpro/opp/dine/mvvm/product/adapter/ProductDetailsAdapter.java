package com.disney.wdpro.opp.dine.mvvm.product.adapter;

import androidx.collection.m1;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.R;
import com.disney.wdpro.opp.dine.mvvm.menu.adapter.MenuViewAdapter;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductDinePlanBannerRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductDisplayRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ComboModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModelsWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductCustomizationsHeaderRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductDetailsRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductQuantityRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductUpsellRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.RequiredModifierRecyclerModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0019\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u00142\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u00142\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u001fH\u0002¢\u0006\u0004\b\"\u0010#J'\u0010(\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$2\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u001fH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020$2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J'\u00101\u001a\u00020$2\u0006\u0010.\u001a\u00020$2\u000e\u00100\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010/0\u001fH\u0002¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\u00142\u0006\u0010.\u001a\u00020$2\u0006\u00103\u001a\u00020/H\u0002¢\u0006\u0004\b4\u00105J)\u0010:\u001a\u00020$2\u0006\u00106\u001a\u00020$2\b\u00108\u001a\u0004\u0018\u0001072\u0006\u00109\u001a\u000207H\u0002¢\u0006\u0004\b:\u0010;J\u001d\u0010=\u001a\u00020\u00142\f\u0010<\u001a\b\u0012\u0004\u0012\u0002070\u001fH\u0002¢\u0006\u0004\b=\u0010#J\u0017\u0010?\u001a\u00020$2\u0006\u0010>\u001a\u000207H\u0002¢\u0006\u0004\b?\u0010@J\u001f\u0010D\u001a\u00020\u00142\u0006\u0010A\u001a\u00020$2\b\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\bD\u0010EJ\r\u0010F\u001a\u00020\u0014¢\u0006\u0004\bF\u0010\u0016J\u001d\u0010J\u001a\u00020\u00142\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020$¢\u0006\u0004\bJ\u0010KJ\u0015\u0010M\u001a\u00020\u00142\u0006\u0010L\u001a\u00020*¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020$2\u0006\u0010L\u001a\u00020*¢\u0006\u0004\bO\u0010-J\u0015\u0010P\u001a\u00020\u00142\u0006\u0010L\u001a\u00020*¢\u0006\u0004\bP\u0010NJ\u0017\u0010R\u001a\u00020$2\b\u0010Q\u001a\u0004\u0018\u000107¢\u0006\u0004\bR\u0010@J\r\u0010S\u001a\u00020\u0014¢\u0006\u0004\bS\u0010\u0016R \u0010U\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020/0T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010H\u001a\u0004\u0018\u00010G8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010W¨\u0006X"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDetailsAdapter;", "Lcom/disney/wdpro/commons/adapter/b;", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;", "customizationListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;", "requiredModifierActionsListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$ActionsListener;", "singleRequiredModifiersListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;", "optionalModifiersListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;", "upsellListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ActionListener;", "quantityListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ActionListener;", "inlineDisclaimerListener", "Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ActionListener;", "productDisplayListener", "<init>", "(Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductCustomizationsHeaderDA$ActionsListener;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/RequiredModifiersDA$RequiredModifierActionsListener;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/SingleRequiredModifiersDA$ActionsListener;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/OptionalModifiersDA$ActionsListener;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductModifierViewHolder$ActionsListener;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductQuantityDA$ActionListener;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductInlineDisclaimerDA$ActionListener;Lcom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDisplayDA$ActionListener;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "setViewsForNormalProduct", "()V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductQuantityRecyclerModel;", "quantityRecyclerModel", "setQuantityStepper", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductQuantityRecyclerModel;)V", "Lcom/disney/wdpro/opp/dine/ui/model/ProductUpsellRecyclerModel;", "inlineUpsell", "setInlineUpsell", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductUpsellRecyclerModel;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "requiredModifiers", "setRequiredModifiers", "(Ljava/util/List;)V", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "indexStart", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;", "optionalModifiers", "addOptionalModifiers", "(ILjava/util/List;)V", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;", "optionalModifierRecyclerModelsWrapper", "findOptionalModifersHeaderPosition", "(Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;)I", "index", "Lcom/disney/wdpro/commons/adapter/g;", "recyclerViewTypeList", "addAllItem", "(ILjava/util/List;)I", "recyclerViewType", "addItem", "(ILcom/disney/wdpro/commons/adapter/g;)V", "indexPosition", "Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", "oldRecyclerModel", "comboModifierRecyclerModel", "setOrUpdateComboModifier", "(ILcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;)I", "comboModifiers", "setViewsForComboMeal", "recyclerModel", "removeComboModifierItems", "(Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;)I", "price", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "subtitleCustomized", "updatePriceAndSubtitleCustom", "(ILjava/lang/String;)V", "hideSubtitleCustom", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "productDetailsRecyclerModelWrapper", "priceSum", "setProductDetails", "(Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;I)V", "optionalModifiersWrapper", "updateCustomizationsSection", "(Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;)V", "openCustomizationsSection", "closeCustomizationsSection", "newComboModifierRecyclerModel", "updateComboModifiers", "updateUpsellSelectedModifier", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "customizationSectionPositionStartMap", "Ljava/util/Map;", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nProductDetailsAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProductDetailsAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDetailsAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,474:1\n295#2,2:475\n360#2,7:478\n1#3:477\n*S KotlinDebug\n*F\n+ 1 ProductDetailsAdapter.kt\ncom/disney/wdpro/opp/dine/mvvm/product/adapter/ProductDetailsAdapter\n*L\n121#1:475,2\n413#1:478,7\n*E\n"})
public final class ProductDetailsAdapter extends com.disney.wdpro.commons.adapter.b {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, com.disney.wdpro.commons.adapter.g> customizationSectionPositionStartMap;

    @Nullable
    private ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper;

    public ProductDetailsAdapter(@NotNull ProductCustomizationsHeaderDA.ActionsListener actionsListener, @NotNull RequiredModifiersDA.RequiredModifierActionsListener requiredModifierActionsListener, @NotNull SingleRequiredModifiersDA.ActionsListener actionsListener2, @NotNull OptionalModifiersDA.ActionsListener actionsListener3, @NotNull ProductModifierViewHolder.ActionsListener actionsListener4, @NotNull ProductQuantityDA.ActionListener actionListener, @NotNull ProductInlineDisclaimerDA.ActionListener actionListener2, @NotNull ProductDisplayDA.ActionListener actionListener3) {
        Intrinsics.checkNotNullParameter(actionsListener, "customizationListener");
        Intrinsics.checkNotNullParameter(requiredModifierActionsListener, "requiredModifierActionsListener");
        Intrinsics.checkNotNullParameter(actionsListener2, "singleRequiredModifiersListener");
        Intrinsics.checkNotNullParameter(actionsListener3, "optionalModifiersListener");
        Intrinsics.checkNotNullParameter(actionsListener4, "upsellListener");
        Intrinsics.checkNotNullParameter(actionListener, "quantityListener");
        Intrinsics.checkNotNullParameter(actionListener2, "inlineDisclaimerListener");
        Intrinsics.checkNotNullParameter(actionListener3, "productDisplayListener");
        this.customizationSectionPositionStartMap = new HashMap();
        m1 m1Var = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters = m1Var;
        m1Var.k(ProductDinePlanBannerDA.VIEW_TYPE, new ProductDinePlanBannerDA());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(ProductDisplayDA.VIEW_TYPE, new ProductDisplayDA(actionListener3));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(ProductQuantityDA.VIEW_TYPE, new ProductQuantityDA(actionListener));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(InlineUpsellDA.VIEW_TYPE, new InlineUpsellDA(actionsListener4));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(RequiredModifiersDA.VIEW_TYPE, new RequiredModifiersDA(requiredModifierActionsListener));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(SingleRequiredModifiersDA.VIEW_TYPE, new SingleRequiredModifiersDA(actionsListener2));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(OptionalModifiersDA.VIEW_TYPE, new OptionalModifiersDA(actionsListener3));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(ProductCustomizationsHeaderDA.VIEW_TYPE, new ProductCustomizationsHeaderDA(actionsListener));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(ComboModifiersDA.VIEW_TYPE, new ComboModifiersDA(requiredModifierActionsListener));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(MenuViewAdapter.INSTANCE.getMENU_FOOTER_ALLERGIES_VIEW_TYPE().getViewType(), new com.disney.wdpro.commons.adapter.f(R.layout.opp_dine_menu_footer_allergy_section));
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(ProductDisclaimerDA.VIEW_TYPE, new ProductDisclaimerDA());
        ((com.disney.wdpro.commons.adapter.e) this).delegateAdapters.k(ProductInlineDisclaimerDA.VIEW_TYPE, new ProductInlineDisclaimerDA(actionListener2));
        m1 m1Var2 = new m1(0, 1, (DefaultConstructorMarker) null);
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters = m1Var2;
        m1Var2.k(ProductDisplayDA.VIEW_TYPE, new ProductDisplayAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(ProductQuantityDA.VIEW_TYPE, new ProductQuantityAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(RequiredModifiersDA.VIEW_TYPE, new RequiredModifierAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(OptionalModifiersDA.VIEW_TYPE, new OptionalModifierAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(ProductCustomizationsHeaderDA.VIEW_TYPE, new ProductCustomizationsHeaderAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(InlineUpsellDA.VIEW_TYPE, new ModifierAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(SingleRequiredModifiersDA.VIEW_TYPE, new SingleModifierAccessibilityDA());
        ((com.disney.wdpro.commons.adapter.b) this).accessibilityDelegateAdapters.k(ComboModifiersDA.VIEW_TYPE, new ModifierAccessibilityDA());
    }

    private final int addAllItem(int index, List<? extends com.disney.wdpro.commons.adapter.g> recyclerViewTypeList) {
        if (index == -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(recyclerViewTypeList);
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.addAll(index, recyclerViewTypeList);
        }
        return recyclerViewTypeList.size();
    }

    private final void addItem(int index, com.disney.wdpro.commons.adapter.g recyclerViewType) {
        if (index == -1) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(recyclerViewType);
        } else {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(index, recyclerViewType);
        }
    }

    private final void addOptionalModifiers(int indexStart, List<? extends OptionalModifierRecyclerModel> optionalModifiers) {
        if (optionalModifiers.size() <= 0) {
            return;
        }
        if (indexStart == ((com.disney.wdpro.commons.adapter.e) this).items.size()) {
            indexStart = -1;
        }
        addAllItem(indexStart, optionalModifiers);
    }

    private final int findOptionalModifersHeaderPosition(OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper) {
        com.disney.wdpro.commons.adapter.g gVar = this.customizationSectionPositionStartMap.get(optionalModifierRecyclerModelsWrapper.getParentId());
        if (gVar == null) {
            return -1;
        }
        return ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(gVar);
    }

    private final int removeComboModifierItems(ComboModifierRecyclerModel recyclerModel) {
        int i;
        int size;
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            ComboModifierRecyclerModel comboModifierRecyclerModel = (com.disney.wdpro.commons.adapter.g) it.next();
            if ((comboModifierRecyclerModel instanceof ComboModifierRecyclerModel) && Intrinsics.areEqual(comboModifierRecyclerModel.getId(), recyclerModel.getId())) {
                break;
            }
            i2++;
        }
        if (i2 == -1 || (i = i2 + 1) >= ((com.disney.wdpro.commons.adapter.e) this).items.size()) {
            return i2;
        }
        if (recyclerModel.getProductUpsellRecyclerModel() != null) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(i);
            size = 1;
        } else {
            size = 0;
        }
        List requiredModifierRecyclerModels = recyclerModel.getRequiredModifierRecyclerModels();
        Intrinsics.checkNotNullExpressionValue(requiredModifierRecyclerModels, "getRequiredModifierRecyclerModels(...)");
        List list2 = requiredModifierRecyclerModels;
        if (!list2.isEmpty()) {
            int size2 = list2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                ((com.disney.wdpro.commons.adapter.e) this).items.remove(i);
                size++;
            }
        }
        OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper = recyclerModel.getOptionalModifierRecyclerModelsWrapper();
        if (optionalModifierRecyclerModelsWrapper != null) {
            List optionalModifierRecyclerModels = optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels();
            Intrinsics.checkNotNullExpressionValue(optionalModifierRecyclerModels, "getOptionalModifierRecyclerModels(...)");
            if (!optionalModifierRecyclerModels.isEmpty() && i < ((com.disney.wdpro.commons.adapter.e) this).items.size() && (((com.disney.wdpro.commons.adapter.e) this).items.get(i) instanceof ProductCustomizationsHeaderRecyclerModel)) {
                Object objRemove = ((com.disney.wdpro.commons.adapter.e) this).items.remove(i);
                Intrinsics.checkNotNull(objRemove, "null cannot be cast to non-null type com.disney.wdpro.opp.dine.ui.model.ProductCustomizationsHeaderRecyclerModel");
                final ProductCustomizationsHeaderRecyclerModel productCustomizationsHeaderRecyclerModel = (ProductCustomizationsHeaderRecyclerModel) objRemove;
                size++;
                if (productCustomizationsHeaderRecyclerModel.isExpanded()) {
                    int size3 = ((com.disney.wdpro.commons.adapter.e) this).items.size();
                    List list3 = ((com.disney.wdpro.commons.adapter.e) this).items;
                    Intrinsics.checkNotNullExpressionValue(list3, "items");
                    CollectionsKt.removeAll(list3, new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.product.adapter.c
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(ProductDetailsAdapter.removeComboModifierItems$lambda$1(productCustomizationsHeaderRecyclerModel, (com.disney.wdpro.commons.adapter.g) obj));
                        }
                    });
                    size += size3 - ((com.disney.wdpro.commons.adapter.e) this).items.size();
                }
            }
        }
        notifyItemRangeRemoved(i, size);
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean removeComboModifierItems$lambda$1(ProductCustomizationsHeaderRecyclerModel productCustomizationsHeaderRecyclerModel, com.disney.wdpro.commons.adapter.g gVar) {
        return (gVar instanceof OptionalModifierRecyclerModel) && Intrinsics.areEqual(((OptionalModifierRecyclerModel) gVar).getParentId(), productCustomizationsHeaderRecyclerModel.getParentId());
    }

    private final void setInlineUpsell(ProductUpsellRecyclerModel inlineUpsell) {
        if (inlineUpsell != null) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(inlineUpsell);
        }
    }

    private final int setOrUpdateComboModifier(int indexPosition, ComboModifierRecyclerModel oldRecyclerModel, ComboModifierRecyclerModel comboModifierRecyclerModel) {
        int iAddAllItem;
        if (oldRecyclerModel == null) {
            addItem(indexPosition, comboModifierRecyclerModel);
            iAddAllItem = 1;
        } else {
            ComboModifierRecyclerModel comboModifierRecyclerModel2 = (com.disney.wdpro.commons.adapter.g) ((com.disney.wdpro.commons.adapter.e) this).items.get(indexPosition);
            if ((comboModifierRecyclerModel2 instanceof ComboModifierRecyclerModel) && Intrinsics.areEqual(comboModifierRecyclerModel2.getId(), oldRecyclerModel.getId())) {
                ((com.disney.wdpro.commons.adapter.e) this).items.set(indexPosition, comboModifierRecyclerModel);
                indexPosition++;
            }
            iAddAllItem = 0;
        }
        boolean z = indexPosition == -1;
        if (comboModifierRecyclerModel.getProductUpsellRecyclerModel() != null) {
            int i = z ? -1 : indexPosition + iAddAllItem;
            ProductUpsellRecyclerModel productUpsellRecyclerModel = comboModifierRecyclerModel.getProductUpsellRecyclerModel();
            Intrinsics.checkNotNullExpressionValue(productUpsellRecyclerModel, "getProductUpsellRecyclerModel(...)");
            addItem(i, productUpsellRecyclerModel);
            iAddAllItem++;
        }
        List<? extends com.disney.wdpro.commons.adapter.g> requiredModifierRecyclerModels = comboModifierRecyclerModel.getRequiredModifierRecyclerModels();
        Intrinsics.checkNotNullExpressionValue(requiredModifierRecyclerModels, "getRequiredModifierRecyclerModels(...)");
        if (!requiredModifierRecyclerModels.isEmpty()) {
            iAddAllItem += addAllItem(z ? -1 : indexPosition + iAddAllItem, requiredModifierRecyclerModels);
        }
        OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper = comboModifierRecyclerModel.getOptionalModifierRecyclerModelsWrapper();
        if (optionalModifierRecyclerModelsWrapper == null) {
            return iAddAllItem;
        }
        List<? extends com.disney.wdpro.commons.adapter.g> optionalModifierRecyclerModels = optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels();
        Intrinsics.checkNotNullExpressionValue(optionalModifierRecyclerModels, "getOptionalModifierRecyclerModels(...)");
        if (optionalModifierRecyclerModels.isEmpty()) {
            return iAddAllItem;
        }
        int i2 = z ? -1 : indexPosition + iAddAllItem;
        ProductCustomizationsHeaderRecyclerModel productCustomizationsHeaderRecyclerModel = optionalModifierRecyclerModelsWrapper.getProductCustomizationsHeaderRecyclerModel();
        Intrinsics.checkNotNullExpressionValue(productCustomizationsHeaderRecyclerModel, "getProductCustomizationsHeaderRecyclerModel(...)");
        addItem(i2, productCustomizationsHeaderRecyclerModel);
        int i3 = iAddAllItem + 1;
        this.customizationSectionPositionStartMap.put(optionalModifierRecyclerModelsWrapper.getParentId(), optionalModifierRecyclerModelsWrapper.getProductCustomizationsHeaderRecyclerModel());
        if (optionalModifierRecyclerModelsWrapper.shouldOpenCustomizer()) {
            return i3 + addAllItem(z ? -1 : indexPosition + i3, optionalModifierRecyclerModels);
        }
        return i3;
    }

    private final void setQuantityStepper(ProductQuantityRecyclerModel quantityRecyclerModel) {
        if (quantityRecyclerModel == null) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.add(quantityRecyclerModel);
    }

    private final void setRequiredModifiers(List<? extends RequiredModifierRecyclerModel> requiredModifiers) {
        List<? extends RequiredModifierRecyclerModel> list = requiredModifiers;
        if (list == null || list.isEmpty()) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.addAll(list);
    }

    private final void setViewsForComboMeal(List<? extends ComboModifierRecyclerModel> comboModifiers) {
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        setInlineUpsell(productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getProductUpsellRecyclerModel() : null);
        if (comboModifiers.isEmpty()) {
            return;
        }
        Iterator<? extends ComboModifierRecyclerModel> it = comboModifiers.iterator();
        while (it.hasNext()) {
            setOrUpdateComboModifier(-1, null, it.next());
        }
    }

    private final void setViewsForNormalProduct() {
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        setInlineUpsell(productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getProductUpsellRecyclerModel() : null);
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper2 = this.productDetailsRecyclerModelWrapper;
        setRequiredModifiers(productDetailsRecyclerModelWrapper2 != null ? productDetailsRecyclerModelWrapper2.getRequiredModifierRecyclerModels() : null);
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper3 = this.productDetailsRecyclerModelWrapper;
        OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper = productDetailsRecyclerModelWrapper3 != null ? productDetailsRecyclerModelWrapper3.getOptionalModifierRecyclerModelsWrapper() : null;
        if (optionalModifierRecyclerModelsWrapper == null || !optionalModifierRecyclerModelsWrapper.shouldDisplayCustomizationHeader()) {
            return;
        }
        com.disney.wdpro.commons.adapter.g productCustomizationsHeaderRecyclerModel = optionalModifierRecyclerModelsWrapper.getProductCustomizationsHeaderRecyclerModel();
        ((com.disney.wdpro.commons.adapter.e) this).items.add(productCustomizationsHeaderRecyclerModel);
        this.customizationSectionPositionStartMap.put(optionalModifierRecyclerModelsWrapper.getParentId(), productCustomizationsHeaderRecyclerModel);
        if (optionalModifierRecyclerModelsWrapper.shouldOpenCustomizer()) {
            List<? extends OptionalModifierRecyclerModel> optionalModifierRecyclerModels = optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels();
            Intrinsics.checkNotNullExpressionValue(optionalModifierRecyclerModels, "getOptionalModifierRecyclerModels(...)");
            addOptionalModifiers(-1, optionalModifierRecyclerModels);
        }
    }

    public final void closeCustomizationsSection(@NotNull OptionalModifierRecyclerModelsWrapper optionalModifiersWrapper) {
        Intrinsics.checkNotNullParameter(optionalModifiersWrapper, "optionalModifiersWrapper");
        int iFindOptionalModifersHeaderPosition = findOptionalModifersHeaderPosition(optionalModifiersWrapper);
        if (iFindOptionalModifersHeaderPosition == -1) {
            return;
        }
        int size = optionalModifiersWrapper.getOptionalModifierRecyclerModels().size();
        for (int i = 0; i < size; i++) {
            ((com.disney.wdpro.commons.adapter.e) this).items.remove(iFindOptionalModifersHeaderPosition + 1);
        }
        notifyItemChanged(iFindOptionalModifersHeaderPosition);
        notifyItemRangeRemoved(iFindOptionalModifersHeaderPosition + 1, size);
    }

    public final void hideSubtitleCustom() {
        Object next;
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((com.disney.wdpro.commons.adapter.g) next).getViewType() != 2107);
        ProductDisplayRecyclerModel productDisplayRecyclerModel = next instanceof ProductDisplayRecyclerModel ? (ProductDisplayRecyclerModel) next : null;
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(productDisplayRecyclerModel);
        ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, productDisplayRecyclerModel != null ? ProductDisplayRecyclerModel.copy$default(productDisplayRecyclerModel, null, null, null, null, 0, 0, null, 63, null) : null);
        notifyItemChanged(iIndexOf);
    }

    public final int openCustomizationsSection(@NotNull OptionalModifierRecyclerModelsWrapper optionalModifiersWrapper) {
        Intrinsics.checkNotNullParameter(optionalModifiersWrapper, "optionalModifiersWrapper");
        int iFindOptionalModifersHeaderPosition = findOptionalModifersHeaderPosition(optionalModifiersWrapper);
        if (iFindOptionalModifersHeaderPosition == -1) {
            return -1;
        }
        List<? extends OptionalModifierRecyclerModel> optionalModifierRecyclerModels = optionalModifiersWrapper.getOptionalModifierRecyclerModels();
        int i = iFindOptionalModifersHeaderPosition + 1;
        Intrinsics.checkNotNull(optionalModifierRecyclerModels);
        addOptionalModifiers(i, optionalModifierRecyclerModels);
        notifyItemChanged(iFindOptionalModifersHeaderPosition);
        notifyItemRangeInserted(i, optionalModifierRecyclerModels.size());
        return iFindOptionalModifersHeaderPosition;
    }

    public final void setProductDetails(@NotNull ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, int priceSum) {
        Intrinsics.checkNotNullParameter(productDetailsRecyclerModelWrapper, "productDetailsRecyclerModelWrapper");
        ((com.disney.wdpro.commons.adapter.e) this).items.clear();
        this.productDetailsRecyclerModelWrapper = productDetailsRecyclerModelWrapper;
        ProductDinePlanBannerRecyclerModel productDinePlanBannerRecyclerModel = productDetailsRecyclerModelWrapper.getProductDinePlanBannerRecyclerModel();
        if (productDinePlanBannerRecyclerModel != null) {
            ((com.disney.wdpro.commons.adapter.e) this).items.add(productDinePlanBannerRecyclerModel);
        }
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        ProductDisplayRecyclerModel productDisplayRecyclerModel = productDetailsRecyclerModelWrapper.getProductDisplayRecyclerModel();
        Intrinsics.checkNotNullExpressionValue(productDisplayRecyclerModel, "getProductDisplayRecyclerModel(...)");
        list.add(ProductDisplayRecyclerModel.copy$default(productDisplayRecyclerModel, null, null, null, null, 0, priceSum, null, 95, null));
        List list2 = ((com.disney.wdpro.commons.adapter.e) this).items;
        List productInlineDisclaimerRecyclerModels = productDetailsRecyclerModelWrapper.getProductInlineDisclaimerRecyclerModels();
        Intrinsics.checkNotNullExpressionValue(productInlineDisclaimerRecyclerModels, "getProductInlineDisclaimerRecyclerModels(...)");
        list2.addAll(productInlineDisclaimerRecyclerModels);
        setQuantityStepper(productDetailsRecyclerModelWrapper.getProductQuantityRecyclerModel());
        List<? extends ComboModifierRecyclerModel> comboModifierRecyclerModels = productDetailsRecyclerModelWrapper.getComboModifierRecyclerModels();
        List<? extends ComboModifierRecyclerModel> list3 = comboModifierRecyclerModels;
        if (list3 == null || list3.isEmpty()) {
            setViewsForNormalProduct();
        } else {
            setViewsForComboMeal(comboModifierRecyclerModels);
        }
        List list4 = ((com.disney.wdpro.commons.adapter.e) this).items;
        List productDisclaimerRecyclerModels = productDetailsRecyclerModelWrapper.getProductDisclaimerRecyclerModels();
        Intrinsics.checkNotNullExpressionValue(productDisclaimerRecyclerModels, "getProductDisclaimerRecyclerModels(...)");
        list4.addAll(productDisclaimerRecyclerModels);
        notifyDataSetChanged();
    }

    public final int updateComboModifiers(@Nullable ComboModifierRecyclerModel newComboModifierRecyclerModel) {
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper;
        int iRemoveComboModifierItems;
        if (newComboModifierRecyclerModel != null && (productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper) != null) {
            ComboModifierRecyclerModel comboModifierRecyclerModel = null;
            List<ComboModifierRecyclerModel> comboModifierRecyclerModels = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getComboModifierRecyclerModels() : null;
            List list = comboModifierRecyclerModels;
            if (list != null && !list.isEmpty()) {
                int i = -1;
                for (ComboModifierRecyclerModel comboModifierRecyclerModel2 : comboModifierRecyclerModels) {
                    i++;
                    if (Intrinsics.areEqual(comboModifierRecyclerModel2.getId(), newComboModifierRecyclerModel.getId())) {
                        comboModifierRecyclerModel = comboModifierRecyclerModel2;
                        break;
                    }
                }
                if (comboModifierRecyclerModel == null || (iRemoveComboModifierItems = removeComboModifierItems(comboModifierRecyclerModel)) == -1) {
                    return -1;
                }
                comboModifierRecyclerModels.remove(i);
                comboModifierRecyclerModels.add(i, newComboModifierRecyclerModel);
                int orUpdateComboModifier = setOrUpdateComboModifier(iRemoveComboModifierItems, comboModifierRecyclerModel, newComboModifierRecyclerModel);
                notifyItemChanged(iRemoveComboModifierItems);
                notifyItemRangeInserted(iRemoveComboModifierItems + 1, orUpdateComboModifier);
                return iRemoveComboModifierItems;
            }
        }
        return -1;
    }

    public final void updateCustomizationsSection(@NotNull OptionalModifierRecyclerModelsWrapper optionalModifiersWrapper) {
        Intrinsics.checkNotNullParameter(optionalModifiersWrapper, "optionalModifiersWrapper");
        int iFindOptionalModifersHeaderPosition = findOptionalModifersHeaderPosition(optionalModifiersWrapper);
        if (iFindOptionalModifersHeaderPosition == -1) {
            return;
        }
        notifyItemRangeChanged(iFindOptionalModifersHeaderPosition, optionalModifiersWrapper.getOptionalModifierRecyclerModels().size() + 1);
    }

    public final void updatePriceAndSubtitleCustom(int price, @Nullable String subtitleCustomized) {
        Object next;
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        Intrinsics.checkNotNullExpressionValue(list, "items");
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((com.disney.wdpro.commons.adapter.g) next).getViewType() != 2107);
        ProductDisplayRecyclerModel productDisplayRecyclerModel = next instanceof ProductDisplayRecyclerModel ? (ProductDisplayRecyclerModel) next : null;
        int iIndexOf = ((com.disney.wdpro.commons.adapter.e) this).items.indexOf(productDisplayRecyclerModel);
        if (productDisplayRecyclerModel != null && price == productDisplayRecyclerModel.getPrice() && Intrinsics.areEqual(subtitleCustomized, productDisplayRecyclerModel.getSubtitleCustomized())) {
            return;
        }
        ((com.disney.wdpro.commons.adapter.e) this).items.set(iIndexOf, productDisplayRecyclerModel != null ? ProductDisplayRecyclerModel.copy$default(productDisplayRecyclerModel, null, null, null, null, 0, price, subtitleCustomized, 31, null) : null);
        notifyItemChanged(iIndexOf);
    }

    public final void updateUpsellSelectedModifier() {
        List list = ((com.disney.wdpro.commons.adapter.e) this).items;
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper = this.productDetailsRecyclerModelWrapper;
        int iIndexOf = list.indexOf(productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getProductUpsellRecyclerModel() : null);
        if (iIndexOf != -1) {
            notifyItemChanged(iIndexOf);
        }
    }
}
