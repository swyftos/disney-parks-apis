package jp.tokyodisneyresort.portalapp.domain.data;

import L7.EnumC1450k0;
import L7.EnumC1455o;
import io.realm.AbstractC3465c0;
import io.realm.H1;
import io.realm.W;
import io.realm.internal.o;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: EntertainmentConditionV7.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0096\b\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00038\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0010\"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010\"R$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010\u001f\u001a\u0004\b'\u0010\u0010\"\u0004\b(\u0010\"R$\u0010\t\u001a\u0004\u0018\u00010\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010\u0010\"\u0004\b+\u0010\"R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R(\u00108\u001a\u0004\u0018\u0001022\b\u00103\u001a\u0004\u0018\u0001028V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010>\u001a\u0004\u0018\u0001092\b\u00103\u001a\u0004\u0018\u0001098V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006?"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentConditionV7;", "Lio/realm/c0;", "", "", "id", "", "facilityCode", "facilityStatusValue", "facilityStatusMessage", "premierAccessStatusValue", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntertainmentOperatingV7;", "operatings", "<init>", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getId", "()J", "setId", "(J)V", "b", "Ljava/lang/String;", "a4", "setFacilityCode", "(Ljava/lang/String;)V", "c", "Hn", "setFacilityStatusValue", "d", "Gn", "setFacilityStatusMessage", "e", "Kn", "setPremierAccessStatusValue", "f", "Lio/realm/W;", "In", "()Lio/realm/W;", "setOperatings", "(Lio/realm/W;)V", "LL7/o;", "value", "Fn", "()LL7/o;", "setFacilityStatus", "(LL7/o;)V", "facilityStatus", "LL7/k0;", "Jn", "()LL7/k0;", "setPremierAccessStatus", "(LL7/k0;)V", "premierAccessStatus", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class EntertainmentConditionV7 extends AbstractC3465c0 implements H1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("id")
    private long id;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("facilityStatus")
    private String facilityStatusValue;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("facilityStatusMessage")
    private String facilityStatusMessage;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("premierAccessStatus")
    private String premierAccessStatusValue;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("operatings")
    private W<EntertainmentOperatingV7> operatings;

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentConditionV7() {
        this(0L, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public EnumC1455o Fn() {
        for (EnumC1455o enumC1455o : EnumC1455o.values()) {
            if (C4448t.a(enumC1455o.getValue(), Hn())) {
                return enumC1455o;
            }
        }
        return null;
    }

    public String Gn() {
        return getFacilityStatusMessage();
    }

    public String Hn() {
        return getFacilityStatusValue();
    }

    public W<EntertainmentOperatingV7> In() {
        return getOperatings();
    }

    public EnumC1450k0 Jn() {
        for (EnumC1450k0 enumC1450k0 : EnumC1450k0.values()) {
            if (C4448t.a(enumC1450k0.getValue(), Kn())) {
                return enumC1450k0;
            }
        }
        return null;
    }

    public String Kn() {
        return getPremierAccessStatusValue();
    }

    public void T5(String str) {
        this.premierAccessStatusValue = str;
    }

    /* JADX INFO: renamed from: Z0, reason: from getter */
    public String getFacilityStatusMessage() {
        return this.facilityStatusMessage;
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

    public void d(long j10) {
        this.id = j10;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntertainmentConditionV7)) {
            return false;
        }
        EntertainmentConditionV7 entertainmentConditionV7 = (EntertainmentConditionV7) other;
        return getId() == entertainmentConditionV7.getId() && C4448t.a(a4(), entertainmentConditionV7.a4()) && C4448t.a(Hn(), entertainmentConditionV7.Hn()) && C4448t.a(Gn(), entertainmentConditionV7.Gn()) && C4448t.a(Kn(), entertainmentConditionV7.Kn()) && C4448t.a(In(), entertainmentConditionV7.In());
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
        return (((((((((Long.hashCode(getId()) * 31) + a4().hashCode()) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Kn() != null ? Kn().hashCode() : 0)) * 31) + In().hashCode();
    }

    public void j1(String str) {
        this.facilityStatusValue = str;
    }

    /* JADX INFO: renamed from: k1, reason: from getter */
    public W getOperatings() {
        return this.operatings;
    }

    public void m1(W w10) {
        this.operatings = w10;
    }

    public void n1(String str) {
        this.facilityStatusMessage = str;
    }

    /* JADX INFO: renamed from: p4, reason: from getter */
    public String getPremierAccessStatusValue() {
        return this.premierAccessStatusValue;
    }

    public String toString() {
        return "EntertainmentConditionV7(id=" + getId() + ", facilityCode=" + a4() + ", facilityStatusValue=" + Hn() + ", facilityStatusMessage=" + Gn() + ", premierAccessStatusValue=" + Kn() + ", operatings=" + In() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ EntertainmentConditionV7(long j10, String str, String str2, String str3, String str4, W w10, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? "" : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) == 0 ? str4 : null, (i10 & 32) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EntertainmentConditionV7(long j10, String facilityCode, String str, String str2, String str3, W<EntertainmentOperatingV7> operatings) {
        C4448t.f(facilityCode, "facilityCode");
        C4448t.f(operatings, "operatings");
        if (this instanceof o) {
            ((o) this).jj();
        }
        d(j10);
        g(facilityCode);
        j1(str);
        n1(str2);
        T5(str3);
        m1(operatings);
    }
}
