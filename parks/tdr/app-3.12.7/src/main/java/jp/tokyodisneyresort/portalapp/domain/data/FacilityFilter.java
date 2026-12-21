package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1451l;
import L7.EnumC1453m;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3467c2;
import io.realm.W;
import io.realm.internal.o;
import java.util.ArrayList;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FacilityFilter.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b-\u0010\u000f\"\u0004\b.\u0010\u001cR\"\u0010\u000b\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u0010\u0019\u001a\u0004\b0\u0010\u000f\"\u0004\b1\u0010\u001cR4\u00109\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103022\u000e\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b5\u00106\"\u0004\b7\u00108R(\u0010?\u001a\u0004\u0018\u00010:2\b\u00104\u001a\u0004\u0018\u00010:8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>¨\u0006@"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilter;", "Lio/realm/c0;", "", "type", "name", "", "weight", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "facilityCategoriesEnumValues", "facilityFilterConditionTypeValue", "analyticsName", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLio/realm/W;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "Kn", "setType", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "J", "U9", "()J", "setWeight", "(J)V", "d", "Lio/realm/W;", "In", "()Lio/realm/W;", "setFacilityCategoriesEnumValues", "(Lio/realm/W;)V", "e", "Jn", "setFacilityFilterConditionTypeValue", "f", "Fn", "setAnalyticsName", "", "LL7/l;", "value", "Hn", "()Ljava/util/List;", "setFacilityCategories", "(Ljava/util/List;)V", "facilityCategories", "LL7/m;", "Gn", "()LL7/m;", "setCondition", "(LL7/m;)V", "condition", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilityFilter extends AbstractC3465c0 implements InterfaceC3467c2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("type")
    private String type;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("weight")
    private long weight;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("facilityCategories")
    private W<RealmString> facilityCategoriesEnumValues;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("condition")
    private String facilityFilterConditionTypeValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("analyticsName")
    private String analyticsName;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilter() {
        this(null, null, 0L, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void Ea(W w10) {
        this.facilityCategoriesEnumValues = w10;
    }

    public String Fn() {
        return getAnalyticsName();
    }

    public EnumC1453m Gn() {
        for (EnumC1453m enumC1453m : EnumC1453m.values()) {
            if (C4448t.a(enumC1453m.getValue(), Jn())) {
                return enumC1453m;
            }
        }
        return null;
    }

    public List<EnumC1451l> Hn() {
        EnumC1451l enumC1451l;
        W<RealmString> wIn = In();
        ArrayList arrayList = new ArrayList(C4423q.v(wIn, 10));
        for (RealmString realmString : wIn) {
            EnumC1451l[] enumC1451lArrValues = EnumC1451l.values();
            int length = enumC1451lArrValues.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    enumC1451l = null;
                    break;
                }
                enumC1451l = enumC1451lArrValues[i10];
                if (C4448t.a(enumC1451l.getValue(), realmString.Fn())) {
                    break;
                }
                i10++;
            }
            arrayList.add(enumC1451l);
        }
        return arrayList;
    }

    public W<RealmString> In() {
        return getFacilityCategoriesEnumValues();
    }

    public String Jn() {
        return getFacilityFilterConditionTypeValue();
    }

    public void Kb(String str) {
        this.type = str;
    }

    public String Kn() {
        return getType();
    }

    public long U9() {
        return getWeight();
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: cm, reason: from getter */
    public W getFacilityCategoriesEnumValues() {
        return this.facilityCategoriesEnumValues;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public long getWeight() {
        return this.weight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityFilter)) {
            return false;
        }
        FacilityFilter facilityFilter = (FacilityFilter) other;
        return C4448t.a(Kn(), facilityFilter.Kn()) && C4448t.a(getName(), facilityFilter.getName()) && U9() == facilityFilter.U9() && C4448t.a(In(), facilityFilter.In()) && C4448t.a(Jn(), facilityFilter.Jn()) && C4448t.a(Fn(), facilityFilter.Fn());
    }

    public void gb(String str) {
        this.facilityFilterConditionTypeValue = str;
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((((((Kn().hashCode() * 31) + getName().hashCode()) * 31) + Long.hashCode(U9())) * 31) + In().hashCode()) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + Fn().hashCode();
    }

    public void j(long j10) {
        this.weight = j10;
    }

    /* JADX INFO: renamed from: jd, reason: from getter */
    public String getFacilityFilterConditionTypeValue() {
        return this.facilityFilterConditionTypeValue;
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
        return "FacilityFilter(type=" + Kn() + ", name=" + getName() + ", weight=" + U9() + ", facilityCategoriesEnumValues=" + In() + ", facilityFilterConditionTypeValue=" + Jn() + ", analyticsName=" + Fn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilityFilter(String str, String str2, long j10, W w10, String str3, String str4, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? 0L : j10, (i10 & 8) != 0 ? new W() : w10, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? "" : str4);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilter(String type, String name, long j10, W<RealmString> facilityCategoriesEnumValues, String str, String analyticsName) {
        C4448t.f(type, "type");
        C4448t.f(name, "name");
        C4448t.f(facilityCategoriesEnumValues, "facilityCategoriesEnumValues");
        C4448t.f(analyticsName, "analyticsName");
        if (this instanceof o) {
            ((o) this).jj();
        }
        Kb(type);
        b(name);
        j(j10);
        Ea(facilityCategoriesEnumValues);
        gb(str);
        q(analyticsName);
    }
}
