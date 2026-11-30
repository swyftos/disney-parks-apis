package com.disney.wdpro.opp.dine.ui.model;

import com.disney.wdpro.opp.dine.common.OppStringUtils;
import com.disney.wdpro.opp.dine.data.services.order.model.MenuProduct;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0002\u0014\u0015B?\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "Ljava/io/Serializable;", "menuProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "isUpsellProduct", OppStringUtils.EMPTY_STRING, "categoryName", OppStringUtils.EMPTY_STRING, "subCategoryName", "categoryId", "isFeaturedItem", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getMenuProduct", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "()Z", "getCategoryName", "()Ljava/lang/String;", "getSubCategoryName", "getCategoryId", "Companion", "Builder", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MenuProductWrapper implements Serializable {
    private static final long serialVersionUID = 1;

    @Nullable
    private final String categoryId;

    @Nullable
    private final String categoryName;
    private final boolean isFeaturedItem;
    private final boolean isUpsellProduct;

    @NotNull
    private final MenuProduct menuProduct;

    @Nullable
    private final String subCategoryName;
    public static final int $stable = 8;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\r\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0010\u0010\u000e\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\fJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\nJ\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0013\u001a\u00020\u0003HÀ\u0003¢\u0006\u0002\b\u0014J\u0013\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\n2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\fHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper$Builder;", OppStringUtils.EMPTY_STRING, "menuProduct", "Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;)V", "getMenuProduct$opp_dine_ui_release", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/MenuProduct;", "setMenuProduct$opp_dine_ui_release", "upsellProduct", OppStringUtils.EMPTY_STRING, "categoryName", OppStringUtils.EMPTY_STRING, "subCategoryName", "categoryId", "isFeaturedItem", "featuredItem", "build", "Lcom/disney/wdpro/opp/dine/ui/model/MenuProductWrapper;", "component1", "component1$opp_dine_ui_release", "copy", "equals", "other", "hashCode", OppStringUtils.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Builder {
        public static final int $stable = 8;

        @Nullable
        private String categoryId;

        @Nullable
        private String categoryName;
        private boolean isFeaturedItem;

        @NotNull
        private MenuProduct menuProduct;

        @Nullable
        private String subCategoryName;
        private boolean upsellProduct;

        public Builder(@NotNull MenuProduct menuProduct) {
            Intrinsics.checkNotNullParameter(menuProduct, "menuProduct");
            this.menuProduct = menuProduct;
        }

        public static /* synthetic */ Builder copy$default(Builder builder, MenuProduct menuProduct, int i, Object obj) {
            if ((i & 1) != 0) {
                menuProduct = builder.menuProduct;
            }
            return builder.copy(menuProduct);
        }

        @NotNull
        public final MenuProductWrapper build() {
            return new MenuProductWrapper(this.menuProduct, this.upsellProduct, this.categoryName, this.subCategoryName, this.categoryId, this.isFeaturedItem, null);
        }

        @NotNull
        public final Builder categoryId(@Nullable String categoryId) {
            this.categoryId = categoryId;
            return this;
        }

        @NotNull
        public final Builder categoryName(@Nullable String categoryName) {
            this.categoryName = categoryName;
            return this;
        }

        @NotNull
        /* JADX INFO: renamed from: component1$opp_dine_ui_release, reason: from getter */
        public final MenuProduct getMenuProduct() {
            return this.menuProduct;
        }

        @NotNull
        public final Builder copy(@NotNull MenuProduct menuProduct) {
            Intrinsics.checkNotNullParameter(menuProduct, "menuProduct");
            return new Builder(menuProduct);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Builder) && Intrinsics.areEqual(this.menuProduct, ((Builder) other).menuProduct);
        }

        @NotNull
        public final Builder featuredItem(boolean isFeaturedItem) {
            this.isFeaturedItem = isFeaturedItem;
            return this;
        }

        @NotNull
        public final MenuProduct getMenuProduct$opp_dine_ui_release() {
            return this.menuProduct;
        }

        public int hashCode() {
            return this.menuProduct.hashCode();
        }

        @NotNull
        public final Builder menuProduct(@NotNull MenuProduct menuProduct) {
            Intrinsics.checkNotNullParameter(menuProduct, "menuProduct");
            this.menuProduct = menuProduct;
            return this;
        }

        public final void setMenuProduct$opp_dine_ui_release(@NotNull MenuProduct menuProduct) {
            Intrinsics.checkNotNullParameter(menuProduct, "<set-?>");
            this.menuProduct = menuProduct;
        }

        @NotNull
        public final Builder subCategoryName(@Nullable String subCategoryName) {
            this.subCategoryName = subCategoryName;
            return this;
        }

        @NotNull
        public String toString() {
            return "Builder(menuProduct=" + this.menuProduct + ")";
        }

        @NotNull
        public final Builder upsellProduct(boolean upsellProduct) {
            this.upsellProduct = upsellProduct;
            return this;
        }
    }

    public /* synthetic */ MenuProductWrapper(MenuProduct menuProduct, boolean z, String str, String str2, String str3, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(menuProduct, z, str, str2, str3, z2);
    }

    @Nullable
    public final String getCategoryId() {
        return this.categoryId;
    }

    @Nullable
    public final String getCategoryName() {
        return this.categoryName;
    }

    @NotNull
    public final MenuProduct getMenuProduct() {
        return this.menuProduct;
    }

    @Nullable
    public final String getSubCategoryName() {
        return this.subCategoryName;
    }

    /* JADX INFO: renamed from: isFeaturedItem, reason: from getter */
    public final boolean getIsFeaturedItem() {
        return this.isFeaturedItem;
    }

    /* JADX INFO: renamed from: isUpsellProduct, reason: from getter */
    public final boolean getIsUpsellProduct() {
        return this.isUpsellProduct;
    }

    private MenuProductWrapper(MenuProduct menuProduct, boolean z, String str, String str2, String str3, boolean z2) {
        this.menuProduct = menuProduct;
        this.isUpsellProduct = z;
        this.categoryName = str;
        this.subCategoryName = str2;
        this.categoryId = str3;
        this.isFeaturedItem = z2;
    }
}
