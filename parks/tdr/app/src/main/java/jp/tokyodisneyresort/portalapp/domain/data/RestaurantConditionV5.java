package jp.tokyodisneyresort.portalapp.domain.data;

import O7.D0;
import O7.E0;
import O7.EnumC0723o;
import io.realm.AbstractC1490c0;
import io.realm.C3;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: RestaurantConditionV5.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002B}\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010&R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010&R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010#\u001a\u0004\b+\u0010\u0015\"\u0004\b,\u0010&R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010.\u001a\u0004\b4\u00100\"\u0004\b5\u00102R\"\u0010\f\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010#\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u0010&R$\u0010\r\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b9\u0010#\u001a\u0004\b:\u0010\u0015\"\u0004\b;\u0010&R$\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b<\u0010#\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u0010&R(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR(\u0010K\u001a\u0004\u0018\u00010E2\b\u0010F\u001a\u0004\u0018\u00010E8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR(\u0010Q\u001a\u0004\u0018\u00010L2\b\u0010F\u001a\u0004\u0018\u00010L8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR(\u0010W\u001a\u0004\u0018\u00010R2\b\u0010F\u001a\u0004\u0018\u00010R8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\bS\u0010T\"\u0004\bU\u0010V¨\u0006X"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantConditionV5;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "", "standbyTimeMin", "standbyTimeMax", "standbyTimeDisplayTypeValue", "flavor", "standbyPassStatusValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/RestaurantOperatingV5;", "operatings", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "bn", "setFacilityStatusValue", "d", "an", "setFacilityStatusMessage", "e", "Ljava/lang/Integer;", "jn", "()Ljava/lang/Integer;", "setStandbyTimeMin", "(Ljava/lang/Integer;)V", "f", "in", "setStandbyTimeMax", "g", "hn", "setStandbyTimeDisplayTypeValue", "h", "cn", "setFlavor", "i", "fn", "setStandbyPassStatusValue", "j", "Lio/realm/W;", "dn", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "LO7/o;", "value", "Zm", "()LO7/o;", "setFacilityStatus", "(LO7/o;)V", "facilityStatus", "LO7/E0;", "gn", "()LO7/E0;", "setStandbyTimeDisplayType", "(LO7/E0;)V", "standbyTimeDisplayType", "LO7/D0;", "en", "()LO7/D0;", "setStandbyPassStatus", "(LO7/D0;)V", "standbyPassStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class RestaurantConditionV5 extends AbstractC1490c0 implements C3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("facilityStatus")
    private String facilityStatusValue;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("facilityStatusMessage")
    private String facilityStatusMessage;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("standbyTimeMin")
    private Integer standbyTimeMin;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("standbyTimeMax")
    private Integer standbyTimeMax;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("standbyTimeDisplayType")
    private String standbyTimeDisplayTypeValue;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @c("flavor")
    private String flavor;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @c("standbyPassStatus")
    private String standbyPassStatusValue;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @c("operatings")
    private W<RestaurantOperatingV5> operatings;

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantConditionV5() {
        this(0L, null, null, null, null, null, null, null, null, null, 1023, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Aj(String str) {
        this.flavor = str;
    }

    public void Bk(Integer num) {
        this.standbyTimeMax = num;
    }

    /* JADX INFO: renamed from: E3, reason: from getter */
    public String getStandbyPassStatusValue() {
        return this.standbyPassStatusValue;
    }

    /* JADX INFO: renamed from: Jc, reason: from getter */
    public Integer getStandbyTimeMax() {
        return this.standbyTimeMax;
    }

    public void N1(String str) {
        this.standbyTimeDisplayTypeValue = str;
    }

    public void Q3(String str) {
        this.standbyPassStatusValue = str;
    }

    /* JADX INFO: renamed from: Y8, reason: from getter */
    public String getFlavor() {
        return this.flavor;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public String getFacilityStatusMessage() {
        return this.facilityStatusMessage;
    }

    /* JADX INFO: renamed from: Z1, reason: from getter */
    public String getStandbyTimeDisplayTypeValue() {
        return this.standbyTimeDisplayTypeValue;
    }

    public EnumC0723o Zm() {
        for (EnumC0723o enumC0723o : EnumC0723o.values()) {
            if (t.a(enumC0723o.getValue(), bn())) {
                return enumC0723o;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public long getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: a1, reason: from getter */
    public String getFacilityStatusValue() {
        return this.facilityStatusValue;
    }

    public String a4() {
        return getFacilityCode();
    }

    public String an() {
        return getFacilityStatusMessage();
    }

    public String bn() {
        return getFacilityStatusValue();
    }

    public String cn() {
        return getFlavor();
    }

    public void d(long j) {
        this.id = j;
    }

    public W<RestaurantOperatingV5> dn() {
        return getOperatings();
    }

    public D0 en() {
        for (D0 d0 : D0.values()) {
            if (t.a(d0.getValue(), fn())) {
                return d0;
            }
        }
        return null;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RestaurantConditionV5)) {
            return false;
        }
        RestaurantConditionV5 restaurantConditionV5 = (RestaurantConditionV5) other;
        return getId() == restaurantConditionV5.getId() && t.a(a4(), restaurantConditionV5.a4()) && t.a(bn(), restaurantConditionV5.bn()) && t.a(an(), restaurantConditionV5.an()) && t.a(jn(), restaurantConditionV5.jn()) && t.a(in(), restaurantConditionV5.in()) && t.a(hn(), restaurantConditionV5.hn()) && t.a(cn(), restaurantConditionV5.cn()) && t.a(fn(), restaurantConditionV5.fn()) && t.a(dn(), restaurantConditionV5.dn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public String fn() {
        return getStandbyPassStatusValue();
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public long getId() {
        return getId();
    }

    public E0 gn() {
        for (E0 e0 : E0.values()) {
            if (t.a(e0.getValue(), hn())) {
                return e0;
            }
        }
        return null;
    }

    public int hashCode() {
        return (((((((((((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (jn() == null ? 0 : jn().hashCode())) * 31) + (in() == null ? 0 : in().hashCode())) * 31) + hn().hashCode()) * 31) + (cn() == null ? 0 : cn().hashCode())) * 31) + (fn() != null ? fn().hashCode() : 0)) * 31) + dn().hashCode();
    }

    public String hn() {
        return getStandbyTimeDisplayTypeValue();
    }

    public Integer in() {
        return getStandbyTimeMax();
    }

    public void j1(String str) {
        this.facilityStatusValue = str;
    }

    public void jj(Integer num) {
        this.standbyTimeMin = num;
    }

    public Integer jn() {
        return getStandbyTimeMin();
    }

    /* JADX INFO: renamed from: k1, reason: from getter */
    public W getOperatings() {
        return this.operatings;
    }

    public void m1(W w) {
        this.operatings = w;
    }

    public void n1(String str) {
        this.facilityStatusMessage = str;
    }

    /* JADX INFO: renamed from: td, reason: from getter */
    public Integer getStandbyTimeMin() {
        return this.standbyTimeMin;
    }

    public String toString() {
        return "RestaurantConditionV5(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + bn() + ", facilityStatusMessage=" + an() + ", standbyTimeMin=" + jn() + ", standbyTimeMax=" + in() + ", standbyTimeDisplayTypeValue=" + hn() + ", flavor=" + cn() + ", standbyPassStatusValue=" + fn() + ", operatings=" + dn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ RestaurantConditionV5(long j, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, W w, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) != 0 ? null : num, (i & 32) != 0 ? null : num2, (i & 64) != 0 ? "NORMAL" : str4, (i & 128) != 0 ? null : str5, (i & 256) != 0 ? null : str6, (i & 512) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RestaurantConditionV5(long j, String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, String str6, W<RestaurantOperatingV5> w) {
        t.f(str, "facilityCode");
        t.f(str4, "standbyTimeDisplayTypeValue");
        t.f(w, "operatings");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        g(str);
        j1(str2);
        n1(str3);
        jj(num);
        Bk(num2);
        N1(str4);
        Aj(str5);
        Q3(str6);
        m1(w);
    }
}
