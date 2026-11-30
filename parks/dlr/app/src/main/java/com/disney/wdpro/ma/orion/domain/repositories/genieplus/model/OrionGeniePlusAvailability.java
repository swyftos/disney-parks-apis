package com.disney.wdpro.ma.orion.domain.repositories.genieplus.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001:\u0002*+B;\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\nHÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003JG\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001fHÖ\u0001J\t\u0010$\u001a\u00020\fHÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability;", "Landroid/os/Parcelable;", "dateTime", "Ljava/time/LocalDateTime;", "dynamicData", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability$GenieProductDynamicData;", "products", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailabilityProduct;", "isMultiProducts", "", "unavailableReason", "", "<init>", "(Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability$GenieProductDynamicData;Ljava/util/List;ZLjava/lang/String;)V", "getDateTime", "()Ljava/time/LocalDateTime;", "getDynamicData", "()Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability$GenieProductDynamicData;", "getProducts", "()Ljava/util/List;", "()Z", "getUnavailableReason", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "GenieProductDynamicData", "GenieProductSalesStartDateTimeValue", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGeniePlusAvailability implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionGeniePlusAvailability> CREATOR = new Creator();

    @Nullable
    private final LocalDateTime dateTime;

    @Nullable
    private final GenieProductDynamicData dynamicData;
    private final boolean isMultiProducts;

    @NotNull
    private final List<OrionGeniePlusAvailabilityProduct> products;

    @Nullable
    private final String unavailableReason;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionGeniePlusAvailability> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusAvailability createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            LocalDateTime localDateTime = (LocalDateTime) parcel.readSerializable();
            GenieProductDynamicData genieProductDynamicDataCreateFromParcel = parcel.readInt() == 0 ? null : GenieProductDynamicData.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(OrionGeniePlusAvailabilityProduct.CREATOR.createFromParcel(parcel));
            }
            return new OrionGeniePlusAvailability(localDateTime, genieProductDynamicDataCreateFromParcel, arrayList, parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGeniePlusAvailability[] newArray(int i) {
            return new OrionGeniePlusAvailability[i];
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\n\u001a\u00020\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0003J\t\u0010\u0010\u001a\u00020\u000bHÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\u0016\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability$GenieProductDynamicData;", "Landroid/os/Parcelable;", "salesStartDateTime", "Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability$GenieProductSalesStartDateTimeValue;", "<init>", "(Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability$GenieProductSalesStartDateTimeValue;)V", "getSalesStartDateTime", "()Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability$GenieProductSalesStartDateTimeValue;", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GenieProductDynamicData implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<GenieProductDynamicData> CREATOR = new Creator();

        @Nullable
        private final GenieProductSalesStartDateTimeValue salesStartDateTime;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GenieProductDynamicData> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieProductDynamicData createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new GenieProductDynamicData(parcel.readInt() == 0 ? null : GenieProductSalesStartDateTimeValue.CREATOR.createFromParcel(parcel));
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieProductDynamicData[] newArray(int i) {
                return new GenieProductDynamicData[i];
            }
        }

        public GenieProductDynamicData(@Nullable GenieProductSalesStartDateTimeValue genieProductSalesStartDateTimeValue) {
            this.salesStartDateTime = genieProductSalesStartDateTimeValue;
        }

        public static /* synthetic */ GenieProductDynamicData copy$default(GenieProductDynamicData genieProductDynamicData, GenieProductSalesStartDateTimeValue genieProductSalesStartDateTimeValue, int i, Object obj) {
            if ((i & 1) != 0) {
                genieProductSalesStartDateTimeValue = genieProductDynamicData.salesStartDateTime;
            }
            return genieProductDynamicData.copy(genieProductSalesStartDateTimeValue);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final GenieProductSalesStartDateTimeValue getSalesStartDateTime() {
            return this.salesStartDateTime;
        }

        @NotNull
        public final GenieProductDynamicData copy(@Nullable GenieProductSalesStartDateTimeValue salesStartDateTime) {
            return new GenieProductDynamicData(salesStartDateTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GenieProductDynamicData) && Intrinsics.areEqual(this.salesStartDateTime, ((GenieProductDynamicData) other).salesStartDateTime);
        }

        @Nullable
        public final GenieProductSalesStartDateTimeValue getSalesStartDateTime() {
            return this.salesStartDateTime;
        }

        public int hashCode() {
            GenieProductSalesStartDateTimeValue genieProductSalesStartDateTimeValue = this.salesStartDateTime;
            if (genieProductSalesStartDateTimeValue == null) {
                return 0;
            }
            return genieProductSalesStartDateTimeValue.hashCode();
        }

        @NotNull
        public String toString() {
            return "GenieProductDynamicData(salesStartDateTime=" + this.salesStartDateTime + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            GenieProductSalesStartDateTimeValue genieProductSalesStartDateTimeValue = this.salesStartDateTime;
            if (genieProductSalesStartDateTimeValue == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                genieProductSalesStartDateTimeValue.writeToParcel(dest, flags);
            }
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/genieplus/model/OrionGeniePlusAvailability$GenieProductSalesStartDateTimeValue;", "Landroid/os/Parcelable;", EADetailsManagerImpl.TYPE, "", "startDateTime", "Ljava/time/LocalDateTime;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDateTime;)V", "getType", "()Ljava/lang/String;", "getStartDateTime", "()Ljava/time/LocalDateTime;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class GenieProductSalesStartDateTimeValue implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<GenieProductSalesStartDateTimeValue> CREATOR = new Creator();

        @Nullable
        private final LocalDateTime startDateTime;

        @Nullable
        private final String type;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<GenieProductSalesStartDateTimeValue> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieProductSalesStartDateTimeValue createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new GenieProductSalesStartDateTimeValue(parcel.readString(), (LocalDateTime) parcel.readSerializable());
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final GenieProductSalesStartDateTimeValue[] newArray(int i) {
                return new GenieProductSalesStartDateTimeValue[i];
            }
        }

        public GenieProductSalesStartDateTimeValue(@Nullable String str, @Nullable LocalDateTime localDateTime) {
            this.type = str;
            this.startDateTime = localDateTime;
        }

        public static /* synthetic */ GenieProductSalesStartDateTimeValue copy$default(GenieProductSalesStartDateTimeValue genieProductSalesStartDateTimeValue, String str, LocalDateTime localDateTime, int i, Object obj) {
            if ((i & 1) != 0) {
                str = genieProductSalesStartDateTimeValue.type;
            }
            if ((i & 2) != 0) {
                localDateTime = genieProductSalesStartDateTimeValue.startDateTime;
            }
            return genieProductSalesStartDateTimeValue.copy(str, localDateTime);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getType() {
            return this.type;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @NotNull
        public final GenieProductSalesStartDateTimeValue copy(@Nullable String type, @Nullable LocalDateTime startDateTime) {
            return new GenieProductSalesStartDateTimeValue(type, startDateTime);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof GenieProductSalesStartDateTimeValue)) {
                return false;
            }
            GenieProductSalesStartDateTimeValue genieProductSalesStartDateTimeValue = (GenieProductSalesStartDateTimeValue) other;
            return Intrinsics.areEqual(this.type, genieProductSalesStartDateTimeValue.type) && Intrinsics.areEqual(this.startDateTime, genieProductSalesStartDateTimeValue.startDateTime);
        }

        @Nullable
        public final LocalDateTime getStartDateTime() {
            return this.startDateTime;
        }

        @Nullable
        public final String getType() {
            return this.type;
        }

        public int hashCode() {
            String str = this.type;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            LocalDateTime localDateTime = this.startDateTime;
            return iHashCode + (localDateTime != null ? localDateTime.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "GenieProductSalesStartDateTimeValue(type=" + this.type + ", startDateTime=" + this.startDateTime + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.type);
            dest.writeSerializable(this.startDateTime);
        }
    }

    public OrionGeniePlusAvailability(@Nullable LocalDateTime localDateTime, @Nullable GenieProductDynamicData genieProductDynamicData, @NotNull List<OrionGeniePlusAvailabilityProduct> list, boolean z, @Nullable String str) {
        Intrinsics.checkNotNullParameter(list, "products");
        this.dateTime = localDateTime;
        this.dynamicData = genieProductDynamicData;
        this.products = list;
        this.isMultiProducts = z;
        this.unavailableReason = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGeniePlusAvailability copy$default(OrionGeniePlusAvailability orionGeniePlusAvailability, LocalDateTime localDateTime, GenieProductDynamicData genieProductDynamicData, List list, boolean z, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = orionGeniePlusAvailability.dateTime;
        }
        if ((i & 2) != 0) {
            genieProductDynamicData = orionGeniePlusAvailability.dynamicData;
        }
        if ((i & 4) != 0) {
            list = orionGeniePlusAvailability.products;
        }
        if ((i & 8) != 0) {
            z = orionGeniePlusAvailability.isMultiProducts;
        }
        if ((i & 16) != 0) {
            str = orionGeniePlusAvailability.unavailableReason;
        }
        String str2 = str;
        List list2 = list;
        return orionGeniePlusAvailability.copy(localDateTime, genieProductDynamicData, list2, z, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GenieProductDynamicData getDynamicData() {
        return this.dynamicData;
    }

    @NotNull
    public final List<OrionGeniePlusAvailabilityProduct> component3() {
        return this.products;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsMultiProducts() {
        return this.isMultiProducts;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getUnavailableReason() {
        return this.unavailableReason;
    }

    @NotNull
    public final OrionGeniePlusAvailability copy(@Nullable LocalDateTime dateTime, @Nullable GenieProductDynamicData dynamicData, @NotNull List<OrionGeniePlusAvailabilityProduct> products, boolean isMultiProducts, @Nullable String unavailableReason) {
        Intrinsics.checkNotNullParameter(products, "products");
        return new OrionGeniePlusAvailability(dateTime, dynamicData, products, isMultiProducts, unavailableReason);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGeniePlusAvailability)) {
            return false;
        }
        OrionGeniePlusAvailability orionGeniePlusAvailability = (OrionGeniePlusAvailability) other;
        return Intrinsics.areEqual(this.dateTime, orionGeniePlusAvailability.dateTime) && Intrinsics.areEqual(this.dynamicData, orionGeniePlusAvailability.dynamicData) && Intrinsics.areEqual(this.products, orionGeniePlusAvailability.products) && this.isMultiProducts == orionGeniePlusAvailability.isMultiProducts && Intrinsics.areEqual(this.unavailableReason, orionGeniePlusAvailability.unavailableReason);
    }

    @Nullable
    public final LocalDateTime getDateTime() {
        return this.dateTime;
    }

    @Nullable
    public final GenieProductDynamicData getDynamicData() {
        return this.dynamicData;
    }

    @NotNull
    public final List<OrionGeniePlusAvailabilityProduct> getProducts() {
        return this.products;
    }

    @Nullable
    public final String getUnavailableReason() {
        return this.unavailableReason;
    }

    public int hashCode() {
        LocalDateTime localDateTime = this.dateTime;
        int iHashCode = (localDateTime == null ? 0 : localDateTime.hashCode()) * 31;
        GenieProductDynamicData genieProductDynamicData = this.dynamicData;
        int iHashCode2 = (((((iHashCode + (genieProductDynamicData == null ? 0 : genieProductDynamicData.hashCode())) * 31) + this.products.hashCode()) * 31) + Boolean.hashCode(this.isMultiProducts)) * 31;
        String str = this.unavailableReason;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final boolean isMultiProducts() {
        return this.isMultiProducts;
    }

    @NotNull
    public String toString() {
        return "OrionGeniePlusAvailability(dateTime=" + this.dateTime + ", dynamicData=" + this.dynamicData + ", products=" + this.products + ", isMultiProducts=" + this.isMultiProducts + ", unavailableReason=" + this.unavailableReason + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.dateTime);
        GenieProductDynamicData genieProductDynamicData = this.dynamicData;
        if (genieProductDynamicData == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            genieProductDynamicData.writeToParcel(dest, flags);
        }
        List<OrionGeniePlusAvailabilityProduct> list = this.products;
        dest.writeInt(list.size());
        Iterator<OrionGeniePlusAvailabilityProduct> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.isMultiProducts ? 1 : 0);
        dest.writeString(this.unavailableReason);
    }
}
