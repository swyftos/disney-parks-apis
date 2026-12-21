package com.go.disney.disneycruise.onboard.data.magicband.model;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MagicBandDetails.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\u0018\b\u0002\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\"HÖ\u0001R*\u0010\u0002\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0003j\b\u0012\u0004\u0012\u00020\u0004`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandDetails;", "", "guests", "Ljava/util/ArrayList;", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/Guests;", "Lkotlin/collections/ArrayList;", "magicBandManageBandContent", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandManageBandContent;", "magicBandConfiguration", "Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "<init>", "(Ljava/util/ArrayList;Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandManageBandContent;Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;)V", "getGuests", "()Ljava/util/ArrayList;", "setGuests", "(Ljava/util/ArrayList;)V", "getMagicBandManageBandContent", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandManageBandContent;", "setMagicBandManageBandContent", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandManageBandContent;)V", "getMagicBandConfiguration", "()Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;", "setMagicBandConfiguration", "(Lcom/go/disney/disneycruise/onboard/data/magicband/model/MagicBandConfiguration;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "dcl-onboard-commons_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final /* data */ class MagicBandDetails {
    private ArrayList<Guests> guests;
    private MagicBandConfiguration magicBandConfiguration;
    private MagicBandManageBandContent magicBandManageBandContent;

    public MagicBandDetails() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MagicBandDetails copy$default(MagicBandDetails magicBandDetails, ArrayList arrayList, MagicBandManageBandContent magicBandManageBandContent, MagicBandConfiguration magicBandConfiguration, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = magicBandDetails.guests;
        }
        if ((i & 2) != 0) {
            magicBandManageBandContent = magicBandDetails.magicBandManageBandContent;
        }
        if ((i & 4) != 0) {
            magicBandConfiguration = magicBandDetails.magicBandConfiguration;
        }
        return magicBandDetails.copy(arrayList, magicBandManageBandContent, magicBandConfiguration);
    }

    public final ArrayList<Guests> component1() {
        return this.guests;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MagicBandManageBandContent getMagicBandManageBandContent() {
        return this.magicBandManageBandContent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final MagicBandConfiguration getMagicBandConfiguration() {
        return this.magicBandConfiguration;
    }

    public final MagicBandDetails copy(ArrayList<Guests> guests, MagicBandManageBandContent magicBandManageBandContent, MagicBandConfiguration magicBandConfiguration) {
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new MagicBandDetails(guests, magicBandManageBandContent, magicBandConfiguration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MagicBandDetails)) {
            return false;
        }
        MagicBandDetails magicBandDetails = (MagicBandDetails) other;
        return Intrinsics.areEqual(this.guests, magicBandDetails.guests) && Intrinsics.areEqual(this.magicBandManageBandContent, magicBandDetails.magicBandManageBandContent) && Intrinsics.areEqual(this.magicBandConfiguration, magicBandDetails.magicBandConfiguration);
    }

    public int hashCode() {
        int iHashCode = this.guests.hashCode() * 31;
        MagicBandManageBandContent magicBandManageBandContent = this.magicBandManageBandContent;
        int iHashCode2 = (iHashCode + (magicBandManageBandContent == null ? 0 : magicBandManageBandContent.hashCode())) * 31;
        MagicBandConfiguration magicBandConfiguration = this.magicBandConfiguration;
        return iHashCode2 + (magicBandConfiguration != null ? magicBandConfiguration.hashCode() : 0);
    }

    public String toString() {
        return "MagicBandDetails(guests=" + this.guests + ", magicBandManageBandContent=" + this.magicBandManageBandContent + ", magicBandConfiguration=" + this.magicBandConfiguration + ")";
    }

    public MagicBandDetails(ArrayList<Guests> arrayList, MagicBandManageBandContent magicBandManageBandContent, MagicBandConfiguration magicBandConfiguration) {
        Intrinsics.checkNotNullParameter(arrayList, "guests");
        this.guests = arrayList;
        this.magicBandManageBandContent = magicBandManageBandContent;
        this.magicBandConfiguration = magicBandConfiguration;
    }

    public /* synthetic */ MagicBandDetails(ArrayList arrayList, MagicBandManageBandContent magicBandManageBandContent, MagicBandConfiguration magicBandConfiguration, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : arrayList, (i & 2) != 0 ? new MagicBandManageBandContent(null, null, null, null, null, null, null, null, 255, null) : magicBandManageBandContent, (i & 4) != 0 ? new MagicBandConfiguration(null, null, null, 7, null) : magicBandConfiguration);
    }

    public final ArrayList<Guests> getGuests() {
        return this.guests;
    }

    public final void setGuests(ArrayList<Guests> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.guests = arrayList;
    }

    public final MagicBandManageBandContent getMagicBandManageBandContent() {
        return this.magicBandManageBandContent;
    }

    public final void setMagicBandManageBandContent(MagicBandManageBandContent magicBandManageBandContent) {
        this.magicBandManageBandContent = magicBandManageBandContent;
    }

    public final MagicBandConfiguration getMagicBandConfiguration() {
        return this.magicBandConfiguration;
    }

    public final void setMagicBandConfiguration(MagicBandConfiguration magicBandConfiguration) {
        this.magicBandConfiguration = magicBandConfiguration;
    }
}
