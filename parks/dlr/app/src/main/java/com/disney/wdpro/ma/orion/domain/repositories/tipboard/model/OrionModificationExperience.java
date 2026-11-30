package com.disney.wdpro.ma.orion.domain.repositories.tipboard.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.my_plans_ui.manager.EADetailsManagerImpl;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\rHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000fHÆ\u0003Jk\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0006\u0010*\u001a\u00020+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020+HÖ\u0001J\t\u00101\u001a\u00020\u0003HÖ\u0001J\u0016\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020+R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f¨\u00067"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationExperience;", "Landroid/os/Parcelable;", "id", "", EADetailsManagerImpl.TYPE, "name", OTUXParamsKeys.OT_UX_HEIGHT, "imageUrl", "showtimes", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/Showtimes;", "standbyWait", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "flexProduct", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "reason", "Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationUnavailableReason;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/Showtimes;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationUnavailableReason;)V", "getId", "()Ljava/lang/String;", "getType", "getName", "getHeight", "getImageUrl", "getShowtimes", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/Showtimes;", "getStandbyWait", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionStandbyWait;", "getFlexProduct", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionFlex;", "getReason", "()Lcom/disney/wdpro/ma/orion/domain/repositories/tipboard/model/OrionModificationUnavailableReason;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionModificationExperience implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<OrionModificationExperience> CREATOR = new Creator();

    @Nullable
    private final OrionFlex flexProduct;

    @NotNull
    private final String height;

    @NotNull
    private final String id;

    @NotNull
    private final String imageUrl;

    @NotNull
    private final String name;

    @Nullable
    private final OrionModificationUnavailableReason reason;

    @Nullable
    private final Showtimes showtimes;

    @Nullable
    private final OrionStandbyWait standbyWait;

    @NotNull
    private final String type;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OrionModificationExperience> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionModificationExperience createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new OrionModificationExperience(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() == 0 ? null : Showtimes.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OrionStandbyWait.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : OrionFlex.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? OrionModificationUnavailableReason.valueOf(parcel.readString()) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OrionModificationExperience[] newArray(int i) {
            return new OrionModificationExperience[i];
        }
    }

    public OrionModificationExperience(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable Showtimes showtimes, @Nullable OrionStandbyWait orionStandbyWait, @Nullable OrionFlex orionFlex, @Nullable OrionModificationUnavailableReason orionModificationUnavailableReason) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(str3, "name");
        Intrinsics.checkNotNullParameter(str4, OTUXParamsKeys.OT_UX_HEIGHT);
        Intrinsics.checkNotNullParameter(str5, "imageUrl");
        this.id = str;
        this.type = str2;
        this.name = str3;
        this.height = str4;
        this.imageUrl = str5;
        this.showtimes = showtimes;
        this.standbyWait = orionStandbyWait;
        this.flexProduct = orionFlex;
        this.reason = orionModificationUnavailableReason;
    }

    public static /* synthetic */ OrionModificationExperience copy$default(OrionModificationExperience orionModificationExperience, String str, String str2, String str3, String str4, String str5, Showtimes showtimes, OrionStandbyWait orionStandbyWait, OrionFlex orionFlex, OrionModificationUnavailableReason orionModificationUnavailableReason, int i, Object obj) {
        if ((i & 1) != 0) {
            str = orionModificationExperience.id;
        }
        if ((i & 2) != 0) {
            str2 = orionModificationExperience.type;
        }
        if ((i & 4) != 0) {
            str3 = orionModificationExperience.name;
        }
        if ((i & 8) != 0) {
            str4 = orionModificationExperience.height;
        }
        if ((i & 16) != 0) {
            str5 = orionModificationExperience.imageUrl;
        }
        if ((i & 32) != 0) {
            showtimes = orionModificationExperience.showtimes;
        }
        if ((i & 64) != 0) {
            orionStandbyWait = orionModificationExperience.standbyWait;
        }
        if ((i & 128) != 0) {
            orionFlex = orionModificationExperience.flexProduct;
        }
        if ((i & 256) != 0) {
            orionModificationUnavailableReason = orionModificationExperience.reason;
        }
        OrionFlex orionFlex2 = orionFlex;
        OrionModificationUnavailableReason orionModificationUnavailableReason2 = orionModificationUnavailableReason;
        Showtimes showtimes2 = showtimes;
        OrionStandbyWait orionStandbyWait2 = orionStandbyWait;
        String str6 = str5;
        String str7 = str3;
        return orionModificationExperience.copy(str, str2, str7, str4, str6, showtimes2, orionStandbyWait2, orionFlex2, orionModificationUnavailableReason2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getHeight() {
        return this.height;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Showtimes getShowtimes() {
        return this.showtimes;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final OrionStandbyWait getStandbyWait() {
        return this.standbyWait;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final OrionFlex getFlexProduct() {
        return this.flexProduct;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final OrionModificationUnavailableReason getReason() {
        return this.reason;
    }

    @NotNull
    public final OrionModificationExperience copy(@NotNull String id, @NotNull String type, @NotNull String name, @NotNull String height, @NotNull String imageUrl, @Nullable Showtimes showtimes, @Nullable OrionStandbyWait standbyWait, @Nullable OrionFlex flexProduct, @Nullable OrionModificationUnavailableReason reason) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, EADetailsManagerImpl.TYPE);
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(height, OTUXParamsKeys.OT_UX_HEIGHT);
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new OrionModificationExperience(id, type, name, height, imageUrl, showtimes, standbyWait, flexProduct, reason);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionModificationExperience)) {
            return false;
        }
        OrionModificationExperience orionModificationExperience = (OrionModificationExperience) other;
        return Intrinsics.areEqual(this.id, orionModificationExperience.id) && Intrinsics.areEqual(this.type, orionModificationExperience.type) && Intrinsics.areEqual(this.name, orionModificationExperience.name) && Intrinsics.areEqual(this.height, orionModificationExperience.height) && Intrinsics.areEqual(this.imageUrl, orionModificationExperience.imageUrl) && Intrinsics.areEqual(this.showtimes, orionModificationExperience.showtimes) && Intrinsics.areEqual(this.standbyWait, orionModificationExperience.standbyWait) && Intrinsics.areEqual(this.flexProduct, orionModificationExperience.flexProduct) && this.reason == orionModificationExperience.reason;
    }

    @Nullable
    public final OrionFlex getFlexProduct() {
        return this.flexProduct;
    }

    @NotNull
    public final String getHeight() {
        return this.height;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final OrionModificationUnavailableReason getReason() {
        return this.reason;
    }

    @Nullable
    public final Showtimes getShowtimes() {
        return this.showtimes;
    }

    @Nullable
    public final OrionStandbyWait getStandbyWait() {
        return this.standbyWait;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.id.hashCode() * 31) + this.type.hashCode()) * 31) + this.name.hashCode()) * 31) + this.height.hashCode()) * 31) + this.imageUrl.hashCode()) * 31;
        Showtimes showtimes = this.showtimes;
        int iHashCode2 = (iHashCode + (showtimes == null ? 0 : showtimes.hashCode())) * 31;
        OrionStandbyWait orionStandbyWait = this.standbyWait;
        int iHashCode3 = (iHashCode2 + (orionStandbyWait == null ? 0 : orionStandbyWait.hashCode())) * 31;
        OrionFlex orionFlex = this.flexProduct;
        int iHashCode4 = (iHashCode3 + (orionFlex == null ? 0 : orionFlex.hashCode())) * 31;
        OrionModificationUnavailableReason orionModificationUnavailableReason = this.reason;
        return iHashCode4 + (orionModificationUnavailableReason != null ? orionModificationUnavailableReason.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "OrionModificationExperience(id=" + this.id + ", type=" + this.type + ", name=" + this.name + ", height=" + this.height + ", imageUrl=" + this.imageUrl + ", showtimes=" + this.showtimes + ", standbyWait=" + this.standbyWait + ", flexProduct=" + this.flexProduct + ", reason=" + this.reason + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.type);
        dest.writeString(this.name);
        dest.writeString(this.height);
        dest.writeString(this.imageUrl);
        Showtimes showtimes = this.showtimes;
        if (showtimes == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            showtimes.writeToParcel(dest, flags);
        }
        OrionStandbyWait orionStandbyWait = this.standbyWait;
        if (orionStandbyWait == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionStandbyWait.writeToParcel(dest, flags);
        }
        OrionFlex orionFlex = this.flexProduct;
        if (orionFlex == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            orionFlex.writeToParcel(dest, flags);
        }
        OrionModificationUnavailableReason orionModificationUnavailableReason = this.reason;
        if (orionModificationUnavailableReason == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(orionModificationUnavailableReason.name());
        }
    }
}
