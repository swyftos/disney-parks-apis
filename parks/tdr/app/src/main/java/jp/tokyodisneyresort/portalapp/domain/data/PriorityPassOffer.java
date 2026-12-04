package jp.tokyodisneyresort.portalapp.domain.data;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1609t3;
import io.realm.W;
import io.realm.internal.o;
import java.util.Date;
import jp.tokyodisneyresort.portalapp.domain.realm.primitives.RealmString;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: PriorityPassOffer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0096\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000f\"\u0004\b\u001b\u0010\u001cR\"\u0010\u0004\u001a\u00020\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u000f\"\u0004\b\u001f\u0010\u001cR\"\u0010\u0006\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00058\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b&\u0010!\u001a\u0004\b'\u0010#\"\u0004\b(\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u000f\"\u0004\b+\u0010\u001cR(\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassOffer;", "Lio/realm/c0;", "", "offerId", "facilityCode", "Ljava/util/Date;", "startAt", "endAt", "caution", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/realm/primitives/RealmString;", "conflicts", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Lio/realm/W;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "bn", "setOfferId", "(Ljava/lang/String;)V", "b", "a4", "setFacilityCode", "c", "Ljava/util/Date;", "cn", "()Ljava/util/Date;", "setStartAt", "(Ljava/util/Date;)V", "d", "an", "setEndAt", "e", "c4", "setCaution", "f", "Lio/realm/W;", "Zm", "()Lio/realm/W;", "setConflicts", "(Lio/realm/W;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class PriorityPassOffer extends AbstractC1490c0 implements InterfaceC1609t3 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("offerId")
    private String offerId;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("facilityCode")
    private String facilityCode;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("startAt")
    private Date startAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("endAt")
    private Date endAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("caution")
    private String caution;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @c("conflicts")
    private W<RealmString> conflicts;

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassOffer() {
        this(null, null, null, null, null, null, 63, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void B(Date date) {
        this.startAt = date;
    }

    public void E(Date date) {
        this.endAt = date;
    }

    /* JADX INFO: renamed from: F, reason: from getter */
    public Date getEndAt() {
        return this.endAt;
    }

    public void G(String str) {
        this.caution = str;
    }

    /* JADX INFO: renamed from: J, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public void X0(String str) {
        this.offerId = str;
    }

    public W<RealmString> Zm() {
        return getConflicts();
    }

    public String a4() {
        return getFacilityCode();
    }

    public Date an() {
        return getEndAt();
    }

    public String bn() {
        return getOfferId();
    }

    public String c4() {
        return getCaution();
    }

    public Date cn() {
        return getStartAt();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassOffer)) {
            return false;
        }
        PriorityPassOffer priorityPassOffer = (PriorityPassOffer) other;
        return t.a(bn(), priorityPassOffer.bn()) && t.a(a4(), priorityPassOffer.a4()) && t.a(cn(), priorityPassOffer.cn()) && t.a(an(), priorityPassOffer.an()) && t.a(c4(), priorityPassOffer.c4()) && t.a(Zm(), priorityPassOffer.Zm());
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public String getFacilityCode() {
        return this.facilityCode;
    }

    public void g(String str) {
        this.facilityCode = str;
    }

    public int hashCode() {
        return (((((((((bn().hashCode() * 31) + a4().hashCode()) * 31) + cn().hashCode()) * 31) + an().hashCode()) * 31) + (c4() == null ? 0 : c4().hashCode())) * 31) + Zm().hashCode();
    }

    /* JADX INFO: renamed from: p1, reason: from getter */
    public String getOfferId() {
        return this.offerId;
    }

    public void t2(W w) {
        this.conflicts = w;
    }

    public String toString() {
        return "PriorityPassOffer(offerId=" + bn() + ", facilityCode=" + a4() + ", startAt=" + cn() + ", endAt=" + an() + ", caution=" + c4() + ", conflicts=" + Zm() + ")";
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public Date getStartAt() {
        return this.startAt;
    }

    /* JADX INFO: renamed from: w2, reason: from getter */
    public W getConflicts() {
        return this.conflicts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ PriorityPassOffer(String str, String str2, Date date, Date date2, String str3, W w, int i, k kVar) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? new Date() : date, (i & 8) != 0 ? new Date() : date2, (i & 16) != 0 ? null : str3, (i & 32) != 0 ? new W() : w);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PriorityPassOffer(String str, String str2, Date date, Date date2, String str3, W<RealmString> w) {
        t.f(str, "offerId");
        t.f(str2, "facilityCode");
        t.f(date, "startAt");
        t.f(date2, "endAt");
        t.f(w, "conflicts");
        if (this instanceof o) {
            ((o) this).Ki();
        }
        X0(str);
        g(str2);
        B(date);
        E(date2);
        G(str3);
        t2(w);
    }
}
