package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC1490c0;
import io.realm.InterfaceC1581o0;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMaster;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMaster;
import kotlin.Metadata;
import kotlin.jvm.internal.k;
import kotlin.jvm.internal.t;
import p050r6.c;

/* JADX INFO: compiled from: ApplicationGeneralMasterResponseV8.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b!\b\u0096\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106¨\u00067"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV8;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;", "standbyPass", "Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;", "measure", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "entryRequest", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "premierAccess", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMaster;", "priorityPass", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMaster;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;", "dn", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;", "setStandbyPass", "(Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMaster;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;", "an", "()Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;", "setMeasure", "(Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "Zm", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "setEntryRequest", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;)V", "d", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "bn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "setPremierAccess", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;)V", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMaster;", "cn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMaster;", "setPriorityPass", "(Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMaster;)V", "portalapp_v3.12.3_20260917_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ApplicationGeneralMasterResponseV8 extends AbstractC1490c0 implements InterfaceC1581o0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @c("standbyPass")
    private StandbyPassMaster standbyPass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @c("measure")
    private MeasureMasterV4 measure;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @c("entryRequest")
    private EntryRequestMasterV2 entryRequest;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @c("premierAccess")
    private PremierAccessMasterV3 premierAccess;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @c("priorityPass")
    private PriorityPassMaster priorityPass;

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationGeneralMasterResponseV8() {
        this(null, null, null, null, null, 31, null);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    public void Da(MeasureMasterV4 measureMasterV4) {
        this.measure = measureMasterV4;
    }

    public void Nj(EntryRequestMasterV2 entryRequestMasterV2) {
        this.entryRequest = entryRequestMasterV2;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public EntryRequestMasterV2 getEntryRequest() {
        return this.entryRequest;
    }

    public EntryRequestMasterV2 Zm() {
        return getEntryRequest();
    }

    public MeasureMasterV4 an() {
        return getMeasure();
    }

    public PremierAccessMasterV3 bn() {
        return getPremierAccess();
    }

    public PriorityPassMaster cn() {
        return getPriorityPass();
    }

    public StandbyPassMaster dn() {
        return getStandbyPass();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationGeneralMasterResponseV8)) {
            return false;
        }
        ApplicationGeneralMasterResponseV8 applicationGeneralMasterResponseV8 = (ApplicationGeneralMasterResponseV8) other;
        return t.a(dn(), applicationGeneralMasterResponseV8.dn()) && t.a(an(), applicationGeneralMasterResponseV8.an()) && t.a(Zm(), applicationGeneralMasterResponseV8.Zm()) && t.a(bn(), applicationGeneralMasterResponseV8.bn()) && t.a(cn(), applicationGeneralMasterResponseV8.cn());
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public PremierAccessMasterV3 getPremierAccess() {
        return this.premierAccess;
    }

    public int hashCode() {
        return ((((((((dn() == null ? 0 : dn().hashCode()) * 31) + (an() == null ? 0 : an().hashCode())) * 31) + (Zm() == null ? 0 : Zm().hashCode())) * 31) + (bn() == null ? 0 : bn().hashCode())) * 31) + (cn() != null ? cn().hashCode() : 0);
    }

    /* JADX INFO: renamed from: j8, reason: from getter */
    public MeasureMasterV4 getMeasure() {
        return this.measure;
    }

    public void ji(PriorityPassMaster priorityPassMaster) {
        this.priorityPass = priorityPassMaster;
    }

    public void mg(StandbyPassMaster standbyPassMaster) {
        this.standbyPass = standbyPassMaster;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public StandbyPassMaster getStandbyPass() {
        return this.standbyPass;
    }

    public void ob(PremierAccessMasterV3 premierAccessMasterV3) {
        this.premierAccess = premierAccessMasterV3;
    }

    /* JADX INFO: renamed from: s4, reason: from getter */
    public PriorityPassMaster getPriorityPass() {
        return this.priorityPass;
    }

    public String toString() {
        return "ApplicationGeneralMasterResponseV8(standbyPass=" + dn() + ", measure=" + an() + ", entryRequest=" + Zm() + ", premierAccess=" + bn() + ", priorityPass=" + cn() + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ApplicationGeneralMasterResponseV8(StandbyPassMaster standbyPassMaster, MeasureMasterV4 measureMasterV4, EntryRequestMasterV2 entryRequestMasterV2, PremierAccessMasterV3 premierAccessMasterV3, PriorityPassMaster priorityPassMaster, int i, k kVar) {
        this((i & 1) != 0 ? null : standbyPassMaster, (i & 2) != 0 ? null : measureMasterV4, (i & 4) != 0 ? null : entryRequestMasterV2, (i & 8) != 0 ? null : premierAccessMasterV3, (i & 16) != 0 ? null : priorityPassMaster);
        if (this instanceof o) {
            ((o) this).Ki();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationGeneralMasterResponseV8(StandbyPassMaster standbyPassMaster, MeasureMasterV4 measureMasterV4, EntryRequestMasterV2 entryRequestMasterV2, PremierAccessMasterV3 premierAccessMasterV3, PriorityPassMaster priorityPassMaster) {
        if (this instanceof o) {
            ((o) this).Ki();
        }
        mg(standbyPassMaster);
        Da(measureMasterV4);
        Nj(entryRequestMasterV2);
        ob(premierAccessMasterV3);
        ji(priorityPassMaster);
    }
}
