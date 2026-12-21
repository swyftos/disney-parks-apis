package io.realm;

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

/* JADX INFO: renamed from: io.realm.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: jp_tokyodisneyresort_portalapp_domain_apis_responses_ApplicationGeneralMasterResponseV9RealmProxyInterface.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public interface InterfaceC3556o0 {
    /* JADX INFO: renamed from: A9 */
    MapMaster getMap();

    void Ca(PriorityPassMasterV2 priorityPassMasterV2);

    void Di(TakeoverMaster takeoverMaster);

    /* JADX INFO: renamed from: Ii */
    VeritransMaster getVeritrans();

    void Ma(MeasureMasterV4 measureMasterV4);

    /* JADX INFO: renamed from: Mi */
    TakeoverMaster getTakeover();

    void Pg(FutureMultiAssignMaster futureMultiAssignMaster);

    /* JADX INFO: renamed from: T */
    EntryRequestMasterV2 getEntryRequest();

    /* JADX INFO: renamed from: Tl */
    FutureMultiAssignMaster getFutureMultiAssign();

    void c8(StandbyPassMasterV2 standbyPassMasterV2);

    /* JADX INFO: renamed from: f0 */
    PremierAccessMasterV3 getPremierAccess();

    void kc(MapMaster mapMaster);

    /* JADX INFO: renamed from: n8 */
    MeasureMasterV4 getMeasure();

    void nk(EntryRequestMasterV2 entryRequestMasterV2);

    void nn(VeritransMaster veritransMaster);

    /* JADX INFO: renamed from: o0 */
    StandbyPassMasterV2 getStandbyPass();

    void qd(ApplicationAssetsMaster applicationAssetsMaster);

    /* JADX INFO: renamed from: rg */
    ApplicationAssetsMaster getApplicationAssets();

    /* JADX INFO: renamed from: s4 */
    PriorityPassMasterV2 getPriorityPass();

    void yb(PremierAccessMasterV3 premierAccessMasterV3);
}
