package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.tipboard.model.OrionParkUiModel;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u000eB#\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u0082\u0001\u0001\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementType;", "Landroid/os/Parcelable;", "titleText", "", "titleAccessibility", "halfStackBundleData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;)V", "getTitleText", "()Ljava/lang/String;", "getTitleAccessibility", "getHalfStackBundleData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "Bundle", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementType$Bundle;", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public abstract class PamPurchasedEntitlementType implements Parcelable {
    public static final int $stable = 8;

    @Nullable
    private final LightningLaneBundleData halfStackBundleData;

    @NotNull
    private final String titleAccessibility;

    @NotNull
    private final String titleText;

    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002BC\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0003JQ\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rHÆ\u0001J\u0006\u0010#\u001a\u00020$J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020$HÖ\u0001J\t\u0010*\u001a\u00020\u0004HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020$R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementType$Bundle;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementType;", "titleText", "", "titleAccessibility", "halfStackBundleData", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "selectedPark", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "startDate", "Ljava/time/LocalDate;", "bookedStatusGroups", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamPurchasedEntitlementBookingGroupDomain;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;Ljava/time/LocalDate;Ljava/util/List;)V", "getTitleText", "()Ljava/lang/String;", "getTitleAccessibility", "getHalfStackBundleData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/LightningLaneBundleData;", "getSelectedPark", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionParkUiModel;", "getStartDate", "()Ljava/time/LocalDate;", "getBookedStatusGroups", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Bundle extends PamPurchasedEntitlementType implements Parcelable {
        public static final int $stable = 8;

        @NotNull
        public static final Parcelable.Creator<Bundle> CREATOR = new Creator();

        @NotNull
        private final List<PamPurchasedEntitlementBookingGroupDomain> bookedStatusGroups;

        @Nullable
        private final LightningLaneBundleData halfStackBundleData;

        @Nullable
        private final OrionParkUiModel selectedPark;

        @Nullable
        private final LocalDate startDate;

        @NotNull
        private final String titleAccessibility;

        @NotNull
        private final String titleText;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class Creator implements Parcelable.Creator<Bundle> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Bundle createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                LightningLaneBundleData lightningLaneBundleDataCreateFromParcel = parcel.readInt() == 0 ? null : LightningLaneBundleData.CREATOR.createFromParcel(parcel);
                OrionParkUiModel parcelable = parcel.readParcelable(Bundle.class.getClassLoader());
                LocalDate localDate = (LocalDate) parcel.readSerializable();
                int i = parcel.readInt();
                ArrayList arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(PamPurchasedEntitlementBookingGroupDomain.CREATOR.createFromParcel(parcel));
                }
                return new Bundle(string, string2, lightningLaneBundleDataCreateFromParcel, parcelable, localDate, arrayList);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Bundle[] newArray(int i) {
                return new Bundle[i];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Bundle(@NotNull String str, @NotNull String str2, @Nullable LightningLaneBundleData lightningLaneBundleData, @Nullable OrionParkUiModel orionParkUiModel, @Nullable LocalDate localDate, @NotNull List<PamPurchasedEntitlementBookingGroupDomain> list) {
            super(str, str2, lightningLaneBundleData, null);
            Intrinsics.checkNotNullParameter(str, "titleText");
            Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
            Intrinsics.checkNotNullParameter(list, "bookedStatusGroups");
            this.titleText = str;
            this.titleAccessibility = str2;
            this.halfStackBundleData = lightningLaneBundleData;
            this.selectedPark = orionParkUiModel;
            this.startDate = localDate;
            this.bookedStatusGroups = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Bundle copy$default(Bundle bundle, String str, String str2, LightningLaneBundleData lightningLaneBundleData, OrionParkUiModel orionParkUiModel, LocalDate localDate, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = bundle.titleText;
            }
            if ((i & 2) != 0) {
                str2 = bundle.titleAccessibility;
            }
            if ((i & 4) != 0) {
                lightningLaneBundleData = bundle.halfStackBundleData;
            }
            if ((i & 8) != 0) {
                orionParkUiModel = bundle.selectedPark;
            }
            if ((i & 16) != 0) {
                localDate = bundle.startDate;
            }
            if ((i & 32) != 0) {
                list = bundle.bookedStatusGroups;
            }
            LocalDate localDate2 = localDate;
            List list2 = list;
            return bundle.copy(str, str2, lightningLaneBundleData, orionParkUiModel, localDate2, list2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTitleText() {
            return this.titleText;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final LightningLaneBundleData getHalfStackBundleData() {
            return this.halfStackBundleData;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final OrionParkUiModel getSelectedPark() {
            return this.selectedPark;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @NotNull
        public final List<PamPurchasedEntitlementBookingGroupDomain> component6() {
            return this.bookedStatusGroups;
        }

        @NotNull
        public final Bundle copy(@NotNull String titleText, @NotNull String titleAccessibility, @Nullable LightningLaneBundleData halfStackBundleData, @Nullable OrionParkUiModel selectedPark, @Nullable LocalDate startDate, @NotNull List<PamPurchasedEntitlementBookingGroupDomain> bookedStatusGroups) {
            Intrinsics.checkNotNullParameter(titleText, "titleText");
            Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
            Intrinsics.checkNotNullParameter(bookedStatusGroups, "bookedStatusGroups");
            return new Bundle(titleText, titleAccessibility, halfStackBundleData, selectedPark, startDate, bookedStatusGroups);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bundle)) {
                return false;
            }
            Bundle bundle = (Bundle) other;
            return Intrinsics.areEqual(this.titleText, bundle.titleText) && Intrinsics.areEqual(this.titleAccessibility, bundle.titleAccessibility) && Intrinsics.areEqual(this.halfStackBundleData, bundle.halfStackBundleData) && Intrinsics.areEqual(this.selectedPark, bundle.selectedPark) && Intrinsics.areEqual(this.startDate, bundle.startDate) && Intrinsics.areEqual(this.bookedStatusGroups, bundle.bookedStatusGroups);
        }

        @NotNull
        public final List<PamPurchasedEntitlementBookingGroupDomain> getBookedStatusGroups() {
            return this.bookedStatusGroups;
        }

        @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementType
        @Nullable
        public LightningLaneBundleData getHalfStackBundleData() {
            return this.halfStackBundleData;
        }

        @Nullable
        public final OrionParkUiModel getSelectedPark() {
            return this.selectedPark;
        }

        @Nullable
        public final LocalDate getStartDate() {
            return this.startDate;
        }

        @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementType
        @NotNull
        public String getTitleAccessibility() {
            return this.titleAccessibility;
        }

        @Override // com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config.PamPurchasedEntitlementType
        @NotNull
        public String getTitleText() {
            return this.titleText;
        }

        public int hashCode() {
            int iHashCode = ((this.titleText.hashCode() * 31) + this.titleAccessibility.hashCode()) * 31;
            LightningLaneBundleData lightningLaneBundleData = this.halfStackBundleData;
            int iHashCode2 = (iHashCode + (lightningLaneBundleData == null ? 0 : lightningLaneBundleData.hashCode())) * 31;
            OrionParkUiModel orionParkUiModel = this.selectedPark;
            int iHashCode3 = (iHashCode2 + (orionParkUiModel == null ? 0 : orionParkUiModel.hashCode())) * 31;
            LocalDate localDate = this.startDate;
            return ((iHashCode3 + (localDate != null ? localDate.hashCode() : 0)) * 31) + this.bookedStatusGroups.hashCode();
        }

        @NotNull
        public String toString() {
            return "Bundle(titleText=" + this.titleText + ", titleAccessibility=" + this.titleAccessibility + ", halfStackBundleData=" + this.halfStackBundleData + ", selectedPark=" + this.selectedPark + ", startDate=" + this.startDate + ", bookedStatusGroups=" + this.bookedStatusGroups + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.titleText);
            dest.writeString(this.titleAccessibility);
            LightningLaneBundleData lightningLaneBundleData = this.halfStackBundleData;
            if (lightningLaneBundleData == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                lightningLaneBundleData.writeToParcel(dest, flags);
            }
            dest.writeParcelable(this.selectedPark, flags);
            dest.writeSerializable(this.startDate);
            List<PamPurchasedEntitlementBookingGroupDomain> list = this.bookedStatusGroups;
            dest.writeInt(list.size());
            Iterator<PamPurchasedEntitlementBookingGroupDomain> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
    }

    public /* synthetic */ PamPurchasedEntitlementType(String str, String str2, LightningLaneBundleData lightningLaneBundleData, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, lightningLaneBundleData);
    }

    @Nullable
    public LightningLaneBundleData getHalfStackBundleData() {
        return this.halfStackBundleData;
    }

    @NotNull
    public String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @NotNull
    public String getTitleText() {
        return this.titleText;
    }

    private PamPurchasedEntitlementType(String str, String str2, LightningLaneBundleData lightningLaneBundleData) {
        this.titleText = str;
        this.titleAccessibility = str2;
        this.halfStackBundleData = lightningLaneBundleData;
    }
}
