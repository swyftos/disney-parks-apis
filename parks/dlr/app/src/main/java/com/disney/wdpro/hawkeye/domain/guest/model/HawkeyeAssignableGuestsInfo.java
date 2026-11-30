package com.disney.wdpro.hawkeye.domain.guest.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.friendsservices.model.Profile;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0003!\u001f\"B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "guests", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "mbpImage", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/assets/MAAssetType;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "b", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", Profile.FIRST_NAME, "c", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeAssignableGuestsInfo implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HawkeyeAssignableGuestsInfo> CREATOR = new a();

    @NotNull
    private final List<Guest> guests;

    @Nullable
    private final MAAssetType mbpImage;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0011J\u001a\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b!\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b%\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u001f\u001a\u0004\b,\u0010\u0019¨\u0006-"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$Guest;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "id", "characterId", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "avatar", "displayName", StringUtils.EMPTY, "isPrimary", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$c;", "ticketType", "ticketName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/ma/support/assets/MAAssetType;Ljava/lang/String;ZLcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$c;Ljava/lang/String;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "a", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType;", "c", "Z", "g", "()Z", "Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$c;", "f", "()Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$c;", "e", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final /* data */ class Guest implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<Guest> CREATOR = new a();

        @Nullable
        private final MAAssetType avatar;

        @NotNull
        private final String characterId;

        @NotNull
        private final String displayName;

        @NotNull
        private final String id;
        private final boolean isPrimary;

        @NotNull
        private final String ticketName;

        @NotNull
        private final c ticketType;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        public static final class a implements Parcelable.Creator<Guest> {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Guest createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new Guest(parcel.readString(), parcel.readString(), parcel.readParcelable(Guest.class.getClassLoader()), parcel.readString(), parcel.readInt() != 0, c.valueOf(parcel.readString()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Guest[] newArray(int i) {
                return new Guest[i];
            }
        }

        public Guest(@NotNull String str, @NotNull String str2, @Nullable MAAssetType mAAssetType, @NotNull String str3, boolean z, @NotNull c cVar, @NotNull String str4) {
            Intrinsics.checkNotNullParameter(str, "id");
            Intrinsics.checkNotNullParameter(str2, "characterId");
            Intrinsics.checkNotNullParameter(str3, "displayName");
            Intrinsics.checkNotNullParameter(cVar, "ticketType");
            Intrinsics.checkNotNullParameter(str4, "ticketName");
            this.id = str;
            this.characterId = str2;
            this.avatar = mAAssetType;
            this.displayName = str3;
            this.isPrimary = z;
            this.ticketType = cVar;
            this.ticketName = str4;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final MAAssetType getAvatar() {
            return this.avatar;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getCharacterId() {
            return this.characterId;
        }

        @NotNull
        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        @NotNull
        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @NotNull
        /* JADX INFO: renamed from: e, reason: from getter */
        public final String getTicketName() {
            return this.ticketName;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Guest)) {
                return false;
            }
            Guest guest = (Guest) other;
            return Intrinsics.areEqual(this.id, guest.id) && Intrinsics.areEqual(this.characterId, guest.characterId) && Intrinsics.areEqual(this.avatar, guest.avatar) && Intrinsics.areEqual(this.displayName, guest.displayName) && this.isPrimary == guest.isPrimary && this.ticketType == guest.ticketType && Intrinsics.areEqual(this.ticketName, guest.ticketName);
        }

        @NotNull
        /* JADX INFO: renamed from: f, reason: from getter */
        public final c getTicketType() {
            return this.ticketType;
        }

        /* JADX INFO: renamed from: g, reason: from getter */
        public final boolean getIsPrimary() {
            return this.isPrimary;
        }

        public int hashCode() {
            int iHashCode = ((this.id.hashCode() * 31) + this.characterId.hashCode()) * 31;
            MAAssetType mAAssetType = this.avatar;
            return ((((((((iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode())) * 31) + this.displayName.hashCode()) * 31) + Boolean.hashCode(this.isPrimary)) * 31) + this.ticketType.hashCode()) * 31) + this.ticketName.hashCode();
        }

        @NotNull
        public String toString() {
            return "Guest(id=" + this.id + ", characterId=" + this.characterId + ", avatar=" + this.avatar + ", displayName=" + this.displayName + ", isPrimary=" + this.isPrimary + ", ticketType=" + this.ticketType + ", ticketName=" + this.ticketName + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(@NotNull Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.id);
            dest.writeString(this.characterId);
            dest.writeParcelable(this.avatar, flags);
            dest.writeString(this.displayName);
            dest.writeInt(this.isPrimary ? 1 : 0);
            dest.writeString(this.ticketType.name());
            dest.writeString(this.ticketName);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeAssignableGuestsInfo> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeAssignableGuestsInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(Guest.CREATOR.createFromParcel(parcel));
            }
            return new HawkeyeAssignableGuestsInfo(arrayList, parcel.readParcelable(HawkeyeAssignableGuestsInfo.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeAssignableGuestsInfo[] newArray(int i) {
            return new HawkeyeAssignableGuestsInfo[i];
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$b;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "BAND_PLUS", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        BAND_PLUS;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/guest/model/HawkeyeAssignableGuestsInfo$c;", StringUtils.EMPTY, StringUtils.EMPTY, "assetCacheId", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Ljava/lang/String;", "getAssetCacheId", "()Ljava/lang/String;", "setAssetCacheId", "(Ljava/lang/String;)V", "TICKET", "PASS", "SPECIAL_EVENT", "OTHER", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum c {
        TICKET("ticketIconAlt"),
        PASS("passIconAlt"),
        SPECIAL_EVENT("specialEventIconAlt"),
        OTHER(StringUtils.EMPTY);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        private String assetCacheId;

        c(String str) {
            this.assetCacheId = str;
        }

        @NotNull
        public static EnumEntries<c> getEntries() {
            return $ENTRIES;
        }

        @NotNull
        public final String getAssetCacheId() {
            return this.assetCacheId;
        }

        public final void setAssetCacheId(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.assetCacheId = str;
        }
    }

    public HawkeyeAssignableGuestsInfo(@NotNull List<Guest> list, @Nullable MAAssetType mAAssetType) {
        Intrinsics.checkNotNullParameter(list, "guests");
        this.guests = list;
        this.mbpImage = mAAssetType;
    }

    @NotNull
    public final List<Guest> a() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final MAAssetType getMbpImage() {
        return this.mbpImage;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeAssignableGuestsInfo)) {
            return false;
        }
        HawkeyeAssignableGuestsInfo hawkeyeAssignableGuestsInfo = (HawkeyeAssignableGuestsInfo) other;
        return Intrinsics.areEqual(this.guests, hawkeyeAssignableGuestsInfo.guests) && Intrinsics.areEqual(this.mbpImage, hawkeyeAssignableGuestsInfo.mbpImage);
    }

    public int hashCode() {
        int iHashCode = this.guests.hashCode() * 31;
        MAAssetType mAAssetType = this.mbpImage;
        return iHashCode + (mAAssetType == null ? 0 : mAAssetType.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeAssignableGuestsInfo(guests=" + this.guests + ", mbpImage=" + this.mbpImage + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<Guest> list = this.guests;
        dest.writeInt(list.size());
        Iterator<Guest> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeParcelable(this.mbpImage, flags);
    }
}
