package com.disney.wdpro.hawkeye.domain;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.core.graphics.MAColorType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import xr.HawkeyeMediaTypeMenuContent;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Deprecated(message = "This won't be the representation of a guest anymore based on our contract with services.\n        |Please use either HawkeyeHubGuest or HawkeyeAssignableGuest")
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\u0001/B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010 \u001a\u0004\b\"\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010,\u001a\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "id", "name", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest$b;", "guestType", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "styleColor", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "avatar", StringUtils.EMPTY, StringUtils.EMPTY, "linkedMediaTypes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest$b;Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;Ljava/util/List;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "a", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest$b;", "getGuestType", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest$b;", "Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "getStyleColor", "()Lcom/disney/wdpro/ma/support/core/graphics/MAColorType;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "getAvatar", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "Ljava/util/List;", "getLinkedMediaTypes", "()Ljava/util/List;", "b", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeGuest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HawkeyeGuest> CREATOR = new a();

    @Nullable
    private final HawkeyeAvatar avatar;

    @NotNull
    private final b guestType;

    @NotNull
    private final String id;

    @NotNull
    private final List<Object> linkedMediaTypes;

    @NotNull
    private final String name;

    @NotNull
    private final MAColorType styleColor;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeGuest> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeGuest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            b bVarValueOf = b.valueOf(parcel.readString());
            MAColorType parcelable = parcel.readParcelable(HawkeyeGuest.class.getClassLoader());
            HawkeyeAvatar hawkeyeAvatarCreateFromParcel = parcel.readInt() == 0 ? null : HawkeyeAvatar.CREATOR.createFromParcel(parcel);
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(HawkeyeGuest.class.getClassLoader()));
            }
            return new HawkeyeGuest(string, string2, bVarValueOf, parcelable, hawkeyeAvatarCreateFromParcel, arrayList);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeGuest[] newArray(int i) {
            return new HawkeyeGuest[i];
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest$b;", StringUtils.EMPTY, "<init>", "(Ljava/lang/String;I)V", "PRIMARY", "MANAGED", HawkeyeMediaTypeMenuContent.KEY_MEDIA_LINKED, "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public enum b {
        PRIMARY,
        MANAGED,
        LINKED;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        @NotNull
        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    public HawkeyeGuest(@NotNull String str, @NotNull String str2, @NotNull b bVar, @NotNull MAColorType mAColorType, @Nullable HawkeyeAvatar hawkeyeAvatar, @NotNull List<Object> list) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(bVar, "guestType");
        Intrinsics.checkNotNullParameter(mAColorType, "styleColor");
        Intrinsics.checkNotNullParameter(list, "linkedMediaTypes");
        this.id = str;
        this.name = str2;
        this.guestType = bVar;
        this.styleColor = mAColorType;
        this.avatar = hawkeyeAvatar;
        this.linkedMediaTypes = list;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeGuest)) {
            return false;
        }
        HawkeyeGuest hawkeyeGuest = (HawkeyeGuest) other;
        return Intrinsics.areEqual(this.id, hawkeyeGuest.id) && Intrinsics.areEqual(this.name, hawkeyeGuest.name) && this.guestType == hawkeyeGuest.guestType && Intrinsics.areEqual(this.styleColor, hawkeyeGuest.styleColor) && Intrinsics.areEqual(this.avatar, hawkeyeGuest.avatar) && Intrinsics.areEqual(this.linkedMediaTypes, hawkeyeGuest.linkedMediaTypes);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.guestType.hashCode()) * 31) + this.styleColor.hashCode()) * 31;
        HawkeyeAvatar hawkeyeAvatar = this.avatar;
        return ((iHashCode + (hawkeyeAvatar == null ? 0 : hawkeyeAvatar.hashCode())) * 31) + this.linkedMediaTypes.hashCode();
    }

    @NotNull
    public String toString() {
        return "HawkeyeGuest(id=" + this.id + ", name=" + this.name + ", guestType=" + this.guestType + ", styleColor=" + this.styleColor + ", avatar=" + this.avatar + ", linkedMediaTypes=" + this.linkedMediaTypes + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.guestType.name());
        dest.writeParcelable(this.styleColor, flags);
        HawkeyeAvatar hawkeyeAvatar = this.avatar;
        if (hawkeyeAvatar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            hawkeyeAvatar.writeToParcel(dest, flags);
        }
        List<Object> list = this.linkedMediaTypes;
        dest.writeInt(list.size());
        Iterator<Object> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable((Parcelable) it.next(), flags);
        }
    }
}
