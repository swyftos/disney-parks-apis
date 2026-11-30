package com.disney.wdpro.eservices_ui.olci.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ0\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPets;", "", "cardTile", "", "showSection", "", "numberOfPets", "", "<init>", "(Ljava/lang/String;ZLjava/lang/Integer;)V", "getCardTile", "()Ljava/lang/String;", "getShowSection", "()Z", "getNumberOfPets", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;ZLjava/lang/Integer;)Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInPets;", "equals", "other", "hashCode", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInPets {
    public static final int $stable = 0;

    @Nullable
    private final String cardTile;

    @Nullable
    private final Integer numberOfPets;
    private final boolean showSection;

    public CheckInPets(@Nullable String str, boolean z, @Nullable Integer num) {
        this.cardTile = str;
        this.showSection = z;
        this.numberOfPets = num;
    }

    public static /* synthetic */ CheckInPets copy$default(CheckInPets checkInPets, String str, boolean z, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkInPets.cardTile;
        }
        if ((i & 2) != 0) {
            z = checkInPets.showSection;
        }
        if ((i & 4) != 0) {
            num = checkInPets.numberOfPets;
        }
        return checkInPets.copy(str, z, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCardTile() {
        return this.cardTile;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowSection() {
        return this.showSection;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getNumberOfPets() {
        return this.numberOfPets;
    }

    @NotNull
    public final CheckInPets copy(@Nullable String cardTile, boolean showSection, @Nullable Integer numberOfPets) {
        return new CheckInPets(cardTile, showSection, numberOfPets);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInPets)) {
            return false;
        }
        CheckInPets checkInPets = (CheckInPets) other;
        return Intrinsics.areEqual(this.cardTile, checkInPets.cardTile) && this.showSection == checkInPets.showSection && Intrinsics.areEqual(this.numberOfPets, checkInPets.numberOfPets);
    }

    @Nullable
    public final String getCardTile() {
        return this.cardTile;
    }

    @Nullable
    public final Integer getNumberOfPets() {
        return this.numberOfPets;
    }

    public final boolean getShowSection() {
        return this.showSection;
    }

    public int hashCode() {
        String str = this.cardTile;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.showSection)) * 31;
        Integer num = this.numberOfPets;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckInPets(cardTile=" + this.cardTile + ", showSection=" + this.showSection + ", numberOfPets=" + this.numberOfPets + ")";
    }

    public /* synthetic */ CheckInPets(String str, boolean z, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? true : z, num);
    }
}
