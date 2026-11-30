package com.disney.wdpro.dlr;

import com.disney.wdpro.dlr.model.EntertainmentVenue;
import com.disney.wdpro.dlr.model.Land;
import com.disney.wdpro.dlr.model.ThemePark;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'DISNEYLAND_PARK' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:399)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:364)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:349)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:315)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:288)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:160)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/dlr/g;", "Lcom/disney/wdpro/park/deeplink/u;", "", "", "locationId", "location", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getLocationName", "Ljava/lang/String;", "DISNEYLAND_PARK", "DISNEY_ADVENTURE_PARK", "STAR_WARS_GALAXY_EDGE", "DOWNTOWN_DISNEY", "dlr-bundle-8.26.1-unsigned_20261022.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class g implements com.disney.wdpro.park.deeplink.u {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ g[] $VALUES;
    public static final g DISNEYLAND_PARK;
    public static final g DISNEY_ADVENTURE_PARK;
    public static final g DOWNTOWN_DISNEY;
    public static final g STAR_WARS_GALAXY_EDGE;

    @NotNull
    private final String location;

    @NotNull
    private final String locationId;

    private static final /* synthetic */ g[] $values() {
        return new g[]{DISNEYLAND_PARK, DISNEY_ADVENTURE_PARK, STAR_WARS_GALAXY_EDGE, DOWNTOWN_DISNEY};
    }

    static {
        String facilityId = ThemePark.DISNEYLAND_PARK.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
        DISNEYLAND_PARK = new g("DISNEYLAND_PARK", 0, facilityId, "Disneyland");
        String facilityId2 = ThemePark.DISNEYLAND_CALIFORNIA.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId2, "getFacilityId(...)");
        DISNEY_ADVENTURE_PARK = new g("DISNEY_ADVENTURE_PARK", 1, facilityId2, "DisneylandCalifornia");
        String facilityId3 = Land.STAR_WARS.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId3, "getFacilityId(...)");
        STAR_WARS_GALAXY_EDGE = new g("STAR_WARS_GALAXY_EDGE", 2, facilityId3, "StarWarsGalaxyEdge");
        String facilityId4 = EntertainmentVenue.DOWNTOWN_DISNEY.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId4, "getFacilityId(...)");
        DOWNTOWN_DISNEY = new g("DOWNTOWN_DISNEY", 3, facilityId4, "DowntownDisneyDistrict");
        g[] gVarArr$values = $values();
        $VALUES = gVarArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(gVarArr$values);
    }

    private g(String str, int i, String str2, String str3) {
        super(str, i);
        this.locationId = str2;
        this.location = str3;
    }

    @NotNull
    public static EnumEntries<g> getEntries() {
        return $ENTRIES;
    }

    public static g valueOf(String str) {
        return (g) Enum.valueOf(g.class, str);
    }

    public static g[] values() {
        return (g[]) $VALUES.clone();
    }

    @NotNull
    /* JADX INFO: renamed from: getFacilityId, reason: from getter */
    public String getLocationId() {
        return this.locationId;
    }

    @NotNull
    /* JADX INFO: renamed from: getLocationName, reason: from getter */
    public String getLocation() {
        return this.location;
    }
}
