package p088g8;

import M7.c;
import android.content.Context;
import io.realm.W;
import java.util.List;
import jp.tokyodisneyresort.portalapp.R$string;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import p144kotlin.Metadata;
import p144kotlin.collections.C4423q;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5711c;

/* JADX INFO: renamed from: g8.a, reason: from toString */
/* JADX INFO: compiled from: PremierAccessAttraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0000\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b\u0012\b\b\u0003\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0013J\u0019\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010 \u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\"\u0010\u001fJ\u0010\u0010#\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010$\"\u0004\b4\u00105R\"\u0010\b\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b3\u00102\u001a\u0004\b6\u0010$\"\u0004\b7\u00105R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u00108\u001a\u0004\b9\u0010\u001fR \u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b)\u0010<R\u001a\u0010\r\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b=\u00102\u001a\u0004\b-\u0010$R\u0014\u0010?\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010\u001fR\u0014\u0010C\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lg8/a;", "Lg8/d;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "", "available", "", "perItemPrice", "totalPrice", "", "caution", "", "conflicts", "unavailableTicketReason", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;ZIILjava/lang/String;Ljava/util/List;I)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "selectedTicketNumbers", "K4", "(Ljava/util/List;)Z", "E4", "()Ljava/lang/String;", "B4", "()Ljava/lang/Integer;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "e", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Z", "D4", "()Z", "c", "I", "d", "setPerItemPrice", "(I)V", "getTotalPrice", "setTotalPrice", "Ljava/lang/String;", "c4", "f", "Ljava/util/List;", "()Ljava/util/List;", "g", "G4", "analyticsName", "LM7/c;", "F4", "()LM7/c;", "mapItem", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class PremierAccessAttraction implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean available;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private int perItemPrice;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    private int totalPrice;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final String caution;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
    private final List<String> conflicts;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata and from toString */
    private final int unavailableTicketReason;

    public PremierAccessAttraction(AttractionV2 facility, boolean z10, int i10, int i11, String caution, List<String> conflicts, int i12) {
        C4448t.f(facility, "facility");
        C4448t.f(caution, "caution");
        C4448t.f(conflicts, "conflicts");
        this.facility = facility;
        this.available = z10;
        this.perItemPrice = i10;
        this.totalPrice = i11;
        this.caution = caution;
        this.conflicts = conflicts;
        this.unavailableTicketReason = i12;
    }

    @Override // N8.c
    public Integer B4() {
        return getFacility().B4();
    }

    @Override // N8.c
    public String C4(Context context) {
        return d.a.c(this, context);
    }

    @Override // N8.c
    /* JADX INFO: renamed from: D4, reason: from getter */
    public boolean getAvailable() {
        return this.available;
    }

    @Override // p088g8.d
    public String E4() {
        return getFacility().E4();
    }

    @Override // N8.c
    public c F4() {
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
        AttractionConditionV7 attractionConditionV7In = getFacility().In();
        if (attractionConditionV7In == null || C5711c.q(attractionConditionV7In, true, null, 2, null) == null) {
            return null;
        }
        return C5711c.y(attractionConditionV7In, context);
    }

    @Override // N8.c
    public String J4(Context context) {
        C4448t.f(context, "context");
        return C5711c.o(getFacility(), context);
    }

    @Override // N8.c
    public boolean K4(List<String> selectedTicketNumbers) {
        C4448t.f(selectedTicketNumbers, "selectedTicketNumbers");
        return getAvailable();
    }

    @Override // N8.c
    public W<Restriction> M4() {
        return getFacility().Rn();
    }

    @Override // p088g8.d
    public List<String> a() {
        return this.conflicts;
    }

    @Override // p088g8.d
    /* JADX INFO: renamed from: b, reason: from getter */
    public int getUnavailableTicketReason() {
        return this.unavailableTicketReason;
    }

    @Override // N8.c
    /* JADX INFO: renamed from: c4, reason: from getter */
    public String getCaution() {
        return this.caution;
    }

    @Override // p088g8.d
    /* JADX INFO: renamed from: d, reason: from getter */
    public int getPerItemPrice() {
        return this.perItemPrice;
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
        if (!(other instanceof PremierAccessAttraction)) {
            return false;
        }
        PremierAccessAttraction premierAccessAttraction = (PremierAccessAttraction) other;
        return C4448t.a(this.facility, premierAccessAttraction.facility) && this.available == premierAccessAttraction.available && this.perItemPrice == premierAccessAttraction.perItemPrice && this.totalPrice == premierAccessAttraction.totalPrice && C4448t.a(this.caution, premierAccessAttraction.caution) && C4448t.a(this.conflicts, premierAccessAttraction.conflicts) && this.unavailableTicketReason == premierAccessAttraction.unavailableTicketReason;
    }

    public int hashCode() {
        return (((((((((((this.facility.hashCode() * 31) + Boolean.hashCode(this.available)) * 31) + Integer.hashCode(this.perItemPrice)) * 31) + Integer.hashCode(this.totalPrice)) * 31) + this.caution.hashCode()) * 31) + this.conflicts.hashCode()) * 31) + Integer.hashCode(this.unavailableTicketReason);
    }

    public String toString() {
        return "PremierAccessAttraction(facility=" + this.facility + ", available=" + this.available + ", perItemPrice=" + this.perItemPrice + ", totalPrice=" + this.totalPrice + ", caution=" + this.caution + ", conflicts=" + this.conflicts + ", unavailableTicketReason=" + this.unavailableTicketReason + ")";
    }

    public /* synthetic */ PremierAccessAttraction(AttractionV2 attractionV2, boolean z10, int i10, int i11, String str, List list, int i12, int i13, C4440k c4440k) {
        this(attractionV2, z10, i10, i11, str, (i13 & 32) != 0 ? C4423q.k() : list, (i13 & 64) != 0 ? R$string.label_premier_access_ticket_unavailable_reason : i12);
    }
}
