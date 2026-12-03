package i8;

import O7.L;
import android.content.Context;
import g8.OpenState;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import kotlin.Metadata;
import kotlin.jvm.internal.t;
import ya.v;

/* JADX INFO: renamed from: i8.m, reason: from toString */
/* JADX INFO: compiled from: UnavailablePriorityPassAttraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\bH\u0016¢\u0006\u0004\b\r\u0010\u000bJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0017\u001a\u00020\u00162\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u00162\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010-\u001a\u00020\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010\u001aR\u0014\u00100\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/R\u0014\u00102\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u0010\u001aR\u0014\u00106\u001a\u0002038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u00105¨\u00067"}, d2 = {"Li8/m;", "LO8/c;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "Lg8/a;", "openState", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Lg8/a;)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "", "selectedTicketNumbers", "", "K4", "(Ljava/util/List;)Z", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "e", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Lg8/a;", "getOpenState", "()Lg8/a;", "c", "Ljava/lang/String;", "c4", "caution", "D4", "()Z", "available", "G4", "analyticsName", "LP7/c;", "F4", "()LP7/c;", "mapItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UnavailablePriorityPassAttraction implements O8.c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final OpenState openState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String caution;

    public UnavailablePriorityPassAttraction(AttractionV2 attractionV2, OpenState openState) {
        t.f(attractionV2, "facility");
        t.f(openState, "openState");
        this.facility = attractionV2;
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
        return false;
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
        return false;
    }

    public W<Restriction> M4() {
        return L4().ln();
    }

    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    /* JADX INFO: renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
    public AttractionV2 L4() {
        return this.facility;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UnavailablePriorityPassAttraction)) {
            return false;
        }
        UnavailablePriorityPassAttraction unavailablePriorityPassAttraction = (UnavailablePriorityPassAttraction) other;
        return t.a(this.facility, unavailablePriorityPassAttraction.facility) && t.a(this.openState, unavailablePriorityPassAttraction.openState);
    }

    public int hashCode() {
        return (this.facility.hashCode() * 31) + this.openState.hashCode();
    }

    public String toString() {
        return "UnavailablePriorityPassAttraction(facility=" + this.facility + ", openState=" + this.openState + ")";
    }
}
