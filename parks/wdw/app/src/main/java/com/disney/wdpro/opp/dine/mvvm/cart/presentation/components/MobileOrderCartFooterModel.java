package com.disney.wdpro.opp.dine.mvvm.cart.presentation.components;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0017\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0018\u00010\u0006HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\nHÆ\u0003JS\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR%\u0010\u0005\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "subTotalPrice", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "warningText", "additionalInfo", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lkotlin/Pair;", "priceContentDescription", "copy", "Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterCopy;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterCopy;)V", "getSubTotalPrice", "()Ljava/lang/String;", "getWarningText", "getAdditionalInfo", "()Ljava/util/List;", "getPriceContentDescription", "getCopy", "()Lcom/disney/wdpro/opp/dine/mvvm/cart/presentation/components/MobileOrderCartFooterCopy;", "component1", "component2", "component3", "component4", "component5", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderCartFooterModel {
    public static final int $stable = 8;

    @Nullable
    private final List<Pair<String, String>> additionalInfo;

    @NotNull
    private final MobileOrderCartFooterCopy copy;

    @NotNull
    private final String priceContentDescription;

    @Nullable
    private final String subTotalPrice;

    @Nullable
    private final String warningText;

    public MobileOrderCartFooterModel(@Nullable String str, @Nullable String str2, @Nullable List<Pair<String, String>> list, @NotNull String str3, @NotNull MobileOrderCartFooterCopy mobileOrderCartFooterCopy) {
        Intrinsics.checkNotNullParameter(str3, "priceContentDescription");
        Intrinsics.checkNotNullParameter(mobileOrderCartFooterCopy, "copy");
        this.subTotalPrice = str;
        this.warningText = str2;
        this.additionalInfo = list;
        this.priceContentDescription = str3;
        this.copy = mobileOrderCartFooterCopy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderCartFooterModel copy$default(MobileOrderCartFooterModel mobileOrderCartFooterModel, String str, String str2, List list, String str3, MobileOrderCartFooterCopy mobileOrderCartFooterCopy, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderCartFooterModel.subTotalPrice;
        }
        if ((i & 2) != 0) {
            str2 = mobileOrderCartFooterModel.warningText;
        }
        if ((i & 4) != 0) {
            list = mobileOrderCartFooterModel.additionalInfo;
        }
        if ((i & 8) != 0) {
            str3 = mobileOrderCartFooterModel.priceContentDescription;
        }
        if ((i & 16) != 0) {
            mobileOrderCartFooterCopy = mobileOrderCartFooterModel.copy;
        }
        MobileOrderCartFooterCopy mobileOrderCartFooterCopy2 = mobileOrderCartFooterCopy;
        List list2 = list;
        return mobileOrderCartFooterModel.copy(str, str2, list2, str3, mobileOrderCartFooterCopy2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubTotalPrice() {
        return this.subTotalPrice;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWarningText() {
        return this.warningText;
    }

    @Nullable
    public final List<Pair<String, String>> component3() {
        return this.additionalInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPriceContentDescription() {
        return this.priceContentDescription;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final MobileOrderCartFooterCopy getCopy() {
        return this.copy;
    }

    @NotNull
    public final MobileOrderCartFooterModel copy(@Nullable String subTotalPrice, @Nullable String warningText, @Nullable List<Pair<String, String>> additionalInfo, @NotNull String priceContentDescription, @NotNull MobileOrderCartFooterCopy copy) {
        Intrinsics.checkNotNullParameter(priceContentDescription, "priceContentDescription");
        Intrinsics.checkNotNullParameter(copy, "copy");
        return new MobileOrderCartFooterModel(subTotalPrice, warningText, additionalInfo, priceContentDescription, copy);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderCartFooterModel)) {
            return false;
        }
        MobileOrderCartFooterModel mobileOrderCartFooterModel = (MobileOrderCartFooterModel) other;
        return Intrinsics.areEqual(this.subTotalPrice, mobileOrderCartFooterModel.subTotalPrice) && Intrinsics.areEqual(this.warningText, mobileOrderCartFooterModel.warningText) && Intrinsics.areEqual(this.additionalInfo, mobileOrderCartFooterModel.additionalInfo) && Intrinsics.areEqual(this.priceContentDescription, mobileOrderCartFooterModel.priceContentDescription) && Intrinsics.areEqual(this.copy, mobileOrderCartFooterModel.copy);
    }

    @Nullable
    public final List<Pair<String, String>> getAdditionalInfo() {
        return this.additionalInfo;
    }

    @NotNull
    public final MobileOrderCartFooterCopy getCopy() {
        return this.copy;
    }

    @NotNull
    public final String getPriceContentDescription() {
        return this.priceContentDescription;
    }

    @Nullable
    public final String getSubTotalPrice() {
        return this.subTotalPrice;
    }

    @Nullable
    public final String getWarningText() {
        return this.warningText;
    }

    public int hashCode() {
        String str = this.subTotalPrice;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.warningText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Pair<String, String>> list = this.additionalInfo;
        return ((((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.priceContentDescription.hashCode()) * 31) + this.copy.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileOrderCartFooterModel(subTotalPrice=" + this.subTotalPrice + ", warningText=" + this.warningText + ", additionalInfo=" + this.additionalInfo + ", priceContentDescription=" + this.priceContentDescription + ", copy=" + this.copy + ")";
    }

    public /* synthetic */ MobileOrderCartFooterModel(String str, String str2, List list, String str3, MobileOrderCartFooterCopy mobileOrderCartFooterCopy, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? FetchHomeLocationsUseCaseImpl.EMPTY_STRING : str3, mobileOrderCartFooterCopy);
    }
}
