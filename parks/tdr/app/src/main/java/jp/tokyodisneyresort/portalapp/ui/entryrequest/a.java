package jp.tokyodisneyresort.portalapp.ui.entryrequest;

import O7.l;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityStage;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestFacilityV2;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: EntryRequestTimeItem.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "", "<init>", "()V", "b", "c", "a", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a$a;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a$b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a$c;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class a {

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.a$a, reason: collision with other inner class name and from toString */
    /* JADX INFO: compiled from: EntryRequestTimeItem.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a$a;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "", "caution", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class Caution extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final String caution;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Caution(String caution) {
            super(null);
            C1346t.f(caution, "caution");
            this.caution = caution;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getCaution() {
            return this.caution;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Caution) && C1346t.a(this.caution, ((Caution) other).caution);
        }

        public int hashCode() {
            return this.caution.hashCode();
        }

        public String toString() {
            return "Caution(caution=" + this.caution + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.a$b, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestTimeItem.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a$b;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "entryRequestFacility", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityV2;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class Header extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final EntryRequestFacilityV2 entryRequestFacility;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Header(EntryRequestFacilityV2 entryRequestFacility) {
            super(null);
            C1346t.f(entryRequestFacility, "entryRequestFacility");
            this.entryRequestFacility = entryRequestFacility;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestFacilityV2 getEntryRequestFacility() {
            return this.entryRequestFacility;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Header) && C1346t.a(this.entryRequestFacility, ((Header) other).entryRequestFacility);
        }

        public int hashCode() {
            return this.entryRequestFacility.hashCode();
        }

        public String toString() {
            return "Header(entryRequestFacility=" + this.entryRequestFacility + ")";
        }
    }

    /* JADX INFO: renamed from: jp.tokyodisneyresort.portalapp.ui.entryrequest.a$c, reason: from toString */
    /* JADX INFO: compiled from: EntryRequestTimeItem.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, d2 = {"Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a$c;", "Ljp/tokyodisneyresort/portalapp/ui/entryrequest/a;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "entryRequestFacilityStage", "LO7/l;", "facilityCategory", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;LO7/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestFacilityStage;", "b", "LO7/l;", "()LO7/l;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class TimeRow extends a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final EntryRequestFacilityStage entryRequestFacilityStage;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final l facilityCategory;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TimeRow(EntryRequestFacilityStage entryRequestFacilityStage, l lVar) {
            super(null);
            C1346t.f(entryRequestFacilityStage, "entryRequestFacilityStage");
            this.entryRequestFacilityStage = entryRequestFacilityStage;
            this.facilityCategory = lVar;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestFacilityStage getEntryRequestFacilityStage() {
            return this.entryRequestFacilityStage;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final l getFacilityCategory() {
            return this.facilityCategory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TimeRow)) {
                return false;
            }
            TimeRow timeRow = (TimeRow) other;
            return C1346t.a(this.entryRequestFacilityStage, timeRow.entryRequestFacilityStage) && this.facilityCategory == timeRow.facilityCategory;
        }

        public int hashCode() {
            int iHashCode = this.entryRequestFacilityStage.hashCode() * 31;
            l lVar = this.facilityCategory;
            return iHashCode + (lVar == null ? 0 : lVar.hashCode());
        }

        public String toString() {
            return "TimeRow(entryRequestFacilityStage=" + this.entryRequestFacilityStage + ", facilityCategory=" + this.facilityCategory + ")";
        }
    }

    public /* synthetic */ a(C1338k c1338k) {
        this();
    }

    private a() {
    }
}
