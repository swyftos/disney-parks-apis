package com.disney.wdpro.opp.dine.mvvm.product.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.commons.adapter.g;
import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.mvvm.product.adapter.ProductDinePlanBannerDA;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0011\u0010\tJ\u0010\u0010\u0012\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0012\u0010\tJ$\u0010\u0013\u001a\u00020\u00002\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\tJ\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b\u001f\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b \u0010\t¨\u0006!"}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDinePlanBannerRecyclerModel;", "Lcom/disney/wdpro/commons/adapter/g;", "Landroid/os/Parcelable;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "iconRes", "messageRes", "<init>", "(II)V", "getViewType", "()I", "describeContents", "Landroid/os/Parcel;", "dest", "flags", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "writeToParcel", "(Landroid/os/Parcel;I)V", "component1", "component2", "copy", "(II)Lcom/disney/wdpro/opp/dine/mvvm/product/model/ProductDinePlanBannerRecyclerModel;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "toString", "()Ljava/lang/String;", "hashCode", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "equals", "(Ljava/lang/Object;)Z", "I", "getIconRes", "getMessageRes", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ProductDinePlanBannerRecyclerModel implements g, Parcelable {
    private final int iconRes;
    private final int messageRes;

    @NotNull
    public static final Parcelable.Creator<ProductDinePlanBannerRecyclerModel> CREATOR = new Creator();
    public static final int $stable = 8;

    @Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ProductDinePlanBannerRecyclerModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductDinePlanBannerRecyclerModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ProductDinePlanBannerRecyclerModel(parcel.readInt(), parcel.readInt());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ProductDinePlanBannerRecyclerModel[] newArray(int i) {
            return new ProductDinePlanBannerRecyclerModel[i];
        }
    }

    public ProductDinePlanBannerRecyclerModel(int i, int i2) {
        this.iconRes = i;
        this.messageRes = i2;
    }

    public static /* synthetic */ ProductDinePlanBannerRecyclerModel copy$default(ProductDinePlanBannerRecyclerModel productDinePlanBannerRecyclerModel, int i, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = productDinePlanBannerRecyclerModel.iconRes;
        }
        if ((i3 & 2) != 0) {
            i2 = productDinePlanBannerRecyclerModel.messageRes;
        }
        return productDinePlanBannerRecyclerModel.copy(i, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIconRes() {
        return this.iconRes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMessageRes() {
        return this.messageRes;
    }

    @NotNull
    public final ProductDinePlanBannerRecyclerModel copy(int iconRes, int messageRes) {
        return new ProductDinePlanBannerRecyclerModel(iconRes, messageRes);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDinePlanBannerRecyclerModel)) {
            return false;
        }
        ProductDinePlanBannerRecyclerModel productDinePlanBannerRecyclerModel = (ProductDinePlanBannerRecyclerModel) other;
        return this.iconRes == productDinePlanBannerRecyclerModel.iconRes && this.messageRes == productDinePlanBannerRecyclerModel.messageRes;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final int getMessageRes() {
        return this.messageRes;
    }

    public int getViewType() {
        return ProductDinePlanBannerDA.VIEW_TYPE;
    }

    public int hashCode() {
        return (Integer.hashCode(this.iconRes) * 31) + Integer.hashCode(this.messageRes);
    }

    @NotNull
    public String toString() {
        return "ProductDinePlanBannerRecyclerModel(iconRes=" + this.iconRes + ", messageRes=" + this.messageRes + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.iconRes);
        dest.writeInt(this.messageRes);
    }
}
