package com.disney.wdpro.opp.dine.mvvm.home.domain.entity;

import android.location.Location;
import com.disney.wdpro.fnb.commons.util.u;
import com.disney.wdpro.opp.dine.mvvm.home.domain.location.FetchHomeLocationsUseCaseImpl;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J \u0010\u0015\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u0012HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006 "}, d2 = {"Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderSection;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "sectionId", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "sectionName", "locations", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "Lcom/disney/wdpro/opp/dine/mvvm/home/domain/entity/MobileOrderLocation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getSectionId", "()Ljava/lang/String;", "getSectionName", "getLocations", "()Ljava/util/List;", "setLocations", "(Ljava/util/List;)V", "getDistanceToUserInMeters", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "currentGuestLocation", "Landroid/location/Location;", "getMinDistanceToVenue", "userLocation", "component1", "component2", "component3", "copy", "equals", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "other", "hashCode", "toString", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class MobileOrderSection {
    public static final int $stable = 8;

    @NotNull
    private List<MobileOrderLocation> locations;

    @NotNull
    private final String sectionId;

    @NotNull
    private final String sectionName;

    public MobileOrderSection(@NotNull String str, @NotNull String str2, @NotNull List<MobileOrderLocation> list) {
        Intrinsics.checkNotNullParameter(str, "sectionId");
        Intrinsics.checkNotNullParameter(str2, "sectionName");
        Intrinsics.checkNotNullParameter(list, "locations");
        this.sectionId = str;
        this.sectionName = str2;
        this.locations = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MobileOrderSection copy$default(MobileOrderSection mobileOrderSection, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = mobileOrderSection.sectionId;
        }
        if ((i & 2) != 0) {
            str2 = mobileOrderSection.sectionName;
        }
        if ((i & 4) != 0) {
            list = mobileOrderSection.locations;
        }
        return mobileOrderSection.copy(str, str2, list);
    }

    private final int getMinDistanceToVenue(Location userLocation, List<MobileOrderLocation> locations) {
        Iterator<T> it = locations.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        MobileOrderLocation mobileOrderLocation = (MobileOrderLocation) it.next();
        Integer numC = u.c(userLocation, mobileOrderLocation.getFinderItem().getLatitude(), mobileOrderLocation.getFinderItem().getLongitude());
        int iIntValue = numC != null ? numC.intValue() : Integer.MAX_VALUE;
        while (it.hasNext()) {
            MobileOrderLocation mobileOrderLocation2 = (MobileOrderLocation) it.next();
            Integer numC2 = u.c(userLocation, mobileOrderLocation2.getFinderItem().getLatitude(), mobileOrderLocation2.getFinderItem().getLongitude());
            int iIntValue2 = numC2 != null ? numC2.intValue() : Integer.MAX_VALUE;
            if (iIntValue > iIntValue2) {
                iIntValue = iIntValue2;
            }
        }
        return iIntValue;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSectionId() {
        return this.sectionId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSectionName() {
        return this.sectionName;
    }

    @NotNull
    public final List<MobileOrderLocation> component3() {
        return this.locations;
    }

    @NotNull
    public final MobileOrderSection copy(@NotNull String sectionId, @NotNull String sectionName, @NotNull List<MobileOrderLocation> locations) {
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(locations, "locations");
        return new MobileOrderSection(sectionId, sectionName, locations);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MobileOrderSection)) {
            return false;
        }
        MobileOrderSection mobileOrderSection = (MobileOrderSection) other;
        return Intrinsics.areEqual(this.sectionId, mobileOrderSection.sectionId) && Intrinsics.areEqual(this.sectionName, mobileOrderSection.sectionName) && Intrinsics.areEqual(this.locations, mobileOrderSection.locations);
    }

    public final int getDistanceToUserInMeters(@Nullable Location currentGuestLocation) {
        return getMinDistanceToVenue(currentGuestLocation, this.locations);
    }

    @NotNull
    public final List<MobileOrderLocation> getLocations() {
        return this.locations;
    }

    @NotNull
    public final String getSectionId() {
        return this.sectionId;
    }

    @NotNull
    public final String getSectionName() {
        return this.sectionName;
    }

    public int hashCode() {
        return (((this.sectionId.hashCode() * 31) + this.sectionName.hashCode()) * 31) + this.locations.hashCode();
    }

    public final void setLocations(@NotNull List<MobileOrderLocation> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.locations = list;
    }

    @NotNull
    public String toString() {
        return "MobileOrderSection(sectionId=" + this.sectionId + ", sectionName=" + this.sectionName + ", locations=" + this.locations + ")";
    }

    public /* synthetic */ MobileOrderSection(String str, String str2, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i & 4) != 0 ? CollectionsKt.emptyList() : list);
    }
}
