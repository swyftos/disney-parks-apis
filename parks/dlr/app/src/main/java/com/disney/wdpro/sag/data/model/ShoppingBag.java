package com.disney.wdpro.sag.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.checkout.model.SignedCart;
import com.disney.wdpro.sag.common.ext.BagItemsExtKt;
import com.disney.wdpro.sag.data.service.model.CartItemWithDiscounts;
import com.disney.wdpro.sag.deeplink.ScanAndGoDeepLinks;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\u000eJ\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u000eJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\fJ\u0010\u0010\u0018\u001a\u00020\u00152\b\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ\b\u0010\u001c\u001a\u00020\u001aH\u0002J\u0006\u0010\u001d\u001a\u00020\u001eJ\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010#\u001a\u00020\u0012J\u0013\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0012HÖ\u0001J\t\u0010(\u001a\u00020\fHÖ\u0001J\u0016\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u0012R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005R\u0011\u0010\u001f\u001a\u00020\u00158F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 ¨\u0006-"}, d2 = {"Lcom/disney/wdpro/sag/data/model/ShoppingBag;", "Landroid/os/Parcelable;", "cartSession", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "<init>", "(Lcom/disney/wdpro/sag/checkout/model/CartSession;)V", "getCartSession", "()Lcom/disney/wdpro/sag/checkout/model/CartSession;", "setCartSession", "getItem", "Lcom/disney/wdpro/sag/data/service/model/CartItemWithDiscounts;", "uuid", "", "getItems", "", "getBagItems", "Lcom/disney/wdpro/sag/data/model/BagItem;", "countItems", "", "totalQuantityOfItems", "isEmpty", "", "getQuantityBySku", ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY, "remove", "removeDiscounts", "", "clear", "recalculateSubtotalFromLocal", "getSubtotal", "", "isDisneyVisaDiscountApplied", "()Z", "component1", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShoppingBag.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShoppingBag.kt\ncom/disney/wdpro/sag/data/model/ShoppingBag\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,69:1\n295#2,2:70\n774#2:73\n865#2,2:74\n1869#2,2:76\n1803#2,3:78\n1#3:72\n*S KotlinDebug\n*F\n+ 1 ShoppingBag.kt\ncom/disney/wdpro/sag/data/model/ShoppingBag\n*L\n14#1:70,2\n30#1:73\n30#1:74,2\n47#1:76,2\n59#1:78,3\n*E\n"})
public final /* data */ class ShoppingBag implements Parcelable {

    @Nullable
    private CartSession cartSession;

    @NotNull
    public static final Parcelable.Creator<ShoppingBag> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ShoppingBag> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShoppingBag createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ShoppingBag(parcel.readInt() == 0 ? null : CartSession.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShoppingBag[] newArray(int i) {
            return new ShoppingBag[i];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShoppingBag() {
        CartSession cartSession = null;
        this(cartSession, 1, cartSession);
    }

    public static /* synthetic */ ShoppingBag copy$default(ShoppingBag shoppingBag, CartSession cartSession, int i, Object obj) {
        if ((i & 1) != 0) {
            cartSession = shoppingBag.cartSession;
        }
        return shoppingBag.copy(cartSession);
    }

    private final void recalculateSubtotalFromLocal() {
        Float fValueOf;
        SignedCart cart;
        SignedCart cart2;
        List<CartItemWithDiscounts> cartItems;
        CartSession cartSession = this.cartSession;
        if (cartSession == null || (cart2 = cartSession.getCart()) == null || (cartItems = cart2.getCartItems()) == null) {
            fValueOf = null;
        } else {
            fValueOf = Float.valueOf(0.0f);
            Iterator<T> it = cartItems.iterator();
            while (it.hasNext()) {
                fValueOf = Float.valueOf(fValueOf.floatValue() + ((CartItemWithDiscounts) it.next()).getCost());
            }
        }
        CartSession cartSession2 = this.cartSession;
        if (cartSession2 == null || (cart = cartSession2.getCart()) == null) {
            return;
        }
        cart.setSubtotal(fValueOf != null ? fValueOf.floatValue() : 0.0f);
    }

    public final void clear() {
        this.cartSession = null;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CartSession getCartSession() {
        return this.cartSession;
    }

    @NotNull
    public final ShoppingBag copy(@Nullable CartSession cartSession) {
        return new ShoppingBag(cartSession);
    }

    public final int countItems() {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        CartSession cartSession = this.cartSession;
        if (cartSession == null || (cart = cartSession.getCart()) == null || (cartItems = cart.getCartItems()) == null) {
            return 0;
        }
        return cartItems.size();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ShoppingBag) && Intrinsics.areEqual(this.cartSession, ((ShoppingBag) other).cartSession);
    }

    @NotNull
    public final List<BagItem> getBagItems() {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        List<BagItem> bagItems;
        CartSession cartSession = this.cartSession;
        return (cartSession == null || (cart = cartSession.getCart()) == null || (cartItems = cart.getCartItems()) == null || (bagItems = BagItemsExtKt.toBagItems(cartItems)) == null) ? CollectionsKt.emptyList() : bagItems;
    }

    @Nullable
    public final CartSession getCartSession() {
        return this.cartSession;
    }

    @Nullable
    public final CartItemWithDiscounts getItem(@NotNull String uuid) {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        CartSession cartSession = this.cartSession;
        Object obj = null;
        if (cartSession == null || (cart = cartSession.getCart()) == null || (cartItems = cart.getCartItems()) == null) {
            return null;
        }
        for (Object obj2 : cartItems) {
            if (Intrinsics.areEqual(((CartItemWithDiscounts) obj2).getUuid(), uuid)) {
                obj = obj2;
                break;
            }
        }
        return (CartItemWithDiscounts) obj;
    }

    @NotNull
    public final List<CartItemWithDiscounts> getItems() {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        CartSession cartSession = this.cartSession;
        return (cartSession == null || (cart = cartSession.getCart()) == null || (cartItems = cart.getCartItems()) == null) ? CollectionsKt.emptyList() : cartItems;
    }

    public final int getQuantityBySku(@NotNull String sku) {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        Intrinsics.checkNotNullParameter(sku, ScanAndGoDeepLinks.DEEP_LINK_SKU_PARAM_KEY);
        CartSession cartSession = this.cartSession;
        int quantity = 0;
        if (cartSession != null && (cart = cartSession.getCart()) != null && (cartItems = cart.getCartItems()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : cartItems) {
                if (Intrinsics.areEqual(((CartItemWithDiscounts) obj).getSku(), sku)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                quantity += ((CartItemWithDiscounts) it.next()).getQuantity();
            }
        }
        return quantity;
    }

    public final float getSubtotal() {
        SignedCart cart;
        CartSession cartSession = this.cartSession;
        if (cartSession == null || (cart = cartSession.getCart()) == null) {
            return 0.0f;
        }
        return cart.getSubtotal();
    }

    public int hashCode() {
        CartSession cartSession = this.cartSession;
        if (cartSession == null) {
            return 0;
        }
        return cartSession.hashCode();
    }

    public final boolean isDisneyVisaDiscountApplied() {
        Boolean boolIsDisneyVisaCardDiscountApplied;
        CartSession cartSession = this.cartSession;
        if (cartSession == null || (boolIsDisneyVisaCardDiscountApplied = cartSession.isDisneyVisaCardDiscountApplied()) == null) {
            return false;
        }
        return boolIsDisneyVisaCardDiscountApplied.booleanValue();
    }

    public final boolean isEmpty() {
        return countItems() == 0;
    }

    public final boolean remove(@Nullable String uuid) {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        if (uuid == null) {
            return false;
        }
        CartItemWithDiscounts item = getItem(uuid);
        CartSession cartSession = this.cartSession;
        Boolean boolValueOf = (cartSession == null || (cart = cartSession.getCart()) == null || (cartItems = cart.getCartItems()) == null) ? null : Boolean.valueOf(TypeIntrinsics.asMutableCollection(cartItems).remove(item));
        recalculateSubtotalFromLocal();
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final void removeDiscounts() {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        CartSession cartSession = this.cartSession;
        if (cartSession != null && (cart = cartSession.getCart()) != null && (cartItems = cart.getCartItems()) != null) {
            for (CartItemWithDiscounts cartItemWithDiscounts : cartItems) {
                cartItemWithDiscounts.setDiscounts(null);
                cartItemWithDiscounts.setTotal(cartItemWithDiscounts.getCost());
            }
        }
        recalculateSubtotalFromLocal();
    }

    public final void setCartSession(@Nullable CartSession cartSession) {
        this.cartSession = cartSession;
    }

    @NotNull
    public String toString() {
        return "ShoppingBag(cartSession=" + this.cartSession + ")";
    }

    public final int totalQuantityOfItems() {
        SignedCart cart;
        List<CartItemWithDiscounts> cartItems;
        CartSession cartSession = this.cartSession;
        int quantity = 0;
        if (cartSession != null && (cart = cartSession.getCart()) != null && (cartItems = cart.getCartItems()) != null) {
            Iterator<T> it = cartItems.iterator();
            while (it.hasNext()) {
                quantity += ((CartItemWithDiscounts) it.next()).getQuantity();
            }
        }
        return quantity;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        CartSession cartSession = this.cartSession;
        if (cartSession == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            cartSession.writeToParcel(dest, flags);
        }
    }

    public ShoppingBag(@Nullable CartSession cartSession) {
        this.cartSession = cartSession;
    }

    public /* synthetic */ ShoppingBag(CartSession cartSession, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : cartSession);
    }
}
