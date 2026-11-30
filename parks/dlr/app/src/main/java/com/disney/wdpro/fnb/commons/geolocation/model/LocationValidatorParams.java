package com.disney.wdpro.fnb.commons.geolocation.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.disney.wdpro.fnb.commons.analytics.FnbCommonsAnalyticsModel;
import cq.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B\u0091\u0001\b\u0007\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\f\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\b¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b!\u0010\u0018J\u001a\u0010$\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010+R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b,\u0010+R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010-\u001a\u0004\b.\u0010\u0018R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010/\u001a\u0004\b0\u0010 R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u00101\u001a\u0004\b2\u00103R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u00104\u001a\u0004\b5\u00106R\u001f\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010)\u001a\u0004\b7\u0010+R\u0017\u0010\u0012\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010-\u001a\u0004\b8\u0010\u0018R\u0017\u0010\u0013\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\b9\u00103R\u0017\u0010\u0014\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b:\u00103¨\u0006;"}, d2 = {"Lcom/disney/wdpro/fnb/commons/geolocation/model/LocationValidatorParams;", "Landroid/os/Parcelable;", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "coordinatesOverride", StringUtils.EMPTY, "listOfCoordinates", "Lcom/disney/wdpro/fnb/commons/geolocation/model/ContentModel;", "contentOverride", StringUtils.EMPTY, "distanceInMeter", StringUtils.EMPTY, "snowBallHeaderText", StringUtils.EMPTY, "showDismissIcon", "Lcq/c;", "launchType", "Lcom/disney/wdpro/fnb/commons/analytics/FnbCommonsAnalyticsModel;", "analyticsModel", "requestCode", "transparentActivity", "loadingInvisible", "<init>", "(Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;Ljava/util/List;Ljava/util/List;ILjava/lang/String;ZLcq/c;Ljava/util/List;IZZ)V", "describeContents", "()I", "Landroid/os/Parcel;", "dest", "flags", StringUtils.EMPTY, "writeToParcel", "(Landroid/os/Parcel;I)V", "toString", "()Ljava/lang/String;", "hashCode", StringUtils.EMPTY, "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "c", "()Lcom/disney/wdpro/fnb/commons/geolocation/model/Coordinates;", "Ljava/util/List;", "f", "()Ljava/util/List;", "b", "I", "d", "Ljava/lang/String;", "j", "Z", "i", "()Z", "Lcq/c;", "e", "()Lcq/c;", "a", "h", "k", "g", "android-fnb-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class LocationValidatorParams implements Parcelable {

    @Nullable
    private final List<FnbCommonsAnalyticsModel> analyticsModel;

    @NotNull
    private final List<ContentModel> contentOverride;

    @Nullable
    private final Coordinates coordinatesOverride;
    private final int distanceInMeter;

    @NotNull
    private final c launchType;

    @Nullable
    private final List<Coordinates> listOfCoordinates;
    private final boolean loadingInvisible;
    private final int requestCode;
    private final boolean showDismissIcon;

    @Nullable
    private final String snowBallHeaderText;
    private final boolean transparentActivity;

    @NotNull
    public static final Parcelable.Creator<LocationValidatorParams> CREATOR = new a();
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class a implements Parcelable.Creator<LocationValidatorParams> {
        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LocationValidatorParams createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Coordinates coordinatesCreateFromParcel = parcel.readInt() == 0 ? null : Coordinates.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(Coordinates.CREATOR.createFromParcel(parcel));
                }
            }
            int i3 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i3);
            for (int i4 = 0; i4 != i3; i4++) {
                arrayList3.add(ContentModel.CREATOR.createFromParcel(parcel));
            }
            int i5 = parcel.readInt();
            String string = parcel.readString();
            boolean z = true;
            if (parcel.readInt() == 0) {
                z = false;
            }
            c cVarValueOf = c.valueOf(parcel.readString());
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i6 = parcel.readInt();
                arrayList2 = new ArrayList(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    arrayList2.add(FnbCommonsAnalyticsModel.CREATOR.createFromParcel(parcel));
                }
            }
            return new LocationValidatorParams(coordinatesCreateFromParcel, arrayList, arrayList3, i5, string, z, cVarValueOf, arrayList2, parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0 ? z : false);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LocationValidatorParams[] newArray(int i) {
            return new LocationValidatorParams[i];
        }
    }

    @JvmOverloads
    public LocationValidatorParams() {
        this(null, null, null, 0, null, false, null, null, 0, false, false, 2047, null);
    }

    @Nullable
    public final List<FnbCommonsAnalyticsModel> a() {
        return this.analyticsModel;
    }

    @NotNull
    public final List<ContentModel> b() {
        return this.contentOverride;
    }

    @Nullable
    /* JADX INFO: renamed from: c, reason: from getter */
    public final Coordinates getCoordinatesOverride() {
        return this.coordinatesOverride;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final int getDistanceInMeter() {
        return this.distanceInMeter;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final c getLaunchType() {
        return this.launchType;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LocationValidatorParams)) {
            return false;
        }
        LocationValidatorParams locationValidatorParams = (LocationValidatorParams) other;
        return Intrinsics.areEqual(this.coordinatesOverride, locationValidatorParams.coordinatesOverride) && Intrinsics.areEqual(this.listOfCoordinates, locationValidatorParams.listOfCoordinates) && Intrinsics.areEqual(this.contentOverride, locationValidatorParams.contentOverride) && this.distanceInMeter == locationValidatorParams.distanceInMeter && Intrinsics.areEqual(this.snowBallHeaderText, locationValidatorParams.snowBallHeaderText) && this.showDismissIcon == locationValidatorParams.showDismissIcon && this.launchType == locationValidatorParams.launchType && Intrinsics.areEqual(this.analyticsModel, locationValidatorParams.analyticsModel) && this.requestCode == locationValidatorParams.requestCode && this.transparentActivity == locationValidatorParams.transparentActivity && this.loadingInvisible == locationValidatorParams.loadingInvisible;
    }

    @Nullable
    public final List<Coordinates> f() {
        return this.listOfCoordinates;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getLoadingInvisible() {
        return this.loadingInvisible;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getRequestCode() {
        return this.requestCode;
    }

    public int hashCode() {
        Coordinates coordinates = this.coordinatesOverride;
        int iHashCode = (coordinates == null ? 0 : coordinates.hashCode()) * 31;
        List<Coordinates> list = this.listOfCoordinates;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.contentOverride.hashCode()) * 31) + Integer.hashCode(this.distanceInMeter)) * 31;
        String str = this.snowBallHeaderText;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.showDismissIcon)) * 31) + this.launchType.hashCode()) * 31;
        List<FnbCommonsAnalyticsModel> list2 = this.analyticsModel;
        return ((((((iHashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31) + Integer.hashCode(this.requestCode)) * 31) + Boolean.hashCode(this.transparentActivity)) * 31) + Boolean.hashCode(this.loadingInvisible);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getShowDismissIcon() {
        return this.showDismissIcon;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final String getSnowBallHeaderText() {
        return this.snowBallHeaderText;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getTransparentActivity() {
        return this.transparentActivity;
    }

    @NotNull
    public String toString() {
        return "LocationValidatorParams(coordinatesOverride=" + this.coordinatesOverride + ", listOfCoordinates=" + this.listOfCoordinates + ", contentOverride=" + this.contentOverride + ", distanceInMeter=" + this.distanceInMeter + ", snowBallHeaderText=" + this.snowBallHeaderText + ", showDismissIcon=" + this.showDismissIcon + ", launchType=" + this.launchType + ", analyticsModel=" + this.analyticsModel + ", requestCode=" + this.requestCode + ", transparentActivity=" + this.transparentActivity + ", loadingInvisible=" + this.loadingInvisible + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Coordinates coordinates = this.coordinatesOverride;
        if (coordinates == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            coordinates.writeToParcel(dest, flags);
        }
        List<Coordinates> list = this.listOfCoordinates;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<Coordinates> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        List<ContentModel> list2 = this.contentOverride;
        dest.writeInt(list2.size());
        Iterator<ContentModel> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.distanceInMeter);
        dest.writeString(this.snowBallHeaderText);
        dest.writeInt(this.showDismissIcon ? 1 : 0);
        dest.writeString(this.launchType.name());
        List<FnbCommonsAnalyticsModel> list3 = this.analyticsModel;
        if (list3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list3.size());
            Iterator<FnbCommonsAnalyticsModel> it3 = list3.iterator();
            while (it3.hasNext()) {
                it3.next().writeToParcel(dest, flags);
            }
        }
        dest.writeInt(this.requestCode);
        dest.writeInt(this.transparentActivity ? 1 : 0);
        dest.writeInt(this.loadingInvisible ? 1 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public LocationValidatorParams(@Nullable Coordinates coordinates, @Nullable List<Coordinates> list, @NotNull List<ContentModel> list2, int i, @Nullable String str, boolean z, @NotNull c cVar, @Nullable List<FnbCommonsAnalyticsModel> list3, int i2) {
        this(coordinates, list, list2, i, str, z, cVar, list3, i2, false, false, 1536, null);
        Intrinsics.checkNotNullParameter(list2, "contentOverride");
        Intrinsics.checkNotNullParameter(cVar, "launchType");
    }

    @JvmOverloads
    public LocationValidatorParams(@Nullable Coordinates coordinates, @Nullable List<Coordinates> list, @NotNull List<ContentModel> list2, int i, @Nullable String str, boolean z, @NotNull c cVar, @Nullable List<FnbCommonsAnalyticsModel> list3, int i2, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(list2, "contentOverride");
        Intrinsics.checkNotNullParameter(cVar, "launchType");
        this.coordinatesOverride = coordinates;
        this.listOfCoordinates = list;
        this.contentOverride = list2;
        this.distanceInMeter = i;
        this.snowBallHeaderText = str;
        this.showDismissIcon = z;
        this.launchType = cVar;
        this.analyticsModel = list3;
        this.requestCode = i2;
        this.transparentActivity = z2;
        this.loadingInvisible = z3;
    }

    public /* synthetic */ LocationValidatorParams(Coordinates coordinates, List list, List list2, int i, String str, boolean z, c cVar, List list3, int i2, boolean z2, boolean z3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : coordinates, (i3 & 2) != 0 ? CollectionsKt.emptyList() : list, (i3 & 4) != 0 ? CollectionsKt.emptyList() : list2, (i3 & 8) != 0 ? -1 : i, (i3 & 16) != 0 ? StringUtils.EMPTY : str, (i3 & 32) != 0 ? false : z, (i3 & 64) != 0 ? c.LOCATION_VALIDATOR : cVar, (i3 & 128) != 0 ? CollectionsKt.emptyList() : list3, (i3 & 256) != 0 ? -1 : i2, (i3 & 512) != 0 ? false : z2, (i3 & 1024) != 0 ? false : z3);
    }
}
