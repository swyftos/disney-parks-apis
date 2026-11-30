package ll;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.EntertainmentVenue;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.Land;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.ThemePark;
import com.disney.wdpro.android.mdx.models.finder.finderfilter.WaterPark;
import com.disney.wdpro.park.deeplink.u;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'ANIMAL_KINGDOM' uses external variables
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
/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lll/a;", "Lcom/disney/wdpro/park/deeplink/u;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "locationId", "location", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getFacilityId", "()Ljava/lang/String;", "getLocationName", "Ljava/lang/String;", "ANIMAL_KINGDOM", "HOLLYWOOD_STUDIO", "DISNEY_SPRING", "MAGIC_KINGDOM", "BLIZZARD_BEACH", "TYPHOON_LAGOON", "EPCOT", "STAR_WARS_GALAXY_EDGE", "wdw-bundle-8.26.1-unsigned_20261022.2_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class a implements u {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ a[] $VALUES;
    public static final a ANIMAL_KINGDOM;
    public static final a BLIZZARD_BEACH;
    public static final a DISNEY_SPRING;
    public static final a EPCOT;
    public static final a HOLLYWOOD_STUDIO;
    public static final a MAGIC_KINGDOM;
    public static final a STAR_WARS_GALAXY_EDGE;
    public static final a TYPHOON_LAGOON;

    @NotNull
    private final String location;

    @NotNull
    private final String locationId;

    private static final /* synthetic */ a[] $values() {
        return new a[]{ANIMAL_KINGDOM, HOLLYWOOD_STUDIO, DISNEY_SPRING, MAGIC_KINGDOM, BLIZZARD_BEACH, TYPHOON_LAGOON, EPCOT, STAR_WARS_GALAXY_EDGE};
    }

    static {
        String facilityId = ThemePark.ANIMAL_KINGDOM.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId, "getFacilityId(...)");
        ANIMAL_KINGDOM = new a("ANIMAL_KINGDOM", 0, facilityId, "AnimalKingdom");
        String facilityId2 = ThemePark.HOLLYWOOD_STUDIO.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId2, "getFacilityId(...)");
        HOLLYWOOD_STUDIO = new a("HOLLYWOOD_STUDIO", 1, facilityId2, "HollywoodStudio");
        String facilityId3 = EntertainmentVenue.DISNEY_SPRINGS.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId3, "getFacilityId(...)");
        DISNEY_SPRING = new a("DISNEY_SPRING", 2, facilityId3, "DisneySprings");
        String facilityId4 = ThemePark.MAGIC_KINGDOM.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId4, "getFacilityId(...)");
        MAGIC_KINGDOM = new a("MAGIC_KINGDOM", 3, facilityId4, "MagicKingdom");
        String facilityId5 = WaterPark.BLIZZARD_BEACH.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId5, "getFacilityId(...)");
        BLIZZARD_BEACH = new a("BLIZZARD_BEACH", 4, facilityId5, "BlizzardBeach");
        String facilityId6 = WaterPark.TYPHOON_LAGOON.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId6, "getFacilityId(...)");
        TYPHOON_LAGOON = new a("TYPHOON_LAGOON", 5, facilityId6, "TyphoonLagoon");
        String facilityId7 = ThemePark.EPCOT.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId7, "getFacilityId(...)");
        EPCOT = new a("EPCOT", 6, facilityId7, "Epcot");
        String facilityId8 = Land.STAR_WARS.getFacilityId();
        Intrinsics.checkNotNullExpressionValue(facilityId8, "getFacilityId(...)");
        STAR_WARS_GALAXY_EDGE = new a("STAR_WARS_GALAXY_EDGE", 7, facilityId8, "StarWarsGalaxyEdge");
        a[] aVarArr$values = $values();
        $VALUES = aVarArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(aVarArr$values);
    }

    private a(String str, int i, String str2, String str3) {
        super(str, i);
        this.locationId = str2;
        this.location = str3;
    }

    @NotNull
    public static EnumEntries<a> getEntries() {
        return $ENTRIES;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) $VALUES.clone();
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
