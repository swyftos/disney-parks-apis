package com.disney.wdpro.sag;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.checkout.model.CartSession;
import com.disney.wdpro.sag.data.model.ShoppingBag;
import com.disney.wdpro.sag.data.service.ScanAndGoApiPathConstants;
import com.disney.wdpro.sag.data.service.metadata.util.ServicesConstants;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import com.disney.wdpro.service.model.Profile;
import java.util.Locale;
import java.util.UUID;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Singleton
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 :2\u00020\u0001:\u0001:B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0006\u0010*\u001a\u00020\u0016J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u0010\u0010/\u001a\u00020,2\b\u0010\r\u001a\u0004\u0018\u00010\fJ\u0006\u00100\u001a\u00020,J\u0006\u00101\u001a\u00020,J\u000e\u00102\u001a\u00020,2\u0006\u00103\u001a\u000204J\u000e\u00105\u001a\u00020,2\u0006\u00106\u001a\u000204J\u0018\u00107\u001a\u00020,2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00108\u001a\u00020!H\u0016J\b\u00109\u001a\u00020!H\u0016R\u001e\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\"\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\f@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0007\u001a\u0004\u0018\u00010\u0016@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u0004\u0018\u00010!X\u0086\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001a\u0010'\u001a\u00020\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001f¨\u0006;"}, d2 = {"Lcom/disney/wdpro/sag/ScanAndGoSession;", "Landroid/os/Parcelable;", "<init>", "()V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", ServicesConstants.VALUE, "Lcom/disney/wdpro/sag/data/model/ShoppingBag;", "shoppingBag", "getShoppingBag", "()Lcom/disney/wdpro/sag/data/model/ShoppingBag;", "Lcom/disney/wdpro/facility/model/Facility;", ScanAndGoApiPathConstants.PATH_FACILITY, "getFacility", "()Lcom/disney/wdpro/facility/model/Facility;", "profile", "Lcom/disney/wdpro/service/model/Profile;", "getProfile", "()Lcom/disney/wdpro/service/model/Profile;", "setProfile", "(Lcom/disney/wdpro/service/model/Profile;)V", "", "orderId", "getOrderId", "()Ljava/lang/String;", "enableDiscountsInCart", "", "getEnableDiscountsInCart", "()Z", "setEnableDiscountsInCart", "(Z)V", "continuousScannerAutoDismissInSeconds", "", "getContinuousScannerAutoDismissInSeconds", "()Ljava/lang/Integer;", "setContinuousScannerAutoDismissInSeconds", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "navigateDirectToScannerFromStoreList", "getNavigateDirectToScannerFromStoreList", "setNavigateDirectToScannerFromStoreList", "generateOrderId", "setCartSession", "", "cartSession", "Lcom/disney/wdpro/sag/checkout/model/CartSession;", "start", "finish", "clearBag", "restoreFromBundle", "bundle", "Landroid/os/Bundle;", "saveInstanceState", "outState", "writeToParcel", "flags", "describeContents", "CREATOR", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final class ScanAndGoSession implements Parcelable {

    @NotNull
    private static final String EXTRA_SCAN_AND_GO_SESSION = "scan_and_go_session";

    @Nullable
    private Integer continuousScannerAutoDismissInSeconds;
    private boolean enableDiscountsInCart;

    @Nullable
    private Facility facility;
    private boolean navigateDirectToScannerFromStoreList;

    @Nullable
    private String orderId;

    @Nullable
    private Profile profile;

    @NotNull
    private ShoppingBag shoppingBag;

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.wdpro.sag.ScanAndGoSession$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\tH\u0016J\u001d\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/sag/ScanAndGoSession$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/disney/wdpro/sag/ScanAndGoSession;", "<init>", "()V", "EXTRA_SCAN_AND_GO_SESSION", "", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/disney/wdpro/sag/ScanAndGoSession;", "scan-and-go-lib_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<ScanAndGoSession> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ScanAndGoSession createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ScanAndGoSession(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public ScanAndGoSession[] newArray(int size) {
            return new ScanAndGoSession[size];
        }
    }

    @Inject
    public ScanAndGoSession() {
        CartSession cartSession = null;
        this.shoppingBag = new ShoppingBag(cartSession, 1, cartSession);
    }

    public final void clearBag() {
        this.shoppingBag.clear();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void finish() {
        clearBag();
        this.orderId = null;
        this.facility = null;
        this.profile = null;
        this.enableDiscountsInCart = false;
        this.continuousScannerAutoDismissInSeconds = null;
        this.navigateDirectToScannerFromStoreList = false;
    }

    @NotNull
    public final String generateOrderId() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        String strReplace$default = StringsKt.replace$default(upperCase, ScanAndGoConstantsKt.DASH_SEPARATOR, "", false, 4, (Object) null);
        this.orderId = strReplace$default;
        return strReplace$default;
    }

    @Nullable
    public final Integer getContinuousScannerAutoDismissInSeconds() {
        return this.continuousScannerAutoDismissInSeconds;
    }

    public final boolean getEnableDiscountsInCart() {
        return this.enableDiscountsInCart;
    }

    @Nullable
    public final Facility getFacility() {
        return this.facility;
    }

    public final boolean getNavigateDirectToScannerFromStoreList() {
        return this.navigateDirectToScannerFromStoreList;
    }

    @Nullable
    public final String getOrderId() {
        return this.orderId;
    }

    @Nullable
    public final Profile getProfile() {
        return this.profile;
    }

    @NotNull
    public final ShoppingBag getShoppingBag() {
        return this.shoppingBag;
    }

    public final void restoreFromBundle(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Parcelable parcelable = bundle.getParcelable(EXTRA_SCAN_AND_GO_SESSION);
        Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type com.disney.wdpro.sag.ScanAndGoSession");
        ScanAndGoSession scanAndGoSession = (ScanAndGoSession) parcelable;
        this.shoppingBag = scanAndGoSession.shoppingBag;
        this.facility = scanAndGoSession.facility;
        this.profile = scanAndGoSession.profile;
        this.orderId = scanAndGoSession.orderId;
        this.enableDiscountsInCart = scanAndGoSession.enableDiscountsInCart;
        this.continuousScannerAutoDismissInSeconds = scanAndGoSession.continuousScannerAutoDismissInSeconds;
        this.navigateDirectToScannerFromStoreList = scanAndGoSession.navigateDirectToScannerFromStoreList;
    }

    public final void saveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putParcelable(EXTRA_SCAN_AND_GO_SESSION, this);
    }

    public final void setCartSession(@NotNull CartSession cartSession) {
        Intrinsics.checkNotNullParameter(cartSession, "cartSession");
        this.shoppingBag.setCartSession(cartSession);
    }

    public final void setContinuousScannerAutoDismissInSeconds(@Nullable Integer num) {
        this.continuousScannerAutoDismissInSeconds = num;
    }

    public final void setEnableDiscountsInCart(boolean z) {
        this.enableDiscountsInCart = z;
    }

    public final void setNavigateDirectToScannerFromStoreList(boolean z) {
        this.navigateDirectToScannerFromStoreList = z;
    }

    public final void setProfile(@Nullable Profile profile) {
        this.profile = profile;
    }

    public final void start(@Nullable Facility facility) {
        this.facility = facility;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeParcelable(this.shoppingBag, 0);
        parcel.writeSerializable(this.facility);
        parcel.writeSerializable(this.profile);
        parcel.writeString(this.orderId);
        parcel.writeInt(this.enableDiscountsInCart ? 1 : 0);
        Integer num = this.continuousScannerAutoDismissInSeconds;
        parcel.writeInt(num != null ? num.intValue() : 5);
        parcel.writeInt(this.navigateDirectToScannerFromStoreList ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScanAndGoSession(@NotNull Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        Parcelable parcelable = parcel.readParcelable(ShoppingBag.class.getClassLoader());
        Intrinsics.checkNotNull(parcelable, "null cannot be cast to non-null type com.disney.wdpro.sag.data.model.ShoppingBag");
        this.shoppingBag = (ShoppingBag) parcelable;
        this.facility = parcel.readSerializable();
        this.profile = parcel.readSerializable();
        this.orderId = parcel.readString();
        this.enableDiscountsInCart = parcel.readInt() == 1;
        this.continuousScannerAutoDismissInSeconds = Integer.valueOf(parcel.readInt());
        this.navigateDirectToScannerFromStoreList = parcel.readInt() == 1;
    }
}
