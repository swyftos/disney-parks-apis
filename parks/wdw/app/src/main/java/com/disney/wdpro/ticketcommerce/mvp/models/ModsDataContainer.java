package com.disney.wdpro.ticketcommerce.mvp.models;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ticketsandpasses.service.model.lexvas.sales.products.ThemeParkInformation;
import com.disney.wdpro.ticketsandpasses.service.model.script.modifications.GroupingResponse;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes28.dex */
public class ModsDataContainer implements Parcelable {
    public static final Parcelable.Creator<ModsDataContainer> CREATOR = new Parcelable.Creator<ModsDataContainer>() { // from class: com.disney.wdpro.ticketcommerce.mvp.models.ModsDataContainer.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ModsDataContainer createFromParcel(Parcel parcel) {
            return new ModsDataContainer(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ModsDataContainer[] newArray(int i) {
            return new ModsDataContainer[i];
        }
    };
    private GroupingResponse.Configuration configuration;
    private EligibleProduct currentProduct;
    private String defaultEntitlementId;
    private boolean isIotaFlowAfterParkSelection;
    private boolean isPeachEnabled;
    private EligibleProduct modifiedIotaProduct;
    private GroupingResponse.ModsCMSContent modsCMSContent;
    private EligibleProduct originalProduct;
    private List<ThemeParkInformation> parksList;
    private List<AgeGroupCount> partyMixList;
    private boolean shouldRefreshHub;

    public ModsDataContainer(String str, EligibleProduct eligibleProduct, EligibleProduct eligibleProduct2, List<AgeGroupCount> list, List<ThemeParkInformation> list2, GroupingResponse.ModsCMSContent modsCMSContent, GroupingResponse.Configuration configuration) {
        this.defaultEntitlementId = str;
        this.currentProduct = eligibleProduct;
        this.originalProduct = eligibleProduct2;
        this.partyMixList = list;
        this.modsCMSContent = modsCMSContent;
        this.configuration = configuration;
        this.parksList = list2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public GroupingResponse.Configuration getConfiguration() {
        return this.configuration;
    }

    public EligibleProduct getCurrentProduct() {
        return this.currentProduct;
    }

    public String getDefaultEntitlementId() {
        return this.defaultEntitlementId;
    }

    public EligibleProduct getModifiedIotaProduct() {
        return this.modifiedIotaProduct;
    }

    @Deprecated
    public GroupingResponse.ModsCMSContent getModsCMSContent() {
        return this.modsCMSContent;
    }

    public EligibleProduct getOriginalProduct() {
        return this.originalProduct;
    }

    public List<ThemeParkInformation> getParksList() {
        return this.parksList;
    }

    public List<AgeGroupCount> getPartyMixList() {
        return this.partyMixList;
    }

    public boolean getShouldRefreshHub() {
        return this.shouldRefreshHub;
    }

    public boolean isIotaFlowAfterParkSelection() {
        return this.isIotaFlowAfterParkSelection;
    }

    public boolean isPeachEnabled() {
        return this.isPeachEnabled;
    }

    public void setConfiguration(GroupingResponse.Configuration configuration) {
        this.configuration = configuration;
    }

    public void setCurrentProduct(EligibleProduct eligibleProduct) {
        this.currentProduct = eligibleProduct;
    }

    public void setIotaFlowAfterParkSelection(boolean z) {
        this.isIotaFlowAfterParkSelection = z;
    }

    public void setIsPeachEnabled(boolean z) {
        this.isPeachEnabled = z;
    }

    public void setModifiedIotaProduct(EligibleProduct eligibleProduct) {
        this.modifiedIotaProduct = eligibleProduct;
    }

    public void setShouldRefreshHub(boolean z) {
        this.shouldRefreshHub = z;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.defaultEntitlementId);
        parcel.writeParcelable(this.currentProduct, i);
        parcel.writeParcelable(this.originalProduct, i);
        parcel.writeList(this.partyMixList);
        parcel.writeList(this.parksList);
        parcel.writeSerializable(this.modsCMSContent);
        parcel.writeSerializable(this.configuration);
    }

    protected ModsDataContainer(Parcel parcel) {
        this.defaultEntitlementId = parcel.readString();
        this.currentProduct = (EligibleProduct) parcel.readParcelable(EligibleProduct.class.getClassLoader());
        this.originalProduct = (EligibleProduct) parcel.readParcelable(EligibleProduct.class.getClassLoader());
        ArrayList arrayList = new ArrayList();
        this.partyMixList = arrayList;
        parcel.readList(arrayList, AgeGroupCount.class.getClassLoader());
        ArrayList arrayList2 = new ArrayList();
        this.parksList = arrayList2;
        parcel.readList(arrayList2, ProductInformation.class.getClassLoader());
        this.modsCMSContent = parcel.readSerializable();
        this.configuration = parcel.readSerializable();
    }
}
