package com.disney.wdpro.fnb.commons.compose.ui.components.location;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b$\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010\u000e¨\u0006'"}, d2 = {"Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryModel;", "Landroid/os/Parcelable;", StringUtils.EMPTY, "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStory;", "mediaStory", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryError;", "error", StringUtils.EMPTY, "locationId", StringUtils.EMPTY, "durationInSeconds", "<init>", "(Ljava/util/List;Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryError;Ljava/lang/String;I)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", StringUtils.EMPTY, "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "d", "()Ljava/util/List;", "Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryError;", "b", "()Lcom/disney/wdpro/fnb/commons/compose/ui/components/location/LocationMediaStoryError;", "Ljava/lang/String;", "c", "I", "a", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationMediaStoryModel implements Parcelable {
    private final int durationInSeconds;

    @NotNull
    private final LocationMediaStoryError error;

    @NotNull
    private final String locationId;

    @NotNull
    private final List<LocationMediaStory> mediaStory;

    @NotNull
    public static final Parcelable.Creator<LocationMediaStoryModel> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<LocationMediaStoryModel> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LocationMediaStoryModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(LocationMediaStory.CREATOR.createFromParcel(parcel));
            }
            return new LocationMediaStoryModel(arrayList, LocationMediaStoryError.CREATOR.createFromParcel(parcel), parcel.readString(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LocationMediaStoryModel[] newArray(int i) {
            return new LocationMediaStoryModel[i];
        }
    }

    public LocationMediaStoryModel(@NotNull List<LocationMediaStory> list, @NotNull LocationMediaStoryError locationMediaStoryError, @NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(list, "mediaStory");
        Intrinsics.checkNotNullParameter(locationMediaStoryError, "error");
        Intrinsics.checkNotNullParameter(str, "locationId");
        this.mediaStory = list;
        this.error = locationMediaStoryError;
        this.locationId = str;
        this.durationInSeconds = i;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getDurationInSeconds() {
        return this.durationInSeconds;
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final LocationMediaStoryError getError() {
        return this.error;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getLocationId() {
        return this.locationId;
    }

    @NotNull
    public final List<LocationMediaStory> d() {
        return this.mediaStory;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationMediaStoryModel)) {
            return false;
        }
        LocationMediaStoryModel locationMediaStoryModel = (LocationMediaStoryModel) other;
        return Intrinsics.areEqual(this.mediaStory, locationMediaStoryModel.mediaStory) && Intrinsics.areEqual(this.error, locationMediaStoryModel.error) && Intrinsics.areEqual(this.locationId, locationMediaStoryModel.locationId) && this.durationInSeconds == locationMediaStoryModel.durationInSeconds;
    }

    public int hashCode() {
        return (((((this.mediaStory.hashCode() * 31) + this.error.hashCode()) * 31) + this.locationId.hashCode()) * 31) + Integer.hashCode(this.durationInSeconds);
    }

    @NotNull
    public String toString() {
        return "LocationMediaStoryModel(mediaStory=" + this.mediaStory + ", error=" + this.error + ", locationId=" + this.locationId + ", durationInSeconds=" + this.durationInSeconds + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<LocationMediaStory> list = this.mediaStory;
        dest.writeInt(list.size());
        Iterator<LocationMediaStory> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        this.error.writeToParcel(dest, flags);
        dest.writeString(this.locationId);
        dest.writeInt(this.durationInSeconds);
    }
}
