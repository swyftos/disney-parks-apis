package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001'B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\u001bHÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u001bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;", "Landroid/os/Parcelable;", "productId", "", "productContentId", "productType", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "pricePer", "", "facilityId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;FLjava/lang/String;)V", "getProductId", "()Ljava/lang/String;", "getProductContentId", "getProductType", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "getPricePer", "()F", "getFacilityId", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "ProductType", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOrderProductDomainModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PlanningOrderProductDomainModel> CREATOR = new Creator();

    @NotNull
    private final String facilityId;
    private final float pricePer;

    @NotNull
    private final String productContentId;

    @NotNull
    private final String productId;

    @NotNull
    private final ProductType productType;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlanningOrderProductDomainModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanningOrderProductDomainModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new PlanningOrderProductDomainModel(parcel.readString(), parcel.readString(), ProductType.valueOf(parcel.readString()), parcel.readFloat(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanningOrderProductDomainModel[] newArray(int i) {
            return new PlanningOrderProductDomainModel[i];
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel$ProductType;", "", "<init>", "(Ljava/lang/String;I)V", "ULTIMATE", EADetailsManagerImpl.INDIVIDUAL_POLICY_TYPE, "MULTI_PASS", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum ProductType {
        ULTIMATE,
        INDIVIDUAL,
        MULTI_PASS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<ProductType> getEntries() {
            return $ENTRIES;
        }
    }

    public PlanningOrderProductDomainModel(@NotNull String str, @NotNull String str2, @NotNull ProductType productType, float f, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "productId");
        Intrinsics.checkNotNullParameter(str2, "productContentId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(str3, "facilityId");
        this.productId = str;
        this.productContentId = str2;
        this.productType = productType;
        this.pricePer = f;
        this.facilityId = str3;
    }

    public static /* synthetic */ PlanningOrderProductDomainModel copy$default(PlanningOrderProductDomainModel planningOrderProductDomainModel, String str, String str2, ProductType productType, float f, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningOrderProductDomainModel.productId;
        }
        if ((i & 2) != 0) {
            str2 = planningOrderProductDomainModel.productContentId;
        }
        if ((i & 4) != 0) {
            productType = planningOrderProductDomainModel.productType;
        }
        if ((i & 8) != 0) {
            f = planningOrderProductDomainModel.pricePer;
        }
        if ((i & 16) != 0) {
            str3 = planningOrderProductDomainModel.facilityId;
        }
        String str4 = str3;
        ProductType productType2 = productType;
        return planningOrderProductDomainModel.copy(str, str2, productType2, f, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final ProductType getProductType() {
        return this.productType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getPricePer() {
        return this.pricePer;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final PlanningOrderProductDomainModel copy(@NotNull String productId, @NotNull String productContentId, @NotNull ProductType productType, float pricePer, @NotNull String facilityId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productContentId, "productContentId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return new PlanningOrderProductDomainModel(productId, productContentId, productType, pricePer, facilityId);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOrderProductDomainModel)) {
            return false;
        }
        PlanningOrderProductDomainModel planningOrderProductDomainModel = (PlanningOrderProductDomainModel) other;
        return Intrinsics.areEqual(this.productId, planningOrderProductDomainModel.productId) && Intrinsics.areEqual(this.productContentId, planningOrderProductDomainModel.productContentId) && this.productType == planningOrderProductDomainModel.productType && Float.compare(this.pricePer, planningOrderProductDomainModel.pricePer) == 0 && Intrinsics.areEqual(this.facilityId, planningOrderProductDomainModel.facilityId);
    }

    @NotNull
    public final String getFacilityId() {
        return this.facilityId;
    }

    public final float getPricePer() {
        return this.pricePer;
    }

    @NotNull
    public final String getProductContentId() {
        return this.productContentId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final ProductType getProductType() {
        return this.productType;
    }

    public int hashCode() {
        return (((((((this.productId.hashCode() * 31) + this.productContentId.hashCode()) * 31) + this.productType.hashCode()) * 31) + Float.hashCode(this.pricePer)) * 31) + this.facilityId.hashCode();
    }

    @NotNull
    public String toString() {
        return "PlanningOrderProductDomainModel(productId=" + this.productId + ", productContentId=" + this.productContentId + ", productType=" + this.productType + ", pricePer=" + this.pricePer + ", facilityId=" + this.facilityId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.productId);
        dest.writeString(this.productContentId);
        dest.writeString(this.productType.name());
        dest.writeFloat(this.pricePer);
        dest.writeString(this.facilityId);
    }
}
