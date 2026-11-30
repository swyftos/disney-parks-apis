package com.disney.wdpro.hawkeye.domain;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.ma.support.assets.MAAssetType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u000bJ\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, d2 = {"Lcom/disney/wdpro/hawkeye/domain/HawkeyeAssignableGuests;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/domain/HawkeyeGuest;", "guests", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "imageAssets", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;)V", StringUtils.EMPTY, "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", StringUtils.EMPTY, "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "a", "()Ljava/util/List;", "Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "getImageAssets", "()Lcom/disney/wdpro/ma/support/assets/MAAssetType$MAImageAsset;", "hawkeye-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class HawkeyeAssignableGuests implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<HawkeyeAssignableGuests> CREATOR = new a();

    @NotNull
    private final List<HawkeyeGuest> guests;

    @Nullable
    private final MAAssetType.MAImageAsset imageAssets;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<HawkeyeAssignableGuests> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HawkeyeAssignableGuests createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(HawkeyeGuest.CREATOR.createFromParcel(parcel));
            }
            return new HawkeyeAssignableGuests(arrayList, parcel.readParcelable(HawkeyeAssignableGuests.class.getClassLoader()));
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final HawkeyeAssignableGuests[] newArray(int i) {
            return new HawkeyeAssignableGuests[i];
        }
    }

    public HawkeyeAssignableGuests(@NotNull List<HawkeyeGuest> list, @Nullable MAAssetType.MAImageAsset mAImageAsset) {
        Intrinsics.checkNotNullParameter(list, "guests");
        this.guests = list;
        this.imageAssets = mAImageAsset;
    }

    @NotNull
    public final List<HawkeyeGuest> a() {
        return this.guests;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HawkeyeAssignableGuests)) {
            return false;
        }
        HawkeyeAssignableGuests hawkeyeAssignableGuests = (HawkeyeAssignableGuests) other;
        return Intrinsics.areEqual(this.guests, hawkeyeAssignableGuests.guests) && Intrinsics.areEqual(this.imageAssets, hawkeyeAssignableGuests.imageAssets);
    }

    public int hashCode() {
        int iHashCode = this.guests.hashCode() * 31;
        MAAssetType.MAImageAsset mAImageAsset = this.imageAssets;
        return iHashCode + (mAImageAsset == null ? 0 : mAImageAsset.hashCode());
    }

    @NotNull
    public String toString() {
        return "HawkeyeAssignableGuests(guests=" + this.guests + ", imageAssets=" + this.imageAssets + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<HawkeyeGuest> list = this.guests;
        dest.writeInt(list.size());
        Iterator<HawkeyeGuest> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeParcelable(this.imageAssets, flags);
    }
}
