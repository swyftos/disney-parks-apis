package com.disney.wdpro.ma.orion.domain.repositories.guest.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J\t\u0010!\u001a\u00020\nHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0003Jp\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010%J\u0006\u0010&\u001a\u00020\fJ\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\fHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\n\n\u0002\u0010\u001b\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0014¨\u00062"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "Landroid/os/Parcelable;", "primaryGuestId", "", "eligibleGuests", "", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuestModel;", "needsGenieGuests", "ineligibleGuests", "accountHolderEligibility", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "selectionLimit", "", "segments", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionSegment;", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;Ljava/lang/Integer;Ljava/util/List;)V", "getPrimaryGuestId", "()Ljava/lang/String;", "getEligibleGuests", "()Ljava/util/List;", "getNeedsGenieGuests", "getIneligibleGuests", "getAccountHolderEligibility", "()Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "getSelectionLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSegments", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;Ljava/lang/Integer;Ljava/util/List;)Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionGuests implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionGuests> CREATOR = new Creator();

    @NotNull
    private final OrionUserEligibility accountHolderEligibility;

    @NotNull
    private final List<OrionGuestModel> eligibleGuests;

    @NotNull
    private final List<OrionGuestModel> ineligibleGuests;

    @NotNull
    private final List<OrionGuestModel> needsGenieGuests;

    @NotNull
    private final String primaryGuestId;

    @Nullable
    private final List<OrionSegment> segments;

    @Nullable
    private final Integer selectionLimit;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionGuests> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGuests createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList2.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList3.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            int i5 = parcel.readInt();
            ArrayList arrayList4 = new ArrayList(i5);
            for (int i6 = 0; i6 != i5; i6++) {
                arrayList4.add(OrionGuestModel.CREATOR.createFromParcel(parcel));
            }
            OrionUserEligibility orionUserEligibilityCreateFromParcel = OrionUserEligibility.CREATOR.createFromParcel(parcel);
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i7 = parcel.readInt();
                arrayList = new ArrayList(i7);
                for (int i8 = 0; i8 != i7; i8++) {
                    arrayList.add(OrionSegment.CREATOR.createFromParcel(parcel));
                }
            }
            return new OrionGuests(string, arrayList2, arrayList3, arrayList4, orionUserEligibilityCreateFromParcel, numValueOf, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionGuests[] newArray(int i) {
            return new OrionGuests[i];
        }
    }

    public OrionGuests(@NotNull String str, @NotNull List<OrionGuestModel> list, @NotNull List<OrionGuestModel> list2, @NotNull List<OrionGuestModel> list3, @NotNull OrionUserEligibility orionUserEligibility, @Nullable Integer num, @Nullable List<OrionSegment> list4) {
        Intrinsics.checkNotNullParameter(str, "primaryGuestId");
        Intrinsics.checkNotNullParameter(list, "eligibleGuests");
        Intrinsics.checkNotNullParameter(list2, "needsGenieGuests");
        Intrinsics.checkNotNullParameter(list3, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(orionUserEligibility, "accountHolderEligibility");
        this.primaryGuestId = str;
        this.eligibleGuests = list;
        this.needsGenieGuests = list2;
        this.ineligibleGuests = list3;
        this.accountHolderEligibility = orionUserEligibility;
        this.selectionLimit = num;
        this.segments = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ OrionGuests copy$default(OrionGuests orionGuests, String str, List list, List list2, List list3, OrionUserEligibility orionUserEligibility, Integer num, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionGuests.primaryGuestId;
        }
        if ((i & 2) != 0) {
            list = orionGuests.eligibleGuests;
        }
        if ((i & 4) != 0) {
            list2 = orionGuests.needsGenieGuests;
        }
        if ((i & 8) != 0) {
            list3 = orionGuests.ineligibleGuests;
        }
        if ((i & 16) != 0) {
            orionUserEligibility = orionGuests.accountHolderEligibility;
        }
        if ((i & 32) != 0) {
            num = orionGuests.selectionLimit;
        }
        if ((i & 64) != 0) {
            list4 = orionGuests.segments;
        }
        Integer num2 = num;
        List list5 = list4;
        OrionUserEligibility orionUserEligibility2 = orionUserEligibility;
        List list6 = list2;
        return orionGuests.copy(str, list, list6, list3, orionUserEligibility2, num2, list5);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @NotNull
    public final List<OrionGuestModel> component2() {
        return this.eligibleGuests;
    }

    @NotNull
    public final List<OrionGuestModel> component3() {
        return this.needsGenieGuests;
    }

    @NotNull
    public final List<OrionGuestModel> component4() {
        return this.ineligibleGuests;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final OrionUserEligibility getAccountHolderEligibility() {
        return this.accountHolderEligibility;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getSelectionLimit() {
        return this.selectionLimit;
    }

    @Nullable
    public final List<OrionSegment> component7() {
        return this.segments;
    }

    @NotNull
    public final OrionGuests copy(@NotNull String primaryGuestId, @NotNull List<OrionGuestModel> eligibleGuests, @NotNull List<OrionGuestModel> needsGenieGuests, @NotNull List<OrionGuestModel> ineligibleGuests, @NotNull OrionUserEligibility accountHolderEligibility, @Nullable Integer selectionLimit, @Nullable List<OrionSegment> segments) {
        Intrinsics.checkNotNullParameter(primaryGuestId, "primaryGuestId");
        Intrinsics.checkNotNullParameter(eligibleGuests, "eligibleGuests");
        Intrinsics.checkNotNullParameter(needsGenieGuests, "needsGenieGuests");
        Intrinsics.checkNotNullParameter(ineligibleGuests, "ineligibleGuests");
        Intrinsics.checkNotNullParameter(accountHolderEligibility, "accountHolderEligibility");
        return new OrionGuests(primaryGuestId, eligibleGuests, needsGenieGuests, ineligibleGuests, accountHolderEligibility, selectionLimit, segments);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionGuests)) {
            return false;
        }
        OrionGuests orionGuests = (OrionGuests) other;
        return Intrinsics.areEqual(this.primaryGuestId, orionGuests.primaryGuestId) && Intrinsics.areEqual(this.eligibleGuests, orionGuests.eligibleGuests) && Intrinsics.areEqual(this.needsGenieGuests, orionGuests.needsGenieGuests) && Intrinsics.areEqual(this.ineligibleGuests, orionGuests.ineligibleGuests) && Intrinsics.areEqual(this.accountHolderEligibility, orionGuests.accountHolderEligibility) && Intrinsics.areEqual(this.selectionLimit, orionGuests.selectionLimit) && Intrinsics.areEqual(this.segments, orionGuests.segments);
    }

    @NotNull
    public final OrionUserEligibility getAccountHolderEligibility() {
        return this.accountHolderEligibility;
    }

    @NotNull
    public final List<OrionGuestModel> getEligibleGuests() {
        return this.eligibleGuests;
    }

    @NotNull
    public final List<OrionGuestModel> getIneligibleGuests() {
        return this.ineligibleGuests;
    }

    @NotNull
    public final List<OrionGuestModel> getNeedsGenieGuests() {
        return this.needsGenieGuests;
    }

    @NotNull
    public final String getPrimaryGuestId() {
        return this.primaryGuestId;
    }

    @Nullable
    public final List<OrionSegment> getSegments() {
        return this.segments;
    }

    @Nullable
    public final Integer getSelectionLimit() {
        return this.selectionLimit;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.primaryGuestId.hashCode() * 31) + this.eligibleGuests.hashCode()) * 31) + this.needsGenieGuests.hashCode()) * 31) + this.ineligibleGuests.hashCode()) * 31) + this.accountHolderEligibility.hashCode()) * 31;
        Integer num = this.selectionLimit;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<OrionSegment> list = this.segments;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionGuests(primaryGuestId=" + this.primaryGuestId + ", eligibleGuests=" + this.eligibleGuests + ", needsGenieGuests=" + this.needsGenieGuests + ", ineligibleGuests=" + this.ineligibleGuests + ", accountHolderEligibility=" + this.accountHolderEligibility + ", selectionLimit=" + this.selectionLimit + ", segments=" + this.segments + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.primaryGuestId);
        List<OrionGuestModel> list = this.eligibleGuests;
        dest.writeInt(list.size());
        Iterator<OrionGuestModel> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        List<OrionGuestModel> list2 = this.needsGenieGuests;
        dest.writeInt(list2.size());
        Iterator<OrionGuestModel> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        List<OrionGuestModel> list3 = this.ineligibleGuests;
        dest.writeInt(list3.size());
        Iterator<OrionGuestModel> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(dest, flags);
        }
        this.accountHolderEligibility.writeToParcel(dest, flags);
        Integer num = this.selectionLimit;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        List<OrionSegment> list4 = this.segments;
        if (list4 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list4.size());
        Iterator<OrionSegment> it4 = list4.iterator();
        while (it4.hasNext()) {
            it4.next().writeToParcel(dest, flags);
        }
    }
}
