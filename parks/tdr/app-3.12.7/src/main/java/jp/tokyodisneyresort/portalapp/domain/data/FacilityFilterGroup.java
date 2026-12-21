package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1454n;
import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3461b2;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FacilityFilterGroup.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0096\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ>\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000e\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u001d\u0010\u000e\"\u0004\b\u001e\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0018\u001a\u0004\b \u0010\u000e\"\u0004\b!\u0010\u001bR(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010.\u001a\u0004\u0018\u00010(2\b\u0010)\u001a\u0004\u0018\u00010(8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006/"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "Lio/realm/c0;", "", "facilityFilterGroupTypeValue", "name", "analyticsName", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilter;", "filters", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "Fn", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)Ljp/tokyodisneyresort/portalapp/domain/data/FacilityFilterGroup;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "In", "setFacilityFilterGroupTypeValue", "(Ljava/lang/String;)V", "b", "getName", "setName", "c", "Hn", "setAnalyticsName", "d", "Lio/realm/W;", "getFilters", "()Lio/realm/W;", "setFilters", "(Lio/realm/W;)V", "LL7/n;", "value", "Jn", "()LL7/n;", "setType", "(LL7/n;)V", "type", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FacilityFilterGroup extends AbstractC3465c0 implements InterfaceC3461b2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("type")
    private String facilityFilterGroupTypeValue;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("name")
    private String name;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("analyticsName")
    private String analyticsName;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("filters")
    private W<FacilityFilter> filters;

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilterGroup() {
        this(null, null, null, null, 15, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FacilityFilterGroup Gn(FacilityFilterGroup facilityFilterGroup, String str, String str2, String str3, W w10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i10 & 1) != 0) {
            str = facilityFilterGroup.In();
        }
        if ((i10 & 2) != 0) {
            str2 = facilityFilterGroup.getName();
        }
        if ((i10 & 4) != 0) {
            str3 = facilityFilterGroup.Hn();
        }
        if ((i10 & 8) != 0) {
            w10 = facilityFilterGroup.getFilters();
        }
        return facilityFilterGroup.Fn(str, str2, str3, w10);
    }

    public final FacilityFilterGroup Fn(String facilityFilterGroupTypeValue, String name, String analyticsName, W<FacilityFilter> filters) {
        C4448t.f(facilityFilterGroupTypeValue, "facilityFilterGroupTypeValue");
        C4448t.f(name, "name");
        C4448t.f(analyticsName, "analyticsName");
        C4448t.f(filters, "filters");
        return new FacilityFilterGroup(facilityFilterGroupTypeValue, name, analyticsName, filters);
    }

    public String Hn() {
        return getAnalyticsName();
    }

    public String In() {
        return getFacilityFilterGroupTypeValue();
    }

    public EnumC1454n Jn() {
        for (EnumC1454n enumC1454n : EnumC1454n.values()) {
            if (C4448t.a(enumC1454n.getValue(), In())) {
                return enumC1454n;
            }
        }
        return null;
    }

    public void b(String str) {
        this.name = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityFilterGroup)) {
            return false;
        }
        FacilityFilterGroup facilityFilterGroup = (FacilityFilterGroup) other;
        return C4448t.a(In(), facilityFilterGroup.In()) && C4448t.a(getName(), facilityFilterGroup.getName()) && C4448t.a(Hn(), facilityFilterGroup.Hn()) && C4448t.a(getFilters(), facilityFilterGroup.getFilters());
    }

    public W<FacilityFilter> getFilters() {
        return getFilters();
    }

    public String getName() {
        return getName();
    }

    public int hashCode() {
        return (((((In().hashCode() * 31) + getName().hashCode()) * 31) + Hn().hashCode()) * 31) + getFilters().hashCode();
    }

    public void m0(W w10) {
        this.filters = w10;
    }

    /* JADX INFO: renamed from: n0, reason: from getter */
    public W getFilters() {
        return this.filters;
    }

    /* JADX INFO: renamed from: pg, reason: from getter */
    public String getFacilityFilterGroupTypeValue() {
        return this.facilityFilterGroupTypeValue;
    }

    public void q(String str) {
        this.analyticsName = str;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public String getAnalyticsName() {
        return this.analyticsName;
    }

    public String toString() {
        return "FacilityFilterGroup(facilityFilterGroupTypeValue=" + In() + ", name=" + getName() + ", analyticsName=" + Hn() + ", filters=" + getFilters() + ")";
    }

    public void yf(String str) {
        this.facilityFilterGroupTypeValue = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FacilityFilterGroup(String str, String str2, String str3, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? "FEATURE" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacilityFilterGroup(String facilityFilterGroupTypeValue, String name, String analyticsName, W<FacilityFilter> filters) {
        C4448t.f(facilityFilterGroupTypeValue, "facilityFilterGroupTypeValue");
        C4448t.f(name, "name");
        C4448t.f(analyticsName, "analyticsName");
        C4448t.f(filters, "filters");
        if (this instanceof o) {
            ((o) this).jj();
        }
        yf(facilityFilterGroupTypeValue);
        b(name);
        q(analyticsName);
        m0(filters);
    }
}
