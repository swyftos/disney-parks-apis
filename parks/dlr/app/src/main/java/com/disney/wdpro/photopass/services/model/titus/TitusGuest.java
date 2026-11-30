package com.disney.wdpro.photopass.services.model.titus;

import com.google.ar.core.ImageMetadata;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007HÆ\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0007HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u001d"}, d2 = {"Lcom/disney/wdpro/photopass/services/model/titus/TitusGuest;", "", "guestId", "Lcom/disney/wdpro/photopass/services/model/titus/TitusTypeValue;", "price", "Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;", "guestItemId", "", "value", "<init>", "(Lcom/disney/wdpro/photopass/services/model/titus/TitusTypeValue;Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;Ljava/lang/String;Ljava/lang/String;)V", "getGuestId", "()Lcom/disney/wdpro/photopass/services/model/titus/TitusTypeValue;", "getPrice", "()Lcom/disney/wdpro/photopass/services/model/titus/TitusPricing;", "getGuestItemId", "()Ljava/lang/String;", "getValue", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "photopass-services_release"}, k = ImageMetadata.COLOR_CORRECTION_TRANSFORM, mv = {ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_GAINS, ImageMetadata.COLOR_CORRECTION_MODE}, xi = 48)
public final /* data */ class TitusGuest {

    @Nullable
    private final TitusTypeValue guestId;

    @Nullable
    private final String guestItemId;

    @Nullable
    private final TitusPricing price;

    @Nullable
    private final String value;

    public TitusGuest(@Nullable TitusTypeValue titusTypeValue, @Nullable TitusPricing titusPricing, @Nullable String str, @Nullable String str2) {
        this.guestId = titusTypeValue;
        this.price = titusPricing;
        this.guestItemId = str;
        this.value = str2;
    }

    public static /* synthetic */ TitusGuest copy$default(TitusGuest titusGuest, TitusTypeValue titusTypeValue, TitusPricing titusPricing, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            titusTypeValue = titusGuest.guestId;
        }
        if ((i & 2) != 0) {
            titusPricing = titusGuest.price;
        }
        if ((i & 4) != 0) {
            str = titusGuest.guestItemId;
        }
        if ((i & 8) != 0) {
            str2 = titusGuest.value;
        }
        return titusGuest.copy(titusTypeValue, titusPricing, str, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final TitusTypeValue getGuestId() {
        return this.guestId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final TitusPricing getPrice() {
        return this.price;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuestItemId() {
        return this.guestItemId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public final TitusGuest copy(@Nullable TitusTypeValue guestId, @Nullable TitusPricing price, @Nullable String guestItemId, @Nullable String value) {
        return new TitusGuest(guestId, price, guestItemId, value);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TitusGuest)) {
            return false;
        }
        TitusGuest titusGuest = (TitusGuest) other;
        return Intrinsics.areEqual(this.guestId, titusGuest.guestId) && Intrinsics.areEqual(this.price, titusGuest.price) && Intrinsics.areEqual(this.guestItemId, titusGuest.guestItemId) && Intrinsics.areEqual(this.value, titusGuest.value);
    }

    @Nullable
    public final TitusTypeValue getGuestId() {
        return this.guestId;
    }

    @Nullable
    public final String getGuestItemId() {
        return this.guestItemId;
    }

    @Nullable
    public final TitusPricing getPrice() {
        return this.price;
    }

    @Nullable
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        TitusTypeValue titusTypeValue = this.guestId;
        int iHashCode = (titusTypeValue == null ? 0 : titusTypeValue.hashCode()) * 31;
        TitusPricing titusPricing = this.price;
        int iHashCode2 = (iHashCode + (titusPricing == null ? 0 : titusPricing.hashCode())) * 31;
        String str = this.guestItemId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.value;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TitusGuest(guestId=" + this.guestId + ", price=" + this.price + ", guestItemId=" + this.guestItemId + ", value=" + this.value + ")";
    }
}
