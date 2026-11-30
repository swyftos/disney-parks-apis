package fw;

import au.j;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import pv.j0;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0011"}, d2 = {"Lfw/g;", "Lau/j;", "", "Lau/j$a;", "categoryType", "", "valueResourceId", "<init>", "(Ljava/lang/String;ILau/j$a;I)V", "getFacetCategoryType", "()Lau/j$a;", "getValueResourceId", "()I", "Lau/j$a;", "I", "HEALTH_CONCERNS", "EXPECTANT_MOTHERS", "hkdl-bundle-8.26-unsigned_20261016.1_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public enum g implements j {
    HEALTH_CONCERNS(j.a.HEALTH_CONCERNS, j0.health_concerns),
    EXPECTANT_MOTHERS(j.a.EXPECTANT_MOTHERS, j0.expectant_mothers);

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private final j.a categoryType;
    private final int valueResourceId;

    g(j.a aVar, int i) {
        this.categoryType = aVar;
        this.valueResourceId = i;
    }

    public static EnumEntries<g> getEntries() {
        return $ENTRIES;
    }

    @Override // au.j
    /* JADX INFO: renamed from: getFacetCategoryType, reason: from getter */
    public j.a getCategoryType() {
        return this.categoryType;
    }

    @Override // au.j
    public int getValueResourceId() {
        return this.valueResourceId;
    }
}
