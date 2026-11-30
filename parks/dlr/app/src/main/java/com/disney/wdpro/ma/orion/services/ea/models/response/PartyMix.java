package com.disney.wdpro.ma.orion.services.ea.models.response;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0017B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PartyMix;", "", "ageGroup", "Lcom/disney/wdpro/ma/orion/services/ea/models/response/PartyMix$AgeGroup;", "quantity", "", "<init>", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PartyMix$AgeGroup;Ljava/lang/Integer;)V", "getAgeGroup", "()Lcom/disney/wdpro/ma/orion/services/ea/models/response/PartyMix$AgeGroup;", "getQuantity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/disney/wdpro/ma/orion/services/ea/models/response/PartyMix$AgeGroup;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/PartyMix;", "equals", "", "other", "hashCode", "toString", "", "AgeGroup", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PartyMix {

    @Nullable
    private final AgeGroup ageGroup;

    @Nullable
    private final Integer quantity;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/PartyMix$AgeGroup;", "", "<init>", "(Ljava/lang/String;I)V", "ADULT", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum AgeGroup {
        ADULT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<AgeGroup> getEntries() {
            return $ENTRIES;
        }
    }

    public PartyMix(@Nullable AgeGroup ageGroup, @Nullable Integer num) {
        this.ageGroup = ageGroup;
        this.quantity = num;
    }

    public static /* synthetic */ PartyMix copy$default(PartyMix partyMix, AgeGroup ageGroup, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            ageGroup = partyMix.ageGroup;
        }
        if ((i & 2) != 0) {
            num = partyMix.quantity;
        }
        return partyMix.copy(ageGroup, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final PartyMix copy(@Nullable AgeGroup ageGroup, @Nullable Integer quantity) {
        return new PartyMix(ageGroup, quantity);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyMix)) {
            return false;
        }
        PartyMix partyMix = (PartyMix) other;
        return this.ageGroup == partyMix.ageGroup && Intrinsics.areEqual(this.quantity, partyMix.quantity);
    }

    @Nullable
    public final AgeGroup getAgeGroup() {
        return this.ageGroup;
    }

    @Nullable
    public final Integer getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        AgeGroup ageGroup = this.ageGroup;
        int iHashCode = (ageGroup == null ? 0 : ageGroup.hashCode()) * 31;
        Integer num = this.quantity;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PartyMix(ageGroup=" + this.ageGroup + ", quantity=" + this.quantity + ")";
    }
}
