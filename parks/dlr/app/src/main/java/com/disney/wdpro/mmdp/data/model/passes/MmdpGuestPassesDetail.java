package com.disney.wdpro.mmdp.data.model.passes;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.mmdp.common.analytics.product.MmdpAnalyticsProductStringFunctionsKt;
import com.disney.wdpro.mmdp.data.dynamic_data.cms.MmdpCMSDynamicDataKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes20.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J)\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0010R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/mmdp/data/model/passes/MmdpGuestPassesDetail;", "Landroid/os/Parcelable;", "guestPasses", "", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpDigitalPassInformation;", "passErrors", "Lcom/disney/wdpro/mmdp/data/model/passes/MmdpPassError;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getGuestPasses", "()Ljava/util/List;", "getPassErrors", "component1", "component2", MmdpCMSDynamicDataKt.COPY_FIELD_NAME, "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "mmdp-data_release"}, k = MmdpAnalyticsProductStringFunctionsKt.PASS_PROVISION_PER_GUEST_SIZE, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MmdpGuestPassesDetail implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<MmdpGuestPassesDetail> CREATOR = new Creator();

    @NotNull
    private final List<MmdpDigitalPassInformation> guestPasses;

    @NotNull
    private final List<MmdpPassError> passErrors;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<MmdpGuestPassesDetail> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MmdpGuestPassesDetail createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(MmdpDigitalPassInformation.CREATOR.createFromParcel(parcel));
            }
            int i3 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList2.add(MmdpPassError.CREATOR.createFromParcel(parcel));
            }
            return new MmdpGuestPassesDetail(arrayList, arrayList2);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final MmdpGuestPassesDetail[] newArray(int i) {
            return new MmdpGuestPassesDetail[i];
        }
    }

    public MmdpGuestPassesDetail(@NotNull List<MmdpDigitalPassInformation> list, @NotNull List<MmdpPassError> list2) {
        Intrinsics.checkNotNullParameter(list, "guestPasses");
        Intrinsics.checkNotNullParameter(list2, "passErrors");
        this.guestPasses = list;
        this.passErrors = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MmdpGuestPassesDetail copy$default(MmdpGuestPassesDetail mmdpGuestPassesDetail, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mmdpGuestPassesDetail.guestPasses;
        }
        if ((i & 2) != 0) {
            list2 = mmdpGuestPassesDetail.passErrors;
        }
        return mmdpGuestPassesDetail.copy(list, list2);
    }

    @NotNull
    public final List<MmdpDigitalPassInformation> component1() {
        return this.guestPasses;
    }

    @NotNull
    public final List<MmdpPassError> component2() {
        return this.passErrors;
    }

    @NotNull
    public final MmdpGuestPassesDetail copy(@NotNull List<MmdpDigitalPassInformation> guestPasses, @NotNull List<MmdpPassError> passErrors) {
        Intrinsics.checkNotNullParameter(guestPasses, "guestPasses");
        Intrinsics.checkNotNullParameter(passErrors, "passErrors");
        return new MmdpGuestPassesDetail(guestPasses, passErrors);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MmdpGuestPassesDetail)) {
            return false;
        }
        MmdpGuestPassesDetail mmdpGuestPassesDetail = (MmdpGuestPassesDetail) other;
        return Intrinsics.areEqual(this.guestPasses, mmdpGuestPassesDetail.guestPasses) && Intrinsics.areEqual(this.passErrors, mmdpGuestPassesDetail.passErrors);
    }

    @NotNull
    public final List<MmdpDigitalPassInformation> getGuestPasses() {
        return this.guestPasses;
    }

    @NotNull
    public final List<MmdpPassError> getPassErrors() {
        return this.passErrors;
    }

    public int hashCode() {
        return (this.guestPasses.hashCode() * 31) + this.passErrors.hashCode();
    }

    @NotNull
    public String toString() {
        return "MmdpGuestPassesDetail(guestPasses=" + this.guestPasses + ", passErrors=" + this.passErrors + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<MmdpDigitalPassInformation> list = this.guestPasses;
        dest.writeInt(list.size());
        Iterator<MmdpDigitalPassInformation> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        List<MmdpPassError> list2 = this.passErrors;
        dest.writeInt(list2.size());
        Iterator<MmdpPassError> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
    }

    public /* synthetic */ MmdpGuestPassesDetail(List list, List list2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? CollectionsKt.emptyList() : list2);
    }
}
