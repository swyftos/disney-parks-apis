package R7;

import android.content.Context;
import io.realm.W;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5711c;

/* JADX INFO: renamed from: R7.x, reason: from toString */
/* JADX INFO: compiled from: StandbyPassRestaurant.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\fH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u001d\u0010\u0018\u001a\u00020\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001cR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010+\u001a\u0004\b,\u0010-R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u00103\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u001cR\u0014\u00107\u001a\u0002048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, d2 = {"LR7/x;", "LR7/v;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "", "caution", "", "available", "", "conflicts", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;Ljava/lang/String;ZLjava/util/List;)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "selectedTicketNumbers", "K4", "(Ljava/util/List;)Z", "c", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "e", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Ljava/lang/String;", "c4", "Z", "D4", "()Z", "d", "Ljava/util/List;", "getConflicts", "()Ljava/util/List;", "G4", "analyticsName", "LM7/c;", "F4", "()LM7/c;", "mapItem", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class StandbyPassRestaurant implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final String caution;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean available;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> conflicts;

    public StandbyPassRestaurant(AttractionV2 facility, String caution, boolean z10, List<String> conflicts) {
        C4448t.f(facility, "facility");
        C4448t.f(caution, "caution");
        C4448t.f(conflicts, "conflicts");
        this.facility = facility;
        this.caution = caution;
        this.available = z10;
        this.conflicts = conflicts;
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
    /* JADX INFO: renamed from: D4, reason: from getter */
    public boolean getAvailable() {
        return this.available;
    }

    @Override // N8.c
    public M7.c F4() {
        return getFacility();
    }

    @Override // N8.c
    public String G4() {
        return getFacility().Fn();
    }

    @Override // N8.c
    public W<AttractionEffect> H4() {
        return getFacility().Jn();
    }

    @Override // N8.c
    public String I4(Context context) {
        C4448t.f(context, "context");
        return C5711c.h(getFacility(), context);
    }

    @Override // N8.c
    public String J4(Context context) {
        C4448t.f(context, "context");
        return C5711c.o(getFacility(), context);
    }

    @Override // N8.c
    public boolean K4(List<String> selectedTicketNumbers) {
        C4448t.f(selectedTicketNumbers, "selectedTicketNumbers");
        if (selectedTicketNumbers.isEmpty()) {
            return getAvailable();
        }
        return getAvailable() && !this.conflicts.containsAll(selectedTicketNumbers);
    }

    @Override // N8.c
    public W<Restriction> M4() {
        return getFacility().Rn();
    }

    @Override // R7.v
    public String c(Context context) {
        C4448t.f(context, "context");
        return context.getString(R$string.label_standby_pass_can_not_get_reason_shop_or_restaurant);
    }

    @Override // N8.c
    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    @Override // N8.c
    /* JADX INFO: renamed from: e, reason: from getter */
    public AttractionV2 getFacility() {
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
        return C4448t.a(this.facility, standbyPassRestaurant.facility) && C4448t.a(this.caution, standbyPassRestaurant.caution) && this.available == standbyPassRestaurant.available && C4448t.a(this.conflicts, standbyPassRestaurant.conflicts);
    }

    public int hashCode() {
        return (((((this.facility.hashCode() * 31) + this.caution.hashCode()) * 31) + Boolean.hashCode(this.available)) * 31) + this.conflicts.hashCode();
    }

    public String toString() {
        return "StandbyPassRestaurant(facility=" + this.facility + ", caution=" + this.caution + ", available=" + this.available + ", conflicts=" + this.conflicts + ")";
    }
}
