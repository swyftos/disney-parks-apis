package com.disney.wdpro.opp.dine.mvvm.product.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.common.DinePlanBannerStatus;
import com.disney.wdpro.opp.dine.common.config.MobileOrderLiveConfigurations;
import com.disney.wdpro.opp.dine.common.data.copy.MobileOrderCopyProvider;
import com.disney.wdpro.opp.dine.common.ext.MenuProductUtils;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntryModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuOptionalModifier;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuRequiredModifier;
import com.disney.wdpro.opp.dine.data.services.util.CollectionUtils;
import com.disney.wdpro.opp.dine.mvvm.product.domain.ext.MobileOrderListModifierExtKt;
import com.disney.wdpro.opp.dine.mvvm.product.domain.model.PriceSumCustomized;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductDinePlanBannerRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductDisplayRecyclerModel;
import com.disney.wdpro.opp.dine.mvvm.product.model.ProductState;
import com.disney.wdpro.opp.dine.restaurant.utils.ResourceWrapper;
import com.disney.wdpro.opp.dine.ui.model.ComboModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.OptionalModifierRecyclerModelsWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductDetailsRecyclerModelWrapper;
import com.disney.wdpro.opp.dine.ui.model.ProductInlineDisclaimerRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierItemRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductModifierRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductQuantityRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.ProductUpsellRecyclerModel;
import com.disney.wdpro.opp.dine.ui.model.RequiredModifierRecyclerModel;
import fb.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\b\u000b\b\u0007\u0018\u0000 ^2\u00020\u0001:\u0001^B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJp\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152&\u0010\u0017\u001a\"\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018j\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0019\u0018\u0001`\u001a2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J.\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\r2\b\u0010!\u001a\u0004\u0018\u00010\r2\b\u0010\"\u001a\u0004\u0018\u00010\rH\u0002JP\u0010#\u001a\b\u0012\u0004\u0012\u00020%0$2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152&\u0010\u0017\u001a\"\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018j\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0019\u0018\u0001`\u001a2\u0006\u0010\u001b\u001a\u00020\u000fH\u0007JH\u0010&\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010'\u001a\u00020(2&\u0010\u0017\u001a\"\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018j\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0019\u0018\u0001`\u001a2\u0006\u0010\u001b\u001a\u00020\u000fH\u0002J2\u0010)\u001a\u00020*2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020*2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001b\u001a\u00020\u000fH\u0007JF\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010/\u001a\u0004\u0018\u00010\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u00100\u001a\u00020\u001f2\b\b\u0002\u00101\u001a\u00020\u001fH\u0007J$\u00102\u001a\u0004\u0018\u0001032\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050$2\b\b\u0002\u00106\u001a\u00020\u001fH\u0007J>\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001050$2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010/\u001a\u0004\u0018\u00010\r2\u0006\u00106\u001a\u00020\u001fH\u0007J2\u00108\u001a\b\u0012\u0004\u0012\u0002090$2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u00101\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u000fH\u0007J0\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00150$2\f\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00150$2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u001f0=H\u0002J\u0010\u0010>\u001a\u0002032\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J*\u0010?\u001a\u0002052\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010/\u001a\u0004\u0018\u00010\r2\u0006\u00106\u001a\u00020\u001fH\u0002J\b\u0010@\u001a\u00020AH\u0002J\u0010\u0010B\u001a\u00020A2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J(\u0010C\u001a\u0004\u0018\u0001032\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010D\u001a\u0004\u0018\u00010.H\u0007J*\u0010E\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010'\u001a\u00020%2\b\u0010F\u001a\u0004\u0018\u00010A2\u0006\u0010\u001b\u001a\u00020\u000fH\u0016J\u001a\u0010G\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010H\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010I\u001a\u00020\u001f2\b\u0010H\u001a\u0004\u0018\u00010\u000bH\u0002J\u0012\u0010J\u001a\u00020\u001f2\b\u0010H\u001a\u0004\u0018\u00010\u000bH\u0002J\u001c\u0010K\u001a\u0004\u0018\u00010.2\b\u0010H\u001a\u0004\u0018\u00010\u000b2\u0006\u0010/\u001a\u00020\rH\u0016J\u001e\u0010L\u001a\u0004\u0018\u00010.2\b\u0010H\u001a\u0004\u0018\u00010\u000b2\b\u0010'\u001a\u0004\u0018\u000105H\u0016J\"\u0010M\u001a\u00020\u000f2\b\u0010H\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00106\u001a\u00020\u001fH\u0016J>\u0010N\u001a\u00020O2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010H\u001a\u0004\u0018\u00010\u000b2\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0019`\u001aH\u0016J8\u0010P\u001a\u00020O2\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u00020S\u0018\u00010R2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00190T2\n\b\u0002\u0010U\u001a\u0004\u0018\u000103H\u0002JN\u0010V\u001a\u00020O2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010H\u001a\u0004\u0018\u00010\u000b2\u000e\u0010W\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010$2\"\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00190\u0018j\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0019`\u001aH\u0007J\u001c\u0010X\u001a\u00020O2\b\u0010H\u001a\u0004\u0018\u00010\u000b2\b\u0010'\u001a\u0004\u0018\u00010SH\u0016J\u0010\u0010Y\u001a\u00020O2\u0006\u0010D\u001a\u00020.H\u0002J.\u0010Z\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010H\u001a\u0004\u0018\u00010\u000b2\b\u0010'\u001a\u0004\u0018\u00010S2\b\u0010F\u001a\u0004\u0018\u00010AH\u0016J&\u0010[\u001a\u00020O2\b\u0010'\u001a\u0004\u0018\u00010S2\b\u0010F\u001a\u0004\u0018\u00010A2\b\u0010D\u001a\u0004\u0018\u00010.H\u0002J\u001a\u0010\\\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010F\u001a\u0004\u0018\u00010AH\u0016J,\u0010]\u001a\u00020O2\b\u0010H\u001a\u0004\u0018\u00010\u000b2\u0006\u0010'\u001a\u00020S2\b\u0010F\u001a\u0004\u0018\u00010A2\u0006\u00106\u001a\u00020\u001fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl;", "Lcom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCase;", "resourceWrapper", "Lcom/disney/wdpro/opp/dine/restaurant/utils/ResourceWrapper;", "copyProvider", "Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;", "mobileOrderLiveConfigurations", "Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;", "<init>", "(Lcom/disney/wdpro/opp/dine/restaurant/utils/ResourceWrapper;Lcom/disney/wdpro/opp/dine/common/data/copy/MobileOrderCopyProvider;Lcom/disney/wdpro/opp/dine/common/config/MobileOrderLiveConfigurations;)V", "createProductDetailsRecyclerModel", "Lcom/disney/wdpro/opp/dine/ui/model/ProductDetailsRecyclerModelWrapper;", "customLabelSubtitle", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "gifLoopCount", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "dinePlanBannerStatus", "Lcom/disney/wdpro/opp/dine/common/DinePlanBannerStatus;", "productState", "Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;", "menuProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "linkedProduct", "selectedModifiers", "Ljava/util/HashMap;", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntryModifier;", "Lkotlin/collections/HashMap;", "requiredModifierAdapterViewType", "getProductTopDisclaimer", "Lcom/disney/wdpro/opp/dine/ui/model/ProductInlineDisclaimerRecyclerModel;", "isAllergyFriendly", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "messageHeader", "messageCopy", "customImageUrl", "mapComboModifiers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel;", "getComboModifierRecyclerModelFromModifiers", "modifier", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuRequiredModifier;", "fillComboModifier", "Lcom/disney/wdpro/opp/dine/ui/model/ComboModifierRecyclerModel$Builder;", "modifierId", "builder", "buildOptionalModifiersModels", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModelsWrapper;", "parentId", "openCustomizer", "isComboMeal", "getUpsellFromModifiers", "Lcom/disney/wdpro/opp/dine/ui/model/ProductUpsellRecyclerModel;", "modifiers", "Lcom/disney/wdpro/opp/dine/ui/model/OptionalModifierRecyclerModel;", "isComboMealModifier", "mapOptionalModifiers", "mapRequiredModifiers", "Lcom/disney/wdpro/opp/dine/ui/model/RequiredModifierRecyclerModel;", "filterModifiersList", "productList", "predicate", "Lkotlin/Function1;", "buildParentItemUpsellRecyclerModel", "buildOptionalModifierRecyclerModelForParentItemUpsell", "buildParentItemUpsellNoThanksModifier", "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierItemRecyclerModel;", "buildParentItemUpsellAddModifier", "getUpsellModel", "optionalModifierRecyclerModelsWrapper", "handleComboMealSelection", "selectedModifierItem", "checkAreAllModifiersSelected", "productDetailsRecyclerModelWrapper", "checkAllComboModifiersSelected", "checkAllRequiredModifiersSelected", "findOptionalModifiersWrapper", "onOptionalModifierContainerSelected", "updateProductPriceView", "restoreSelectedModifiers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "updateSelectedModifierIds", "productModifierRecyclerModels", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/ui/model/ProductModifierRecyclerModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "productUpsellRecyclerModel", "restoreSelectedModifiersForCombo", "comboModifierRecyclerModelList", "collapseAllModifiers", "collapseOptionalModifiers", "onUpsellModifierSelected", "setSelectedOptionalModifierId", "isParentItemUpsellOptionSelected", "selectModifierUpsell", "Companion", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1224:1\n1563#2:1225\n1634#2,3:1226\n774#2:1229\n865#2,2:1230\n1869#2,2:1232\n295#2,2:1234\n774#2:1236\n865#2,2:1237\n774#2:1239\n865#2,2:1240\n1285#2,2:1242\n1299#2,4:1244\n774#2:1248\n865#2,2:1249\n774#2:1251\n865#2,2:1252\n1740#2,3:1254\n1869#2,2:1257\n1869#2,2:1259\n*S KotlinDebug\n*F\n+ 1 MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.kt\ncom/disney/wdpro/opp/dine/mvvm/product/domain/use_case/MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl\n*L\n240#1:1225\n240#1:1226,3\n290#1:1229\n290#1:1230,2\n290#1:1232,2\n372#1:1234,2\n409#1:1236\n409#1:1237,2\n428#1:1239\n428#1:1240,2\n472#1:1242,2\n472#1:1244,4\n539#1:1248\n539#1:1249,2\n540#1:1251\n540#1:1252,2\n744#1:1254,3\n1065#1:1257,2\n1100#1:1259,2\n*E\n"})
public final class MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl implements MobileOrderProductDetailsRecyclerViewHandlerUseCase {

    @NotNull
    private static final String ALLERGY_FRIENDLY_INLINE_DISCLAIMER_ID = "Allergy-Friendly Disclaimer";

    @NotNull
    private static final String CUSTOM_PRODUCT_MESSAGE_INLINE_DISCLAIMER_ID = "Custom-Product-Disclaimer";
    public static final int DEFAULT_CART_ENTRY_QUANTITY = 1;

    @NotNull
    private static final String NO_THANKS_MODIFIER_ID = "noThanks";
    private static final int NO_THANKS_MODIFIER_PRICE = 0;

    @NotNull
    private static final String NO_THANKS_SKU_ID = "skuId";
    private static final int TOP_DISCLAIMER_POSITION = 0;

    @NotNull
    private final MobileOrderCopyProvider copyProvider;

    @NotNull
    private final MobileOrderLiveConfigurations mobileOrderLiveConfigurations;

    @NotNull
    private final ResourceWrapper resourceWrapper;
    public static final int $stable = 8;

    @Inject
    public MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl(@NotNull ResourceWrapper resourceWrapper, @NotNull MobileOrderCopyProvider mobileOrderCopyProvider, @NotNull MobileOrderLiveConfigurations mobileOrderLiveConfigurations) {
        Intrinsics.checkNotNullParameter(resourceWrapper, "resourceWrapper");
        Intrinsics.checkNotNullParameter(mobileOrderCopyProvider, "copyProvider");
        Intrinsics.checkNotNullParameter(mobileOrderLiveConfigurations, "mobileOrderLiveConfigurations");
        this.resourceWrapper = resourceWrapper;
        this.copyProvider = mobileOrderCopyProvider;
        this.mobileOrderLiveConfigurations = mobileOrderLiveConfigurations;
    }

    private final OptionalModifierRecyclerModel buildOptionalModifierRecyclerModelForParentItemUpsell(ProductState productState, MenuProduct linkedProduct, String parentId, boolean isComboMealModifier) {
        ProductModifierItemRecyclerModel productModifierItemRecyclerModelBuildParentItemUpsellNoThanksModifier = buildParentItemUpsellNoThanksModifier();
        ProductModifierItemRecyclerModel productModifierItemRecyclerModelBuildParentItemUpsellAddModifier = buildParentItemUpsellAddModifier(productState);
        OptionalModifierRecyclerModel optionalModifierRecyclerModelBuild = new OptionalModifierRecyclerModel.Builder().setId(linkedProduct.getId()).setSkuId(linkedProduct.getSkuId()).setTitle(linkedProduct.getName()).setImageUrl(linkedProduct.getFeaturedImageUrl()).setUpsell(true).setComboMealModifier(isComboMealModifier).setDefaultModifierId(productState.isParentItemUpsellPreviouslySelected() == 1 ? productModifierItemRecyclerModelBuildParentItemUpsellAddModifier.getId() : productModifierItemRecyclerModelBuildParentItemUpsellNoThanksModifier.getId()).build(parentId);
        optionalModifierRecyclerModelBuild.addProductModifierItem(productModifierItemRecyclerModelBuildParentItemUpsellNoThanksModifier);
        optionalModifierRecyclerModelBuild.addProductModifierItem(productModifierItemRecyclerModelBuildParentItemUpsellAddModifier);
        optionalModifierRecyclerModelBuild.setParentItemUpsell(true);
        Intrinsics.checkNotNull(optionalModifierRecyclerModelBuild);
        return optionalModifierRecyclerModelBuild;
    }

    public static /* synthetic */ OptionalModifierRecyclerModelsWrapper buildOptionalModifiersModels$default(MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl, ProductState productState, String str, MenuProduct menuProduct, MenuProduct menuProduct2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 8) != 0) {
            menuProduct2 = null;
        }
        return mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.buildOptionalModifiersModels(productState, str, menuProduct, menuProduct2, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2);
    }

    private final ProductModifierItemRecyclerModel buildParentItemUpsellAddModifier(ProductState productState) {
        ProductModifierItemRecyclerModel.Builder builder = new ProductModifierItemRecyclerModel.Builder();
        MenuProduct linkedProduct = productState.getLinkedProduct();
        ProductModifierItemRecyclerModel.Builder name = builder.setId(linkedProduct != null ? linkedProduct.getId() : null).setName(this.copyProvider.getProductDetailsParentItemUpsellAddModifier());
        MenuProduct linkedProduct2 = productState.getLinkedProduct();
        ProductModifierItemRecyclerModel.Builder skuId = name.setSkuId(linkedProduct2 != null ? linkedProduct2.getSkuId() : null);
        MenuProduct linkedProduct3 = productState.getLinkedProduct();
        ProductModifierItemRecyclerModel productModifierItemRecyclerModelBuild = skuId.setPrice(linkedProduct3 != null ? linkedProduct3.getPrice() : 0).setMenuProduct(productState.getLinkedProduct()).build();
        Intrinsics.checkNotNullExpressionValue(productModifierItemRecyclerModelBuild, "build(...)");
        return productModifierItemRecyclerModelBuild;
    }

    private final ProductModifierItemRecyclerModel buildParentItemUpsellNoThanksModifier() {
        ProductModifierItemRecyclerModel productModifierItemRecyclerModelBuild = new ProductModifierItemRecyclerModel.Builder().setId(NO_THANKS_MODIFIER_ID).setName(this.copyProvider.getProductDetailsParentItemUpsellNoThanksModifier()).setSkuId(NO_THANKS_SKU_ID).setPrice(0).build();
        Intrinsics.checkNotNullExpressionValue(productModifierItemRecyclerModelBuild, "build(...)");
        return productModifierItemRecyclerModelBuild;
    }

    private final ProductUpsellRecyclerModel buildParentItemUpsellRecyclerModel(ProductState productState) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(2);
        ProductModifierItemRecyclerModel productModifierItemRecyclerModelBuildParentItemUpsellNoThanksModifier = buildParentItemUpsellNoThanksModifier();
        ProductModifierItemRecyclerModel productModifierItemRecyclerModelBuildParentItemUpsellAddModifier = buildParentItemUpsellAddModifier(productState);
        linkedHashMap.put(productModifierItemRecyclerModelBuildParentItemUpsellNoThanksModifier.getId(), productModifierItemRecyclerModelBuildParentItemUpsellNoThanksModifier);
        linkedHashMap.put(productModifierItemRecyclerModelBuildParentItemUpsellAddModifier.getId(), productModifierItemRecyclerModelBuildParentItemUpsellAddModifier);
        ProductUpsellRecyclerModel.Builder builder = new ProductUpsellRecyclerModel.Builder();
        MenuProduct linkedProduct = productState.getLinkedProduct();
        ProductUpsellRecyclerModel.Builder id = builder.setId(linkedProduct != null ? linkedProduct.getId() : null);
        MenuProduct linkedProduct2 = productState.getLinkedProduct();
        ProductUpsellRecyclerModel.Builder title = id.setTitle(linkedProduct2 != null ? linkedProduct2.getName() : null);
        MenuProduct linkedProduct3 = productState.getLinkedProduct();
        ProductUpsellRecyclerModel.Builder modifiers = title.setImageUrl(linkedProduct3 != null ? linkedProduct3.getFeaturedImageUrl() : null).setSelectedModifierId(productState.isParentItemUpsellPreviouslySelected() == 1 ? productModifierItemRecyclerModelBuildParentItemUpsellAddModifier.getId() : productModifierItemRecyclerModelBuildParentItemUpsellNoThanksModifier.getId()).setModifiers(linkedHashMap);
        MenuProduct product = productState.getProduct();
        boolean z = false;
        if (product != null && product.isComboMeal()) {
            z = true;
        }
        ProductUpsellRecyclerModel productUpsellRecyclerModelBuild = modifiers.setIsComboMealModifier(z).build();
        Intrinsics.checkNotNullExpressionValue(productUpsellRecyclerModelBuild, "build(...)");
        productUpsellRecyclerModelBuild.setParentItemUpsell(true);
        return productUpsellRecyclerModelBuild;
    }

    private final boolean checkAllComboModifiersSelected(ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper) {
        List comboModifierRecyclerModels;
        List<ComboModifierRecyclerModel> list = (productDetailsRecyclerModelWrapper == null || (comboModifierRecyclerModels = productDetailsRecyclerModelWrapper.getComboModifierRecyclerModels()) == null) ? null : CollectionsKt.toList(comboModifierRecyclerModels);
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return false;
        }
        for (ComboModifierRecyclerModel comboModifierRecyclerModel : list) {
            if (!comboModifierRecyclerModel.hasSelectedModifierId()) {
                return false;
            }
            List requiredModifierRecyclerModels = comboModifierRecyclerModel.getRequiredModifierRecyclerModels();
            Intrinsics.checkNotNullExpressionValue(requiredModifierRecyclerModels, "getRequiredModifierRecyclerModels(...)");
            List list3 = CollectionsKt.toList(requiredModifierRecyclerModels);
            if (!list3.isEmpty()) {
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    if (!((RequiredModifierRecyclerModel) it.next()).hasSelectedModifierId()) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    private final boolean checkAllRequiredModifiersSelected(ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper) {
        List requiredModifierRecyclerModels;
        if (productDetailsRecyclerModelWrapper == null || (requiredModifierRecyclerModels = productDetailsRecyclerModelWrapper.getRequiredModifierRecyclerModels()) == null) {
            return false;
        }
        List list = requiredModifierRecyclerModels;
        if ((list instanceof Collection) && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!((RequiredModifierRecyclerModel) it.next()).hasSelectedModifierId()) {
                return false;
            }
        }
        return true;
    }

    private final void collapseOptionalModifiers(OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper) {
        List optionalModifierRecyclerModels = optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels();
        if (optionalModifierRecyclerModels != null) {
            Iterator it = optionalModifierRecyclerModels.iterator();
            while (it.hasNext()) {
                ((OptionalModifierRecyclerModel) it.next()).setExpanded(false);
            }
        }
    }

    private final List<MenuProduct> filterModifiersList(List<MenuProduct> productList, Function1<? super MenuProduct, Boolean> predicate) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : productList) {
            if (((Boolean) predicate.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : arrayList) {
            if (((MenuProduct) obj2).isAvailable()) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ComboModifierRecyclerModel getComboModifierRecyclerModelFromModifiers(ProductState productState, MenuRequiredModifier modifier, HashMap<String, CartEntryModifier> selectedModifiers, int requiredModifierAdapterViewType) {
        CartEntryModifier cartEntryModifier;
        String defaultSelectedProductId = modifier.getDefaultSelectedProductId();
        if (productState.isInEditMode() && selectedModifiers != null && (cartEntryModifier = selectedModifiers.get(modifier.getId())) != null) {
            defaultSelectedProductId = cartEntryModifier.getProduct().getId();
        }
        ComboModifierRecyclerModel.Builder selectedModifierId = new ComboModifierRecyclerModel.Builder().setId(modifier.getId()).setTitle(modifier.getName()).setSelectedModifierId(defaultSelectedProductId);
        List productList = modifier.getProductList();
        Object obj = null;
        if (productList != null) {
            for (Object obj2 : productList) {
                if (Intrinsics.areEqual(((MenuProduct) obj2).getId(), defaultSelectedProductId)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (MenuProduct) obj;
        }
        MenuProduct menuProduct = obj;
        if (menuProduct != 0) {
            String id = modifier.getId();
            Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
            Intrinsics.checkNotNullExpressionValue(selectedModifierId, "element");
            selectedModifierId = fillComboModifier(productState, id, selectedModifierId, menuProduct, requiredModifierAdapterViewType);
        }
        ComboModifierRecyclerModel comboModifierRecyclerModelBuild = selectedModifierId.build();
        List productList2 = modifier.getProductList();
        Intrinsics.checkNotNullExpressionValue(productList2, "getProductList(...)");
        ArrayList<MenuProduct> arrayList = new ArrayList();
        for (Object obj3 : productList2) {
            if (((MenuProduct) obj3).isAvailable()) {
                arrayList.add(obj3);
            }
        }
        for (MenuProduct menuProduct2 : arrayList) {
            Intrinsics.checkNotNull(menuProduct2);
            comboModifierRecyclerModelBuild.addProductModifierItem(MobileOrderListModifierExtKt.toProductModifierItemRecyclerModel(menuProduct2));
        }
        Intrinsics.checkNotNull(comboModifierRecyclerModelBuild);
        return comboModifierRecyclerModelBuild;
    }

    private final ProductInlineDisclaimerRecyclerModel getProductTopDisclaimer(boolean isAllergyFriendly, String messageHeader, String messageCopy, String customImageUrl) {
        int defaultProductInlineDisclaimerIcon;
        String str;
        boolean z;
        if (isAllergyFriendly) {
            messageHeader = this.copyProvider.getProductBannerAllergyFriendlyTitleDefaultCopy();
            messageCopy = this.copyProvider.getProductBannerAllergyFriendlyDefaultCopy();
            defaultProductInlineDisclaimerIcon = this.resourceWrapper.getDefaultAllergyFriendlyIcon();
            z = false;
            str = ALLERGY_FRIENDLY_INLINE_DISCLAIMER_ID;
        } else {
            defaultProductInlineDisclaimerIcon = this.resourceWrapper.getDefaultProductInlineDisclaimerIcon();
            str = CUSTOM_PRODUCT_MESSAGE_INLINE_DISCLAIMER_ID;
            z = true;
        }
        return new ProductInlineDisclaimerRecyclerModel(str, messageHeader, messageCopy, (String) null, customImageUrl, z, defaultProductInlineDisclaimerIcon, 8, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ProductUpsellRecyclerModel getUpsellFromModifiers$default(MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl, List list, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.getUpsellFromModifiers(list, z);
    }

    public static /* synthetic */ ProductUpsellRecyclerModel getUpsellModel$default(MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl, ProductState productState, MenuProduct menuProduct, OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper, int i, Object obj) {
        if ((i & 4) != 0) {
            optionalModifierRecyclerModelsWrapper = null;
        }
        return mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.getUpsellModel(productState, menuProduct, optionalModifierRecyclerModelsWrapper);
    }

    public static /* synthetic */ List mapRequiredModifiers$default(MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl, ProductState productState, MenuProduct menuProduct, boolean z, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.mapRequiredModifiers(productState, menuProduct, z, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mapRequiredModifiers$lambda$1(Map map, MenuProduct menuProduct) {
        Intrinsics.checkNotNullParameter(menuProduct, "mProduct");
        return map.containsKey(menuProduct.getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean mapRequiredModifiers$lambda$2(Map map, MenuProduct menuProduct) {
        Intrinsics.checkNotNullParameter(menuProduct, "mProduct");
        return !map.containsKey(menuProduct.getId());
    }

    private final void setSelectedOptionalModifierId(ProductModifierRecyclerModel modifier, ProductModifierItemRecyclerModel selectedModifierItem, OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper) {
        if (optionalModifierRecyclerModelsWrapper != null) {
            for (OptionalModifierRecyclerModel optionalModifierRecyclerModel : optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels()) {
                if (Intrinsics.areEqual(optionalModifierRecyclerModel.getId(), modifier != null ? modifier.getId() : null)) {
                    optionalModifierRecyclerModel.setSelectedModifierId(selectedModifierItem != null ? selectedModifierItem.getId() : null);
                }
            }
        }
    }

    private final void updateSelectedModifierIds(Collection<? extends ProductModifierRecyclerModel> productModifierRecyclerModels, Map<String, CartEntryModifier> selectedModifiers, ProductUpsellRecyclerModel productUpsellRecyclerModel) {
        if (productModifierRecyclerModels == null || productModifierRecyclerModels.isEmpty()) {
            return;
        }
        for (ProductModifierRecyclerModel productModifierRecyclerModel : productModifierRecyclerModels) {
            CartEntryModifier cartEntryModifier = selectedModifiers.get(productModifierRecyclerModel.getId());
            if (cartEntryModifier != null) {
                MenuProduct product = cartEntryModifier.getProduct();
                Intrinsics.checkNotNullExpressionValue(product, "getProduct(...)");
                String id = product.getId();
                productModifierRecyclerModel.setSelectedModifierId(id);
                if (productUpsellRecyclerModel != null && product.isUpsell()) {
                    productUpsellRecyclerModel.setSelectedModifierId(id);
                }
            }
        }
    }

    static /* synthetic */ void updateSelectedModifierIds$default(MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl, Collection collection, Map map, ProductUpsellRecyclerModel productUpsellRecyclerModel, int i, Object obj) {
        if ((i & 4) != 0) {
            productUpsellRecyclerModel = null;
        }
        mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.updateSelectedModifierIds(collection, map, productUpsellRecyclerModel);
    }

    @Nullable
    public final OptionalModifierRecyclerModelsWrapper buildOptionalModifiersModels(@NotNull ProductState productState, @Nullable String parentId, @Nullable MenuProduct menuProduct, @Nullable MenuProduct linkedProduct, boolean openCustomizer, boolean isComboMeal) {
        Intrinsics.checkNotNullParameter(productState, "productState");
        List<OptionalModifierRecyclerModel> listMapOptionalModifiers = mapOptionalModifiers(productState, menuProduct, linkedProduct, parentId, isComboMeal);
        if (listMapOptionalModifiers.isEmpty()) {
            return null;
        }
        return new OptionalModifierRecyclerModelsWrapper.Builder().setParentId(parentId).setOptionalModifierModels(listMapOptionalModifiers).shouldOpenCustomizer(openCustomizer).customizeSelectionsHeader(this.copyProvider.getProductDetailCustomizeYourSelectionsHeader()).build();
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    public boolean checkAreAllModifiersSelected(@NotNull ProductState productState, @Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper) {
        Intrinsics.checkNotNullParameter(productState, "productState");
        return productState.isComboMeal() ? checkAllComboModifiersSelected(productDetailsRecyclerModelWrapper) : checkAllRequiredModifiersSelected(productDetailsRecyclerModelWrapper);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    public void collapseAllModifiers(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @Nullable ProductModifierRecyclerModel modifier) {
        OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper;
        if (modifier != null) {
            String parentId = modifier.getParentId();
            Intrinsics.checkNotNullExpressionValue(parentId, "getParentId(...)");
            optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper = findOptionalModifiersWrapper(productDetailsRecyclerModelWrapper, parentId);
        } else {
            optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper = null;
        }
        if (optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper != null) {
            collapseOptionalModifiers(optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [boolean] */
    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    @NotNull
    public ProductDetailsRecyclerModelWrapper createProductDetailsRecyclerModel(@Nullable String customLabelSubtitle, int gifLoopCount, @Nullable DinePlanBannerStatus dinePlanBannerStatus, @NotNull ProductState productState, @Nullable MenuProduct menuProduct, @Nullable MenuProduct linkedProduct, @Nullable HashMap<String, CartEntryModifier> selectedModifiers, int requiredModifierAdapterViewType) {
        ?? r12;
        ProductState productState2;
        boolean zIsComboMeal;
        List listMapInlineDisclaimerRecyclerModels;
        Intrinsics.checkNotNullParameter(productState, "productState");
        int size = !productState.getUuids().isEmpty() ? productState.getUuids().size() : 1;
        ProductDetailsRecyclerModelWrapper.Builder builder = new ProductDetailsRecyclerModelWrapper.Builder();
        MenuProduct product = productState.getProduct();
        String name = product != null ? product.getName() : null;
        String str = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        if (name == null) {
            name = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        MenuProduct product2 = productState.getProduct();
        List listFilterIconDisclaimers = product2 != null ? MenuProductUtils.filterIconDisclaimers(product2) : null;
        MenuProduct product3 = productState.getProduct();
        String longDescription = product3 != null ? product3.getLongDescription() : null;
        if (longDescription == null) {
            longDescription = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        MenuProduct product4 = productState.getProduct();
        String detailImageUrl = product4 != null ? product4.getDetailImageUrl() : null;
        if (detailImageUrl == null) {
            detailImageUrl = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        MenuProduct product5 = productState.getProduct();
        int price = 0;
        if (product5 != null) {
            price = product5.getPrice();
        }
        ProductDetailsRecyclerModelWrapper.Builder quantityModel = builder.setProductDisplayRecyclerModel(new ProductDisplayRecyclerModel(name, listFilterIconDisclaimers, longDescription, detailImageUrl, gifLoopCount, price, customLabelSubtitle)).setQuantityModel(new ProductQuantityRecyclerModel(size, this.copyProvider.getProductDetailQuantityStepperHeader()));
        if (dinePlanBannerStatus != null) {
            quantityModel.setProductDinePlanBannerRecyclerModel(new ProductDinePlanBannerRecyclerModel(dinePlanBannerStatus.getIconRes(), dinePlanBannerStatus.getMessageRes()));
        }
        String customMessageHeader = menuProduct != null ? menuProduct.getCustomMessageHeader() : null;
        if (customMessageHeader == null) {
            customMessageHeader = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        String customMessageCopy = menuProduct != null ? menuProduct.getCustomMessageCopy() : null;
        if (customMessageCopy == null) {
            customMessageCopy = FetchHomeLocationsUseCaseImpl.EMPTY_STRING;
        }
        MenuProduct product6 = productState.getProduct();
        List mutableList = (product6 == null || (listMapInlineDisclaimerRecyclerModels = MenuProductUtils.mapInlineDisclaimerRecyclerModels(product6, this.resourceWrapper.getDefaultProductInlineDisclaimerIcon())) == null) ? null : CollectionsKt.toMutableList(listMapInlineDisclaimerRecyclerModels);
        if (((menuProduct != null && menuProduct.isAllergyFriendly()) || m.b(customMessageHeader)) && mutableList != null) {
            mutableList.add(0, getProductTopDisclaimer((menuProduct == null || !menuProduct.isAllergyFriendly()) ? price : 1, customMessageHeader, customMessageCopy, menuProduct != null ? menuProduct.getCustomImageUrl() : null));
        }
        quantityModel.setProductInlineDisclaimerRecyclerModels(mutableList);
        if (menuProduct != null) {
            zIsComboMeal = menuProduct.isComboMeal();
        }
        if (r12 != 0) {
            r12 = price;
            r12 = zIsComboMeal;
            quantityModel.setComboModifierRecyclerModels(mapComboModifiers(productState, menuProduct, selectedModifiers, requiredModifierAdapterViewType)).setUpsellModel(getUpsellModel$default(this, productState, linkedProduct, null, 4, null));
            productState2 = productState;
        } else {
            r12 = price;
            String id = menuProduct != null ? menuProduct.getId() : null;
            if (id != null) {
                r12 = zIsComboMeal;
                r12 = zIsComboMeal;
                str = id;
            }
            r12 = zIsComboMeal;
            r12 = zIsComboMeal;
            productState2 = productState;
            OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapperBuildOptionalModifiersModels$default = buildOptionalModifiersModels$default(this, productState2, str, menuProduct, linkedProduct, this.mobileOrderLiveConfigurations.isMobileOrderCustomizationsDefaultToOpen(), false, 32, null);
            quantityModel.setRequiredModifiersModel(mapRequiredModifiers$default(this, productState2, menuProduct, false, requiredModifierAdapterViewType, 4, null)).setUpsellModel(getUpsellModel(productState2, linkedProduct, optionalModifierRecyclerModelsWrapperBuildOptionalModifiersModels$default)).setOptionalModifierRecyclerModelsWrapper(optionalModifierRecyclerModelsWrapperBuildOptionalModifiersModels$default);
        }
        MenuProduct product7 = productState2.getProduct();
        quantityModel.setProductDisclaimerRecyclerModels(product7 != null ? MenuProductUtils.mapDisclaimerRecyclerModels(product7) : null);
        ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapperBuild = quantityModel.build();
        Intrinsics.checkNotNullExpressionValue(productDetailsRecyclerModelWrapperBuild, "build(...)");
        return productDetailsRecyclerModelWrapperBuild;
    }

    @NotNull
    public final ComboModifierRecyclerModel.Builder fillComboModifier(@NotNull ProductState productState, @NotNull String modifierId, @NotNull ComboModifierRecyclerModel.Builder builder, @Nullable MenuProduct menuProduct, int requiredModifierAdapterViewType) {
        ProductUpsellRecyclerModel upsellFromModifiers;
        Intrinsics.checkNotNullParameter(productState, "productState");
        Intrinsics.checkNotNullParameter(modifierId, "modifierId");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (menuProduct == null) {
            return builder;
        }
        OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapperBuildOptionalModifiersModels$default = buildOptionalModifiersModels$default(this, productState, modifierId, menuProduct, null, false, true, 24, null);
        if (optionalModifierRecyclerModelsWrapperBuildOptionalModifiersModels$default != null) {
            List<? extends OptionalModifierRecyclerModel> optionalModifierRecyclerModels = optionalModifierRecyclerModelsWrapperBuildOptionalModifiersModels$default.getOptionalModifierRecyclerModels();
            Intrinsics.checkNotNullExpressionValue(optionalModifierRecyclerModels, "getOptionalModifierRecyclerModels(...)");
            upsellFromModifiers = getUpsellFromModifiers(optionalModifierRecyclerModels, true);
        } else {
            upsellFromModifiers = null;
        }
        builder.setProductUpsellRecyclerModel(upsellFromModifiers).setRequiredModifierRecyclerModels(mapRequiredModifiers(productState, menuProduct, true, requiredModifierAdapterViewType)).setOptionalModifierRecyclerModelsWrapper(optionalModifierRecyclerModelsWrapperBuildOptionalModifiersModels$default);
        return builder;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    @Nullable
    public OptionalModifierRecyclerModelsWrapper findOptionalModifiersWrapper(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @NotNull String parentId) {
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getOptionalModifierRecyclerModelsWrapper() : null;
        if (optionalModifierRecyclerModelsWrapper == null) {
            List<ComboModifierRecyclerModel> comboModifierRecyclerModels = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getComboModifierRecyclerModels() : null;
            if (comboModifierRecyclerModels != null) {
                for (ComboModifierRecyclerModel comboModifierRecyclerModel : comboModifierRecyclerModels) {
                    OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper2 = comboModifierRecyclerModel != null ? comboModifierRecyclerModel.getOptionalModifierRecyclerModelsWrapper() : null;
                    if (optionalModifierRecyclerModelsWrapper2 != null && Intrinsics.areEqual(optionalModifierRecyclerModelsWrapper2.getParentId(), parentId)) {
                        return optionalModifierRecyclerModelsWrapper2;
                    }
                }
            }
        } else if (Intrinsics.areEqual(parentId, optionalModifierRecyclerModelsWrapper.getParentId())) {
            return optionalModifierRecyclerModelsWrapper;
        }
        return null;
    }

    @Nullable
    public final ProductUpsellRecyclerModel getUpsellFromModifiers(@NotNull List<? extends OptionalModifierRecyclerModel> modifiers, boolean isComboMealModifier) {
        Object next;
        Intrinsics.checkNotNullParameter(modifiers, "modifiers");
        Iterator<T> it = modifiers.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            OptionalModifierRecyclerModel optionalModifierRecyclerModel = (OptionalModifierRecyclerModel) next;
            if (optionalModifierRecyclerModel != null && optionalModifierRecyclerModel.isUpsell()) {
                break;
            }
        }
        OptionalModifierRecyclerModel optionalModifierRecyclerModel2 = (OptionalModifierRecyclerModel) next;
        if (optionalModifierRecyclerModel2 != null) {
            return new ProductUpsellRecyclerModel.Builder().setId(optionalModifierRecyclerModel2.getId()).setTitle(optionalModifierRecyclerModel2.getTitle()).setModifiers(optionalModifierRecyclerModel2.getModifierMap()).setImageUrl(optionalModifierRecyclerModel2.getImageUrl()).setSelectedModifierId(optionalModifierRecyclerModel2.getSelectedModifierId()).setIsComboMealModifier(isComboMealModifier).setParentId(optionalModifierRecyclerModel2.getParentId()).build();
        }
        return null;
    }

    @Nullable
    public final ProductUpsellRecyclerModel getUpsellModel(@NotNull ProductState productState, @Nullable MenuProduct linkedProduct, @Nullable OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper) {
        Intrinsics.checkNotNullParameter(productState, "productState");
        if (linkedProduct != null && linkedProduct.isAvailable()) {
            return buildParentItemUpsellRecyclerModel(productState);
        }
        if (optionalModifierRecyclerModelsWrapper == null) {
            return null;
        }
        List optionalModifierRecyclerModels = optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels();
        Intrinsics.checkNotNullExpressionValue(optionalModifierRecyclerModels, "getOptionalModifierRecyclerModels(...)");
        return getUpsellFromModifiers$default(this, optionalModifierRecyclerModels, false, 2, null);
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    @NotNull
    public ComboModifierRecyclerModel handleComboMealSelection(@NotNull ProductState productState, @NotNull ComboModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem, int requiredModifierAdapterViewType) {
        Intrinsics.checkNotNullParameter(productState, "productState");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        ComboModifierRecyclerModel.Builder selectedModifierId = new ComboModifierRecyclerModel.Builder().setId(modifier.getId()).setTitle(modifier.getTitle()).setSelectedModifierId(selectedModifierItem != null ? selectedModifierItem.getId() : null);
        MenuProduct menuProduct = selectedModifierItem != null ? selectedModifierItem.getMenuProduct() : null;
        String id = modifier.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        Intrinsics.checkNotNull(selectedModifierId);
        ComboModifierRecyclerModel comboModifierRecyclerModelBuild = fillComboModifier(productState, id, selectedModifierId, menuProduct, requiredModifierAdapterViewType).build();
        for (ProductModifierItemRecyclerModel productModifierItemRecyclerModel : modifier.getModifierMap().values()) {
            comboModifierRecyclerModelBuild.addProductModifierItem(new ProductModifierItemRecyclerModel.Builder().setId(productModifierItemRecyclerModel.getId()).setSkuId(productModifierItemRecyclerModel.getSkuId()).setName(productModifierItemRecyclerModel.getName()).setPrice(productModifierItemRecyclerModel.getPrice()).setMenuProduct(productModifierItemRecyclerModel.getMenuProduct()).build());
        }
        Intrinsics.checkNotNull(comboModifierRecyclerModelBuild);
        return comboModifierRecyclerModelBuild;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    public int isParentItemUpsellOptionSelected(@NotNull ProductState productState, @Nullable ProductModifierItemRecyclerModel selectedModifierItem) {
        Intrinsics.checkNotNullParameter(productState, "productState");
        if (selectedModifierItem == null || productState.getLinkedProduct() == null) {
            return 2;
        }
        String id = selectedModifierItem.getId();
        if (!m.b(id)) {
            return 2;
        }
        MenuProduct linkedProduct = productState.getLinkedProduct();
        return Intrinsics.areEqual(id, linkedProduct != null ? linkedProduct.getId() : null) ? 1 : 2;
    }

    @NotNull
    public final List<ComboModifierRecyclerModel> mapComboModifiers(@NotNull ProductState productState, @Nullable MenuProduct menuProduct, @Nullable HashMap<String, CartEntryModifier> selectedModifiers, int requiredModifierAdapterViewType) {
        Intrinsics.checkNotNullParameter(productState, "productState");
        List requiredModifierList = menuProduct != null ? menuProduct.getRequiredModifierList() : null;
        if (requiredModifierList == null) {
            requiredModifierList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (requiredModifierList.isEmpty()) {
            return arrayList;
        }
        List<MenuRequiredModifier> list = requiredModifierList;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (MenuRequiredModifier menuRequiredModifier : list) {
            Intrinsics.checkNotNull(menuRequiredModifier);
            arrayList2.add(getComboModifierRecyclerModelFromModifiers(productState, menuRequiredModifier, selectedModifiers, requiredModifierAdapterViewType));
        }
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    @NotNull
    public final List<OptionalModifierRecyclerModel> mapOptionalModifiers(@NotNull ProductState productState, @Nullable MenuProduct menuProduct, @Nullable MenuProduct linkedProduct, @Nullable String parentId, boolean isComboMealModifier) {
        Intrinsics.checkNotNullParameter(productState, "productState");
        List optionalModifierList = menuProduct != null ? menuProduct.getOptionalModifierList() : null;
        if (optionalModifierList == null) {
            optionalModifierList = CollectionsKt.emptyList();
        }
        ArrayList<MenuOptionalModifier> arrayList = new ArrayList();
        for (Object obj : optionalModifierList) {
            if (((MenuOptionalModifier) obj).isAvailable()) {
                arrayList.add(obj);
            }
        }
        boolean zIsEmpty = arrayList.isEmpty();
        if (zIsEmpty && linkedProduct == null) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        if (!zIsEmpty) {
            for (MenuOptionalModifier menuOptionalModifier : arrayList) {
                OptionalModifierRecyclerModel optionalModifierRecyclerModelBuild = new OptionalModifierRecyclerModel.Builder().setId(menuOptionalModifier.getId()).setSkuId(menuOptionalModifier.getSkuId()).setTitle(menuOptionalModifier.getName()).setDefaultModifierId(menuOptionalModifier.getDefaultSelectedProductId()).setImageUrl(menuOptionalModifier.getImageUrl()).setUpsell(menuOptionalModifier.isUpsell()).setComboMealModifier(isComboMealModifier).build(parentId);
                List productList = menuOptionalModifier.getProductList();
                Intrinsics.checkNotNullExpressionValue(productList, "getProductList(...)");
                ArrayList<MenuProduct> arrayList3 = new ArrayList();
                for (Object obj2 : productList) {
                    if (((MenuProduct) obj2).isAvailable()) {
                        arrayList3.add(obj2);
                    }
                }
                for (MenuProduct menuProduct2 : arrayList3) {
                    optionalModifierRecyclerModelBuild.addProductModifierItem(new ProductModifierItemRecyclerModel.Builder().setId(menuProduct2.getId()).setSkuId(menuProduct2.getSkuId()).setName(menuProduct2.getName()).setPrice(menuProduct2.getPrice()).build());
                }
                arrayList2.add(optionalModifierRecyclerModelBuild);
            }
        }
        if (linkedProduct != null && linkedProduct.isAvailable()) {
            arrayList2.add(buildOptionalModifierRecyclerModelForParentItemUpsell(productState, linkedProduct, parentId, isComboMealModifier));
        }
        return arrayList2;
    }

    @NotNull
    public final List<RequiredModifierRecyclerModel> mapRequiredModifiers(@NotNull ProductState productState, @Nullable MenuProduct menuProduct, boolean isComboMeal, int requiredModifierAdapterViewType) {
        int size;
        String nestedLabel;
        Intrinsics.checkNotNullParameter(productState, "productState");
        List<MenuRequiredModifier> requiredModifierList = menuProduct != null ? menuProduct.getRequiredModifierList() : null;
        if (requiredModifierList == null) {
            requiredModifierList = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (!requiredModifierList.isEmpty()) {
            for (MenuRequiredModifier menuRequiredModifier : requiredModifierList) {
                List<MenuProduct> productList = menuRequiredModifier.getProductList();
                List toggleableProductList = menuRequiredModifier.getToggleableProductList();
                Intrinsics.checkNotNull(toggleableProductList);
                List list = toggleableProductList;
                final LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
                for (Object obj : list) {
                    linkedHashMap.put(obj, (String) obj);
                }
                Function1<? super MenuProduct, Boolean> function1 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.a
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.mapRequiredModifiers$lambda$1(linkedHashMap, (MenuProduct) obj2));
                    }
                };
                Function1<? super MenuProduct, Boolean> function2 = new Function1() { // from class: com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.b
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.mapRequiredModifiers$lambda$2(linkedHashMap, (MenuProduct) obj2));
                    }
                };
                Intrinsics.checkNotNull(productList);
                List<MenuProduct> list2 = CollectionsKt.toList(CollectionsKt.plus(filterModifiersList(productList, function2), filterModifiersList(productList, function1)));
                if (productState.isInEditMode() || CollectionUtils.isNullOrEmpty(toggleableProductList) || (size = list2.size() - toggleableProductList.size()) < 0) {
                    size = -1;
                    nestedLabel = null;
                } else {
                    nestedLabel = menuRequiredModifier.getNestedLabel();
                }
                RequiredModifierRecyclerModel requiredModifierRecyclerModel = new RequiredModifierRecyclerModel(menuRequiredModifier.getId(), requiredModifierAdapterViewType, menuRequiredModifier.getName(), menuRequiredModifier.getDefaultSelectedProductId(), size, nestedLabel, isComboMeal);
                for (MenuProduct menuProduct2 : list2) {
                    requiredModifierRecyclerModel.addProductModifierItem(new ProductModifierItemRecyclerModel.Builder().setId(menuProduct2.getId()).setSkuId(menuProduct2.getSkuId()).setName(menuProduct2.getName()).setPrice(menuProduct2.getPrice()).setMenuProduct(menuProduct2).build());
                }
                arrayList.add(requiredModifierRecyclerModel);
            }
        }
        return arrayList;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    @Nullable
    public OptionalModifierRecyclerModelsWrapper onOptionalModifierContainerSelected(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @Nullable OptionalModifierRecyclerModel modifier) {
        boolean z = modifier != null && modifier.isExpanded();
        if (modifier == null) {
            return null;
        }
        String parentId = modifier.getParentId();
        Intrinsics.checkNotNullExpressionValue(parentId, "getParentId(...)");
        OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper = findOptionalModifiersWrapper(productDetailsRecyclerModelWrapper, parentId);
        if (optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper == null) {
            return null;
        }
        for (OptionalModifierRecyclerModel optionalModifierRecyclerModel : optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper.getOptionalModifierRecyclerModels()) {
            optionalModifierRecyclerModel.setExpanded(false);
            optionalModifierRecyclerModel.setSelected(false);
        }
        modifier.setExpanded(!z);
        modifier.setSelected(true);
        return optionalModifierRecyclerModelsWrapperFindOptionalModifiersWrapper;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    public boolean onUpsellModifierSelected(@NotNull ProductState productState, @Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @Nullable ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem) {
        List<ComboModifierRecyclerModel> comboModifierRecyclerModels;
        Intrinsics.checkNotNullParameter(productState, "productState");
        if (modifier != null) {
            modifier.setSelectedModifierId(selectedModifierItem != null ? selectedModifierItem.getId() : null);
        }
        boolean z = false;
        if (modifier != null && modifier.isComboMealModifier()) {
            z = true;
        }
        if (z) {
            String parentId = modifier != null ? modifier.getParentId() : null;
            if (productDetailsRecyclerModelWrapper != null && (comboModifierRecyclerModels = productDetailsRecyclerModelWrapper.getComboModifierRecyclerModels()) != null) {
                for (ComboModifierRecyclerModel comboModifierRecyclerModel : comboModifierRecyclerModels) {
                    if (Intrinsics.areEqual(comboModifierRecyclerModel.getId(), parentId)) {
                        setSelectedOptionalModifierId(modifier, selectedModifierItem, comboModifierRecyclerModel.getOptionalModifierRecyclerModelsWrapper());
                    }
                }
            }
        } else {
            setSelectedOptionalModifierId(modifier, selectedModifierItem, productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getOptionalModifierRecyclerModelsWrapper() : null);
        }
        if (modifier != null && modifier.isParentItemUpsell()) {
            productState.setParentItemUpsellSelected(isParentItemUpsellOptionSelected(productState, selectedModifierItem));
        }
        return z;
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    public void restoreSelectedModifiers(@NotNull ProductState productState, @Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @NotNull HashMap<String, CartEntryModifier> selectedModifiers) {
        Intrinsics.checkNotNullParameter(productState, "productState");
        Intrinsics.checkNotNullParameter(selectedModifiers, "selectedModifiers");
        if (productState.isComboMeal()) {
            restoreSelectedModifiersForCombo(productState, productDetailsRecyclerModelWrapper, productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getComboModifierRecyclerModels() : null, selectedModifiers);
            return;
        }
        updateSelectedModifierIds$default(this, productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getRequiredModifierRecyclerModels() : null, selectedModifiers, null, 4, null);
        List optionalModifierRecyclerModelsWrapper = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getOptionalModifierRecyclerModelsWrapper() : null;
        if (optionalModifierRecyclerModelsWrapper != null) {
            updateSelectedModifierIds(optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels(), selectedModifiers, productDetailsRecyclerModelWrapper.getProductUpsellRecyclerModel());
        }
    }

    public final void restoreSelectedModifiersForCombo(@NotNull ProductState productState, @Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @Nullable List<? extends ComboModifierRecyclerModel> comboModifierRecyclerModelList, @NotNull HashMap<String, CartEntryModifier> selectedModifiers) {
        ProductUpsellRecyclerModel productUpsellRecyclerModel;
        Intrinsics.checkNotNullParameter(productState, "productState");
        Intrinsics.checkNotNullParameter(selectedModifiers, "selectedModifiers");
        List<? extends ComboModifierRecyclerModel> list = comboModifierRecyclerModelList;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (ComboModifierRecyclerModel comboModifierRecyclerModel : comboModifierRecyclerModelList) {
            CartEntryModifier cartEntryModifier = selectedModifiers.get(comboModifierRecyclerModel.getId());
            if (cartEntryModifier != null) {
                HashMap modifiers = cartEntryModifier.getModifiers();
                Intrinsics.checkNotNullExpressionValue(modifiers, "getModifiers(...)");
                if (!modifiers.isEmpty()) {
                    MobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl = this;
                    updateSelectedModifierIds$default(mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl, comboModifierRecyclerModel.getRequiredModifierRecyclerModels(), modifiers, null, 4, null);
                    mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl.updateSelectedModifierIds(comboModifierRecyclerModel.getOptionalModifierRecyclerModelsWrapper().getOptionalModifierRecyclerModels(), modifiers, comboModifierRecyclerModel.getProductUpsellRecyclerModel());
                    this = mobileOrderProductDetailsRecyclerViewHandlerUseCaseImpl;
                }
            }
        }
        if (productState.isParentItemUpsellPreviouslySelected() == 1) {
            if (productDetailsRecyclerModelWrapper != null && (productUpsellRecyclerModel = productDetailsRecyclerModelWrapper.getProductUpsellRecyclerModel()) != null) {
                MenuProduct linkedProduct = productState.getLinkedProduct();
                productUpsellRecyclerModel.setSelectedModifierId(linkedProduct != null ? linkedProduct.getId() : null);
            }
            productState.setParentItemUpsellSelected(1);
        }
    }

    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    public void selectModifierUpsell(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @NotNull ProductModifierRecyclerModel modifier, @Nullable ProductModifierItemRecyclerModel selectedModifierItem, boolean isComboMealModifier) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        if (!isComboMealModifier) {
            ProductUpsellRecyclerModel productUpsellRecyclerModel = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getProductUpsellRecyclerModel() : null;
            if (productUpsellRecyclerModel != null) {
                productUpsellRecyclerModel.setSelectedModifierId(selectedModifierItem != null ? selectedModifierItem.getId() : null);
                return;
            }
            return;
        }
        String parentId = modifier.getParentId();
        List<ComboModifierRecyclerModel> comboModifierRecyclerModels = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getComboModifierRecyclerModels() : null;
        if (comboModifierRecyclerModels == null) {
            comboModifierRecyclerModels = CollectionsKt.emptyList();
        }
        for (ComboModifierRecyclerModel comboModifierRecyclerModel : comboModifierRecyclerModels) {
            if (Intrinsics.areEqual(comboModifierRecyclerModel.getId(), parentId)) {
                comboModifierRecyclerModel.getProductUpsellRecyclerModel().setSelectedModifierId(selectedModifierItem != null ? selectedModifierItem.getId() : null);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    @Override // com.disney.wdpro.opp.dine.mvvm.product.domain.use_case.MobileOrderProductDetailsRecyclerViewHandlerUseCase
    public int updateProductPriceView(@Nullable ProductDetailsRecyclerModelWrapper productDetailsRecyclerModelWrapper, @NotNull ProductState productState, boolean isComboMealModifier) {
        int priceSum;
        List requiredModifierRecyclerModels;
        ProductModifierItemRecyclerModel selectedModifier;
        List comboModifierRecyclerModels;
        Intrinsics.checkNotNullParameter(productState, "productState");
        boolean z = true;
        boolean zIsCustomized = false;
        if (isComboMealModifier) {
            PriceSumCustomized comboPriceSumCustomized = (productDetailsRecyclerModelWrapper == null || (comboModifierRecyclerModels = productDetailsRecyclerModelWrapper.getComboModifierRecyclerModels()) == null) ? null : MobileOrderListModifierExtKt.getComboPriceSumCustomized(comboModifierRecyclerModels);
            priceSum = comboPriceSumCustomized != null ? comboPriceSumCustomized.getPriceSum() : 0;
            if (comboPriceSumCustomized != null && comboPriceSumCustomized.isCustomized()) {
                zIsCustomized = true;
            }
        } else {
            priceSum = (productDetailsRecyclerModelWrapper == null || (requiredModifierRecyclerModels = productDetailsRecyclerModelWrapper.getRequiredModifierRecyclerModels()) == null) ? 0 : MobileOrderListModifierExtKt.getPriceSum(requiredModifierRecyclerModels);
            zIsCustomized = priceSum > 0;
            OptionalModifierRecyclerModelsWrapper optionalModifierRecyclerModelsWrapper = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getOptionalModifierRecyclerModelsWrapper() : null;
            if (optionalModifierRecyclerModelsWrapper != null) {
                List optionalModifierRecyclerModels = optionalModifierRecyclerModelsWrapper.getOptionalModifierRecyclerModels();
                Intrinsics.checkNotNullExpressionValue(optionalModifierRecyclerModels, "getOptionalModifierRecyclerModels(...)");
                PriceSumCustomized optionalPriceSumCustomized = MobileOrderListModifierExtKt.getOptionalPriceSumCustomized(optionalModifierRecyclerModels);
                priceSum += optionalPriceSumCustomized.getPriceSum();
                zIsCustomized = optionalPriceSumCustomized.isCustomized();
            }
        }
        MenuProduct product = productState.getProduct();
        if (product == null || !product.isComboMeal()) {
            z = zIsCustomized;
        } else {
            ProductUpsellRecyclerModel productUpsellRecyclerModel = productDetailsRecyclerModelWrapper != null ? productDetailsRecyclerModelWrapper.getProductUpsellRecyclerModel() : null;
            if (productUpsellRecyclerModel == null || productState.isParentItemUpsellSelected() != 1 || (selectedModifier = productUpsellRecyclerModel.getSelectedModifier()) == null) {
                z = zIsCustomized;
            } else {
                priceSum += selectedModifier.getPrice();
            }
        }
        productState.setCustomized(z);
        return priceSum;
    }
}
