package i8;

import O7.L;
import android.content.Context;
import g8.OpenState;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import jp.tokyodisneyresort.portalapp.utils.M;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import ya.v;

/* JADX INFO: renamed from: i8.a, reason: from toString */
/* JADX INFO: compiled from: PriorityPassAttraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0011J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\u001d\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u0017J\u0015\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001f\u0010\u0017J\u0010\u0010 \u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010#\u001a\u00020\"HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u001b2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010!R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b4\u00101\u001a\u0004\b5\u00103R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010.\u001a\u0004\b6\u0010!R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u00107\u001a\u0004\b8\u00109R\u001a\u0010;\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010.\u001a\u0004\b:\u0010!R\u0014\u0010=\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010!R\u0014\u0010A\u001a\u00020>8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Li8/a;", "LO8/c;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "", "offerId", "Ljava/util/Date;", "startAt", "endAt", "priorityPassCaution", "Lg8/a;", "openState", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Ljava/lang/String;Ljava/util/Date;Ljava/util/Date;Ljava/lang/String;Lg8/a;)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "", "selectedTicketNumbers", "", "K4", "(Ljava/util/List;)Z", "f", "e", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "g", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Ljava/lang/String;", "h", "c", "Ljava/util/Date;", "j", "()Ljava/util/Date;", "d", "getEndAt", "i", "Lg8/a;", "getOpenState", "()Lg8/a;", "c4", "caution", "G4", "analyticsName", "LP7/c;", "F4", "()LP7/c;", "mapItem", "D4", "()Z", "available", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PriorityPassAttraction implements O8.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String offerId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final Date startAt;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final Date endAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String priorityPassCaution;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final OpenState openState;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final String caution;

    public PriorityPassAttraction(AttractionV2 attractionV2, String str, Date date, Date date2, String str2, OpenState openState) {
        t.f(attractionV2, "facility");
        t.f(str, "offerId");
        t.f(date, "startAt");
        t.f(date2, "endAt");
        t.f(openState, "openState");
        this.facility = attractionV2;
        this.offerId = str;
        this.startAt = date;
        this.endAt = date2;
        this.priorityPassCaution = str2;
        this.openState = openState;
        this.caution = ya.c.u(L4());
    }

    public Integer B4() {
        return O8.c.a.c(this);
    }

    public String C4(Context context) {
        return O8.c.a.d(this, context);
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
        t.f(context, "context");
        AttractionConditionV7 attractionConditionV7Cn = L4().cn();
        if (attractionConditionV7Cn != null) {
            boolean zM = v.m(L4(), this.openState);
            if (!ya.c.n(L4())) {
                AttractionConditionOperatingV5 attractionConditionOperatingV5Q = ya.c.q(attractionConditionV7Cn, zM, (Date) null, 2, (Object) null);
                if ((attractionConditionOperatingV5Q != null ? attractionConditionOperatingV5Q.an() : null) == L.OPEN_NOTICE) {
                    return ya.c.y(attractionConditionV7Cn, context);
                }
            }
        }
        return null;
    }

    public String J4(Context context) {
        t.f(context, "context");
        return ya.c.o(L4(), context);
    }

    public boolean K4(List<String> selectedTicketNumbers) {
        t.f(selectedTicketNumbers, "selectedTicketNumbers");
        return D4();
    }

    public W<Restriction> M4() {
        return L4().ln();
    }

    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    public final String e(Context context) {
        t.f(context, "context");
        Date date = this.endAt;
        String string = context.getString(R$string.label_time);
        t.e(string, "getString(...)");
        return M.a(date, string);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriorityPassAttraction)) {
            return false;
        }
        PriorityPassAttraction priorityPassAttraction = (PriorityPassAttraction) other;
        return t.a(this.facility, priorityPassAttraction.facility) && t.a(this.offerId, priorityPassAttraction.offerId) && t.a(this.startAt, priorityPassAttraction.startAt) && t.a(this.endAt, priorityPassAttraction.endAt) && t.a(this.priorityPassCaution, priorityPassAttraction.priorityPassCaution) && t.a(this.openState, priorityPassAttraction.openState);
    }

    public final String f(Context context) {
        t.f(context, "context");
        Date date = this.startAt;
        String string = context.getString(R$string.label_time);
        t.e(string, "getString(...)");
        return M.a(date, string);
    }

    /* JADX INFO: renamed from: g, reason: from getter and merged with bridge method [inline-methods] */
    public AttractionV2 L4() {
        return this.facility;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final String getOfferId() {
        return this.offerId;
    }

    public int hashCode() {
        int iHashCode = ((((((this.facility.hashCode() * 31) + this.offerId.hashCode()) * 31) + this.startAt.hashCode()) * 31) + this.endAt.hashCode()) * 31;
        String str = this.priorityPassCaution;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.openState.hashCode();
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getPriorityPassCaution() {
        return this.priorityPassCaution;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final Date getStartAt() {
        return this.startAt;
    }

    public String toString() {
        return "PriorityPassAttraction(facility=" + this.facility + ", offerId=" + this.offerId + ", startAt=" + this.startAt + ", endAt=" + this.endAt + ", priorityPassCaution=" + this.priorityPassCaution + ", openState=" + this.openState + ")";
    }
}
