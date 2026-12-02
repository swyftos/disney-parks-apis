package jp.tokyodisneyresort.portalapp.domain.data;

import O7.EnumC0718k0;
import O7.EnumC0723o;
import io.realm.AbstractC1490c0;
import io.realm.G1;
import io.realm.W;
import io.realm.internal.o;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: EntertainmentConditionV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\"R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00108\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010>\u001a\u0004\u0018\u0001092\b\u00103\u001a\u0004\u0018\u0001098V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "premierAccessStatusValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "operatings", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "bn", "setFacilityStatusValue", "d", "an", "setFacilityStatusMessage", "e", "en", "setPremierAccessStatusValue", "f", "Lio/realm/W;", "cn", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "LO7/o;", "value", "Zm", "()LO7/o;", "setFacilityStatus", "(LO7/o;)V", "facilityStatus", "LO7/k0;", "dn", "()LO7/k0;", "setPremierAccessStatus", "(LO7/k0;)V", "premierAccessStatus", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntertainmentConditionV7 extends AbstractC1490c0 implements G1 {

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
    @c("premierAccessStatus")
    private String premierAccessStatusValue;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("operatings")
    private W<EntertainmentOperatingV7> operatings;

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentConditionV7() {
        this(0L, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void T5(String str) {
        this.premierAccessStatusValue = str;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public String getFacilityStatusMessage() {
        return this.facilityStatusMessage;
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

    public W<EntertainmentOperatingV7> cn() {
        return getOperatings();
    }

    public void d(long j) {
        this.id = j;
    }

    public EnumC0718k0 dn() {
        for (EnumC0718k0 enumC0718k0 : EnumC0718k0.values()) {
            if (t.a(enumC0718k0.getValue(), en())) {
                return enumC0718k0;
            }
        }
        return null;
    }

    public String en() {
        return getPremierAccessStatusValue();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntertainmentConditionV7)) {
            return false;
        }
        EntertainmentConditionV7 entertainmentConditionV7 = (EntertainmentConditionV7) other;
        return getId() == entertainmentConditionV7.getId() && t.a(a4(), entertainmentConditionV7.a4()) && t.a(bn(), entertainmentConditionV7.bn()) && t.a(an(), entertainmentConditionV7.an()) && t.a(en(), entertainmentConditionV7.en()) && t.a(cn(), entertainmentConditionV7.cn());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public long getId() {
        return getId();
    }

    public int hashCode() {
        return (((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (en() != null ? en().hashCode() : 0)) * 31) + cn().hashCode();
    }

    public void j1(String str) {
        this.facilityStatusValue = str;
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

    /* JADX INFO: renamed from: p4, reason: from getter */
    public String getPremierAccessStatusValue() {
        return this.premierAccessStatusValue;
    }

    public String toString() {
        return "EntertainmentConditionV7(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + bn() + ", facilityStatusMessage=" + an() + ", premierAccessStatusValue=" + en() + ", operatings=" + cn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntertainmentConditionV7(long j, String str, String str2, String str3, String str4, W w, int i, k kVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? "" : str, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? null : str3, (i & 16) == 0 ? str4 : null, (i & 32) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentConditionV7(long j, String str, String str2, String str3, String str4, W<EntertainmentOperatingV7> w) {
        t.f(str, "facilityCode");
        t.f(w, "operatings");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        d(j);
        g(str);
        j1(str2);
        n1(str3);
        T5(str4);
        m1(w);
    }
}
