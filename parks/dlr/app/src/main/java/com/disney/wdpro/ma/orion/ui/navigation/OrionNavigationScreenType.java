package com.disney.wdpro.ma.orion.ui.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u001cj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\""}, d2 = {"Lcom/disney/wdpro/ma/orion/ui/navigation/OrionNavigationScreenType;", "Landroid/os/Parcelable;", "", "<init>", "(Ljava/lang/String;I)V", "INTRO", "INDIVIDUAL_ROUTING", "FLEX_ROUTING", "DEAD_END", "CHOOSE_PARTY", "SELECT_TIME", "REVIEW_SELECTION", "ONE_CLICK_PURCHASE_ORDER_CONFIRMED", "PAM_ONE_CLICK_PURCHASE_ORDER_CONFIRMED", "SELECTION_CONFIRMED", "JAM", "GENIE_PLUS_INTRO_V2", "GENIE_PLUS_PURCHASE_ROUTING_V2", "GENIE_PLUS_PRODUCT_SELECTION_V2", "DEAD_END_V2", "GENIE_PLUS_CONFIRM_PARTY_V2", "GENIE_PLUS_REVIEW_DETAILS_V2", "PRICING_SEGMENTS", "NONE", "FLEX_MODS_MODIFY_EXPERIENCE", "FLEX_MODS_REVIEW_DETAILS", "FLEX_MODS_SELECTION_CONFIRMED", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum OrionNavigationScreenType implements Parcelable {
    INTRO,
    INDIVIDUAL_ROUTING,
    FLEX_ROUTING,
    DEAD_END,
    CHOOSE_PARTY,
    SELECT_TIME,
    REVIEW_SELECTION,
    ONE_CLICK_PURCHASE_ORDER_CONFIRMED,
    PAM_ONE_CLICK_PURCHASE_ORDER_CONFIRMED,
    SELECTION_CONFIRMED,
    JAM,
    GENIE_PLUS_INTRO_V2,
    GENIE_PLUS_PURCHASE_ROUTING_V2,
    GENIE_PLUS_PRODUCT_SELECTION_V2,
    DEAD_END_V2,
    GENIE_PLUS_CONFIRM_PARTY_V2,
    GENIE_PLUS_REVIEW_DETAILS_V2,
    PRICING_SEGMENTS,
    NONE,
    FLEX_MODS_MODIFY_EXPERIENCE,
    FLEX_MODS_REVIEW_DETAILS,
    FLEX_MODS_SELECTION_CONFIRMED;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

    @NotNull
    public static final Parcelable.Creator<OrionNavigationScreenType> CREATOR = new Parcelable.Creator<OrionNavigationScreenType>() { // from class: com.disney.wdpro.ma.orion.ui.navigation.OrionNavigationScreenType.Creator
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionNavigationScreenType createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return OrionNavigationScreenType.valueOf(parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionNavigationScreenType[] newArray(int i) {
            return new OrionNavigationScreenType[i];
        }
    };

    @NotNull
    public static EnumEntries<OrionNavigationScreenType> getEntries() {
        return $ENTRIES;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(name());
    }
}
