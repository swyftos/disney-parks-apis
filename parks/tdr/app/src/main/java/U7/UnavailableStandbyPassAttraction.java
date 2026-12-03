package U7;

import O7.L;
import android.content.Context;
import io.realm.W;
import java.util.Date;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import kotlin.Metadata;

/* JADX INFO: renamed from: U7.z, reason: from toString */
/* JADX INFO: compiled from: UnavailableStandbyPassAttraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0019R\u0014\u0010+\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0019R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"LU7/z;", "LU7/v;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "", "selectedTicketNumbers", "", "K4", "(Ljava/util/List;)Z", "c", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "e", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Ljava/lang/String;", "c4", "caution", "D4", "()Z", "available", "G4", "analyticsName", "LP7/c;", "F4", "()LP7/c;", "mapItem", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UnavailableStandbyPassAttraction implements v {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String caution;

    public UnavailableStandbyPassAttraction(AttractionV2 attractionV2) {
        kotlin.jvm.internal.t.f(attractionV2, "facility");
        this.facility = attractionV2;
        this.caution = ya.c.u(L4());
    }

    public Integer B4() {
        return v.a.a(this);
    }

    public String C4(Context context) {
        return v.a.b(this, context);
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
        return false;
    }

    public W<Restriction> M4() {
        return L4().ln();
    }

    @Override // U7.v
    public String c(Context context) {
        kotlin.jvm.internal.t.f(context, "context");
        return null;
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
        return (other instanceof UnavailableStandbyPassAttraction) && kotlin.jvm.internal.t.a(this.facility, ((UnavailableStandbyPassAttraction) other).facility);
    }

    public int hashCode() {
        return this.facility.hashCode();
    }

    public String toString() {
        return "UnavailableStandbyPassAttraction(facility=" + this.facility + ")";
    }
}
