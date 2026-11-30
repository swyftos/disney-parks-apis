package com.disney.wdpro.opp.dine.ui.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.opp.dine.ui.adapter.OPPAdapterConstants;

/* JADX INFO: loaded from: dlr-dex\classes15.dex */
public class ProductCustomizationsHeaderRecyclerModel implements com.disney.wdpro.commons.adapter.g, Parcelable {
    public static final Parcelable.Creator<ProductCustomizationsHeaderRecyclerModel> CREATOR = new Parcelable.Creator<ProductCustomizationsHeaderRecyclerModel>() { // from class: com.disney.wdpro.opp.dine.ui.model.ProductCustomizationsHeaderRecyclerModel.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductCustomizationsHeaderRecyclerModel createFromParcel(Parcel parcel) {
            return new ProductCustomizationsHeaderRecyclerModel(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProductCustomizationsHeaderRecyclerModel[] newArray(int i) {
            return new ProductCustomizationsHeaderRecyclerModel[i];
        }
    };
    private boolean expanded;
    private String header;
    private final String parentId;

    public ProductCustomizationsHeaderRecyclerModel(String str, boolean z, String str2) {
        this.parentId = str;
        this.expanded = z;
        this.header = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getHeader() {
        return this.header;
    }

    public String getParentId() {
        return this.parentId;
    }

    public int getViewType() {
        return OPPAdapterConstants.PRODUCT_CUSTOMIZATIONS_HEADER_VIEW_TYPE;
    }

    public boolean isExpanded() {
        return this.expanded;
    }

    public void setExpanded(boolean z) {
        this.expanded = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.expanded ? (byte) 1 : (byte) 0);
        parcel.writeString(this.parentId);
    }

    protected ProductCustomizationsHeaderRecyclerModel(Parcel parcel) {
        this.expanded = parcel.readByte() != 0;
        this.parentId = parcel.readString();
    }
}
