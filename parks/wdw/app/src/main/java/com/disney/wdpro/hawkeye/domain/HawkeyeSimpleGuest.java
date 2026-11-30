package com.disney.wdpro.hawkeye.domain;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.apcommerce.PassesResourceConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000e¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u0010J\u001a\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001e\u001a\u0004\b \u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeSimpleGuest;", "Landroid/os/Parcelable;", "", "id", PassesResourceConstants.AffiliationConstants.NAME, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest$b;", "guestType", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "avatar", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest$b;Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;)V", "", "d", "()Z", "", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "b", "c", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest$b;", "getGuestType", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest$b;", "Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "a", "()Lcom/disney/wdpro/hawkeye/domain/HawkeyeAvatar;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeSimpleGuest implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HawkeyeSimpleGuest> CREATOR = new a();

    @Nullable
    private final HawkeyeAvatar avatar;

    @NotNull
    private final HawkeyeGuest.b guestType;

    @NotNull
    private final String id;

    @NotNull
    private final String name;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeSimpleGuest> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeSimpleGuest createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new HawkeyeSimpleGuest(parcel.readString(), parcel.readString(), HawkeyeGuest.b.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : HawkeyeAvatar.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeSimpleGuest[] newArray(int i) {
            return new HawkeyeSimpleGuest[i];
        }
    }

    public HawkeyeSimpleGuest(@NotNull String str, @NotNull String str2, @NotNull HawkeyeGuest.b bVar, @Nullable HawkeyeAvatar hawkeyeAvatar) {
        Intrinsics.checkNotNullParameter(str, "id");
        Intrinsics.checkNotNullParameter(str2, PassesResourceConstants.AffiliationConstants.NAME);
        Intrinsics.checkNotNullParameter(bVar, "guestType");
        this.id = str;
        this.name = str2;
        this.guestType = bVar;
        this.avatar = hawkeyeAvatar;
    }

    @Nullable
    /* JADX INFO: renamed from: a, reason: from getter */
    public final HawkeyeAvatar getAvatar() {
        return this.avatar;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final boolean d() {
        return this.guestType == HawkeyeGuest.b.PRIMARY;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeSimpleGuest)) {
            return false;
        }
        HawkeyeSimpleGuest hawkeyeSimpleGuest = (HawkeyeSimpleGuest) other;
        return Intrinsics.areEqual(this.id, hawkeyeSimpleGuest.id) && Intrinsics.areEqual(this.name, hawkeyeSimpleGuest.name) && this.guestType == hawkeyeSimpleGuest.guestType && Intrinsics.areEqual(this.avatar, hawkeyeSimpleGuest.avatar);
    }

    public int hashCode() {
        int iHashCode = ((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.guestType.hashCode()) * 31;
        HawkeyeAvatar hawkeyeAvatar = this.avatar;
        return iHashCode + (hawkeyeAvatar == null ? 0 : hawkeyeAvatar.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeSimpleGuest(id=" + this.id + ", name=" + this.name + ", guestType=" + this.guestType + ", avatar=" + this.avatar + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.id);
        dest.writeString(this.name);
        dest.writeString(this.guestType.name());
        HawkeyeAvatar hawkeyeAvatar = this.avatar;
        if (hawkeyeAvatar == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            hawkeyeAvatar.writeToParcel(dest, flags);
        }
    }
}
