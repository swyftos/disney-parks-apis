package com.disney.wdpro.eservices_ui.resort.domain;

import android.content.Context;
import com.disney.wdpro.facility.model.BuildingLocation;
import com.disney.wdpro.facility.model.CTAConfigurable;
import com.disney.wdpro.facility.model.Facility;
import com.disney.wdpro.facility.model.FacilityFacet;
import com.disney.wdpro.facility.model.FacilityLocation;
import gp.w;
import gp.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0016\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ\u0011\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\tH\u0016¢\u0006\u0004\b\"\u0010\u000bJ\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020\tH\u0016¢\u0006\u0004\b'\u0010\u000bJ\u000f\u0010(\u001a\u00020\tH\u0016¢\u0006\u0004\b(\u0010\u000bJ\u000f\u0010)\u001a\u00020\tH\u0016¢\u0006\u0004\b)\u0010\u000bJ\u000f\u0010*\u001a\u00020\tH\u0016¢\u0006\u0004\b*\u0010\u000bJ\u000f\u0010+\u001a\u00020\tH\u0016¢\u0006\u0004\b+\u0010\u000bJ\u000f\u0010,\u001a\u00020\tH\u0016¢\u0006\u0004\b,\u0010\u000bJ\u000f\u0010-\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010\u000bJ\u000f\u0010.\u001a\u00020\tH\u0016¢\u0006\u0004\b.\u0010\u000bJ\u000f\u0010/\u001a\u00020\tH\u0016¢\u0006\u0004\b/\u0010\u000bJ\u000f\u00100\u001a\u00020\tH\u0016¢\u0006\u0004\b0\u0010\u000bJ\u000f\u00101\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u0010\u000bJ\u000f\u00102\u001a\u00020\tH\u0016¢\u0006\u0004\b2\u0010\u000bJ\u000f\u00103\u001a\u00020\u001bH\u0016¢\u0006\u0004\b3\u0010\u001dJ\u000f\u00104\u001a\u00020\u001bH\u0016¢\u0006\u0004\b4\u0010\u001dJ\u000f\u00105\u001a\u00020\tH\u0016¢\u0006\u0004\b5\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00106R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u00107R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u00108¨\u00069"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/domain/BuildingFinderItem;", "Lgp/x;", "Lcom/disney/wdpro/facility/model/BuildingLocation;", "buildingLocation", "resortFinderItem", "Lgp/w;", "buildingFacilityType", "<init>", "(Lcom/disney/wdpro/facility/model/BuildingLocation;Lgp/x;Lgp/w;)V", "", "getId", "()Ljava/lang/String;", "Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getType", "()Lcom/disney/wdpro/facility/model/Facility$FacilityDataType;", "getName", "getDescription", "getFacilityType", "()Lgp/w;", "Landroid/content/Context;", "context", "getFinderIcon", "(Landroid/content/Context;)Ljava/lang/String;", "", "Lcom/disney/wdpro/facility/model/FacilityFacet;", "getFacets", "()Ljava/util/List;", "", "hasPOIs", "()Z", "getSmallImageUrl", "Lcom/disney/wdpro/facility/model/CTAConfigurable;", "getCTA", "()Lcom/disney/wdpro/facility/model/CTAConfigurable;", "getLargeImageUrl", "", "getLatitude", "()D", "getLongitude", "getAncestorThemePark", "getAncestorResort", "getAncestorResortArea", "getAncestorResortAreaId", "getAncestorEntertainmentVenue", "getAncestorThemeParkId", "getAncestorWaterParkId", "getAncestorWaterPark", "getAncestorResortId", "getAncestorEntertainmentVenueId", "getAncestorFacilityName", "getAncestorFacilityId", "hasFastPass", "hasFastPassPlus", "getAncestorLand", "Lcom/disney/wdpro/facility/model/BuildingLocation;", "Lgp/x;", "Lgp/w;", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class BuildingFinderItem implements x {

    @NotNull
    private final w buildingFacilityType;

    @NotNull
    private final BuildingLocation buildingLocation;

    @NotNull
    private final x resortFinderItem;

    public BuildingFinderItem(@NotNull BuildingLocation buildingLocation, @NotNull x xVar, @NotNull w wVar) {
        Intrinsics.checkNotNullParameter(buildingLocation, "buildingLocation");
        Intrinsics.checkNotNullParameter(xVar, "resortFinderItem");
        Intrinsics.checkNotNullParameter(wVar, "buildingFacilityType");
        this.buildingLocation = buildingLocation;
        this.resortFinderItem = xVar;
        this.buildingFacilityType = wVar;
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ FacilityLocation facilityBounds() {
        return super.facilityBounds();
    }

    @Override // gp.x
    @NotNull
    public String getAncestorEntertainmentVenue() {
        String ancestorEntertainmentVenue = this.resortFinderItem.getAncestorEntertainmentVenue();
        Intrinsics.checkNotNullExpressionValue(ancestorEntertainmentVenue, "getAncestorEntertainmentVenue(...)");
        return ancestorEntertainmentVenue;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorEntertainmentVenueId() {
        String ancestorEntertainmentVenueId = this.resortFinderItem.getAncestorEntertainmentVenueId();
        Intrinsics.checkNotNullExpressionValue(ancestorEntertainmentVenueId, "getAncestorEntertainmentVenueId(...)");
        return ancestorEntertainmentVenueId;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorFacilityId() {
        String id = this.resortFinderItem.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorFacilityName() {
        String name = this.resortFinderItem.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ Facility.FacilityDataType getAncestorFacilityType() {
        return super.getAncestorFacilityType();
    }

    @Override // gp.x
    @NotNull
    public String getAncestorLand() {
        String ancestorLand = this.resortFinderItem.getAncestorLand();
        Intrinsics.checkNotNullExpressionValue(ancestorLand, "getAncestorLand(...)");
        return ancestorLand;
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getAncestorLandId() {
        return super.getAncestorLandId();
    }

    @Override // gp.x
    @NotNull
    public String getAncestorResort() {
        String ancestorResort = this.resortFinderItem.getAncestorResort();
        Intrinsics.checkNotNullExpressionValue(ancestorResort, "getAncestorResort(...)");
        return ancestorResort;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorResortArea() {
        String ancestorResortArea = this.resortFinderItem.getAncestorResortArea();
        Intrinsics.checkNotNullExpressionValue(ancestorResortArea, "getAncestorResortArea(...)");
        return ancestorResortArea;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorResortAreaId() {
        String ancestorResortAreaId = this.resortFinderItem.getAncestorResortAreaId();
        Intrinsics.checkNotNullExpressionValue(ancestorResortAreaId, "getAncestorResortAreaId(...)");
        return ancestorResortAreaId;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorResortId() {
        String ancestorResortId = this.resortFinderItem.getAncestorResortId();
        Intrinsics.checkNotNullExpressionValue(ancestorResortId, "getAncestorResortId(...)");
        return ancestorResortId;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorThemePark() {
        String ancestorThemePark = this.resortFinderItem.getAncestorThemePark();
        Intrinsics.checkNotNullExpressionValue(ancestorThemePark, "getAncestorThemePark(...)");
        return ancestorThemePark;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorThemeParkId() {
        String ancestorThemeParkId = this.resortFinderItem.getAncestorThemeParkId();
        Intrinsics.checkNotNullExpressionValue(ancestorThemeParkId, "getAncestorThemeParkId(...)");
        return ancestorThemeParkId;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorWaterPark() {
        String ancestorWaterPark = this.resortFinderItem.getAncestorWaterPark();
        Intrinsics.checkNotNullExpressionValue(ancestorWaterPark, "getAncestorWaterPark(...)");
        return ancestorWaterPark;
    }

    @Override // gp.x
    @NotNull
    public String getAncestorWaterParkId() {
        String ancestorWaterParkId = this.resortFinderItem.getAncestorWaterParkId();
        Intrinsics.checkNotNullExpressionValue(ancestorWaterParkId, "getAncestorWaterParkId(...)");
        return ancestorWaterParkId;
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ Facility.FacilityDataType getBaseFacilityDataType() {
        return super.getBaseFacilityDataType();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ String getBaseFacilityId() {
        return super.getBaseFacilityId();
    }

    @Override // gp.x
    @Nullable
    public CTAConfigurable getCTA() {
        return this.resortFinderItem.getCTA();
    }

    @Override // gp.x
    @NotNull
    public String getDescription() {
        String description = this.resortFinderItem.getDescription();
        Intrinsics.checkNotNullExpressionValue(description, "getDescription(...)");
        return description;
    }

    @Override // gp.x
    @NotNull
    public List<FacilityFacet> getFacets() {
        List<FacilityFacet> facets = this.resortFinderItem.getFacets();
        Intrinsics.checkNotNullExpressionValue(facets, "getFacets(...)");
        return facets;
    }

    @Override // gp.x
    @NotNull
    /* JADX INFO: renamed from: getFacilityType, reason: from getter */
    public w getBuildingFacilityType() {
        return this.buildingFacilityType;
    }

    @Override // gp.x
    @NotNull
    public String getFinderIcon(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getResources().getString(this.buildingFacilityType.getFinderIcon());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // gp.x
    @NotNull
    public String getId() {
        String id = this.buildingLocation.getId();
        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
        return id;
    }

    @Override // gp.x
    @NotNull
    public String getLargeImageUrl() {
        String largeImageUrl = this.resortFinderItem.getLargeImageUrl();
        Intrinsics.checkNotNullExpressionValue(largeImageUrl, "getLargeImageUrl(...)");
        return largeImageUrl;
    }

    @Override // gp.x
    public double getLatitude() {
        return this.buildingLocation.getLatitude();
    }

    @Override // gp.x
    public double getLongitude() {
        return this.buildingLocation.getLongitude();
    }

    @Override // gp.x
    @NotNull
    public String getName() {
        String name = this.buildingLocation.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // gp.x
    @NotNull
    public String getSmallImageUrl() {
        String smallImageUrl = this.resortFinderItem.getSmallImageUrl();
        Intrinsics.checkNotNullExpressionValue(smallImageUrl, "getSmallImageUrl(...)");
        return smallImageUrl;
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ w.a getSubType() {
        return super.getSubType();
    }

    @Override // gp.x
    @NotNull
    public Facility.FacilityDataType getType() {
        Facility.FacilityDataType databaseType = this.resortFinderItem.getBuildingFacilityType().getDatabaseType();
        Intrinsics.checkNotNullExpressionValue(databaseType, "getDatabaseType(...)");
        return databaseType;
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ boolean hasCoordinates() {
        return super.hasCoordinates();
    }

    @Override // gp.x
    public boolean hasFastPass() {
        return false;
    }

    public boolean hasFastPassPlus() {
        return false;
    }

    @Override // gp.x
    public boolean hasPOIs() {
        return this.resortFinderItem.hasPOIs();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ ArrayList hideCTAs() {
        return super.hideCTAs();
    }

    @Override // gp.x
    public /* bridge */ /* synthetic */ boolean isFacilityTypeContains(List list) {
        return super.isFacilityTypeContains(list);
    }
}
