package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0719l;
import O7.EnumC0721m;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1486b2;
import io.realm.W;
import io.realm.internal.o;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FacilityFilter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\u001cR\"\u0010\u000b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0019\u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010\u001cR4\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103022\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010?\u001a\u0004\u0018\u00010:2\b\u00104\u001a\u0004\u0018\u00010:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilter;", "Lio/realm/c0;", "", "type", "name", "", "weight", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "facilityCategoriesEnumValues", "facilityFilterConditionTypeValue", "analyticsName", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLio/realm/W;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "en", "setType", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "J", "N9", "()J", "setWeight", "(J)V", "d", "Lio/realm/W;", "cn", "()Lio/realm/W;", "setFacilityCategoriesEnumValues", "(Lio/realm/W;)V", "e", "dn", "setFacilityFilterConditionTypeValue", "f", "Zm", "setAnalyticsName", "", "LO7/l;", "value", "bn", "()Ljava/util/List;", "setFacilityCategories", "(Ljava/util/List;)V", "facilityCategories", "LO7/m;", "an", "()LO7/m;", "setCondition", "(LO7/m;)V", "condition", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilityFilter extends AbstractC1490c0 implements InterfaceC1486b2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("type")
    private String type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("facilityCategories")
    private W<RealmString> facilityCategoriesEnumValues;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("condition")
    private String facilityFilterConditionTypeValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("analyticsName")
    private String analyticsName;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilter() {
        this(null, null, 0L, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public long N9() {
        return getWeight();
    }

    public void Wa(String str) {
        this.facilityFilterConditionTypeValue = str;
    }

    /* JADX INFO: renamed from: Wc, reason: from getter */
    public String getFacilityFilterConditionTypeValue() {
        return this.facilityFilterConditionTypeValue;
    }

    public String Zm() {
        return getAnalyticsName();
    }

    public EnumC0721m an() {
        for (EnumC0721m enumC0721m : EnumC0721m.values()) {
            if (t.a(enumC0721m.getValue(), dn())) {
                return enumC0721m;
            }
        }
        return null;
    }

    public void b(String str) {
        this.name = str;
    }

    public List<EnumC0719l> bn() {
        EnumC0719l enumC0719l;
        W<RealmString> wCn = cn();
        ArrayList arrayList = new ArrayList(q.v(wCn, 10));
        for (RealmString realmString : wCn) {
            EnumC0719l[] enumC0719lArrValues = EnumC0719l.values();
            int length = enumC0719lArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    enumC0719l = null;
                    break;
                }
                enumC0719l = enumC0719lArrValues[i];
                if (t.a(enumC0719l.getValue(), realmString.Zm())) {
                    break;
                }
                i++;
            }
            arrayList.add(enumC0719l);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public W<RealmString> cn() {
        return getFacilityCategoriesEnumValues();
    }

    public String dn() {
        return getFacilityFilterConditionTypeValue();
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public String en() {
        return getType();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityFilter)) {
            return false;
        }
        FacilityFilter facilityFilter = (FacilityFilter) other;
        return t.a(en(), facilityFilter.en()) && t.a(getName(), facilityFilter.getName()) && N9() == facilityFilter.N9() && t.a(cn(), facilityFilter.cn()) && t.a(dn(), facilityFilter.dn()) && t.a(Zm(), facilityFilter.Zm());
    }

    public String getName() {
        return getName();
    }

    public void h(long j) {
        this.weight = j;
    }

    public int hashCode() {
        return (((((((((en().hashCode() * 31) + getName().hashCode()) * 31) + Long.hashCode(N9())) * 31) + cn().hashCode()) * 31) + (dn() == null ? 0 : dn().hashCode())) * 31) + Zm().hashCode();
    }

    /* JADX INFO: renamed from: m3, reason: from getter */
    public String getType() {
        return this.type;
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public String toString() {
        return "FacilityFilter(type=" + en() + ", name=" + getName() + ", weight=" + N9() + ", facilityCategoriesEnumValues=" + cn() + ", facilityFilterConditionTypeValue=" + dn() + ", analyticsName=" + Zm() + ")";
    }

    public void va(W w) {
        this.facilityCategoriesEnumValues = w;
    }

    public void zb(String str) {
        this.type = str;
    }

    /* JADX INFO: renamed from: zl, reason: from getter */
    public W getFacilityCategoriesEnumValues() {
        return this.facilityCategoriesEnumValues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilityFilter(String str, String str2, long j, W w, String str3, String str4, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? 0L : j, (i & 8) != 0 ? new W() : w, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? "" : str4);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilter(String str, String str2, long j, W<RealmString> w, String str3, String str4) {
        t.f(str, "type");
        t.f(str2, "name");
        t.f(w, "facilityCategoriesEnumValues");
        t.f(str4, "analyticsName");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        zb(str);
        b(str2);
        h(j);
        va(w);
        Wa(str3);
        q(str4);
    }
}
