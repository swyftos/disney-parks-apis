package com.disney.wdpro.ma.orion.domain.repositories.planning.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\bHÆ\u0001J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u001cHÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012¨\u0006("}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderDomainModel;", "Landroid/os/Parcelable;", "id", "", "items", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/planning/model/PlanningOrderItemDomainModel;", "subtotal", "", "tax", "total", "<init>", "(Ljava/lang/String;Ljava/util/List;FFF)V", "getId", "()Ljava/lang/String;", "getItems", "()Ljava/util/List;", "getSubtotal", "()F", "getTax", "getTotal", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PlanningOrderDomainModel implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PlanningOrderDomainModel> CREATOR = new Creator();

    @NotNull
    private final String id;

    @Nullable
    private final List<PlanningOrderItemDomainModel> items;
    private final float subtotal;
    private final float tax;
    private final float total;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PlanningOrderDomainModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanningOrderDomainModel createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(PlanningOrderItemDomainModel.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new PlanningOrderDomainModel(string, arrayList, parcel.readFloat(), parcel.readFloat(), parcel.readFloat());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PlanningOrderDomainModel[] newArray(int i) {
            return new PlanningOrderDomainModel[i];
        }
    }

    public PlanningOrderDomainModel(@NotNull String str, @Nullable List<PlanningOrderItemDomainModel> list, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(str, "id");
        this.id = str;
        this.items = list;
        this.subtotal = f;
        this.tax = f2;
        this.total = f3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlanningOrderDomainModel copy$default(PlanningOrderDomainModel planningOrderDomainModel, String str, List list, float f, float f2, float f3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = planningOrderDomainModel.id;
        }
        if ((i & 2) != 0) {
            list = planningOrderDomainModel.items;
        }
        if ((i & 4) != 0) {
            f = planningOrderDomainModel.subtotal;
        }
        if ((i & 8) != 0) {
            f2 = planningOrderDomainModel.tax;
        }
        if ((i & 16) != 0) {
            f3 = planningOrderDomainModel.total;
        }
        float f4 = f3;
        float f5 = f;
        return planningOrderDomainModel.copy(str, list, f5, f2, f4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<PlanningOrderItemDomainModel> component2() {
        return this.items;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final float getSubtotal() {
        return this.subtotal;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getTax() {
        return this.tax;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final float getTotal() {
        return this.total;
    }

    @NotNull
    public final PlanningOrderDomainModel copy(@NotNull String id, @Nullable List<PlanningOrderItemDomainModel> items, float subtotal, float tax, float total) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new PlanningOrderDomainModel(id, items, subtotal, tax, total);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlanningOrderDomainModel)) {
            return false;
        }
        PlanningOrderDomainModel planningOrderDomainModel = (PlanningOrderDomainModel) other;
        return Intrinsics.areEqual(this.id, planningOrderDomainModel.id) && Intrinsics.areEqual(this.items, planningOrderDomainModel.items) && Float.compare(this.subtotal, planningOrderDomainModel.subtotal) == 0 && Float.compare(this.tax, planningOrderDomainModel.tax) == 0 && Float.compare(this.total, planningOrderDomainModel.total) == 0;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @Nullable
    public final List<PlanningOrderItemDomainModel> getItems() {
        return this.items;
    }

    public final float getSubtotal() {
        return this.subtotal;
    }

    public final float getTax() {
        return this.tax;
    }

    public final float getTotal() {
        return this.total;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        List<PlanningOrderItemDomainModel> list = this.items;
        return ((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Float.hashCode(this.subtotal)) * 31) + Float.hashCode(this.tax)) * 31) + Float.hashCode(this.total);
    }

    @NotNull
    public String toString() {
        return "PlanningOrderDomainModel(id=" + this.id + ", items=" + this.items + ", subtotal=" + this.subtotal + ", tax=" + this.tax + ", total=" + this.total + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        List<PlanningOrderItemDomainModel> list = this.items;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<PlanningOrderItemDomainModel> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeFloat(this.subtotal);
        dest.writeFloat(this.tax);
        dest.writeFloat(this.total);
    }
}
