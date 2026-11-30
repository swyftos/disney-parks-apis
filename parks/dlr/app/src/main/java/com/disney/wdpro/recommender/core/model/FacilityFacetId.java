package com.disney.wdpro.recommender.core.model;

import android.text.Spanned;
import com.disney.wdpro.recommender.core.RecommenderConstants;
import com.disney.wdpro.recommender.core.themer.MerlinIconType;
import com.disney.wdpro.recommender.core.themer.MerlinStringType;
import com.disney.wdpro.recommender.core.themer.RecommenderThemer;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'Height' uses external variables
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
/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010 \u001a\u00020\u0003H\u0016J\u0010\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$J\u000e\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020'J\u000e\u0010(\u001a\u00020)2\u0006\u0010&\u001a\u00020'R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001f¨\u0006*"}, d2 = {"Lcom/disney/wdpro/recommender/core/model/FacilityFacetId;", "", RecommenderConstants.ID, "", "titleId", "Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;", "iconId", "Lcom/disney/wdpro/recommender/core/themer/MerlinIconType;", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;Lcom/disney/wdpro/recommender/core/themer/MerlinIconType;)V", "getId", "()Ljava/lang/String;", "getTitleId", "()Lcom/disney/wdpro/recommender/core/themer/MerlinStringType;", "getIconId", "()Lcom/disney/wdpro/recommender/core/themer/MerlinIconType;", "Height", "AnyHeight", "VirtualQueue", "VirtualQueueDLR", "ExpeditedAccess", "ExpeditedAccessDLR", "FlexExpeditedAccessWDW", "FlexExpeditedAccessDLR", "MobileOrder", "QuickServiceRestaurant", "MobilityDisabilities", "HearingAndVisualDisabilities", "PhysicalConsiderations", "ServiceAnimals", "Interests", "DiningInterests", "toString", "isCategory", "", "obj", "", "displayTitle", "recommenderThemer", "Lcom/disney/wdpro/recommender/core/themer/RecommenderThemer;", "displayIcon", "Landroid/text/Spanned;", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FacilityFacetId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FacilityFacetId[] $VALUES;
    public static final FacilityFacetId AnyHeight;
    public static final FacilityFacetId DiningInterests;
    public static final FacilityFacetId ExpeditedAccess;
    public static final FacilityFacetId ExpeditedAccessDLR;
    public static final FacilityFacetId FlexExpeditedAccessDLR;
    public static final FacilityFacetId FlexExpeditedAccessWDW;
    public static final FacilityFacetId HearingAndVisualDisabilities;
    public static final FacilityFacetId Height;
    public static final FacilityFacetId Interests;
    public static final FacilityFacetId MobileOrder;
    public static final FacilityFacetId MobilityDisabilities;
    public static final FacilityFacetId PhysicalConsiderations;
    public static final FacilityFacetId QuickServiceRestaurant;
    public static final FacilityFacetId ServiceAnimals;
    public static final FacilityFacetId VirtualQueue;
    public static final FacilityFacetId VirtualQueueDLR;

    @NotNull
    private final MerlinIconType iconId;

    @NotNull
    private final String id;

    @NotNull
    private final MerlinStringType titleId;

    private static final /* synthetic */ FacilityFacetId[] $values() {
        return new FacilityFacetId[]{Height, AnyHeight, VirtualQueue, VirtualQueueDLR, ExpeditedAccess, ExpeditedAccessDLR, FlexExpeditedAccessWDW, FlexExpeditedAccessDLR, MobileOrder, QuickServiceRestaurant, MobilityDisabilities, HearingAndVisualDisabilities, PhysicalConsiderations, ServiceAnimals, Interests, DiningInterests};
    }

    static {
        MerlinStringType merlinStringType = MerlinStringType.MustDoHeight;
        MerlinIconType merlinIconType = MerlinIconType.MustDoHeight;
        Height = new FacilityFacetId("Height", 0, RecommenderConstants.HEIGHT_FACET, merlinStringType, merlinIconType);
        AnyHeight = new FacilityFacetId("AnyHeight", 1, "any-height", merlinStringType, merlinIconType);
        MerlinStringType merlinStringType2 = MerlinStringType.MustDoVirtualQueue;
        MerlinIconType merlinIconType2 = MerlinIconType.MustDoVirtualQueue;
        VirtualQueue = new FacilityFacetId("VirtualQueue", 2, "mobile-virtual-queue-enabled", merlinStringType2, merlinIconType2);
        VirtualQueueDLR = new FacilityFacetId("VirtualQueueDLR", 3, "mobile-virtual-queue-enabled-dlr", merlinStringType2, merlinIconType2);
        MerlinStringType merlinStringType3 = MerlinStringType.MustDoExpeditedAccess;
        MerlinIconType merlinIconType3 = MerlinIconType.MustDoExpeditedAccess;
        ExpeditedAccess = new FacilityFacetId("ExpeditedAccess", 4, "mobile-expedited-access-enabled", merlinStringType3, merlinIconType3);
        ExpeditedAccessDLR = new FacilityFacetId("ExpeditedAccessDLR", 5, "mobile-expedited-access-enabled-dlr", merlinStringType3, merlinIconType3);
        MerlinStringType merlinStringType4 = MerlinStringType.MustDoEaFlexable;
        MerlinIconType merlinIconType4 = MerlinIconType.MustDoExpeditedAccessFlex;
        FlexExpeditedAccessWDW = new FacilityFacetId("FlexExpeditedAccessWDW", 6, "flex-rec", merlinStringType4, merlinIconType4);
        FlexExpeditedAccessDLR = new FacilityFacetId("FlexExpeditedAccessDLR", 7, "flex-rec-dlr", merlinStringType4, merlinIconType4);
        MobileOrder = new FacilityFacetId("MobileOrder", 8, "mobile-orders", MerlinStringType.MustDoMobileOrder, MerlinIconType.MustDoMobileOrder);
        QuickServiceRestaurant = new FacilityFacetId("QuickServiceRestaurant", 9, "quickService", MerlinStringType.MustDoQuickServiceRestaurant, MerlinIconType.MustDoQuickServiceRestaurant);
        MobilityDisabilities = new FacilityFacetId("MobilityDisabilities", 10, "mobilityDisabilities", merlinStringType, merlinIconType);
        HearingAndVisualDisabilities = new FacilityFacetId("HearingAndVisualDisabilities", 11, "hearingandVisualDisability", merlinStringType, merlinIconType);
        PhysicalConsiderations = new FacilityFacetId("PhysicalConsiderations", 12, "physicalConsiderations", merlinStringType, merlinIconType);
        ServiceAnimals = new FacilityFacetId("ServiceAnimals", 13, "serviceAnimals", merlinStringType, merlinIconType);
        Interests = new FacilityFacetId("Interests", 14, RecommenderConstants.INTERESTS_DOCUMENT, merlinStringType, merlinIconType);
        DiningInterests = new FacilityFacetId("DiningInterests", 15, "diningInterests", MerlinStringType.MustDoCasualDining, MerlinIconType.MustDoCasualDining);
        FacilityFacetId[] facilityFacetIdArr$values = $values();
        $VALUES = facilityFacetIdArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(facilityFacetIdArr$values);
    }

    private FacilityFacetId(String str, int i, String str2, MerlinStringType merlinStringType, MerlinIconType merlinIconType) {
        super(str, i);
        this.id = str2;
        this.titleId = merlinStringType;
        this.iconId = merlinIconType;
    }

    @NotNull
    public static EnumEntries<FacilityFacetId> getEntries() {
        return $ENTRIES;
    }

    public static FacilityFacetId valueOf(String str) {
        return (FacilityFacetId) Enum.valueOf(FacilityFacetId.class, str);
    }

    public static FacilityFacetId[] values() {
        return (FacilityFacetId[]) $VALUES.clone();
    }

    @NotNull
    public final Spanned displayIcon(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        return recommenderThemer.getPeptasiaIcon(this.iconId);
    }

    @NotNull
    public final String displayTitle(@NotNull RecommenderThemer recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        return recommenderThemer.getString(this.titleId);
    }

    @NotNull
    public final MerlinIconType getIconId() {
        return this.iconId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final MerlinStringType getTitleId() {
        return this.titleId;
    }

    public final boolean isCategory(@Nullable Object obj) {
        return Intrinsics.areEqual(obj != null ? obj.toString() : null, this.id);
    }

    @Override // java.lang.Enum
    @NotNull
    public String toString() {
        return this.id;
    }
}
