package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1631y0;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: FastPassEntitlementResponseV6.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0096\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010%\u001a\u0004\b7\u0010'\"\u0004\b8\u0010)¨\u00069"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "Lio/realm/c0;", "Ljava/util/Date;", "currentDateTime", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "standards", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "nonStandards", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "premierAccesses", "Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "sbpAttractionsSelectionTime", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "premierAccessesSelectionTime", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "priorityPassesSelectionTime", "<init>", "(Ljava/util/Date;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "Zm", "()Ljava/util/Date;", "setCurrentDateTime", "(Ljava/util/Date;)V", "b", "Lio/realm/W;", "fn", "()Lio/realm/W;", "setStandards", "(Lio/realm/W;)V", "c", "an", "setNonStandards", "d", "bn", "setPremierAccesses", "e", "en", "setSbpAttractionsSelectionTime", "f", "cn", "setPremierAccessesSelectionTime", "g", "dn", "setPriorityPassesSelectionTime", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassEntitlementResponseV6 extends AbstractC1490c0 implements InterfaceC1631y0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("currentDateTime")
    private Date currentDateTime;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("standards")
    private W<FastPassStandardV2> standards;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("nonStandards")
    private W<FastPassNonStandardV3> nonStandards;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("premierAccesses")
    private W<PremierAccessContentV3> premierAccesses;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("sbpAttractionsSelectionTime")
    private W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("premierAccessesSelectionTime")
    private W<PremierAccessSelectionTime> premierAccessesSelectionTime;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @c("priorityPassesSelectionTime")
    private W<PriorityPassSelectionTime> priorityPassesSelectionTime;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassEntitlementResponseV6() {
        this(null, null, null, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX INFO: renamed from: Bi, reason: from getter */
    public W getPremierAccesses() {
        return this.premierAccesses;
    }

    public void C9(Date date) {
        this.currentDateTime = date;
    }

    /* JADX INFO: renamed from: Lm, reason: from getter */
    public W getNonStandards() {
        return this.nonStandards;
    }

    /* JADX INFO: renamed from: Pl, reason: from getter */
    public W getSbpAttractionsSelectionTime() {
        return this.sbpAttractionsSelectionTime;
    }

    public void Td(W w) {
        this.priorityPassesSelectionTime = w;
    }

    /* JADX INFO: renamed from: V7, reason: from getter */
    public Date getCurrentDateTime() {
        return this.currentDateTime;
    }

    public void We(W w) {
        this.nonStandards = w;
    }

    public Date Zm() {
        return getCurrentDateTime();
    }

    public W<FastPassNonStandardV3> an() {
        return getNonStandards();
    }

    public W<PremierAccessContentV3> bn() {
        return getPremierAccesses();
    }

    public W<PremierAccessSelectionTime> cn() {
        return getPremierAccessesSelectionTime();
    }

    public W<PriorityPassSelectionTime> dn() {
        return getPriorityPassesSelectionTime();
    }

    public W<SbpAttractionSelectionTime> en() {
        return getSbpAttractionsSelectionTime();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassEntitlementResponseV6)) {
            return false;
        }
        FastPassEntitlementResponseV6 fastPassEntitlementResponseV6 = (FastPassEntitlementResponseV6) other;
        return t.a(Zm(), fastPassEntitlementResponseV6.Zm()) && t.a(fn(), fastPassEntitlementResponseV6.fn()) && t.a(an(), fastPassEntitlementResponseV6.an()) && t.a(bn(), fastPassEntitlementResponseV6.bn()) && t.a(en(), fastPassEntitlementResponseV6.en()) && t.a(cn(), fastPassEntitlementResponseV6.cn()) && t.a(dn(), fastPassEntitlementResponseV6.dn());
    }

    public W<FastPassStandardV2> fn() {
        return getStandards();
    }

    public int hashCode() {
        return (((((((((((Zm().hashCode() * 31) + fn().hashCode()) * 31) + an().hashCode()) * 31) + bn().hashCode()) * 31) + en().hashCode()) * 31) + cn().hashCode()) * 31) + dn().hashCode();
    }

    public void la(W w) {
        this.premierAccessesSelectionTime = w;
    }

    /* JADX INFO: renamed from: q8, reason: from getter */
    public W getPremierAccessesSelectionTime() {
        return this.premierAccessesSelectionTime;
    }

    /* JADX INFO: renamed from: q9, reason: from getter */
    public W getPriorityPassesSelectionTime() {
        return this.priorityPassesSelectionTime;
    }

    public void rd(W w) {
        this.premierAccesses = w;
    }

    /* JADX INFO: renamed from: re, reason: from getter */
    public W getStandards() {
        return this.standards;
    }

    public String toString() {
        return "FastPassEntitlementResponseV6(currentDateTime=" + Zm() + ", standards=" + fn() + ", nonStandards=" + an() + ", premierAccesses=" + bn() + ", sbpAttractionsSelectionTime=" + en() + ", premierAccessesSelectionTime=" + cn() + ", priorityPassesSelectionTime=" + dn() + ")";
    }

    public void u8(W w) {
        this.standards = w;
    }

    public void y9(W w) {
        this.sbpAttractionsSelectionTime = w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassEntitlementResponseV6(Date date, W w, W w2, W w3, W w8, W w9, W w10, int i, k kVar) {
        this((i & 1) != 0 ? new Date() : date, (i & 2) != 0 ? new W() : w, (i & 4) != 0 ? new W() : w2, (i & 8) != 0 ? new W() : w3, (i & 16) != 0 ? new W() : w8, (i & 32) != 0 ? new W() : w9, (i & 64) != 0 ? new W() : w10);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassEntitlementResponseV6(Date date, W<FastPassStandardV2> w, W<FastPassNonStandardV3> w2, W<PremierAccessContentV3> w3, W<SbpAttractionSelectionTime> w8, W<PremierAccessSelectionTime> w9, W<PriorityPassSelectionTime> w10) {
        t.f(date, "currentDateTime");
        t.f(w, "standards");
        t.f(w2, "nonStandards");
        t.f(w3, "premierAccesses");
        t.f(w8, "sbpAttractionsSelectionTime");
        t.f(w9, "premierAccessesSelectionTime");
        t.f(w10, "priorityPassesSelectionTime");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        C9(date);
        u8(w);
        We(w2);
        rd(w3);
        y9(w8);
        la(w9);
        Td(w10);
    }
}
