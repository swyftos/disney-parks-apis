package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\tHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\t\u0010$\u001a\u00020\u000bHÆ\u0003J\t\u0010%\u001a\u00020\u000bHÆ\u0003J\u0011\u0010&\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tHÆ\u0003Ji\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\tHÆ\u0001J\u0006\u0010(\u001a\u00020)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020)HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020)R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0011\u0010\r\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0019¨\u00065"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderItemDomainModel;", "Landroid/os/Parcelable;", "id", "", "date", "Ljava/time/LocalDate;", "planningProduct", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;", EADetailsManagerImpl.GUEST_IDS, "", "pricePer", "", "subtotal", "total", "experiences", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderExperienceDomainModel;", "<init>", "(Ljava/lang/String;Ljava/time/LocalDate;Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;Ljava/util/List;FFFLjava/util/List;)V", "getId", "()Ljava/lang/String;", "getDate", "()Ljava/time/LocalDate;", "getPlanningProduct", "()Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderProductDomainModel;", "getGuestIds", "()Ljava/util/List;", "getPricePer", "()F", "getSubtotal", "getTotal", "getExperiences", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOrderItemDomainModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PlanningOrderItemDomainModel> CREATOR = new Creator();

    @Nullable
    private final LocalDate date;

    @Nullable
    private final List<PlanningOrderExperienceDomainModel> experiences;

    @NotNull
    private final List<String> guestIds;

    @NotNull
    private final String id;

    @NotNull
    private final PlanningOrderProductDomainModel planningProduct;
    private final float pricePer;
    private final float subtotal;
    private final float total;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlanningOrderItemDomainModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanningOrderItemDomainModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            LocalDate localDate = (LocalDate) parcel.readSerializable();
            PlanningOrderProductDomainModel planningOrderProductDomainModelCreateFromParcel = PlanningOrderProductDomainModel.CREATOR.createFromParcel(parcel);
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            float f3 = parcel.readFloat();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(PlanningOrderExperienceDomainModel.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new PlanningOrderItemDomainModel(string, localDate, planningOrderProductDomainModelCreateFromParcel, arrayListCreateStringArrayList, f, f2, f3, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanningOrderItemDomainModel[] newArray(int i) {
            return new PlanningOrderItemDomainModel[i];
        }
    }

    public PlanningOrderItemDomainModel(@NotNull String str, @Nullable LocalDate localDate, @NotNull PlanningOrderProductDomainModel planningOrderProductDomainModel, @NotNull List<String> list, float f, float f2, float f3, @Nullable List<PlanningOrderExperienceDomainModel> list2) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(planningOrderProductDomainModel, "planningProduct");
        Intrinsics.checkNotNullParameter(list, EADetailsManagerImpl.GUEST_IDS);
        this.id = str;
        this.date = localDate;
        this.planningProduct = planningOrderProductDomainModel;
        this.guestIds = list;
        this.pricePer = f;
        this.subtotal = f2;
        this.total = f3;
        this.experiences = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOrderItemDomainModel copy$default(PlanningOrderItemDomainModel planningOrderItemDomainModel, String str, LocalDate localDate, PlanningOrderProductDomainModel planningOrderProductDomainModel, List list, float f, float f2, float f3, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningOrderItemDomainModel.id;
        }
        if ((i & 2) != 0) {
            localDate = planningOrderItemDomainModel.date;
        }
        if ((i & 4) != 0) {
            planningOrderProductDomainModel = planningOrderItemDomainModel.planningProduct;
        }
        if ((i & 8) != 0) {
            list = planningOrderItemDomainModel.guestIds;
        }
        if ((i & 16) != 0) {
            f = planningOrderItemDomainModel.pricePer;
        }
        if ((i & 32) != 0) {
            f2 = planningOrderItemDomainModel.subtotal;
        }
        if ((i & 64) != 0) {
            f3 = planningOrderItemDomainModel.total;
        }
        if ((i & 128) != 0) {
            list2 = planningOrderItemDomainModel.experiences;
        }
        float f4 = f3;
        List list3 = list2;
        float f5 = f;
        float f6 = f2;
        return planningOrderItemDomainModel.copy(str, localDate, planningOrderProductDomainModel, list, f5, f6, f4, list3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalDate getDate() {
        return this.date;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PlanningOrderProductDomainModel getPlanningProduct() {
        return this.planningProduct;
    }

    @NotNull
    public final List<String> component4() {
        return this.guestIds;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getPricePer() {
        return this.pricePer;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    @Nullable
    public final List<PlanningOrderExperienceDomainModel> component8() {
        return this.experiences;
    }

    @NotNull
    public final PlanningOrderItemDomainModel copy(@NotNull String id, @Nullable LocalDate date, @NotNull PlanningOrderProductDomainModel planningProduct, @NotNull List<String> guestIds, float pricePer, float subtotal, float total, @Nullable List<PlanningOrderExperienceDomainModel> experiences) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(planningProduct, "planningProduct");
        Intrinsics.checkNotNullParameter(guestIds, EADetailsManagerImpl.GUEST_IDS);
        return new PlanningOrderItemDomainModel(id, date, planningProduct, guestIds, pricePer, subtotal, total, experiences);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOrderItemDomainModel)) {
            return false;
        }
        PlanningOrderItemDomainModel planningOrderItemDomainModel = (PlanningOrderItemDomainModel) other;
        return Intrinsics.areEqual(this.id, planningOrderItemDomainModel.id) && Intrinsics.areEqual(this.date, planningOrderItemDomainModel.date) && Intrinsics.areEqual(this.planningProduct, planningOrderItemDomainModel.planningProduct) && Intrinsics.areEqual(this.guestIds, planningOrderItemDomainModel.guestIds) && Float.compare(this.pricePer, planningOrderItemDomainModel.pricePer) == 0 && Float.compare(this.subtotal, planningOrderItemDomainModel.subtotal) == 0 && Float.compare(this.total, planningOrderItemDomainModel.total) == 0 && Intrinsics.areEqual(this.experiences, planningOrderItemDomainModel.experiences);
    }

    @Nullable
    public final LocalDate getDate() {
        return this.date;
    }

    @Nullable
    public final List<PlanningOrderExperienceDomainModel> getExperiences() {
        return this.experiences;
    }

    @NotNull
    public final List<String> getGuestIds() {
        return this.guestIds;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final PlanningOrderProductDomainModel getPlanningProduct() {
        return this.planningProduct;
    }

    public final float getPricePer() {
        return this.pricePer;
    }

    public final float getSubtotal() {
        return this.subtotal;
    }

    public final float getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        LocalDate localDate = this.date;
        int iHashCode2 = (((((((((((iHashCode + (localDate == null ? 0 : localDate.hashCode())) * 31) + this.planningProduct.hashCode()) * 31) + this.guestIds.hashCode()) * 31) + Float.hashCode(this.pricePer)) * 31) + Float.hashCode(this.subtotal)) * 31) + Float.hashCode(this.total)) * 31;
        List<PlanningOrderExperienceDomainModel> list = this.experiences;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PlanningOrderItemDomainModel(id=" + this.id + ", date=" + this.date + ", planningProduct=" + this.planningProduct + ", guestIds=" + this.guestIds + ", pricePer=" + this.pricePer + ", subtotal=" + this.subtotal + ", total=" + this.total + ", experiences=" + this.experiences + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeSerializable(this.date);
        this.planningProduct.writeToParcel(dest, flags);
        dest.writeStringList(this.guestIds);
        dest.writeFloat(this.pricePer);
        dest.writeFloat(this.subtotal);
        dest.writeFloat(this.total);
        List<PlanningOrderExperienceDomainModel> list = this.experiences;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<PlanningOrderExperienceDomainModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
