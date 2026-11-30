package com.disney.wdpro.opp.dine.mvvm.product.model;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.data.services.order.model.CartEntry;
import com.disney.wdpro.opp.dine.data.services.order.model.FacilityMenu;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import com.disney.wdpro.opp.dine.ui.model.MenuProductWrapper;
import com.google.common.base.y;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010!\n\u0002\b%\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010>J(\u0010?\u001a\u00020:2\u0006\u0010@\u001a\u00020A2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010B2\b\u0010=\u001a\u0004\u0018\u00010>J\u001e\u0010C\u001a\u0004\u0018\u00010\u00032\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010=\u001a\u0004\u0018\u00010>H\u0002J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0005HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010I\u001a\u00020\u000bHÆ\u0003J\t\u0010J\u001a\u00020\u000bHÆ\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0005HÆ\u0003J\u000f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\t0\u0014HÆ\u0003J§\u0001\u0010R\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0010\u001a\u00020\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00052\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0014HÆ\u0001J\u0013\u0010S\u001a\u00020\u00052\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010U\u001a\u00020\u000bHÖ\u0001J\t\u0010V\u001a\u00020\tHÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u001b\"\u0004\b\u001e\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u001b\"\u0004\b\u001f\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\n\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010$\"\u0004\b%\u0010&R\u001a\u0010\f\u001a\u00020\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010$\"\u0004\b'\u0010&R\u001c\u0010\r\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010!\"\u0004\b)\u0010#R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010!\"\u0004\b+\u0010#R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010!\"\u0004\b-\u0010#R\u001a\u0010\u0010\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u001b\"\u0004\b.\u0010\u001dR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001aR\u001a\u0010\u0012\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u001b\"\u0004\b1\u0010\u001dR \u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\t0\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u0011\u00106\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b6\u0010\u001bR\u0011\u00107\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b7\u0010\u001bR\u0011\u00108\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b8\u0010\u001b¨\u0006W"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductState;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "product", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "isCustomized", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isInEditMode", "isAddAnimInProgress", "cartEntryId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isParentItemUpsellSelected", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "isParentItemUpsellPreviouslySelected", "categoryName", "subCategoryName", "categoryId", "isFeaturedItem", "linkedProduct", "isUpsellProduct", "uuids", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;ZZZLjava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;ZLjava/util/List;)V", "getProduct", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "setProduct", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)V", "()Z", "setCustomized", "(Z)V", "setInEditMode", "setAddAnimInProgress", "getCartEntryId", "()Ljava/lang/String;", "setCartEntryId", "(Ljava/lang/String;)V", "()I", "setParentItemUpsellSelected", "(I)V", "setParentItemUpsellPreviouslySelected", "getCategoryName", "setCategoryName", "getSubCategoryName", "setSubCategoryName", "getCategoryId", "setCategoryId", "setFeaturedItem", "getLinkedProduct", "setLinkedProduct", "setUpsellProduct", "getUuids", "()Ljava/util/List;", "setUuids", "(Ljava/util/List;)V", "isComboMeal", "isAlcohol", "isUpsell", "createProductDetails", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "productWrapper", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "facilityMenu", "Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityMenu;", "createProductDetailsForEditMode", "cartEntry", "Lcom/disney/wdpro/opp/dine/data/services/order/model/CartEntry;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getLinkedProductIfAvailable", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "equals", "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductState {
    public static final int $stable = 8;

    @Nullable
    private String cartEntryId;

    @Nullable
    private String categoryId;

    @Nullable
    private String categoryName;
    private boolean isAddAnimInProgress;
    private boolean isCustomized;
    private boolean isFeaturedItem;
    private boolean isInEditMode;
    private int isParentItemUpsellPreviouslySelected;
    private int isParentItemUpsellSelected;
    private boolean isUpsellProduct;

    @Nullable
    private MenuProduct linkedProduct;

    @Nullable
    private MenuProduct product;

    @Nullable
    private String subCategoryName;

    @NotNull
    private List<String> uuids;

    public ProductState() {
        this(null, false, false, false, null, 0, 0, null, null, null, false, null, false, null, 16383, null);
    }

    private final MenuProduct getLinkedProductIfAvailable(MenuProduct product, FacilityMenu facilityMenu) {
        String linkedMenuItemUuid = product != null ? product.getLinkedMenuItemUuid() : null;
        if (linkedMenuItemUuid == null || linkedMenuItemUuid.length() == 0 || facilityMenu == null) {
            return null;
        }
        return facilityMenu.getProductById(linkedMenuItemUuid);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final MenuProduct getProduct() {
        return this.product;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final boolean getIsFeaturedItem() {
        return this.isFeaturedItem;
    }

    @Nullable
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final MenuProduct getLinkedProduct() {
        return this.linkedProduct;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getIsUpsellProduct() {
        return this.isUpsellProduct;
    }

    @NotNull
    public final List<String> component14() {
        return this.uuids;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getIsCustomized() {
        return this.isCustomized;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getIsInEditMode() {
        return this.isInEditMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsAddAnimInProgress() {
        return this.isAddAnimInProgress;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getCartEntryId() {
        return this.cartEntryId;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getIsParentItemUpsellSelected() {
        return this.isParentItemUpsellSelected;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getIsParentItemUpsellPreviouslySelected() {
        return this.isParentItemUpsellPreviouslySelected;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCategoryName() {
        return this.categoryName;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getSubCategoryName() {
        return this.subCategoryName;
    }

    @NotNull
    public final ProductState copy(@Nullable MenuProduct product, boolean isCustomized, boolean isInEditMode, boolean isAddAnimInProgress, @Nullable String cartEntryId, int isParentItemUpsellSelected, int isParentItemUpsellPreviouslySelected, @Nullable String categoryName, @Nullable String subCategoryName, @Nullable String categoryId, boolean isFeaturedItem, @Nullable MenuProduct linkedProduct, boolean isUpsellProduct, @NotNull List<String> uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        return new ProductState(product, isCustomized, isInEditMode, isAddAnimInProgress, cartEntryId, isParentItemUpsellSelected, isParentItemUpsellPreviouslySelected, categoryName, subCategoryName, categoryId, isFeaturedItem, linkedProduct, isUpsellProduct, uuids);
    }

    public final void createProductDetails(@NotNull MenuProductWrapper productWrapper, @Nullable FacilityMenu facilityMenu) {
        Intrinsics.checkNotNullParameter(productWrapper, "productWrapper");
        MenuProduct menuProduct = productWrapper.getMenuProduct();
        this.product = menuProduct;
        this.linkedProduct = getLinkedProductIfAvailable(menuProduct, facilityMenu);
        this.isUpsellProduct = productWrapper.isUpsellProduct();
        this.categoryName = productWrapper.getCategoryName();
        this.subCategoryName = productWrapper.getSubCategoryName();
        this.categoryId = productWrapper.getCategoryId();
        this.isFeaturedItem = productWrapper.isFeaturedItem();
    }

    public final void createProductDetailsForEditMode(@NotNull CartEntry cartEntry, @Nullable List<String> uuids, @Nullable FacilityMenu facilityMenu) {
        Intrinsics.checkNotNullParameter(cartEntry, "cartEntry");
        this.product = cartEntry.getProduct();
        if (uuids != null) {
            this.uuids = CollectionsKt.toMutableList(uuids);
        }
        int i = !y.b(cartEntry.getLinkedUpsellCartEntryId()) ? 1 : 2;
        this.isParentItemUpsellPreviouslySelected = i;
        if (this.isParentItemUpsellSelected == 0) {
            this.isParentItemUpsellSelected = i;
        }
        this.linkedProduct = getLinkedProductIfAvailable(this.product, facilityMenu);
        this.isInEditMode = true;
        this.cartEntryId = cartEntry.getId();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductState)) {
            return false;
        }
        ProductState productState = (ProductState) other;
        return Intrinsics.areEqual(this.product, productState.product) && this.isCustomized == productState.isCustomized && this.isInEditMode == productState.isInEditMode && this.isAddAnimInProgress == productState.isAddAnimInProgress && Intrinsics.areEqual(this.cartEntryId, productState.cartEntryId) && this.isParentItemUpsellSelected == productState.isParentItemUpsellSelected && this.isParentItemUpsellPreviouslySelected == productState.isParentItemUpsellPreviouslySelected && Intrinsics.areEqual(this.categoryName, productState.categoryName) && Intrinsics.areEqual(this.subCategoryName, productState.subCategoryName) && Intrinsics.areEqual(this.categoryId, productState.categoryId) && this.isFeaturedItem == productState.isFeaturedItem && Intrinsics.areEqual(this.linkedProduct, productState.linkedProduct) && this.isUpsellProduct == productState.isUpsellProduct && Intrinsics.areEqual(this.uuids, productState.uuids);
    }

    @Nullable
    public final String getCartEntryId() {
        return this.cartEntryId;
    }

    @Nullable
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    public final String getCategoryName() {
        return this.categoryName;
    }

    @Nullable
    public final MenuProduct getLinkedProduct() {
        return this.linkedProduct;
    }

    @Nullable
    public final MenuProduct getProduct() {
        return this.product;
    }

    @Nullable
    public final String getSubCategoryName() {
        return this.subCategoryName;
    }

    @NotNull
    public final List<String> getUuids() {
        return this.uuids;
    }

    public int hashCode() {
        MenuProduct menuProduct = this.product;
        int iHashCode = (((((((menuProduct == null ? 0 : menuProduct.hashCode()) * 31) + Boolean.hashCode(this.isCustomized)) * 31) + Boolean.hashCode(this.isInEditMode)) * 31) + Boolean.hashCode(this.isAddAnimInProgress)) * 31;
        String str = this.cartEntryId;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Integer.hashCode(this.isParentItemUpsellSelected)) * 31) + Integer.hashCode(this.isParentItemUpsellPreviouslySelected)) * 31;
        String str2 = this.categoryName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subCategoryName;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.categoryId;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Boolean.hashCode(this.isFeaturedItem)) * 31;
        MenuProduct menuProduct2 = this.linkedProduct;
        return ((((iHashCode5 + (menuProduct2 != null ? menuProduct2.hashCode() : 0)) * 31) + Boolean.hashCode(this.isUpsellProduct)) * 31) + this.uuids.hashCode();
    }

    public final boolean isAddAnimInProgress() {
        return this.isAddAnimInProgress;
    }

    public final boolean isAlcohol() {
        MenuProduct menuProduct = this.product;
        return menuProduct != null && menuProduct.isAlcohol();
    }

    public final boolean isComboMeal() {
        MenuProduct menuProduct = this.product;
        return menuProduct != null && menuProduct.isComboMeal();
    }

    public final boolean isCustomized() {
        return this.isCustomized;
    }

    public final boolean isFeaturedItem() {
        return this.isFeaturedItem;
    }

    public final boolean isInEditMode() {
        return this.isInEditMode;
    }

    public final int isParentItemUpsellPreviouslySelected() {
        return this.isParentItemUpsellPreviouslySelected;
    }

    public final int isParentItemUpsellSelected() {
        return this.isParentItemUpsellSelected;
    }

    public final boolean isUpsell() {
        MenuProduct menuProduct = this.product;
        return menuProduct != null && menuProduct.isUpsell();
    }

    public final boolean isUpsellProduct() {
        return this.isUpsellProduct;
    }

    public final void setAddAnimInProgress(boolean z) {
        this.isAddAnimInProgress = z;
    }

    public final void setCartEntryId(@Nullable String str) {
        this.cartEntryId = str;
    }

    public final void setCategoryId(@Nullable String str) {
        this.categoryId = str;
    }

    public final void setCategoryName(@Nullable String str) {
        this.categoryName = str;
    }

    public final void setCustomized(boolean z) {
        this.isCustomized = z;
    }

    public final void setFeaturedItem(boolean z) {
        this.isFeaturedItem = z;
    }

    public final void setInEditMode(boolean z) {
        this.isInEditMode = z;
    }

    public final void setLinkedProduct(@Nullable MenuProduct menuProduct) {
        this.linkedProduct = menuProduct;
    }

    public final void setParentItemUpsellPreviouslySelected(int i) {
        this.isParentItemUpsellPreviouslySelected = i;
    }

    public final void setParentItemUpsellSelected(int i) {
        this.isParentItemUpsellSelected = i;
    }

    public final void setProduct(@Nullable MenuProduct menuProduct) {
        this.product = menuProduct;
    }

    public final void setSubCategoryName(@Nullable String str) {
        this.subCategoryName = str;
    }

    public final void setUpsellProduct(boolean z) {
        this.isUpsellProduct = z;
    }

    public final void setUuids(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.uuids = list;
    }

    @NotNull
    public String toString() {
        return "ProductState(product=" + this.product + ", isCustomized=" + this.isCustomized + ", isInEditMode=" + this.isInEditMode + ", isAddAnimInProgress=" + this.isAddAnimInProgress + ", cartEntryId=" + this.cartEntryId + ", isParentItemUpsellSelected=" + this.isParentItemUpsellSelected + ", isParentItemUpsellPreviouslySelected=" + this.isParentItemUpsellPreviouslySelected + ", categoryName=" + this.categoryName + ", subCategoryName=" + this.subCategoryName + ", categoryId=" + this.categoryId + ", isFeaturedItem=" + this.isFeaturedItem + ", linkedProduct=" + this.linkedProduct + ", isUpsellProduct=" + this.isUpsellProduct + ", uuids=" + this.uuids + ")";
    }

    public ProductState(@Nullable MenuProduct menuProduct, boolean z, boolean z2, boolean z3, @Nullable String str, int i, int i2, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z4, @Nullable MenuProduct menuProduct2, boolean z5, @NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "uuids");
        this.product = menuProduct;
        this.isCustomized = z;
        this.isInEditMode = z2;
        this.isAddAnimInProgress = z3;
        this.cartEntryId = str;
        this.isParentItemUpsellSelected = i;
        this.isParentItemUpsellPreviouslySelected = i2;
        this.categoryName = str2;
        this.subCategoryName = str3;
        this.categoryId = str4;
        this.isFeaturedItem = z4;
        this.linkedProduct = menuProduct2;
        this.isUpsellProduct = z5;
        this.uuids = list;
    }

    public /* synthetic */ ProductState(MenuProduct menuProduct, boolean z, boolean z2, boolean z3, String str, int i, int i2, String str2, String str3, String str4, boolean z4, MenuProduct menuProduct2, boolean z5, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : menuProduct, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? false : z3, (i3 & 16) != 0 ? null : str, (i3 & 32) != 0 ? 0 : i, (i3 & 64) != 0 ? 0 : i2, (i3 & 128) != 0 ? null : str2, (i3 & 256) != 0 ? null : str3, (i3 & 512) != 0 ? null : str4, (i3 & 1024) != 0 ? false : z4, (i3 & 2048) == 0 ? menuProduct2 : null, (i3 & 4096) == 0 ? z5 : false, (i3 & 8192) != 0 ? new ArrayList() : list);
    }
}
