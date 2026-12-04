package h8;

import android.content.Context;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.t;

/* JADX INFO: renamed from: h8.a, reason: from toString */
/* JADX INFO: compiled from: PremierAccessAttraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\"\u0010\u001fJ\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010$\"\u0004\b4\u00105R\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u00102\u001a\u0004\b6\u0010$\"\u0004\b7\u00105R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u00108\u001a\u0004\b9\u0010\u001fR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b)\u0010<R\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\b-\u0010$R\u0014\u0010?\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u001fR\u0014\u0010C\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lh8/a;", "Lh8/d;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "", "available", "", "perItemPrice", "totalPrice", "", "caution", "", "conflicts", "unavailableTicketReason", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;ZIILjava/lang/String;Ljava/util/List;I)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "selectedTicketNumbers", "K4", "(Ljava/util/List;)Z", "E4", "()Ljava/lang/String;", "B4", "()Ljava/lang/Integer;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "e", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Z", "D4", "()Z", "c", "I", "d", "setPerItemPrice", "(I)V", "getTotalPrice", "setTotalPrice", "Ljava/lang/String;", "c4", "f", "Ljava/util/List;", "()Ljava/util/List;", "g", "G4", "analyticsName", "LP7/c;", "F4", "()LP7/c;", "mapItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessAttraction implements d {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean available;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private int perItemPrice;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private int totalPrice;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
    private final String caution;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
    private final List<String> conflicts;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata and from toString */
    private final int unavailableTicketReason;

    public PremierAccessAttraction(AttractionV2 attractionV2, boolean z, int i, int i2, String str, List<String> list, int i3) {
        t.f(attractionV2, "facility");
        t.f(str, "caution");
        t.f(list, "conflicts");
        this.facility = attractionV2;
        this.available = z;
        this.perItemPrice = i;
        this.totalPrice = i2;
        this.caution = str;
        this.conflicts = list;
        this.unavailableTicketReason = i3;
    }

    public Integer B4() {
        return L4().B4();
    }

    public String C4(Context context) {
        return d.a.c(this, context);
    }

    /* JADX INFO: renamed from: D4, reason: from getter */
    public boolean getAvailable() {
        return this.available;
    }

    @Override // h8.d
    public String E4() {
        return L4().E4();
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
        if (attractionConditionV7Cn == null || ya.c.q(attractionConditionV7Cn, true, (Date) null, 2, (Object) null) == null) {
            return null;
        }
        return ya.c.y(attractionConditionV7Cn, context);
    }

    public String J4(Context context) {
        t.f(context, "context");
        return ya.c.o(L4(), context);
    }

    public boolean K4(List<String> selectedTicketNumbers) {
        t.f(selectedTicketNumbers, "selectedTicketNumbers");
        return getAvailable();
    }

    public W<Restriction> M4() {
        return L4().ln();
    }

    @Override // h8.d
    public List<String> a() {
        return this.conflicts;
    }

    @Override // h8.d
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getUnavailableTicketReason() {
        return this.unavailableTicketReason;
    }

    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    @Override // h8.d
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getPerItemPrice() {
        return this.perItemPrice;
    }

    /* JADX INFO: renamed from: e, reason: from getter and merged with bridge method [inline-methods] */
    public AttractionV2 L4() {
        return this.facility;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremierAccessAttraction)) {
            return false;
        }
        PremierAccessAttraction premierAccessAttraction = (PremierAccessAttraction) other;
        return t.a(this.facility, premierAccessAttraction.facility) && this.available == premierAccessAttraction.available && this.perItemPrice == premierAccessAttraction.perItemPrice && this.totalPrice == premierAccessAttraction.totalPrice && t.a(this.caution, premierAccessAttraction.caution) && t.a(this.conflicts, premierAccessAttraction.conflicts) && this.unavailableTicketReason == premierAccessAttraction.unavailableTicketReason;
    }

    public int hashCode() {
        return (((((((((((this.facility.hashCode() * 31) + Boolean.hashCode(this.available)) * 31) + Integer.hashCode(this.perItemPrice)) * 31) + Integer.hashCode(this.totalPrice)) * 31) + this.caution.hashCode()) * 31) + this.conflicts.hashCode()) * 31) + Integer.hashCode(this.unavailableTicketReason);
    }

    public String toString() {
        return "PremierAccessAttraction(facility=" + this.facility + ", available=" + this.available + ", perItemPrice=" + this.perItemPrice + ", totalPrice=" + this.totalPrice + ", caution=" + this.caution + ", conflicts=" + this.conflicts + ", unavailableTicketReason=" + this.unavailableTicketReason + ")";
    }

    public /* synthetic */ PremierAccessAttraction(AttractionV2 attractionV2, boolean z, int i, int i2, String str, List list, int i3, int i4, kotlin.jvm.internal.k kVar) {
        this(attractionV2, z, i, i2, str, (i4 & 32) != 0 ? q.k() : list, (i4 & 64) != 0 ? R$string.label_premier_access_ticket_unavailable_reason : i3);
    }
}
