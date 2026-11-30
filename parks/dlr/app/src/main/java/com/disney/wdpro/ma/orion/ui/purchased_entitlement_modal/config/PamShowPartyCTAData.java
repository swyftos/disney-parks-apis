package com.disney.wdpro.ma.orion.ui.purchased_entitlement_modal.config;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J9\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006%"}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/PamShowPartyCTAData;", "Landroid/os/Parcelable;", "data", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/HalfStackCTARowData;", "titleText", "", "titleAccessibility", "showPartyGuests", "", "Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/ShowPartyGuests;", "<init>", "(Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/HalfStackCTARowData;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getData", "()Lcom/disney/wdpro/ma/orion/ui/purchased_entitlement_modal/config/HalfStackCTARowData;", "getTitleText", "()Ljava/lang/String;", "getTitleAccessibility", "getShowPartyGuests", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PamShowPartyCTAData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<PamShowPartyCTAData> CREATOR = new Creator();

    @NotNull
    private final HalfStackCTARowData data;

    @Nullable
    private final List<ShowPartyGuests> showPartyGuests;

    @NotNull
    private final String titleAccessibility;

    @NotNull
    private final String titleText;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<PamShowPartyCTAData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamShowPartyCTAData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            HalfStackCTARowData halfStackCTARowDataCreateFromParcel = HalfStackCTARowData.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            String string2 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList2.add(ShowPartyGuests.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new PamShowPartyCTAData(halfStackCTARowDataCreateFromParcel, string, string2, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final PamShowPartyCTAData[] newArray(int i) {
            return new PamShowPartyCTAData[i];
        }
    }

    public PamShowPartyCTAData(@NotNull HalfStackCTARowData halfStackCTARowData, @NotNull String str, @NotNull String str2, @Nullable List<ShowPartyGuests> list) {
        Intrinsics.checkNotNullParameter(halfStackCTARowData, "data");
        Intrinsics.checkNotNullParameter(str, "titleText");
        Intrinsics.checkNotNullParameter(str2, "titleAccessibility");
        this.data = halfStackCTARowData;
        this.titleText = str;
        this.titleAccessibility = str2;
        this.showPartyGuests = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PamShowPartyCTAData copy$default(PamShowPartyCTAData pamShowPartyCTAData, HalfStackCTARowData halfStackCTARowData, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            halfStackCTARowData = pamShowPartyCTAData.data;
        }
        if ((i & 2) != 0) {
            str = pamShowPartyCTAData.titleText;
        }
        if ((i & 4) != 0) {
            str2 = pamShowPartyCTAData.titleAccessibility;
        }
        if ((i & 8) != 0) {
            list = pamShowPartyCTAData.showPartyGuests;
        }
        return pamShowPartyCTAData.copy(halfStackCTARowData, str, str2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final HalfStackCTARowData getData() {
        return this.data;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitleText() {
        return this.titleText;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @Nullable
    public final List<ShowPartyGuests> component4() {
        return this.showPartyGuests;
    }

    @NotNull
    public final PamShowPartyCTAData copy(@NotNull HalfStackCTARowData data, @NotNull String titleText, @NotNull String titleAccessibility, @Nullable List<ShowPartyGuests> showPartyGuests) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(titleAccessibility, "titleAccessibility");
        return new PamShowPartyCTAData(data, titleText, titleAccessibility, showPartyGuests);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PamShowPartyCTAData)) {
            return false;
        }
        PamShowPartyCTAData pamShowPartyCTAData = (PamShowPartyCTAData) other;
        return Intrinsics.areEqual(this.data, pamShowPartyCTAData.data) && Intrinsics.areEqual(this.titleText, pamShowPartyCTAData.titleText) && Intrinsics.areEqual(this.titleAccessibility, pamShowPartyCTAData.titleAccessibility) && Intrinsics.areEqual(this.showPartyGuests, pamShowPartyCTAData.showPartyGuests);
    }

    @NotNull
    public final HalfStackCTARowData getData() {
        return this.data;
    }

    @Nullable
    public final List<ShowPartyGuests> getShowPartyGuests() {
        return this.showPartyGuests;
    }

    @NotNull
    public final String getTitleAccessibility() {
        return this.titleAccessibility;
    }

    @NotNull
    public final String getTitleText() {
        return this.titleText;
    }

    public int hashCode() {
        int iHashCode = ((((this.data.hashCode() * 31) + this.titleText.hashCode()) * 31) + this.titleAccessibility.hashCode()) * 31;
        List<ShowPartyGuests> list = this.showPartyGuests;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "PamShowPartyCTAData(data=" + this.data + ", titleText=" + this.titleText + ", titleAccessibility=" + this.titleAccessibility + ", showPartyGuests=" + this.showPartyGuests + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.data.writeToParcel(dest, flags);
        dest.writeString(this.titleText);
        dest.writeString(this.titleAccessibility);
        List<ShowPartyGuests> list = this.showPartyGuests;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<ShowPartyGuests> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }
}
