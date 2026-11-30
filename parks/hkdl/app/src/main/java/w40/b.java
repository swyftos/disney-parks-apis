package w40;

import android.text.Spanned;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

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
/* JADX INFO: loaded from: hkdl-dex\classes9.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/¨\u00060"}, d2 = {"Lw40/b;", "", "", "id", "Lx40/d;", "titleId", "Lx40/b;", "iconId", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lx40/d;Lx40/b;)V", "toString", "()Ljava/lang/String;", "", "obj", "", "isCategory", "(Ljava/lang/Object;)Z", "Lx40/e;", "recommenderThemer", "displayTitle", "(Lx40/e;)Ljava/lang/String;", "Landroid/text/Spanned;", "displayIcon", "(Lx40/e;)Landroid/text/Spanned;", "Ljava/lang/String;", "getId", "Lx40/d;", "getTitleId", "()Lx40/d;", "Lx40/b;", "getIconId", "()Lx40/b;", "Height", "AnyHeight", "VirtualQueue", "VirtualQueueDLR", "ExpeditedAccess", "ExpeditedAccessDLR", "FlexExpeditedAccessWDW", "FlexExpeditedAccessDLR", "MobileOrder", "QuickServiceRestaurant", "MobilityDisabilities", "HearingAndVisualDisabilities", "PhysicalConsiderations", "ServiceAnimals", "Interests", "DiningInterests", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;
    public static final b AnyHeight;
    public static final b DiningInterests;
    public static final b ExpeditedAccess;
    public static final b ExpeditedAccessDLR;
    public static final b FlexExpeditedAccessDLR;
    public static final b FlexExpeditedAccessWDW;
    public static final b HearingAndVisualDisabilities;
    public static final b Height;
    public static final b Interests;
    public static final b MobileOrder;
    public static final b MobilityDisabilities;
    public static final b PhysicalConsiderations;
    public static final b QuickServiceRestaurant;
    public static final b ServiceAnimals;
    public static final b VirtualQueue;
    public static final b VirtualQueueDLR;
    private final x40.b iconId;
    private final String id;
    private final x40.d titleId;

    private static final /* synthetic */ b[] $values() {
        return new b[]{Height, AnyHeight, VirtualQueue, VirtualQueueDLR, ExpeditedAccess, ExpeditedAccessDLR, FlexExpeditedAccessWDW, FlexExpeditedAccessDLR, MobileOrder, QuickServiceRestaurant, MobilityDisabilities, HearingAndVisualDisabilities, PhysicalConsiderations, ServiceAnimals, Interests, DiningInterests};
    }

    static {
        x40.d dVar = x40.d.MustDoHeight;
        x40.b bVar = x40.b.MustDoHeight;
        Height = new b("Height", 0, "height", dVar, bVar);
        AnyHeight = new b("AnyHeight", 1, "any-height", dVar, bVar);
        x40.d dVar2 = x40.d.MustDoVirtualQueue;
        x40.b bVar2 = x40.b.MustDoVirtualQueue;
        VirtualQueue = new b("VirtualQueue", 2, "mobile-virtual-queue-enabled", dVar2, bVar2);
        VirtualQueueDLR = new b("VirtualQueueDLR", 3, "mobile-virtual-queue-enabled-dlr", dVar2, bVar2);
        x40.d dVar3 = x40.d.MustDoExpeditedAccess;
        x40.b bVar3 = x40.b.MustDoExpeditedAccess;
        ExpeditedAccess = new b("ExpeditedAccess", 4, "mobile-expedited-access-enabled", dVar3, bVar3);
        ExpeditedAccessDLR = new b("ExpeditedAccessDLR", 5, "mobile-expedited-access-enabled-dlr", dVar3, bVar3);
        x40.d dVar4 = x40.d.MustDoEaFlexable;
        x40.b bVar4 = x40.b.MustDoExpeditedAccessFlex;
        FlexExpeditedAccessWDW = new b("FlexExpeditedAccessWDW", 6, "flex-rec", dVar4, bVar4);
        FlexExpeditedAccessDLR = new b("FlexExpeditedAccessDLR", 7, "flex-rec-dlr", dVar4, bVar4);
        MobileOrder = new b("MobileOrder", 8, "mobile-orders", x40.d.MustDoMobileOrder, x40.b.MustDoMobileOrder);
        QuickServiceRestaurant = new b("QuickServiceRestaurant", 9, "quickService", x40.d.MustDoQuickServiceRestaurant, x40.b.MustDoQuickServiceRestaurant);
        MobilityDisabilities = new b("MobilityDisabilities", 10, "mobilityDisabilities", dVar, bVar);
        HearingAndVisualDisabilities = new b("HearingAndVisualDisabilities", 11, "hearingandVisualDisability", dVar, bVar);
        PhysicalConsiderations = new b("PhysicalConsiderations", 12, "physicalConsiderations", dVar, bVar);
        ServiceAnimals = new b("ServiceAnimals", 13, "serviceAnimals", dVar, bVar);
        Interests = new b("Interests", 14, "interests", dVar, bVar);
        DiningInterests = new b("DiningInterests", 15, "diningInterests", x40.d.MustDoCasualDining, x40.b.MustDoCasualDining);
        b[] bVarArr$values = $values();
        $VALUES = bVarArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(bVarArr$values);
    }

    private b(String str, int i, String str2, x40.d dVar, x40.b bVar) {
        super(str, i);
        this.id = str2;
        this.titleId = dVar;
        this.iconId = bVar;
    }

    public static EnumEntries<b> getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    public final Spanned displayIcon(x40.e recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        throw null;
    }

    public final String displayTitle(x40.e recommenderThemer) {
        Intrinsics.checkNotNullParameter(recommenderThemer, "recommenderThemer");
        throw null;
    }

    public final x40.b getIconId() {
        return this.iconId;
    }

    public final String getId() {
        return this.id;
    }

    public final x40.d getTitleId() {
        return this.titleId;
    }

    public final boolean isCategory(Object obj) {
        return Intrinsics.areEqual(obj != null ? obj.toString() : null, this.id);
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.id;
    }
}
