package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import com.disney.wdpro.eservices_ui.olci.data.dto.content.PinsDetailViewCopies;
import com.disney.wdpro.facility.dto.ParkReservationModuleDTO;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0019\u0010\u0014\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0003JA\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0018\b\u0002\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\tHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0007\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PinsContent;", "", "copies", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;", ParkReservationModuleDTO.GUESTS_KEY, "", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/AccountDetailGuest;", "guestsAvatars", "", "", "<init>", "(Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;Ljava/util/List;Ljava/util/Map;)V", "getCopies", "()Lcom/disney/wdpro/eservices_ui/olci/data/dto/content/PinsDetailViewCopies;", "getGuests", "()Ljava/util/List;", "getGuestsAvatars", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PinsContent {
    public static final int $stable = 8;

    @Nullable
    private final PinsDetailViewCopies copies;

    @Nullable
    private final List<AccountDetailGuest> guests;

    @NotNull
    private final Map<String, String> guestsAvatars;

    public PinsContent() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PinsContent copy$default(PinsContent pinsContent, PinsDetailViewCopies pinsDetailViewCopies, List list, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            pinsDetailViewCopies = pinsContent.copies;
        }
        if ((i & 2) != 0) {
            list = pinsContent.guests;
        }
        if ((i & 4) != 0) {
            map = pinsContent.guestsAvatars;
        }
        return pinsContent.copy(pinsDetailViewCopies, list, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final PinsDetailViewCopies getCopies() {
        return this.copies;
    }

    @Nullable
    public final List<AccountDetailGuest> component2() {
        return this.guests;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.guestsAvatars;
    }

    @NotNull
    public final PinsContent copy(@Nullable PinsDetailViewCopies copies, @Nullable List<? extends AccountDetailGuest> guests, @NotNull Map<String, String> guestsAvatars) {
        Intrinsics.checkNotNullParameter(guestsAvatars, "guestsAvatars");
        return new PinsContent(copies, guests, guestsAvatars);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PinsContent)) {
            return false;
        }
        PinsContent pinsContent = (PinsContent) other;
        return Intrinsics.areEqual(this.copies, pinsContent.copies) && Intrinsics.areEqual(this.guests, pinsContent.guests) && Intrinsics.areEqual(this.guestsAvatars, pinsContent.guestsAvatars);
    }

    @Nullable
    public final PinsDetailViewCopies getCopies() {
        return this.copies;
    }

    @Nullable
    public final List<AccountDetailGuest> getGuests() {
        return this.guests;
    }

    @NotNull
    public final Map<String, String> getGuestsAvatars() {
        return this.guestsAvatars;
    }

    public int hashCode() {
        PinsDetailViewCopies pinsDetailViewCopies = this.copies;
        int iHashCode = (pinsDetailViewCopies == null ? 0 : pinsDetailViewCopies.hashCode()) * 31;
        List<AccountDetailGuest> list = this.guests;
        return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.guestsAvatars.hashCode();
    }

    @NotNull
    public String toString() {
        return "PinsContent(copies=" + this.copies + ", guests=" + this.guests + ", guestsAvatars=" + this.guestsAvatars + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PinsContent(@Nullable PinsDetailViewCopies pinsDetailViewCopies, @Nullable List<? extends AccountDetailGuest> list, @NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "guestsAvatars");
        this.copies = pinsDetailViewCopies;
        this.guests = list;
        this.guestsAvatars = map;
    }

    public /* synthetic */ PinsContent(PinsDetailViewCopies pinsDetailViewCopies, List list, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : pinsDetailViewCopies, (i & 2) != 0 ? null : list, (i & 4) != 0 ? MapsKt.emptyMap() : map);
    }
}
