package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.ui.common.deeplinks.OrionDeepLinkConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0003J7\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0014\u001a\u00020\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0015HÖ\u0001J\t\u0010\u001b\u001a\u00020\bHÖ\u0001J\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0015R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f¨\u0006!"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyConfigData;", "Landroid/os/Parcelable;", "modifiableOrder", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/OrderDetails;", "modifyState", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", OrionDeepLinkConstants.ONBOARDED_GUEST_ID_KEY, "", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;Ljava/util/List;)V", "getModifiableOrder", "()Ljava/util/List;", "getModifyState", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ModifyState;", "getOnboardedGuestIds", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class ModifyConfigData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<ModifyConfigData> CREATOR = new Creator();

    @Nullable
    private final List<OrderDetails> modifiableOrder;

    @NotNull
    private final ModifyState modifyState;

    @Nullable
    private final List<String> onboardedGuestIds;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<ModifyConfigData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModifyConfigData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(OrderDetails.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new ModifyConfigData(arrayList, ModifyState.valueOf(parcel.readString()), parcel.createStringArrayList());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ModifyConfigData[] newArray(int i) {
            return new ModifyConfigData[i];
        }
    }

    public ModifyConfigData(@Nullable List<OrderDetails> list, @NotNull ModifyState modifyState, @Nullable List<String> list2) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        this.modifiableOrder = list;
        this.modifyState = modifyState;
        this.onboardedGuestIds = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ModifyConfigData copy$default(ModifyConfigData modifyConfigData, List list, ModifyState modifyState, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = modifyConfigData.modifiableOrder;
        }
        if ((i & 2) != 0) {
            modifyState = modifyConfigData.modifyState;
        }
        if ((i & 4) != 0) {
            list2 = modifyConfigData.onboardedGuestIds;
        }
        return modifyConfigData.copy(list, modifyState, list2);
    }

    @Nullable
    public final List<OrderDetails> component1() {
        return this.modifiableOrder;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ModifyState getModifyState() {
        return this.modifyState;
    }

    @Nullable
    public final List<String> component3() {
        return this.onboardedGuestIds;
    }

    @NotNull
    public final ModifyConfigData copy(@Nullable List<OrderDetails> modifiableOrder, @NotNull ModifyState modifyState, @Nullable List<String> onboardedGuestIds) {
        Intrinsics.checkNotNullParameter(modifyState, "modifyState");
        return new ModifyConfigData(modifiableOrder, modifyState, onboardedGuestIds);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ModifyConfigData)) {
            return false;
        }
        ModifyConfigData modifyConfigData = (ModifyConfigData) other;
        return Intrinsics.areEqual(this.modifiableOrder, modifyConfigData.modifiableOrder) && this.modifyState == modifyConfigData.modifyState && Intrinsics.areEqual(this.onboardedGuestIds, modifyConfigData.onboardedGuestIds);
    }

    @Nullable
    public final List<OrderDetails> getModifiableOrder() {
        return this.modifiableOrder;
    }

    @NotNull
    public final ModifyState getModifyState() {
        return this.modifyState;
    }

    @Nullable
    public final List<String> getOnboardedGuestIds() {
        return this.onboardedGuestIds;
    }

    public int hashCode() {
        List<OrderDetails> list = this.modifiableOrder;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.modifyState.hashCode()) * 31;
        List<String> list2 = this.onboardedGuestIds;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ModifyConfigData(modifiableOrder=" + this.modifiableOrder + ", modifyState=" + this.modifyState + ", onboardedGuestIds=" + this.onboardedGuestIds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<OrderDetails> list = this.modifiableOrder;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<OrderDetails> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.modifyState.name());
        dest.writeStringList(this.onboardedGuestIds);
    }

    public /* synthetic */ ModifyConfigData(List list, ModifyState modifyState, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : list, modifyState, (i & 4) != 0 ? null : list2);
    }
}
