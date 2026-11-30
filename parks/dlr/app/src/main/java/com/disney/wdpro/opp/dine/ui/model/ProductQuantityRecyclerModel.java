package com.disney.wdpro.opp.dine.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class ProductQuantityRecyclerModel implements com.disney.wdpro.commons.adapter.g, Parcelable {
    public static final Parcelable.Creator<ProductQuantityRecyclerModel> CREATOR = new Parcelable.Creator<ProductQuantityRecyclerModel>() { // from class: com.disney.wdpro.opp.dine.ui.model.ProductQuantityRecyclerModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductQuantityRecyclerModel createFromParcel(Parcel parcel) {
            return new ProductQuantityRecyclerModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductQuantityRecyclerModel[] newArray(int i) {
            return new ProductQuantityRecyclerModel[i];
        }
    };
    private int quantity;
    private String stepperHeader;

    public ProductQuantityRecyclerModel(int i, String str) {
        this.quantity = i;
        this.stepperHeader = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public String getStepperHeader() {
        return this.stepperHeader;
    }

    public int getViewType() {
        return OPPAdapterConstants.PRODUCT_QUANTITY_VIEW_TYPE;
    }

    public void setQuantity(int i) {
        this.quantity = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.quantity);
    }

    protected ProductQuantityRecyclerModel(Parcel parcel) {
        this.quantity = parcel.readInt();
    }
}
