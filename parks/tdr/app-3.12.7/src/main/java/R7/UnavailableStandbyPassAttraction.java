package R7;

import L7.L;
import android.content.Context;
import io.realm.W;
import java.util.List;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionOperatingV5;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionConditionV7;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionEffect;
import jp.tokyodisneyresort.portalapp.domain.data.AttractionV2;
import jp.tokyodisneyresort.portalapp.domain.data.Restriction;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4448t;
import p311xa.C5711c;

/* JADX INFO: renamed from: R7.z, reason: from toString */
/* JADX INFO: compiled from: UnavailableStandbyPassAttraction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0010\u0010\u0018\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010(\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0019R\u0014\u0010+\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010-\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010\u0019R\u0014\u00101\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, d2 = {"LR7/z;", "LR7/v;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "facility", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;)V", "Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionEffect;", "H4", "()Lio/realm/W;", "Ljp/tokyodisneyresort/portalapp/domain/data/Restriction;", "M4", "Landroid/content/Context;", "context", "", "J4", "(Landroid/content/Context;)Ljava/lang/String;", "I4", "", "selectedTicketNumbers", "", "K4", "(Ljava/util/List;)Z", "c", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "e", "()Ljp/tokyodisneyresort/portalapp/domain/data/AttractionV2;", "b", "Ljava/lang/String;", "c4", "caution", "D4", "()Z", "available", "G4", "analyticsName", "LM7/c;", "F4", "()LM7/c;", "mapItem", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class UnavailableStandbyPassAttraction implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final AttractionV2 facility;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final String caution;

    public UnavailableStandbyPassAttraction(AttractionV2 facility) {
        C4448t.f(facility, "facility");
        this.facility = facility;
        this.caution = C5711c.u(getFacility());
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
    /* JADX INFO: renamed from: D4 */
    public boolean getAvailable() {
        return false;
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
        AttractionConditionV7 attractionConditionV7In = getFacility().In();
        if (attractionConditionV7In != null && !C5711c.n(getFacility())) {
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
        return C5711c.o(getFacility(), context);
    }

    @Override // N8.c
    public boolean K4(List<String> selectedTicketNumbers) {
        C4448t.f(selectedTicketNumbers, "selectedTicketNumbers");
        return false;
    }

    @Override // N8.c
    public W<Restriction> M4() {
        return getFacility().Rn();
    }

    @Override // R7.v
    public String c(Context context) {
        C4448t.f(context, "context");
        return null;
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
        return (other instanceof UnavailableStandbyPassAttraction) && C4448t.a(this.facility, ((UnavailableStandbyPassAttraction) other).facility);
    }

    public int hashCode() {
        return this.facility.hashCode();
    }

    public String toString() {
        return "UnavailableStandbyPassAttraction(facility=" + this.facility + ")";
    }
}
