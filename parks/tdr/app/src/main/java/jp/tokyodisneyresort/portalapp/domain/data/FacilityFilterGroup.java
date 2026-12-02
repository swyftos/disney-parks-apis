package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0722n;
import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1480a2;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FacilityFilterGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ>\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001bR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010.\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "Lio/realm/c0;", "", "facilityFilterGroupTypeValue", "name", "analyticsName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilter;", "filters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "Zm", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "cn", "setFacilityFilterGroupTypeValue", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "bn", "setAnalyticsName", "d", "Lio/realm/W;", "getFilters", "()Lio/realm/W;", "setFilters", "(Lio/realm/W;)V", "LO7/n;", "value", "dn", "()LO7/n;", "setType", "(LO7/n;)V", "type", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilityFilterGroup extends AbstractC1490c0 implements InterfaceC1480a2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("type")
    private String facilityFilterGroupTypeValue;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("filters")
    private W<FacilityFilter> filters;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilterGroup() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FacilityFilterGroup an(FacilityFilterGroup facilityFilterGroup, String str, String str2, String str3, W w, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = facilityFilterGroup.cn();
        }
        if ((i & 2) != 0) {
            str2 = facilityFilterGroup.getName();
        }
        if ((i & 4) != 0) {
            str3 = facilityFilterGroup.bn();
        }
        if ((i & 8) != 0) {
            w = facilityFilterGroup.getFilters();
        }
        return facilityFilterGroup.Zm(str, str2, str3, w);
    }

    /* JADX INFO: renamed from: Yf, reason: from getter */
    public String getFacilityFilterGroupTypeValue() {
        return this.facilityFilterGroupTypeValue;
    }

    public final FacilityFilterGroup Zm(String facilityFilterGroupTypeValue, String name, String analyticsName, W<FacilityFilter> filters) {
        t.f(facilityFilterGroupTypeValue, "facilityFilterGroupTypeValue");
        t.f(name, "name");
        t.f(analyticsName, "analyticsName");
        t.f(filters, "filters");
        return new FacilityFilterGroup(facilityFilterGroupTypeValue, name, analyticsName, filters);
    }

    public void b(String str) {
        this.name = str;
    }

    public String bn() {
        return getAnalyticsName();
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public String cn() {
        return getFacilityFilterGroupTypeValue();
    }

    public EnumC0722n dn() {
        for (EnumC0722n enumC0722n : EnumC0722n.values()) {
            if (t.a(enumC0722n.getValue(), cn())) {
                return enumC0722n;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityFilterGroup)) {
            return false;
        }
        FacilityFilterGroup facilityFilterGroup = (FacilityFilterGroup) other;
        return t.a(cn(), facilityFilterGroup.cn()) && t.a(getName(), facilityFilterGroup.getName()) && t.a(bn(), facilityFilterGroup.bn()) && t.a(getFilters(), facilityFilterGroup.getFilters());
    }

    public W<FacilityFilter> getFilters() {
        return getFilters();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((cn().hashCode() * 31) + getName().hashCode()) * 31) + bn().hashCode()) * 31) + getFilters().hashCode();
    }

    /* JADX INFO: renamed from: if */
    public void mo1if(String str) {
        this.facilityFilterGroupTypeValue = str;
    }

    public void m0(W w) {
        this.filters = w;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public W getFilters() {
        return this.filters;
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public String toString() {
        return "FacilityFilterGroup(facilityFilterGroupTypeValue=" + cn() + ", name=" + getName() + ", analyticsName=" + bn() + ", filters=" + getFilters() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilityFilterGroup(String str, String str2, String str3, W w, int i, k kVar) {
        this((i & 1) != 0 ? "FEATURE" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilterGroup(String str, String str2, String str3, W<FacilityFilter> w) {
        t.f(str, "facilityFilterGroupTypeValue");
        t.f(str2, "name");
        t.f(str3, "analyticsName");
        t.f(w, "filters");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        mo1if(str);
        b(str2);
        q(str3);
        m0(w);
    }
}
