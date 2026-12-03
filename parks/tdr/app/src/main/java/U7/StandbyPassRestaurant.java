package U7;

import android.content.Context;
import io.realm.W;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import kotlin.Metadata;

/* JADX INFO: renamed from: U7.x, reason: from toString */
/* JADX INFO: compiled from: StandbyPassRestaurant.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010+\u001a\u0004\b,\u0010-R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00103\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u001cR\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"LU7/x;", "LU7/v;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "", "caution", "", "available", "", "conflicts", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Ljava/lang/String;ZLjava/util/List;)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "selectedTicketNumbers", "K4", "(Ljava/util/List;)Z", "c", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "e", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Ljava/lang/String;", "c4", "Z", "D4", "()Z", "d", "Ljava/util/List;", "getConflicts", "()Ljava/util/List;", "G4", "analyticsName", "LP7/c;", "F4", "()LP7/c;", "mapItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StandbyPassRestaurant implements v {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String caution;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean available;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final List<String> conflicts;

    public StandbyPassRestaurant(AttractionV2 attractionV2, String str, boolean z, List<String> list) {
        kotlin.jvm.internal.t.f(attractionV2, "facility");
        kotlin.jvm.internal.t.f(str, "caution");
        kotlin.jvm.internal.t.f(list, "conflicts");
        this.facility = attractionV2;
        this.caution = str;
        this.available = z;
        this.conflicts = list;
    }

    public Integer B4() {
        return v.a.a(this);
    }

    public String C4(Context context) {
        return v.a.b(this, context);
    }

    /* JADX INFO: renamed from: D4, reason: from getter */
    public boolean getAvailable() {
        return this.available;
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
        return ya.c.h(L4(), context);
    }

    public String J4(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        return ya.c.o(L4(), context);
    }

    public boolean K4(List<String> selectedTicketNumbers) {
        kotlin.jvm.internal.t.f(selectedTicketNumbers, "selectedTicketNumbers");
        if (selectedTicketNumbers.isEmpty()) {
            return getAvailable();
        }
        return getAvailable() && !this.conflicts.containsAll(selectedTicketNumbers);
    }

    public W<Restriction> M4() {
        return L4().ln();
    }

    @Override // U7.v
    public String c(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        return context.getString(R$string.label_standby_pass_can_not_get_reason_shop_or_restaurant);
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
        if (!(other instanceof StandbyPassRestaurant)) {
            return false;
        }
        StandbyPassRestaurant standbyPassRestaurant = (StandbyPassRestaurant) other;
        return kotlin.jvm.internal.t.a(this.facility, standbyPassRestaurant.facility) && kotlin.jvm.internal.t.a(this.caution, standbyPassRestaurant.caution) && this.available == standbyPassRestaurant.available && kotlin.jvm.internal.t.a(this.conflicts, standbyPassRestaurant.conflicts);
    }

    public int hashCode() {
        return (((((this.facility.hashCode() * 31) + this.caution.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31) + this.conflicts.hashCode();
    }

    public String toString() {
        return "StandbyPassRestaurant(facility=" + this.facility + ", caution=" + this.caution + ", available=" + this.available + ", conflicts=" + this.conflicts + ")";
    }
}
