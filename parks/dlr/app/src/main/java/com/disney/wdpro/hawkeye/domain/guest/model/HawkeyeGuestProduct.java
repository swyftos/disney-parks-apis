package com.disney.wdpro.hawkeye.domain.guest.model;

import android.os.Parcel;
import android.os.Parcelable;
import bs.c;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0001#BK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0013J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\"\u001a\u0004\b$\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b%\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b2\u0010\u001b¨\u00063"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "id", "displayId", "name", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "image", "Ljava/time/LocalDateTime;", "linkedDate", "Lbs/c;", "status", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "mediaType", "xbandId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/time/LocalDateTime;Lbs/c;Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;Ljava/lang/String;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "a", "f", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "Ljava/time/LocalDateTime;", "d", "()Ljava/time/LocalDateTime;", "Lbs/c;", "g", "()Lbs/c;", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "e", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", "h", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeGuestProduct implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HawkeyeGuestProduct> CREATOR = new a();

    @NotNull
    private final String displayId;

    @NotNull
    private final String id;

    @Nullable
    private final MAAssetType image;

    @Nullable
    private final LocalDateTime linkedDate;

    @NotNull
    private final b mediaType;

    @NotNull
    private final String name;

    @NotNull
    private final c status;

    @NotNull
    private final String xbandId;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeGuestProduct> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeGuestProduct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeGuestProduct(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readParcelable(HawkeyeGuestProduct.class.getClassLoader()), (LocalDateTime) parcel.readSerializable(), c.valueOf(parcel.readString()), b.valueOf(parcel.readString()), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeGuestProduct[] newArray(int i) {
            return new HawkeyeGuestProduct[i];
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeGuestProduct$b;", StringUtils.EMPTY, StringUtils.EMPTY, "value", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "MAGIC_BAND", "MAGIC_BAND_PLUS", "ADMISSION_CARD", "MAIN_ENTRANCE_PASS", "UNKNOWN", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        MAGIC_BAND("BAND"),
        MAGIC_BAND_PLUS("BAND_PLUS"),
        ADMISSION_CARD("CARD"),
        MAIN_ENTRANCE_PASS("CAST_CARD"),
        UNKNOWN(StringUtils.EMPTY);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private final String value;

        b(String str) {
            this.value = str;
        }

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }
    }

    public HawkeyeGuestProduct(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable MAAssetType mAAssetType, @Nullable LocalDateTime localDateTime, @NotNull c cVar, @NotNull b bVar, @NotNull String str4) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "displayId");
        Intrinsics.checkNotNullParameter(str3, "name");
        Intrinsics.checkNotNullParameter(cVar, "status");
        Intrinsics.checkNotNullParameter(bVar, "mediaType");
        Intrinsics.checkNotNullParameter(str4, "xbandId");
        this.id = str;
        this.displayId = str2;
        this.name = str3;
        this.image = mAAssetType;
        this.linkedDate = localDateTime;
        this.status = cVar;
        this.mediaType = bVar;
        this.xbandId = str4;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDisplayId() {
        return this.displayId;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final MAAssetType getImage() {
        return this.image;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final LocalDateTime getLinkedDate() {
        return this.linkedDate;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final b getMediaType() {
        return this.mediaType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeGuestProduct)) {
            return false;
        }
        HawkeyeGuestProduct hawkeyeGuestProduct = (HawkeyeGuestProduct) other;
        return Intrinsics.areEqual(this.id, hawkeyeGuestProduct.id) && Intrinsics.areEqual(this.displayId, hawkeyeGuestProduct.displayId) && Intrinsics.areEqual(this.name, hawkeyeGuestProduct.name) && Intrinsics.areEqual(this.image, hawkeyeGuestProduct.image) && Intrinsics.areEqual(this.linkedDate, hawkeyeGuestProduct.linkedDate) && this.status == hawkeyeGuestProduct.status && this.mediaType == hawkeyeGuestProduct.mediaType && Intrinsics.areEqual(this.xbandId, hawkeyeGuestProduct.xbandId);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final c getStatus() {
        return this.status;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getXbandId() {
        return this.xbandId;
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.displayId.hashCode()) * 31) + this.name.hashCode()) * 31;
        MAAssetType mAAssetType = this.image;
        int iHashCode2 = (iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31;
        LocalDateTime localDateTime = this.linkedDate;
        return ((((((iHashCode2 + (localDateTime != null ? localDateTime.hashCode() : 0)) * 31) + this.status.hashCode()) * 31) + this.mediaType.hashCode()) * 31) + this.xbandId.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeGuestProduct(id=" + this.id + ", displayId=" + this.displayId + ", name=" + this.name + ", image=" + this.image + ", linkedDate=" + this.linkedDate + ", status=" + this.status + ", mediaType=" + this.mediaType + ", xbandId=" + this.xbandId + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.displayId);
        dest.writeString(this.name);
        dest.writeParcelable(this.image, flags);
        dest.writeSerializable(this.linkedDate);
        dest.writeString(this.status.name());
        dest.writeString(this.mediaType.name());
        dest.writeString(this.xbandId);
    }
}
