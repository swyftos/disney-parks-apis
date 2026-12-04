package U7;

import O7.L;
import android.content.Context;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import kotlin.Metadata;

/* JADX INFO: renamed from: U7.s, reason: from toString */
/* JADX INFO: compiled from: StandbyPassAttraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b'\u00104R\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b5\u0010\u001fR\u0014\u00107\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u001fR\u0014\u0010;\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"LU7/s;", "LU7/v;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "", "offerId", "Ljava/util/Date;", "startAt", "endAt", "", "conflicts", "caution", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/List;Ljava/lang/String;)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "selectedTicketNumbers", "", "K4", "(Ljava/util/List;)Z", "c", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "f", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Ljava/lang/String;", "g", "Ljava/util/Date;", "h", "()Ljava/util/Date;", "d", "e", "Ljava/util/List;", "()Ljava/util/List;", "c4", "G4", "analyticsName", "LP7/c;", "F4", "()LP7/c;", "mapItem", "D4", "()Z", "available", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StandbyPassAttraction implements v {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String offerId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Date startAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final Date endAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final List<String> conflicts;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final String caution;

    public StandbyPassAttraction(AttractionV2 attractionV2, String str, Date date, Date date2, List<String> list, String str2) {
        kotlin.jvm.internal.t.f(attractionV2, "facility");
        kotlin.jvm.internal.t.f(str, "offerId");
        kotlin.jvm.internal.t.f(date, "startAt");
        kotlin.jvm.internal.t.f(date2, "endAt");
        kotlin.jvm.internal.t.f(list, "conflicts");
        kotlin.jvm.internal.t.f(str2, "caution");
        this.facility = attractionV2;
        this.offerId = str;
        this.startAt = date;
        this.endAt = date2;
        this.conflicts = list;
        this.caution = str2;
    }

    public Integer B4() {
        return v.a.a(this);
    }

    public String C4(Context context) {
        return v.a.b(this, context);
    }

    public boolean D4() {
        return true;
    }

    public P7.c F4() {
        return L4();
    }

    public String G4() {
        return L4().Zm();
    }

    public W<AttractionEffect> H4() {
        return L4().dn();
    }

    public String I4(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        AttractionConditionV7 attractionConditionV7Cn = L4().cn();
        if (attractionConditionV7Cn != null && !ya.c.n(L4())) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5Q = ya.c.q(attractionConditionV7Cn, true, (Date) null, 2, (Object) null);
            if ((attractionConditionOperatingV5Q != null ? attractionConditionOperatingV5Q.an() : null) == L.OPEN_NOTICE) {
                return ya.c.y(attractionConditionV7Cn, context);
            }
        }
        return null;
    }

    public String J4(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        return ya.c.o(L4(), context);
    }

    public boolean K4(List<String> selectedTicketNumbers) {
        kotlin.jvm.internal.t.f(selectedTicketNumbers, "selectedTicketNumbers");
        return D4();
    }

    public W<Restriction> M4() {
        return L4().ln();
    }

    public final List<String> a() {
        return this.conflicts;
    }

    @Override // U7.v
    public String c(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        return context.getString(R$string.label_standby_pass_can_not_get_reason_attraction);
    }

    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final Date getEndAt() {
        return this.endAt;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StandbyPassAttraction)) {
            return false;
        }
        StandbyPassAttraction standbyPassAttraction = (StandbyPassAttraction) other;
        return kotlin.jvm.internal.t.a(this.facility, standbyPassAttraction.facility) && kotlin.jvm.internal.t.a(this.offerId, standbyPassAttraction.offerId) && kotlin.jvm.internal.t.a(this.startAt, standbyPassAttraction.startAt) && kotlin.jvm.internal.t.a(this.endAt, standbyPassAttraction.endAt) && kotlin.jvm.internal.t.a(this.conflicts, standbyPassAttraction.conflicts) && kotlin.jvm.internal.t.a(this.caution, standbyPassAttraction.caution);
    }

    /* JADX INFO: renamed from: f, reason: from getter and merged with bridge method [inline-methods] */
    public AttractionV2 L4() {
        return this.facility;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final Date getStartAt() {
        return this.startAt;
    }

    public int hashCode() {
        return (((((((((this.facility.hashCode() * 31) + this.offerId.hashCode()) * 31) + this.startAt.hashCode()) * 31) + this.endAt.hashCode()) * 31) + this.conflicts.hashCode()) * 31) + this.caution.hashCode();
    }

    public String toString() {
        return "StandbyPassAttraction(facility=" + this.facility + ", offerId=" + this.offerId + ", startAt=" + this.startAt + ", endAt=" + this.endAt + ", conflicts=" + this.conflicts + ", caution=" + this.caution + ")";
    }
}
