package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3612y0;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassNonStandardV3;
import jp.tokyodisneyresort.portalapp.domain.data.FastPassStandardV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessContentV3;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassSelectionTime;
import jp.tokyodisneyresort.portalapp.domain.data.SbpAttractionSelectionTime;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: FastPassEntitlementResponseV6.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0096\b\u0018\u00002\u00020\u0001Bq\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u0004\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R(\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b*\u0010%\u001a\u0004\b+\u0010'\"\u0004\b,\u0010)R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b-\u0010%\u001a\u0004\b.\u0010'\"\u0004\b/\u0010)R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b0\u0010%\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u0010%\u001a\u0004\b4\u0010'\"\u0004\b5\u0010)R(\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b6\u0010%\u001a\u0004\b7\u0010'\"\u0004\b8\u0010)¨\u00069"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/FastPassEntitlementResponseV6;", "Lio/realm/c0;", "Ljava/util/Date;", "currentDateTime", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassStandardV2;", "standards", "Ljp/tokyodisneyresort/portalapp/domain/data/FastPassNonStandardV3;", "nonStandards", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessContentV3;", "premierAccesses", "Ljp/tokyodisneyresort/portalapp/domain/data/SbpAttractionSelectionTime;", "sbpAttractionsSelectionTime", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessSelectionTime;", "premierAccessesSelectionTime", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassSelectionTime;", "priorityPassesSelectionTime", "<init>", "(Ljava/util/Date;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;Lio/realm/W;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/Date;", "Fn", "()Ljava/util/Date;", "setCurrentDateTime", "(Ljava/util/Date;)V", "b", "Lio/realm/W;", "Ln", "()Lio/realm/W;", "setStandards", "(Lio/realm/W;)V", "c", "Gn", "setNonStandards", "d", "Hn", "setPremierAccesses", "e", "Kn", "setSbpAttractionsSelectionTime", "f", "In", "setPremierAccessesSelectionTime", "g", "Jn", "setPriorityPassesSelectionTime", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class FastPassEntitlementResponseV6 extends AbstractC3465c0 implements InterfaceC3612y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("currentDateTime")
    private Date currentDateTime;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("standards")
    private W<FastPassStandardV2> standards;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("nonStandards")
    private W<FastPassNonStandardV3> nonStandards;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("premierAccesses")
    private W<PremierAccessContentV3> premierAccesses;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("sbpAttractionsSelectionTime")
    private W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("premierAccessesSelectionTime")
    private W<PremierAccessSelectionTime> premierAccessesSelectionTime;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("priorityPassesSelectionTime")
    private W<PriorityPassSelectionTime> priorityPassesSelectionTime;

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassEntitlementResponseV6() {
        this(null, null, null, null, null, null, null, 127, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    public void F9(W w10) {
        this.sbpAttractionsSelectionTime = w10;
    }

    public void Fd(W w10) {
        this.premierAccesses = w10;
    }

    public Date Fn() {
        return getCurrentDateTime();
    }

    /* JADX INFO: renamed from: Ge, reason: from getter */
    public W getStandards() {
        return this.standards;
    }

    public W<FastPassNonStandardV3> Gn() {
        return getNonStandards();
    }

    public W<PremierAccessContentV3> Hn() {
        return getPremierAccesses();
    }

    public W<PremierAccessSelectionTime> In() {
        return getPremierAccessesSelectionTime();
    }

    public void J9(Date date) {
        this.currentDateTime = date;
    }

    public W<PriorityPassSelectionTime> Jn() {
        return getPriorityPassesSelectionTime();
    }

    public W<SbpAttractionSelectionTime> Kn() {
        return getSbpAttractionsSelectionTime();
    }

    public W<FastPassStandardV2> Ln() {
        return getStandards();
    }

    /* JADX INFO: renamed from: Y7, reason: from getter */
    public Date getCurrentDateTime() {
        return this.currentDateTime;
    }

    /* JADX INFO: renamed from: Zi, reason: from getter */
    public W getPremierAccesses() {
        return this.premierAccesses;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FastPassEntitlementResponseV6)) {
            return false;
        }
        FastPassEntitlementResponseV6 fastPassEntitlementResponseV6 = (FastPassEntitlementResponseV6) other;
        return C4448t.a(Fn(), fastPassEntitlementResponseV6.Fn()) && C4448t.a(Ln(), fastPassEntitlementResponseV6.Ln()) && C4448t.a(Gn(), fastPassEntitlementResponseV6.Gn()) && C4448t.a(Hn(), fastPassEntitlementResponseV6.Hn()) && C4448t.a(Kn(), fastPassEntitlementResponseV6.Kn()) && C4448t.a(In(), fastPassEntitlementResponseV6.In()) && C4448t.a(Jn(), fastPassEntitlementResponseV6.Jn());
    }

    public int hashCode() {
        return (((((((((((Fn().hashCode() * 31) + Ln().hashCode()) * 31) + Gn().hashCode()) * 31) + Hn().hashCode()) * 31) + Kn().hashCode()) * 31) + In().hashCode()) * 31) + Jn().hashCode();
    }

    public void he(W w10) {
        this.priorityPassesSelectionTime = w10;
    }

    public void mf(W w10) {
        this.nonStandards = w10;
    }

    /* JADX INFO: renamed from: rn, reason: from getter */
    public W getNonStandards() {
        return this.nonStandards;
    }

    public void sa(W w10) {
        this.premierAccessesSelectionTime = w10;
    }

    /* JADX INFO: renamed from: sm, reason: from getter */
    public W getSbpAttractionsSelectionTime() {
        return this.sbpAttractionsSelectionTime;
    }

    public String toString() {
        return "FastPassEntitlementResponseV6(currentDateTime=" + Fn() + ", standards=" + Ln() + ", nonStandards=" + Gn() + ", premierAccesses=" + Hn() + ", sbpAttractionsSelectionTime=" + Kn() + ", premierAccessesSelectionTime=" + In() + ", priorityPassesSelectionTime=" + Jn() + ")";
    }

    /* JADX INFO: renamed from: u8, reason: from getter */
    public W getPremierAccessesSelectionTime() {
        return this.premierAccessesSelectionTime;
    }

    /* JADX INFO: renamed from: u9, reason: from getter */
    public W getPriorityPassesSelectionTime() {
        return this.priorityPassesSelectionTime;
    }

    public void y8(W w10) {
        this.standards = w10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ FastPassEntitlementResponseV6(Date date, W w10, W w11, W w12, W w13, W w14, W w15, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? new Date() : date, (i10 & 2) != 0 ? new W() : w10, (i10 & 4) != 0 ? new W() : w11, (i10 & 8) != 0 ? new W() : w12, (i10 & 16) != 0 ? new W() : w13, (i10 & 32) != 0 ? new W() : w14, (i10 & 64) != 0 ? new W() : w15);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FastPassEntitlementResponseV6(Date currentDateTime, W<FastPassStandardV2> standards, W<FastPassNonStandardV3> nonStandards, W<PremierAccessContentV3> premierAccesses, W<SbpAttractionSelectionTime> sbpAttractionsSelectionTime, W<PremierAccessSelectionTime> premierAccessesSelectionTime, W<PriorityPassSelectionTime> priorityPassesSelectionTime) {
        C4448t.f(currentDateTime, "currentDateTime");
        C4448t.f(standards, "standards");
        C4448t.f(nonStandards, "nonStandards");
        C4448t.f(premierAccesses, "premierAccesses");
        C4448t.f(sbpAttractionsSelectionTime, "sbpAttractionsSelectionTime");
        C4448t.f(premierAccessesSelectionTime, "premierAccessesSelectionTime");
        C4448t.f(priorityPassesSelectionTime, "priorityPassesSelectionTime");
        if (this instanceof o) {
            ((o) this).jj();
        }
        J9(currentDateTime);
        y8(standards);
        mf(nonStandards);
        Fd(premierAccesses);
        F9(sbpAttractionsSelectionTime);
        sa(premierAccessesSelectionTime);
        he(priorityPassesSelectionTime);
    }
}
