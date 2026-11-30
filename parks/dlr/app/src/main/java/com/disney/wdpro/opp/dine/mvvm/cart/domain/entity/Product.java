package com.disney.wdpro.opp.dine.mvvm.cart.domain.entity;

import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0006\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u0006J\u0013\u0010\u001c\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u0006H\u0016J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\t\u0010$\u001a\u00020\fHÆ\u0003JX\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010&J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0018¨\u0006("}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/Product;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "uuid", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "name", "price", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "imageUrl", "modifiers", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/ProductModifier;", "isComboMeal", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Z)V", "getUuid", "()Ljava/lang/String;", "getName", "getPrice", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getImageUrl", "getModifiers", "()Ljava/util/List;", "()Z", "getPriceInDollars", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "getPriceInCents", "equals", "other", "hashCode", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Z)Lcom/disney/wdpro/opp/dine/mvvm/cart/domain/entity/Product;", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Product {
    public static final int $stable = 8;

    @Nullable
    private final String imageUrl;
    private final boolean isComboMeal;

    @Nullable
    private final List<ProductModifier> modifiers;

    @Nullable
    private final String name;

    @Nullable
    private final Integer price;

    @NotNull
    private final String uuid;

    public Product(@NotNull String str, @Nullable String str2, @Nullable Integer num, @Nullable String str3, @Nullable List<ProductModifier> list, boolean z) {
        Intrinsics.checkNotNullParameter(str, "uuid");
        this.uuid = str;
        this.name = str2;
        this.price = num;
        this.imageUrl = str3;
        this.modifiers = list;
        this.isComboMeal = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Product copy$default(Product product, String str, String str2, Integer num, String str3, List list, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = product.uuid;
        }
        if ((i & 2) != 0) {
            str2 = product.name;
        }
        if ((i & 4) != 0) {
            num = product.price;
        }
        if ((i & 8) != 0) {
            str3 = product.imageUrl;
        }
        if ((i & 16) != 0) {
            list = product.modifiers;
        }
        if ((i & 32) != 0) {
            z = product.isComboMeal;
        }
        List list2 = list;
        boolean z2 = z;
        return product.copy(str, str2, num, str3, list2, z2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUuid() {
        return this.uuid;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getPrice() {
        return this.price;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final List<ProductModifier> component5() {
        return this.modifiers;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final boolean getIsComboMeal() {
        return this.isComboMeal;
    }

    @NotNull
    public final Product copy(@NotNull String uuid, @Nullable String name, @Nullable Integer price, @Nullable String imageUrl, @Nullable List<ProductModifier> modifiers, boolean isComboMeal) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return new Product(uuid, name, price, imageUrl, modifiers, isComboMeal);
    }

    public boolean equals(@Nullable Object other) {
        if (!(other == null ? true : other instanceof Product)) {
            return false;
        }
        Product product = (Product) other;
        if (!Intrinsics.areEqual(product != null ? product.name : null, this.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(product != null ? product.price : null, this.price)) {
            return false;
        }
        if (Intrinsics.areEqual(product != null ? product.imageUrl : null, this.imageUrl)) {
            return Intrinsics.areEqual(product != null ? product.modifiers : null, this.modifiers);
        }
        return false;
    }

    @Nullable
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    public final List<ProductModifier> getModifiers() {
        return this.modifiers;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Integer getPrice() {
        return this.price;
    }

    public final int getPriceInCents() {
        Integer num = this.price;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public final double getPriceInDollars() {
        Integer num = this.price;
        if (num != null) {
            return ((double) num.intValue()) / 100.0d;
        }
        return 0.0d;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Integer num = this.price;
        int iIntValue = (iHashCode + (num != null ? num.intValue() : 0)) * 31;
        String str2 = this.imageUrl;
        int iHashCode2 = (iIntValue + (str2 != null ? str2.hashCode() : 0)) * 31;
        List<ProductModifier> list = this.modifiers;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final boolean isComboMeal() {
        return this.isComboMeal;
    }

    @NotNull
    public String toString() {
        return "Product(uuid=" + this.uuid + ", name=" + this.name + ", price=" + this.price + ", imageUrl=" + this.imageUrl + ", modifiers=" + this.modifiers + ", isComboMeal=" + this.isComboMeal + ")";
    }
}
