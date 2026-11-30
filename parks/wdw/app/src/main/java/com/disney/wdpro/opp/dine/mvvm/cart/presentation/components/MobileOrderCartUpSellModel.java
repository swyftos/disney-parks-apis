package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\tHÆ\u0003JM\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartUpSellModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "upsellProductId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "upsellImageUrl", "upsellTitle", "upsellName", "upsellPrice", "upsellGif", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/UpsellGif;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/UpsellGif;)V", "getUpsellProductId", "()Ljava/lang/String;", "getUpsellImageUrl", "getUpsellTitle", "getUpsellName", "getUpsellPrice", "getUpsellGif", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/UpsellGif;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderCartUpSellModel {
    public static final int $stable = 8;

    @Nullable
    private final UpsellGif upsellGif;

    @Nullable
    private final String upsellImageUrl;

    @NotNull
    private final String upsellName;

    @NotNull
    private final String upsellPrice;

    @Nullable
    private final String upsellProductId;

    @Nullable
    private final String upsellTitle;

    public MobileOrderCartUpSellModel(@Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable UpsellGif upsellGif) {
        Intrinsics.checkNotNullParameter(str4, "upsellName");
        Intrinsics.checkNotNullParameter(str5, "upsellPrice");
        this.upsellProductId = str;
        this.upsellImageUrl = str2;
        this.upsellTitle = str3;
        this.upsellName = str4;
        this.upsellPrice = str5;
        this.upsellGif = upsellGif;
    }

    public static /* synthetic */ MobileOrderCartUpSellModel copy$default(MobileOrderCartUpSellModel mobileOrderCartUpSellModel, String str, String str2, String str3, String str4, String str5, UpsellGif upsellGif, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderCartUpSellModel.upsellProductId;
        }
        if ((i & 2) != 0) {
            str2 = mobileOrderCartUpSellModel.upsellImageUrl;
        }
        if ((i & 4) != 0) {
            str3 = mobileOrderCartUpSellModel.upsellTitle;
        }
        if ((i & 8) != 0) {
            str4 = mobileOrderCartUpSellModel.upsellName;
        }
        if ((i & 16) != 0) {
            str5 = mobileOrderCartUpSellModel.upsellPrice;
        }
        if ((i & 32) != 0) {
            upsellGif = mobileOrderCartUpSellModel.upsellGif;
        }
        String str6 = str5;
        UpsellGif upsellGif2 = upsellGif;
        return mobileOrderCartUpSellModel.copy(str, str2, str3, str4, str6, upsellGif2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUpsellProductId() {
        return this.upsellProductId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUpsellImageUrl() {
        return this.upsellImageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUpsellTitle() {
        return this.upsellTitle;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUpsellName() {
        return this.upsellName;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUpsellPrice() {
        return this.upsellPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final UpsellGif getUpsellGif() {
        return this.upsellGif;
    }

    @NotNull
    public final MobileOrderCartUpSellModel copy(@Nullable String upsellProductId, @Nullable String upsellImageUrl, @Nullable String upsellTitle, @NotNull String upsellName, @NotNull String upsellPrice, @Nullable UpsellGif upsellGif) {
        Intrinsics.checkNotNullParameter(upsellName, "upsellName");
        Intrinsics.checkNotNullParameter(upsellPrice, "upsellPrice");
        return new MobileOrderCartUpSellModel(upsellProductId, upsellImageUrl, upsellTitle, upsellName, upsellPrice, upsellGif);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderCartUpSellModel)) {
            return false;
        }
        MobileOrderCartUpSellModel mobileOrderCartUpSellModel = (MobileOrderCartUpSellModel) other;
        return Intrinsics.areEqual(this.upsellProductId, mobileOrderCartUpSellModel.upsellProductId) && Intrinsics.areEqual(this.upsellImageUrl, mobileOrderCartUpSellModel.upsellImageUrl) && Intrinsics.areEqual(this.upsellTitle, mobileOrderCartUpSellModel.upsellTitle) && Intrinsics.areEqual(this.upsellName, mobileOrderCartUpSellModel.upsellName) && Intrinsics.areEqual(this.upsellPrice, mobileOrderCartUpSellModel.upsellPrice) && Intrinsics.areEqual(this.upsellGif, mobileOrderCartUpSellModel.upsellGif);
    }

    @Nullable
    public final UpsellGif getUpsellGif() {
        return this.upsellGif;
    }

    @Nullable
    public final String getUpsellImageUrl() {
        return this.upsellImageUrl;
    }

    @NotNull
    public final String getUpsellName() {
        return this.upsellName;
    }

    @NotNull
    public final String getUpsellPrice() {
        return this.upsellPrice;
    }

    @Nullable
    public final String getUpsellProductId() {
        return this.upsellProductId;
    }

    @Nullable
    public final String getUpsellTitle() {
        return this.upsellTitle;
    }

    public int hashCode() {
        String str = this.upsellProductId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.upsellImageUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.upsellTitle;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.upsellName.hashCode()) * 31) + this.upsellPrice.hashCode()) * 31;
        UpsellGif upsellGif = this.upsellGif;
        return iHashCode3 + (upsellGif != null ? upsellGif.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MobileOrderCartUpSellModel(upsellProductId=" + this.upsellProductId + ", upsellImageUrl=" + this.upsellImageUrl + ", upsellTitle=" + this.upsellTitle + ", upsellName=" + this.upsellName + ", upsellPrice=" + this.upsellPrice + ", upsellGif=" + this.upsellGif + ")";
    }

    public /* synthetic */ MobileOrderCartUpSellModel(String str, String str2, String str3, String str4, String str5, UpsellGif upsellGif, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? null : str3, str4, str5, (i & 32) != 0 ? null : upsellGif);
    }
}
