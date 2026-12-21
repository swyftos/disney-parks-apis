package com.go.disney.disneycruise.onboard.data.magicband.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Assets.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005\u0012\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0003j\b\u0012\u0004\u0012\u00020\t`\u0005¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u0019\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u0005HÆ\u0003J\u0019\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0003j\b\u0012\u0004\u0012\u00020\t`\u0005HÆ\u0003JW\u0010\u0017\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u00052\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0003j\b\u0012\u0004\u0012\u00020\t`\u0005HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001R.\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR.\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0003j\b\u0012\u0004\u0012\u00020\u0007`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR.\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\t0\u0003j\b\u0012\u0004\u0012\u00020\t`\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000f¨\u0006 "}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/model/Assets;", "Ljava/io/Serializable;", "detailsScreen", "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/DetailsScreen;", "Lkotlin/collections/ArrayList;", "pairingScreen", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/PairingScreen;", "updateScreen", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/UpdateScreen;", "<init>", "(Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V", "getDetailsScreen", "()Ljava/util/ArrayList;", "setDetailsScreen", "(Ljava/util/ArrayList;)V", "getPairingScreen", "setPairingScreen", "getUpdateScreen", "setUpdateScreen", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class Assets implements Serializable {

    @SerializedName("detailsScreen")
    private ArrayList<DetailsScreen> detailsScreen;

    @SerializedName("pairingScreen")
    private ArrayList<PairingScreen> pairingScreen;

    @SerializedName("updateScreen")
    private ArrayList<UpdateScreen> updateScreen;

    public Assets() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Assets copy$default(Assets assets, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = assets.detailsScreen;
        }
        if ((i & 2) != 0) {
            arrayList2 = assets.pairingScreen;
        }
        if ((i & 4) != 0) {
            arrayList3 = assets.updateScreen;
        }
        return assets.copy(arrayList, arrayList2, arrayList3);
    }

    public final ArrayList<DetailsScreen> component1() {
        return this.detailsScreen;
    }

    public final ArrayList<PairingScreen> component2() {
        return this.pairingScreen;
    }

    public final ArrayList<UpdateScreen> component3() {
        return this.updateScreen;
    }

    public final Assets copy(ArrayList<DetailsScreen> detailsScreen, ArrayList<PairingScreen> pairingScreen, ArrayList<UpdateScreen> updateScreen) {
        Intrinsics.checkNotNullParameter(detailsScreen, "detailsScreen");
        Intrinsics.checkNotNullParameter(pairingScreen, "pairingScreen");
        Intrinsics.checkNotNullParameter(updateScreen, "updateScreen");
        return new Assets(detailsScreen, pairingScreen, updateScreen);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Assets)) {
            return false;
        }
        Assets assets = (Assets) other;
        return Intrinsics.areEqual(this.detailsScreen, assets.detailsScreen) && Intrinsics.areEqual(this.pairingScreen, assets.pairingScreen) && Intrinsics.areEqual(this.updateScreen, assets.updateScreen);
    }

    public int hashCode() {
        return (((this.detailsScreen.hashCode() * 31) + this.pairingScreen.hashCode()) * 31) + this.updateScreen.hashCode();
    }

    public String toString() {
        return "Assets(detailsScreen=" + this.detailsScreen + ", pairingScreen=" + this.pairingScreen + ", updateScreen=" + this.updateScreen + ")";
    }

    public Assets(ArrayList<DetailsScreen> arrayList, ArrayList<PairingScreen> arrayList2, ArrayList<UpdateScreen> arrayList3) {
        Intrinsics.checkNotNullParameter(arrayList, "detailsScreen");
        Intrinsics.checkNotNullParameter(arrayList2, "pairingScreen");
        Intrinsics.checkNotNullParameter(arrayList3, "updateScreen");
        this.detailsScreen = arrayList;
        this.pairingScreen = arrayList2;
        this.updateScreen = arrayList3;
    }

    public /* synthetic */ Assets(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : arrayList, (i & 2) != 0 ? new ArrayList() : arrayList2, (i & 4) != 0 ? new ArrayList() : arrayList3);
    }

    public final ArrayList<DetailsScreen> getDetailsScreen() {
        return this.detailsScreen;
    }

    public final void setDetailsScreen(ArrayList<DetailsScreen> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.detailsScreen = arrayList;
    }

    public final ArrayList<PairingScreen> getPairingScreen() {
        return this.pairingScreen;
    }

    public final void setPairingScreen(ArrayList<PairingScreen> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.pairingScreen = arrayList;
    }

    public final ArrayList<UpdateScreen> getUpdateScreen() {
        return this.updateScreen;
    }

    public final void setUpdateScreen(ArrayList<UpdateScreen> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.updateScreen = arrayList;
    }
}
