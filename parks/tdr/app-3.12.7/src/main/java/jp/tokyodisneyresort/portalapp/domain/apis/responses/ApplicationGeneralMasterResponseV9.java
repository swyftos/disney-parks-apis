package jp.tokyodisneyresort.portalapp.domain.apis.responses;

import io.realm.AbstractC3465c0;
import io.realm.InterfaceC3556o0;
import io.realm.internal.o;
import jp.tokyodisneyresort.portalapp.domain.data.ApplicationAssetsMaster;
import jp.tokyodisneyresort.portalapp.domain.data.EntryRequestMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.FutureMultiAssignMaster;
import jp.tokyodisneyresort.portalapp.domain.data.MapMaster;
import jp.tokyodisneyresort.portalapp.domain.data.MeasureMasterV4;
import jp.tokyodisneyresort.portalapp.domain.data.PremierAccessMasterV3;
import jp.tokyodisneyresort.portalapp.domain.data.PriorityPassMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.StandbyPassMasterV2;
import jp.tokyodisneyresort.portalapp.domain.data.TakeoverMaster;
import jp.tokyodisneyresort.portalapp.domain.data.VeritransMaster;
import p144kotlin.Metadata;
import p144kotlin.jvm.internal.C4440k;
import p144kotlin.jvm.internal.C4448t;
import p177n6.c;

/* JADX INFO: compiled from: ApplicationGeneralMasterResponseV9.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b?\b\u0096\b\u0018\u00002\u00020\u0001B\u007f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010\t\u001a\u0004\u0018\u00010\b8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR$\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR$\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR$\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^¨\u0006_"}, d2 = {"Ljp/tokyodisneyresort/portalapp/domain/apis/responses/ApplicationGeneralMasterResponseV9;", "Lio/realm/c0;", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMasterV2;", "standbyPass", "Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;", "measure", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "entryRequest", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "premierAccess", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterV2;", "priorityPass", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignMaster;", "futureMultiAssign", "Ljp/tokyodisneyresort/portalapp/domain/data/TakeoverMaster;", "takeover", "Ljp/tokyodisneyresort/portalapp/domain/data/MapMaster;", "map", "Ljp/tokyodisneyresort/portalapp/domain/data/ApplicationAssetsMaster;", "applicationAssets", "Ljp/tokyodisneyresort/portalapp/domain/data/VeritransMaster;", "veritrans", "<init>", "(Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMasterV2;Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterV2;Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignMaster;Ljp/tokyodisneyresort/portalapp/domain/data/TakeoverMaster;Ljp/tokyodisneyresort/portalapp/domain/data/MapMaster;Ljp/tokyodisneyresort/portalapp/domain/data/ApplicationAssetsMaster;Ljp/tokyodisneyresort/portalapp/domain/data/VeritransMaster;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMasterV2;", "Mn", "()Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMasterV2;", "setStandbyPass", "(Ljp/tokyodisneyresort/portalapp/domain/data/StandbyPassMasterV2;)V", "b", "Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;", "Jn", "()Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;", "setMeasure", "(Ljp/tokyodisneyresort/portalapp/domain/data/MeasureMasterV4;)V", "c", "Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "Gn", "()Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;", "setEntryRequest", "(Ljp/tokyodisneyresort/portalapp/domain/data/EntryRequestMasterV2;)V", "d", "Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "Kn", "()Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;", "setPremierAccess", "(Ljp/tokyodisneyresort/portalapp/domain/data/PremierAccessMasterV3;)V", "e", "Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterV2;", "Ln", "()Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterV2;", "setPriorityPass", "(Ljp/tokyodisneyresort/portalapp/domain/data/PriorityPassMasterV2;)V", "f", "Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignMaster;", "Hn", "()Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignMaster;", "setFutureMultiAssign", "(Ljp/tokyodisneyresort/portalapp/domain/data/FutureMultiAssignMaster;)V", "g", "Ljp/tokyodisneyresort/portalapp/domain/data/TakeoverMaster;", "Nn", "()Ljp/tokyodisneyresort/portalapp/domain/data/TakeoverMaster;", "setTakeover", "(Ljp/tokyodisneyresort/portalapp/domain/data/TakeoverMaster;)V", "h", "Ljp/tokyodisneyresort/portalapp/domain/data/MapMaster;", "In", "()Ljp/tokyodisneyresort/portalapp/domain/data/MapMaster;", "setMap", "(Ljp/tokyodisneyresort/portalapp/domain/data/MapMaster;)V", "i", "Ljp/tokyodisneyresort/portalapp/domain/data/ApplicationAssetsMaster;", "Fn", "()Ljp/tokyodisneyresort/portalapp/domain/data/ApplicationAssetsMaster;", "setApplicationAssets", "(Ljp/tokyodisneyresort/portalapp/domain/data/ApplicationAssetsMaster;)V", "j", "Ljp/tokyodisneyresort/portalapp/domain/data/VeritransMaster;", "On", "()Ljp/tokyodisneyresort/portalapp/domain/data/VeritransMaster;", "setVeritrans", "(Ljp/tokyodisneyresort/portalapp/domain/data/VeritransMaster;)V", "portalapp_v3.12.7_20261207_prdRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public /* data */ class ApplicationGeneralMasterResponseV9 extends AbstractC3465c0 implements InterfaceC3556o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @c("standbyPass")
    private StandbyPassMasterV2 standbyPass;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @c("measure")
    private MeasureMasterV4 measure;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @c("entryRequest")
    private EntryRequestMasterV2 entryRequest;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @c("premierAccess")
    private PremierAccessMasterV3 premierAccess;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @c("priorityPass")
    private PriorityPassMasterV2 priorityPass;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @c("futureMultiAssign")
    private FutureMultiAssignMaster futureMultiAssign;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @c("takeover")
    private TakeoverMaster takeover;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @c("map")
    private MapMaster map;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @c("applicationAssets")
    private ApplicationAssetsMaster applicationAssets;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @c("veritrans")
    private VeritransMaster veritrans;

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationGeneralMasterResponseV9() {
        this(null, null, null, null, null, null, null, null, null, null, 1023, null);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX INFO: renamed from: A9, reason: from getter */
    public MapMaster getMap() {
        return this.map;
    }

    public void Ca(PriorityPassMasterV2 priorityPassMasterV2) {
        this.priorityPass = priorityPassMasterV2;
    }

    public void Di(TakeoverMaster takeoverMaster) {
        this.takeover = takeoverMaster;
    }

    public ApplicationAssetsMaster Fn() {
        return getApplicationAssets();
    }

    public EntryRequestMasterV2 Gn() {
        return getEntryRequest();
    }

    public FutureMultiAssignMaster Hn() {
        return getFutureMultiAssign();
    }

    /* JADX INFO: renamed from: Ii, reason: from getter */
    public VeritransMaster getVeritrans() {
        return this.veritrans;
    }

    public MapMaster In() {
        return getMap();
    }

    public MeasureMasterV4 Jn() {
        return getMeasure();
    }

    public PremierAccessMasterV3 Kn() {
        return getPremierAccess();
    }

    public PriorityPassMasterV2 Ln() {
        return getPriorityPass();
    }

    public void Ma(MeasureMasterV4 measureMasterV4) {
        this.measure = measureMasterV4;
    }

    /* JADX INFO: renamed from: Mi, reason: from getter */
    public TakeoverMaster getTakeover() {
        return this.takeover;
    }

    public StandbyPassMasterV2 Mn() {
        return getStandbyPass();
    }

    public TakeoverMaster Nn() {
        return getTakeover();
    }

    public VeritransMaster On() {
        return getVeritrans();
    }

    public void Pg(FutureMultiAssignMaster futureMultiAssignMaster) {
        this.futureMultiAssign = futureMultiAssignMaster;
    }

    /* JADX INFO: renamed from: T, reason: from getter */
    public EntryRequestMasterV2 getEntryRequest() {
        return this.entryRequest;
    }

    /* JADX INFO: renamed from: Tl, reason: from getter */
    public FutureMultiAssignMaster getFutureMultiAssign() {
        return this.futureMultiAssign;
    }

    public void c8(StandbyPassMasterV2 standbyPassMasterV2) {
        this.standbyPass = standbyPassMasterV2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ApplicationGeneralMasterResponseV9)) {
            return false;
        }
        ApplicationGeneralMasterResponseV9 applicationGeneralMasterResponseV9 = (ApplicationGeneralMasterResponseV9) other;
        return C4448t.a(Mn(), applicationGeneralMasterResponseV9.Mn()) && C4448t.a(Jn(), applicationGeneralMasterResponseV9.Jn()) && C4448t.a(Gn(), applicationGeneralMasterResponseV9.Gn()) && C4448t.a(Kn(), applicationGeneralMasterResponseV9.Kn()) && C4448t.a(Ln(), applicationGeneralMasterResponseV9.Ln()) && C4448t.a(Hn(), applicationGeneralMasterResponseV9.Hn()) && C4448t.a(Nn(), applicationGeneralMasterResponseV9.Nn()) && C4448t.a(In(), applicationGeneralMasterResponseV9.In()) && C4448t.a(Fn(), applicationGeneralMasterResponseV9.Fn()) && C4448t.a(On(), applicationGeneralMasterResponseV9.On());
    }

    /* JADX INFO: renamed from: f0, reason: from getter */
    public PremierAccessMasterV3 getPremierAccess() {
        return this.premierAccess;
    }

    public int hashCode() {
        return ((((((((((((((((((Mn() == null ? 0 : Mn().hashCode()) * 31) + (Jn() == null ? 0 : Jn().hashCode())) * 31) + (Gn() == null ? 0 : Gn().hashCode())) * 31) + (Kn() == null ? 0 : Kn().hashCode())) * 31) + (Ln() == null ? 0 : Ln().hashCode())) * 31) + (Hn() == null ? 0 : Hn().hashCode())) * 31) + (Nn() == null ? 0 : Nn().hashCode())) * 31) + (In() == null ? 0 : In().hashCode())) * 31) + (Fn() == null ? 0 : Fn().hashCode())) * 31) + (On() != null ? On().hashCode() : 0);
    }

    public void kc(MapMaster mapMaster) {
        this.map = mapMaster;
    }

    /* JADX INFO: renamed from: n8, reason: from getter */
    public MeasureMasterV4 getMeasure() {
        return this.measure;
    }

    public void nk(EntryRequestMasterV2 entryRequestMasterV2) {
        this.entryRequest = entryRequestMasterV2;
    }

    public void nn(VeritransMaster veritransMaster) {
        this.veritrans = veritransMaster;
    }

    /* JADX INFO: renamed from: o0, reason: from getter */
    public StandbyPassMasterV2 getStandbyPass() {
        return this.standbyPass;
    }

    public void qd(ApplicationAssetsMaster applicationAssetsMaster) {
        this.applicationAssets = applicationAssetsMaster;
    }

    /* JADX INFO: renamed from: rg, reason: from getter */
    public ApplicationAssetsMaster getApplicationAssets() {
        return this.applicationAssets;
    }

    /* JADX INFO: renamed from: s4, reason: from getter */
    public PriorityPassMasterV2 getPriorityPass() {
        return this.priorityPass;
    }

    public String toString() {
        return "ApplicationGeneralMasterResponseV9(standbyPass=" + Mn() + ", measure=" + Jn() + ", entryRequest=" + Gn() + ", premierAccess=" + Kn() + ", priorityPass=" + Ln() + ", futureMultiAssign=" + Hn() + ", takeover=" + Nn() + ", map=" + In() + ", applicationAssets=" + Fn() + ", veritrans=" + On() + ")";
    }

    public void yb(PremierAccessMasterV3 premierAccessMasterV3) {
        this.premierAccess = premierAccessMasterV3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ApplicationGeneralMasterResponseV9(StandbyPassMasterV2 standbyPassMasterV2, MeasureMasterV4 measureMasterV4, EntryRequestMasterV2 entryRequestMasterV2, PremierAccessMasterV3 premierAccessMasterV3, PriorityPassMasterV2 priorityPassMasterV2, FutureMultiAssignMaster futureMultiAssignMaster, TakeoverMaster takeoverMaster, MapMaster mapMaster, ApplicationAssetsMaster applicationAssetsMaster, VeritransMaster veritransMaster, int i10, C4440k c4440k) {
        this((i10 & 1) != 0 ? null : standbyPassMasterV2, (i10 & 2) != 0 ? null : measureMasterV4, (i10 & 4) != 0 ? null : entryRequestMasterV2, (i10 & 8) != 0 ? null : premierAccessMasterV3, (i10 & 16) != 0 ? null : priorityPassMasterV2, (i10 & 32) != 0 ? null : futureMultiAssignMaster, (i10 & 64) != 0 ? null : takeoverMaster, (i10 & 128) != 0 ? null : mapMaster, (i10 & 256) != 0 ? null : applicationAssetsMaster, (i10 & 512) != 0 ? null : veritransMaster);
        if (this instanceof o) {
            ((o) this).jj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ApplicationGeneralMasterResponseV9(StandbyPassMasterV2 standbyPassMasterV2, MeasureMasterV4 measureMasterV4, EntryRequestMasterV2 entryRequestMasterV2, PremierAccessMasterV3 premierAccessMasterV3, PriorityPassMasterV2 priorityPassMasterV2, FutureMultiAssignMaster futureMultiAssignMaster, TakeoverMaster takeoverMaster, MapMaster mapMaster, ApplicationAssetsMaster applicationAssetsMaster, VeritransMaster veritransMaster) {
        if (this instanceof o) {
            ((o) this).jj();
        }
        c8(standbyPassMasterV2);
        Ma(measureMasterV4);
        nk(entryRequestMasterV2);
        yb(premierAccessMasterV3);
        Ca(priorityPassMasterV2);
        Pg(futureMultiAssignMaster);
        Di(takeoverMaster);
        kc(mapMaster);
        qd(applicationAssetsMaster);
        nn(veritransMaster);
    }
}
