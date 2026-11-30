package com.disney.wdpro.hawkeye.domain.products.model;

import android.os.Parcel;
import android.os.Parcelable;
import bs.c;
import com.disney.wdpro.hawkeye.domain.HawkeyeVid;
import com.disney.wdpro.hawkeye.domain.guest.model.HawkeyeGuestProduct;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import fp.Breadcrumb;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0087\b\u0018\u00002\u00020\u0001:\u0004<=>?BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b!\u0010\u0018J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00102\u001a\u0004\b3\u00104R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00105\u001a\u0004\b6\u00107R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b8\u0010 R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u00109\u001a\u0004\b:\u0010;¨\u0006@"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "xBandId", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "vid", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductStatus;", "status", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductImageAsset;", "magicBandPlusAsset", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "associateGuest", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "mediaType", "name", "Ljava/time/LocalDateTime;", "linkedDate", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductStatus;Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductImageAsset;Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;Ljava/lang/String;Ljava/time/LocalDateTime;)V", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "f", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "d", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeVid;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductStatus;", "c", "()Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductStatus;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductImageAsset;", "b", "()Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductImageAsset;", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "a", "()Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "getMediaType", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "getName", "Ljava/time/LocalDateTime;", "getLinkedDate", "()Ljava/time/LocalDateTime;", "HawkeyeProductStatus", "HawkeyeProductImageAsset", "HawkeyeProductAssociatedGuest", "HawkeyeProductTicketType", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeProduct implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HawkeyeProduct> CREATOR = new a();

    @Nullable
    private final HawkeyeProductAssociatedGuest associateGuest;

    @Nullable
    private final LocalDateTime linkedDate;

    @NotNull
    private final HawkeyeProductImageAsset magicBandPlusAsset;

    @NotNull
    private final HawkeyeGuestProduct.b mediaType;

    @NotNull
    private final String name;

    @NotNull
    private final HawkeyeProductStatus status;

    @NotNull
    private final HawkeyeVid vid;

    @NotNull
    private final String xBandId;

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001a\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001c\u001a\u0004\b%\u0010\u0016¨\u0006&"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductAssociatedGuest;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "id", "displayName", StringUtils.EMPTY, "primary", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductTicketType;", "ticketType", "ticketName", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductTicketType;Ljava/lang/String;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "Z", "getPrimary", "()Z", "Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductTicketType;", "c", "()Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductTicketType;", "getTicketName", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeProductAssociatedGuest implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<HawkeyeProductAssociatedGuest> CREATOR = new a();

        @NotNull
        private final String displayName;

        @NotNull
        private final String id;
        private final boolean primary;

        @NotNull
        private final String ticketName;

        @NotNull
        private final HawkeyeProductTicketType ticketType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeProductAssociatedGuest> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeProductAssociatedGuest createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeProductAssociatedGuest(parcel.readString(), parcel.readString(), parcel.readInt() != 0, HawkeyeProductTicketType.CREATOR.createFromParcel(parcel), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeProductAssociatedGuest[] newArray(int i) {
                return new HawkeyeProductAssociatedGuest[i];
            }
        }

        public HawkeyeProductAssociatedGuest(@NotNull String str, @NotNull String str2, boolean z, @NotNull HawkeyeProductTicketType hawkeyeProductTicketType, @NotNull String str3) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "displayName");
            Intrinsics.checkNotNullParameter(hawkeyeProductTicketType, "ticketType");
            Intrinsics.checkNotNullParameter(str3, "ticketName");
            this.id = str;
            this.displayName = str2;
            this.primary = z;
            this.ticketType = hawkeyeProductTicketType;
            this.ticketName = str3;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final HawkeyeProductTicketType getTicketType() {
            return this.ticketType;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeProductAssociatedGuest)) {
                return false;
            }
            HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = (HawkeyeProductAssociatedGuest) other;
            return Intrinsics.areEqual(this.id, hawkeyeProductAssociatedGuest.id) && Intrinsics.areEqual(this.displayName, hawkeyeProductAssociatedGuest.displayName) && this.primary == hawkeyeProductAssociatedGuest.primary && this.ticketType == hawkeyeProductAssociatedGuest.ticketType && Intrinsics.areEqual(this.ticketName, hawkeyeProductAssociatedGuest.ticketName);
        }

        public int hashCode() {
            return (((((((this.id.hashCode() * 31) + this.displayName.hashCode()) * 31) + Boolean.hashCode(this.primary)) * 31) + this.ticketType.hashCode()) * 31) + this.ticketName.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeProductAssociatedGuest(id=" + this.id + ", displayName=" + this.displayName + ", primary=" + this.primary + ", ticketType=" + this.ticketType + ", ticketName=" + this.ticketName + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.id);
            dest.writeString(this.displayName);
            dest.writeInt(this.primary ? 1 : 0);
            this.ticketType.writeToParcel(dest, flags);
            dest.writeString(this.ticketName);
        }
    }

    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductImageAsset;", "Landroid/os/Parcelable;", StringUtils.EMPTY, Breadcrumb.ERROR_DESCRIPTION_KEY, "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mbpAsset", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "a", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class HawkeyeProductImageAsset implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<HawkeyeProductImageAsset> CREATOR = new a();

        @NotNull
        private final String description;

        @NotNull
        private final MAAssetType mbpAsset;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeProductImageAsset> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeProductImageAsset createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new HawkeyeProductImageAsset(parcel.readString(), parcel.readParcelable(HawkeyeProductImageAsset.class.getClassLoader()));
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeProductImageAsset[] newArray(int i) {
                return new HawkeyeProductImageAsset[i];
            }
        }

        public HawkeyeProductImageAsset(@NotNull String str, @NotNull MAAssetType mAAssetType) {
            Intrinsics.checkNotNullParameter(str, Breadcrumb.ERROR_DESCRIPTION_KEY);
            Intrinsics.checkNotNullParameter(mAAssetType, "mbpAsset");
            this.description = str;
            this.mbpAsset = mAAssetType;
        }

        @NotNull
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final MAAssetType getMbpAsset() {
            return this.mbpAsset;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HawkeyeProductImageAsset)) {
                return false;
            }
            HawkeyeProductImageAsset hawkeyeProductImageAsset = (HawkeyeProductImageAsset) other;
            return Intrinsics.areEqual(this.description, hawkeyeProductImageAsset.description) && Intrinsics.areEqual(this.mbpAsset, hawkeyeProductImageAsset.mbpAsset);
        }

        public int hashCode() {
            return (this.description.hashCode() * 31) + this.mbpAsset.hashCode();
        }

        @NotNull
        public String toString() {
            return "HawkeyeProductImageAsset(description=" + this.description + ", mbpAsset=" + this.mbpAsset + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.description);
            dest.writeParcelable(this.mbpAsset, flags);
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductStatus;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "Lbs/c;", "toHawkeyeMediaTypeStatus", "()Lbs/c;", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "ACTIVE", "INACTIVE", "LOST_OR_STOLEN", "UNKNOWN", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum HawkeyeProductStatus implements Parcelable {
        ACTIVE,
        INACTIVE,
        LOST_OR_STOLEN,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static final Parcelable.Creator<HawkeyeProductStatus> CREATOR = new a();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeProductStatus> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeProductStatus createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return HawkeyeProductStatus.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeProductStatus[] newArray(int i) {
                return new HawkeyeProductStatus[i];
            }
        }

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final /* synthetic */ class b {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[HawkeyeProductStatus.values().length];
                try {
                    iArr[HawkeyeProductStatus.ACTIVE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HawkeyeProductStatus.INACTIVE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[HawkeyeProductStatus.LOST_OR_STOLEN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[HawkeyeProductStatus.UNKNOWN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        @NotNull
        public static EnumEntries<HawkeyeProductStatus> getEntries() {
            return $ENTRIES;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @NotNull
        public final c toHawkeyeMediaTypeStatus() throws NoWhenBranchMatchedException {
            int i = b.$EnumSwitchMapping$0[ordinal()];
            if (i == 1) {
                return c.ACTIVATED;
            }
            if (i == 2) {
                return c.DEACTIVATED;
            }
            if (i == 3) {
                return c.LOST_STOLEN;
            }
            if (i == 4) {
                return c.UNKNOWN;
            }
            throw new NoWhenBranchMatchedException();
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(name());
        }
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000bj\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\u0011"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/products/model/HawkeyeProduct$HawkeyeProductTicketType;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "TICKET", "PASS", "SPECIAL_EVENT", "OTHER", "UNKNOWN", "describeContents", StringUtils.EMPTY, "writeToParcel", StringUtils.EMPTY, "dest", "Landroid/os/Parcel;", "flags", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum HawkeyeProductTicketType implements Parcelable {
        TICKET,
        PASS,
        SPECIAL_EVENT,
        OTHER,
        UNKNOWN;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static final Parcelable.Creator<HawkeyeProductTicketType> CREATOR = new a();

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<HawkeyeProductTicketType> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final HawkeyeProductTicketType createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return HawkeyeProductTicketType.valueOf(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final HawkeyeProductTicketType[] newArray(int i) {
                return new HawkeyeProductTicketType[i];
            }
        }

        @NotNull
        public static EnumEntries<HawkeyeProductTicketType> getEntries() {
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

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeProduct> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeProduct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeProduct(parcel.readString(), HawkeyeVid.CREATOR.createFromParcel(parcel), HawkeyeProductStatus.CREATOR.createFromParcel(parcel), HawkeyeProductImageAsset.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : HawkeyeProductAssociatedGuest.CREATOR.createFromParcel(parcel), HawkeyeGuestProduct.b.valueOf(parcel.readString()), parcel.readString(), (LocalDateTime) parcel.readSerializable());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeProduct[] newArray(int i) {
            return new HawkeyeProduct[i];
        }
    }

    public HawkeyeProduct(@NotNull String str, @NotNull HawkeyeVid hawkeyeVid, @NotNull HawkeyeProductStatus hawkeyeProductStatus, @NotNull HawkeyeProductImageAsset hawkeyeProductImageAsset, @Nullable HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest, @NotNull HawkeyeGuestProduct.b bVar, @NotNull String str2, @Nullable LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(str, "xBandId");
        Intrinsics.checkNotNullParameter(hawkeyeVid, "vid");
        Intrinsics.checkNotNullParameter(hawkeyeProductStatus, "status");
        Intrinsics.checkNotNullParameter(hawkeyeProductImageAsset, "magicBandPlusAsset");
        Intrinsics.checkNotNullParameter(bVar, "mediaType");
        Intrinsics.checkNotNullParameter(str2, "name");
        this.xBandId = str;
        this.vid = hawkeyeVid;
        this.status = hawkeyeProductStatus;
        this.magicBandPlusAsset = hawkeyeProductImageAsset;
        this.associateGuest = hawkeyeProductAssociatedGuest;
        this.mediaType = bVar;
        this.name = str2;
        this.linkedDate = localDateTime;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeProductAssociatedGuest getAssociateGuest() {
        return this.associateGuest;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final HawkeyeProductImageAsset getMagicBandPlusAsset() {
        return this.magicBandPlusAsset;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final HawkeyeProductStatus getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: d, reason: from getter */
    public final HawkeyeVid getVid() {
        return this.vid;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getXBandId() {
        return this.xBandId;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeProduct)) {
            return false;
        }
        HawkeyeProduct hawkeyeProduct = (HawkeyeProduct) other;
        return Intrinsics.areEqual(this.xBandId, hawkeyeProduct.xBandId) && Intrinsics.areEqual(this.vid, hawkeyeProduct.vid) && this.status == hawkeyeProduct.status && Intrinsics.areEqual(this.magicBandPlusAsset, hawkeyeProduct.magicBandPlusAsset) && Intrinsics.areEqual(this.associateGuest, hawkeyeProduct.associateGuest) && this.mediaType == hawkeyeProduct.mediaType && Intrinsics.areEqual(this.name, hawkeyeProduct.name) && Intrinsics.areEqual(this.linkedDate, hawkeyeProduct.linkedDate);
    }

    @NotNull
    public final HawkeyeGuestProduct f() {
        return new HawkeyeGuestProduct(this.vid.getValue(), this.vid.getDisplay(), this.name, this.magicBandPlusAsset.getMbpAsset(), this.linkedDate, this.status.toHawkeyeMediaTypeStatus(), this.mediaType, this.xBandId);
    }

    public int hashCode() {
        int iHashCode = ((((((this.xBandId.hashCode() * 31) + this.vid.hashCode()) * 31) + this.status.hashCode()) * 31) + this.magicBandPlusAsset.hashCode()) * 31;
        HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = this.associateGuest;
        int iHashCode2 = (((((iHashCode + (hawkeyeProductAssociatedGuest == null ? 0 : hawkeyeProductAssociatedGuest.hashCode())) * 31) + this.mediaType.hashCode()) * 31) + this.name.hashCode()) * 31;
        LocalDateTime localDateTime = this.linkedDate;
        return iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "HawkeyeProduct(xBandId=" + this.xBandId + ", vid=" + this.vid + ", status=" + this.status + ", magicBandPlusAsset=" + this.magicBandPlusAsset + ", associateGuest=" + this.associateGuest + ", mediaType=" + this.mediaType + ", name=" + this.name + ", linkedDate=" + this.linkedDate + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.xBandId);
        this.vid.writeToParcel(dest, flags);
        this.status.writeToParcel(dest, flags);
        this.magicBandPlusAsset.writeToParcel(dest, flags);
        HawkeyeProductAssociatedGuest hawkeyeProductAssociatedGuest = this.associateGuest;
        if (hawkeyeProductAssociatedGuest == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            hawkeyeProductAssociatedGuest.writeToParcel(dest, flags);
        }
        dest.writeString(this.mediaType.name());
        dest.writeString(this.name);
        dest.writeSerializable(this.linkedDate);
    }
}
