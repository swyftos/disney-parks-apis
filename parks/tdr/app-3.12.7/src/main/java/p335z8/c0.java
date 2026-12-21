package p335z8;

import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMasterV2;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p283v8.a;

/* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0005\t\n\u000b\f\r¨\u0006\u000e"}, d2 = {"Lz8/c0;", "Lv8/a;", "<init>", "()V", "c", "b", "e", "a", "d", "Lz8/c0$a;", "Lz8/c0$b;", "Lz8/c0$c;", "Lz8/c0$d;", "Lz8/c0$e;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class c0 implements a {

    /* JADX INFO: renamed from: z8.c0$a, reason: from toString */
    /* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, d2 = {"Lz8/c0$a;", "Lz8/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "entryRequestMaster", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class EntryRequestMasterGot extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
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
            return (other instanceof EntryRequestMasterGot) && C4448t.a(this.entryRequestMaster, ((EntryRequestMasterGot) other).entryRequestMaster);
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
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/c0$b;", "Lz8/c0;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f61629a = new b();

        private b() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.c0$c, reason: from toString */
    /* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lz8/c0$c;", "Lz8/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "premierAccessMaster", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PremierAccessNotesDialogDataGot extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final PremierAccessMasterV3 premierAccessMaster;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PremierAccessNotesDialogDataGot(PremierAccessMasterV3 premierAccessMaster, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
            super(null);
            C4448t.f(premierAccessMaster, "premierAccessMaster");
            C4448t.f(categoryType, "categoryType");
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
            return C4448t.a(this.premierAccessMaster, premierAccessNotesDialogDataGot.premierAccessMaster) && this.categoryType == premierAccessNotesDialogDataGot.categoryType;
        }

        public int hashCode() {
            return (this.premierAccessMaster.hashCode() * 31) + this.categoryType.hashCode();
        }

        public String toString() {
            return "PremierAccessNotesDialogDataGot(premierAccessMaster=" + this.premierAccessMaster + ", categoryType=" + this.categoryType + ")";
        }
    }

    /* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lz8/c0$d;", "Lz8/c0;", "<init>", "()V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final d f61632a = new d();

        private d() {
            super(null);
        }
    }

    /* JADX INFO: renamed from: z8.c0$e, reason: from toString */
    /* JADX INFO: compiled from: SpotLightDetailScreenAction.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, d2 = {"Lz8/c0$e;", "Lz8/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMasterV2;", "standbyPassMaster", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "categoryType", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMasterV2;Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMasterV2;", "b", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMasterV2;", "Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "()Ljp/tokyodisneyresort/portalapp/ui/fastpass_refactoring/b;", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class StandbyPassNotesDialogDataGot extends c0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        private final StandbyPassMasterV2 standbyPassMaster;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        private final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public StandbyPassNotesDialogDataGot(StandbyPassMasterV2 standbyPassMaster, jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b categoryType) {
            super(null);
            C4448t.f(standbyPassMaster, "standbyPassMaster");
            C4448t.f(categoryType, "categoryType");
            this.standbyPassMaster = standbyPassMaster;
            this.categoryType = categoryType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final jp.tokyodisneyresort.portalapp.ui.fastpass_refactoring.b getCategoryType() {
            return this.categoryType;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final StandbyPassMasterV2 getStandbyPassMaster() {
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
            return C4448t.a(this.standbyPassMaster, standbyPassNotesDialogDataGot.standbyPassMaster) && this.categoryType == standbyPassNotesDialogDataGot.categoryType;
        }

        public int hashCode() {
            return (this.standbyPassMaster.hashCode() * 31) + this.categoryType.hashCode();
        }

        public String toString() {
            return "StandbyPassNotesDialogDataGot(standbyPassMaster=" + this.standbyPassMaster + ", categoryType=" + this.categoryType + ")";
        }
    }

    public /* synthetic */ c0(C4440k c4440k) {
        this();
    }

    private c0() {
    }
}
