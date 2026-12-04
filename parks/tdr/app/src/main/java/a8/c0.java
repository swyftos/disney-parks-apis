package A8;

import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import org.chromium.support_lib_boundary.WebSettingsBoundaryInterface;
import p032kotlin.Metadata;
import p032kotlin.jvm.internal.C1338k;
import p032kotlin.jvm.internal.C1346t;

/* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"LA8/c0;", "Lw8/a;", "<init>", "()V", "c", "b", "e", "a", "d", "LA8/c0$a;", "LA8/c0$b;", "LA8/c0$c;", "LA8/c0$d;", "LA8/c0$e;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
public abstract class c0 implements p066w8.a {

    /* JADX INFO: renamed from: A8.c0$a, reason: from toString */
    /* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"LA8/c0$a;", "LA8/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "entryRequestMaster", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class EntryRequestMasterGot extends c0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final EntryRequestMasterV2 entryRequestMaster;

        public EntryRequestMasterGot(EntryRequestMasterV2 entryRequestMasterV2) {
            super(null);
            this.entryRequestMaster = entryRequestMasterV2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final EntryRequestMasterV2 getEntryRequestMaster() {
            return this.entryRequestMaster;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof EntryRequestMasterGot) && C1346t.a(this.entryRequestMaster, ((EntryRequestMasterGot) other).entryRequestMaster);
        }

        public int hashCode() {
            EntryRequestMasterV2 entryRequestMasterV2 = this.entryRequestMaster;
            if (entryRequestMasterV2 == null) {
                return 0;
            }
            return entryRequestMasterV2.hashCode();
        }

        public String toString() {
            return "EntryRequestMasterGot(entryRequestMaster=" + this.entryRequestMaster + ")";
        }
    }

    /* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/c0$b;", "LA8/c0;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class b extends c0 {
        public static final b a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.c0$c, reason: from toString */
    /* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"LA8/c0$c;", "LA8/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "premierAccessMaster", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class PremierAccessNotesDialogDataGot extends c0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final PremierAccessMasterV3 premierAccessMaster;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessNotesDialogDataGot(PremierAccessMasterV3 premierAccessMaster, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
            super(null);
            C1346t.f(premierAccessMaster, "premierAccessMaster");
            C1346t.f(categoryType, "categoryType");
            this.premierAccessMaster = premierAccessMaster;
            this.categoryType = categoryType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
            return this.categoryType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PremierAccessMasterV3 getPremierAccessMaster() {
            return this.premierAccessMaster;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PremierAccessNotesDialogDataGot)) {
                return false;
            }
            PremierAccessNotesDialogDataGot premierAccessNotesDialogDataGot = (PremierAccessNotesDialogDataGot) other;
            return C1346t.a(this.premierAccessMaster, premierAccessNotesDialogDataGot.premierAccessMaster) && this.categoryType == premierAccessNotesDialogDataGot.categoryType;
        }

        public int hashCode() {
            return (this.premierAccessMaster.hashCode() * 31) + this.categoryType.hashCode();
        }

        public String toString() {
            return "PremierAccessNotesDialogDataGot(premierAccessMaster=" + this.premierAccessMaster + ", categoryType=" + this.categoryType + ")";
        }
    }

    /* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"LA8/c0$d;", "LA8/c0;", "<init>", "()V", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final class d extends c0 {
        public static final d a = new d();

        private d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: A8.c0$e, reason: from toString */
    /* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"LA8/c0$e;", "LA8/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;", "standbyPassMaster", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.3_20260917_prdRelease"}, k = WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, mv = {WebSettingsBoundaryInterface.ForceDarkBehavior.PREFER_MEDIA_QUERY_OVER_FORCE_DARK, WebSettingsBoundaryInterface.ForceDarkBehavior.MEDIA_QUERY_ONLY, WebSettingsBoundaryInterface.ForceDarkBehavior.FORCE_DARK_ONLY}, xi = 48)
    public static final /* data */ class StandbyPassNotesDialogDataGot extends c0 {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        private final StandbyPassMaster standbyPassMaster;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StandbyPassNotesDialogDataGot(StandbyPassMaster standbyPassMaster, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
            super(null);
            C1346t.f(standbyPassMaster, "standbyPassMaster");
            C1346t.f(categoryType, "categoryType");
            this.standbyPassMaster = standbyPassMaster;
            this.categoryType = categoryType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
            return this.categoryType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final StandbyPassMaster getStandbyPassMaster() {
            return this.standbyPassMaster;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandbyPassNotesDialogDataGot)) {
                return false;
            }
            StandbyPassNotesDialogDataGot standbyPassNotesDialogDataGot = (StandbyPassNotesDialogDataGot) other;
            return C1346t.a(this.standbyPassMaster, standbyPassNotesDialogDataGot.standbyPassMaster) && this.categoryType == standbyPassNotesDialogDataGot.categoryType;
        }

        public int hashCode() {
            return (this.standbyPassMaster.hashCode() * 31) + this.categoryType.hashCode();
        }

        public String toString() {
            return "StandbyPassNotesDialogDataGot(standbyPassMaster=" + this.standbyPassMaster + ", categoryType=" + this.categoryType + ")";
        }
    }

    public /* synthetic */ c0(C1338k c1338k) {
        this();
    }

    private c0() {
    }
}
