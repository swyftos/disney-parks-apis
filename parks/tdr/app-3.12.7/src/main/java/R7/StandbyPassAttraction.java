package R7;

import L7.L;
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
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5711c;

/* JADX INFO: renamed from: R7.s, reason: from toString */
/* JADX INFO: compiled from: StandbyPassAttraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t\u0012\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u001d\u0010\u0017J\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u001a2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b2\u00100R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b'\u00104R\u001a\u0010\u000b\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010,\u001a\u0004\b5\u0010\u001fR\u0014\u00107\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010\u001fR\u0014\u0010;\u001a\u0002088VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020\u001a8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=¨\u0006?"}, d2 = {"LR7/s;", "LR7/v;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "", "offerId", "Ljava/util/Date;", "startAt", "endAt", "", "conflicts", "caution", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/util/List;Ljava/lang/String;)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "selectedTicketNumbers", "", "K4", "(Ljava/util/List;)Z", "c", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "f", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Ljava/lang/String;", "g", "Ljava/util/Date;", "h", "()Ljava/util/Date;", "d", "e", "Ljava/util/List;", "()Ljava/util/List;", "c4", "G4", "analyticsName", "LM7/c;", "F4", "()LM7/c;", "mapItem", "D4", "()Z", "available", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StandbyPassAttraction implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String offerId;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date startAt;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final Date endAt;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> conflicts;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final String caution;

    public StandbyPassAttraction(AttractionV2 facility, String offerId, Date startAt, Date endAt, List<String> conflicts, String caution) {
        C4448t.f(facility, "facility");
        C4448t.f(offerId, "offerId");
        C4448t.f(startAt, "startAt");
        C4448t.f(endAt, "endAt");
        C4448t.f(conflicts, "conflicts");
        C4448t.f(caution, "caution");
        this.facility = facility;
        this.offerId = offerId;
        this.startAt = startAt;
        this.endAt = endAt;
        this.conflicts = conflicts;
        this.caution = caution;
    }

    @Override // N8.c
    public Integer B4() {
        return v.a.a(this);
    }

    @Override // N8.c
    public String C4(Context context) {
        return v.a.b(this, context);
    }

    @Override // N8.c
    public boolean D4() {
        return true;
    }

    @Override // N8.c
    public M7.c F4() {
        return L4();
    }

    @Override // N8.c
    public String G4() {
        return L4().Fn();
    }

    @Override // N8.c
    public W<AttractionEffect> H4() {
        return L4().Jn();
    }

    @Override // N8.c
    public String I4(Context context) {
        C4448t.f(context, "context");
        AttractionConditionV7 attractionConditionV7In = L4().In();
        if (attractionConditionV7In != null && !C5711c.n(L4())) {
            AttractionConditionOperatingV5 attractionConditionOperatingV5Q = C5711c.q(attractionConditionV7In, true, null, 2, null);
            if ((attractionConditionOperatingV5Q != null ? attractionConditionOperatingV5Q.Gn() : null) == L.OPEN_NOTICE) {
                return C5711c.y(attractionConditionV7In, context);
            }
        }
        return null;
    }

    @Override // N8.c
    public String J4(Context context) {
        C4448t.f(context, "context");
        return C5711c.o(L4(), context);
    }

    @Override // N8.c
    public boolean K4(List<String> selectedTicketNumbers) {
        C4448t.f(selectedTicketNumbers, "selectedTicketNumbers");
        return D4();
    }

    @Override // N8.c
    public W<Restriction> M4() {
        return L4().Rn();
    }

    public final List<String> a() {
        return this.conflicts;
    }

    @Override // R7.v
    public String c(Context context) {
        C4448t.f(context, "context");
        return context.getString(R$string.label_standby_pass_can_not_get_reason_attraction);
    }

    @Override // N8.c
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
        return C4448t.a(this.facility, standbyPassAttraction.facility) && C4448t.a(this.offerId, standbyPassAttraction.offerId) && C4448t.a(this.startAt, standbyPassAttraction.startAt) && C4448t.a(this.endAt, standbyPassAttraction.endAt) && C4448t.a(this.conflicts, standbyPassAttraction.conflicts) && C4448t.a(this.caution, standbyPassAttraction.caution);
    }

    @Override // N8.c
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
